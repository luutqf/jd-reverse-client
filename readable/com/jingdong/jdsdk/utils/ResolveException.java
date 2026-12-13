package com.jingdong.jdsdk.utils;

import com.jd.lib.corecomponent.cartcheckout.utis.CartConst;
import com.taro.core.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.io.PrintWriter;
import java.io.StringWriter;

/**
 * 逆向注释：`com/jingdong/jdsdk/utils/ResolveException.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>AesCipher</code></td><td>3</td></tr>
 * <tr><td>2</td><td>private</td><td><code>CryptoUtils</code></td><td>3</td></tr>
 * <tr><td>3</td><td>public</td><td><code>resolve</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class ResolveException {

    /* JADX INFO: renamed from: AesCipher, reason: collision with root package name */
    private static int intField24 = 7;

    private static void AesCipher(int index, StackTraceElement[] stackTraceElementArr, StringBuffer stringBuffer) {
        stringBuffer.append(stackTraceElementArr[index].getClassName() + CartConst.CART_STRING_SPLIT_DOT + stackTraceElementArr[index].getMethodName() + "(" + stackTraceElementArr[index].getLineNumber() + ")\n");
    }

    private static void CryptoUtils(Throwable error2, StringBuffer stringBuffer, boolean flag) {
        if (error2 == null || stringBuffer == null) {
            return;
        }
        stringBuffer.append("\n---" + error2.toString() + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        StackTraceElement[] stackTrace = error2.getStackTrace();
        if (error2.getCause() == null) {
            for (int index = 0; index < stackTrace.length; index++) {
                AesCipher(index, stackTrace, stringBuffer);
            }
            return;
        }
        int length = stackTrace.length;
        int index12 = intField24;
        if (length > index12) {
            length = index12;
        }
        for (int index13 = 0; index13 < length; index13++) {
            AesCipher(index13, stackTrace, stringBuffer);
        }
        CryptoUtils(error2.getCause(), stringBuffer, false);
    }

    public static String resolve(Throwable error2) {
        try {
            StringBuffer stringBuffer = new StringBuffer();
            CryptoUtils(error2, stringBuffer, true);
            return stringBuffer.toString();
        } catch (Exception error11) {
            StringWriter stringWriter = new StringWriter();
            error11.printStackTrace(new PrintWriter(stringWriter));
            return stringWriter.toString();
        }
    }
}
