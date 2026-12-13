package com.jd.stat.common.utils;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Looper;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.Callable;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/**
 * JD Stat 通用工具集（原混淆类 {@code com.jd.stat.common.utils.JdStatUtils}，696 行，核心覆盖主体（78%））。
 *
 * <p>分类：
 * <ul>
 *   <li><b>哈希/编码</b>：MD5 hex（大写 {@link #md5HexUpper} / 小写 {@link #md5Hex}）、
 *       hex→字符串、URL 编码；</li>
 *   <li><b>命令执行</b>：{@link #execCommand}、{@link #execAndGrep}、{@link #execLines}；</li>
 *   <li><b>字符串</b>：UUID 格式校验、null→""、去尾字符、拼接；</li>
 *   <li><b>时间</b>：{@link #now()}、{@link #formatTime(long)}、毫秒→秒格式化；</li>
 *   <li><b>异常</b>：{@link #stackTrace(Throwable,int)}、安全 callable；</li>
 *   <li><b>线程</b>：{@link #isMainThread()}、SDK≥23 判断。</li>
 * </ul>
 */
public class JdStatUtils {

    /** 日期格式（原 field24598）。 */
    private static final ThreadLocal<SimpleDateFormat> DATE_FORMAT = new ThreadLocal<>();

    /** 数值格式（原 field24599）。 */
    private static final ThreadLocal<DecimalFormat> NUMBER_FORMAT = new ThreadLocal<>();

    /** 行过滤器接口（原接口 LazyLoader）。 */
    public interface LineFilter {
        boolean AesCipher(String line);
    }

    /** 转 int（默认 0）（原方法 AesCipher(Object)）。 */
    public static int AesCipher(Object obj) {
        obj.getClass();
        return AesCipher(obj, 0);
    }

    /** 执行命令取第一行（原方法 is(String,LineFilter)）。 */
    public static String execFirstLine(String command, LineFilter filter) throws IOException {
        Scanner scanner;
        String line;
        Process process = Runtime.getRuntime().exec(command);
        InputStream errorStream = process.getErrorStream();
        try {
            clear(errorStream);
            scanner = new Scanner(process.getInputStream());
            while (scanner.hasNextLine()) {
                try {
                    line = scanner.nextLine();
                    if (filter != null && filter.a(line)) {
                        scanner.close();
                        is((Closeable) errorStream);
                        return line;
                    }
                } catch (Throwable error2) {
                    try {
                        throw new IOException(error2);
                    } catch (Throwable error3) {
                        if (scanner != null) {
                            scanner.close();
                        }
                        is((Closeable) errorStream);
                        throw error3;
                    }
                }
            }
            line = "";
            scanner.close();
            is((Closeable) errorStream);
            return line;
        } catch (Throwable error4) {
            throw new IOException(error4);
        }
    }

    /** 读取流为字符串（原私有方法 CollectionUtils(InputStream)）。 */
    private static String readStream(InputStream input) throws IOException {
        int n;
        if (input == null) {
            return "";
        }
        byte[] buffer = new byte[512];
        StringBuilder sb = new StringBuilder();
        do {
            n = input.read(buffer);
            if (n > 0) {
                sb.append(new String(buffer, 0, n));
            }
        } while (n > 0);
        return sb.toString();
    }

    /** MD5 hex（大写）（原方法 e(String)）。 */
    public static String md5HexUpper(String text) {
        char[] hex = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        try {
            MessageDigest digest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
            digest.update(text.getBytes());
            return toHex(digest.digest(), hex);
        } catch (Exception unused) {
            return null;
        }
    }

    /** hex → 字符串（原方法 EncryptHelper(String)）。 */
    public static String hexToString(String hex) {
        try {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            while (i < hex.length()) {
                int next = i + 2;
                sb.append((char) Integer.parseInt(hex.substring(i, next), 16));
                i = next;
            }
            return sb.toString();
        } catch (Throwable error2) {
            JdStatLogger.a("JDMob.Security.Util", error2);
            return "";
        }
    }

