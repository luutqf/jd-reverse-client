package com.jd.stat.security.trackorder;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import com.jd.lib.productdetail.core.entitys.NoStockRecommendHead;
import com.jd.stat.common.UniqueIdManager;
import com.jd.stat.common.AppInfoUtils;
import com.jd.stat.common.utils.JdStatLogger;
import com.jd.stat.common.utils.JdStatUtils;
import com.jd.stat.network.NetworkException;
import com.jd.stat.network.c;
import com.jd.stat.network.e;
import com.jd.stat.network.f;
import com.jd.stat.security.JdStatGlobalContext;
import com.jingdong.common.jump.JumpUtil;
import com.jingdong.common.recommend.RecommendMtaUtils;
import java.net.URLEncoder;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jd/stat/security/trackorder/TrackOrder.java`
 *
 * <p>模块：JD Stat 安全检测。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（9 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>protected</td><td><code>a</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>a</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>a</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>b</code></td><td>1</td></tr>
 * <tr><td>5</td><td>private</td><td><code>c</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getFirstOrderTracking</code></td><td>3</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getTrackOrderParams</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>putTrackOrderParams</code></td><td>2</td></tr>
 * <tr><td>9</td><td>private</td><td><code>a</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class TrackOrder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static SharedPreferences sharedPreferencesField;

    class getAByContext extends c {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ JSONObject field25213;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        getAByContext(String text2, JSONObject json2) {
            super(text2);
            this.field25213 = json2;
        }

        @Override // com.jd.stat.network.c
        protected String getAByContext() {
            try {
                return URLEncoder.encode(TrackOrder.b(this.field25213).toString(), "UTF-8");
            } catch (Exception error11) {
                h.b("JDMob.Security.TrackOrder", error11.getMessage());
                return null;
            }
        }
    }

    class getBByJSONObject extends floatValue {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ JSONObject field25214;

        getBByJSONObject(JSONObject json2) {
            this.field25214 = json2;
        }

        @Override // com.jd.stat.network.f
        public void getAByContext(NetworkException networkException) {
        }

        @Override // com.jd.stat.network.f
        public void getAByContext(error eVar) {
            JSONObject jsonObjectA = eVar.a();
            try {
                this.field25214.put(RecommendMtaUtils.TRACKING, (jsonObjectA == null || !TextUtils.equals("0", jsonObjectA.optString("code"))) ? "" : jsonObjectA.optString(RecommendMtaUtils.TRACKING));
                TrackOrder.putTrackOrderParams(g.field24887, this.field25214);
            } catch (JSONException error11) {
                h.b("JDMob.Security.TrackOrder", error11.getMessage());
            }
        }
    }

    private static String getAByContext() {
        return g.A() ? "https://beta-fireye.m.jd.com/tracking/app/getTracking" : "https://fireye.m.jd.com/tracking/app/getTracking";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject getBByJSONObject(JSONObject json2) throws JSONException {
        JSONObject json22 = new JSONObject();
        if (json2 != null) {
            String strOptString = json2.optString("firstorderUnion");
            String strOptString2 = json2.optString("firstorderChannel");
            String strOptString3 = json2.optString("packageName");
            String strOptString4 = json2.optString("callerPackage");
            String strA = d.a(g.field24887, strOptString3);
            String strOptString5 = json2.optString("firstorderExtended1");
            if (strOptString5.length() > 127) {
                strOptString5 = strOptString5.substring(0, 126);
            }
            String strOptString6 = json2.optString("firstorderExtended2");
            if (strOptString6.length() > 127) {
                strOptString6 = strOptString6.substring(0, 126);
            }
            String strOptString7 = json2.optString("firstorderExtended3");
            if (strOptString7.length() > 511) {
                strOptString7 = strOptString7.substring(0, 510);
            }
            String strOptString8 = json2.optString("firstorderExtended4");
            if (strOptString8.length() > 511) {
                strOptString8 = strOptString8.substring(0, 510);
            }
            json22.put("appkey", "1b41a7042ce724d9ecaa5a15fe9fab7a");
            json22.put(JumpUtil.VALUE_DES_CPS_UNION, strOptString);
            json22.put("channel", strOptString2);
            json22.put("appSign", strA);
            json22.put(NoStockRecommendHead.DEVICE, g.h());
            json22.put("package", strOptString3);
            json22.put("callerPackage", strOptString4);
            json22.put("extendedData1", strOptString5);
            json22.put("extendedData2", strOptString6);
            json22.put("extendedData3", strOptString7);
            json22.put("extendedData4", strOptString8);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(o.e("1b41a7042ce724d9ecaa5a15fe9fab7a" + strOptString + strOptString2 + g.h() + strOptString3 + strOptString4 + strA));
            StringBuilder sb3 = new StringBuilder();
            sb3.append(strOptString5);
            sb3.append(strOptString6);
            sb3.append(strOptString7);
            sb3.append(strOptString8);
            sb2.append(o.e(sb3.toString()));
            json22.put("sign", o.e(sb2.toString()));
        }
        return json22;
    }

    private static void getCByJSONObject(JSONObject json2) {
        if (json2 == null || TextUtils.isEmpty(json2.optString("firstorderUnion"))) {
            return;
        }
        a aVar = new getAByContext(getAByContext(), json2);
        aVar.a((floatValue) new getBByJSONObject(json2));
        aVar.a(60000);
        aVar.a((Object) ("TrackOrder." + System.currentTimeMillis()));
        aVar.o();
    }

    public static void getFirstOrderTracking(Context context, String text2, JSONObject json2) {
        if (TextUtils.equals(text2, "0")) {
            getCByJSONObject(json2);
        } else if (TextUtils.equals(text2, "1")) {
            putTrackOrderParams(context, json2);
        }
    }

    public static JSONObject getTrackOrderParams(Context context) {
        String string;
        String string2;
        getAByContext(context);
        JSONObject json2 = new JSONObject();
        try {
            SharedPreferences sharedPreferences = sharedPreferencesField;
            String text2 = "";
            if (sharedPreferences != null) {
                string = sharedPreferences.getString("track_id", "");
                string2 = sharedPreferencesField.getString("track_signature", "");
            } else {
                string = "";
                string2 = string;
            }
            if (string == null) {
                string = "";
            }
            json2.put("fe_order_track", string);
            if (string2 != null) {
                text2 = string2;
            }
            json2.put("advertise_app", text2);
            String strH = g.h();
            if (!o.h(strH)) {
                strH = b0.c(context);
            }
            json2.put("uuid", strH);
            json2.put("union_id", g.v());
            json2.put("channel_id", g.u());
            json2.put("appkey", "1b41a7042ce724d9ecaa5a15fe9fab7a");
        } catch (Throwable error2) {
            h.b("JDMob.Security.TrackOrder", error2.getMessage());
        }
        return json2;
    }

    public static void putTrackOrderParams(Context context, JSONObject json2) {
        getAByContext(context);
        if (sharedPreferencesField == null) {
            return;
        }
        if (json2 == null) {
            h.b("JDMob.Security.TrackOrder", "TrackParams is Empty!!!");
            return;
        }
        String strOptString = json2.optString(RecommendMtaUtils.TRACKING);
        String strOptString2 = json2.optString("packageName");
        try {
            SharedPreferences.Editor editorEdit = sharedPreferencesField.edit();
            if (!TextUtils.isEmpty(strOptString)) {
                editorEdit.putString("track_id", strOptString);
            }
            if (!TextUtils.isEmpty(strOptString2)) {
                editorEdit.putString("track_source_name", new String(Base64.encode(strOptString2.getBytes(), 2))).putString("track_signature", d.a(context, strOptString2));
            }
            editorEdit.commit();
        } catch (Throwable unused) {
        }
    }

    private static void getAByContext(Context context) {
        if (sharedPreferencesField == null && context != null) {
            sharedPreferencesField = context.getSharedPreferences("jd_order_identify_encrypt_client", 0);
        }
    }
}
