package com.jingdong.common.deeplinkhelper;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.jingdong.common.login.ILogin;
import com.jingdong.common.utils.ActivityClickReportUtils;
import com.jingdong.sdk.deeplink.DeepLinkDispatch;
import com.jingdong.sdk.deeplink.DeepLinkUri;
import com.jingdong.sdk.oklog.OKLog;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkPersonalCommonHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`HOST_CARD_MANAGER_ACTIVITY`、`HOST_MINI_PD_PAGE`、`HOST_MORE_ENTRANCE_LIST_ACTIVITY`、`HOST_MORE_GAME_INTERACTION_ACTIVITY`、`HOST_NEW_USER_MANAGER_ACTIVITY`、`HOST_PERSONAL_MULTI_PAGE_ACTIVITY`、`HOST_SWITCH_MODE_ACTIVITY`、`HOST_SWITCH_MODE_TN_ACTIVITY`、`HOST_USER_MANAGER_PLAN_B_ACTIVITY`、`HOST_USER_SECOND_ACTIVITY`。
 *
 * <h3>成员方法（10 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>startCardManagerActivity</code></td><td>3</td></tr>
 * <tr><td>2</td><td>public</td><td><code>startMoreEntranceListActivity</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>startMoreGameInteractionActivity</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>onSuccess</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>startNewUserManagerActivity</code></td><td>2</td></tr>
 * <tr><td>6</td><td>public</td><td><code>startPersonalMultiTabActivity</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>startSwitchModeActivity</code></td><td>2</td></tr>
 * <tr><td>8</td><td>public</td><td><code>startSwitchModeTnActivity</code></td><td>2</td></tr>
 * <tr><td>9</td><td>public</td><td><code>startUserManagerActivity</code></td><td>2</td></tr>
 * <tr><td>10</td><td>public</td><td><code>startUserSecondActivity</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkPersonalCommonHelper {
    public static final String HOST_CARD_MANAGER_ACTIVITY = "cardmanageractivity";
    public static final String HOST_MINI_PD_PAGE = "minipdpagenew";
    public static final String HOST_MORE_ENTRANCE_LIST_ACTIVITY = "moreentrancelistactivity";
    public static final String HOST_MORE_GAME_INTERACTION_ACTIVITY = "moregameinteractionactivity";
    public static final String HOST_NEW_USER_MANAGER_ACTIVITY = "newusermanagerbactivity";
    public static final String HOST_PERSONAL_MULTI_PAGE_ACTIVITY = "personalmultitabactivity";
    public static final String HOST_SWITCH_MODE_ACTIVITY = "switchmodeactivity";
    public static final String HOST_SWITCH_MODE_TN_ACTIVITY = "switchmodetnactivity";
    public static final String HOST_USER_MANAGER_PLAN_B_ACTIVITY = "usermanagerplanbactivity";
    public static final String HOST_USER_SECOND_ACTIVITY = "usersecondactivity";

    public static void startCardManagerActivity(Context context, Bundle bundle, boolean flag) {
        DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_CARD_MANAGER_ACTIVITY).toString(), bundle);
    }

    public static void startMoreEntranceListActivity(Context context, Bundle bundle) {
        DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_MORE_ENTRANCE_LIST_ACTIVITY).toString(), bundle);
    }

    public static void startMoreGameInteractionActivity(final Context context, final Bundle bundle) {
        try {
            final String string = new DeepLinkUri.Builder().scheme("jingdong").host(HOST_MORE_GAME_INTERACTION_ACTIVITY).toString();
            DeepLinkLoginHelper.startLoginActivity(context, bundle, new ILogin() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkPersonalCommonHelper.1
                @Override // com.jingdong.common.login.ILogin
                public void onSuccess(String text2) {
                    if (TextUtils.equals(text2, string)) {
                        if (OKLog.D) {
                            OKLog.d("startMoreGameInteractionActivity", "startMoreGameInteractionActivity onSuccess host: " + string);
                        }
                        DeepLinkDispatch.startActivityDirect(context, string, bundle);
                    }
                }
            }, string);
        } catch (Exception error11) {
            if (OKLog.D) {
                OKLog.d("startMoreGameInteractionActivity", "startMoreGameInteractionActivity error: " + error11);
            }
        }
    }

    public static void startNewUserManagerActivity(Context context, Bundle bundle) {
        DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_NEW_USER_MANAGER_ACTIVITY).toString(), bundle);
    }

    public static void startPersonalMultiTabActivity(Context context, Bundle bundle) {
        DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_PERSONAL_MULTI_PAGE_ACTIVITY).toString(), bundle);
    }

    public static void startSwitchModeActivity(Context context, Bundle bundle) {
        ActivityClickReportUtils.report(context, HOST_SWITCH_MODE_ACTIVITY);
        DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_SWITCH_MODE_ACTIVITY).toString(), bundle);
    }

    public static void startSwitchModeTnActivity(Context context, Bundle bundle) {
        DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_SWITCH_MODE_TN_ACTIVITY).toString(), bundle);
    }

    public static void startUserManagerActivity(Context context, Bundle bundle) {
        ActivityClickReportUtils.report(context, HOST_USER_MANAGER_PLAN_B_ACTIVITY);
        startNewUserManagerActivity(context, bundle);
    }

    public static void startUserSecondActivity(Context context, Bundle bundle, boolean flag) {
        ActivityClickReportUtils.report(context, "usersecondactivity");
        DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host("usersecondactivity").toString(), bundle);
    }
}
