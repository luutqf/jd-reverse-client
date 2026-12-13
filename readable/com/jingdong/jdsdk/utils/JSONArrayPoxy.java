package com.jingdong.jdsdk.utils;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/jdsdk/utils/JSONArrayPoxy.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（41 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>equals</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>get</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getBoolean</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getDouble</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getInt</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getJSONArray</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getJSONArrayOrNull</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getJSONObject</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getJSONObjectOrNull</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getLong</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>getString</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>hashCode</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>isNull</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>join</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>length</code></td><td>0</td></tr>
 * <tr><td>16</td><td>public</td><td><code>opt</code></td><td>1</td></tr>
 * <tr><td>17</td><td>public</td><td><code>optBoolean</code></td><td>1</td></tr>
 * <tr><td>18</td><td>public</td><td><code>optDouble</code></td><td>1</td></tr>
 * <tr><td>19</td><td>public</td><td><code>optInt</code></td><td>1</td></tr>
 * <tr><td>20</td><td>public</td><td><code>optJSONArray</code></td><td>1</td></tr>
 * <tr><td>21</td><td>public</td><td><code>optJSONObject</code></td><td>1</td></tr>
 * <tr><td>22</td><td>public</td><td><code>optLong</code></td><td>1</td></tr>
 * <tr><td>23</td><td>public</td><td><code>optString</code></td><td>1</td></tr>
 * <tr><td>24</td><td>public</td><td><code>put</code></td><td>1</td></tr>
 * <tr><td>25</td><td>public</td><td><code>toJSONObject</code></td><td>1</td></tr>
 * <tr><td>26</td><td>public</td><td><code>toString</code></td><td>0</td></tr>
 * <tr><td>27</td><td>public</td><td><code>optBoolean</code></td><td>2</td></tr>
 * <tr><td>28</td><td>public</td><td><code>optDouble</code></td><td>2</td></tr>
 * <tr><td>29</td><td>public</td><td><code>optInt</code></td><td>2</td></tr>
 * <tr><td>30</td><td>public</td><td><code>optLong</code></td><td>2</td></tr>
 * <tr><td>31</td><td>public</td><td><code>optString</code></td><td>2</td></tr>
 * <tr><td>32</td><td>public</td><td><code>put</code></td><td>1</td></tr>
 * <tr><td>33</td><td>public</td><td><code>toString</code></td><td>1</td></tr>
 * <tr><td>34</td><td>public</td><td><code>put</code></td><td>2</td></tr>
 * <tr><td>35</td><td>public</td><td><code>put</code></td><td>2</td></tr>
 * <tr><td>36</td><td>public</td><td><code>put</code></td><td>2</td></tr>
 * <tr><td>37</td><td>public</td><td><code>put</code></td><td>2</td></tr>
 * <tr><td>38</td><td>public</td><td><code>put</code></td><td>2</td></tr>
 * <tr><td>39</td><td>public</td><td><code>put</code></td><td>1</td></tr>
 * <tr><td>40</td><td>public</td><td><code>put</code></td><td>1</td></tr>
 * <tr><td>…</td><td>—</td><td>其余 1 个方法</td><td>—</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JSONArrayPoxy extends JSONArray {
    private JSONArray jsonArray;

    public JSONArrayPoxy() {
        this.jsonArray = new JSONArray();
    }

    @Override // org.json.JSONArray
    public boolean equals(Object obj) {
        return this.jsonArray.equals(obj);
    }

    @Override // org.json.JSONArray
    public Object get(int index) throws JSONException {
        return this.jsonArray.get(index);
    }

    @Override // org.json.JSONArray
    public boolean getBoolean(int index) throws JSONException {
        return this.jsonArray.getBoolean(index);
    }

    @Override // org.json.JSONArray
    public double getDouble(int index) throws JSONException {
        return this.jsonArray.getDouble(index);
    }

    @Override // org.json.JSONArray
    public int getInt(int index) throws JSONException {
        return this.jsonArray.getInt(index);
    }

    @Override // org.json.JSONArray
    public JSONArrayPoxy getJSONArray(int index) throws JSONException {
        return new JSONArrayPoxy(this.jsonArray.getJSONArray(index));
    }

    public JSONArrayPoxy getJSONArrayOrNull(int index) {
        try {
            return new JSONArrayPoxy(this.jsonArray.getJSONArray(index));
        } catch (JSONException unused) {
            return null;
        }
    }

    @Override // org.json.JSONArray
    public JSONObjectProxy getJSONObject(int index) throws JSONException {
        return new JSONObjectProxy(new JSONObjectProxy(this.jsonArray.getJSONObject(index)));
    }

    public JSONObjectProxy getJSONObjectOrNull(int index) {
        try {
            return new JSONObjectProxy(new JSONObjectProxy(this.jsonArray.getJSONObject(index)));
        } catch (JSONException unused) {
            return null;
        }
    }

    @Override // org.json.JSONArray
    public long getLong(int index) throws JSONException {
        return this.jsonArray.getLong(index);
    }

    @Override // org.json.JSONArray
    public String getString(int index) throws JSONException {
        return this.jsonArray.getString(index);
    }

    @Override // org.json.JSONArray
    public int hashCode() {
        return this.jsonArray.hashCode();
    }

    @Override // org.json.JSONArray
    public boolean isNull(int index) {
        return this.jsonArray.isNull(index);
    }

    @Override // org.json.JSONArray
    public String join(String text) throws JSONException {
        return this.jsonArray.join(text);
    }

    @Override // org.json.JSONArray
    public int length() {
        return this.jsonArray.length();
    }

    @Override // org.json.JSONArray
    public Object opt(int index) {
        return this.jsonArray.opt(index);
    }

    @Override // org.json.JSONArray
    public boolean optBoolean(int index) {
        return this.jsonArray.optBoolean(index);
    }

    @Override // org.json.JSONArray
    public double optDouble(int index) {
        return this.jsonArray.optDouble(index);
    }

    @Override // org.json.JSONArray
    public int optInt(int index) {
        return this.jsonArray.optInt(index);
    }

    @Override // org.json.JSONArray
    public JSONArray optJSONArray(int index) {
        return this.jsonArray.optJSONArray(index);
    }

    @Override // org.json.JSONArray
    public JSONObject optJSONObject(int index) {
        return this.jsonArray.optJSONObject(index);
    }

    @Override // org.json.JSONArray
    public long optLong(int index) {
        return this.jsonArray.optLong(index);
    }

    @Override // org.json.JSONArray
    public String optString(int index) {
        return this.jsonArray.optString(index);
    }

    @Override // org.json.JSONArray
    public JSONArray put(double d11) throws JSONException {
        return this.jsonArray.put(d11);
    }

    @Override // org.json.JSONArray
    public JSONObject toJSONObject(JSONArray jsonArray2) throws JSONException {
        return this.jsonArray.toJSONObject(jsonArray2);
    }

    @Override // org.json.JSONArray
    public String toString() {
        return this.jsonArray.toString();
    }

    public JSONArrayPoxy(JSONArray jsonArray2) {
        this.jsonArray = jsonArray2;
    }

    @Override // org.json.JSONArray
    public boolean optBoolean(int index, boolean flag) {
        return this.jsonArray.optBoolean(index, flag);
    }

    @Override // org.json.JSONArray
    public double optDouble(int index, double d11) {
        return this.jsonArray.optDouble(index, d11);
    }

    @Override // org.json.JSONArray
    public int optInt(int index, int index12) {
        return this.jsonArray.optInt(index, index12);
    }

    @Override // org.json.JSONArray
    public long optLong(int index, long value) {
        return this.jsonArray.optLong(index, value);
    }

    @Override // org.json.JSONArray
    public String optString(int index, String text) {
        return this.jsonArray.optString(index, text);
    }

    @Override // org.json.JSONArray
    public JSONArray put(int index) {
        return this.jsonArray.put(index);
    }

    @Override // org.json.JSONArray
    public String toString(int index) throws JSONException {
        return this.jsonArray.toString(index);
    }

    @Override // org.json.JSONArray
    public JSONArray put(int index, double d11) throws JSONException {
        return this.jsonArray.put(index, d11);
    }

    @Override // org.json.JSONArray
    public JSONArray put(int index, int index12) throws JSONException {
        return this.jsonArray.put(index, index12);
    }

    @Override // org.json.JSONArray
    public JSONArray put(int index, long value) throws JSONException {
        return this.jsonArray.put(index, value);
    }

    @Override // org.json.JSONArray
    public JSONArray put(int index, Object obj) throws JSONException {
        return this.jsonArray.put(index, obj);
    }

    @Override // org.json.JSONArray
    public JSONArray put(int index, boolean flag) throws JSONException {
        return this.jsonArray.put(index, flag);
    }

    @Override // org.json.JSONArray
    public JSONArray put(long value) {
        return this.jsonArray.put(value);
    }

    @Override // org.json.JSONArray
    public JSONArray put(Object obj) {
        return this.jsonArray.put(obj);
    }

    @Override // org.json.JSONArray
    public JSONArray put(boolean flag) {
        return this.jsonArray.put(flag);
    }
}
