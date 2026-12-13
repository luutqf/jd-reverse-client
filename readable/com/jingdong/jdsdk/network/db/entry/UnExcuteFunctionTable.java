package com.jingdong.jdsdk.network.db.entry;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.jingdong.jdsdk.db.IJdTable;
import com.jingdong.jdsdk.utils.DBHelperUtil;
import com.jingdong.sdk.oklog.OKLog;
import java.util.ArrayList;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/db/entry/UnExcuteFunctionTable.java`
 *
 * <p>模块：JD SDK 网络层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`TB_CLOUMN_CALL_BACK`、`TB_CLOUMN_FUNCTION_ID`、`TB_CLOUMN_HOST`、`TB_CLOUMN_IF_NEED_LOADING_MODEL`、`TB_CLOUMN_IF_NOTIFY_USER`、`TB_CLOUMN_JSON_PARAMS`、`TB_CLOUMN_MD5`、`TB_UN_EXCUTE_FUCTION_TABLE`。
 *
 * <h3>成员方法（7 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>deleteUnExcuteFunction</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>deleteUnExcuteFunctionWithFuctionMd5</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getAllUnExcuteFuntionWithFuntionId</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getUnExcuteFunctionList</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>saveUnExcuteFunction</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>create</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>upgrade</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class UnExcuteFunctionTable implements IJdTable {
    private static final String TAG = "UnExcuteFunctionTable";
    public static final String TB_CLOUMN_CALL_BACK = "call_back";
    public static final String TB_CLOUMN_FUNCTION_ID = "function_id";
    public static final String TB_CLOUMN_HOST = "host";
    public static final String TB_CLOUMN_IF_NEED_LOADING_MODEL = "if_need_loading_model";
    public static final String TB_CLOUMN_IF_NOTIFY_USER = "if_notify_user";
    public static final String TB_CLOUMN_JSON_PARAMS = "function_json_params";
    public static final String TB_CLOUMN_MD5 = "md5";
    public static final String TB_UN_EXCUTE_FUCTION_TABLE = "un_excute_function_table";

    public static void deleteUnExcuteFunction(int index) {
        try {
            try {
                DBHelperUtil.getDatabase().delete(TB_UN_EXCUTE_FUCTION_TABLE, "_id = ?", new String[]{index + ""});
            } catch (Exception error11) {
                if (OKLog.E) {
                    OKLog.e(TAG, error11);
                }
            }
        } finally {
            DBHelperUtil.closeDatabase();
        }
    }

    public static void deleteUnExcuteFunctionWithFuctionMd5(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return;
        }
        try {
            try {
                DBHelperUtil.getDatabase().delete(TB_UN_EXCUTE_FUCTION_TABLE, "md5 = ?", new String[]{text2});
            } catch (Exception error11) {
                if (OKLog.E) {
                    OKLog.e(TAG, error11);
                }
            }
        } finally {
            DBHelperUtil.closeDatabase();
        }
    }

    public static ArrayList<UnExcuteFunction> getAllUnExcuteFuntionWithFuntionId(String text2) {
        ArrayList<UnExcuteFunction> arrayList = new ArrayList<>();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = DBHelperUtil.getDatabase().query(TB_UN_EXCUTE_FUCTION_TABLE, new String[]{"_id", TB_CLOUMN_FUNCTION_ID, TB_CLOUMN_IF_NOTIFY_USER, TB_CLOUMN_IF_NEED_LOADING_MODEL, TB_CLOUMN_JSON_PARAMS, TB_CLOUMN_CALL_BACK, "host", "md5"}, "md5 = ? ", new String[]{text2}, null, null, null);
                if (cursorQuery != null) {
                    while (cursorQuery.moveToNext()) {
                        arrayList.add(new UnExcuteFunction(cursorQuery.getInt(0), cursorQuery.getString(1), cursorQuery.getInt(2), cursorQuery.getInt(3), cursorQuery.getString(4), cursorQuery.getString(5), cursorQuery.getString(6), cursorQuery.getString(7)));
                    }
                }
            } catch (Exception error11) {
                if (OKLog.E) {
                    OKLog.e(TAG, error11);
                }
            }
            return arrayList;
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            DBHelperUtil.closeDatabase();
        }
    }

    public static ArrayList<UnExcuteFunction> getUnExcuteFunctionList() {
        ArrayList<UnExcuteFunction> arrayList = new ArrayList<>();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = DBHelperUtil.getDatabase().query(TB_UN_EXCUTE_FUCTION_TABLE, new String[]{"_id", TB_CLOUMN_FUNCTION_ID, TB_CLOUMN_IF_NOTIFY_USER, TB_CLOUMN_IF_NEED_LOADING_MODEL, TB_CLOUMN_JSON_PARAMS, TB_CLOUMN_CALL_BACK, "host", "md5"}, null, null, null, null, null);
                if (cursorQuery != null) {
                    while (cursorQuery.moveToNext()) {
                        arrayList.add(new UnExcuteFunction(cursorQuery.getInt(0), cursorQuery.getString(1), cursorQuery.getInt(2), cursorQuery.getInt(3), cursorQuery.getString(4), cursorQuery.getString(5), cursorQuery.getString(6), cursorQuery.getString(7)));
                    }
                }
            } catch (Exception error11) {
                if (OKLog.E) {
                    OKLog.e(TAG, error11);
                }
            }
            return arrayList;
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            DBHelperUtil.closeDatabase();
        }
    }

    public static void saveUnExcuteFunction(UnExcuteFunction unExcuteFunction) {
        if (unExcuteFunction == null) {
            return;
        }
        deleteUnExcuteFunctionWithFuctionMd5(unExcuteFunction.getMd5());
        try {
            try {
                SQLiteDatabase database = DBHelperUtil.getDatabase();
                ContentValues contentValues = new ContentValues();
                contentValues.put(TB_CLOUMN_CALL_BACK, unExcuteFunction.getCallBack());
                contentValues.put(TB_CLOUMN_FUNCTION_ID, unExcuteFunction.getFunctionId());
                contentValues.put(TB_CLOUMN_JSON_PARAMS, unExcuteFunction.getJsonParams());
                contentValues.put(TB_CLOUMN_IF_NEED_LOADING_MODEL, Boolean.valueOf(unExcuteFunction.isIfNeedLodingModel()));
                contentValues.put(TB_CLOUMN_IF_NOTIFY_USER, Boolean.valueOf(unExcuteFunction.isIfNeedNotifyUser()));
                contentValues.put("host", unExcuteFunction.getHost());
                contentValues.put("md5", unExcuteFunction.getMd5());
                database.insert(TB_UN_EXCUTE_FUCTION_TABLE, null, contentValues);
            } catch (Exception error11) {
                if (OKLog.E) {
                    OKLog.e(TAG, error11);
                }
            }
        } finally {
            DBHelperUtil.closeDatabase();
        }
    }

    @Override // com.jingdong.jdsdk.db.IJdTable
    public void create(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE un_excute_function_table('_id' INTEGER PRIMARY KEY  NOT NULL ,function_id TEXT,if_notify_user BOOLEAN,if_need_loading_model BOOLEAN,function_json_params TEXT,call_back TEXT,md5 TEXT,host TEXT) ");
    }

    @Override // com.jingdong.jdsdk.db.IJdTable
    public void upgrade(SQLiteDatabase sQLiteDatabase, int index, int index12) {
        sQLiteDatabase.execSQL("drop table if exists un_excute_function_table");
    }
}
