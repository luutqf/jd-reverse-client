package com.jd.stat.common.process;

import android.os.Parcel;
import android.os.Parcelable;
import com.jd.lib.corecomponent.cartcheckout.utis.CartConst;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.common.web.managers.PerformanceManager;
import java.io.File;
import java.io.IOException;

/**
 * 运行中 Android App 进程模型（原混淆类 {@code com.jd.stat.common.process.LiveAppModel}）。
 *
 * <p>在 {@link LiveProcessModel} 基础上补充：
 * <ul>
 *   <li>{@link #foreground}：是否前台（cpuacct 不含 bg_non_interactive / stat CPU==0）；</li>
 *   <li>{@link #uid}：UID（cpuacct 路径 uid_xxx 解析，回退 status Uid）；</li>
 *   <li>{@link #getPackageName()}：包名（进程名分隔 ":" 前段）；</li>
 *   <li>校验：进程名必须是合法 Android 包名，否则抛 {@link NotAndroidAppProcessException}。</li>
 * </ul>
 *
 * <p>cpuacct 判定依赖 `/dev/cpuctl/tasks` 是否存在。
 *
 * <p>可读化说明：原字段 field24528/field24529/field24530、方法 MapsScanner/ProcessAppEnumerator/DevSocketLister/d 已语义化。
 */
public class LiveAppModel extends LiveProcessModel {

    /** 是否前台（原 field24529）。 */
    public boolean foreground;

    /** UID（原 field24530）。 */
    public int uid;

    /** 是否支持 cpuacct 判定（原 field24528）。 */
    private static final boolean CPUACCT_AVAILABLE = new File("/dev/cpuctl/tasks").exists();

    public static final Parcelable.Creator<LiveAppModel> CREATOR = new CreatorImpl();

    /** 非 Android App 进程异常（原内部类 NotAndroidAppProcessException）。 */
    public static final class NotAndroidAppProcessException extends Exception {
        public NotAndroidAppProcessException(int pid) {
            super(String.format("The process %d does not belong to any application",
                    Integer.valueOf(pid)));
        }
    }

    static class CreatorImpl implements Parcelable.Creator<LiveAppModel> {
        @Override
        public LiveAppModel createFromParcel(Parcel parcel) {
            return new LiveAppModel(parcel);
        }

        @Override
        public LiveAppModel[] newArray(int size) {
            return new LiveAppModel[size];
        }
    }

    public LiveAppModel() {
    }

    /** 包名（原方法 getPackageName()）。 */
    public String getPackageName() {
        return this.processName.split(TNConstants.COLON)[0];
    }

    @Override
    public String toString() {
        return this.uid + "###" + this.pid + "###" + this.processName + "###" + this.label;
    }

    @Override
    public void writeToParcel(Parcel parcel, int flags) {
        super.writeToParcel(parcel, flags);
        parcel.writeByte(this.foreground ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.uid);
    }

    public LiveAppModel(int pid) throws IOException, NotAndroidAppProcessException {
        boolean isForeground;
        int uidValue;
        super(pid);
        String name = this.processName;
        if (name == null || !name.contains(CartConst.CART_STRING_SPLIT_DOT)
                || this.processName.contains("/")
                || !this.processName.matches(
                "^([\\p{L}]{1}[\\p{L}\\p{N}_]*[\\.:])*[\\p{L}][\\p{L}\\p{N}_]*$")) {
            throw new NotAndroidAppProcessException(pid);
        }
        if (CPUACCT_AVAILABLE) {
            ProcessCgroup cgroup = MapsScanner();
            ControlGroup cpuacct = cgroup.b("cpuacct");
            ControlGroup cpu = cgroup.b(PerformanceManager.CUP);
            if (cpu == null || cpuacct == null || !cpuacct.path.contains("pid_")) {
                throw new NotAndroidAppProcessException(pid);
            }
            isForeground = !cpu.path.contains("bg_non_interactive");
            try {
                uidValue = Integer.parseInt(
                        cpuacct.path.split("/")[1].replace("uid_", ""));
            } catch (Exception unused) {
                uidValue = DevSocketLister().a();
            }
        } else {
            ProcessStat stat = ProcessAppEnumerator();
            ProcessStatus status = DevSocketLister();
            boolean onCpu0 = stat.b() == 0;
            uidValue = status.a();
            isForeground = onCpu0;
        }
        this.foreground = isForeground;
        this.uid = uidValue;
    }

    protected LiveAppModel(Parcel parcel) {
        super(parcel);
        this.foreground = parcel.readByte() != 0;
        this.uid = parcel.readInt();
    }
}
