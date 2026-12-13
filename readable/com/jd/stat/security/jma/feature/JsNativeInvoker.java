package com.jd.stat.security.jma.feature;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/**
 * JS → native 方法调用器（原混淆类 {@code com.jd.stat.security.jma.feature.JsNativeInvoker}，JIVF）。
 *
 * <p>JS 通过 `jma.invoke({method, args})` 调用本类方法；args 类型映射：
 * <ul>
 *   <li>type 4 → String（{@code V8Object.getString}）；</li>
 *   <li>type 5 → V8Array → String[]（逐元素 get）；</li>
 *   <li>其他 → 原样取值。</li>
 * </ul>
 *
 * <p><FeatureGroupAdapter>可调用方法表</FeatureGroupAdapter>：
 * <table border="1">
 *   <tr><th>method</th><th>参数</th><th>返回</th></tr>
 *   <tr><td>searchInTextFile</td><td>(path, String[] keywords)</td><td>boolean</td></tr>
 *   <tr><td>fileExist</td><td>(path)</td><td>boolean</td></tr>
 *   <tr><td>nativeGetProp</td><td>(String[] props)</td><td>prop##prop##…</td></tr>
 *   <tr><td>checkCommandExist</td><td>(cmd)</td><td>boolean</td></tr>
 *   <tr><td>exeCommandAndGrep</td><td>(cmd, pattern)</td><td>输出字符串</td></tr>
 *   <tr><td>exeCommandAndGrepLine</td><td>(cmd, pattern, limit)</td><td>行##行##…</td></tr>
 * </table>
 *
 * <p>可读化说明：原方法 FeatureGroupAdapterDelegate(V8Object) 已语义化为 {@link #FeatureGroupAdapterDelegate(V8ObjectWrapper)}。
 */
public class JsNativeInvoker {

    /** JS 调用入口（原方法 FeatureGroupAdapterDelegate(FeatureProvider)）。 */
    public static String FeatureGroupAdapterDelegate(com.jd.stat.security.v8.V8ObjectWrapper env) {
        com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.JIVF", "jmaInvoke coming!");
        Object result = "";
        if (env == null) {
            return "";
        }
        try {
            com.jd.stat.security.v8.V8ObjectWrapper argsObject = null;
            String method = null;
            for (String key : env.a()) {
                if (key.equals("method")) {
                    method = env.d("method");
                } else if (key.equals("args")) {
                    argsObject = env.c("args");
                }
            }
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.JIVF", "jmaInvoke methodStr : " + method);
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.JIVF", "jmaInvoke args : " + argsObject);
            ArrayList<Object> args = new ArrayList<>();
            if (argsObject != null) {
                for (String key : argsObject.a()) {
                    com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.JIVF", "jmaInvoke key : " + key);
                    int type = argsObject.e(key);
                    com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.JIVF", "jmaInvoke type : " + type);
                    if (type != 4) {
                        if (type != 5) {
                            Object value = argsObject.a(key);
                            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.JIVF",
                                    "jmaInvoke value is of other type");
                            args.add(value);
                        } else {
                            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.JIVF",
                                    "jmaInvoke value is V8Array");
                            com.jd.stat.security.v8.V8ArrayWrapper array = argsObject.b(key);
                            int length = array.b();
                            String[] values = new String[length];
                            for (int i = 0; i < length; i++) {
                                values[i] = array.b(i);
                            }
                            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.JIVF",
                                    "jmaInvoke type arr : " + Arrays.toString(values));
                            args.add(values);
                        }
                        com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.JIVF",
                                "jmaInvoke value : " + args.get(args.size() - 1));
                    } else {
                        String value = argsObject.d(key);
                        com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.JIVF",
                                "jmaInvoke value is String");
                        args.add(value);
                        com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.JIVF",
                                "jmaInvoke value : " + value);
                    }
                }
            }
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.JIVF",
                    "jmaInvoke all arr : " + Arrays.toString(args.toArray()));

            if ("searchInTextFile".equals(method)) {
                if (args.size() == 2) {
                    boolean found = FileFeatureUtils.getFileIs2((String) args.get(0),
                            (String[]) args.get(1));
                    result = Boolean.valueOf(found);
                }
            } else if ("fileExist".equals(method)) {
                if (args.size() == 1) {
                    result = Boolean.valueOf(FileFeatureUtils.getFileIs2((String) args.get(0)));
                }
            } else if ("nativeGetProp".equals(method)) {
                if (args.size() == 1) {
                    StringBuilder sb = new StringBuilder();
                    for (String prop : (String[]) args.get(0)) {
                        sb.append(com.jd.stat.common.DeviceEnvironmentInfo.getQEMUSOCKETPut(prop));
                        sb.append("##");
                    }
                    result = sb.substring(0, sb.length() - 2);
                }
            } else if ("checkCommandExist".equals(method)) {
                if (args.size() == 1) {
                    result = Boolean.valueOf(
                            com.jd.stat.common.utils.JdStatUtils.is((String) args.get(0)));
                }
            } else if ("exeCommandAndGrep".equals(method)) {
                if (args.size() == 2) {
                    result = com.jd.stat.common.utils.JdStatUtils.execAndGrep(
                            (String) args.get(0), (String) args.get(1));
                }
            } else if ("exeCommandAndGrepLine".equals(method)) {
                if (args.size() == 3) {
                    StringBuilder sb = new StringBuilder();
                    List<String> lines = com.jd.stat.common.utils.JdStatUtils.execAndGrepLines(
                            (String) args.get(0), (String) args.get(1),
                            ((Integer) args.get(2)).intValue());
                    if (lines != null && !lines.isEmpty()) {
                        for (Iterator<String> it = lines.iterator(); it.hasNext(); ) {
                            sb.append(it.next());
                            sb.append("##");
                        }
                    }
                    result = sb.length() >= 2 ? sb.substring(0, sb.length() - 2) : "";
                }
            } else {
                return "";
            }
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.JIVF", "jmaInvoke result : " + result);
            return String.valueOf(result);
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.JIVF", error2);
            return "FeatureCollector";
        }
    }
}
