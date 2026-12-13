package com.jingdong.common.utils;

import android.R;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.jd.framework.json.JDJSONObject;
import com.jingdong.app.mall.home.floor.model.entity.HomeWebFloorViewEntity;
import com.jingdong.common.BaseActivity;
import com.jingdong.common.XView.IXView;
import com.jingdong.common.XView.XViewCallBack;
import com.jingdong.common.XView.XViewEntity;
import com.jingdong.common.XView.XViewHelper;
import com.jingdong.common.entity.Product;
import com.jingdong.common.login.LoginUserBase;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.config.Configuration;
import com.jingdong.jdsdk.config.HostConfig;
import com.jingdong.jdsdk.config.HostConstants;
import com.jingdong.jdsdk.constant.CartConstant;
import com.jingdong.jdsdk.network.toolbox.HttpError;
import com.jingdong.jdsdk.network.toolbox.HttpGroup;
import com.jingdong.jdsdk.network.toolbox.HttpResponse;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import com.jingdong.jdsdk.widget.ToastUtils;
import com.jingdong.sdk.jshopsdk.common.favo.JShopFavStatusEvent;
import com.jingdong.sdk.jshopsdk.common.favo.JShopNewFavToast;
import com.jingdong.sdk.jshopsdk.common.favo.JshopFavoInfoListener;
import com.jingdong.sdk.jshopsdk.common.favo.JshopFavoListener;
import com.jingdong.sdk.log.Log;
import com.jingdong.union.common.config.UnionConstants;
import de.greenrobot.event.EventBus;

