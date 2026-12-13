package com.jingdong.jdsdk.utils;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.db.IJdTable;
import com.jingdong.sdk.oklog.OKLog;
import java.util.Iterator;

/**
 * 逆向注释：`com/jingdong/jdsdk/utils/DBHelperUtil.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（5 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>AesCipher</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>onCreate</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>onUpgrade</code></td><td>3</td></tr>
 * <tr><td>4</td><td>public</td><td><code>closeDatabase</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getDatabase</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DBHelperUtil {
    private static final String DB_NAME = "jd.db";
    private static final String TAG = "DBHelperUtil";
    private static AesCipher mOpenHelper = null;
    private static int versionCode = 25289;

    private static class AesCipher extends SQLiteOpenHelper {
        public AesCipher(Context context, String text, SQLiteDatabase.CursorFactory cursorFactory, int index) {
            super(context, text, cursorFactory, index);
        }

        private IJdTable AesCipher(String text) {
            try {
                return (IJdTable) Class.forName(text).newInstance();
            } catch (ClassNotFoundException | IllegalAccessException | InstantiationException error11) {
                OKLog.e(DBHelperUtil.TAG, error11);
                return null;
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            Iterator<String> it = zd0.a.a().b().iterator();
            while (it.hasNext()) {
                IJdTable iJdTableA = AesCipher(it.next());
                if (iJdTableA != null) {
                    iJdTableA.create(sQLiteDatabase);
                }
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int index, int index12) {
            if (index < index12) {
                if (OKLog.I) {
                    OKLog.i("onUpgrade", "++++++++++oldVersion:" + index + "newVersion:" + index12);
                }
                Iterator<String> it = zd0.a.a().b().iterator();
                while (it.hasNext()) {
                    IJdTable iJdTableA = AesCipher(it.next());
                    if (iJdTableA != null) {
                        iJdTableA.upgrade(sQLiteDatabase, index, index12);
                    }
                }
                onCreate(sQLiteDatabase);
            }
        }
    }

    public static void closeDatabase() {
    }

    public static synchronized SQLiteDatabase getDatabase() throws Exception {
        SQLiteDatabase writableDatabase;
        if (mOpenHelper == null) {
            mOpenHelper = new AesCipher(JdSdk.getInstance().getApplicationContext(), DB_NAME, null, versionCode);
        }
        try {
            writableDatabase = mOpenHelper.getWritableDatabase();
            if (OKLog.D) {
                OKLog.d("Temp", "writableDatabase 1 -->> " + writableDatabase);
            }
        } catch (Exception error11) {
            OKLog.e(TAG, error11);
            JdSdk.getInstance().getApplicationContext().deleteDatabase(DB_NAME);
            SQLiteDatabase writableDatabase2 = mOpenHelper.getWritableDatabase();
            if (OKLog.D) {
                OKLog.d("Temp", "writableDatabase 2 -->> " + writableDatabase2);
            }
            return writableDatabase2;
        }
        return writableDatabase;
    }
}
