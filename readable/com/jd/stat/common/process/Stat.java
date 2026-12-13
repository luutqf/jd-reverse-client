package com.jd.stat.common.process;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.IOException;

/**
 * 逆向注释：`com/jd/stat/common/process/Stat.java`
 *
 * <p>模块：JD Stat 设备环境/工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`CREATOR`。
 *
 * <h3>成员方法（6 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>createFromParcel</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>newArray</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>MapsScanner</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>ProcessAppEnumerator</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>writeToParcel</code></td><td>2</td></tr>
 * <tr><td>6</td><td>public</td><td><code>MapsScanner</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class Stat extends ProcFile {
    public static final Parcelable.Creator<Stat> CREATOR = new MapsScanner();

    /* JADX INFO: renamed from: ProcessAppEnumerator, reason: collision with root package name */
    private final String[] stringField6;

    class MapsScanner implements Parcelable.Creator<Stat> {
        MapsScanner() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: MapsScanner, reason: merged with bridge method [inline-methods] */
        public Stat createFromParcel(Parcel parcel) {
            return new Stat(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: MapsScanner, reason: merged with bridge method [inline-methods] */
        public Stat[] newArray(int index) {
            return new Stat[index];
        }
    }

    private Stat(Parcel parcel) {
        super(parcel);
        this.stringField6 = parcel.createStringArray();
    }

    public static Stat MapsScanner(int index) throws IOException {
        return new Stat(String.format("/proc/%d/stat", Integer.valueOf(index)));
    }

    public int ProcessAppEnumerator() {
        return Integer.parseInt(this.stringField6[40]);
    }

    @Override // com.jd.stat.common.process.ProcFile, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int index) {
        super.writeToParcel(parcel, index);
        parcel.writeStringArray(this.stringField6);
    }

    /* synthetic */ Stat(Parcel parcel, MapsScanner aVar) {
        this(parcel);
    }

    public String MapsScanner() {
        return this.stringField6[1].replace("(", "").replace(")", "");
    }

    private Stat(String text) throws IOException {
        super(text);
        this.stringField6 = this.field24534.split("\\s+");
    }
}
