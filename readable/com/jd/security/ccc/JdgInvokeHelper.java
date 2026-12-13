package com.jd.security.ccc;

import android.location.Location;
import com.jingdong.common.lbs.jdlocation.JDLocation;
import com.jingdong.common.lbs.jdlocation.JDLocationError;
import com.jingdong.common.lbs.jdlocation.JDLocationListener;
import com.jingdong.common.lbs.jdlocation.JDLocationOption;
import com.jingdong.common.lbs.jdlocation.JDLocationSDK;
import com.jingdong.jdsdk.network.toolbox.NetLogTracer;
import com.tencent.map.geolocation.TencentLocation;
import java.util.HashMap;
import java.util.Objects;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jd/security/ccc/q.java`
 *
 * <LifecycleDispatcher>模块：逆向语义化模块。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <LifecycleDispatcher>公开字段（前 12）：`stringField2`、`booleanField2`。
 *
 * <h3>成员方法（10 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>onFail</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>onSuccess</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>onError</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>onFinished</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>c</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>e</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>g</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>b</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>d</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>f</code></td><td>1</td></tr>
 * </table>
 *
 * <LifecycleDispatcher>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JdgInvokeHelper {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile String stringField2 = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Boolean booleanField2 = Boolean.FALSE;

    /* JADX INFO: renamed from: CcErrorCallback, reason: collision with root package name */
    private final Object objectField = new Object();

    public class CcErrorCallback implements JDLocationListener {
        public CcErrorCallback() {
        }

        @Override // com.jingdong.common.lbs.jdlocation.JDLocationListener
        public void onFail(JDLocationError jDLocationError) {
            String strA = com.jd.aips.tracker.a.a(",", new String[]{NetLogTracer.CommonInfo.LOG_LEVEL_ERROR, jDLocationError.getJsonForWeb()});
            q.this.f(strA);
            new StringBuilder("onFail: ").append(strA);
        }

        @Override // com.jingdong.common.lbs.jdlocation.JDLocationListener
        public void onSuccess(JDLocation jDLocation) {
            if (jDLocation != null) {
                q.this.e(jDLocation);
            }
        }
    }

    public class getFByString implements CcInvokeCallback {

        /* JADX INFO: renamed from: CcErrorCallback, reason: collision with root package name */
        final /* synthetic */ Location field23343;

        public getFByString(Location location) {
            this.field23343 = location;
        }

        @Override // com.jd.security.ccc.CcInvokeCallback
        public void onError(int index, String text) {
            StringBuilder sb2 = new StringBuilder("invoke failed, errorCode : ");
            sb2.append(index);
            sb2.append(" , ");
            sb2.append(text);
        }

        @Override // com.jd.security.ccc.CcInvokeCallback
        public void onFinished(byte[] bytes) {
            if (bytes == null || bytes.length <= 0) {
                return;
            }
            String text = new String(bytes);
            "the verified value is : ".concat(text);
            q.this.f("GPS," + text + "," + this.field23343.getLatitude() + "," + this.field23343.getLongitude() + "," + this.field23343.getTime());
        }
    }

    public static String getC() {
        return stringField2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getEByJDLocation(JDLocation jDLocation) {
        TencentLocation tencentLocation;
        if (jDLocation == null || (tencentLocation = jDLocation.getTencentLocation()) == null) {
            return;
        }
        new StringBuilder("update: tencentLocation: ").append(tencentLocation);
        if (Objects.equals(tencentLocation.getSourceProvider(), TencentLocation.FAKE)) {
            String text = "FAKE," + tencentLocation.getFakeReason() + "," + tencentLocation.getFakeProbability() + "," + tencentLocation.getLatitude() + "," + tencentLocation.getLongitude() + "," + tencentLocation.getTime();
            getFByString(text);
            new StringBuilder("fake location detected: ").append(text);
            return;
        }
        String provider = tencentLocation.getProvider();
        if (!Objects.equals(provider, "gps")) {
            new StringBuilder("update: tencentLocation provider is ").append(provider);
            return;
        }
        Location location = new Location("gps");
        location.setLatitude(tencentLocation.getLatitude());
        location.setLongitude(tencentLocation.getLongitude());
        location.setTime(tencentLocation.getTime());
        location.setAccuracy(tencentLocation.getAccuracy());
        location.setElapsedRealtimeNanos(tencentLocation.getElapsedRealtime() * 1000000);
        b bVar = new getB(location);
        if (CcManager.isInitSuccessInternal()) {
            CcManager.invokeAsync(bVar, 2, CcManager.locationToBytes(location));
        }
    }

    public static void getG() {
        StringBuilder sb2;
        HashMap map = new HashMap();
        JSONObject json2 = new JSONObject();
        try {
            json2.put("event", 3);
            json2.put("result", getC());
            json2.put("version", CcManager.getVersion(CcManager.mContext));
            map.put("data", json2.toString());
        } catch (Error error11) {
            error = error11;
            sb2 = new StringBuilder("error to get json values: ");
            sb2.append(error.getMessage());
        } catch (Exception error12) {
            error = error12;
            sb2 = new StringBuilder("json exception: ");
            sb2.append(error.getMessage());
        }
        VarSendSysDataInvoker.a(map);
    }

    public void getB() {
        if (booleanField2.booleanValue()) {
            JDLocationOption jDLocationOption = new JDLocationOption();
            jDLocationOption.setBusinessId("eb577bb9f9a29f053b67b04d7196b1c4");
            jDLocationOption.setSceneId("locService");
            jDLocationOption.setNeedDetail(true);
            jDLocationOption.setType(1);
            JDLocationSDK.getInstance().getAddress(jDLocationOption, new CcErrorCallback());
        }
    }

    public boolean getDByString(String text) {
        return text.startsWith(NetLogTracer.CommonInfo.LOG_LEVEL_ERROR);
    }

    public void getFByString(String text) {
        synchronized (this.objectField) {
            try {
                if (!getDByString(text) || stringField2.isEmpty()) {
                    stringField2 = text;
                    getG();
                }
            } catch (Throwable error2) {
                throw error2;
            }
        }
    }
}
