package com.jingdong.jdsdk.utils;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Set;

/**
 * 逆向注释：`com/jingdong/jdsdk/utils/SharedPreferencesMigrator.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（13 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getBoolean</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getFloat</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getInt</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getLong</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getString</code></td><td>2</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getStringSet</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>putBoolean</code></td><td>2</td></tr>
 * <tr><td>8</td><td>public</td><td><code>putFloat</code></td><td>2</td></tr>
 * <tr><td>9</td><td>public</td><td><code>putInt</code></td><td>2</td></tr>
 * <tr><td>10</td><td>public</td><td><code>putLong</code></td><td>2</td></tr>
 * <tr><td>11</td><td>public</td><td><code>putString</code></td><td>2</td></tr>
 * <tr><td>12</td><td>public</td><td><code>putStringSet</code></td><td>2</td></tr>
 * <tr><td>13</td><td>public</td><td><code>remove</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class SharedPreferencesMigrator {
    private SharedPreferences newPreferences;
    private SharedPreferences oldPreferences;

    public SharedPreferencesMigrator(Context context, SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2) {
        if (context == null || sharedPreferences == null || sharedPreferences2 == null) {
            throw new IllegalArgumentException("Context, newPrefName, and oldPreferences must not be null");
        }
        this.oldPreferences = sharedPreferences2;
        this.newPreferences = sharedPreferences;
    }

    public boolean getBoolean(String text, boolean flag) {
        return (this.newPreferences.contains(text) ? this.newPreferences : this.oldPreferences).getBoolean(text, flag);
    }

    public float getFloat(String text, float floatValue11) {
        return (this.newPreferences.contains(text) ? this.newPreferences : this.oldPreferences).getFloat(text, floatValue11);
    }

    public int getInt(String text, int index) {
        return (this.newPreferences.contains(text) ? this.newPreferences : this.oldPreferences).getInt(text, index);
    }

    public long getLong(String text, long value) {
        return (this.newPreferences.contains(text) ? this.newPreferences : this.oldPreferences).getLong(text, value);
    }

    public String getString(String text, String text2) {
        return (this.newPreferences.contains(text) ? this.newPreferences : this.oldPreferences).getString(text, text2);
    }

    public Set<String> getStringSet(String text, Set<String> set) {
        return (this.newPreferences.contains(text) ? this.newPreferences : this.oldPreferences).getStringSet(text, set);
    }

    public void putBoolean(String text, boolean flag) {
        this.newPreferences.edit().putBoolean(text, flag).apply();
        if (this.oldPreferences.contains(text)) {
            this.oldPreferences.edit().remove(text).apply();
        }
    }

    public void putFloat(String text, float floatValue11) {
        this.newPreferences.edit().putFloat(text, floatValue11).apply();
        if (this.oldPreferences.contains(text)) {
            this.oldPreferences.edit().remove(text).apply();
        }
    }

    public void putInt(String text, int index) {
        this.newPreferences.edit().putInt(text, index).apply();
        if (this.oldPreferences.contains(text)) {
            this.oldPreferences.edit().remove(text).apply();
        }
    }

    public void putLong(String text, long value) {
        this.newPreferences.edit().putLong(text, value).apply();
        if (this.oldPreferences.contains(text)) {
            this.oldPreferences.edit().remove(text).apply();
        }
    }

    public void putString(String text, String text2) {
        this.newPreferences.edit().putString(text, text2).apply();
        if (this.oldPreferences.contains(text)) {
            this.oldPreferences.edit().remove(text).apply();
        }
    }

    public void putStringSet(String text, Set<String> set) {
        this.newPreferences.edit().putStringSet(text, set).apply();
        if (this.oldPreferences.contains(text)) {
            this.oldPreferences.edit().remove(text).apply();
        }
    }

    public void remove(String text) {
        this.newPreferences.edit().remove(text).apply();
        if (this.oldPreferences.contains(text)) {
            this.oldPreferences.edit().remove(text).apply();
        }
    }
}
