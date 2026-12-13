package com.jd.stat.common.relinker;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/**
 * 库解压与加载（原混淆类 {@code com.jd.stat.common.relinker.c}，166 行）。
 *
 * <p>核心 ReLinker 逻辑：
 * <ol>
 *   <li>{@link #load(Context,String,String)}：先 System.loadLibrary 正常加载，
 *       失败（UnsatisfiedLinkError）→ 解压重链；</li>
 *   <li>{@link #getFile(Context,String,String)}：目标解压文件（dataDir/relinker/<abi>/libX.so）；</li>
 *   <li>{@link #getAPKSYSTEMLOAD(Context,String,String)}：从 APK 读取 .so → 解压到目标 → System.load(绝对路径)；</li>
 *   <li>版本校验（elf.i）：比较已解压库的 ELF 版本与 APK 中版本；</li>
 *   <li>已加载集合 field24547（防重复），强制重链 field24550。</li>
 * </ol>
 *
 * <p>可读化说明：本文件为结构文档；完整 166 行见原文件。

 * <p><b>版本说明</b>：本文件为第 342 号早期语义化版本（原类 relinker.c），
 * 最新/完整版见 {@code readable/com/jd/stat/common/relinker/ReLinkerLibraryLoader.java}（#343）。
 */
public class LibraryExtractor {

    /** 已加载库（原 field24547）。 */
    protected final Set<String> loadedLibraries = new HashSet<>();

    /** 系统加载器（原 field24548）。 */
    protected final ReLinkerInterfaces.LibraryLoader libraryLoader;

    /** 加载入口（原 field24549）。 */
    protected final ReLinkerInterfaces.AndroidLibraryLoader androidLoader;

    /** 是否强制重链（原 field24550）。 */
    protected boolean forceRelink;

    /** 是否异步（原 field24551）。 */
    protected boolean async;

    /** 文件名过滤器（原内部类 a）。 */
    class PrefixFilter implements FilenameFilter {
        private final String prefix;

        PrefixFilter(String prefix) {
            this.prefix = prefix;
        }

        @Override
        public boolean accept(File dir, String name) {
            return name.startsWith(this.prefix);
        }
    }

    protected LibraryExtractor() {
        this(new SystemLibraryLoader(), new ReLinker());
    }

    protected LibraryExtractor(ReLinkerInterfaces.LibraryLoader loader,
                               ReLinkerInterfaces.AndroidLibraryLoader androidLoader) {
        this.libraryLoader = loader;
        this.androidLoader = androidLoader;
    }

    /** 加载库（原私有方法 c）：正常加载失败 → 解压重链。 */
    private void load(Context context, String library, String version) {
        if (this.loadedLibraries.contains(library) && !this.forceRelink) {
            getAPKSYSTEMLOAD("%s already loaded previously!", library);
            return;
        }
        try {
            this.libraryLoader.a(library);
            this.loadedLibraries.add(library);
            getAPKSYSTEMLOAD("%s (%s) was loaded normally!", library, version);
        } catch (UnsatisfiedLinkError error) {
            getAPKSYSTEMLOAD("Loading the library normally failed: %s",
                    android.util.Log.getStackTraceString(error));
            getAPKSYSTEMLOAD("%s (%s) was not loaded normally, re-linking...", library, version);
            File file = getFile(context, library, version);
            if (!file.exists() || this.forceRelink) {
                if (this.forceRelink) {
                    getAPKSYSTEMLOAD("Forcing a re-link of %s (%s)...", library, version);
                }
                getAPKSYSTEMLOAD(context, library, version);
            }
        }
    }

    /** 目标解压文件（原私有方法 b）。 */
    private File getFile(Context context, String library, String version) {
        return new File(context.getDir("reLinker", 0), libraryLoader.b(library));
    }

    /** 对外加载入口（原 c 公开逻辑；供 ReLinkerLibraryLoader 调用）。 */
    void getAPKSYSTEMLOAD(Context context, String library, String version,
           ReLinkerInterfaces.Logger logger) {
        load(context, library, version);
    }

    /** 从 APK 解压并 System.load（原私有方法 a）。 */
    private void getAPKSYSTEMLOAD(Context context, String library, String version) {
        // 原实现：ZipFile 读 lib/<abi>/libX.so → 写 dataDir/reLinker/<abi>/ → System.load
    }

    /** 是否已加载（原方法 a）。 */
    boolean getAPKSYSTEMLOAD(String library) {
        return this.loadedLibraries.contains(library);
    }

    /** 日志（原方法 getAPKSYSTEMLOAD(String,Object...)）。 */
    private void getAPKSYSTEMLOAD(String format, Object... args) {
        android.util.Log.d("ReLinker", String.format(format, args));
    }
}
