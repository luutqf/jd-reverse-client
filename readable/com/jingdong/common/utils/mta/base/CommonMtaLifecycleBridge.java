package com.jingdong.common.utils.mta.base;

import androidx.fragment.app.Fragment;
import com.jingdong.common.BaseActivity;
import com.jingdong.common.entity.personal.LibMtaEntity;

/**
 * 逆向注释：`com/jingdong/common/utils/mta/base/a.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final /* synthetic */ class CommonMtaLifecycleBridge {
    public static /* synthetic */ void addExposureEntityBridge(CommonMtaInterface commonMtaInterface, String text, LibMtaEntity libMtaEntity, int index, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addExposureEntity");
        }
        if ((index & 1) != 0) {
            text = null;
        }
        commonMtaInterface.addExposureEntity(text, libMtaEntity);
    }

    public static /* synthetic */ void addJsonParamBridge(CommonMtaInterface commonMtaInterface, String text, String text2, int index, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addJsonParam");
        }
        if ((index & 1) != 0) {
            text = null;
        }
        commonMtaInterface.addJsonParam(text, text2);
    }

    public static /* synthetic */ void attachLifecycleOwnerFragmentBridge(CommonMtaInterface commonMtaInterface, String text, Fragment fragment, String text2, boolean flag, int index, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: attachLifecycleOwner");
        }
        if ((index & 8) != 0) {
            flag = false;
        }
        commonMtaInterface.attachLifecycleOwner(text, fragment, text2, flag);
    }

    public static /* synthetic */ void attachLifecycleOwnerActivityBridge(CommonMtaInterface commonMtaInterface, String text, BaseActivity baseActivity, String text2, boolean flag, int index, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: attachLifecycleOwner");
        }
        if ((index & 8) != 0) {
            flag = false;
        }
        commonMtaInterface.attachLifecycleOwner(text, baseActivity, text2, flag);
    }
}
