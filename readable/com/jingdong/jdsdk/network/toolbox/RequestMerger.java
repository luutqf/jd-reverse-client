package com.jingdong.jdsdk.network.toolbox;

import android.text.TextUtils;
import com.jingdong.jdsdk.network.JDHttpTookit;
import com.jingdong.sdk.oklog.OKLog;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * 请求合并器（抢跑/falseStart 模式，原混淆类
 * {@code com.jingdong.jdsdk.network.toolbox.RequestMerger}，217 行）。
 *
 * <p>京东网络层「假启动」优化：同一 `functionId + adjacentKey` 的相邻请求在 10 秒内合并，
 * 首个请求成功后回放给 follower，避免重复网络请求。
 *
 * <h3>关键概念</h3>
 * <pre>
 * adjacentKey  ：相邻请求分组键
 * falseStart   ：抢跑模式（先发请求，界面后到时复用结果）
 * cacheKey     = functionId + "$$" + adjacentKey
 * TTL          ：10 秒（PendingRequest.isValidCache）
 * 开关         ：JDHttpToolKit/falseStart/enable（默认 0）
 * </pre>
 *
 * <h3>流程</h3>
 * <pre>
 * interceptAdjacentRequest(setting)：
 *   开关开 + 启用 adjacent + 非抢跑 → 登记为 follower 返回 true（挂起）
 *   否则 → 返回 false（正常发起）
 * interceptAdjacentResponse(setting, response)：
 *   成功 → 回放 response 给全部 follower
 * interceptAdjacentError(setting, error)：
 *   失败 → 回放 error 给全部 follower 并清理
 * clearObsoleteCache：清理超过 TTL 的缓存
 * </pre>
 */
public class RequestMerger {
    private static final String CONFIG_KEY_ENABLE = "enable";
    private static final String CONFIG_NAME = "falseStart";
    private static final String REQUEST_DIVIDER = "$$";
    private static final String SPACE_NAME = "JDHttpToolKit";
    public static final String TAG = "RequestMerger";
    private static final int TTL_MILLI_SECONDS = 10000;
    private final ConcurrentHashMap<String, PendingRequest> pendingRequestMap = new ConcurrentHashMap<>();

    public static class PendingRequest {
        public List<HttpSetting> follower = new CopyOnWriteArrayList();
        public HttpError httpError;
        public HttpResponse httpResponse;
        public HttpSetting httpSetting;
        public long requestTimeStart;

        public PendingRequest() {
            this.requestTimeStart = 0L;
            this.requestTimeStart = System.currentTimeMillis();
        }

        /** 缓存是否在 10s TTL 内（原方法 isValidCache）。 */
        public boolean isValidCache() {
            return System.currentTimeMillis() - this.requestTimeStart > 0 && System.currentTimeMillis() - this.requestTimeStart < 10000;
        }
    }

