package com.jd.stat.common.process;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.IOException;

/**
 * /proc/&lt;pid&gt;/stat 解析（原混淆类 {@code com.jd.stat.common.process.Stat}）。
 *
 * <p>按空白分割字段：
 * <ul>
 *   <li>fields[1]：进程名（去括号）→ {@link #MapsScanner()}；</li>
 *   <li>fields[40]：最近运行 CPU 核 → {@link #ProcessAppEnumerator()}。</li>
 * </ul>
 */
public final class ProcessStat extends ProcFile {

    public static final Parcelable.Creator<ProcessStat> CREATOR = new CreatorImpl();

    /** stat 字段（原 stringField6）。 */
    private final String[] fields;

    /** Parcelable 创建器（原内部类 MapsScanner）。 */
    static class CreatorImpl implements Parcelable.Creator<ProcessStat> {
        @Override
        public ProcessStat createFromParcel(Parcel parcel) {
            return new ProcessStat(parcel);
        }

        @Override
        public ProcessStat[] newArray(int size) {
            return new ProcessStat[size];
        }
    }

    private ProcessStat(Parcel parcel) {
        super(parcel);
        this.fields = parcel.createStringArray();
    }

    /** 读取指定进程 stat（原方法 MapsScanner(int)）。 */
    public static ProcessStat MapsScanner(int pid) throws IOException {
        return new ProcessStat(String.format("/proc/%d/stat", Integer.valueOf(pid)));
    }

    /** 最近运行 CPU 核（原方法 ProcessAppEnumerator()）。 */
    public int ProcessAppEnumerator() {
        return Integer.parseInt(this.fields[40]);
    }

    @Override
    public void writeToParcel(Parcel parcel, int flags) {
        super.writeToParcel(parcel, flags);
        parcel.writeStringArray(this.fields);
    }

    /** 进程名（原方法 MapsScanner()）。 */
    public String MapsScanner() {
        return this.fields[1].replace("(", "").replace(")", "");
    }

    private ProcessStat(String path) throws IOException {
        super(path);
        this.fields = this.content.split("\\s+");
    }
}
