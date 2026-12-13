package com.jingdong.jdsdk.xdownloader.protocol;

import com.jingdong.jdsdk.xdownloader.JCache;
import java.util.List;

/**
 * 逆向注释：`com/jingdong/jdsdk/xdownloader/protocol/IJCacheCore.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface IJCacheCore {
    void clearResource(ResourceRequest resourceRequest);

    void downloadBatchTask(List<TaskEntry> list);

    @Deprecated
    ResourceResponse getResource(ResourceRequest resourceRequest);

    ResourceResponse getResource(ResourceRequest resourceRequest, JCache.ICallback iCallback);

    boolean isValidResource(ResourceRequest resourceRequest);

    TaskEntry queryResourceInfo(ResourceRequest resourceRequest);
}
