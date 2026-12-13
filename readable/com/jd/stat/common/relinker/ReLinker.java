package com.jd.stat.common.relinker;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/**
 * ReLinker 入口 + APK 库提取器（原混淆类 {@code com.jd.stat.common.relinker.a}，190 行，
 * implements {@link ReLinkerInterfaces.AndroidLibraryLoader}）。
 *
 * <p>JD Stat 的 **.so 加载器**（ReLinker 移植版），解决 Android 旧版本
 * `System.loadLibrary` 在 APK 压缩存储时的 UnsatisfiedLinkError：
 * <ul>
 *   <li>{@link #loadLibrary(Context, String)}：加载库（4 个重载）；</li>
 *   <li>{@link #extractLibrary}（原方法 a(Context,String[],String,File,c)）：</li>
 * </ul>
 *
 * <h3>提取流程（原方法 a）</h3>
 * <pre>
 * ① 打开 APK：new ZipFile(sourceDir)（重试 5 次，规避打包中临时不可读）
 * ② 遍历 ABI 数组（strArr）× 库名（str）→ 查找 "lib/&lt;abi&gt;/&lt;lib&gt;.so" 条目
 * ③ 找到 → file.createNewFile() → 4KB 流式拷贝 → fd.sync()
 * ④ 长度校验：拷贝字节数 == file.length()
 * ⑤ 权限：setReadable(true,false)/setExecutable(true,false)/setWritable(true)
 * ⑥ 失败 → cVar.a() 日志（FATAL/Looking/Found/Extracting）
 * ⑦ 异常 → MissingLibraryException
 * </pre>
 *
 * <h3>为什么需要 ReLinker</h3>
 * <pre>
 * Android 6 之前 APK 内 .so 若未对齐/压缩，System.loadLibrary 直接失败；
 * ReLinker 把 .so 解压到 dataDir 后 System.load()，JD Stat 用它加载 libjdg。
 * </pre>
 *
 * <p>可读化说明：原方法 a（提取）/私有方法 a(InputStream,OutputStream)（流拷贝）/
 * a(Closeable)（静默关闭）已语义化；4 个 loadLibrary 重载保留。
 */
public class ReLinker {

    /** 库加载（原方法 loadLibrary，无版本）。 */
    public static void loadLibrary(Context context, String library) {
        new ReLinkerLibraryLoader().a(context, library);
    }

    /** 库加载（原方法 loadLibrary，带版本）。 */
    public static void loadLibrary(Context context, String library, String version) {
        new ReLinkerLibraryLoader().a(context, library, version);
    }

    /** 库加载（原方法 loadLibrary，带 logger）。 */
    public static void loadLibrary(Context context, String library,
                                   ReLinkerInterfaces.Logger logger) {
        new ReLinkerLibraryLoader().a(context, library, logger);
    }

    /** 库加载（原方法 loadLibrary，版本 + logger）。 */
    public static void loadLibrary(Context context, String library, String version,
                                   ReLinkerInterfaces.Logger logger) {
        new ReLinkerLibraryLoader().a(context, library, version, logger);
    }

    /**
     * 从 APK 提取并放置 .so（原方法 a）：
     * <pre>
     * APK 打开失败（5 次）→ cVar.a("FATAL! Couldn't find application APK!")
     * 遍历 ABI × 库名 → "lib/&lt;abi&gt;/&lt;lib&gt;.so"
     * 未找到 → cVar.a("FATAL! Couldn't extract the library from the APK!")
     * 已存在 → 直接复用；否则 createNewFile
     * 流式拷贝 4KB → fd.sync() → 长度校验 → 权限设置
     * 长度不符 → 删除重试（最多 5 次）
     * </pre>
     */
    public void extractLibrary(Context context, String[] abis, String library,
                               File destination, ReLinkerInterfaces.Logger logger)
            throws Throwable {
        ZipFile zipFile = null;
        try {
            ApplicationInfo appInfo = context.getApplicationInfo();
            // ① 打开 APK（重试 5 次）
            for (int attempt = 0; attempt < 5; attempt++) {
                try {
                    zipFile = new ZipFile(new File(appInfo.sourceDir), 1);
                    break;
                } catch (IOException ignored) {
                    // 重试
                }
            }
            if (zipFile == null) {
                logger.log("FATAL! Couldn't find application APK!");
                return;
            }
            // ② ABI × 库名匹配（重试 5 次）
            for (int attempt = 0; attempt < 5; attempt++) {
                String entryName = null;
                ZipEntry entry = null;
                for (String abi : abis) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("lib");
                    char sep = File.separatorChar;
                    sb.append(sep);
                    sb.append(abi);
                    sb.append(sep);
                    sb.append(library);
                    entryName = sb.toString();
                    entry = zipFile.getEntry(entryName);
                    if (entry != null) {
                        break;
                    }
                }
                if (entryName != null) {
                    logger.log("Looking for %s in APK...", entryName);
                }
                if (entry == null) {
                    if (entryName == null) {
                        throw new MissingLibraryException(library);
                    }
                    throw new MissingLibraryException(entryName);
                }
                logger.log("Found %s! Extracting...", entryName);
                // ③ 解压到目标文件
                try {
                    if (!destination.exists() && !destination.createNewFile()) {
                        continue;
                    }
                    if (extractEntry(zipFile, entry, destination, logger)) {
                        return;
                    }
                } catch (IOException unused) {
                    // 下一轮重试
                }
            }
            logger.log("FATAL! Couldn't extract the library from the APK!");
        } finally {
            closeQuietly(zipFile);
        }
    }

    /**
     * 解压单个条目（原方法 a 内部逻辑）：
     * 流拷贝 → sync → 长度校验 → 权限；校验失败删除文件返回 false。
     */
    private boolean extractEntry(ZipFile zipFile, ZipEntry entry, File destination,
                                 ReLinkerInterfaces.Logger logger) {
        InputStream input = null;
        FileOutputStream output = null;
        try {
            input = zipFile.getInputStream(entry);
            output = new FileOutputStream(destination);
            long copied = copy(input, output);
            output.getFD().sync();
            if (copied == destination.length()) {
                closeQuietly(input);
                closeQuietly(output);
                destination.setReadable(true, false);
                destination.setExecutable(true, false);
                destination.setWritable(true);
                return true;
            }
            closeQuietly(input);
            closeQuietly(output);
            destination.delete();
        } catch (IOException error) {
            logger.log("FATAL! Could not extract the library from the APK!");
            closeQuietly(input);
            closeQuietly(output);
            destination.delete();
        } catch (Throwable error2) {
            closeQuietly(input);
            closeQuietly(output);
            throw error2;
        }
        return false;
    }

    /** 4KB 流式拷贝（原私有方法 a(InputStream,OutputStream)）。 */
    private long copy(InputStream input, OutputStream output) throws IOException {
        byte[] buffer = new byte[4096];
        long total = 0;
        while (true) {
            int read = input.read(buffer);
            if (read == -1) {
                output.flush();
                return total;
            }
            output.write(buffer, 0, read);
            total += read;
        }
    }

    /** 静默关闭（原私有方法 a(Closeable)）。 */
    private static void closeQuietly(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException ignored) {
            }
        }
    }
}