    /** UUID 格式校验（原方法 SimStateIpc）。 */
    public static boolean isUuidFormat(String uuid) {
        if (TextUtils.isEmpty(uuid)) {
            return false;
        }
        return uuid.split("-").length == (com.jd.stat.security.JdStatConfigFacade.getInstance().G0() ? 4 : 3);
    }

    /** UUID 前缀校验（原方法 JdStatLogger）。 */
    public static boolean hasUuidPrefix(String uuid) {
        if (TextUtils.isEmpty(uuid)) {
            return false;
        }
        String[] parts = uuid.split("-");
        return !(parts.length <= 1 || TextUtils.isEmpty(parts[0]) || TextUtils.equals("", parts[0])
                || TextUtils.isEmpty(parts[1]));
    }

    /** null→""（原方法 i）。 */
    public static String getNULL(String text) {
        return text == null ? "" : text;
    }

    /** 去掉最后一个字符（原方法 JsonBuilder）。 */
    public static String JsonBuilder(String text) {
        return (TextUtils.isEmpty(text) || text.length() <= 1)
                ? "" : text.substring(0, text.length() - 1);
    }

    /** URL 编码（原方法 CollectionWrapper）。 */
    public static String CollectionWrapper(String text) {
        try {
            return URLEncoder.encode(text, "UTF-8");
        } catch (Throwable unused) {
            return "";
        }
    }

    /** 转 int 带默认值（原方法 AesCipher(Object,int)）。 */
    public static int AesCipher(Object obj, int defaultValue) {
        try {
            if (obj instanceof String) {
                return Integer.parseInt((String) obj);
            }
            if (obj instanceof Integer) {
                return ((Integer) obj).intValue();
            }
            return defaultValue;
        } catch (Throwable unused) {
            return defaultValue;
        }
    }

    /** MD5 hex（小写，字节输入）（原方法 is(byte[])）。 */
    public static String md5Hex(byte[] data) {
        String hex = AesCipher(data);
        return hex != null ? hex.toLowerCase() : null;
    }

    /** 执行命令取输出（原方法 CollectionUtils(String)）。 */
    public static String execCommand(String command) throws IOException {
        Process process = Runtime.getRuntime().exec(command);
        InputStream input = process.getInputStream();
        InputStream error = process.getErrorStream();
        try {
            try {
                clear(error);
                return readStream(input);
            } finally {
                is((Closeable) input);
                is((Closeable) error);
            }
        } catch (Throwable error2) {
            throw new IOException(error2);
        }
    }

    /** 执行命令（异常返回 ""）（原方法 LazyLoader(String)）。 */
    public static String LazyLoader(String command) {
        try {
            return execCommand(command);
        } catch (Throwable unused) {
            return "";
        }
    }

    /** 打开文件 Reader（原方法 AesCipher(File,int)）。 */
    public static BufferedReader AesCipher(File file, int bufferSize) throws IOException {
        return new BufferedReader(new InputStreamReader(new FileInputStream(file)), bufferSize);
    }

    /** 执行命令数组取输出（原方法 is(String[])）。 */
    public static String execCommand(String[] command) throws IOException {
        Process process = Runtime.getRuntime().exec(command);
        InputStream input = process.getInputStream();
        InputStream error = process.getErrorStream();
        try {
            try {
                clear(error);
                return readStream(input);
            } finally {
                is((Closeable) input);
                is((Closeable) error);
            }
        } catch (Throwable error2) {
            throw new IOException(error2);
        }
    }

    /** 执行命令取过滤行列表（原方法 CollectionUtils(String,LineFilter)）。 */
    public static List<String> execLines(String command, LineFilter filter) throws IOException {
        Scanner scanner;
        ArrayList<String> lines = new ArrayList<>();
        Process process = Runtime.getRuntime().exec(command);
        InputStream error = process.getErrorStream();
        try {
            clear(error);
            scanner = new Scanner(process.getInputStream());
            while (scanner.hasNextLine()) {
                try {
                    String line = scanner.nextLine();
                    if (filter != null && filter.a(line)) {
                        lines.add(line);
                    }
                } catch (Throwable error2) {
                    try {
                        throw new IOException(error2);
                    } catch (Throwable error3) {
                        if (scanner != null) {
                            scanner.close();
                        }
                        is((Closeable) error);
                        throw error3;
                    }
                }
            }
            scanner.close();
            is((Closeable) error);
            return lines;
        } catch (Throwable error4) {
            throw new IOException(error4);
        }
    }

