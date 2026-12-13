package com.jingdong.jdsdk.network.db.entry;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.jingdong.jdsdk.db.IJdTable;
import com.jingdong.jdsdk.network.toolbox.FileService;
import com.jingdong.jdsdk.utils.DBHelperUtil;
import com.jingdong.jdsdk.utils.FormatUtils;
import com.jingdong.sdk.oklog.OKLog;
import java.util.ArrayList;
import java.util.Date;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/db/entry/CacheFileTable.java`
 *
 * <p>模块：JD SDK 网络层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`TABLE_NAME`、`TB_COLUMN_BUSINESS_ID`、`TB_COLUMN_CLEAN_TIME`、`TB_COLUMN_DIR_PATH`、`TB_COLUMN_DIR_SPACE`、`TB_COLUMN_FIRST_NAME`、`TB_COLUMN_LAST_NAME`。
 *
 * <h3>成员方法（9 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>clearCacheFiles</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>delete</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getListByClean</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>insertOrUpdate</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>isExpired</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>updateAllCacheTime</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>updateCacheTime</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>create</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>upgrade</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class CacheFileTable implements IJdTable {
    public static final String TABLE_NAME = "cache_file";
    private static final String TAG = "CacheFileTable";
    public static final String TB_COLUMN_BUSINESS_ID = "bussiness_id";
    public static final String TB_COLUMN_CLEAN_TIME = "clean_time";
    public static final String TB_COLUMN_DIR_PATH = "dir_path";
    public static final String TB_COLUMN_DIR_SPACE = "dir_space";
    public static final String TB_COLUMN_FIRST_NAME = "first_name";
    public static final String TB_COLUMN_LAST_NAME = "last_name";

    public static void clearCacheFiles() {
        FileService.Directory directory;
        ArrayList<CacheFile> listByClean = getListByClean();
        boolean zExternalMemoryAvailable = FileService.externalMemoryAvailable();
        for (int index = 0; index < listByClean.size(); index++) {
            CacheFile cacheFile = listByClean.get(index);
            if (cacheFile != null && (directory = cacheFile.getDirectory()) != null && (directory.getSpace() == 1 || (directory.getSpace() == 2 && zExternalMemoryAvailable))) {
                boolean zDelete = cacheFile.getFile().delete();
                if (OKLog.D) {
                    OKLog.d(TAG, "cacheFile.getName() -->> " + cacheFile.getName());
                }
                if (zDelete) {
                    delete(cacheFile);
                }
            }
        }
    }

    public static void delete(CacheFile cacheFile) {
        if (OKLog.D) {
            OKLog.d(TAG, "CacheFileTable delete() -->> ");
        }
        synchronized (DBHelperUtil.class) {
            try {
                try {
                    DBHelperUtil.getDatabase().delete(TABLE_NAME, "first_name = ? AND last_name = ?", new String[]{cacheFile.firstName, cacheFile.lastName});
                    if (OKLog.D) {
                        OKLog.d(TAG, "CacheFileTable delete() -->> ok");
                    }
                } catch (Exception error11) {
                    if (OKLog.E) {
                        OKLog.e(TAG, error11);
                    }
                }
                DBHelperUtil.closeDatabase();
            } catch (Throwable error2) {
                DBHelperUtil.closeDatabase();
                throw error2;
            }
        }
    }

    public static ArrayList<CacheFile> getListByClean() {
        if (OKLog.D) {
            OKLog.d(TAG, "CacheFileTable getListByClean() -->> ");
        }
        ArrayList<CacheFile> arrayList = new ArrayList<>();
        Cursor cursorQuery = null;
        try {
            cursorQuery = DBHelperUtil.getDatabase().query(TABLE_NAME, new String[]{TB_COLUMN_FIRST_NAME, TB_COLUMN_LAST_NAME, TB_COLUMN_CLEAN_TIME, TB_COLUMN_DIR_PATH, TB_COLUMN_DIR_SPACE}, "clean_time < ?", new String[]{FormatUtils.formatDate(new Date())}, null, null, null);
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                do {
                    CacheFile cacheFile = new CacheFile();
                    cacheFile.firstName = cursorQuery.getString(cursorQuery.getColumnIndex(TB_COLUMN_FIRST_NAME));
                    cacheFile.lastName = cursorQuery.getString(cursorQuery.getColumnIndex(TB_COLUMN_LAST_NAME));
                    cacheFile.setCleanTime(FormatUtils.parseDate(cursorQuery.getString(cursorQuery.getColumnIndex(TB_COLUMN_CLEAN_TIME))));
                    cacheFile.setDirectory(new FileService.Directory(cursorQuery.getString(cursorQuery.getColumnIndex(TB_COLUMN_DIR_PATH)), cursorQuery.getInt(cursorQuery.getColumnIndex(TB_COLUMN_DIR_SPACE))));
                    arrayList.add(cacheFile);
                } while (cursorQuery.moveToNext());
            }
            if (OKLog.D) {
                OKLog.d(TAG, "CacheFileTable getListByClean() -->> ok");
            }
        } catch (Exception error11) {
            if (OKLog.E) {
                OKLog.e(TAG, error11);
            }
        } finally {
            if (cursorQuery != null && !cursorQuery.isClosed()) {
                cursorQuery.close();
            }
            DBHelperUtil.closeDatabase();
        }
        return arrayList;
    }

    public static void insertOrUpdate(CacheFile cacheFile) {
        if (OKLog.D) {
            OKLog.d(TAG, "CacheFileTable insertOrUpdate() -->> ");
        }
        synchronized (DBHelperUtil.class) {
            Cursor cursor = null;
            try {
                try {
                    try {
                        SQLiteDatabase database = DBHelperUtil.getDatabase();
                        ContentValues contentValues = new ContentValues();
                        contentValues.put(TB_COLUMN_FIRST_NAME, cacheFile.firstName);
                        contentValues.put(TB_COLUMN_LAST_NAME, cacheFile.lastName);
                        contentValues.put(TB_COLUMN_BUSINESS_ID, Integer.valueOf(cacheFile.getBussinessId()));
                        FileService.Directory directory = cacheFile.getDirectory();
                        contentValues.put(TB_COLUMN_DIR_PATH, directory.getPath());
                        contentValues.put(TB_COLUMN_DIR_SPACE, Integer.valueOf(directory.getSpace()));
                        contentValues.put(TB_COLUMN_CLEAN_TIME, FormatUtils.formatDate(cacheFile.getCleanTime()));
                        if (OKLog.D) {
                            OKLog.d(TAG, "CacheFileTable insertOrUpdate() -->> getBussinessId ： " + cacheFile.getBussinessId());
                            OKLog.d(TAG, "CacheFileTable insertOrUpdate() -->> getFirstName ： " + cacheFile.firstName);
                            OKLog.d(TAG, "CacheFileTable insertOrUpdate() -->> getCleanTime ： " + FormatUtils.formatDate(cacheFile.getCleanTime()));
                        }
                        String[] strArr = {cacheFile.firstName, cacheFile.lastName};
                        Cursor cursorQuery = database.query(TABLE_NAME, null, "first_name = ? AND last_name = ?", strArr, null, null, null);
                        try {
                            if (OKLog.D && cursorQuery != null) {
                                OKLog.d(TAG, "CacheFileTable insertOrUpdate() -->> getCount ： " + cursorQuery.getCount());
                            }
                            if (cursorQuery == null || cursorQuery.getCount() <= 0) {
                                database.insert(TABLE_NAME, null, contentValues);
                            } else {
                                database.update(TABLE_NAME, contentValues, "first_name = ? AND last_name = ?", strArr);
                            }
                            if (OKLog.D) {
                                OKLog.d(TAG, "CacheFileTable insertOrUpdate() -->> ok");
                            }
                            if (cursorQuery != null && !cursorQuery.isClosed()) {
                                cursorQuery.close();
                            }
                        } catch (Exception error11) {
                            error5 = error11;
                            cursor = cursorQuery;
                            if (OKLog.E) {
                                OKLog.e(TAG, error5);
                            }
                            if (cursor != null && !cursor.isClosed()) {
                                cursor.close();
                            }
                        } catch (Throwable error2) {
                            error = error2;
                            cursor = cursorQuery;
                            if (cursor != null && !cursor.isClosed()) {
                                cursor.close();
                            }
                            DBHelperUtil.closeDatabase();
                            throw error;
                        }
                    } catch (Throwable error3) {
                        throw error3;
                    }
                } catch (Exception error12) {
                    error5 = error12;
                }
                DBHelperUtil.closeDatabase();
            } catch (Throwable error4) {
                error = error4;
            }
        }
    }

    public static boolean isExpired(CacheFile cacheFile) {
        if (OKLog.D) {
            OKLog.d(TAG, "CacheFileTable isExpired() -->> ");
        }
        boolean flag = true;
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase database = DBHelperUtil.getDatabase();
                if (OKLog.D) {
                    OKLog.d(TAG, "CacheFileTable isExpired() -->> getBussinessId : " + cacheFile.getBussinessId());
                }
                cursorQuery = database.query(TABLE_NAME, null, "first_name = ? AND last_name = ?", new String[]{cacheFile.firstName, cacheFile.lastName}, null, null, null);
                if (cursorQuery != null && cursorQuery.getCount() > 0 && cursorQuery.moveToFirst()) {
                    if (OKLog.D) {
                        OKLog.d(TAG, "CacheFileTable isExpired() in -->> getBussinessId : " + cacheFile.getBussinessId());
                        OKLog.d(TAG, "CacheFileTable isExpired() in -->> getFirstName : " + cacheFile.firstName);
                        OKLog.d(TAG, "CacheFileTable isExpired() in -->> getLastName : " + cacheFile.lastName);
                    }
                    long time = FormatUtils.parseDate(cursorQuery.getString(cursorQuery.getColumnIndex(TB_COLUMN_CLEAN_TIME))).getTime();
                    long time2 = new Date().getTime();
                    if (OKLog.D) {
                        OKLog.d(TAG, " isExpired -->> fileDateTime : " + time + " , nowDateTime : " + time2);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(" isExpired -->> fileDateTime > nowDateTime : ");
                        sb2.append(time > time2);
                        OKLog.d(TAG, sb2.toString());
                    }
                    if (time > time2) {
                        flag = false;
                    }
                }
            } catch (Exception error11) {
                if (OKLog.E) {
                    OKLog.e(TAG, error11);
                }
            }
            if (OKLog.D) {
                OKLog.d(TAG, "CacheFileTable isExpired() -->> " + flag);
            }
            return flag;
        } finally {
            if (cursorQuery != null && !cursorQuery.isClosed()) {
                cursorQuery.close();
            }
            DBHelperUtil.closeDatabase();
        }
    }

    public static void updateAllCacheTime(ArrayList<CacheFile> arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            return;
        }
        if (OKLog.D) {
            OKLog.d(TAG, " updateAllCacheTime -->> ");
        }
        int size = arrayList.size();
        for (int index = 0; index < size; index++) {
            updateCacheTime(arrayList.get(index));
        }
    }

    public static void updateCacheTime(CacheFile cacheFile) {
        if (OKLog.D) {
            OKLog.d(TAG, "CacheFileTable updateCacheTime() -->> ");
        }
        if (cacheFile == null) {
            return;
        }
        synchronized (DBHelperUtil.class) {
            Cursor cursorQuery = null;
            try {
                try {
                    try {
                        SQLiteDatabase database = DBHelperUtil.getDatabase();
                        String[] strArr = {cacheFile.getBussinessId() + ""};
                        cursorQuery = database.query(TABLE_NAME, null, "bussiness_id = ?  ", strArr, null, null, null);
                        ContentValues contentValues = new ContentValues();
                        contentValues.put(TB_COLUMN_CLEAN_TIME, FormatUtils.formatDate(cacheFile.getCleanTime()));
                        if (cursorQuery != null && cursorQuery.getCount() > 0) {
                            if (OKLog.D) {
                                OKLog.d(TAG, "CacheFileTable updateCacheTime() -->> in cacheFile.getBussinessId() : " + cacheFile.getBussinessId());
                                OKLog.d(TAG, "CacheFileTable updateCacheTime() -->> in cacheFile.getCleanTime() : " + FormatUtils.formatDate(cacheFile.getCleanTime()));
                            }
                            int iUpdate = database.update(TABLE_NAME, contentValues, "bussiness_id = ?  ", strArr);
                            if (OKLog.D) {
                                OKLog.d(TAG, "CacheFileTable updateCacheTime() -->> in update : " + iUpdate);
                            }
                        }
                        if (OKLog.D) {
                            OKLog.d(TAG, "CacheFileTable updateCacheTime() -->> ok");
                        }
                        if (cursorQuery != null && !cursorQuery.isClosed()) {
                            cursorQuery.close();
                        }
                    } catch (Exception error11) {
                        if (OKLog.E) {
                            OKLog.e(TAG, error11);
                        }
                        if (cursorQuery != null && !cursorQuery.isClosed()) {
                            cursorQuery.close();
                        }
                    }
                    DBHelperUtil.closeDatabase();
                } catch (Throwable error2) {
                    throw error2;
                }
            } catch (Throwable error3) {
                if (0 != 0 && !cursorQuery.isClosed()) {
                    cursorQuery.close();
                }
                DBHelperUtil.closeDatabase();
                throw error3;
            }
        }
    }

    @Override // com.jingdong.jdsdk.db.IJdTable
    public void create(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE cache_file('id' INTEGER PRIMARY KEY  NOT NULL ,first_name TEXT,last_name TEXT,clean_time DATETIME DEFAULT CURRENT_TIMESTAMP,dir_path TEXT,dir_space INTEGER,bussiness_id TEXT)");
        sQLiteDatabase.execSQL("CREATE INDEX clean_time_index ON cache_file(clean_time)");
        sQLiteDatabase.execSQL("CREATE INDEX name_index ON cache_file(first_name, last_name)");
    }

    @Override // com.jingdong.jdsdk.db.IJdTable
    public void upgrade(SQLiteDatabase sQLiteDatabase, int index, int index12) {
        sQLiteDatabase.execSQL("drop index if exists clean_time_index");
        sQLiteDatabase.execSQL("drop index if exists name_index");
        sQLiteDatabase.execSQL("drop table if exists cache_file");
    }
}
