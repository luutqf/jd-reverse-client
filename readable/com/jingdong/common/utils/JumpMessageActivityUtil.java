package com.jingdong.common.utils;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.jd.framework.json.JDJSONObject;
import com.jingdong.common.deeplinkhelper.DeepLinkCommonHelper;
import com.jingdong.common.deeplinkhelper.DeepLinkLoginHelper;
import com.jingdong.common.login.ILogin;
import com.jingdong.common.login.LoginUserBase;
import com.jingdong.common.messagecenter.NotificationMessageSummary;
import com.jingdong.common.promotelogin.PromoteChannelInfo;
import com.jingdong.common.promotelogin.PromoteLoginUtils;
import java.lang.ref.WeakReference;

/**
 * 逆向注释：`com/jingdong/common/utils/JumpMessageActivityUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`NEW_VERSION`、`OLD_VERSION`、`UNKNOWN_VERSION`。
 *
 * <h3>成员方法（13 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getVersion</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>jumpToCommonPage</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>jumpToGroupSessionListActivity</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>jumpToMessageCenter</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>onSuccess</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>jumpToSecond</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>jumpToSetting</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>jumpToShield</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>productDetailjumpToMessageCenter</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>setVersion</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>jumpToMessageCenter</code></td><td>2</td></tr>
 * <tr><td>12</td><td>public</td><td><code>jumpToMessageCenter</code></td><td>3</td></tr>
 * <tr><td>13</td><td>public</td><td><code>onSuccess</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JumpMessageActivityUtil {
    private static final String MESSAGE_CENTER_KEY = "messagecenterkey";
    public static final int NEW_VERSION = 1;
    public static final int OLD_VERSION = 0;
    public static final int UNKNOWN_VERSION = -1;
    private static int version = -1;

    public static int getVersion() {
        setVersion(1);
        return version;
    }

    public static void jumpToCommonPage(Context context, Bundle bundle) {
        DeepLinkCommonHelper.startActivityDirect(context, MessageConsts.HOST_MESSAGE_CENTER_COMMON_PAGE_ACTIVITY, bundle);
    }

    public static void jumpToGroupSessionListActivity(Context context, Bundle bundle) {
    }

    public static void jumpToMessageCenter(Context context) {
        final WeakReference weakReference = new WeakReference(context);
        if (JDPrivacyHelper.isAcceptPrivacy(context) || LoginUserBase.hasLogin() || !(context instanceof Activity)) {
            DeepLinkLoginHelper.startLoginActivity(context, null, new ILogin() { // from class: com.jingdong.common.utils.JumpMessageActivityUtil.2
                @Override // com.jingdong.common.login.ILogin
                public void onSuccess(String text) {
                    Context context2 = (Context) weakReference.get();
                    if (context2 == null || !JumpMessageActivityUtil.MESSAGE_CENTER_KEY.equals(text)) {
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString("deeplinkTime", String.valueOf(System.currentTimeMillis()));
                    DeepLinkCommonHelper.startActivityDirect(context2, DeepLinkCommonHelper.HOST_MESSAGE_CENTER_ACTIVITY, bundle);
                }
            }, MESSAGE_CENTER_KEY);
            return;
        }
        JDJSONObject jDJSONObject = new JDJSONObject();
        jDJSONObject.put("channelId", (Object) "11639");
        jDJSONObject.put(PromoteChannelInfo.GROW_LINK, (Object) "1");
        jDJSONObject.put(PromoteChannelInfo.KEY_CLICK, (Object) "1");
        PromoteLoginUtils.startPromoteLogin((Activity) context, jDJSONObject, new ILogin() { // from class: com.jingdong.common.utils.JumpMessageActivityUtil.1
            @Override // com.jingdong.common.login.ILogin
            public void onSuccess(String text) {
                Context context2 = (Context) weakReference.get();
                if (context2 != null) {
                    Bundle bundle = new Bundle();
                    bundle.putString("deeplinkTime", String.valueOf(System.currentTimeMillis()));
                    DeepLinkCommonHelper.startActivityDirect(context2, DeepLinkCommonHelper.HOST_MESSAGE_CENTER_ACTIVITY, bundle);
                }
            }
        });
    }

    public static void jumpToSecond(Context context, Bundle bundle) {
    }

    public static void jumpToSetting(Context context) {
        DeepLinkCommonHelper.startActivityDirect(context, DeepLinkCommonHelper.HOST_MESSAGE_CENTER_SETTING_ACTIVITY, null);
    }

    public static void jumpToShield(Context context) {
        DeepLinkCommonHelper.startActivityDirect(context, DeepLinkCommonHelper.HOST_MESSAGE_CENTER_SHIELD_ACTIVITY, null);
    }

    public static void productDetailjumpToMessageCenter(Context context) {
        jumpToMessageCenter(context);
    }

    public static void setVersion(int index) {
        if (version < index) {
            version = index;
        }
    }

    public static void jumpToMessageCenter(Context context, final Bundle bundle) {
        final WeakReference weakReference = new WeakReference(context);
        if (JDPrivacyHelper.isAcceptPrivacy(context) || LoginUserBase.hasLogin() || !(context instanceof Activity)) {
            DeepLinkLoginHelper.startLoginActivity(context, null, new ILogin() { // from class: com.jingdong.common.utils.JumpMessageActivityUtil.6
                @Override // com.jingdong.common.login.ILogin
                public void onSuccess(String text) {
                    Context context2 = (Context) weakReference.get();
                    if (context2 == null || !JumpMessageActivityUtil.MESSAGE_CENTER_KEY.equals(text)) {
                        return;
                    }
                    bundle.putString("deeplinkTime", String.valueOf(System.currentTimeMillis()));
                    DeepLinkCommonHelper.startActivityDirect(context2, DeepLinkCommonHelper.HOST_MESSAGE_CENTER_ACTIVITY, bundle);
                }
            }, MESSAGE_CENTER_KEY);
            return;
        }
        JDJSONObject jDJSONObject = new JDJSONObject();
        jDJSONObject.put("channelId", (Object) "11639");
        jDJSONObject.put(PromoteChannelInfo.GROW_LINK, (Object) "1");
        jDJSONObject.put(PromoteChannelInfo.KEY_CLICK, (Object) "1");
        PromoteLoginUtils.startPromoteLogin((Activity) context, jDJSONObject, new ILogin() { // from class: com.jingdong.common.utils.JumpMessageActivityUtil.5
            @Override // com.jingdong.common.login.ILogin
            public void onSuccess(String text) {
                Context context2 = (Context) weakReference.get();
                if (context2 != null) {
                    bundle.putString("deeplinkTime", String.valueOf(System.currentTimeMillis()));
                    DeepLinkCommonHelper.startActivityDirect(context2, DeepLinkCommonHelper.HOST_MESSAGE_CENTER_ACTIVITY, bundle);
                }
            }
        });
    }

    public static void jumpToMessageCenter(Context context, final String text, final String text2) {
        final WeakReference weakReference = new WeakReference(context);
        if (JDPrivacyHelper.isAcceptPrivacy(context) || LoginUserBase.hasLogin() || !(context instanceof Activity)) {
            DeepLinkLoginHelper.startLoginActivity(context, null, new ILogin() { // from class: com.jingdong.common.utils.JumpMessageActivityUtil.4
                @Override // com.jingdong.common.login.ILogin
                public void onSuccess(String text3) {
                    Context context2 = (Context) weakReference.get();
                    if (context2 == null || !JumpMessageActivityUtil.MESSAGE_CENTER_KEY.equals(text3)) {
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString("channel", text);
                    bundle.putString(NotificationMessageSummary.TAB, text2);
                    bundle.putString("deeplinkTime", String.valueOf(System.currentTimeMillis()));
                    DeepLinkCommonHelper.startActivityDirect(context2, DeepLinkCommonHelper.HOST_MESSAGE_CENTER_ACTIVITY, bundle);
                }
            }, MESSAGE_CENTER_KEY);
            return;
        }
        JDJSONObject jDJSONObject = new JDJSONObject();
        jDJSONObject.put("channelId", (Object) "11639");
        jDJSONObject.put(PromoteChannelInfo.GROW_LINK, (Object) "1");
        jDJSONObject.put(PromoteChannelInfo.KEY_CLICK, (Object) "1");
        PromoteLoginUtils.startPromoteLogin((Activity) context, jDJSONObject, new ILogin() { // from class: com.jingdong.common.utils.JumpMessageActivityUtil.3
            @Override // com.jingdong.common.login.ILogin
            public void onSuccess(String text3) {
                Context context2 = (Context) weakReference.get();
                if (context2 != null) {
                    Bundle bundle = new Bundle();
                    bundle.putString("channel", text);
                    bundle.putString(NotificationMessageSummary.TAB, text2);
                    bundle.putString("deeplinkTime", String.valueOf(System.currentTimeMillis()));
                    DeepLinkCommonHelper.startActivityDirect(context2, DeepLinkCommonHelper.HOST_MESSAGE_CENTER_ACTIVITY, bundle);
                }
            }
        });
    }
}
