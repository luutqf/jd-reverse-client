package com.jingdong.common.utils.rx.internal.concurrent;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/**
 * 逆向注释：`com/jingdong/common/utils/rx/internal/concurrent/IOTaskPriorityType.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`CORE_TASK`、`INSTANCE`、`DISCARD_TASK_VALUE`、`LOW_PRIORITY_TASK`、`NORMAL_TASK`。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public @interface IOTaskPriorityType {
    public static final int CORE_TASK = 100;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final int DISCARD_TASK_VALUE = -10;
    public static final int LOW_PRIORITY_TASK = -50;
    public static final int NORMAL_TASK = 0;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/jingdong/common/utils/rx/internal/concurrent/IOTaskPriorityType$Companion;", "", "<init>", "()V", "LOW_PRIORITY_TASK", "", "DISCARD_TASK_VALUE", "NORMAL_TASK", "CORE_TASK", "personallib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int CORE_TASK = 100;
        public static final int DISCARD_TASK_VALUE = -10;
        public static final int LOW_PRIORITY_TASK = -50;
        public static final int NORMAL_TASK = 0;

        private Companion() {
        }
    }
}
