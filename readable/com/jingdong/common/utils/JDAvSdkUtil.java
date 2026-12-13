package com.jingdong.common.utils;

import android.text.TextUtils;
import com.jingdong.common.login.LoginUserBase;
import com.jingdong.common.web.IRouterParams;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.sdk.oklog.OKLog;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Observable;
import java.util.Observer;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/utils/JDAvSdkUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`KEY_INIT_VIDEO`、`NEED_REGISTER_VALUE`。
 *
 * <h3>成员方法（47 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>QueryRegistStatus</code></td><td>3</td></tr>
 * <tr><td>2</td><td>private</td><td><code>allowRegister</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>answer</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>callByInstance</code></td><td>13</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getClassForName</code></td><td>1</td></tr>
 * <tr><td>6</td><td>private</td><td><code>getConnectionStateByInstance</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getMethod</code></td><td>3</td></tr>
 * <tr><td>8</td><td>private</td><td><code>getRtcMethod</code></td><td>2</td></tr>
 * <tr><td>9</td><td>public</td><td><code>handsFree</code></td><td>2</td></tr>
 * <tr><td>10</td><td>public</td><td><code>hangup</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>hasInviting</code></td><td>2</td></tr>
 * <tr><td>12</td><td>public</td><td><code>initInstance</code></td><td>3</td></tr>
 * <tr><td>13</td><td>public</td><td><code>isBundleAvsdkNotPrepared</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>isCalling</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>isStateBusy</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>mute</code></td><td>2</td></tr>
 * <tr><td>17</td><td>public</td><td><code>onPushInviteByInstance</code></td><td>2</td></tr>
 * <tr><td>18</td><td>public</td><td><code>reconnectSignalByInstance</code></td><td>1</td></tr>
 * <tr><td>19</td><td>private</td><td><code>register</code></td><td>8</td></tr>
 * <tr><td>20</td><td>public</td><td><code>onFail</code></td><td>0</td></tr>
 * <tr><td>21</td><td>public</td><td><code>onSuccess</code></td><td>0</td></tr>
 * <tr><td>22</td><td>public</td><td><code>registerInternal</code></td><td>6</td></tr>
 * <tr><td>23</td><td>public</td><td><code>registerKick</code></td><td>2</td></tr>
 * <tr><td>24</td><td>public</td><td><code>setCallBackToRoute</code></td><td>2</td></tr>
 * <tr><td>25</td><td>public</td><td><code>update</code></td><td>2</td></tr>
 * <tr><td>26</td><td>public</td><td><code>setUseSdkUi</code></td><td>2</td></tr>
 * <tr><td>27</td><td>public</td><td><code>showRtcToast</code></td><td>2</td></tr>
 * <tr><td>28</td><td>public</td><td><code>unregisterByInstance</code></td><td>1</td></tr>
 * <tr><td>29</td><td>public</td><td><code>uploadLogFileCustom</code></td><td>3</td></tr>
 * <tr><td>30</td><td>public</td><td><code>callByInstance</code></td><td>14</td></tr>
 * <tr><td>31</td><td>public</td><td><code>initInstance</code></td><td>6</td></tr>
 * <tr><td>32</td><td>public</td><td><code>register</code></td><td>11</td></tr>
 * <tr><td>33</td><td>public</td><td><code>setCallBackToRoute</code></td><td>2</td></tr>
 * <tr><td>34</td><td>public</td><td><code>QueryRegistStatus</code></td><td>1</td></tr>
 * <tr><td>35</td><td>public</td><td><code>answer</code></td><td>1</td></tr>
 * <tr><td>36</td><td>public</td><td><code>handsFree</code></td><td>1</td></tr>
 * <tr><td>37</td><td>public</td><td><code>hangup</code></td><td>1</td></tr>
 * <tr><td>38</td><td>public</td><td><code>initVideoInstance</code></td><td>1</td></tr>
 * <tr><td>39</td><td>public</td><td><code>isStateBusy</code></td><td>1</td></tr>
 * <tr><td>40</td><td>public</td><td><code>mute</code></td><td>1</td></tr>
 * <tr><td>…</td><td>—</td><td>其余 7 个方法</td><td>—</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDAvSdkUtil {
    private static final String TAG = "JDAvSdkUtil";

    public static class JDRtcUtils {
        public static final String KEY_INIT_VIDEO = "initVideo";
        public static final String NEED_REGISTER_VALUE = "1";
        private static final String TAG = "JDRtcUtils";
        private static final HashMap<String, Class> CLASS_CACHE = new HashMap<>(2);
        private static boolean sRegistered = false;

        public static boolean QueryRegistStatus(String text2, String text22, String text3) {
            try {
                OKLog.d(TAG, "---avsdkH5---QueryRegistStatus--pin = " + text2 + " appId = " + text22 + " instanceId = " + text3);
                Method rtcMethod = getRtcMethod("QueryRegistStatus", String.class, String.class, String.class);
                if (rtcMethod != null) {
                    Object objInvoke = rtcMethod.invoke(null, text2, text22, text3);
                    if (objInvoke instanceof Boolean) {
                        OKLog.d(TAG, "---avsdkH5---QueryRegistStatus--status = " + ((Boolean) objInvoke));
                        return ((Boolean) objInvoke).booleanValue();
                    }
                }
            } catch (Exception error11) {
                error11.printStackTrace();
            }
            return false;
        }

        private static boolean allowRegister() {
            return true;
        }

        public static void answer(String text2) {
            try {
                Method rtcMethod = getRtcMethod("answerByInstance", String.class);
                if (rtcMethod != null) {
                    rtcMethod.invoke(null, text2);
                }
            } catch (Exception error11) {
                OKLog.e(TAG, error11.getMessage());
            }
        }

        public static void callByInstance(String text2, String text22, String text3, String text4, String text5, String text6, String text7, String text8, String text9, boolean flag, boolean flag12, String text10, String text11) {
            try {
                Class cls = Boolean.TYPE;
                Method rtcMethod = getRtcMethod("callByInstance", String.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, cls, cls, String.class, String.class);
                if (rtcMethod != null) {
                    rtcMethod.invoke(null, text2, text22, text3, text4, text5, text6, text7, text8, text9, Boolean.valueOf(flag), Boolean.valueOf(flag12), text10, text11);
                }
            } catch (Exception error11) {
                error11.printStackTrace();
            }
        }

        public static Class getClassForName(String text2) throws ClassNotFoundException {
            HashMap<String, Class> map = CLASS_CACHE;
            Class<?> clsLoadClass = map.get(text2);
            if (clsLoadClass == null && (clsLoadClass = JdSdk.getInstance().getApplicationContext().getClassLoader().loadClass(text2)) != null) {
                map.put(text2, clsLoadClass);
            }
            return clsLoadClass;
        }

        private static int getConnectionStateByInstance(String text2) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
            Method rtcMethod = getRtcMethod("getConnectionStateByInstance", String.class);
            if (rtcMethod == null) {
                return -1;
            }
            Object objInvoke = rtcMethod.invoke(null, text2);
            if (objInvoke instanceof Integer) {
                return ((Integer) objInvoke).intValue();
            }
            return -1;
        }

        public static Method getMethod(String text2, String text22, Class<?>... clsArr) throws NoSuchMethodException, ClassNotFoundException {
            Class classForName = getClassForName(text2);
            if (classForName != null) {
                return classForName.getMethod(text22, clsArr);
            }
            return null;
        }

        private static Method getRtcMethod(String text2, Class<?>... clsArr) throws NoSuchMethodException, ClassNotFoundException {
            return getMethod("com.jd.lib.avsdk.JDRtcSdk", text2, clsArr);
        }

        public static void handsFree(boolean flag, String text2) {
            try {
                Method rtcMethod = getRtcMethod("handsFreeByInstance", Boolean.TYPE, String.class);
                if (rtcMethod != null) {
                    rtcMethod.invoke(null, Boolean.valueOf(flag), text2);
                }
            } catch (Exception error11) {
                OKLog.e(TAG, error11.getMessage());
            }
        }

        public static void hangup(String text2) {
            try {
                Method rtcMethod = getRtcMethod("hangupByInstance", String.class);
                if (rtcMethod != null) {
                    rtcMethod.invoke(null, text2);
                }
            } catch (Exception error11) {
                OKLog.e(TAG, error11.getMessage());
            }
        }

        public static void hasInviting(String text2, String text22) {
            Method rtcMethod;
            if (isBundleAvsdkNotPrepared()) {
                return;
            }
            try {
                if (getConnectionStateByInstance(text22) != 10 || (rtcMethod = getRtcMethod("handleInvitedInfoByInstance", String.class, String.class)) == null) {
                    return;
                }
                rtcMethod.invoke(null, text2, text22);
            } catch (Exception error11) {
                OKLog.e(TAG, error11.getMessage());
            }
        }

        public static void initInstance(String text2, String text22, String text3) {
            if (isBundleAvsdkNotPrepared()) {
                return;
            }
            try {
                Method rtcMethod = getRtcMethod("initInstance", String.class, String.class, String.class);
                if (rtcMethod != null) {
                    rtcMethod.invoke(null, text2, text22, text3);
                }
            } catch (Exception error11) {
                error11.printStackTrace();
            }
        }

        public static boolean isBundleAvsdkNotPrepared() {
            return InstallBundles.isBundleAvsdkNotPrepared();
        }

        public static boolean isCalling(String text2) {
            if (isBundleAvsdkNotPrepared()) {
                return false;
            }
            try {
                return getConnectionStateByInstance(text2) == 1;
            } catch (Exception error11) {
                OKLog.e(TAG, error11.getMessage());
                return false;
            }
        }

        public static boolean isStateBusy(String text2) {
            try {
                OKLog.d(TAG, "---avsdkH5---isStateBusy---instanceId = " + text2);
                Method rtcMethod = getRtcMethod("isStateBusy", new Class[0]);
                if (rtcMethod != null) {
                    Object objInvoke = rtcMethod.invoke(null, null);
                    if (objInvoke instanceof Boolean) {
                        OKLog.d(TAG, "---avsdkH5---isStateBusy--status = " + ((Boolean) objInvoke));
                        return ((Boolean) objInvoke).booleanValue();
                    }
                }
            } catch (Exception error11) {
                error11.printStackTrace();
            }
            return false;
        }

        public static void mute(boolean flag, String text2) {
            try {
                Method rtcMethod = getRtcMethod("muteByInstance", Boolean.TYPE, String.class);
                if (rtcMethod != null) {
                    rtcMethod.invoke(null, Boolean.valueOf(flag), text2);
                }
            } catch (Exception error11) {
                OKLog.e(TAG, error11.getMessage());
            }
        }

        public static void onPushInviteByInstance(String text2, String text22) {
            if (isBundleAvsdkNotPrepared()) {
                return;
            }
            try {
                Method rtcMethod = getRtcMethod("onPushInviteByInstance", String.class, String.class);
                if (rtcMethod != null) {
                    rtcMethod.invoke(null, text2, text22);
                }
            } catch (Exception error11) {
                error11.printStackTrace();
            }
        }

        public static void reconnectSignalByInstance(String text2) {
            if (isBundleAvsdkNotPrepared() || !allowRegister()) {
                return;
            }
            try {
                Method rtcMethod = getRtcMethod("reconnectSignalByInstance", String.class);
                if (rtcMethod != null) {
                    rtcMethod.invoke(null, text2);
                }
            } catch (Exception error11) {
                error11.printStackTrace();
            }
        }

        private static void register(final String text2, final String text22, final String text3, final String text4, final String text5, final String text6, final String text7, final IRouterParams iRouterParams) {
            InstallBundles.installAvSdkBundle(new InstallBundles.ICallback() { // from class: com.jingdong.common.utils.JDAvSdkUtil.JDRtcUtils.1
                @Override // com.jingdong.common.utils.InstallBundles.ICallback
                public void onFail() {
                    OKLog.i(JDRtcUtils.TAG, "Install avsdk fail2");
                }

                @Override // com.jingdong.common.utils.InstallBundles.ICallback
                public void onSuccess() {
                    OKLog.i(JDRtcUtils.TAG, "Install avsdk success2");
                    JDRtcUtils.initInstance(text4, text5, text6);
                    JDRtcUtils.registerInternal(text2, text22, text3, text4, text7, iRouterParams);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void registerInternal(String text2, String text22, String text3, String text4, String text5, IRouterParams iRouterParams) {
            if (sRegistered) {
                return;
            }
            if (iRouterParams != null) {
                try {
                    setUseSdkUi(text4, iRouterParams);
                    setCallBackToRoute(iRouterParams, text4);
                } catch (Exception error11) {
                    OKLog.e(TAG, error11.getMessage());
                    return;
                }
            }
            Method rtcMethod = getRtcMethod("registerByInstance", String.class, String.class, String.class, String.class, String.class);
            if (rtcMethod != null) {
                rtcMethod.invoke(null, text2, text3, text22, text4, text5);
                OKLog.d(TAG, "Register success");
            }
        }

        public static void registerKick(String text2, IRouterParams iRouterParams) {
            if (isBundleAvsdkNotPrepared()) {
                return;
            }
            try {
                Method rtcMethod = getRtcMethod("registerKickByInstance", String.class, IRouterParams.class);
                if (rtcMethod != null) {
                    rtcMethod.invoke(null, text2, iRouterParams);
                    OKLog.d(TAG, "registerKickByInstance success");
                }
            } catch (Exception error11) {
                OKLog.e(TAG, error11.getMessage());
            }
        }

        public static void setCallBackToRoute(final IRouterParams iRouterParams, String text2) {
            try {
                Observer observer = new Observer() { // from class: com.jingdong.common.utils.JDAvSdkUtil.JDRtcUtils.3
                    @Override // java.util.Observer
                    public void update(Observable observable, Object obj) {
                        iRouterParams.onCallBack(obj);
                    }
                };
                Method rtcMethod = getRtcMethod("setIRouterCallBack", Observer.class, String.class);
                if (rtcMethod != null) {
                    rtcMethod.invoke(null, observer, text2);
                }
            } catch (Exception error11) {
                error11.printStackTrace();
            }
        }

        public static void setUseSdkUi(String text2, IRouterParams iRouterParams) {
            try {
                JSONObject json2 = new JSONObject(iRouterParams.getRouterParam());
                if (json2.has("useSdkUi")) {
                    boolean zOptBoolean = json2.optBoolean("useSdkUi");
                    Method rtcMethod = getRtcMethod("setUseSdkUiByInstance", String.class, Boolean.TYPE);
                    if (rtcMethod != null) {
                        rtcMethod.invoke(null, text2, Boolean.valueOf(zOptBoolean));
                    }
                } else {
                    Method rtcMethod2 = getRtcMethod("setUseSdkUiByInstance", String.class, Boolean.TYPE);
                    if (rtcMethod2 != null) {
                        rtcMethod2.invoke(null, text2, Boolean.TRUE);
                    }
                }
            } catch (Exception error11) {
                error11.printStackTrace();
            }
        }

        public static void showRtcToast(String text2, String text22) {
            try {
                Method rtcMethod = getRtcMethod("showRtcToastByInstance", String.class, String.class);
                if (rtcMethod != null) {
                    rtcMethod.invoke(null, text2, text22);
                }
            } catch (Exception error11) {
                OKLog.e(TAG, error11.getMessage());
            }
        }

        public static void unregisterByInstance(String text2) {
            if (isBundleAvsdkNotPrepared()) {
                return;
            }
            try {
                Method rtcMethod = getRtcMethod("unRegisterByInstance", String.class);
                if (rtcMethod != null) {
                    rtcMethod.invoke(null, text2);
                    OKLog.d(TAG, "Unregister success");
                }
            } catch (Exception error11) {
                OKLog.e(TAG, error11.getMessage());
            }
        }

        public static void uploadLogFileCustom(String text2, String text22, String text3) {
            Method rtcMethod;
            try {
                OKLog.d(TAG, "---avsdkH5---uploadLogFileCustom-- appId = " + text22 + " instanceId = " + text2 + " device_type = " + text3);
                if (isBundleAvsdkNotPrepared() || (rtcMethod = getRtcMethod("uploadLogFileCustom", String.class, String.class, String.class, String.class)) == null) {
                    return;
                }
                rtcMethod.invoke(null, text2, LoginUserBase.getUserPin(), text22, text3);
            } catch (Exception error11) {
                error11.printStackTrace();
            }
        }

        public static void callByInstance(String text2, String text22, String text3, String text4, String text5, String text6, String text7, String text8, String text9, boolean flag, boolean flag12, String text10, String text11, String text12) {
            try {
                Class cls = Boolean.TYPE;
                Method rtcMethod = getRtcMethod("callByInstance", String.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, cls, cls, String.class, String.class, String.class);
                if (rtcMethod != null) {
                    rtcMethod.invoke(null, text2, text22, text3, text4, text5, text6, text7, text8, text9, Boolean.valueOf(flag), Boolean.valueOf(flag12), text10, text11, text12);
                }
            } catch (Exception error11) {
                error11.printStackTrace();
            }
        }

        public static void initInstance(boolean flag, String text2, String text22, String text3, String text4, String text5) {
            if (isBundleAvsdkNotPrepared()) {
                return;
            }
            try {
                Method rtcMethod = getRtcMethod("initInstance", Boolean.TYPE, String.class, String.class, String.class, String.class, String.class);
                if (rtcMethod != null) {
                    rtcMethod.invoke(null, Boolean.valueOf(flag), text2, text22, text3, text4, text5);
                }
            } catch (Exception error11) {
                error11.printStackTrace();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void register(final boolean flag, final String text2, final String text22, final String text3, final String text4, final String text5, final String text6, final String text7, final String text8, final String text9, final IRouterParams iRouterParams) {
            InstallBundles.installAvSdkBundle(new InstallBundles.ICallback() { // from class: com.jingdong.common.utils.JDAvSdkUtil.JDRtcUtils.2
                @Override // com.jingdong.common.utils.InstallBundles.ICallback
                public void onFail() {
                    OKLog.i(JDRtcUtils.TAG, "Install avsdk fail");
                }

                @Override // com.jingdong.common.utils.InstallBundles.ICallback
                public void onSuccess() {
                    OKLog.i(JDRtcUtils.TAG, "Install avsdk success");
                    JDRtcUtils.initInstance(flag, text2, text22, text6, text7, text8);
                    JDRtcUtils.registerInternal(text3, text4, text5, text6, text9, iRouterParams);
                }
            });
        }

        public static void setCallBackToRoute(Observer observer, String text2) {
            try {
                Method rtcMethod = getRtcMethod("setIRouterCallBack", Observer.class, String.class);
                if (rtcMethod != null) {
                    rtcMethod.invoke(null, observer, text2);
                }
            } catch (Exception error11) {
                error11.printStackTrace();
            }
        }
    }

    public static void QueryRegistStatus(IRouterParams iRouterParams) {
        if (iRouterParams == null) {
            return;
        }
        try {
            JSONObject json2 = new JSONObject(iRouterParams.getRouterParam());
            String strOptString = json2.optString("instanceId");
            boolean zQueryRegistStatus = JDRtcUtils.QueryRegistStatus(json2.optString("UserPin"), json2.optString("Appid"), strOptString);
            OKLog.d(TAG, "---avsdkH5----QueryRegistStatus---start-----instanceId = " + strOptString + " registStatus = " + zQueryRegistStatus);
            JSONObject json22 = new JSONObject();
            try {
                json22.put("isRegist", zQueryRegistStatus);
            } catch (JSONException error11) {
                error11.printStackTrace();
            }
            iRouterParams.onCallBack(json22.toString());
        } catch (Exception error12) {
            error12.printStackTrace();
        }
    }

    public static void answer(IRouterParams iRouterParams) {
        try {
            JDRtcUtils.answer(new JSONObject(iRouterParams.getRouterParam()).optString("instanceId"));
        } catch (JSONException error11) {
            error11.printStackTrace();
        }
    }

    public static void handsFree(IRouterParams iRouterParams) {
        try {
            JSONObject json2 = new JSONObject(iRouterParams.getRouterParam());
            JDRtcUtils.handsFree(json2.optBoolean("isHandsFree"), json2.optString("instanceId"));
        } catch (JSONException error11) {
            error11.printStackTrace();
        }
    }

    public static void hangup(IRouterParams iRouterParams) {
        try {
            JDRtcUtils.hangup(new JSONObject(iRouterParams.getRouterParam()).optString("instanceId"));
        } catch (JSONException error11) {
            error11.printStackTrace();
        }
    }

    public static void initVideoInstance(IRouterParams iRouterParams) {
        if (iRouterParams == null) {
            return;
        }
        try {
            JSONObject json2 = new JSONObject(iRouterParams.getRouterParam());
            String strOptString = json2.optString("instanceId");
            String strOptString2 = json2.optString("user");
            String strOptString3 = json2.optString("appid");
            JDRtcUtils.register(json2.has("isOpenCamera") ? json2.optBoolean("isOpenCamera") : false, json2.has("ServerAddr") ? json2.optString("ServerAddr") : "", json2.has("ServerPort") ? json2.optString("ServerPort") : "", strOptString2, json2.has("token") ? json2.optString("token") : "", strOptString3, strOptString, json2.has("clientType") ? json2.optString("clientType") : "", json2.has("clientVersion") ? json2.optString("clientVersion") : "", json2.has("usePushVideoView") ? json2.optString("usePushVideoView") : "", iRouterParams);
        } catch (JSONException error11) {
            error11.printStackTrace();
        }
    }

    public static void isStateBusy(IRouterParams iRouterParams) {
        if (iRouterParams == null) {
            return;
        }
        try {
            String strOptString = new JSONObject(iRouterParams.getRouterParam()).optString("instanceId");
            boolean zIsStateBusy = JDRtcUtils.isStateBusy(strOptString);
            OKLog.d(TAG, "---avsdkH5---isStateBusy---start-----instanceId = " + strOptString + " stateBusy = " + zIsStateBusy);
            JSONObject json2 = new JSONObject();
            try {
                json2.put("isBusy", zIsStateBusy);
            } catch (JSONException error11) {
                error11.printStackTrace();
            }
            iRouterParams.onCallBack(json2.toString());
        } catch (Exception error12) {
            error12.printStackTrace();
        }
    }

    public static void mute(IRouterParams iRouterParams) {
        try {
            JSONObject json2 = new JSONObject(iRouterParams.getRouterParam());
            JDRtcUtils.mute(json2.optBoolean("isMute"), json2.optString("instanceId"));
        } catch (JSONException error11) {
            error11.printStackTrace();
        }
    }

    public static void onKicked(IRouterParams iRouterParams) {
        try {
            JSONObject json2 = new JSONObject(iRouterParams.getRouterParam());
            String strOptString = json2.optString("instanceId");
            if (TextUtils.isEmpty(strOptString)) {
                strOptString = json2.optString("instname");
            }
            JDRtcUtils.registerKick(strOptString, iRouterParams);
        } catch (JSONException error11) {
            error11.printStackTrace();
        }
    }

    public static void onPushInvite(IRouterParams iRouterParams) {
        try {
            JSONObject json2 = new JSONObject(iRouterParams.getRouterParam());
            JDRtcUtils.onPushInviteByInstance(json2.optString("pushInfo"), json2.optString("instanceId"));
        } catch (JSONException error11) {
            error11.printStackTrace();
        }
    }

    public static void reconnectSignal(IRouterParams iRouterParams) {
        try {
            JDRtcUtils.reconnectSignalByInstance(new JSONObject(iRouterParams.getRouterParam()).optString("instanceId"));
        } catch (JSONException error11) {
            error11.printStackTrace();
        }
    }

    public static void register(IRouterParams iRouterParams) {
        if (iRouterParams == null) {
            return;
        }
        try {
            JSONObject json2 = new JSONObject(iRouterParams.getRouterParam());
            JDRtcUtils.register(true, json2.has("ServerAddr") ? json2.optString("ServerAddr") : "", json2.has("ServerPort") ? json2.optString("ServerPort") : "", json2.optString("pin"), json2.optString("aid"), json2.optString("appid"), json2.optString("instanceId"), json2.optString("clientType"), json2.optString("clientVersion"), json2.has("usePushVideoView") ? json2.optString("usePushVideoView") : "", iRouterParams);
        } catch (JSONException error11) {
            error11.printStackTrace();
        }
    }

    public static void showRtcToast(IRouterParams iRouterParams) {
        try {
            JSONObject json2 = new JSONObject(iRouterParams.getRouterParam());
            JDRtcUtils.showRtcToast(json2.optString("toastmsg"), json2.optString("instanceId"));
        } catch (JSONException error11) {
            error11.printStackTrace();
        }
    }

    public static void startVideoCall(IRouterParams iRouterParams) {
        if (iRouterParams == null) {
            return;
        }
        try {
            JSONObject json2 = new JSONObject(iRouterParams.getRouterParam());
            String strOptString = json2.optString("user");
            String strOptString2 = json2.optString("appid");
            String strOptString3 = json2.has("selfNickName") ? json2.optString("selfNickName") : "";
            String strOptString4 = json2.has("selfNickSubName") ? json2.optString("selfNickSubName") : "";
            String strOptString5 = json2.has("selfheadPicUrl") ? json2.optString("selfheadPicUrl") : "";
            String strOptString6 = json2.has("token") ? json2.optString("token") : "";
            String strOptString7 = json2.has("clientType") ? json2.optString("clientType") : "";
            String strOptString8 = json2.has("clientVersion") ? json2.optString("clientVersion") : "";
            String strOptString9 = json2.has("usePushVideoView") ? json2.optString("usePushVideoView") : "";
            String strOptString10 = json2.has("ServerAddr") ? json2.optString("ServerAddr") : "";
            String strOptString11 = json2.has("ServerPort") ? json2.optString("ServerPort") : "";
            String strOptString12 = json2.has("ticketId") ? json2.optString("ticketId") : "";
            String strOptString13 = json2.has("userName") ? json2.optString("userName") : "";
            String strOptString14 = json2.has("userSubName") ? json2.optString("userSubName") : "";
            String strOptString15 = json2.has("Avatar") ? json2.optString("Avatar") : "";
            String strOptString16 = json2.optString("instanceId");
            String strOptString17 = json2.optString("UserPin");
            String strOptString18 = json2.optString("UserAppid");
            boolean zOptBoolean = json2.optBoolean("isOpenCamera");
            boolean zOptBoolean2 = json2.optBoolean("isVideoCall");
            String strOptString19 = json2.optString("userData");
            String strOptString20 = json2.optString("sessionId");
            JDRtcUtils.register(zOptBoolean, strOptString10, strOptString11, strOptString, strOptString6, strOptString2, strOptString16, strOptString7, strOptString8, strOptString9, iRouterParams);
            String text2 = strOptString3;
            String text22 = strOptString4;
            String text3 = strOptString5;
            String text4 = strOptString12;
            if (TextUtils.isEmpty(strOptString20)) {
                JDRtcUtils.callByInstance(text2, text22, text3, text4, strOptString17, strOptString18, strOptString13, strOptString14, strOptString15, zOptBoolean2, zOptBoolean, strOptString19, strOptString16);
            } else {
                JDRtcUtils.callByInstance(text2, text22, text3, text4, strOptString17, strOptString18, strOptString13, strOptString14, strOptString15, zOptBoolean2, zOptBoolean, strOptString19, strOptString20, strOptString16);
            }
        } catch (JSONException error11) {
            error11.printStackTrace();
        }
    }

    public static void unregister(IRouterParams iRouterParams) {
        try {
            JDRtcUtils.unregisterByInstance(new JSONObject(iRouterParams.getRouterParam()).optString("instanceId"));
        } catch (JSONException error11) {
            error11.printStackTrace();
        }
    }
}
