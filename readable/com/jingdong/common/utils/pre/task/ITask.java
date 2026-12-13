package com.jingdong.common.utils.pre.task;

import com.jd.taronative.utils.TNConstants;
import com.jingdong.common.cart.clean.CartCleanConstants;
import com.jingdong.common.utils.pre.PersonalPreLoader;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/pre/task/ITask.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface ITask {
    void addTaskListener(@Nullable PersonalPreLoader.DataChangeListener listener);

    void destroy();

    void doTask();

    boolean isSuccess();
}
