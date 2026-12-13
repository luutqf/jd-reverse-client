package com.jingdong.common.utils.mta.controller;

import com.jingdong.cleanmvp.common.BaseListConstans;
import java.util.HashSet;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/mta/controller/ExposeOnlyOnceController.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`INSTANCE`。
 *
 * <h3>成员方法（6 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>addExposeId</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>addNoRefExposedId</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>addNoRefNoBackExposedId</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>reset</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>resetNoRef</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>resetNoRefNoBack</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class ExposeOnlyOnceController {

    @NotNull
    public static final ExposeOnlyOnceController INSTANCE = new ExposeOnlyOnceController();

    @NotNull
    private static final HashSet<String> exposedIdSet = new HashSet<>();

    @NotNull
    private static final HashSet<String> noRefNoBackExposedIdSet = new HashSet<>();

    @NotNull
    private static final HashSet<String> noRefExposedIdSet = new HashSet<>();

    private ExposeOnlyOnceController() {
    }

    public final boolean addExposeId(@Nullable String exposeId) {
        return exposedIdSet.add(exposeId);
    }

    public final boolean addNoRefExposedId(@Nullable String exposeId) {
        return noRefExposedIdSet.add(exposeId);
    }

    public final boolean addNoRefNoBackExposedId(@Nullable String exposeId) {
        return noRefNoBackExposedIdSet.add(exposeId);
    }

    public final void reset() {
        exposedIdSet.clear();
    }

    public final void resetNoRef() {
        noRefExposedIdSet.clear();
    }

    public final void resetNoRefNoBack() {
        noRefNoBackExposedIdSet.clear();
    }
}
