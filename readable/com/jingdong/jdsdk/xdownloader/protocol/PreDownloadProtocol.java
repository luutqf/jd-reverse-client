package com.jingdong.jdsdk.xdownloader.protocol;

import com.jd.framework.json.JDJSONObject;
import java.util.List;

/**
 * 逆向注释：`com/jingdong/jdsdk/xdownloader/protocol/PreDownloadProtocol.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface PreDownloadProtocol {
    DownloadOption downloadOptions();

    String getBizCode();

    JDJSONObject getBizParam();

    String getDetailUpdateRequests();

    void notifyResourceInfos(String text, List<TaskEntry> list);

    void onDownloadFinished(TaskEntry taskEntry, boolean flag, boolean flag12, Throwable error2);

    void onResourceRemoved(TaskEntry taskEntry);

    boolean preDownloadCheck(TaskEntry taskEntry);
}
