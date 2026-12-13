package com.jingdong.common.utils.mta.base;

import android.content.Context;
import java.util.HashMap;

/**
 * 逆向注释：`com/jingdong/common/utils/mta/base/b.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final /* synthetic */ class JdPersonalMtaExposureBridge {
    public static /* synthetic */ void CommonMtaLifecycleBridge(JdPersonalMtaInterface jdPersonalMtaInterface, Context context, String text, String text2, String text3, String text4, String text5, String text6, int index, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clickMta");
        }
        jdPersonalMtaInterface.clickMta(context, (index & 2) != 0 ? "" : text, (index & 4) != 0 ? "" : text2, (index & 8) != 0 ? "" : text3, (index & 16) != 0 ? "" : text4, (index & 32) != 0 ? "" : text5, (index & 64) == 0 ? text6 : "");
    }

    public static /* synthetic */ void clickMtaExtMapBridge(JdPersonalMtaInterface jdPersonalMtaInterface, Context context, String text, String text2, String text3, String text4, String text5, String text6, HashMap map, int index, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clickMtaExtMap");
        }
        jdPersonalMtaInterface.clickMtaExtMap(context, (index & 2) != 0 ? "" : text, (index & 4) != 0 ? "" : text2, (index & 8) != 0 ? "" : text3, (index & 16) != 0 ? "" : text4, (index & 32) != 0 ? "" : text5, (index & 64) != 0 ? "" : text6, map);
    }

    public static /* synthetic */ void exposureMtaBridge(JdPersonalMtaInterface jdPersonalMtaInterface, Context context, String text, String text2, String text3, String text4, String text5, String text6, int index, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: exposureMta");
        }
        jdPersonalMtaInterface.exposureMta(context, (index & 2) != 0 ? "" : text, (index & 4) != 0 ? "" : text2, (index & 8) != 0 ? "" : text3, (index & 16) != 0 ? "" : text4, (index & 32) != 0 ? "" : text5, (index & 64) == 0 ? text6 : "");
    }

    public static /* synthetic */ void exposureMtaExtMapBridge(JdPersonalMtaInterface jdPersonalMtaInterface, Context context, String text, String text2, String text3, String text4, String text5, String text6, HashMap map, int index, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: exposureMtaExtMap");
        }
        jdPersonalMtaInterface.exposureMtaExtMap(context, (index & 2) != 0 ? "" : text, (index & 4) != 0 ? "" : text2, (index & 8) != 0 ? "" : text3, (index & 16) != 0 ? "" : text4, (index & 32) != 0 ? "" : text5, (index & 64) != 0 ? "" : text6, map);
    }

    public static /* synthetic */ void error(JdPersonalMtaInterface jdPersonalMtaInterface, Context context, String text, String text2, String text3, String text4, String text5, String text6, HashMap map, int index, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendSysData");
        }
        jdPersonalMtaInterface.sendSysData(context, (index & 2) != 0 ? "" : text, (index & 4) != 0 ? "" : text2, (index & 8) != 0 ? "" : text3, (index & 16) != 0 ? "" : text4, (index & 32) != 0 ? "" : text5, (index & 64) != 0 ? "" : text6, map);
    }
}
