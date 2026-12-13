package com.jd.stat.common.process;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import com.jd.taronative.utils.TNConstants;
import com.taro.core.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.io.IOException;

/**
 * 逆向注释：`com/jd/stat/common/process/Status.java`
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
 * <tr><td>3</td><td>public</td><td><code>ProcessAppEnumerator</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>MapsScanner</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>DevSocketLister</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>MapsScanner</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class Status extends ProcFile {
    public static final Parcelable.Creator<Status> CREATOR = new MapsScanner();

    class MapsScanner implements Parcelable.Creator<Status> {
        MapsScanner() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: MapsScanner, reason: merged with bridge method [inline-methods] */
        public Status createFromParcel(Parcel parcel) {
            return new Status(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: MapsScanner, reason: merged with bridge method [inline-methods] */
        public Status[] newArray(int index) {
            return new Status[index];
        }
    }

    private Status(Parcel parcel) {
        super(parcel);
    }

    public static String ProcessAppEnumerator(String text) {
        try {
            String strC = MapsScanner(Process.myPid()).c(text);
            return strC == null ? "" : strC;
        } catch (IOException unused) {
            return "";
        }
    }

    public int MapsScanner() {
        try {
            return Integer.parseInt(DevSocketLister("Uid").split("\\s+")[0]);
        } catch (Exception unused) {
            return -1;
        }
    }

    public String DevSocketLister(String text) {
        for (String text2 : this.field24534.split(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE)) {
            if (text2.startsWith(text + TNConstants.COLON)) {
                return text2.split(text + TNConstants.COLON)[1].trim();
            }
        }
        return null;
    }

    /* synthetic */ Status(Parcel parcel, MapsScanner aVar) {
        this(parcel);
    }

    public static Status MapsScanner(int index) throws IOException {
        return new Status(String.format("/proc/%d/status", Integer.valueOf(index)));
    }

    private Status(String text) throws IOException {
        super(text);
    }
}
