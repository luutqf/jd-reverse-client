package com.jingdong.common.utils;

import android.content.res.Configuration;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * 逆向注释：`com/jingdong/common/utils/ConfigurationChangedManager.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（5 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>addConfigurationChangeListener</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>clearConfigurationChangeListeners</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>notifyConfigurationChanged</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>removeConfigurationChangeListener</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class ConfigurationChangedManager {
    private CopyOnWriteArrayList<OnConfigurationChangeListener> onConfigurationChangeListeners;

    public interface OnConfigurationChangeListener {
        void onConfigurationChanged(Configuration configuration);
    }

    private static class SingletonHolder {
        private static final ConfigurationChangedManager INSTANCE = new ConfigurationChangedManager();

        private SingletonHolder() {
        }
    }

    private ConfigurationChangedManager() {
    }

    public static ConfigurationChangedManager getInstance() {
        return SingletonHolder.INSTANCE;
    }

    public void addConfigurationChangeListener(OnConfigurationChangeListener onConfigurationChangeListener) {
        if (this.onConfigurationChangeListeners == null) {
            this.onConfigurationChangeListeners = new CopyOnWriteArrayList<>();
        }
        this.onConfigurationChangeListeners.add(onConfigurationChangeListener);
    }

    public void clearConfigurationChangeListeners() {
        CopyOnWriteArrayList<OnConfigurationChangeListener> copyOnWriteArrayList = this.onConfigurationChangeListeners;
        if (copyOnWriteArrayList == null) {
            return;
        }
        copyOnWriteArrayList.clear();
    }

    public void notifyConfigurationChanged(Configuration configuration) {
        CopyOnWriteArrayList<OnConfigurationChangeListener> copyOnWriteArrayList = this.onConfigurationChangeListeners;
        if (copyOnWriteArrayList == null) {
            return;
        }
        int size = copyOnWriteArrayList.size();
        for (int index = 0; index < size; index++) {
            OnConfigurationChangeListener onConfigurationChangeListener = this.onConfigurationChangeListeners.get(index);
            if (onConfigurationChangeListener != null) {
                onConfigurationChangeListener.onConfigurationChanged(configuration);
            }
        }
    }

    public void removeConfigurationChangeListener(OnConfigurationChangeListener onConfigurationChangeListener) {
        CopyOnWriteArrayList<OnConfigurationChangeListener> copyOnWriteArrayList = this.onConfigurationChangeListeners;
        if (copyOnWriteArrayList == null) {
            return;
        }
        copyOnWriteArrayList.remove(onConfigurationChangeListener);
    }
}
