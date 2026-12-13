package com.jingdong.jdsdk.network.db.entry;

import android.text.TextUtils;
import com.jd.lib.corecomponent.cartcheckout.utis.CartConst;
import com.jingdong.jdsdk.network.toolbox.FileService;
import com.jingdong.sdk.oklog.OKLog;
import java.io.File;
import java.util.Date;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/db/entry/CacheFile.java`
 *
 * <p>模块：JD SDK 网络层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`firstName`、`lastName`。
 *
 * <h3>成员方法（10 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getBussinessId</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getCleanTime</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getDirectory</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getFile</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getName</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>setBussinessId</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>setCleanTime</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>setDirectory</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>setFile</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>setName</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class CacheFile {
    private Integer bussinessId;
    private Date cleanTime;
    private FileService.Directory directory;
    private File file;
    public String firstName;
    public String lastName;
    private String name;

    public CacheFile() {
    }

    public int getBussinessId() {
        Integer num = this.bussinessId;
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public Date getCleanTime() {
        return this.cleanTime;
    }

    public FileService.Directory getDirectory() {
        return this.directory;
    }

    public File getFile() {
        if (this.file == null && getDirectory() != null) {
            this.file = new File(getDirectory().getDir(), getName());
        }
        return this.file;
    }

    public String getName() {
        if (this.name == null) {
            this.name = this.firstName + CartConst.CART_STRING_SPLIT_DOT + this.lastName;
        }
        return this.name;
    }

    public void setBussinessId(Integer num) {
        this.bussinessId = num;
    }

    public void setCleanTime(Date date) {
        this.cleanTime = date;
    }

    public void setDirectory(FileService.Directory directory) {
        this.directory = directory;
    }

    public void setFile(File file) {
        setName(file.getName());
        this.file = file;
    }

    public void setName(String text2) {
        String strSubstring;
        this.name = text2;
        if (TextUtils.isEmpty(text2)) {
            strSubstring = "";
            this.firstName = "";
        } else {
            int iLastIndexOf = text2.lastIndexOf(CartConst.CART_STRING_SPLIT_DOT);
            this.firstName = text2.substring(0, iLastIndexOf);
            strSubstring = text2.substring(iLastIndexOf + 1);
        }
        this.lastName = strSubstring;
    }

    public CacheFile(File file) {
        setFile(file);
    }

    public CacheFile(String text2, long value) {
        setName(text2);
        this.cleanTime = new Date(new Date().getTime() + value);
        if (OKLog.D) {
            OKLog.d("CacheFileTable", " -->> cacheTime : " + value);
            OKLog.d("CacheFileTable", " -->> cleanTime : " + this.cleanTime.getTime());
        }
    }
}
