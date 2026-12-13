package com.jingdong.jdsdk.mta;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.jingdong.jdsdk.db.IJdTable;
import com.jingdong.jdsdk.utils.DBHelperUtil;

/**
 * 逆向注释：`com/jingdong/jdsdk/mta/JDMtaCacheTable.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`TABLE_NAME`、`TB_COLUMN_ID`、`TB_COLUMN_SOURCE`。
 *
 * <h3>成员方法（5 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>delete</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>findSource</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>insertOrUpdate</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>create</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>upgrade</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDMtaCacheTable implements IJdTable {
    public static final String TABLE_NAME = "jd_mta_cache_file";
    public static final String TB_COLUMN_ID = "id";
    public static final String TB_COLUMN_SOURCE = "source";

    public static synchronized void delete(String text2) {
        try {
            DBHelperUtil.getDatabase().delete(TABLE_NAME, "id = ?", new String[]{text2});
        } catch (Throwable unused) {
        }
        DBHelperUtil.closeDatabase();
    }

    @SuppressLint({"NewApi"})
    public static synchronized String findSource(String text2) {
        Cursor cursorQuery;
        try {
            try {
                SQLiteDatabase database = DBHelperUtil.getDatabase();
                new ContentValues().put("id", text2);
                cursorQuery = database.query(TABLE_NAME, null, "id = ? ", new String[]{text2}, null, null, null);
                try {
                    if (!cursorQuery.moveToNext()) {
                        if (!cursorQuery.isClosed()) {
                        }
                        DBHelperUtil.closeDatabase();
                        return "";
                    }
                    String text22 = new String(Base64Codec.d(cursorQuery.getString(cursorQuery.getColumnIndex("source"))));
                    if (!cursorQuery.isClosed()) {
                        cursorQuery.close();
                    }
                    DBHelperUtil.closeDatabase();
                    return text22;
                } catch (Throwable unused) {
                    if (cursorQuery != null && !cursorQuery.isClosed()) {
                    }
                    DBHelperUtil.closeDatabase();
                    return "";
                }
            } catch (Throwable error2) {
                throw error2;
            }
        } catch (Throwable unused2) {
            cursorQuery = null;
        }
        cursorQuery.close();
        DBHelperUtil.closeDatabase();
        return "";
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004b A[Catch: all -> 0x0049, TRY_LEAVE, TryCatch #0 {all -> 0x0049, blocks: (B:11:0x003d, B:13:0x0043, B:15:0x004b), top: B:34:0x003d }] */
    public static synchronized void insertOrUpdate(String text2, String text22) {
        try {
            String strJ = Base64Codec.getValueByByte(text22.getBytes());
            if (TextUtils.isEmpty(text2)) {
                return;
            }
            Cursor cursor = null;
            try {
                SQLiteDatabase database = DBHelperUtil.getDatabase();
                ContentValues contentValues = new ContentValues();
                contentValues.put("id", text2);
                contentValues.put("source", strJ);
                String[] strArr = {text2};
                Cursor cursorQuery = database.query(TABLE_NAME, null, "id = ? ", strArr, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.getCount() > 0) {
                            database.update(TABLE_NAME, contentValues, "id = ? ", strArr);
                        } else {
                            database.insert(TABLE_NAME, null, contentValues);
                        }
                        if (cursorQuery != null && !cursorQuery.isClosed()) {
                            cursorQuery.close();
                        }
                    } catch (Throwable unused) {
                        cursor = cursorQuery;
                        if (cursor != null && !cursor.isClosed()) {
                            cursorQuery = cursor;
                        }
                        DBHelperUtil.closeDatabase();
                    }
                } else {
                    database.insert(TABLE_NAME, null, contentValues);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                }
            } catch (Throwable unused2) {
            }
            DBHelperUtil.closeDatabase();
        } catch (Throwable error2) {
            throw error2;
        }
    }

    @Override // com.jingdong.jdsdk.db.IJdTable
    public void create(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE jd_mta_cache_file('id' TEXT PRIMARY KEY  NOT NULL ,source TEXT)");
    }

    @Override // com.jingdong.jdsdk.db.IJdTable
    public void upgrade(SQLiteDatabase sQLiteDatabase, int index, int index12) {
        sQLiteDatabase.execSQL("drop table if exists jd_mta_cache_file");
    }
}
