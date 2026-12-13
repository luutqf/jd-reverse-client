package com.jingdong.common.utils;

import com.jingdong.sdk.oklog.OKLog;
import java.util.ArrayList;
import java.util.List;

/**
 * 逆向注释：`com/jingdong/common/utils/MyHandlerList.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（4 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>add</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>doLast</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>doNext</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>start</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class MyHandlerList {
    private int currentTaskIndex;
    private boolean multiThread;
    private List<MyHandler> taskList = new ArrayList();

    public interface MyHandler {
        void run();
    }

    public MyHandlerList(boolean flag) {
        this.multiThread = flag;
    }

    public void add(MyHandler myHandler) {
        this.taskList.add(myHandler);
    }

    public void doLast() {
        int size = this.taskList.size();
        int index = size - 1;
        if (OKLog.D) {
            OKLog.d("TaskList", "doLast() i -->> " + this.currentTaskIndex);
        }
        this.currentTaskIndex = size;
        this.taskList.get(index).run();
        if (this.multiThread) {
            return;
        }
        this.currentTaskIndex = index;
    }

    public void doNext() {
        int index = this.currentTaskIndex;
        if (OKLog.D) {
            OKLog.d("TaskList", "doNext() i -->> " + this.currentTaskIndex);
        }
        this.currentTaskIndex++;
        if (index < this.taskList.size()) {
            this.taskList.get(index).run();
            if (this.multiThread) {
                return;
            }
            this.currentTaskIndex = index;
        }
    }

    public void start() {
        if (this.currentTaskIndex == 0) {
            doNext();
        }
    }
}