    /** 清理过期缓存（原方法 clearObsoleteCache）。 */
    private void clearObsoleteCache(HttpSetting httpSetting) {
        try {
            Iterator<Map.Entry<String, PendingRequest>> it = this.pendingRequestMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, PendingRequest> next = it.next();
                String key = next.getKey();
                String text2 = httpSetting.getFunctionId() + REQUEST_DIVIDER;
                if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(text2) && key.startsWith(text2) && !next.getValue().isValidCache()) {
                    if (OKLog.D) {
                        OKLog.d(TAG, "id: " + httpSetting.getId() + ", functionId ->> " + httpSetting.getFunctionId() + ", 删除过期缓存, cacheKey: " + key);
                    }
                    it.remove();
                }
            }
        } catch (Throwable unused) {
        }
    }

    /** 生成缓存键 functionId + "$$" + adjacentKey（原方法 getCacheKey）。 */
    private String getCacheKey(HttpSetting httpSetting) {
        return httpSetting.getFunctionId() + REQUEST_DIVIDER + httpSetting.getAdjacentKey();
    }

    /** 拦截相邻请求错误并回放给 follower（原方法 interceptAdjacentError）。 */
    public void interceptAdjacentError(HttpSetting httpSetting, HttpError httpError) {
        String cacheKey;
        PendingRequest pendingRequest;
        try {
            if (TextUtils.equals(JDHttpTookit.getEngine().getRuntimeConfigImpl().getDataFromMobileConfig("JDHttpToolKit", CONFIG_NAME, "enable", "0"), "0")) {
                if (OKLog.D) {
                    OKLog.e(TAG, "功能开关关闭");
                    return;
                }
                return;
            }
            if (!httpSetting.isEnableAdjacentMode() || TextUtils.isEmpty(httpSetting.getAdjacentKey()) || !httpSetting.isFalseStartRequest() || (pendingRequest = this.pendingRequestMap.get((cacheKey = getCacheKey(httpSetting)))) == null) {
                return;
            }
            pendingRequest.httpError = httpError;
            httpError.setIsAdjacentResponse(true);
            if (pendingRequest.follower.isEmpty()) {
                return;
            }
            try {
                for (HttpSetting httpSetting2 : pendingRequest.follower) {
                    httpSetting2.onError(pendingRequest.httpError);
                    if (OKLog.D) {
                        OKLog.d(TAG, "id: " + httpSetting2.getId() + ", functionId ->> " + httpSetting2.getFunctionId() + ", 返回接口异常" + httpError + " with key:" + cacheKey);
                    }
                }
            } catch (Throwable error2) {
                if (OKLog.D) {
                    OKLog.e(TAG, "interceptAdjacentError 抢跑模式业务执行失败-> " + error2);
                }
            }
            this.pendingRequestMap.remove(cacheKey);
        } catch (Throwable error3) {
            if (OKLog.D) {
                OKLog.d(TAG, "id: " + httpSetting.getId() + ", functionId ->> " + httpSetting.getFunctionId() + "error: " + error3);
            }
        }
    }

    /** 拦截相邻请求：登记 follower 返回 true 表示挂起（原方法 interceptAdjacentRequest）。 */
    public boolean interceptAdjacentRequest(HttpSetting httpSetting) {
        try {
            if (TextUtils.equals(JDHttpTookit.getEngine().getRuntimeConfigImpl().getDataFromMobileConfig("JDHttpToolKit", CONFIG_NAME, "enable", "0"), "0")) {
                if (OKLog.D) {
                    OKLog.e(TAG, "功能开关关闭,不拦截请求");
                }
                if (!this.pendingRequestMap.isEmpty()) {
                    this.pendingRequestMap.clear();
                }
                return false;
            }
            if (httpSetting.isEnableAdjacentMode() && !TextUtils.isEmpty(httpSetting.getAdjacentKey())) {
                String cacheKey = getCacheKey(httpSetting);
                if (this.pendingRequestMap.containsKey(cacheKey)) {
                    PendingRequest pendingRequest = this.pendingRequestMap.get(cacheKey);
                    if (pendingRequest != null) {
                        if (pendingRequest.httpResponse != null) {
                            if (OKLog.D) {
                                OKLog.d(TAG, "id: " + httpSetting.getId() + ", functionId ->> " + httpSetting.getFunctionId() + ",命中内存缓存 with key:" + cacheKey);
                            }
                            httpSetting.onEnd(pendingRequest.httpResponse.copy());
                            this.pendingRequestMap.remove(cacheKey);
                            return true;
                        }
                        if (pendingRequest.httpError == null) {
                            if (OKLog.D) {
                                OKLog.d(TAG, "id: " + httpSetting.getId() + ", functionId ->> " + httpSetting.getFunctionId() + ", 有请求在发送中, 启动等待, with key:" + cacheKey);
                            }
                            if (httpSetting.isFalseStartRequest()) {
                                return false;
                            }
                            pendingRequest.follower.add(httpSetting);
                            return true;
                        }
                        if (OKLog.D) {
                            OKLog.d(TAG, "id: " + httpSetting.getId() + ", functionId ->> " + httpSetting.getFunctionId() + ",上次请求已经失败，返回缓存异常:" + pendingRequest.httpError + " with key:" + cacheKey);
                        }
                        httpSetting.onError(pendingRequest.httpError);
                        this.pendingRequestMap.remove(cacheKey);
                        return true;
                    }
                } else if (httpSetting.isFalseStartRequest()) {
                    if (OKLog.D) {
                        OKLog.d(TAG, "id: " + httpSetting.getId() + ", functionId ->> " + httpSetting.getFunctionId() + ", 检测到抢跑请求，加入监控队列 with key:" + cacheKey);
                    }
                    clearObsoleteCache(httpSetting);
                    PendingRequest pendingRequest2 = new PendingRequest();
                    pendingRequest2.httpSetting = httpSetting;
                    this.pendingRequestMap.put(cacheKey, pendingRequest2);
                }
            }
            return false;
        } catch (Throwable error2) {
            if (OKLog.D) {
                OKLog.e(TAG, "抢跑模式失败-> " + error2);
            }
        }
    }

    /** 拦截相邻请求成功响应并回放（原方法 interceptAdjacentResponse）。 */
    public void interceptAdjacentResponse(HttpSetting httpSetting, HttpResponse httpResponse) {
        String cacheKey;
        PendingRequest pendingRequest;
        try {
            if (TextUtils.equals(JDHttpTookit.getEngine().getRuntimeConfigImpl().getDataFromMobileConfig("JDHttpToolKit", CONFIG_NAME, "enable", "0"), "0")) {
                if (OKLog.D) {
                    OKLog.e(TAG, "功能开关关闭");
                    return;
                }
                return;
            }
            if (!httpSetting.isEnableAdjacentMode() || TextUtils.isEmpty(httpSetting.getAdjacentKey()) || !httpSetting.isFalseStartRequest() || (pendingRequest = this.pendingRequestMap.get((cacheKey = getCacheKey(httpSetting)))) == null) {
                return;
            }
            HttpResponse httpResponseCopy = httpResponse.copy();
            pendingRequest.httpResponse = httpResponseCopy;
            httpResponseCopy.setIsAdjacentResponse(true);
            if (pendingRequest.follower.isEmpty()) {
                return;
            }
            try {
                for (HttpSetting httpSetting2 : pendingRequest.follower) {
                    httpSetting2.onEnd(pendingRequest.httpResponse);
                    if (OKLog.D) {
                        OKLog.d(TAG, "id: " + httpSetting2.getId() + ", functionId ->> " + httpSetting2.getFunctionId() + ", 返回抢跑结果 with key:" + cacheKey);
                    }
                }
            } catch (Throwable error2) {
                if (OKLog.D) {
                    OKLog.e(TAG, "interceptAdjacentResponse 抢跑模式业务执行失败-> " + error2);
                }
            }
            this.pendingRequestMap.remove(cacheKey);
        } catch (Throwable error3) {
            if (OKLog.D) {
                OKLog.d(TAG, "id: " + httpSetting.getId() + ", functionId ->> " + httpSetting.getFunctionId() + "error: " + error3);
            }
        }
    }
}
