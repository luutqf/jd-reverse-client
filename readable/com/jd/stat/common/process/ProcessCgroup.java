package com.jd.stat.common.process;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.IOException;
import java.util.ArrayList;

/**
 * /proc/&lt;pid&gt;/cgroup 解析（原混淆类 {@code com.jd.stat.common.process.Cgroup}）。
 *
 * <p>每行解析为 {@link ControlGroup}；
 * {@link #ProcessAppEnumerator(String)} 可按子系统名（如 "cpu"）查找对应控制组。
 */
public final class ProcessCgroup extends ProcFile {

    public static final Parcelable.Creator<ProcessCgroup> CREATOR = new CreatorImpl();

    /** 控制组列表（原 arrayListField）。 */
    public final ArrayList<ControlGroup> groups;

    static class CreatorImpl implements Parcelable.Creator<ProcessCgroup> {
        @Override
        public ProcessCgroup createFromParcel(Parcel parcel) {
            return new ProcessCgroup(parcel);
        }

        @Override
        public ProcessCgroup[] newArray(int size) {
            return new ProcessCgroup[size];
        }
    }

    private ProcessCgroup(Parcel parcel) {
        super(parcel);
        this.groups = parcel.createTypedArrayList(ControlGroup.CREATOR);
    }

    /** 读取指定进程 cgroup（原方法 MapsScanner(int)）。 */
    public static ProcessCgroup MapsScanner(int pid) throws IOException {
        return new ProcessCgroup(String.format("/proc/%d/cgroup", Integer.valueOf(pid)));
    }

    /** 按子系统查找（原方法 ProcessAppEnumerator(String)）。 */
    public ControlGroup ProcessAppEnumerator(String subsystem) {
        for (ControlGroup group : this.groups) {
            for (String name : group.subsystems.split(",")) {
                if (name.equals(subsystem)) {
                    return group;
                }
            }
        }
        return null;
    }

    @Override
    public void writeToParcel(Parcel parcel, int flags) {
        super.writeToParcel(parcel, flags);
        parcel.writeTypedList(this.groups);
    }

    private ProcessCgroup(String path) throws IOException {
        super(path);
        String[] lines = this.content.split("\n");
        this.groups = new ArrayList<>();
        for (String line : lines) {
            try {
                this.groups.add(new ControlGroup(line));
            } catch (Exception unused) {
            }
        }
    }
}