/**
 * 逆向注释：`com/jingdong/common/utils/JshopNewFavoUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`FAVO_JSHOP_ALL`、`FAVO_JSHOP_MAIN`、`FOLLOW_GIFT_HAVE`、`FOLLOW_GIFT_NO`、`FOLLOW_HAVE`、`FOLLOW_SUCCESS`、`HAS_CONCERNED`、`MAX_VAL`、`OPT_ERR`、`OPT_SUCCESS`、`PARAM_ERR`、`SOURCE_RPC_ACTIVITY_DETAIL`。
 *
 * <h3>成员方法（22 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>addProductFavorite</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>onEnd</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>onError</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>onProgress</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>onStart</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>showFollowToast</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getFavoStatus</code></td><td>4</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getRefer</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getSourceRpc</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>setRefer</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>setShowAnimationToast</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>setShowToast</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>setSourceRpc</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>getFavoStatus</code></td><td>6</td></tr>
 * <tr><td>15</td><td>public</td><td><code>getFavoStatus</code></td><td>7</td></tr>
 * <tr><td>16</td><td>public</td><td><code>getFavoStatus</code></td><td>7</td></tr>
 * <tr><td>17</td><td>public</td><td><code>getFavoStatus</code></td><td>4</td></tr>
 * <tr><td>18</td><td>public</td><td><code>getFavoStatus</code></td><td>5</td></tr>
 * <tr><td>19</td><td>private</td><td><code>getFavoStatus</code></td><td>8</td></tr>
 * <tr><td>20</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>21</td><td>public</td><td><code>onError</code></td><td>1</td></tr>
 * <tr><td>22</td><td>public</td><td><code>onProgress</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JshopNewFavoUtils {
    public static final int FAVO_JSHOP_ALL = -1;
    public static final int FAVO_JSHOP_MAIN = 0;
    public static final String FOLLOW_GIFT_HAVE = "FOLLD";
    public static final String FOLLOW_GIFT_NO = "NFOLL";
    public static final int FOLLOW_HAVE = 1001;
    public static final int FOLLOW_SUCCESS = 1000;
    public static final String HAS_CONCERNED = "F0402";
    public static final String MAX_VAL = "F0410";
    public static final String OPT_ERR = "F0409";
    public static final String OPT_SUCCESS = "F10000";
    public static final String PARAM_ERR = "F10001";
    public static final String SOURCE_RPC_ACTIVITY_DETAIL = "shop_app_activity_detail";
    public static final String SOURCE_RPC_CUSTOM_CENTER_COMERGIFT = "shop_app_customercenter_comergift";
    public static final String SOURCE_RPC_GOOD_SHOP_FOLLOW = "shop_app_goodshop_follow";
    public static final String SOURCE_RPC_HOME_FOLLOW = "shop_app_home_follow";
    public static final String SOURCE_RPC_MY_FOLLOW_SHOP = "shop_app_myfollows_shop";
    public static final String SOURCE_RPC_SHOPDETAIL_FOLLOW = "shop_app_shopdetail_follow";
    public static final String SOURCE_RPC_SIGN_UNFOLLOW = "shop_app_sign_unfollow";
    private static String TAG = "JshopFavoUtils";
    public static final String TIPS = JdSdk.getInstance().getApplicationContext().getString(mg0.c.field62662);
    public static final String UNLOGIN = "F10002";
    private boolean isShowToast;
    private BaseActivity mActivity;
    public int mFollowCode;
    public String mFollowGiftOptCode;
    public IXView mIXView;
    private String refer;
    private boolean showAnimationToast;
    private String sourceRpc;

    public JshopNewFavoUtils(BaseActivity baseActivity) {
        this.mFollowCode = -1;
        this.mFollowGiftOptCode = "";
        this.isShowToast = true;
        this.showAnimationToast = false;
        this.mActivity = baseActivity;
    }

    public static void addProductFavorite(Product product, final BaseActivity baseActivity) {
        if (product == null) {
            return;
        }
        HttpSetting httpSetting = new HttpSetting();
        httpSetting.setFunctionId("addFavorite");
        httpSetting.setHost(HostConfig.getInstance().getHost(HostConstants.PERSONAL_HOST));
        httpSetting.putJsonParam("wareId", "" + product.getId());
        httpSetting.putJsonParam("isNewText", Boolean.TRUE);
        httpSetting.putJsonParam("pin", LoginUserBase.getLoginUserName());
        httpSetting.setListener(new HttpGroup.OnAllListener() { // from class: com.jingdong.common.utils.JshopNewFavoUtils.2
            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnEndListener
            public void onEnd(HttpResponse httpResponse) {
                Boolean booleanOrNull = httpResponse.getJSONObject().getBooleanOrNull("flag");
                if (booleanOrNull == null || !booleanOrNull.booleanValue()) {
                    return;
                }
                ToastUtils.shortToast(baseActivity, JdSdk.getInstance().getApplicationContext().getString(mg0.c.field62665));
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnErrorListener
            public void onError(HttpError httpError) {
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnProgressListener
            public void onProgress(int index, int index12) {
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnStartListener
            public void onStart() {
            }
        });
        httpSetting.setNotifyUser(true);
        baseActivity.addHttpGroupWithNPSSetting(httpSetting);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showFollowToast(String text2, boolean flag) {
        BaseActivity baseActivity;
        byte b11;
        if (this.isShowToast || !flag) {
            if (!flag) {
                baseActivity = this.mActivity;
                b11 = 1;
            } else {
                if (this.showAnimationToast) {
                    return;
                }
                baseActivity = this.mActivity;
                b11 = 2;
            }
            ToastUtils.showToastInCenter((Context) baseActivity, b11, text2, 0);
        }
    }

    public void getFavoStatus(View view, String text2, JshopFavoListener jshopFavoListener, XViewCallBack xViewCallBack) {
        Log.d(TAG, "getFavoStatus");
        getFavoStatus(view, true, true, text2, false, jshopFavoListener, xViewCallBack, -1);
    }

    public String getRefer() {
        return this.refer;
    }

    public String getSourceRpc() {
        return this.sourceRpc;
    }

    public void setRefer(String text2) {
        this.refer = text2;
    }

    public void setShowAnimationToast(boolean flag) {
        this.showAnimationToast = flag;
    }

    public void setShowToast(boolean flag) {
        this.isShowToast = flag;
    }

    public void setSourceRpc(String text2) {
        this.sourceRpc = text2;
    }

    public JshopNewFavoUtils(BaseActivity baseActivity, boolean flag) {
        this(baseActivity, flag, true);
    }

    public void getFavoStatus(View view, String text2, boolean flag, boolean flag12, JshopFavoListener jshopFavoListener, XViewCallBack xViewCallBack) {
        Log.d(TAG, "getFavoStatus");
        getFavoStatus(view, flag, flag12, text2, false, jshopFavoListener, xViewCallBack, -1);
    }

    public JshopNewFavoUtils(BaseActivity baseActivity, boolean flag, boolean flag12) {
        this(baseActivity, flag, flag12, "", "");
    }

    public void getFavoStatus(View view, String text2, boolean flag, boolean flag12, JshopFavoListener jshopFavoListener, XViewCallBack xViewCallBack, int index) {
        Log.d(TAG, "getFavoStatus");
        getFavoStatus(view, flag, flag12, text2, false, jshopFavoListener, xViewCallBack, index);
    }

    public JshopNewFavoUtils(BaseActivity baseActivity, boolean flag, boolean flag12, String text2, String text22) {
        this.mFollowCode = -1;
        this.mFollowGiftOptCode = "";
        this.mActivity = baseActivity;
        this.showAnimationToast = flag;
        this.isShowToast = flag12;
        this.sourceRpc = text2;
        this.refer = text22;
    }

    public void getFavoStatus(View view, String text2, boolean flag, boolean flag12, boolean flag13, JshopFavoListener jshopFavoListener, XViewCallBack xViewCallBack) {
        Log.d(TAG, "getFavoStatus");
        getFavoStatus(view, flag, flag12, text2, flag13, jshopFavoListener, xViewCallBack, -1);
    }

    public void getFavoStatus(View view, boolean flag, String text2, JshopFavoListener jshopFavoListener) {
        Log.d(TAG, "getFavoStatus");
        getFavoStatus(view, flag, text2, false, jshopFavoListener);
    }

    public void getFavoStatus(View view, boolean flag, String text2, boolean flag12, JshopFavoListener jshopFavoListener) {
        getFavoStatus(view, flag, false, text2, flag12, jshopFavoListener, null, -1);
    }

    private void getFavoStatus(final View view, final boolean flag, final boolean flag12, final String text2, boolean flag13, final JshopFavoListener jshopFavoListener, final XViewCallBack xViewCallBack, final int index) {
        Object objValueOf;
        if (view != null) {
            view.setEnabled(false);
        }
        HttpSetting httpSetting = new HttpSetting();
        httpSetting.setHost(Configuration.getJshopHost());
        httpSetting.setFunctionId("followShop");
        httpSetting.putJsonParam("shopId", text2);
        String text22 = "follow";
        if (flag12) {
            httpSetting.putJsonParam("follow", Boolean.TRUE);
            text22 = "award";
            objValueOf = "true";
        } else {
            objValueOf = Boolean.valueOf(flag);
        }
        httpSetting.putJsonParam(text22, objValueOf);
        if (!TextUtils.isEmpty(this.sourceRpc)) {
            httpSetting.putJsonParam("sourceRpc", this.sourceRpc);
        }
        if (!TextUtils.isEmpty(this.refer)) {
            httpSetting.putJsonParam(UnionConstants.BUNDLE_REFER, this.refer);
        }
        httpSetting.setNotifyUser(false);
        httpSetting.setUseFastJsonParser(true);
        if (flag13) {
            httpSetting.setEffect(1);
        } else {
            httpSetting.setEffect(0);
        }
        httpSetting.setListener(new HttpGroup.OnAllListener() { // from class: com.jingdong.common.utils.JshopNewFavoUtils.1
            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnEndListener
            public void onEnd(HttpResponse httpResponse) {
                BaseActivity baseActivity;
                Runnable runnable;
                JshopNewFavoUtils jshopNewFavoUtils;
                int index12;
                Log.d(JshopNewFavoUtils.TAG, "=======onEnd=============");
                final JDJSONObject fastJsonObject = httpResponse.getFastJsonObject();
                final String text3 = "";
                if (flag12) {
                    JshopNewFavoUtils jshopNewFavoUtils2 = JshopNewFavoUtils.this;
                    jshopNewFavoUtils2.mFollowGiftOptCode = "";
                    jshopNewFavoUtils2.mActivity.post(new Runnable() { // from class: com.jingdong.common.utils.JshopNewFavoUtils.1.2
                        @Override // java.lang.Runnable
                        public void run() {
                            EventBus eventBus;
                            JShopFavStatusEvent jShopFavStatusEvent;
                            JDJSONObject jDJSONObject = fastJsonObject;
                            if (jDJSONObject == null) {
                                JshopNewFavoUtils jshopNewFavoUtils3 = JshopNewFavoUtils.this;
                                jshopNewFavoUtils3.showFollowToast(jshopNewFavoUtils3.mActivity.getString(mg0.c.field62660), false);
                                JshopFavoListener jshopFavoListener2 = jshopFavoListener;
                                if (jshopFavoListener2 != null) {
                                    if (jshopFavoListener2 instanceof JshopFavoInfoListener) {
                                        ((JshopFavoInfoListener) jshopFavoListener2).onFavoInfo(fastJsonObject);
                                    }
                                    jshopFavoListener.onFavoStatus(false);
                                    eventBus = EventBus.getDefault();
                                    jShopFavStatusEvent = new JShopFavStatusEvent(text2, false);
                                    eventBus.post(jShopFavStatusEvent);
                                }
                            } else if (jDJSONObject.optBoolean("follow")) {
                                String strOptString = fastJsonObject.optString("awardUrl");
                                if (TextUtils.isEmpty(strOptString)) {
                                    ToastUtils.showToastInCenter((Context) JshopNewFavoUtils.this.mActivity, (byte) 2, JshopNewFavoUtils.this.mActivity.getString(mg0.c.field62661), 0);
                                } else {
                                    ViewGroup rootFrameLayout = JshopNewFavoUtils.this.mActivity.getRootFrameLayout();
                                    if (rootFrameLayout != null) {
                                        View viewFindViewById = rootFrameLayout.findViewById(R.id.content);
                                        if (viewFindViewById instanceof ViewGroup) {
                                            XViewEntity xViewEntity = new XViewEntity();
                                            xViewEntity.url = strOptString;
                                            xViewEntity.isIntercepted = true;
                                            xViewEntity.needCloseButton = true;
                                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                            JshopNewFavoUtils jshopNewFavoUtils4 = JshopNewFavoUtils.this;
                                            IXView iXView = jshopNewFavoUtils4.mIXView;
                                            if (iXView == null) {
                                                jshopNewFavoUtils4.mIXView = XViewHelper.createXView(jshopNewFavoUtils4.mActivity, (ViewGroup) viewFindViewById, JshopNewFavoUtils.this.mActivity.getClass().getSimpleName(), xViewEntity, xViewCallBack);
                                            } else {
                                                iXView.configXView((ViewGroup) viewFindViewById, xViewEntity, xViewCallBack);
                                            }
                                            JshopNewFavoUtils.this.mIXView.autoShowXView();
                                        }
                                    }
                                }
                                JshopFavoListener jshopFavoListener3 = jshopFavoListener;
                                if (jshopFavoListener3 != null) {
                                    if (jshopFavoListener3 instanceof JshopFavoInfoListener) {
                                        ((JshopFavoInfoListener) jshopFavoListener3).onFavoInfo(fastJsonObject);
                                    }
                                    jshopFavoListener.onFavoStatus(true);
                                    EventBus.getDefault().post(new JShopFavStatusEvent(text2, true));
                                }
                            } else {
                                JshopNewFavoUtils.this.mFollowGiftOptCode = fastJsonObject.optString("optCode");
                                String strOptString2 = fastJsonObject.optString("msg");
                                if (TextUtils.isEmpty(strOptString2)) {
                                    strOptString2 = JshopNewFavoUtils.this.mActivity.getString(mg0.c.field62660);
                                }
                                JshopNewFavoUtils.this.showFollowToast(strOptString2, false);
                                JshopFavoListener jshopFavoListener4 = jshopFavoListener;
                                if (jshopFavoListener4 != null) {
                                    if (jshopFavoListener4 instanceof JshopFavoInfoListener) {
                                        ((JshopFavoInfoListener) jshopFavoListener4).onFavoInfo(fastJsonObject);
                                    }
                                    jshopFavoListener.onFavoStatus(false);
                                    eventBus = EventBus.getDefault();
                                    jShopFavStatusEvent = new JShopFavStatusEvent(text2, false);
                                    eventBus.post(jShopFavStatusEvent);
                                }
                            }
                            View view2 = view;
                            if (view2 != null) {
                                view2.setEnabled(true);
                            }
                        }
                    });
                    return;
                }
                JshopNewFavoUtils.this.mFollowCode = -1;
                String strOptString = fastJsonObject.optString("optCode");
                String strOptString2 = fastJsonObject.optString("msg");
                final String strOptString3 = fastJsonObject.optString("subMsg");
                String strOptString4 = fastJsonObject.optString(CartConstant.KEY_YANBAO_ACTIVITY_FLAG);
                Object obj = fastJsonObject.get("activityInfo");
                fastJsonObject.optInt("state");
                if (HomeWebFloorViewEntity.SOURCE_H5.equals(strOptString4) && index == 0) {
                    try {
                        text3 = (String) obj;
                    } catch (Exception error11) {
                        error11.printStackTrace();
                    }
                }
                final String string = TextUtils.isEmpty(strOptString2) ? JdSdk.getInstance().getApplicationContext().getString(mg0.c.field62666) : strOptString2;
                if (JshopNewFavoUtils.OPT_SUCCESS.equals(strOptString) || JshopNewFavoUtils.TIPS.equals(strOptString2) || JshopNewFavoUtils.HAS_CONCERNED.equals(strOptString)) {
                    if (flag) {
                        if (JshopNewFavoUtils.TIPS.equals(strOptString2) || JshopNewFavoUtils.HAS_CONCERNED.equals(strOptString)) {
                            jshopNewFavoUtils = JshopNewFavoUtils.this;
                            index12 = 1001;
                        } else {
                            jshopNewFavoUtils = JshopNewFavoUtils.this;
                            index12 = 1000;
                        }
                        jshopNewFavoUtils.mFollowCode = index12;
                    }
                    JshopFavoListener jshopFavoListener2 = jshopFavoListener;
                    if (jshopFavoListener2 != null) {
                        if (jshopFavoListener2 instanceof JshopFavoInfoListener) {
                            ((JshopFavoInfoListener) jshopFavoListener2).onFavoInfo(fastJsonObject);
                        }
                        jshopFavoListener.onFavoStatus(flag);
                        EventBus.getDefault().post(new JShopFavStatusEvent(text2, flag));
                    }
                    JshopNewFavoUtils.this.mActivity.post(new Runnable() { // from class: com.jingdong.common.utils.JshopNewFavoUtils.1.3
                        @Override // java.lang.Runnable
                        public void run() {
                            if (TextUtils.isEmpty(text3)) {
                                if (JshopNewFavoUtils.this.showAnimationToast && JshopNewFavoUtils.this.isShowToast) {
                                    JShopNewFavToast jShopNewFavToast = new JShopNewFavToast(JshopNewFavoUtils.this.mActivity);
                                    if (flag) {
                                        jShopNewFavToast.show(0, string, strOptString3);
                                        return;
                                    } else {
                                        jShopNewFavToast.show(1, string, strOptString3, 2000);
                                        return;
                                    }
                                }
                                return;
                            }
                            ViewGroup rootFrameLayout = JshopNewFavoUtils.this.mActivity.getRootFrameLayout();
                            if (rootFrameLayout != null) {
                                View viewFindViewById = rootFrameLayout.findViewById(R.id.content);
                                if (viewFindViewById instanceof ViewGroup) {
                                    XViewEntity xViewEntity = new XViewEntity();
                                    xViewEntity.url = text3;
                                    xViewEntity.isIntercepted = true;
                                    xViewEntity.needCloseButton = false;
                                    JshopNewFavoUtils jshopNewFavoUtils3 = JshopNewFavoUtils.this;
                                    IXView iXView = jshopNewFavoUtils3.mIXView;
                                    if (iXView == null) {
                                        jshopNewFavoUtils3.mIXView = XViewHelper.createXView(jshopNewFavoUtils3.mActivity, (ViewGroup) viewFindViewById, JshopNewFavoUtils.this.mActivity.getClass().getSimpleName(), xViewEntity, null);
                                    } else {
                                        iXView.configXView((ViewGroup) viewFindViewById, xViewEntity, null);
                                    }
                                    JshopNewFavoUtils.this.mIXView.autoShowXView();
                                }
                            }
                        }
                    });
                    baseActivity = JshopNewFavoUtils.this.mActivity;
                    runnable = new Runnable() { // from class: com.jingdong.common.utils.JshopNewFavoUtils.1.4
                        @Override // java.lang.Runnable
                        public void run() {
                            JshopNewFavoUtils.this.showFollowToast(string, true);
                        }
                    };
                } else if (JshopNewFavoUtils.PARAM_ERR.equals(strOptString)) {
                    JshopFavoListener jshopFavoListener3 = jshopFavoListener;
                    if (jshopFavoListener3 != null) {
                        if (jshopFavoListener3 instanceof JshopFavoInfoListener) {
                            ((JshopFavoInfoListener) jshopFavoListener3).onFavoInfo(fastJsonObject);
                        }
                        jshopFavoListener.onError();
                    }
                    baseActivity = JshopNewFavoUtils.this.mActivity;
                    runnable = new Runnable() { // from class: com.jingdong.common.utils.JshopNewFavoUtils.1.5
                        @Override // java.lang.Runnable
                        public void run() {
                            JshopNewFavoUtils.this.showFollowToast(string, false);
                        }
                    };
                } else if (JshopNewFavoUtils.MAX_VAL.equals(strOptString)) {
                    JshopFavoListener jshopFavoListener4 = jshopFavoListener;
                    if (jshopFavoListener4 != null) {
                        if (jshopFavoListener4 instanceof JshopFavoInfoListener) {
                            ((JshopFavoInfoListener) jshopFavoListener4).onFavoInfo(fastJsonObject);
                        }
                        jshopFavoListener.onError();
                    }
                    baseActivity = JshopNewFavoUtils.this.mActivity;
                    runnable = new Runnable() { // from class: com.jingdong.common.utils.JshopNewFavoUtils.1.6
                        @Override // java.lang.Runnable
                        public void run() {
                            JshopNewFavoUtils.this.showFollowToast(string, false);
                        }
                    };
                } else if (JshopNewFavoUtils.OPT_ERR.equals(strOptString)) {
                    JshopFavoListener jshopFavoListener5 = jshopFavoListener;
                    if (jshopFavoListener5 != null) {
                        if (jshopFavoListener5 instanceof JshopFavoInfoListener) {
                            ((JshopFavoInfoListener) jshopFavoListener5).onFavoInfo(fastJsonObject);
                        }
                        jshopFavoListener.onError();
                    }
                    baseActivity = JshopNewFavoUtils.this.mActivity;
                    runnable = new Runnable() { // from class: com.jingdong.common.utils.JshopNewFavoUtils.1.7
                        @Override // java.lang.Runnable
                        public void run() {
                            JshopNewFavoUtils.this.showFollowToast(string, false);
                        }
                    };
                } else {
                    baseActivity = JshopNewFavoUtils.this.mActivity;
                    runnable = new Runnable() { // from class: com.jingdong.common.utils.JshopNewFavoUtils.1.8
                        @Override // java.lang.Runnable
                        public void run() {
                            JshopNewFavoUtils.this.showFollowToast(string, false);
                        }
                    };
                }
                baseActivity.post(runnable);
                JshopNewFavoUtils.this.mActivity.post(new Runnable() { // from class: com.jingdong.common.utils.JshopNewFavoUtils.1.9
                    @Override // java.lang.Runnable
                    public void run() {
                        View view2 = view;
                        if (view2 != null) {
                            view2.setEnabled(true);
                        }
                    }
                }, 500);
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnErrorListener
            public void onError(final HttpError httpError) {
                Log.d(JshopNewFavoUtils.TAG, "======onerror=====");
                JshopNewFavoUtils.this.mActivity.post(new Runnable() { // from class: com.jingdong.common.utils.JshopNewFavoUtils.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Context applicationContext;
                        int index12;
                        String string;
                        View view2 = view;
                        if (view2 != null) {
                            view2.setEnabled(true);
                        }
                        if (flag12) {
                            HttpError httpError2 = httpError;
                            string = (httpError2 == null || httpError2.getHttpResponse() == null || httpError.getHttpResponse().getJSONObject() == null) ? "" : httpError.getHttpResponse().getJSONObject().optString("msg");
                            if (TextUtils.isEmpty(string)) {
                                applicationContext = JshopNewFavoUtils.this.mActivity;
                                index12 = mg0.c.field62660;
                            }
                            JshopNewFavoUtils.this.showFollowToast(string, false);
                        }
                        applicationContext = JdSdk.getInstance().getApplicationContext();
                        index12 = mg0.c.field62666;
                        string = applicationContext.getString(index12);
                        JshopNewFavoUtils.this.showFollowToast(string, false);
                    }
                });
                JshopFavoListener jshopFavoListener2 = jshopFavoListener;
                if (jshopFavoListener2 != null) {
                    jshopFavoListener2.onError();
                }
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnProgressListener
            public void onProgress(int index12, int index13) {
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnStartListener
            public void onStart() {
                Log.d(JshopNewFavoUtils.TAG, "onStart");
            }
        });
        this.mActivity.getHttpGroupaAsynPool().add(httpSetting);
    }
}
