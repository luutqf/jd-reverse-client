package com.jingdong.common.utils.personal.platform.floorframe.impl;

import com.jingdong.sdk.platform.PlatformHelper;
import com.jingdong.sdk.platform.floor.BaseFloor;
import com.jingdong.sdk.platform.floor.FloorManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/personal/platform/floorframe/impl/FloorPlatformFloorManagerProxy.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getFloorManager</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>registerFloor</code></td><td>5</td></tr>
 * <tr><td>3</td><td>public</td><td><code>registerFloor</code></td><td>7</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class FloorPlatformFloorManagerProxy {

    @Nullable
    private FloorManager mFloorManager;

    @NotNull
    private final String moduleName;

    public FloorPlatformFloorManagerProxy(@NotNull String moduleName) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        this.moduleName = moduleName;
    }

    @NotNull
    public FloorPlatformFloorManagerProxy getFloorManager() {
        if (this.mFloorManager == null) {
            this.mFloorManager = PlatformHelper.getFloorManager(this.moduleName);
        }
        return this;
    }

    public void registerFloor(@NotNull String mId, @NotNull Class<? extends BaseFloor<?, ?, ?, ?>> floorClass) {
        Intrinsics.checkNotNullParameter(mId, "mId");
        Intrinsics.checkNotNullParameter(floorClass, "floorClass");
        if (PlatformHelper.isFloorRegister(this.moduleName, mId)) {
            return;
        }
        registerFloor(mId, floorClass, false, false);
    }

    public void registerFloor(@NotNull String mId, @NotNull Class<? extends BaseFloor<?, ?, ?, ?>> floorClass, boolean isLine, boolean reUsed) {
        FloorManager floorManager;
        Intrinsics.checkNotNullParameter(mId, "mId");
        Intrinsics.checkNotNullParameter(floorClass, "floorClass");
        if (PlatformHelper.isFloorRegister(this.moduleName, mId) || (floorManager = this.mFloorManager) == null) {
            return;
        }
        floorManager.registerFloor(mId, floorClass, isLine, reUsed);
    }
}
