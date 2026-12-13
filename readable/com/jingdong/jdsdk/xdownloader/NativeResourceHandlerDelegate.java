package com.jingdong.jdsdk.xdownloader;

import com.jd.mall.kmp.unifiedresource.NativeResourceHandler;
import com.jd.mall.kmp.unifiedresource.Resource;
import com.jd.mall.kmp.unifiedresource.ResourceRequestV2;
import com.jd.mall.kmp.unifiedresource.ResourceResponseV2;
import com.jingdong.jdsdk.xdownloader.protocol.RequestType;
import com.jingdong.jdsdk.xdownloader.protocol.ResourceRequest;
import com.jingdong.jdsdk.xdownloader.protocol.ResourceResponse;
import com.jingdong.jdsdk.xdownloader.protocol.TaskEntry;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/**
 * 逆向注释：`com/jingdong/jdsdk/xdownloader/b.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（9 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>b</code></td><td>1</td></tr>
 * <tr><td>2</td><td>private</td><td><code>d</code></td><td>1</td></tr>
 * <tr><td>3</td><td>private</td><td><code>e</code></td><td>1</td></tr>
 * <tr><td>4</td><td>private</td><td><code>f</code></td><td>3</td></tr>
 * <tr><td>5</td><td>public</td><td><code>clearResource</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getResource</code></td><td>3</td></tr>
 * <tr><td>7</td><td>public</td><td><code>onFetch</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getResourceInfo</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>isPreCleanResource</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class NativeResourceHandlerDelegate implements NativeResourceHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JCache jCacheField;

    public NativeResourceHandlerDelegate(JCache jCache) {
        this.jCacheField = jCache;
    }

    private ResourceResponseV2 getBByResourceRequestV2(ResourceRequestV2 resourceRequestV2) {
        return new ResourceResponseV2(getDByResourceRequestV2(resourceRequestV2), false, false, false, null, false, null, resourceRequestV2 == null ? null : resourceRequestV2.getCdnUrl(), -1, "invalid resource request", false, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void NativeUnifiedResourceLoader(Function1 function1, ResourceRequestV2 resourceRequestV2, ResourceResponse resourceResponse) {
        if (function1 != null) {
            function1.invoke(getFByResourceRequestV2(resourceRequestV2, resourceResponse, false));
        }
    }

    private String getDByResourceRequestV2(ResourceRequestV2 resourceRequestV2) {
        if (resourceRequestV2 == null) {
            return null;
        }
        String strD = le0.a.d(resourceRequestV2.getBizCode());
        return strD == null ? resourceRequestV2.getBizCode() : strD;
    }

    private Resource getEByTaskEntry(TaskEntry taskEntry) {
        if (taskEntry == null) {
            return null;
        }
        Map<String, String> map = taskEntry.resourceConfig;
        Map<String, String> map2 = map == null ? null : map;
        Long lValueOf = Long.valueOf(taskEntry.f40487id);
        String text = taskEntry.resourceId;
        String text2 = taskEntry.cdnUrl;
        String text3 = taskEntry.serverMd5;
        if (text3 == null) {
            text3 = taskEntry.md5;
        }
        Resource resource = new Resource(lValueOf, text, text2, text3, null, null, null, taskEntry.version, taskEntry.build, taskEntry.domain, taskEntry.microApp, null, Integer.valueOf(taskEntry.score), map2, taskEntry.filePath, null);
        resource.setZipType(taskEntry.zipType);
        resource.setFileMd5(taskEntry.fileMd5);
        resource.setFileSource(taskEntry.fileSource);
        return resource;
    }

    private ResourceResponseV2 getFByResourceRequestV2(ResourceRequestV2 resourceRequestV2, ResourceResponse resourceResponse, boolean flag) {
        String text;
        if (resourceResponse == null) {
            return getBByResourceRequestV2(resourceRequestV2);
        }
        String zipType = null;
        ResourceResponseV2 resourceResponseV2 = new ResourceResponseV2(getDByResourceRequestV2(resourceRequestV2), resourceResponse.isSuccess(), resourceResponse.isObsoleteResource(), (!flag || resourceResponse.isSuccess() || com.jd.mall.kmp.unifiedresource.b.RESOURCE_REQUEST_MODE_ONLY_CACHE.equals(resourceRequestV2.getMode())) ? false : true, resourceResponse.getFilePath(), resourceResponse.isHitCache(), getEByTaskEntry(resourceResponse.getResourceInfo()), resourceResponse.getCdnUrl(), resourceResponse.getErrorCode(), resourceResponse.getError() == null ? null : resourceResponse.getError().getMessage(), resourceResponse.getCdnUrl() != null && resourceResponse.getCdnUrl().equals(resourceRequestV2.getCdnUrl()), (resourceResponse.getCdnUrl() == null || !resourceResponse.getCdnUrl().equals(resourceRequestV2.getCdnUrl())) ? 1 : 2);
        resourceResponseV2.setRequesting(resourceResponse.isRequesting());
        TaskEntry resourceInfo = resourceResponse.getResourceInfo();
        String serverMd5 = resourceResponse.getServerMd5();
        String fileMd5 = resourceResponse.getFileMd5();
        int fileSource = resourceResponse.getFileSource();
        if (resourceInfo != null) {
            if ((serverMd5 == null || serverMd5.length() == 0) && (serverMd5 = resourceInfo.serverMd5) == null) {
                serverMd5 = resourceInfo.md5;
            }
            if (fileMd5 == null || fileMd5.length() == 0) {
                fileMd5 = resourceInfo.fileMd5;
            }
            if (fileSource == 0) {
                fileSource = resourceInfo.fileSource;
            }
        }
        resourceResponseV2.setServerMd5(serverMd5);
        resourceResponseV2.setFileMd5(fileMd5);
        resourceResponseV2.setFileSource(fileSource);
        resourceResponseV2.setDiffApplied(fileSource == 2);
        resourceResponseV2.setDiffFallback(fileSource == 3);
        resourceResponseV2.setNormalizedZip((fileSource != 2 || serverMd5 == null || fileMd5 == null || fileMd5.equalsIgnoreCase(serverMd5)) ? false : true);
        resourceResponseV2.setHasDiffInfo(resourceInfo != null && resourceInfo.hasDiffInfo);
        if (resourceResponse.getZipType() == null) {
            if (resourceInfo != null) {
                text = resourceInfo.zipType;
            }
            resourceResponseV2.setZipType(text);
            return resourceResponseV2;
        }
        zipType = resourceResponse.getZipType();
        text = zipType;
        resourceResponseV2.setZipType(text);
        return resourceResponseV2;
    }

    @Override // com.jd.mall.kmp.unifiedresource.NativeResourceHandler
    public boolean clearResource(ResourceRequestV2 resourceRequestV2) {
        ResourceRequest resourceRequestG = le0.a.g(resourceRequestV2);
        if (resourceRequestG == null) {
            return false;
        }
        this.jCacheField.clearNativeResource(resourceRequestG);
        return true;
    }

    @Override // com.jd.mall.kmp.unifiedresource.NativeResourceHandler
    public ResourceResponseV2 getResource(final ResourceRequestV2 resourceRequestV2, final Function1<? super ResourceResponseV2, Unit> function1) {
        ResourceRequest resourceRequestG = le0.a.g(resourceRequestV2);
        if (resourceRequestG != null) {
            return getFByResourceRequestV2(resourceRequestV2, this.jCacheField.getNativeResource(resourceRequestG, new JCache.ICallback() { // from class: com.jingdong.jdsdk.xdownloader.a
                @Override // com.jingdong.jdsdk.xdownloader.JCache.ICallback
                public final void onFetch(ResourceResponse resourceResponse) {
                    this.field40478.c(function1, resourceRequestV2, resourceResponse);
                }
            }), true);
        }
        ResourceResponseV2 resourceResponseV2B = getBByResourceRequestV2(resourceRequestV2);
        if (function1 != null) {
            function1.invoke(resourceResponseV2B);
        }
        return resourceResponseV2B;
    }

    @Override // com.jd.mall.kmp.unifiedresource.NativeResourceHandler
    public Resource getResourceInfo(ResourceRequestV2 resourceRequestV2) {
        ResourceRequest resourceRequestG = le0.a.g(resourceRequestV2);
        if (resourceRequestG == null) {
            return null;
        }
        return getEByTaskEntry(this.jCacheField.queryNativeResourceInfo(resourceRequestG));
    }

    @Override // com.jd.mall.kmp.unifiedresource.NativeResourceHandler
    public boolean isPreCleanResource(String text, String text2) {
        RequestType requestTypeI = le0.a.i(text);
        return (requestTypeI == null || this.jCacheField.isNativeResourceValid(new ResourceRequest(text2, requestTypeI))) ? false : true;
    }
}
