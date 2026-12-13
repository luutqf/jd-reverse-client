package com.jingdong.jdsdk.xdownloader.protocol;

import java.util.Map;

/**
 * 逆向注释：`com/jingdong/jdsdk/xdownloader/protocol/TaskEntry.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`bizCode`、`build`、`cdnUrl`、`domain`、`fileMd5`、`filePath`、`fileSource`、`hasDiffInfo`、`f40487id`、`isDiffApplied`、`isDiffFallback`、`isNormalizedZip`。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>completeFileMetadata</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class TaskEntry {
    public String bizCode;
    public String build;
    public String cdnUrl;
    public String domain;
    public String fileMd5;
    public String filePath;
    public int fileSource;
    public boolean hasDiffInfo;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    public long f40487id;
    public boolean isDiffApplied;
    public boolean isDiffFallback;
    public boolean isNormalizedZip;
    public String md5;
    public String microApp;
    public Map<String, String> resourceConfig;
    public String resourceId;
    public int score;
    public String serverMd5;
    public String version;
    public String zipType;

    public void completeFileMetadata() {
        String text;
        String text2;
        String text3 = this.serverMd5;
        if (text3 == null || text3.length() == 0) {
            this.serverMd5 = this.md5;
        }
        String text4 = this.filePath;
        if (text4 != null && text4.length() > 0 && this.fileSource == 0) {
            this.fileSource = 1;
        }
        int index = this.fileSource;
        boolean flag = index == 2;
        this.isDiffApplied = flag;
        this.isDiffFallback = index == 3;
        this.isNormalizedZip = (!flag || (text = this.fileMd5) == null || (text2 = this.serverMd5) == null || text.equalsIgnoreCase(text2)) ? false : true;
    }
}
