package com.jd.stat.common.utils;

import com.jd.taronative.utils.TNConstants;
import java.io.ByteArrayOutputStream;
import java.io.PrintWriter;
import java.lang.reflect.Array;

/**
 * JD Stat 日志工具（原混淆类 {@code com.jd.stat.common.utils.JdStatLogger}）。
 *
 * <p>两级开关：
 * <ul>
 *   <li>{@code field24591}（debug）：所有日志的总开关；</li>
 *   <li>{@code field24590}（enabled）：是否真正输出到 System.out。</li>
 * </ul>
 * 日志格式：`[tag] message`（异常附加堆栈）。
 *
 * <p>可读化说明：原字段 field24590/field24591、方法 AesCipher/CryptoUtils/CollectionUtils 已语义化。
 */
public class JdStatLogger {

    /** 是否输出（原 field24590）。 */
    private static boolean enabled = false;

    /** 是否 debug 模式（原 field24591）。 */
    public static boolean debug = false;

    /** 打印对象（原方法 AesCipher(Object)）。 */
    public static void AesCipher(Object obj) {
        if (debug) {
            if (obj != null) {
                obj.toString();
            }
            if (enabled) {
                output("JDMob.Security.JLog", obj == null ? "" : obj.toString(), null);
            }
        }
    }

    /** 打印消息（原方法 CryptoUtils(String)）。 */
    public static void CryptoUtils(String message) {
        if (debug && enabled) {
            output("JDMob.Security.JLog", message, null);
        }
    }

    /** 带 tag 打印（原方法 CollectionUtils(String,String)）。 */
    public static void CollectionUtils(String tag, String message) {
        if (debug && enabled) {
            output(tag, message, null);
        }
    }

    /** 打印消息（原方法 AesCipher(String)）。 */
    public static void AesCipher(String message) {
        if (debug && enabled) {
            output("JDMob.Security.JLog", message, null);
        }
    }

    /** 带 tag 打印（原方法 CryptoUtils(String,String)）。 */
    public static void CryptoUtils(String tag, String message) {
        if (debug && enabled) {
            output(tag, message, null);
        }
    }

    /** 实际输出（原方法 CollectionUtils(String,String,Throwable)）。 */
    private static void output(String tag, String message, Throwable throwable) {
        if (!debug || !enabled) {
            return;
        }
        String text = "" + message;
        if (throwable != null) {
            try {
                ByteArrayOutputStream out = new ByteArrayOutputStream();
                throwable.printStackTrace(new PrintWriter(out));
                text = text + " " + out.toString("UTF-8");
            } catch (Throwable unused) {
                text = text + "Exception parse failed.";
            }
        }
        System.out.println(TNConstants.LEFT_SQUARE_BRACKET + tag + "] " + text);
    }

    /** 打印对象（原方法 AesCipher(String,Object)）。 */
    public static void AesCipher(String tag, Object obj) {
        if (debug) {
            if (obj != null) {
                obj.toString();
            }
            if (enabled) {
                output(tag, obj == null ? "" : obj.toString(), null);
            }
        }
    }

    /** 打印消息 + 异常（原方法 CryptoUtils(String,String,Throwable)）。 */
    public static void CryptoUtils(String tag, String message, Throwable throwable) {
        try {
            if (debug && enabled) {
                output(tag, message, null);
            }
        } catch (Exception error) {
            if (debug) {
                error.printStackTrace();
            }
        }
    }

    /** 带 tag 打印（原方法 AesCipher(String,String)）。 */
    public static void AesCipher(String tag, String message) {
        if (debug && enabled) {
            output(tag, message, null);
        }
    }

    /** 打印异常（原方法 CryptoUtils(String,Throwable)）。 */
    public static void CryptoUtils(String tag, Throwable throwable) {
        if (debug && enabled) {
            output(tag, "", throwable);
        }
    }

    /** 带 tag + 异常（原方法 AesCipher(String,String,Throwable)）。 */
    public static void AesCipher(String tag, String message, Throwable throwable) {
        if (debug && enabled) {
            output(tag, message, throwable);
        }
    }

    /** 可变参数打印（原方法 CryptoUtils(String,Object...)）：数组会展开为 [AesCipher,CryptoUtils,CollectionUtils]。 */
    public static void CryptoUtils(String tag, Object... args) {
        String arrayText;
        if (debug) {
            StringBuilder sb = new StringBuilder();
            for (Object obj : args) {
                if (obj instanceof Throwable) {
                    if (sb.length() > 0) {
                        CryptoUtils(tag, sb.toString());
                        sb = new StringBuilder();
                    }
                    CryptoUtils(tag, (Throwable) obj);
                } else if (obj == null || !obj.getClass().isArray()) {
                    sb.append(obj);
                } else {
                    int length = Array.getLength(obj);
                    if (length == 0) {
                        arrayText = TNConstants.EMPTY_JSON_ARRAY_STR;
                    } else {
                        sb.append(TNConstants.LEFT_SQUARE_BRACKET);
                        for (int i = 0; i < length; i++) {
                            sb.append(Array.get(obj, i));
                            sb.append(",");
                        }
                        sb.deleteCharAt(sb.length() - 1);
                        arrayText = "]";
                    }
                    sb.append(arrayText);
                }
            }
            if (sb.length() > 0) {
                CryptoUtils(tag, sb.toString());
            }
        }
    }

    /** 打印异常（原方法 AesCipher(String,Throwable)）。 */
    public static void AesCipher(String tag, Throwable throwable) {
        if (debug && enabled) {
            output(tag, "", throwable);
        }
    }

    /** 设置是否输出（原方法 CryptoUtils(boolean)）。 */
    public static void CryptoUtils(boolean value) {
        enabled = value;
    }

    /** 可变参数打印（原方法 AesCipher(String,Object...)）。 */
    public static void AesCipher(String tag, Object... args) {
        String arrayText;
        if (debug) {
            StringBuilder sb = new StringBuilder();
            for (Object obj : args) {
                if (obj instanceof Throwable) {
                    if (sb.length() > 0) {
                        AesCipher(tag, sb.toString());
                        sb = new StringBuilder();
                    }
                    AesCipher(tag, (Throwable) obj);
                } else if (obj == null || !obj.getClass().isArray()) {
                    sb.append(obj);
                } else {
                    int length = Array.getLength(obj);
                    if (length == 0) {
                        arrayText = TNConstants.EMPTY_JSON_ARRAY_STR;
                    } else {
                        sb.append(TNConstants.LEFT_SQUARE_BRACKET);
                        for (int i = 0; i < length; i++) {
                            sb.append(Array.get(obj, i));
                            sb.append(",");
                        }
                        sb.deleteCharAt(sb.length() - 1);
                        arrayText = "]";
                    }
                    sb.append(arrayText);
                }
            }
            if (sb.length() > 0) {
                AesCipher(tag, sb.toString());
            }
        }
    }

    /** 设置 debug 模式（原方法 AesCipher(boolean)）。 */
    public static void AesCipher(boolean value) {
        debug = value;
    }
}
