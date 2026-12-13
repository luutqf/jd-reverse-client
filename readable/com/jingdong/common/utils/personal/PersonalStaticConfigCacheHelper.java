package com.jingdong.common.utils.personal;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.jingdong.common.impl.UtilFactory;
import com.jingdong.common.protocol.ParserModule;
import com.jingdong.common.protocol.parse.IJsonParse;
import com.jingdong.common.tnhelper.helper.TNCommBridge;
import com.jingdong.common.utils.PersonalNetDataManager;
import com.jingdong.common.utils.PersonalSwitchManager;
import com.jingdong.common.utils.RxUtil;
import com.jingdong.common.utils.rx.internal.schedulers.IOSchedulers;
import com.jingdong.common.utils.wm.PersonalWMUtils;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.utils.Md5Encrypt;
import com.jingdong.sdk.jdcrashreport.JdCrashReport;
import com.jingdong.sdk.oklog.OKLog;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;
import rx.Observable;
import rx.Subscriber;
import rx.schedulers.Schedulers;

/**
 * 逆向注释：`com/jingdong/common/utils/personal/PersonalStaticConfigCacheHelper.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`jsonString`、`menuTimeStamp`。
 *
 * <h3>成员方法（13 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>convertStreamToString</code></td><td>0</td></tr>
 * <tr><td>2</td><td>private</td><td><code>createFileName</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>doSave</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getCache</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getCacheObservable</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>call</code></td><td>1</td></tr>
 * <tr><td>7</td><td>private</td><td><code>getParentCacheDir</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>handleCacheBean</code></td><td>0</td></tr>
 * <tr><td>9</td><td>private</td><td><code>handleGetCacheSubscription</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>onCompleted</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>onError</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>onNext</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>isJSONValid</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class PersonalStaticConfigCacheHelper {
    private static final String CHILD_DIR = "personal";
    private static final String FILE_NAME = "static_config";
    private static final String TAG = "PersonalStaticConfigCacheHelper";
    private static final int TIME_OUT = 3;

    public static class CacheBean {
        public final String jsonString;
        public final String menuTimeStamp;

        public CacheBean(String text2, String text22) {
            this.jsonString = text2;
            this.menuTimeStamp = text22;
        }
    }

    public interface GetCacheCallback {
        void onGetCache(@Nullable String text2, @Nonnull String text22);
    }

    @NonNull
    public static synchronized String convertStreamToString() {
        FileInputStream fileInputStream = null;
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(getParentCacheDir());
            String text2 = File.separator;
            sb2.append(text2);
            sb2.append("personal");
            sb2.append(text2);
            sb2.append(createFileName(FILE_NAME));
            File file = new File(sb2.toString());
            if (!file.exists()) {
                if (PersonalWMUtils.isWmAPP()) {
                    return PlatformLocalStaticConfig.WM_STATIC_CONFIG;
                }
                if (PersonalWMUtils.isDjAPP()) {
                    return PlatformLocalStaticConfig.DJ_STATIC_CONFIG;
                }
                return PersonalWMUtils.isTjAPP() ? PlatformLocalStaticConfig.TJ_STATIC_CONFIG : PlatformLocalStaticConfig.STATIC_CONFIG;
            }
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                byte[] bytes = new byte[fileInputStream2.available()];
                fileInputStream2.read(bytes);
                fileInputStream2.close();
                String text22 = new String(bytes, "UTF-8");
                if (OKLog.D) {
                    try {
                        OKLog.d(TAG, String.format("convertStreamToString:%s ", text22));
                    } catch (Throwable error2) {
                        error = error2;
                        fileInputStream = fileInputStream2;
                        try {
                            if (OKLog.D) {
                                OKLog.d(TAG, String.format("convertStreamToString onError:%s ", error));
                            }
                            JdCrashReport.postCaughtException(new IllegalArgumentException("PersonalStaticConfigCacheHelper convertStreamToString: ", error));
                            if (PersonalWMUtils.isWmAPP()) {
                                if (fileInputStream != null) {
                                    try {
                                        fileInputStream.close();
                                    } catch (IOException error11) {
                                        if (OKLog.D) {
                                            OKLog.d(TAG, String.format("convertStreamToString onError:%s ", error11));
                                        }
                                    }
                                }
                                return PlatformLocalStaticConfig.WM_STATIC_CONFIG;
                            }
                            if (PersonalWMUtils.isDjAPP()) {
                                if (fileInputStream != null) {
                                    try {
                                        fileInputStream.close();
                                    } catch (IOException error12) {
                                        if (OKLog.D) {
                                            OKLog.d(TAG, String.format("convertStreamToString onError:%s ", error12));
                                        }
                                    }
                                }
                                return PlatformLocalStaticConfig.DJ_STATIC_CONFIG;
                            }
                            if (PersonalWMUtils.isTjAPP()) {
                                if (fileInputStream != null) {
                                    try {
                                        fileInputStream.close();
                                    } catch (IOException error13) {
                                        if (OKLog.D) {
                                            OKLog.d(TAG, String.format("convertStreamToString onError:%s ", error13));
                                        }
                                    }
                                }
                                return PlatformLocalStaticConfig.TJ_STATIC_CONFIG;
                            }
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException error14) {
                                    if (OKLog.D) {
                                        OKLog.d(TAG, String.format("convertStreamToString onError:%s ", error14));
                                    }
                                }
                            }
                            return PlatformLocalStaticConfig.STATIC_CONFIG;
                        } catch (Throwable error3) {
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException error15) {
                                    if (OKLog.D) {
                                        OKLog.d(TAG, String.format("convertStreamToString onError:%s ", error15));
                                    }
                                }
                            }
                            throw error3;
                        }
                    }
                }
                if (isJSONValid(text22)) {
                    try {
                        fileInputStream2.close();
                    } catch (IOException error16) {
                        if (OKLog.D) {
                            OKLog.d(TAG, String.format("convertStreamToString onError:%s ", error16));
                        }
                    }
                    return text22;
                }
                if (PersonalWMUtils.isWmAPP()) {
                    try {
                        fileInputStream2.close();
                    } catch (IOException error17) {
                        if (OKLog.D) {
                            OKLog.d(TAG, String.format("convertStreamToString onError:%s ", error17));
                        }
                    }
                    return PlatformLocalStaticConfig.WM_STATIC_CONFIG;
                }
                if (PersonalWMUtils.isDjAPP()) {
                    try {
                        fileInputStream2.close();
                    } catch (IOException error18) {
                        if (OKLog.D) {
                            OKLog.d(TAG, String.format("convertStreamToString onError:%s ", error18));
                        }
                    }
                    return PlatformLocalStaticConfig.DJ_STATIC_CONFIG;
                }
                if (PersonalWMUtils.isTjAPP()) {
                    try {
                        fileInputStream2.close();
                    } catch (IOException error19) {
                        if (OKLog.D) {
                            OKLog.d(TAG, String.format("convertStreamToString onError:%s ", error19));
                        }
                    }
                    return PlatformLocalStaticConfig.TJ_STATIC_CONFIG;
                }
                try {
                    fileInputStream2.close();
                } catch (IOException error21) {
                    if (OKLog.D) {
                        OKLog.d(TAG, String.format("convertStreamToString onError:%s ", error21));
                    }
                }
                return PlatformLocalStaticConfig.STATIC_CONFIG;
            } catch (Throwable error4) {
                error = error4;
            }
            throw error;
        } catch (Throwable error5) {
            error = error5;
        }
    }

    private static String createFileName(String text2) {
        return Md5Encrypt.md5(text2) + ".json";
    }

    public static synchronized void doSave(String text2) {
        File file;
        String text22;
        String text3;
        String strCreateFileName = createFileName(FILE_NAME);
        FileOutputStream fileOutputStream = null;
        try {
            file = new File(getParentCacheDir(), "personal");
            try {
                if (!file.exists()) {
                    file.mkdirs();
                }
            } catch (Exception error11) {
                error6 = error11;
                if (OKLog.E) {
                    OKLog.e(TAG, "doSave get error: ", error6);
                }
            }
        } catch (Exception error12) {
            error6 = error12;
            file = null;
        }
        try {
            if (file == null) {
                return;
            }
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file.getAbsoluteFile() + File.separator + strCreateFileName);
                try {
                    fileOutputStream2.write(text2.getBytes("UTF-8"));
                    fileOutputStream2.close();
                    try {
                        fileOutputStream2.close();
                    } catch (Exception error13) {
                        error6 = error13;
                        if (OKLog.E) {
                            text22 = TAG;
                            text3 = "doSave get error: ";
                            OKLog.e(text22, text3, error6);
                        }
                    }
                } catch (Exception error14) {
                    error6 = error14;
                    fileOutputStream = fileOutputStream2;
                    if (OKLog.E) {
                        OKLog.e(TAG, "doSave get error: ", error6);
                    }
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Exception error15) {
                            error6 = error15;
                            if (OKLog.E) {
                                text22 = TAG;
                                text3 = "doSave get error: ";
                                OKLog.e(text22, text3, error6);
                            }
                        }
                    }
                } catch (Throwable error2) {
                    error = error2;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Exception error16) {
                            if (OKLog.E) {
                                OKLog.e(TAG, "doSave get error: ", error16);
                            }
                        }
                    }
                    throw error;
                }
            } catch (Exception error17) {
                error6 = error17;
            }
        } catch (Throwable error3) {
            error = error3;
        }
    }

    public static void getCache(GetCacheCallback getCacheCallback) {
        if (OKLog.D) {
            OKLog.d(TAG, TNCommBridge.METHOD_GET_CACHE);
        }
        try {
            handleGetCacheSubscription(getCacheCallback);
        } catch (Throwable error2) {
            if (getCacheCallback != null) {
                getCacheCallback.onGetCache(null, "0");
            }
            JdCrashReport.postCaughtException(new IllegalArgumentException("PersonalStaticConfigCacheHelper getCache: ", error2));
            if (OKLog.D) {
                OKLog.d(TAG, "getCache error: " + error2);
            }
        }
    }

    public static Observable<CacheBean> getCacheObservable() {
        Observable observableOnErrorResumeNext = Observable.create(new Observable.OnSubscribe<CacheBean>() { // from class: com.jingdong.common.utils.personal.PersonalStaticConfigCacheHelper.2
            @Override // rx.functions.Action1
            public void call(Subscriber<? super CacheBean> subscriber) {
                if (subscriber == null || subscriber.isUnsubscribed()) {
                    return;
                }
                subscriber.onNext(PersonalStaticConfigCacheHelper.handleCacheBean());
                subscriber.onCompleted();
                RxUtil.unSubscribeSafely(subscriber);
            }
        }).timeout(3L, TimeUnit.SECONDS).onErrorResumeNext(Observable.just(new CacheBean(null, "0")));
        try {
            return observableOnErrorResumeNext.subscribeOn(IOSchedulers.io(100));
        } catch (Throwable error2) {
            JdCrashReport.postCaughtException(new IllegalArgumentException("PersonalStaticConfigCacheHelper getCacheObservable: ", error2));
            return observableOnErrorResumeNext.subscribeOn(Schedulers.io());
        }
    }

    private static File getParentCacheDir() {
        return JdSdk.getInstance().getApplication().getFilesDir();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static CacheBean handleCacheBean() {
        IJsonParse jsonParser = UtilFactory.getInstance().getJsonParser(ParserModule.PARSER_GSON);
        String staticData = PersonalSwitchManager.getAsyncInflateSwitch() ? PersonalNetDataManager.INSTANCE.getStaticData() : convertStreamToString();
        if (jsonParser == null || TextUtils.isEmpty(staticData)) {
            return new CacheBean(null, "0");
        }
        String strOptString = jsonParser.optString(staticData, "menuTimeStamp");
        if (OKLog.D) {
            OKLog.d(TAG, String.format("handleCacheBean menuTimeStamp: %s | jsonString: %s", strOptString, staticData));
        }
        return new CacheBean(staticData, TextUtils.isEmpty(strOptString) ? "0" : strOptString);
    }

    private static void handleGetCacheSubscription(final GetCacheCallback getCacheCallback) {
        getCacheObservable().subscribe((Subscriber<? super CacheBean>) new Subscriber<CacheBean>() { // from class: com.jingdong.common.utils.personal.PersonalStaticConfigCacheHelper.1
            @Override // rx.Observer
            public void onCompleted() {
            }

            @Override // rx.Observer
            public void onError(Throwable error2) {
                GetCacheCallback getCacheCallback2 = getCacheCallback;
                if (getCacheCallback2 != null) {
                    getCacheCallback2.onGetCache(null, "0");
                }
                if (OKLog.D) {
                    OKLog.d(PersonalStaticConfigCacheHelper.TAG, String.format("getCache onError:%s ", error2));
                }
                JdCrashReport.postCaughtException(new IllegalArgumentException("PersonalStaticConfigCacheHelper handleGetCacheSubscription: ", error2));
            }

            @Override // rx.Observer
            public void onNext(CacheBean cacheBean) {
                if (getCacheCallback != null) {
                    if (cacheBean == null) {
                        cacheBean = new CacheBean(null, "0");
                    }
                    getCacheCallback.onGetCache(cacheBean.jsonString, TextUtils.isEmpty(cacheBean.menuTimeStamp) ? "0" : cacheBean.menuTimeStamp);
                }
            }
        });
    }

    public static boolean isJSONValid(String text2) {
        try {
            if (TextUtils.isEmpty(text2)) {
                return false;
            }
            new JSONObject(text2);
            return true;
        } catch (Exception unused) {
            String strSubstring = text2.substring(0, Math.min(20, text2.length()));
            JdCrashReport.postCaughtException(new IllegalArgumentException("PersonalStaticConfigCacheHelper isJSONValid JSONObject: " + strSubstring));
            try {
                new JSONArray(text2);
                return true;
            } catch (Exception unused2) {
                JdCrashReport.postCaughtException(new IllegalArgumentException("PersonalStaticConfigCacheHelper isJSONValid JSONArray: " + strSubstring));
                return false;
            }
        }
    }
}
