package com.jd.stat.common.process;

import android.os.Parcel;
import android.os.Parcelable;

/**
 * 单个 cgroup 控制器（原混淆类 {@code com.jd.stat.common.process.ControlGroup}）。
 *
 * <p>/proc/&lt;pid&gt;/cgroup 每行格式：`id:subsystems:path`，
 * 例如 `0:cpu,cpuacct:/`。
 */
public class ControlGroup implements Parcelable {

    public static final Parcelable.Creator<ControlGroup> CREATOR = new CreatorImpl();

    /** 层级 ID（原 field24525）。 */
    public final int id;

    /** 子系统列表（逗号分隔）（原 field24526）。 */
    public final String subsystems;

    /** 控制组路径（原 field24527）。 */
    public final String path;

    static class CreatorImpl implements Parcelable.Creator<ControlGroup> {
        @Override
        public ControlGroup createFromParcel(Parcel parcel) {
            return new ControlGroup(parcel);
        }

        @Override
        public ControlGroup[] newArray(int size) {
            return new ControlGroup[size];
        }
    }

    protected ControlGroup(Parcel parcel) {
        this.id = parcel.readInt();
        this.subsystems = parcel.readString();
        this.path = parcel.readString();
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public String toString() {
        return String.format("%d:%s:%s", Integer.valueOf(this.id), this.subsystems, this.path);
    }

    @Override
    public void writeToParcel(Parcel parcel, int flags) {
        parcel.writeInt(this.id);
        parcel.writeString(this.subsystems);
        parcel.writeString(this.path);
    }

    protected ControlGroup(String line) throws IndexOutOfBoundsException, NumberFormatException {
        String[] parts = line.split(":");
        this.id = Integer.parseInt(parts[0]);
        this.subsystems = parts[1];
        this.path = parts[2];
    }
}
