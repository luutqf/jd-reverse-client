package com.jingdong.common.utils;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.jingdong.app.mall.bundle.marketing_sdk.contacts.ContactUtils;
import com.jingdong.app.mall.bundle.marketing_sdk.contacts.listener.IContactAuthListener;
import com.jingdong.app.mall.bundle.marketing_sdk.contacts.listener.IContactAuthStatusListener;
import com.jingdong.app.mall.bundle.marketing_sdk.contacts.listener.IContactUploadListener;
import com.jingdong.common.web.IRouterParams;
import com.jingdong.corelib.utils.Log;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/utils/JDContactUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`CLASS_NAME`、`NAME`、`PERMISSION_METHOD_NAME`、`REQUEST_CODE_READ_CONTACTS`。
 *
 * <h3>成员方法（15 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>checkAuth</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>updateAuthStatusResult</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>gotoSetting</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>gotoSmsPage</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>handlePickData</code></td><td>3</td></tr>
 * <tr><td>6</td><td>public</td><td><code>updateUploadResult</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>hasContactPermission</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>phoneBookAuth</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>updateAuthResult</code></td><td>2</td></tr>
 * <tr><td>10</td><td>public</td><td><code>phoneBookAuthCancel</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>pickAndGetResult</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>requestContactPermission</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>requestContactPermissionDefault</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>upload</code></td><td>1</td></tr>
 * <tr><td>15</td><td>private</td><td><code>requestContactPermission</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDContactUtil {
    public static final String CLASS_NAME = "com.jingdong.app.mall.bundle.marketing_sdk.contacts.ContactUtils";
    public static final String NAME = "ContactUtils";
    public static final String PERMISSION_METHOD_NAME = "onClick";
    public static final int REQUEST_CODE_READ_CONTACTS = 1110;
    private static IRouterParams routerParams;

    public static void checkAuth(final IRouterParams iRouterParams) {
        if (iRouterParams == null) {
            return;
        }
        try {
            String string = "";
            if (iRouterParams.getRouterParam() != null && !TextUtils.isEmpty(iRouterParams.getRouterParam())) {
                string = new JSONObject(iRouterParams.getRouterParam()).getString("actId");
            }
            ContactUtils.checkAuth(string, new IContactAuthStatusListener() { // from class: com.jingdong.common.utils.JDContactUtil.1
                @Override // com.jingdong.app.mall.bundle.marketing_sdk.contacts.listener.IContactAuthStatusListener
                public void updateAuthStatusResult(int index, int index12) {
                    try {
                        JSONObject json2 = new JSONObject();
                        json2.put("code", index);
                        json2.put("status", index12);
                        iRouterParams.onCallBack(json2);
                    } catch (Exception unused) {
                    }
                }
            });
        } catch (Exception unused) {
        }
    }

    public static void gotoSetting(IRouterParams iRouterParams) {
        if (iRouterParams == null || iRouterParams.getContext() == null) {
            return;
        }
        try {
            ContactUtils.gotoSetting((Activity) iRouterParams.getContext());
        } catch (Exception unused) {
        }
    }

    public static void gotoSmsPage(IRouterParams iRouterParams) {
        if (iRouterParams == null || iRouterParams.getContext() == null) {
            return;
        }
        try {
            if (iRouterParams.getRouterParam() == null || TextUtils.isEmpty(iRouterParams.getRouterParam())) {
                return;
            }
            JSONObject json2 = new JSONObject(iRouterParams.getRouterParam());
            ContactUtils.gotoSmsPage((Activity) iRouterParams.getContext(), json2.getString("phoneNumber"), json2.getString("content"));
        } catch (Exception unused) {
        }
    }

    public static void handlePickData(Activity activity, Intent intent, int index) {
        IRouterParams iRouterParams;
        try {
            String string = "";
            final IRouterParams iRouterParams2 = routerParams;
            if (-1 != index) {
                JSONObject json2 = new JSONObject();
                json2.put("code", 1);
                json2.put("msg", "result fail");
                if (iRouterParams2 != null) {
                    iRouterParams2.onCallBack(json2);
                }
                if (iRouterParams != null) {
                    return;
                } else {
                    return;
                }
            }
            if (iRouterParams2 != null && iRouterParams2.getRouterParam() != null && !TextUtils.isEmpty(iRouterParams2.getRouterParam())) {
                string = new JSONObject(iRouterParams2.getRouterParam()).getString("actId");
            }
            Log.e("JDContactUtil", "actId" + string);
            ContactUtils.handlePickData(activity, string, intent, new IContactUploadListener() { // from class: com.jingdong.common.utils.JDContactUtil.4
                @Override // com.jingdong.app.mall.bundle.marketing_sdk.contacts.listener.IContactUploadListener
                public void updateUploadResult(JSONObject json22) {
                    try {
                        JSONObject json3 = new JSONObject();
                        if (json22 != null) {
                            json3.put("code", json22.optInt("code"));
                            json3.put("msg", json22.optString("msg"));
                        }
                        Log.e("JDContactUtil", json3.toString());
                        IRouterParams iRouterParams3 = iRouterParams2;
                        if (iRouterParams3 != null) {
                            iRouterParams3.onCallBack(json3);
                        }
                    } catch (Exception unused) {
                        IRouterParams iRouterParams4 = iRouterParams2;
                        if (iRouterParams4 != null) {
                            iRouterParams4.onCallBack(null);
                        }
                    }
                }
            });
        } catch (Exception unused) {
        } finally {
            if (routerParams != null) {
                routerParams = null;
            }
        }
    }

    public static boolean hasContactPermission(IRouterParams iRouterParams) {
        return false;
    }

    public static void phoneBookAuth(final IRouterParams iRouterParams) {
        if (iRouterParams == null) {
            return;
        }
        try {
            String string = "";
            if (iRouterParams.getRouterParam() != null && !TextUtils.isEmpty(iRouterParams.getRouterParam())) {
                string = new JSONObject(iRouterParams.getRouterParam()).getString("actId");
            }
            ContactUtils.phoneBookAuth(string, new IContactAuthListener() { // from class: com.jingdong.common.utils.JDContactUtil.2
                @Override // com.jingdong.app.mall.bundle.marketing_sdk.contacts.listener.IContactAuthListener
                public void updateAuthResult(int index, String text2) {
                    try {
                        JSONObject json2 = new JSONObject();
                        json2.put("code", index);
                        json2.put("msg", text2);
                        iRouterParams.onCallBack(json2);
                    } catch (Exception unused) {
                    }
                }
            });
        } catch (Exception unused) {
        }
    }

    public static void phoneBookAuthCancel(final IRouterParams iRouterParams) {
        if (iRouterParams == null) {
            return;
        }
        try {
            String string = "";
            if (iRouterParams.getRouterParam() != null && !TextUtils.isEmpty(iRouterParams.getRouterParam())) {
                string = new JSONObject(iRouterParams.getRouterParam()).getString("actId");
            }
            ContactUtils.phoneBookAuthCancel(string, new IContactAuthListener() { // from class: com.jingdong.common.utils.JDContactUtil.3
                @Override // com.jingdong.app.mall.bundle.marketing_sdk.contacts.listener.IContactAuthListener
                public void updateAuthResult(int index, String text2) {
                    try {
                        JSONObject json2 = new JSONObject();
                        json2.put("code", index);
                        json2.put("msg", text2);
                        iRouterParams.onCallBack(json2);
                    } catch (Exception unused) {
                    }
                }
            });
        } catch (Exception unused) {
        }
    }

    public static void pickAndGetResult(IRouterParams iRouterParams) {
        if (iRouterParams == null || iRouterParams.getContext() == null) {
            return;
        }
        try {
            routerParams = iRouterParams;
            ContactUtils.gotoContact((Activity) iRouterParams.getContext());
            Log.e("JDContactUtil", "pickAndGetResult");
        } catch (Exception unused) {
        }
    }

    public static void requestContactPermission(IRouterParams iRouterParams) {
        requestContactPermission(iRouterParams, false);
    }

    public static void requestContactPermissionDefault(IRouterParams iRouterParams) {
        requestContactPermission(iRouterParams, true);
    }

    public static void upload(IRouterParams iRouterParams) {
        if (iRouterParams == null || iRouterParams.getContext() == null) {
            return;
        }
        try {
            iRouterParams.onCallBack(new JSONObject());
        } catch (Exception unused) {
        }
    }

    private static void requestContactPermission(IRouterParams iRouterParams, boolean flag) {
        if (iRouterParams == null || iRouterParams.getContext() == null) {
            return;
        }
        try {
            iRouterParams.onCallBack(new JSONObject());
        } catch (Exception unused) {
        }
    }
}
