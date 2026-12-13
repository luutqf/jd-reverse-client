package com.jingdong.jdsdk.network.toolbox;

import android.text.TextUtils;
import com.jd.framework.json.JDJSONArray;
import com.jd.framework.json.JDJSONObject;
import com.jingdong.jdsdk.network.performance.Metrics;
import com.jingdong.jdsdk.network.utils.HttpUtils;
import com.jingdong.jdsdk.utils.JSONArrayPoxy;
import com.jingdong.jdsdk.utils.JSONObjectProxy;
import java.io.File;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/toolbox/HttpResponse.java`
 *
 * <p>模块：JD SDK 网络工具箱。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`protocol`。
 *
 * <h3>成员方法（49 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>copy</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getCode</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getFastJsonArray</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getFastJsonObject</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getHeader</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><codegetHeaderField</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><codegetHeaderFields</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getInputData</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getInputStream</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getJSONObject</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>getJsonArray</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>getJsonParamStr</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>getLength</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>getMetrics</code></td><td>0</td></tr>
 * <tr><td>15</td><td>public</td><td><code>getMoreParams</code></td><td>0</td></tr>
 * <tr><td>16</td><td>public</td><td><code>getProtocol</code></td><td>0</td></tr>
 * <tr><td>17</td><td>public</td><td><code>getProtocolType</code></td><td>0</td></tr>
 * <tr><td>18</td><td>public</td><td><code>getRequestId</code></td><td>0</td></tr>
 * <tr><td>19</td><td>public</td><td><code>getSaveFile</code></td><td>0</td></tr>
 * <tr><td>20</td><td>public</td><td><code>getStatusCode</code></td><td>0</td></tr>
 * <tr><td>21</td><td>public</td><td><code>getString</code></td><td>0</td></tr>
 * <tr><td>22</td><td>public</td><td><code>getTraceId</code></td><td>0</td></tr>
 * <tr><td>23</td><td>public</td><td><code>getType</code></td><td>0</td></tr>
 * <tr><td>24</td><td>public</td><td><code>isAdjacentResponse</code></td><td>0</td></tr>
 * <tr><td>25</td><td>public</td><td><code>isCache</code></td><td>0</td></tr>
 * <tr><td>26</td><td>public</td><td><code>isDownloadViaSOA</code></td><td>0</td></tr>
 * <tr><td>27</td><td>public</td><td><code>isTraceHit</code></td><td>0</td></tr>
 * <tr><td>28</td><td>public</td><td><code>setCache</code></td><td>1</td></tr>
 * <tr><td>29</td><td>public</td><td><code>setCode</code></td><td>1</td></tr>
 * <tr><td>30</td><td>public</td><td><code>setDownloadViaSOA</code></td><td>1</td></tr>
 * <tr><td>31</td><td>public</td><td><code>setFastJsonArray</code></td><td>1</td></tr>
 * <tr><td>32</td><td>public</td><td><code>setFastJsonObject</code></td><td>1</td></tr>
 * <tr><td>33</td><td>public</td><td><code>setHeader</code></td><td>2</td></tr>
 * <tr><td>34</td><td>public</td><td><codesetHeaderFields</code></td><td>2</td></tr>
 * <tr><td>35</td><td>public</td><td><code>setInputData</code></td><td>1</td></tr>
 * <tr><td>36</td><td>public</td><td><code>setInputStream</code></td><td>1</td></tr>
 * <tr><td>37</td><td>public</td><td><code>setIsAdjacentResponse</code></td><td>1</td></tr>
 * <tr><td>38</td><td>public</td><td><code>setJsonArray</code></td><td>1</td></tr>
 * <tr><td>39</td><td>public</td><td><code>setJsonObject</code></td><td>1</td></tr>
 * <tr><td>40</td><td>public</td><td><code>setJsonParamStr</code></td><td>1</td></tr>
 * <tr><td>…</td><td>—</td><td>其余 9 个方法</td><td>—</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class HttpResponse {
    private int code;
    private Map<String, String> header;
    private Map<String, List<String>> headerFields;
    private byte[] inputData;
    private InputStream inputStream;
    private boolean isAdjacentResp;
    private boolean isCache;
    private boolean isDownloadViaSOA;
    private JDJSONArray jdjsonArray;
    private JDJSONObject jdjsonObject;
    private JSONArrayPoxy jsonArray;
    private JSONObjectProxy jsonObject;
    private String jsonParamStr;
    private long length;
    private Metrics metrics;
    private Map<String, Object> moreParams;
    private Map<String, String> pFinderTraceValue;
    public int protocol;
    private File saveFile;
    private String shareImagePath;
    private int statusCode;
    private String string;
    private String type;

    public HttpResponse(Map<String, Object> map) {
        this.moreParams = map;
    }

    public HttpResponse copy() {
        HttpResponse httpResponse = new HttpResponse(this.moreParams != null ? new HashMap(this.moreParams) : null);
        httpResponse.statusCode = this.statusCode;
        httpResponse.isCache = this.isCache;
        httpResponse.code = this.code;
        httpResponse.length = this.length;
        httpResponse.type = this.type;
        httpResponse.shareImagePath = this.shareImagePath;
        httpResponse.jsonParamStr = this.jsonParamStr;
        httpResponse.protocol = this.protocol;
        httpResponse.isDownloadViaSOA = this.isDownloadViaSOA;
        httpResponse.isAdjacentResp = this.isAdjacentResp;
        httpResponse.saveFile = this.saveFile;
        httpResponse.string = this.string;
        httpResponse.jsonObject = this.jsonObject;
        httpResponse.jsonArray = this.jsonArray;
        httpResponse.jdjsonObject = this.jdjsonObject;
        httpResponse.jdjsonArray = this.jdjsonArray;
        httpResponse.headerFields = this.headerFields;
        if (this.header != null) {
            httpResponse.header = new HashMap(this.header);
        }
        if (this.pFinderTraceValue != null) {
            httpResponse.pFinderTraceValue = new HashMap(this.pFinderTraceValue);
        }
        httpResponse.metrics = this.metrics;
        return httpResponse;
    }

    public int getCode() {
        return this.code;
    }

    public JDJSONArray getFastJsonArray() {
        JDJSONArray jDJSONArray = this.jdjsonArray;
        return jDJSONArray == null ? new JDJSONArray() : jDJSONArray;
    }

    public JDJSONObject getFastJsonObject() {
        JDJSONObject jDJSONObject = this.jdjsonObject;
        return jDJSONObject == null ? new JDJSONObject() : jDJSONObject;
    }

    public String getHeader(String text2) {
        Map<String, String> map = this.header;
        if (map == null || map.isEmpty()) {
            return null;
        }
        return this.header.get(text2);
    }

    public String getHeaderField(String text2) {
        List<String> list;
        Map<String, List<String>> map = this.headerFields;
        if (map == null || (list = map.get(text2)) == null || list.size() < 1) {
            return null;
        }
        return list.get(0);
    }

    public Map<String, List<String>> getHeaderFields() {
        return this.headerFields;
    }

    public byte[] getInputData() {
        return this.inputData;
    }

    public InputStream getInputStream() {
        return this.inputStream;
    }

    public JSONObjectProxy getJSONObject() {
        JSONObjectProxy jsonObjectProxy = this.jsonObject;
        return jsonObjectProxy == null ? new JSONObjectProxy(new JSONObject()) : jsonObjectProxy;
    }

    public JSONArrayPoxy getJsonArray() {
        JSONArrayPoxy jsonArrayPoxy = this.jsonArray;
        return jsonArrayPoxy == null ? new JSONArrayPoxy(new JSONArray()) : jsonArrayPoxy;
    }

    public String getJsonParamStr() {
        return this.jsonParamStr;
    }

    public long getLength() {
        return this.length;
    }

    public Metrics getMetrics() {
        return this.metrics;
    }

    public Map<String, Object> getMoreParams() {
        if (this.moreParams == null) {
            this.moreParams = new HashMap();
        }
        return this.moreParams;
    }

    public int getProtocol() {
        return this.protocol;
    }

    public String getProtocolType() {
        String headerFieldIgnoreCase = HttpUtils.getHeaderFieldIgnoreCase(this.header, HttpConstant.HEADER_KEY_PROTOCOL);
        return !TextUtils.isEmpty(headerFieldIgnoreCase) ? headerFieldIgnoreCase : "0";
    }

    public String getRequestId() {
        return HttpUtils.getHeaderFieldIgnoreCase(this.header, HttpConstant.HEADER_KEY_REQUEST_ID);
    }

    public File getSaveFile() {
        return this.saveFile;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public String getString() {
        return this.string;
    }

    public String getTraceId() {
        if (this.pFinderTraceValue == null) {
            this.pFinderTraceValue = HttpUtils.parsePFinderTrace(this.header);
        }
        return this.pFinderTraceValue.containsKey("id") ? this.pFinderTraceValue.get("id") : "";
    }

    public String getType() {
        return this.type;
    }

    public boolean isAdjacentResponse() {
        return this.isAdjacentResp;
    }

    public boolean isCache() {
        return this.isCache;
    }

    public boolean isDownloadViaSOA() {
        return this.isDownloadViaSOA;
    }

    public String isTraceHit() {
        if (this.pFinderTraceValue == null) {
            this.pFinderTraceValue = HttpUtils.parsePFinderTrace(this.header);
        }
        return this.pFinderTraceValue.containsKey("hit") ? this.pFinderTraceValue.get("hit") : "";
    }

    public void setCache(boolean flag) {
        this.isCache = flag;
    }

    public void setCode(int index) {
        this.code = index;
    }

    public void setDownloadViaSOA(boolean flag) {
        this.isDownloadViaSOA = flag;
    }

    public void setFastJsonArray(JDJSONArray jDJSONArray) {
        this.jdjsonArray = jDJSONArray;
    }

    public void setFastJsonObject(JDJSONObject jDJSONObject) {
        this.jdjsonObject = jDJSONObject;
    }

    public void setHeader(Map<String, String> map) {
        this.header = map;
    }

    public void setHeaderFields(Map<String, List<String>> map) {
        this.headerFields = map;
    }

    public void setInputData(byte[] bytes) {
        this.inputData = bytes;
    }

    public void setInputStream(InputStream inputStream) {
        this.inputStream = inputStream;
    }

    public void setIsAdjacentResponse(boolean flag) {
        this.isAdjacentResp = flag;
    }

    public void setJsonArray(JSONArrayPoxy jsonArrayPoxy) {
        this.jsonArray = jsonArrayPoxy;
    }

    public void setJsonObject(JSONObjectProxy jsonObjectProxy) {
        this.jsonObject = jsonObjectProxy;
    }

    public void setJsonParamStr(String text2) {
        this.jsonParamStr = text2;
    }

    public void setLength(long value) {
        this.length = value;
    }

    public void setMetrics(Metrics metrics) {
        this.metrics = metrics;
    }

    public void setProtocol(int index) {
        this.protocol = index;
    }

    public void setSaveFile(File file) {
        this.saveFile = file;
    }

    public void setShareImagePath(String text2) {
        this.shareImagePath = text2;
    }

    public void setStatusCode(int index) {
        this.statusCode = index;
    }

    public void setString(String text2) {
        this.string = text2;
    }

    public void setType(String text2) {
        this.type = text2;
    }

    public Map<String, String> getHeader() {
        return this.header;
    }
}
