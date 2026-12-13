package com.jingdong.common.utils;

import android.content.Context;
import com.jingdong.app.mall.privacy.JDPrivacyAgreeEvent;
import com.jingdong.common.web.IRouterParams;
import com.jingdong.jdma.minterface.AppMode;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.mta.JDMtaUtils;
import com.jingdong.sdk.oklog.OKLog;
import de.greenrobot.event.EventBus;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/utils/JDPrivacyHelper.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（10 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getPrivacyOfficialName</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getPrivacyUri</code></td><td>0</td></tr>
 * <tr><td>3</td><td>private</td><td><code>getValueFromFile</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>isAcceptPrivacy</code></td><td>1</td></tr>
 * <tr><td>5</td><td>private</td><td><code>loadPrivacyState</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>privacyState</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>privacyUri</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>savePrivacy</code></td><td>2</td></tr>
 * <tr><td>9</td><td>private</td><td><code>savePrivacyStateForH5</code></td><td>1</td></tr>
 * <tr><td>10</td><td>private</td><td><code>saveValueToFile</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDPrivacyHelper {
    private static final String FILE_NAME_PRIVACY = "jdPrivacyState";
    private static final String KEY_PRIVACY_STATUS = "privacy_has_show";
    private static final String PRIVACY_POLICY_OFFICIAL_NAME_1 = "《京东隐私政策》";
    private static final String PRIVACY_POLICY_OFFICIAL_NAME_2 = "《京东基本功能隐私政策》";
    private static final String PRIVACY_URL_DEBUG = "https://pro.m.jd.com/mall/active/4M9iBnt9U3KxUacwiRhHgP3BnRp1/index.html";
    private static final String PRIVACY_URL_RELEASE = "https://in.m.jd.com/help/app/private_policy.html";
    private static final String SP_NAME_PRIVACY = "privacy";
    private static volatile boolean sHasLoadedState;
    private static volatile boolean sIsAcceptPrivacy;

    public static String getPrivacyOfficialName() {
        try {
            return JdSdk.getInstance().getApplicationContext().getString(ch0.e.f3885h);
        } catch (Throwable unused) {
            return PRIVACY_POLICY_OFFICIAL_NAME_1;
        }
    }

    public static String getPrivacyUri() {
        return JdSdk.getInstance().getPrivacyOffLineStatus() ? PRIVACY_URL_DEBUG : "https://in.m.jd.com/help/app/private_policy.html";
    }

    private static String getValueFromFile(File file) {
        BufferedReader bufferedReader = null;
        if (file == null || !file.exists()) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
                while (true) {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            break;
                        }
                        sb2.append(line);
                    } catch (Throwable error2) {
                        error = error2;
                        bufferedReader = bufferedReader2;
                        try {
                            error.printStackTrace();
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            return sb2.toString().trim();
                        } catch (Throwable error3) {
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException error11) {
                                    error11.printStackTrace();
                                }
                            }
                            throw error3;
                        }
                    }
                }
                bufferedReader2.close();
            } catch (IOException error12) {
                error12.printStackTrace();
            }
        } catch (Throwable error4) {
            error = error4;
        }
        return sb2.toString().trim();
    }

    public static synchronized boolean isAcceptPrivacy(Context context) {
        if (context == null) {
            return false;
        }
        try {
            if (!sHasLoadedState) {
                loadPrivacyState(context);
            }
            if (OKLog.D) {
                OKLog.d("JDPrivacyHelper", "user privacy result : " + sIsAcceptPrivacy);
            }
            return sIsAcceptPrivacy;
        } catch (Throwable error2) {
            throw error2;
        }
    }

    private static void loadPrivacyState(Context context) {
        if (sIsAcceptPrivacy) {
            sHasLoadedState = true;
            return;
        }
        File file = new File(context.getFilesDir(), FILE_NAME_PRIVACY);
        if (file.exists() && file.isFile()) {
            sIsAcceptPrivacy = Boolean.parseBoolean(getValueFromFile(file));
        } else {
            sIsAcceptPrivacy = context.getSharedPreferences(SP_NAME_PRIVACY, 0).getBoolean(KEY_PRIVACY_STATUS, false);
            saveValueToFile(String.valueOf(sIsAcceptPrivacy), file);
        }
        if (sIsAcceptPrivacy || ProcessUtil.isMainProcess()) {
            sHasLoadedState = true;
        }
    }

    public static JSONObject privacyState(IRouterParams iRouterParams) {
        JSONObject json2 = new JSONObject();
        if (iRouterParams == null) {
            return json2;
        }
        try {
            json2 = new JSONObject(iRouterParams.getRouterParam());
        } catch (JSONException error11) {
            error11.printStackTrace();
        }
        if (json2.length() == 0) {
            try {
                json2.put(FILE_NAME_PRIVACY, isAcceptPrivacy(JdSdk.getInstance().getApplicationContext()) ? "1" : "0");
            } catch (JSONException unused) {
            }
        } else if (!sIsAcceptPrivacy) {
            savePrivacyStateForH5(json2);
        }
        return json2;
    }

    public static String privacyUri(IRouterParams iRouterParams) {
        return getPrivacyUri();
    }

    public static void savePrivacy(Context context, boolean flag) {
        if (sIsAcceptPrivacy != flag) {
            sIsAcceptPrivacy = flag;
            if (sIsAcceptPrivacy || ProcessUtil.isMainProcess()) {
                sHasLoadedState = true;
            }
            if (context != null) {
                context.getSharedPreferences(SP_NAME_PRIVACY, 0).edit().putBoolean(KEY_PRIVACY_STATUS, flag).commit();
            }
            if (OKLog.D) {
                OKLog.d("JDPrivacyHelper", "savePrivacy result : " + flag);
            }
            saveValueToFile(String.valueOf(flag), new File(context.getFilesDir(), FILE_NAME_PRIVACY));
        }
    }

    private static void savePrivacyStateForH5(JSONObject json2) {
        if (json2 != null && json2.has(FILE_NAME_PRIVACY) && "1".equals(json2.optString(FILE_NAME_PRIVACY))) {
            try {
                savePrivacy(JdSdk.getInstance().getApplicationContext(), true);
                EventBus.getDefault().post(new JDPrivacyAgreeEvent());
                JDMtaUtils.setAppMode(AppMode.NORMAL);
                JMAUtils.privacyOn();
                JDSecUtils.report("privicyON", null);
                gs.a.l("privicyON", null);
            } catch (Exception unused) {
            }
        }
    }

    private static void saveValueToFile(String text, File file) {
        if (file == null) {
            return;
        }
        FileWriter fileWriter = null;
        try {
            try {
                if (!file.exists()) {
                    file.createNewFile();
                }
                FileWriter fileWriter2 = new FileWriter(file);
                try {
                    fileWriter2.write(text);
                    fileWriter2.close();
                } catch (Throwable error2) {
                    error = error2;
                    fileWriter = fileWriter2;
                    try {
                        error.printStackTrace();
                        if (fileWriter == null) {
                        } else {
                            fileWriter.close();
                        }
                    } catch (Throwable error3) {
                        if (fileWriter != null) {
                            try {
                                fileWriter.close();
                            } catch (IOException error11) {
                                error11.printStackTrace();
                            }
                        }
                        throw error3;
                    }
                }
            } catch (Throwable error4) {
                error = error4;
            }
        } catch (IOException error12) {
            error12.printStackTrace();
        }
    }
}
