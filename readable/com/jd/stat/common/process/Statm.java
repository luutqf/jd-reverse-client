package com.jd.stat.common.process;

import android.os.Parcel;
import android.os.Parcelable;

/**
 * 逆向注释：`com/jd/stat/common/process/Statm.java`
 *
 * <p>模块：JD Stat 设备环境/工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`CREATOR`、`stringField7`。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>createFromParcel</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>newArray</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>writeToParcel</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class Statm extends ProcFile {
    public static final Parcelable.Creator<Statm> CREATOR = new MapsScanner();

    /* JADX INFO: renamed from: ProcessAppEnumerator, reason: collision with root package name */
    public final String[] stringField7;

    class MapsScanner implements Parcelable.Creator<Statm> {
        MapsScanner() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: MapsScanner, reason: merged with bridge method [inline-methods] */
        public Statm createFromParcel(Parcel parcel) {
            return new Statm(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: MapsScanner, reason: merged with bridge method [inline-methods] */
        public Statm[] newArray(int index) {
            return new Statm[index];
        }
    }

    private Statm(Parcel parcel) {
        super(parcel);
        this.stringField7 = parcel.createStringArray();
    }

    @Override // com.jd.stat.common.process.ProcFile, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int index) {
        super.writeToParcel(parcel, index);
        parcel.writeStringArray(this.stringField7);
    }

    /* synthetic */ Statm(Parcel parcel, MapsScanner aVar) {
        this(parcel);
    }
}
