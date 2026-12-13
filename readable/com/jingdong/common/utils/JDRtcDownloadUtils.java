package com.jingdong.common.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.jd.lib.makeup.InitHelper;
import com.jingdong.common.face.ARConfigInfo;
import com.jingdong.common.face.ApiCallback;
import com.jingdong.common.face.FaceHelper;
import com.jingdong.common.network.HttpGroupUtils;
import com.jingdong.jdsdk.config.Configuration;
import com.jingdong.jdsdk.network.toolbox.HttpError;
import com.jingdong.jdsdk.network.toolbox.HttpGroup;
import com.jingdong.jdsdk.network.toolbox.HttpResponse;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import com.jingdong.jdsdk.utils.JSONObjectProxy;
import com.jingdong.jdsdk.utils.JsonEncryptUtil;
import com.jingdong.pdj.libcore.utils.HourlyGoAddressHelper;
import com.jingdong.sdk.oklog.OKLog;
import java.io.File;
import java.lang.reflect.Method;
import java.util.Observable;
import java.util.Observer;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/utils/JDRtcDownloadUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（16 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>deleteDir</code></td><td>1</td></tr>
 * <tr><td>2</td><td>private</td><td><code>deleteFiles</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>downloadFaceSdk</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>onFailure</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>onResponse</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>update</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getArConfig</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getFaceRootPath</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getMd5FromSp</code></td><td>1</td></tr>
 * <tr><td>10</td><td>private</td><td><code>getSharedPreferences</code></td><td>1</td></tr>
 * <tr><td>11</td><td>private</td><td><code>is64BitImpl</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>saveMd5Sp</code></td><td>2</td></tr>
 * <tr><td>13</td><td>private</td><td><code>startRequest</code></td><td>3</td></tr>
 * <tr><td>14</td><td>public</td><td><code>onEnd</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>onError</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>onReady</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDRtcDownloadUtils {
    private static final String TAG = "JDRtcDownloadUtils";
    private static boolean isLoading = false;

    public static boolean deleteDir(String text2) {
        File file = new File(text2);
        if (file.exists() && file.isDirectory()) {
            return deleteFiles(file);
        }
        return false;
    }

    private static boolean deleteFiles(File file) {
        File[] fileArrListFiles;
        if (!file.exists()) {
            return false;
        }
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                if (!deleteFiles(file2)) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    public static void downloadFaceSdk(final Context context, final Observer observer) {
        try {
            if (isLoading) {
                return;
            }
            isLoading = true;
            getArConfig(new ApiCallback<ARConfigInfo>() { // from class: com.jingdong.common.utils.JDRtcDownloadUtils.1
                @Override // com.jingdong.common.face.ApiCallback
                public void onFailure(Exception exc) {
                    OKLog.d(JDRtcDownloadUtils.TAG, "face-cover-sdk------------getArConfig-----onFailure");
                    boolean unused = JDRtcDownloadUtils.isLoading = false;
                    exc.printStackTrace();
                }

                @Override // com.jingdong.common.face.ApiCallback
                public void onResponse(ARConfigInfo aRConfigInfo) {
                    if (aRConfigInfo != null) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("face-cover-sdk------------getArConfig-----onResponse url = ");
                        sb2.append(aRConfigInfo.getJd_url_android());
                        sb2.append(" md5 = ");
                        sb2.append(aRConfigInfo.getJd_md5_android());
                        final String jd_md5_android = aRConfigInfo.getJd_md5_android();
                        String md5FromSp = JDRtcDownloadUtils.getMd5FromSp(context);
                        if (TextUtils.isEmpty(jd_md5_android) || jd_md5_android.equalsIgnoreCase(md5FromSp)) {
                            return;
                        }
                        try {
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append("face-cover-sdk------------deleteDir-----getFaceRootPath = ");
                            sb3.append(JDRtcDownloadUtils.getFaceRootPath(context));
                            JDRtcDownloadUtils.deleteDir(JDRtcDownloadUtils.getFaceRootPath(context));
                        } catch (Throwable error2) {
                            error2.printStackTrace();
                        }
                        FaceHelper.downloadRtc(context, aRConfigInfo.getJd_url_android(), aRConfigInfo.getJd_md5_android(), new Observer() { // from class: com.jingdong.common.utils.JDRtcDownloadUtils.1.1
                            @Override // java.util.Observer
                            public void update(Observable observable, Object obj) {
                                Observer observer2;
                                try {
                                    double dDoubleValue = ((Double) obj).doubleValue();
                                    if (dDoubleValue < HourlyGoAddressHelper.ADDRESS_INVALID) {
                                        boolean unused = JDRtcDownloadUtils.isLoading = false;
                                        observer2 = observer;
                                        if (observer2 == null) {
                                            return;
                                        }
                                    } else {
                                        if (dDoubleValue < 1.0d) {
                                            return;
                                        }
                                        JDRtcDownloadUtils.saveMd5Sp(context, jd_md5_android);
                                        boolean unused2 = JDRtcDownloadUtils.isLoading = false;
                                        observer2 = observer;
                                        if (observer2 == null) {
                                            return;
                                        }
                                    }
                                    observer2.update(observable, obj);
                                } catch (Throwable error3) {
                                    error3.printStackTrace();
                                }
                            }
                        });
                    }
                }
            });
        } catch (Throwable error2) {
            error2.printStackTrace();
        }
    }

    public static void getArConfig(ApiCallback<ARConfigInfo> apiCallback) {
        JSONObject json2 = new JSONObject();
        try {
            json2.put("mfSdkVersion", "13.0.2");
            json2.put("preload", 1);
            json2.put("jdSdkVersion", "1.1.6");
            json2.put(JsonEncryptUtil.ENC_REDUNDANCY_PARAM_VALUE, "1.0");
            json2.put("isGoogle", is64BitImpl() ? 1 : 0);
            startRequest("arGetConfig", json2, apiCallback);
        } catch (JSONException error11) {
            error11.printStackTrace();
            if (apiCallback != null) {
                apiCallback.onFailure(error11);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getFaceRootPath(Context context) {
        File filesDir;
        if (context == null || (filesDir = context.getFilesDir()) == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(filesDir.getAbsolutePath());
        String text2 = File.separator;
        sb2.append(text2);
        sb2.append("makeupsdk");
        sb2.append(text2);
        sb2.append("jdfacetracker");
        sb2.append(text2);
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getMd5FromSp(Context context) {
        SharedPreferences sharedPreferences = getSharedPreferences(context);
        return sharedPreferences == null ? "" : sharedPreferences.getString(InitHelper.FACETRACKER_SOURCE_MD5_SP, "");
    }

    private static SharedPreferences getSharedPreferences(Context context) {
        if (context == null) {
            return null;
        }
        return context.getSharedPreferences("jdAndroidClient-arvr", 0);
    }

    private static boolean is64BitImpl() {
        Object objInvoke;
        Method declaredMethod;
        Object objInvoke2;
        try {
            Class<?> cls = Class.forName("dalvik.system.VMRuntime");
            Method declaredMethod2 = cls.getDeclaredMethod("getRuntime", null);
            if (declaredMethod2 == null || (objInvoke = declaredMethod2.invoke(null, null)) == null || (declaredMethod = cls.getDeclaredMethod("is64Bit", null)) == null || (objInvoke2 = declaredMethod.invoke(objInvoke, null)) == null) {
                return false;
            }
            return Boolean.parseBoolean(objInvoke2.toString());
        } catch (Exception error11) {
            error11.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void saveMd5Sp(Context context, String text2) {
        SharedPreferences sharedPreferences = getSharedPreferences(context);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putString(InitHelper.FACETRACKER_SOURCE_MD5_SP, text2).apply();
        }
    }

    private static void startRequest(final String text2, JSONObject json2, final ApiCallback apiCallback) {
        HttpSetting httpSetting;
        HttpSetting httpSetting2 = null;
        try {
            httpSetting = new HttpSetting();
            try {
                httpSetting.setFunctionId(text2);
                httpSetting.setPost(false);
                httpSetting.setReferer("arvision.jd.com");
                httpSetting.setHost(Configuration.getCommonNewHost());
                httpSetting.setJsonParams(json2);
                httpSetting.setIncompatibleWithOkHttp(true);
                httpSetting.setListener(new HttpGroup.OnCommonListener() { // from class: com.jingdong.common.utils.JDRtcDownloadUtils.2
                    @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnEndListener
                    public void onEnd(HttpResponse httpResponse) {
                        if (apiCallback != null) {
                            try {
                                JSONObjectProxy json22 = httpResponse.getJSONObject();
                                json22.put("functionId", text2);
                                apiCallback.onEnd(json22);
                            } catch (Exception error11) {
                                error11.printStackTrace();
                            }
                        }
                    }

                    @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnErrorListener
                    public void onError(HttpError httpError) {
                        ApiCallback apiCallback2 = apiCallback;
                        if (apiCallback2 != null) {
                            apiCallback2.onFailure(new Exception(httpError.toString()));
                        }
                    }

                    @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnReadyListener
                    public void onReady(HttpGroup.HttpSettingParams httpSettingParams) {
                    }
                });
            } catch (Exception error11) {
                error = error11;
                httpSetting2 = httpSetting;
                error.printStackTrace();
                if (apiCallback != null) {
                    apiCallback.onFailure(new Exception(error.toString()));
                }
                httpSetting = httpSetting2;
            }
        } catch (Exception error12) {
            error = error12;
        }
        if (httpSetting != null) {
            HttpGroupUtils.getHttpGroupaAsynPool().add(httpSetting);
        }
    }
}
