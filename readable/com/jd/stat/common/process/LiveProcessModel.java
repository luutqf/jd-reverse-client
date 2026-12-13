package com.jd.stat.common.process;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.io.IOException;

/**
 * 运行中进程模型（原混淆类 {@code com.jd.stat.common.process.LiveProcessModel}）。
 *
 * <p>字段：
 * <ul>
 *   <li>{@link #processName}：进程名（/proc/pid/cmdline，回退到 stat 的 name）；</li>
 *   <li>{@link #label}：App label（子类填充）；</li>
 *   <li>{@link #pid}：进程 ID。</li>
 * </ul>
 *
 * <p>可读化说明：原字段 field24531/field24532/field24533、方法 MapsScanner/ProcessAppEnumerator/DevSocketLister 已语义化。
 */
public class LiveProcessModel implements Parcelable {

    public static final Parcelable.Creator<LiveProcessModel> CREATOR = new CreatorImpl();

    /** 进程名（原 field24531）。 */
    public String processName;

    /** App label（原 field24532）。 */
    public String label;

    /** 进程 ID（原 field24533）。 */
    public int pid;

    static class CreatorImpl implements Parcelable.Creator<LiveProcessModel> {
        @Override
        public LiveProcessModel createFromParcel(Parcel parcel) {
            return new LiveProcessModel(parcel);
        }

        @Override
        public LiveProcessModel[] newArray(int size) {
            return new LiveProcessModel[size];
        }
    }

    public LiveProcessModel() {
    }

    /** 进程 cgroup（原方法 MapsScanner()）。 */
    public ProcessCgroup MapsScanner() throws IOException {
        return ProcessCgroup.a(this.pid);
    }

    /** 进程 stat（原方法 ProcessAppEnumerator()）。 */
    public ProcessStat ProcessAppEnumerator() throws IOException {
        return ProcessStat.a(this.pid);
    }

    /** 进程 status（原方法 DevSocketLister()）。 */
    public ProcessStatus DevSocketLister() throws IOException {
        return ProcessStatus.a(this.pid);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel parcel, int flags) {
        parcel.writeString(this.processName);
        parcel.writeInt(this.pid);
    }

    public LiveProcessModel(int pid) throws IOException {
        this.pid = pid;
        this.processName = readProcessName(pid);
    }

    /** 读进程名（cmdline 优先，回退 stat）（原静态方法 MapsScanner(int)）。 */
    static String readProcessName(int pid) throws IOException {
        String name;
        try {
            name = ProcFile.readFile(String.format("/proc/%d/cmdline",
                    Integer.valueOf(pid))).trim();
        } catch (IOException unused) {
            name = null;
        }
        return TextUtils.isEmpty(name) ? ProcessStat.a(pid).a() : name;
    }

    protected LiveProcessModel(Parcel parcel) {
        this.processName = parcel.readString();
        this.pid = parcel.readInt();
    }
}
