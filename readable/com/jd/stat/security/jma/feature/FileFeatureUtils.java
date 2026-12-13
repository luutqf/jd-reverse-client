package com.jd.stat.security.jma.feature;

import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Iterator;
import java.util.LinkedList;

/**
 * 文件特征读取工具（原混淆类 {@code com.jd.stat.security.jma.feature.FileFeatureUtils}）。
 *
 * <p>用于 root/模拟器/Xposed 等检测时读取系统文件：
 * <ul>
 *   <li>{@link #getFileIs2(File)}：读第一行（trim）；</li>
 *   <li>{@link #getFileIsRead(String)}：文件是否可读；</li>
 *   <li>{@link #read2(String)}：读全文（行拼接）；</li>
 *   <li>{@link #getFileIs2(String)}：文件是否存在；</li>
 *   <li>{@link #getFileIs2(String,String)} / {@link #getFileIs2(String,String[])}：文件是否包含关键字。</li>
 * </ul>
 */
public class FileFeatureUtils {

    /** 读第一行（原方法 getFileIs2(File)）。 */
    public static String getFileIs2(File file) throws Throwable {
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
            String line = reader.readLine();
            if (line == null) {
                reader.close();
                return null;
            }
            String text = line.trim();
            reader.close();
            return text;
        } finally {
            if (reader != null) {
                reader.close();
            }
        }
    }

    /** 文件是否可读（原方法 getFileIsRead(String)）。 */
    public static boolean getFileIsRead(String path) {
        File file = new File(path);
        if (file.exists()) {
            return file.canRead();
        }
        return false;
    }

    /** 读全文（原方法 read2(String)）。 */
    public static String read2(String path) {
        StringBuilder sb = new StringBuilder();
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new InputStreamReader(new FileInputStream(new File(path))));
            while (true) {
                String line = reader.readLine();
                if (line == null) {
                    com.jd.stat.common.utils.JdStatUtils.a((Closeable) reader);
                    return sb.toString();
                }
                sb.append(line);
                sb.append("\\n");
            }
        } catch (Throwable error2) {
            return sb.toString();
        }
    }

    /** 静默关闭（原方法 getFileIs2(Closeable)）。 */
    public static void getFileIs2(Closeable closeable) {
        com.jd.stat.common.utils.JdStatUtils.is(closeable);
    }

    /** 文件是否存在（原方法 getFileIs2(String)）。 */
    public static boolean getFileIs2(String path) {
        try {
            return new File(path).exists();
        } catch (Throwable unused) {
            return false;
        }
    }

    /** 文件是否包含关键字（原方法 getFileIs2(String,String)）。 */
    public static boolean getFileIs2(String path, String keyword) throws IOException {
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new InputStreamReader(new FileInputStream(new File(path))));
            while (true) {
                String line = reader.readLine();
                if (line == null) {
                    return false;
                }
                if (line.contains(keyword)) {
                    return true;
                }
            }
        } finally {
            getFileIs2(reader);
        }
    }

    /** 文件是否包含任一关键字（原方法 getFileIs2(String,String[])）。 */
    public static boolean getFileIs2(String path, String[] keywords) throws IOException {
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new InputStreamReader(new FileInputStream(new File(path))));
            while (true) {
                String line = reader.readLine();
                if (line == null) {
                    return false;
                }
                for (String keyword : keywords) {
                    if (line.contains(keyword)) {
                        return true;
                    }
                }
            }
        } finally {
            getFileIs2(reader);
        }
    }
}
