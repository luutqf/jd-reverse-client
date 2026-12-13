package com.jingdong.common.utils;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.utils.Md5Encrypt;
import com.jingdong.sdk.baseinfo.BaseInfo;
import com.jingdong.sdk.threadpool.ThreadManager;
import javax.annotation.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/BssidFetcher.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`TAG`。
 *
 * <h3>成员方法（5 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>bssidFormat</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getBssid</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>updateBssid</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class BssidFetcher {
    public static final String TAG = "BssidFetcher";
    private volatile String bssid;
    private volatile String bssidMd5;

    private static class InnerHolder {
        private static final BssidFetcher instance = new BssidFetcher();

        private InnerHolder() {
        }
    }

    private BssidFetcher() {
        this.bssid = null;
        this.bssidMd5 = "unknown";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String bssidFormat(String text2) {
        String[] strArrSplit = text2.split(TNConstants.COLON);
        StringBuilder sb2 = new StringBuilder();
        for (int index = 0; strArrSplit != null && index < strArrSplit.length; index++) {
            String strSubstring = strArrSplit[index];
            if (strSubstring.startsWith("0") && strSubstring.length() == 2) {
                strSubstring = strSubstring.substring(1, 2);
            }
            if (index != strArrSplit.length - 1) {
                strSubstring = strSubstring + TNConstants.COLON;
            }
            sb2.append(strSubstring);
        }
        return sb2.toString();
    }

    public static final BssidFetcher getInstance() {
        return InnerHolder.instance;
    }

    @Nullable
    public synchronized String getBssid() {
        return this.bssidMd5;
    }

    public void updateBssid(final boolean flag, final boolean flag12) {
        ThreadManager.light().post(new Runnable() { // from class: com.jingdong.common.utils.BssidFetcher.1
            /* JADX WARN: Code duplicated, block: B:27:0x0059  */
            @Override // java.lang.Runnable
            @SuppressLint({"MissingPermission"})
            public void run() {
                String wifiBSSID;
                String strMd5 = "unknown";
                if (flag && flag12) {
                    int index = 0;
                    do {
                        wifiBSSID = BaseInfo.getWifiBSSID(JdSdk.getInstance().getApplicationContext());
                        if (TextUtils.isEmpty(wifiBSSID)) {
                            try {
                                Thread.sleep(50L);
                            } catch (InterruptedException unused) {
                            }
                            index++;
                        }
                        if (!TextUtils.isEmpty(wifiBSSID)) {
                            break;
                        }
                    } while (index < 3);
                    if (TextUtils.isEmpty(wifiBSSID) || TextUtils.equals(BssidFetcher.this.bssid, wifiBSSID)) {
                        wifiBSSID = null;
                    } else if (!wifiBSSID.equalsIgnoreCase("02:00:00:00:00:00")) {
                        try {
                            strMd5 = Md5Encrypt.md5(BssidFetcher.this.bssidFormat(wifiBSSID));
                        } catch (Exception error11) {
                            error11.printStackTrace();
                        }
                    }
                } else {
                    wifiBSSID = null;
                }
                BssidFetcher.this.bssid = wifiBSSID;
                BssidFetcher.this.bssidMd5 = strMd5;
            }
        });
    }
}
