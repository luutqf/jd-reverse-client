package com.jd.stat.common.process;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.IOException;

/**
 * /proc/&lt;pid&gt;/statm 解析（原混淆类 {@code com.jd.stat.common.process.Statm}）。
 *
 * <p>字段（单位：页）：size / resident / shared / text / lib / data / dt。
 */
public final class ProcessStatm extends ProcFile {

    public static final Parcelable.Creator<ProcessStatm> CREATOR = new CreatorImpl();

    /** statm 字段（原 stringField7）。 */
    public final String[] fields;

    static class CreatorImpl implements Parcelable.Creator<ProcessStatm> {
        @Override
        public ProcessStatm createFromParcel(Parcel parcel) {
            return new ProcessStatm(parcel);
        }

        @Override
        public ProcessStatm[] newArray(int size) {
            return new ProcessStatm[size];
        }
    }

    private ProcessStatm(Parcel parcel) {
        super(parcel);
        this.fields = parcel.createStringArray();
    }

    @Override
    public void writeToParcel(Parcel parcel, int flags) {
        super.writeToParcel(parcel, flags);
        parcel.writeStringArray(this.fields);
    }

    /** 读取指定进程 statm（原构造方法）。 */
    public static ProcessStatm MapsScanner(int pid) throws IOException {
        return new ProcessStatm(String.format("/proc/%d/statm", Integer.valueOf(pid)));
    }

    private ProcessStatm(String path) throws IOException {
        super(path);
        this.fields = this.content.split("\\s+");
    }
}
