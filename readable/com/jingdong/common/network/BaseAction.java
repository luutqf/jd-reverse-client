package com.jingdong.common.network;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.jingdong.common.BaseActivity;
import com.jingdong.common.impl.UtilFactory;
import com.jingdong.common.network.BaseEntity;
import com.jingdong.common.network.BaseParam;
import com.jingdong.common.protocol.http.HttpListener;
import com.jingdong.common.protocol.http.IHttpConfig;
import com.jingdong.common.protocol.http.IHttpSetting;
import com.jingdong.corelib.utils.Log;
import com.jingdong.jdsdk.auraSetting.AuraBundleConfig;
import com.jingdong.jdsdk.config.HostConfig;
import com.jingdong.jdsdk.config.HostConstants;
import com.jingdong.jdsdk.network.toolbox.ExceptionReporter;
import java.util.PriorityQueue;
import java.util.Queue;

/**
 * 逆向注释：`com/jingdong/common/network/BaseAction.java`
 *
 * <p>模块：网络请求层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（20 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>protected</td><td><code>addTask</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>cancleIO</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>clearState</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>configHttp</code></td><td>2</td></tr>
 * <tr><td>5</td><td>protected</td><td><code>createErrorEntity</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>doRequest</code></td><td>1</td></tr>
 * <tr><td>7</td><td>protected</td><td><code>executeErrorCommand</code></td><td>1</td></tr>
 * <tr><td>8</td><td>protected</td><td><code>executeSucCommand</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getCallBack</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getData</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>getId</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>onCancel</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>onEnd</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>onError</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>onErrorEx</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>onReady</code></td><td>1</td></tr>
 * <tr><td>17</td><td>public</td><td><code>parseDataToEntity</code></td><td>1</td></tr>
 * <tr><td>18</td><td>protected</td><td><code>removeTask</code></td><td>1</td></tr>
 * <tr><td>19</td><td>public</td><td><code>setCommandCallBack</code></td><td>1</td></tr>
 * <tr><td>20</td><td>public</td><td><code>setId</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public abstract class BaseAction<T extends BaseParam, E extends BaseEntity> implements HttpListener {
    private static final String TAG = "BaseAction";
    private CommandCallBack<E> mCallBack;
    private int mId;
    private Queue<AbstractTask<E>> mTaskInterceptor;

    public BaseAction() {
    }

    protected final void addTask(AbstractTask<E> abstractTask) {
        if (abstractTask != null) {
            if (this.mTaskInterceptor == null) {
                this.mTaskInterceptor = new PriorityQueue(1);
            }
            this.mTaskInterceptor.add(abstractTask);
        }
    }

    public abstract void cancleIO();

    public abstract void clearState(int index);

    public abstract void configHttp(IHttpSetting iHttpSetting, T t11);

    protected abstract E createErrorEntity();

    public abstract void doRequest(T t11);

    protected final void executeErrorCommand(String text2) {
        if (this.mCallBack == null) {
            return;
        }
        BaseEntity baseEntityCreateErrorEntity = createErrorEntity();
        if (baseEntityCreateErrorEntity != null) {
            baseEntityCreateErrorEntity.netMessage = text2;
        }
        this.mCallBack.executeErrorCommand((E) baseEntityCreateErrorEntity);
        if (Log.D) {
            Log.d(TAG, "on executing error command");
        }
    }

    protected final void executeSucCommand(String text2) {
        BaseEntity dataToEntity = parseDataToEntity(text2);
        if (dataToEntity != null) {
            while (true) {
                Queue<AbstractTask<E>> queue = this.mTaskInterceptor;
                if (queue == null || queue.isEmpty()) {
                    break;
                }
                AbstractTask abstractTaskPoll = this.mTaskInterceptor.poll();
                if (abstractTaskPoll != null) {
                    abstractTaskPoll.executeTask(dataToEntity);
                }
            }
            this.mCallBack.executeSucCommand((E) dataToEntity);
        } else {
            executeErrorCommand(null);
        }
        if (Log.D) {
            Log.d(TAG, "on executing suc command");
        }
    }

    public CommandCallBack<E> getCallBack() {
        return this.mCallBack;
    }

    public final void getData(T t11) {
        IHttpSetting httpSetting = UtilFactory.getInstance().getHttpSetting();
        if (httpSetting != null) {
            httpSetting.setHost(HostConfig.getInstance().getHost(HostConstants.PERSONAL_HOST));
            httpSetting.putJsonParam("plugin_version", Long.valueOf(AuraBundleConfig.getInstance().getBundleVersionCode("com.jd.lib.setting")));
            httpSetting.setListener(this);
            configHttp(httpSetting, t11);
            BaseActivity activity = t11 != null ? t11.getActivity() : null;
            if (activity == null) {
                httpSetting.addHttpSetting();
            } else {
                httpSetting.addHttpSetting(activity);
            }
        }
    }

    public int getId() {
        return this.mId;
    }

    @Override // com.jingdong.common.protocol.http.HttpListener
    public void onCancel() {
    }

    @Override // com.jingdong.common.protocol.http.HttpListener
    public void onEnd(String text2) {
        try {
            if (this.mCallBack == null) {
                return;
            }
            if (TextUtils.isEmpty(text2)) {
                executeErrorCommand(null);
            } else {
                executeSucCommand(text2);
            }
        } catch (Exception error11) {
            ExceptionReporter.reportExceptionToBugly(error11);
        }
    }

    @Override // com.jingdong.common.protocol.http.HttpListener
    public void onError(String text2) {
        try {
            executeErrorCommand(text2);
        } catch (Exception error11) {
            ExceptionReporter.reportExceptionToBugly(error11);
        }
    }

    @Override // com.jingdong.common.protocol.http.HttpListener
    public void onErrorEx(@Nullable Exception exc) {
        CommandCallBack<E> commandCallBack = this.mCallBack;
        if (commandCallBack instanceof CommandCallBackEx) {
            ((CommandCallBackEx) commandCallBack).executeErrorCommandEx(exc);
        }
    }

    @Override // com.jingdong.common.protocol.http.HttpListener
    public void onReady(IHttpConfig iHttpConfig) {
        if (Log.D) {
            Log.d(TAG, "current networkAction id = " + getId());
        }
    }

    public abstract E parseDataToEntity(String text2);

    protected final void removeTask(AbstractTask<E> abstractTask) {
        Queue<AbstractTask<E>> queue;
        if (abstractTask == null || (queue = this.mTaskInterceptor) == null) {
            return;
        }
        queue.remove(abstractTask);
    }

    public void setCommandCallBack(CommandCallBack<E> commandCallBack) {
        this.mCallBack = commandCallBack;
    }

    public void setId(int index) {
        this.mId = index;
    }

    public BaseAction(int index, CommandCallBack<E> commandCallBack) {
        this();
        this.mId = index;
        this.mCallBack = commandCallBack;
    }
}
