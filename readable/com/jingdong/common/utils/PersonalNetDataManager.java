package com.jingdong.common.utils;

import com.jingdong.common.utils.personal.PersonalStaticConfigCacheHelper;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/PersonalNetDataManager.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`INSTANCE`。
 *
 * <h3>成员方法（5 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>destory</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getStaticData</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>isUpdate</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>setStaticData</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>setUpdate</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class PersonalNetDataManager {

    @NotNull
    public static final PersonalNetDataManager INSTANCE = new PersonalNetDataManager();
    private static boolean isUpdate;

    @Nullable
    private static String staticData;

    private PersonalNetDataManager() {
    }

    public final void destory() {
        staticData = null;
    }

    @Nullable
    public final String getStaticData() {
        String text = staticData;
        if (text == null || text.length() == 0 || isUpdate) {
            staticData = PersonalStaticConfigCacheHelper.convertStreamToString();
            isUpdate = false;
        }
        return staticData;
    }

    public final boolean isUpdate() {
        return isUpdate;
    }

    public final void setStaticData(@Nullable String text) {
        staticData = text;
    }

    public final void setUpdate(boolean flag) {
        isUpdate = flag;
    }
}
