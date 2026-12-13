package com.jingdong.jdsdk.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.jd.jdsdk.security.AesCbcCrypto;
import com.jd.sdk.kv.JDKV;
import com.jingdong.common.utils.security.JDAesCrypto;
import com.jingdong.sdk.oklog.OKLog;
import java.util.Map;
import java.util.Set;

/**
 * 逆向注释：`com/jingdong/jdsdk/utils/JDSharedPreferences.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（23 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>apply</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>clear</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>commit</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>putBoolean</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>putFloat</code></td><td>2</td></tr>
 * <tr><td>6</td><td>public</td><td><code>putInt</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>putLong</code></td><td>2</td></tr>
 * <tr><td>8</td><td>public</td><td><code>putString</code></td><td>2</td></tr>
 * <tr><td>9</td><td>public</td><td><code>putStringSet</code></td><td>2</td></tr>
 * <tr><td>10</td><td>public</td><td><code>remove</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>decrypt</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>encrypt</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>contains</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>edit</code></td><td>0</td></tr>
 * <tr><td>15</td><td>public</td><td><code>getAll</code></td><td>0</td></tr>
 * <tr><td>16</td><td>public</td><td><code>getBoolean</code></td><td>2</td></tr>
 * <tr><td>17</td><td>public</td><td><code>getFloat</code></td><td>2</td></tr>
 * <tr><td>18</td><td>public</td><td><code>getInt</code></td><td>2</td></tr>
 * <tr><td>19</td><td>public</td><td><code>getLong</code></td><td>2</td></tr>
 * <tr><td>20</td><td>public</td><td><code>getString</code></td><td>2</td></tr>
 * <tr><td>21</td><td>public</td><td><code>getStringSet</code></td><td>2</td></tr>
 * <tr><td>22</td><td>public</td><td><code>registerOnSharedPreferenceChangeListener</code></td><td>1</td></tr>
 * <tr><td>23</td><td>public</td><td><code>unregisterOnSharedPreferenceChangeListener</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class JDSharedPreferences implements SharedPreferences {
    private static final String AES_KEY = "!@#$";
    private static final String TAG = "JDSharedPreferences";
    private SharedPreferences mSharedPreferences;

    public class AesCipher implements SharedPreferences.Editor {

        /* JADX INFO: renamed from: AesCipher, reason: collision with root package name */
        private SharedPreferences.Editor editorField;

        public AesCipher(SharedPreferences.Editor editor) {
            this.editorField = editor;
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            this.editorField.apply();
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor clear() {
            return this.editorField.clear();
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            this.editorField.apply();
            return true;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putBoolean(String text2, boolean flag) {
            return this.editorField.putBoolean(text2, flag);
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putFloat(String text2, float floatValue11) {
            return this.editorField.putFloat(text2, floatValue11);
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putInt(String text2, int index) {
            return this.editorField.putInt(text2, index);
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putLong(String text2, long value) {
            return this.editorField.putLong(text2, value);
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putString(String text2, @Nullable String text22) {
            if (!TextUtils.isEmpty(text2)) {
                String strEncrypt = JDSharedPreferences.encrypt(text22);
                if (!TextUtils.isEmpty(strEncrypt)) {
                    String text3 = String.format("%s_encryptV2", text2);
                    this.editorField.putString(text3, strEncrypt);
                    if (OKLog.D) {
                        OKLog.d(JDSharedPreferences.TAG, "Put String with key : " + text3 + ", value : " + strEncrypt);
                    }
                    this.editorField.remove(text2);
                    this.editorField.remove(String.format("%s_encrypt", text2));
                }
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putStringSet(String text2, @Nullable Set<String> set) {
            return this.editorField.putStringSet(text2, set);
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor remove(String text2) {
            if (!TextUtils.isEmpty(text2)) {
                this.editorField.remove(text2);
                this.editorField.remove(String.format("%s_encrypt", text2));
                this.editorField.remove(String.format("%s_encryptV2", text2));
            }
            return this.editorField;
        }
    }

    public JDSharedPreferences(Context context, String text2, int index) {
        this.mSharedPreferences = JDKV.adapt(context, text2);
    }

    public static String decrypt(String text2) {
        try {
            return new String(AesCbcCrypto.decrypt(p8.a.d(text2.getBytes()), JDAesCrypto.getRawKey(AES_KEY), (byte[]) null));
        } catch (Exception error11) {
            error11.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String encrypt(String text2) {
        try {
            return p8.a.i(AesCbcCrypto.encrypt(text2.getBytes(), JDAesCrypto.getRawKey(AES_KEY), (byte[]) null));
        } catch (Exception error11) {
            if (OKLog.D) {
                error11.printStackTrace();
            }
            return null;
        }
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return false;
        }
        return this.mSharedPreferences.contains(text2) || this.mSharedPreferences.contains(String.format("%s_encrypt", text2)) || this.mSharedPreferences.contains(String.format("%s_encryptV2", text2));
    }

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        return new AesCipher(this.mSharedPreferences.edit());
    }

    @Override // android.content.SharedPreferences
    public Map<String, ?> getAll() {
        return this.mSharedPreferences.getAll();
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String text2, boolean flag) {
        return this.mSharedPreferences.getBoolean(text2, flag);
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String text2, float floatValue11) {
        return this.mSharedPreferences.getFloat(text2, floatValue11);
    }

    @Override // android.content.SharedPreferences
    public int getInt(String text2, int index) {
        return this.mSharedPreferences.getInt(text2, index);
    }

    @Override // android.content.SharedPreferences
    public long getLong(String text2, long value) {
        return this.mSharedPreferences.getLong(text2, value);
    }

    @Override // android.content.SharedPreferences
    @Nullable
    public String getString(String text2, @Nullable String text22) {
        if (TextUtils.isEmpty(text2)) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String text3 = String.format("%s_encrypt", text2);
        String text4 = String.format("%s_encryptV2", text2);
        String string = null;
        if (this.mSharedPreferences.contains(text4)) {
            String string2 = this.mSharedPreferences.getString(text4, "");
            if (!TextUtils.isEmpty(string2)) {
                string = decrypt(string2);
                if (OKLog.D) {
                    OKLog.d(TAG, "get encrypt string with key : " + text4 + ", value : " + string2 + ", clearText : " + string);
                }
            }
        } else if (this.mSharedPreferences.contains(text3)) {
            String string3 = this.mSharedPreferences.getString(text3, "");
            if (!TextUtils.isEmpty(string3)) {
                string = JDAesCrypto.decrypt(AES_KEY, string3);
                if (OKLog.D) {
                    OKLog.d(TAG, "get encrypt string with key : " + text3 + ", value : " + string3 + ", clearText : " + string);
                }
                restore(text2, string);
            }
        } else if (this.mSharedPreferences.contains(text2)) {
            string = this.mSharedPreferences.getString(text2, "");
            if (OKLog.D) {
                OKLog.d(TAG, "get origin string with key : " + text2 + ", value : " + string);
            }
            restore(text2, string);
        }
        if (OKLog.D) {
            OKLog.d(TAG, "[JDSharedPreferences] getString cost : " + (System.currentTimeMillis() - jCurrentTimeMillis));
        }
        return !TextUtils.isEmpty(string) ? string : text22;
    }

    @Override // android.content.SharedPreferences
    @Nullable
    public Set<String> getStringSet(String text2, @Nullable Set<String> set) {
        return this.mSharedPreferences.getStringSet(text2, set);
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.mSharedPreferences.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    void restore(String text2, String text22) {
        if (TextUtils.isEmpty(text2) || TextUtils.isEmpty(text22)) {
            return;
        }
        AesCipher aVar = (AesCipher) edit();
        aVar.putString(text2, text22);
        aVar.apply();
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.mSharedPreferences.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }
}
