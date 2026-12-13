package com.jd.stat.common.process;

import android.os.Parcel;
import android.os.Parcelable;
import com.taro.core.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.io.IOException;
import java.util.ArrayList;

/**
 * 逆向注释：`com/jd/stat/common/process/Cgroup.java`
 *
 * <p>模块：JD Stat 设备环境/工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`CREATOR`、`arrayListField`。
 *
 * <h3>成员方法（5 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>createFromParcel</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>newArray</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>MapsScanner</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>ProcessAppEnumerator</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>writeToParcel</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class Cgroup extends ProcFile {
    public static final Parcelable.Creator<Cgroup> CREATOR = new MapsScanner();

    /* JADX INFO: renamed from: ProcessAppEnumerator, reason: collision with root package name */
    public final ArrayList<ControlGroup> arrayListField;

    class MapsScanner implements Parcelable.Creator<Cgroup> {
        MapsScanner() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: MapsScanner, reason: merged with bridge method [inline-methods] */
        public Cgroup createFromParcel(Parcel parcel) {
            return new Cgroup(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: MapsScanner, reason: merged with bridge method [inline-methods] */
        public Cgroup[] newArray(int index) {
            return new Cgroup[index];
        }
    }

    private Cgroup(Parcel parcel) {
        super(parcel);
        this.arrayListField = parcel.createTypedArrayList(ControlGroup.CREATOR);
    }

    public static Cgroup MapsScanner(int index) throws IOException {
        return new Cgroup(String.format("/proc/%d/cgroup", Integer.valueOf(index)));
    }

    public ControlGroup ProcessAppEnumerator(String text) {
        for (ControlGroup controlGroup : this.arrayListField) {
            for (String text2 : controlGroup.field24526.split(",")) {
                if (text2.equals(text)) {
                    return controlGroup;
                }
            }
        }
        return null;
    }

    @Override // com.jd.stat.common.process.ProcFile, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int index) {
        super.writeToParcel(parcel, index);
        parcel.writeTypedList(this.arrayListField);
    }

    /* synthetic */ Cgroup(Parcel parcel, MapsScanner aVar) {
        this(parcel);
    }

    private Cgroup(String text) throws IOException {
        super(text);
        String[] strArrSplit = this.field24534.split(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        this.arrayListField = new ArrayList<>();
        for (String text2 : strArrSplit) {
            try {
                this.arrayListField.add(new ControlGroup(text2));
            } catch (Exception unused) {
            }
        }
    }
}
