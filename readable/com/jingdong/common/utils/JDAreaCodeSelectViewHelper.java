package com.jingdong.common.utils;

import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.FragmentActivity;
import com.jd.framework.json.JDJSON;
import com.jd.framework.json.JDJSONObject;
import com.jingdong.common.frame.IMyActivity;
import com.jingdong.common.frame.JDHandler;
import com.jingdong.common.network.HttpGroupUtils;
import com.jingdong.common.ui.JDAreaCodeSelectView;
import com.jingdong.common.ui.address.entity.AreaBeanVO;
import com.jingdong.corelib.utils.Log;
import com.jingdong.jdsdk.config.Configuration;
import com.jingdong.jdsdk.network.toolbox.HttpError;
import com.jingdong.jdsdk.network.toolbox.HttpGroup;
import com.jingdong.jdsdk.network.toolbox.HttpResponse;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import java.util.ArrayList;
import java.util.List;

/**
 * 逆向注释：`com/jingdong/common/utils/JDAreaCodeSelectViewHelper.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（16 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>close</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>loadAreaCode</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>onAreaCodeSelected</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>reloadData</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>showData</code></td><td>2</td></tr>
 * <tr><td>6</td><td>public</td><td><code>destroy</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getView</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>queryAreaCodeData</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>onEnd</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>onError</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>onProgress</code></td><td>2</td></tr>
 * <tr><td>13</td><td>public</td><td><code>onStart</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>setData</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>setOnAreaCodeListener</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>showAreaCode</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDAreaCodeSelectViewHelper extends FragmentActivity {
    private static final String TAG = "JDAreaCodeSelectViewHelper";
    private JDAreaCodeSelectView jdAreaCodeSelectView;
    private JDAreaCodeSelectView.OnAreaCodeLoadCompletedListener listener;
    private FragmentActivity mMyActivity;
    private OnAreaCodeListener mOnAreaCodeListener;
    private boolean mIsDestroy = false;
    private JDAreaCodeSelectView.AreaCodeHelper areaCodeHelper = new JDAreaCodeSelectView.AreaCodeHelper() { // from class: com.jingdong.common.utils.JDAreaCodeSelectViewHelper.1
        @Override // com.jingdong.common.ui.JDAreaCodeSelectView.AreaCodeHelper
        public void close() {
            if (JDAreaCodeSelectViewHelper.this.mOnAreaCodeListener != null) {
                JDAreaCodeSelectViewHelper.this.mOnAreaCodeListener.onClose();
            }
        }

        @Override // com.jingdong.common.ui.JDAreaCodeSelectView.AreaCodeHelper
        public void loadAreaCode(JDAreaCodeSelectView.OnAreaCodeLoadCompletedListener onAreaCodeLoadCompletedListener) {
            JDAreaCodeSelectViewHelper.this.listener = onAreaCodeLoadCompletedListener;
            JDAreaCodeSelectViewHelper.this.queryAreaCodeData("action");
        }

        @Override // com.jingdong.common.ui.JDAreaCodeSelectView.AreaCodeHelper
        public void onAreaCodeSelected(AreaBeanVO areaBeanVO) {
            if (JDAreaCodeSelectViewHelper.this.mOnAreaCodeListener != null) {
                JDAreaCodeSelectViewHelper.this.mOnAreaCodeListener.onAreaCodeSelected(areaBeanVO);
            }
        }

        @Override // com.jingdong.common.ui.JDAreaCodeSelectView.AreaCodeHelper
        public void reloadData() {
        }
    };
    private JDHandler mJDHandler = new JDHandler();

    public interface OnAreaCodeListener {
        void onAreaCodeSelected(AreaBeanVO areaBeanVO);

        void onClose();

        void onLoadAreaCode(boolean flag);
    }

    public JDAreaCodeSelectViewHelper(FragmentActivity fragmentActivity) {
        this.mMyActivity = fragmentActivity;
        JDAreaCodeSelectView jDAreaCodeSelectView = new JDAreaCodeSelectView(this.mMyActivity);
        this.jdAreaCodeSelectView = jDAreaCodeSelectView;
        jDAreaCodeSelectView.initDataNew(this.areaCodeHelper);
        this.jdAreaCodeSelectView.hideErrorView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showData(ArrayList<AreaBeanVO> arrayList, ArrayList<AreaBeanVO> arrayList2) {
        if (arrayList == null || arrayList2 == null) {
            OnAreaCodeListener onAreaCodeListener = this.mOnAreaCodeListener;
            if (onAreaCodeListener != null) {
                onAreaCodeListener.onLoadAreaCode(false);
            }
            JDAreaCodeSelectView jDAreaCodeSelectView = this.jdAreaCodeSelectView;
            if (jDAreaCodeSelectView != null) {
                jDAreaCodeSelectView.showErrorView();
                return;
            }
            return;
        }
        JDAreaCodeSelectView.OnAreaCodeLoadCompletedListener onAreaCodeLoadCompletedListener = this.listener;
        if (onAreaCodeLoadCompletedListener != null) {
            onAreaCodeLoadCompletedListener.onAreaCodeLoadCompleted(true, arrayList, arrayList2);
        }
        OnAreaCodeListener onAreaCodeListener2 = this.mOnAreaCodeListener;
        if (onAreaCodeListener2 != null) {
            onAreaCodeListener2.onLoadAreaCode(true);
        }
    }

    public void destroy() {
        this.mIsDestroy = true;
        JDAreaCodeSelectView jDAreaCodeSelectView = this.jdAreaCodeSelectView;
        if (jDAreaCodeSelectView != null) {
            jDAreaCodeSelectView.destroy();
        }
        this.listener = null;
        this.mOnAreaCodeListener = null;
        this.mJDHandler = null;
    }

    public JDAreaCodeSelectView getView() {
        return this.jdAreaCodeSelectView;
    }

    public void queryAreaCodeData(String text) {
        HttpGroup httpGroupaAsynPool;
        HttpSetting httpSetting = new HttpSetting();
        HttpGroup.OnAllListener onAllListener = new HttpGroup.OnAllListener() { // from class: com.jingdong.common.utils.JDAreaCodeSelectViewHelper.2
            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnEndListener
            public void onEnd(HttpResponse httpResponse) {
                if (Log.D) {
                    Log.d(JDAreaCodeSelectViewHelper.TAG, "httpsetting-onend");
                }
                if (JDAreaCodeSelectViewHelper.this.mIsDestroy) {
                    return;
                }
                JDJSONObject fastJsonObject = httpResponse.getFastJsonObject();
                if (fastJsonObject == null) {
                    if (JDAreaCodeSelectViewHelper.this.jdAreaCodeSelectView != null) {
                        JDAreaCodeSelectViewHelper.this.jdAreaCodeSelectView.showErrorView();
                        return;
                    }
                    return;
                }
                try {
                    JDJSONObject jDJSONObject = (JDJSONObject) JDJSON.parse(fastJsonObject.getString("areaInfoResultVO"));
                    if (jDJSONObject == null) {
                        if (JDAreaCodeSelectViewHelper.this.jdAreaCodeSelectView != null) {
                            JDAreaCodeSelectViewHelper.this.jdAreaCodeSelectView.showErrorView();
                            return;
                        }
                        return;
                    }
                    String string = jDJSONObject.getString("areaCodes");
                    String string2 = jDJSONObject.getString("commonAreaCodes");
                    if (Log.D) {
                        Log.d(JDAreaCodeSelectViewHelper.TAG, "areaCodes = " + string);
                        Log.d(JDAreaCodeSelectViewHelper.TAG, "commonAreaCodes = " + string2);
                    }
                    if (string != null && string2 != null) {
                        final List array = JDJSON.parseArray(string, AreaBeanVO.class);
                        final List array2 = JDJSON.parseArray(string2, AreaBeanVO.class);
                        if (Log.D) {
                            Log.d(JDAreaCodeSelectViewHelper.TAG, "areaCodesSize = " + array.size());
                            Log.d(JDAreaCodeSelectViewHelper.TAG, "commonAreaCodesSize = " + array2.size());
                        }
                        JDAreaCodeSelectViewHelper.this.mJDHandler.post(new Runnable() { // from class: com.jingdong.common.utils.JDAreaCodeSelectViewHelper.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (JDAreaCodeSelectViewHelper.this.mIsDestroy) {
                                    return;
                                }
                                JDAreaCodeSelectViewHelper.this.showData(new ArrayList(array), new ArrayList(array2));
                            }
                        });
                        return;
                    }
                    if (JDAreaCodeSelectViewHelper.this.jdAreaCodeSelectView != null) {
                        JDAreaCodeSelectViewHelper.this.jdAreaCodeSelectView.showErrorView();
                    }
                } catch (Exception error11) {
                    error11.printStackTrace();
                }
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnErrorListener
            public void onError(HttpError httpError) {
                if (JDAreaCodeSelectViewHelper.this.mIsDestroy || JDAreaCodeSelectViewHelper.this.mOnAreaCodeListener == null) {
                    return;
                }
                JDAreaCodeSelectViewHelper.this.mOnAreaCodeListener.onLoadAreaCode(false);
                if (JDAreaCodeSelectViewHelper.this.jdAreaCodeSelectView != null) {
                    JDAreaCodeSelectViewHelper.this.jdAreaCodeSelectView.showErrorView();
                }
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnProgressListener
            public void onProgress(int index, int index12) {
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnStartListener
            public void onStart() {
            }
        };
        httpSetting.setFunctionId("getAreaCodeList");
        httpSetting.setUseFastJsonParser(true);
        httpSetting.setListener(onAllListener);
        httpSetting.setHost(Configuration.getUnionAddressHost());
        httpSetting.setNotifyUser(true);
        KeyEventDispatcher.Component component = this.mMyActivity;
        if (component instanceof IMyActivity) {
            httpGroupaAsynPool = ((IMyActivity) component).getHttpGroupaAsynPool();
            if (httpGroupaAsynPool == null) {
                return;
            }
        } else {
            httpGroupaAsynPool = HttpGroupUtils.getHttpGroupaAsynPool();
        }
        httpGroupaAsynPool.add(httpSetting);
    }

    public void setData(String text) {
    }

    public void setOnAreaCodeListener(OnAreaCodeListener onAreaCodeListener) {
        this.mOnAreaCodeListener = onAreaCodeListener;
    }

    public void showAreaCode() {
        JDAreaCodeSelectView jDAreaCodeSelectView = this.jdAreaCodeSelectView;
        if (jDAreaCodeSelectView != null) {
            jDAreaCodeSelectView.showAreaCode();
        }
    }
}
