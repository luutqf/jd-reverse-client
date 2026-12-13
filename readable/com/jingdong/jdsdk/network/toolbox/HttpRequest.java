package com.jingdong.jdsdk.network.toolbox;

import android.text.TextUtils;
import com.jd.framework.network.JDNetworkHelper;
import com.jd.framework.network.client.CancelHandle;
import com.jd.framework.network.request.JDFileRequest;
import com.jingdong.sdk.oklog.OKLog;
import java.io.File;

public class HttpRequest implements HttpGroup.StopController {
    private volatile CancelHandle dispatchCancelHandle;
    public HttpResponse httpResponse;
    protected HttpSetting httpSetting;
    private JDFileRequest jdFileRequest;
    private volatile String jdRequestTag;
    private volatile boolean stopFlag;

    public HttpRequest(HttpSetting httpSetting) {
        this.httpSetting = httpSetting;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0072  */
    /* JADX WARN: Code duplicated, block: B:22:0x0094 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x0095  */
    /* JADX WARN: Code duplicated, block: B:25:0x009d  */
    /* JADX WARN: Code duplicated, block: B:28:0x010b  */
    /* JADX WARN: Code duplicated, block: B:30:0x012c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0152  */
    /* JADX WARN: Code duplicated, block: B:35:0x0156  */
    /* JADX WARN: Code duplicated, block: B:39:0x0178  */
    /* JADX WARN: Instruction removed from duplicated block: B:20:0x0072, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:25:0x009d, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:28:0x010b, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:30:0x012c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:35:0x0156, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:39:0x0178, please report this as an issue */
    /** 按 MD5 查找缓存文件（原方法 findCachesFileByMd5）。 */
    public File findCachesFileByMd5() {
        FileService.Directory directory;
        StringBuilder sb2;
        String text2;
        File dir;
        String text22;
        File file;
        if (OKLog.D) {
            OKLog.d("HttpGroup", "id:" + this.httpSetting.getId() + "- findCachesFileByMd5() -->> ");
        }
        String md5 = this.httpSetting.getMd5();
        int type = this.httpSetting.getType();
        if (type != 1000) {
            if (type != 5000) {
                directory = null;
            } else {
                directory = FileService.getDirectory(1);
                sb2 = new StringBuilder();
                sb2.append(md5);
                text2 = FileService.CACHE_EXT_NAME_IMAGE;
            }
            if (OKLog.D) {
                OKLog.d("HttpGroup", "id:" + this.httpSetting.getId() + "- findCachesFileByMd5() directory -->> " + directory);
            }
            if (directory == null) {
                return null;
            }
            dir = directory.getDir();
            if (OKLog.D) {
                OKLog.d("HttpGroup", "id:" + this.httpSetting.getId() + "- findCachesFileByMd5() dir.exists() -->> " + dir.exists());
                OKLog.d("HttpGroup", "id:" + this.httpSetting.getId() + "- findCachesFileByMd5() dir.isDirectory() -->> " + dir.isDirectory());
                OKLog.d("HttpGroup", "id:" + this.httpSetting.getId() + "- findCachesFileByMd5() dir -->> " + dir);
            }
            if (directory.getPath() != null) {
                text22 = directory.getPath() + File.separatorChar + md5;
                file = new File(text22);
                if (OKLog.D) {
                    OKLog.d("HttpGroup", "id:" + this.httpSetting.getId() + "- findCachesFileByMd5() filePath -->> " + text22);
                }
                if (file.exists()) {
                    if (OKLog.D) {
                        OKLog.d("HttpGroup", "id:" + this.httpSetting.getId() + "- can find caches file by md5 -->> ");
                    }
                    return file;
                }
            }
            if (OKLog.D) {
                OKLog.d("HttpGroup", "id:" + this.httpSetting.getId() + "- canot find caches file by md5 -->> ");
            }
            return null;
        }
        directory = FileService.getDirectory(this.httpSetting.isForeverCache() ? 5 : 2);
        sb2 = new StringBuilder();
        sb2.append(md5);
        text2 = ".json";
        sb2.append(text2);
        md5 = sb2.toString();
        if (OKLog.D) {
            OKLog.d("HttpGroup", "id:" + this.httpSetting.getId() + "- findCachesFileByMd5() directory -->> " + directory);
        }
        if (directory == null) {
            return null;
        }
        dir = directory.getDir();
        if (OKLog.D) {
            OKLog.d("HttpGroup", "id:" + this.httpSetting.getId() + "- findCachesFileByMd5() dir.exists() -->> " + dir.exists());
            OKLog.d("HttpGroup", "id:" + this.httpSetting.getId() + "- findCachesFileByMd5() dir.isDirectory() -->> " + dir.isDirectory());
            OKLog.d("HttpGroup", "id:" + this.httpSetting.getId() + "- findCachesFileByMd5() dir -->> " + dir);
        }
        if (directory.getPath() != null) {
            text22 = directory.getPath() + File.separatorChar + md5;
            file = new File(text22);
            if (OKLog.D) {
                OKLog.d("HttpGroup", "id:" + this.httpSetting.getId() + "- findCachesFileByMd5() filePath -->> " + text22);
            }
            if (file.exists()) {
                if (OKLog.D) {
                    OKLog.d("HttpGroup", "id:" + this.httpSetting.getId() + "- can find caches file by md5 -->> ");
                }
                return file;
            }
        }
        if (OKLog.D) {
            OKLog.d("HttpGroup", "id:" + this.httpSetting.getId() + "- canot find caches file by md5 -->> ");
        }
        return null;
    }

    /** 请求配置（原方法 getHttpSetting）。 */
    public HttpSetting getHttpSetting() {
        return this.httpSetting;
    }

    /** 是否已有取消句柄（原方法 hasDispatchCancelHandle）。 */
    public boolean hasDispatchCancelHandle() {
        return this.dispatchCancelHandle != null;
    }

    @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.StopController
    /** 是否已停止（原方法 isStop）。 */
    public boolean isStop() {
        return this.stopFlag;
    }

    /** 设置取消句柄（原方法 setDispatchCancelHandle）。 */
    public void setDispatchCancelHandle(CancelHandle cancelHandle) {
        this.dispatchCancelHandle = cancelHandle;
        if (!this.stopFlag || cancelHandle == null) {
            return;
        }
        cancelHandle.cancel();
    }

    /** 设置文件请求（原方法 setJDFileRequest）。 */
    public void setJDFileRequest(JDFileRequest jDFileRequest) {
        this.jdFileRequest = jDFileRequest;
    }

    /** 设置请求标签（原方法 setJDRequestTag）。 */
    public void setJDRequestTag(String text2) {
        this.jdRequestTag = text2;
    }

    @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.StopController
    /** 停止请求（原方法 stop）。 */
    public void stop() {
        this.stopFlag = true;
        CancelHandle cancelHandle = this.dispatchCancelHandle;
        if (cancelHandle != null) {
            cancelHandle.cancel();
            return;
        }
        if (!TextUtils.isEmpty(this.jdRequestTag) && JDNetworkHelper.getGlobalJDRequestQueue() != null) {
            JDNetworkHelper.getGlobalJDRequestQueue().cancelByTag(this.jdRequestTag);
        }
        JDFileRequest jDFileRequest = this.jdFileRequest;
        if (jDFileRequest != null) {
            jDFileRequest.stop();
        }
    }
}
