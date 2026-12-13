package com.jd.stat.common.process;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import java.io.IOException;

/**
 * /proc/&lt;pid&gt;/status 解析（原混淆类 {@code com.jd.stat.common.process.Status}）。
 *
 * <p>按行解析 `Key:\tValue`：
 * <ul>
 *   <li>{@link #DevSocketLister(String)}：取任意 key 的值；</li>
 *   <li>{@link #MapsScanner()}：取 Uid 首个值；</li>
 *   <li>{@link #ProcessAppEnumerator(String)}：静态方法，读当前进程的 key。</li>
 * </ul>
 */
public final class ProcessStatus extends ProcFile {

    public static final Parcelable.Creator<ProcessStatus> CREATOR = new CreatorImpl();

    static class CreatorImpl implements Parcelable.Creator<ProcessStatus> {
        @Override
        public ProcessStatus createFromParcel(Parcel parcel) {
            return new ProcessStatus(parcel);
        }

        @Override
        public ProcessStatus[] newArray(int size) {
            return new ProcessStatus[size];
        }
    }

    private ProcessStatus(Parcel parcel) {
        super(parcel);
    }

    /** 读当前进程 status 的 key（原静态方法 ProcessAppEnumerator(String)）。 */
    public static String ProcessAppEnumerator(String key) {
        try {
            String value = MapsScanner(Process.myPid()).c(key);
            return value == null ? "" : value;
        } catch (IOException unused) {
            return "";
        }
    }

    /** 当前进程 Uid（原方法 MapsScanner()）。 */
    public int MapsScanner() {
        try {
            return Integer.parseInt(DevSocketLister("Uid").split("\\s+")[0]);
        } catch (Exception unused) {
            return -1;
        }
    }

    /** 按 key 取值（原方法 DevSocketLister(String)）。 */
    public String DevSocketLister(String key) {
        for (String line : this.content.split("\n")) {
            if (line.startsWith(key + ":")) {
                return line.split(key + ":")[1].trim();
            }
        }
        return null;
    }

    /** 读取指定进程 status（原方法 MapsScanner(int)）。 */
    public static ProcessStatus MapsScanner(int pid) throws IOException {
        return new ProcessStatus(String.format("/proc/%d/status", Integer.valueOf(pid)));
    }

    private ProcessStatus(String path) throws IOException {
        super(path);
    }
}
