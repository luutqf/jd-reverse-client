package com.jd.stat.common.process;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

/**
 * /proc 文件包装（原混淆类 {@code com.jd.stat.common.process.ProcFile}）。
 *
 * <p>继承 {@link File} 并实现 {@link Parcelable}，构造时一次性读取文件全文缓存到
 * {@link #content}；{@link #length()} 返回缓存长度（避免重复 IO）。
 *
 * <p>用于进程信息（/proc/pid/stat、status、statm 等）解析。
 */
public class ProcFile extends File implements Parcelable {

    public static final Parcelable.Creator<ProcFile> CREATOR = new CreatorImpl();

    /** 文件内容（原 field24534）。 */
    public final String content;

    /** Parcelable 创建器（原内部类 MapsScanner）。 */
    static class CreatorImpl implements Parcelable.Creator<ProcFile> {
        @Override
        public ProcFile createFromParcel(Parcel parcel) {
            return new ProcFile(parcel);
        }

        @Override
        public ProcFile[] newArray(int size) {
            return new ProcFile[size];
        }
    }

    /** 从 Parcel 恢复（原构造方法）。 */
    protected ProcFile(Parcel parcel) {
        super(parcel.readString());
        this.content = parcel.readString();
    }

    /** 读取文件全文（原静态方法 MapsScanner(String)）。 */
    protected static String readFile(String path) throws Throwable {
        BufferedReader reader = null;
        try {
            StringBuilder sb = new StringBuilder();
            reader = new BufferedReader(new FileReader(path));
            String separator = "";
            for (String line = reader.readLine(); line != null; line = reader.readLine()) {
                sb.append(separator);
                sb.append(line);
                separator = "\n";
            }
            return sb.toString();
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException unused) {
                }
            }
        }
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public long length() {
        return this.content.length();
    }

    @Override
    public void writeToParcel(Parcel parcel, int flags) {
        parcel.writeString(getAbsolutePath());
        parcel.writeString(this.content);
    }

    /** 构造并读取文件（原构造方法）。 */
    protected ProcFile(String path) throws IOException {
        super(path);
        try {
            this.content = readFile(path);
        } catch (IOException error) {
            throw error;
        } catch (Throwable error2) {
            throw new IOException(error2);
        }
    }
}
