package com.jingdong.jdsdk.utils;

import com.jingdong.sdk.oklog.OKLog;
import java.io.Serializable;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/jdsdk/utils/JSONObjectProxy.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（49 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>accumulate</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>equals</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>get</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getBoolean</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getBooleanOrNull</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getDouble</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getDoubleOrNull</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getDoubleValue</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getInt</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getIntOrNull</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>getIntegerValue</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>getJSONArray</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>getJSONArrayOrNull</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>getJSONObject</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>getJSONObjectOrNull</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>getLong</code></td><td>1</td></tr>
 * <tr><td>17</td><td>public</td><td><code>getLongOrNull</code></td><td>1</td></tr>
 * <tr><td>18</td><td>public</td><td><code>getString</code></td><td>1</td></tr>
 * <tr><td>19</td><td>public</td><td><code>getStringOrNull</code></td><td>1</td></tr>
 * <tr><td>20</td><td>public</td><td><code>has</code></td><td>1</td></tr>
 * <tr><td>21</td><td>public</td><td><code>hashCode</code></td><td>0</td></tr>
 * <tr><td>22</td><td>public</td><td><code>innerJSONObject</code></td><td>0</td></tr>
 * <tr><td>23</td><td>public</td><td><code>isNull</code></td><td>1</td></tr>
 * <tr><td>24</td><td>public</td><td><code>keys</code></td><td>0</td></tr>
 * <tr><td>25</td><td>public</td><td><code>length</code></td><td>0</td></tr>
 * <tr><td>26</td><td>public</td><td><code>names</code></td><td>0</td></tr>
 * <tr><td>27</td><td>public</td><td><code>opt</code></td><td>1</td></tr>
 * <tr><td>28</td><td>public</td><td><code>optBoolean</code></td><td>1</td></tr>
 * <tr><td>29</td><td>public</td><td><code>optDouble</code></td><td>1</td></tr>
 * <tr><td>30</td><td>public</td><td><code>optInt</code></td><td>1</td></tr>
 * <tr><td>31</td><td>public</td><td><code>optJSONArray</code></td><td>1</td></tr>
 * <tr><td>32</td><td>public</td><td><code>optJSONObject</code></td><td>1</td></tr>
 * <tr><td>33</td><td>public</td><td><code>optLong</code></td><td>1</td></tr>
 * <tr><td>34</td><td>public</td><td><code>optString</code></td><td>1</td></tr>
 * <tr><td>35</td><td>public</td><td><code>put</code></td><td>2</td></tr>
 * <tr><td>36</td><td>public</td><td><code>putOpt</code></td><td>2</td></tr>
 * <tr><td>37</td><td>public</td><td><code>remove</code></td><td>1</td></tr>
 * <tr><td>38</td><td>public</td><td><code>toJSONArray</code></td><td>1</td></tr>
 * <tr><td>39</td><td>public</td><td><code>toString</code></td><td>0</td></tr>
 * <tr><td>40</td><td>public</td><td><code>optBoolean</code></td><td>2</td></tr>
 * <tr><td>…</td><td>—</td><td>其余 9 个方法</td><td>—</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JSONObjectProxy extends JSONObject implements Serializable {
    private JSONObject jsonObject;

    public JSONObjectProxy() {
        this.jsonObject = new JSONObject();
    }

    @Override // org.json.JSONObject
    public JSONObject accumulate(String text, Object obj) throws JSONException {
        return this.jsonObject.accumulate(text, obj);
    }

    public boolean equals(JSONObject json2) {
        JSONObject json22 = this.jsonObject;
        if (json22 == json2) {
            return true;
        }
        if (json22 == null || json2 == null) {
            return false;
        }
        return json22.toString().equals(json2.toString());
    }

    @Override // org.json.JSONObject
    public Object get(String text) throws JSONException {
        return this.jsonObject.get(text);
    }

    @Override // org.json.JSONObject
    public boolean getBoolean(String text) throws JSONException {
        return this.jsonObject.getBoolean(text);
    }

    @Deprecated
    public Boolean getBooleanOrNull(String text) {
        if (this.jsonObject.isNull(text)) {
            return null;
        }
        try {
            return Boolean.valueOf(this.jsonObject.getBoolean(text));
        } catch (JSONException error11) {
            if (OKLog.V) {
                OKLog.v(JSONObjectProxy.class.getName(), error11.getMessage());
            }
            return null;
        }
    }

    @Override // org.json.JSONObject
    public double getDouble(String text) throws JSONException {
        return this.jsonObject.getDouble(text);
    }

    @Deprecated
    public Double getDoubleOrNull(String text) {
        if (this.jsonObject.isNull(text)) {
            return null;
        }
        try {
            return Double.valueOf(this.jsonObject.getDouble(text));
        } catch (JSONException error11) {
            if (OKLog.V) {
                OKLog.v(JSONObjectProxy.class.getName(), error11.getMessage());
            }
            return null;
        }
    }

    public double getDoubleValue(String text) {
        if (this.jsonObject.isNull(text)) {
            return -1.0d;
        }
        try {
            return this.jsonObject.getDouble(text);
        } catch (JSONException error11) {
            if (OKLog.V) {
                OKLog.v(JSONObjectProxy.class.getName(), error11.getMessage());
            }
            return -1.0d;
        }
    }

    @Override // org.json.JSONObject
    public int getInt(String text) throws JSONException {
        return this.jsonObject.getInt(text);
    }

    @Deprecated
    public Integer getIntOrNull(String text) {
        if (this.jsonObject.isNull(text)) {
            return null;
        }
        try {
            return Integer.valueOf(this.jsonObject.getInt(text));
        } catch (JSONException error11) {
            if (OKLog.V) {
                OKLog.v(JSONObjectProxy.class.getName(), error11.getMessage());
            }
            return null;
        }
    }

    public int getIntegerValue(String text) {
        if (this.jsonObject.isNull(text)) {
            return -1;
        }
        try {
            return this.jsonObject.getInt(text);
        } catch (JSONException error11) {
            if (OKLog.V) {
                OKLog.v(JSONObjectProxy.class.getName(), error11.getMessage());
            }
            return -1;
        }
    }

    @Override // org.json.JSONObject
    public JSONArrayPoxy getJSONArray(String text) throws JSONException {
        return new JSONArrayPoxy(this.jsonObject.getJSONArray(text));
    }

    public JSONArrayPoxy getJSONArrayOrNull(String text) {
        if (this.jsonObject.isNull(text)) {
            return null;
        }
        try {
            return new JSONArrayPoxy(this.jsonObject.getJSONArray(text));
        } catch (JSONException unused) {
            return null;
        }
    }

    @Override // org.json.JSONObject
    public JSONObjectProxy getJSONObject(String text) throws JSONException {
        return new JSONObjectProxy(this.jsonObject.getJSONObject(text));
    }

    public JSONObjectProxy getJSONObjectOrNull(String text) {
        if (this.jsonObject.isNull(text)) {
            return null;
        }
        try {
            return new JSONObjectProxy(this.jsonObject.getJSONObject(text));
        } catch (JSONException unused) {
            return null;
        }
    }

    @Override // org.json.JSONObject
    public long getLong(String text) throws JSONException {
        return this.jsonObject.getLong(text);
    }

    @Deprecated
    public Long getLongOrNull(String text) {
        if (this.jsonObject.isNull(text)) {
            return null;
        }
        try {
            return Long.valueOf(this.jsonObject.getLong(text));
        } catch (JSONException error11) {
            if (OKLog.V) {
                OKLog.v(JSONObjectProxy.class.getName(), error11.getMessage());
            }
            return null;
        }
    }

    @Override // org.json.JSONObject
    public String getString(String text) throws JSONException {
        return this.jsonObject.getString(text);
    }

    @Deprecated
    public String getStringOrNull(String text) {
        if (this.jsonObject.isNull(text)) {
            return null;
        }
        try {
            return this.jsonObject.getString(text);
        } catch (JSONException error11) {
            if (OKLog.V) {
                OKLog.v(JSONObjectProxy.class.getName(), error11.getMessage());
            }
            return null;
        }
    }

    @Override // org.json.JSONObject
    public boolean has(String text) {
        return this.jsonObject.has(text);
    }

    public int hashCode() {
        return this.jsonObject.hashCode();
    }

    public JSONObject innerJSONObject() {
        return this.jsonObject;
    }

    @Override // org.json.JSONObject
    public boolean isNull(String text) {
        return this.jsonObject.isNull(text);
    }

    @Override // org.json.JSONObject
    public Iterator keys() {
        return this.jsonObject.keys();
    }

    @Override // org.json.JSONObject
    public int length() {
        return this.jsonObject.length();
    }

    @Override // org.json.JSONObject
    public JSONArray names() {
        return this.jsonObject.names();
    }

    @Override // org.json.JSONObject
    public Object opt(String text) {
        return this.jsonObject.opt(text);
    }

    @Override // org.json.JSONObject
    public boolean optBoolean(String text) {
        return this.jsonObject.optBoolean(text);
    }

    @Override // org.json.JSONObject
    public double optDouble(String text) {
        return this.jsonObject.optDouble(text);
    }

    @Override // org.json.JSONObject
    public int optInt(String text) {
        return this.jsonObject.optInt(text);
    }

    @Override // org.json.JSONObject
    public JSONArray optJSONArray(String text) {
        return this.jsonObject.optJSONArray(text);
    }

    @Override // org.json.JSONObject
    public JSONObject optJSONObject(String text) {
        return this.jsonObject.optJSONObject(text);
    }

    @Override // org.json.JSONObject
    public long optLong(String text) {
        return this.jsonObject.optLong(text);
    }

    @Override // org.json.JSONObject
    public String optString(String text) {
        return this.jsonObject.optString(text);
    }

    @Override // org.json.JSONObject
    public JSONObject put(String text, double d11) throws JSONException {
        return this.jsonObject.put(text, d11);
    }

    @Override // org.json.JSONObject
    public JSONObject putOpt(String text, Object obj) throws JSONException {
        return this.jsonObject.putOpt(text, obj);
    }

    @Override // org.json.JSONObject
    public Object remove(String text) {
        return this.jsonObject.remove(text);
    }

    @Override // org.json.JSONObject
    public JSONArray toJSONArray(JSONArray jsonArray) throws JSONException {
        return this.jsonObject.toJSONArray(jsonArray);
    }

    @Override // org.json.JSONObject
    public String toString() {
        return this.jsonObject.toString();
    }

    public JSONObjectProxy(JSONObject json2) {
        this.jsonObject = json2;
    }

    @Override // org.json.JSONObject
    public boolean optBoolean(String text, boolean flag) {
        return this.jsonObject.optBoolean(text, flag);
    }

    @Override // org.json.JSONObject
    public double optDouble(String text, double d11) {
        return this.jsonObject.optDouble(text, d11);
    }

    @Override // org.json.JSONObject
    public int optInt(String text, int index) {
        return this.jsonObject.optInt(text, index);
    }

    @Override // org.json.JSONObject
    public long optLong(String text, long value) {
        return this.jsonObject.optLong(text, value);
    }

    @Override // org.json.JSONObject
    public String optString(String text, String text2) {
        return this.jsonObject.optString(text, text2);
    }

    @Override // org.json.JSONObject
    public JSONObject put(String text, int index) throws JSONException {
        return this.jsonObject.put(text, index);
    }

    @Override // org.json.JSONObject
    public String toString(int index) throws JSONException {
        return this.jsonObject.toString(index);
    }

    @Override // org.json.JSONObject
    public JSONObject put(String text, long value) throws JSONException {
        return this.jsonObject.put(text, value);
    }

    @Override // org.json.JSONObject
    public JSONObject put(String text, Object obj) throws JSONException {
        return this.jsonObject.put(text, obj);
    }

    @Override // org.json.JSONObject
    public JSONObject put(String text, boolean flag) throws JSONException {
        return this.jsonObject.put(text, flag);
    }
}