    /** 当前时间字符串（原方法 AesCipher()）。 */
    public static String now() {
        SimpleDateFormat format = DATE_FORMAT.get();
        if (format == null) {
            format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            DATE_FORMAT.set(format);
        }
        return format.format(new Date());
    }

    /** 静默关闭（原方法 is(Closeable)）。 */
    public static void is(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException unused) {
        }
    }

    /** SDK≥23（原方法 CollectionUtils()）。 */
    public static boolean CollectionUtils() {
        return Build.VERSION.SDK_INT >= 23;
    }

    /** 毫秒→秒格式化（原方法 AesCipher(double)）。 */
    public static String formatSeconds(double millis) {
        DecimalFormat format = NUMBER_FORMAT.get();
        if (format == null) {
            format = new DecimalFormat("0.00");
            NUMBER_FORMAT.set(format);
        }
        return format.format(millis / 1000000.0d);
    }

    /** 主线程 Handler（原字段 field24597）。 */
    private static Handler mainHandler;

    /** 投递到主线程（原方法 AesCipher(Runnable)）。 */
    public static void post(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (mainHandler == null) {
            mainHandler = new Handler(Looper.getMainLooper());
        }
        mainHandler.post(runnable);
    }

    /** 清空错误流（原方法 is(InputStream)）。 */
    private static void clear(InputStream input) {
        try {
            readStream(input);
        } catch (Throwable error2) {
            JdStatLogger.b("JDMob.Security.Util", "clearErrorStream error", error2);
        }
    }

    /** 时间戳格式化（原方法 AesCipher(long)）。 */
    public static String formatTime(long timestamp) {
        SimpleDateFormat format = DATE_FORMAT.get();
        if (format == null) {
            format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            DATE_FORMAT.set(format);
        }
        return format.format(Long.valueOf(timestamp));
    }

    /** 是否主线程（原方法 is()）。 */
    public static boolean isMainThread() {
        return Thread.currentThread().getId() == Looper.getMainLooper().getThread().getId();
    }

    /** null→默认值（原方法 AesCipher(Object,String)）。 */
    public static String AesCipher(Object obj, String defaultValue) {
        return obj == null ? defaultValue : String.valueOf(obj);
    }

    /** 命令是否可执行（原方法 is(String)）。 */
    public static boolean is(String command) {
        try {
            execCommand(command);
            return true;
        } catch (IOException unused) {
            return false;
        } catch (Throwable error2) {
            JdStatLogger.a("JDMob.Security.Util", error2);
            return false;
        }
    }

    /** MD5 hex（小写）（原方法 AesCipher(String)）。 */
    public static String AesCipher(String text) {
        char[] hex = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        try {
            MessageDigest digest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
            digest.update(text.getBytes());
            return toHex(digest.digest(), hex);
        } catch (Exception error5) {
            JdStatLogger.b("JDMob.Security.Util", error5.getMessage());
            return null;
        }
    }

    /** 拼接迭代器（原方法 AesCipher(String,Iterable)）。 */
    public static String join(String separator, Iterable<? extends CharSequence> items) {
        if (items == null) {
            return "";
        }
        Iterator<? extends CharSequence> it = items.iterator();
        StringBuffer sb = new StringBuffer();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(separator);
            }
        }
        return sb.toString();
    }

    /** 执行命令 + grep（原方法 AesCipher(String,String)）。 */
    public static String execAndGrep(String command, String pattern) {
        try {
            if (!TextUtils.isEmpty(command) && command.startsWith("cat ")
                    && com.jd.stat.security.JdStatConfigFacade.getInstance().j("getSysFileInfo")) {
                JdStatLogger.a("JDMob.Security.Util", "BaseInfoApi use! BaseInfo.getSysFileInfo cmd="
                        + command + " grep=" + pattern);
                return com.jingdong.sdk.baseinfo.BaseInfo.getSysFileInfo(
                        command.substring(4).trim(), pattern,
                        com.jd.stat.security.JdStatConfigFacade.getInstance().h("getSysFileInfo"));
            }
            if (Build.VERSION.SDK_INT >= 28) {
                return execCommand(new String[]{"/bin/sh", "-CollectionUtils", command + " | grep " + pattern});
            }
            List<String> lines = execLines(command, new LineFilter() {
                @Override
                public boolean AesCipher(String line) {
                    return line.contains(pattern);
                }
            });
            if (lines.size() == 0) {
                return "";
            }
            if (lines.size() == 1) {
                return lines.get(0);
            }
            StringBuilder sb = new StringBuilder();
            Iterator<String> it = lines.iterator();
            while (it.hasNext()) {
                sb.append(it.next());
                sb.append("\n");
            }
            sb.deleteCharAt(sb.length() - 1);
            return sb.toString();
        } catch (Throwable error2) {
            JdStatLogger.b("JDMob.Security.Util", "exeCommandAndGrep error:" + error2.getMessage());
            return "";
        }
    }

    /** 执行命令 + grep 多行（原方法 AesCipher(String,String,int)，SDK≥28 走 sh -CollectionUtils）。 */
    public static List<String> execAndGrepLines(String command, String pattern, int limit) {
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                String output = execCommand(new String[]{"/bin/sh", "-CollectionUtils",
                        command + " | grep " + pattern});
                List<String> lines = new ArrayList<>();
                for (String line : output.split("\n")) {
                    if (!line.isEmpty()) {
                        lines.add(line);
                    }
                }
                return lines;
            }
            final String keyword = pattern;
            return execLines(command, new LineFilter() {
                @Override
                public boolean AesCipher(String line) {
                    return line.contains(keyword);
                }
            });
        } catch (Throwable error2) {
            JdStatLogger.b("JDMob.Security.Util", "exeCommandAndGrepLine error:" + error2.getMessage());
            return new ArrayList<>();
        }
    }

    /** 调用栈字符串（原方法 AesCipher(Throwable,int)）。 */
    public static String stackTrace(Throwable throwable, int start) {
        if (start < 0) {
            start = 0;
        }
        if (throwable == null) {
            throwable = new Throwable();
            start++;
        }
        StackTraceElement[] stack = throwable.getStackTrace();
        StringBuilder sb = new StringBuilder();
        if (stack.length > start) {
            while (start < stack.length) {
                StackTraceElement element = stack[start];
                sb.append(element.getClassName() + "|" + element.getMethodName());
                if (start == Math.min(stack.length - 1, 3)) {
                    break;
                }
                sb.append("|");
                start++;
            }
        }
        return sb.toString();
    }

    /** 安全 callable（原方法 AesCipher(Callable,String)）。 */
    public static String AesCipher(Callable<String> callable, String defaultValue) {
        try {
            return callable.call();
        } catch (Throwable unused) {
            return defaultValue;
        }
    }

    /** 条件拼接（原方法 AesCipher(boolean,String,String)）。 */
    public static String AesCipher(boolean condition, String text, String suffix) {
        if (!condition) {
            return text;
        }
        return text + suffix;
    }

    /** MD5 hex（大写，字节输入）（原方法 AesCipher(byte[])）。 */
    public static String AesCipher(byte[] data) {
        char[] hex = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        try {
            MessageDigest digest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
            digest.update(data);
            return toHex(digest.digest(), hex);
        } catch (Exception unused) {
            return null;
        }
    }

    /** 字节数组 → hex（原方法内部工具）。 */
    private static String toHex(byte[] digest, char[] hex) {
        char[] out = new char[digest.length * 2];
        int i = 0;
        for (byte b : digest) {
            int next = i + 1;
            out[i] = hex[(b >>> 4) & 15];
            i += 2;
            out[next] = hex[b & 15];
        }
        return new String(out);
    }
}
