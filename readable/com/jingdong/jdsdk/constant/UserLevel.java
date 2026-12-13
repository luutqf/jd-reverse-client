package com.jingdong.jdsdk.constant;

import android.text.TextUtils;
import com.jingdong.common.R;

/**
 * 逆向注释：`com/jingdong/jdsdk/constant/UserLevel.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`Coporate`、`Others`、`Register`、`VIP`、`Diamond`、`Gold`、`Silver`、`Bronze`。
 *
 * <h3>成员方法（7 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>getTypeById</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>valueOf</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>values</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getId</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getName</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getTumbleResId</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getTypeById</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class UserLevel {
    private static final /* synthetic */ UserLevel[] $VALUES;
    public static final UserLevel Coporate;
    public static final UserLevel Others;
    public static final UserLevel Register;
    public static final UserLevel VIP;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private int f40334id;
    private String name;
    private int tumbleResId;
    public static final UserLevel Diamond = new UserLevel("Diamond", 0, 0, "钻石会员", R.drawable.user_level_icon_4);
    public static final UserLevel Gold = new UserLevel("Gold", 1, 1, "金牌会员", R.drawable.user_level_icon_3);
    public static final UserLevel Silver = new UserLevel("Silver", 2, 2, "银牌会员", R.drawable.user_level_icon_2);
    public static final UserLevel Bronze = new UserLevel("Bronze", 3, 3, "铜牌会员", R.drawable.user_level_icon_1);

    private static /* synthetic */ UserLevel[] $values() {
        return new UserLevel[]{Diamond, Gold, Silver, Bronze, Register, Coporate, VIP, Others};
    }

    static {
        int index = R.drawable.user_level_icon_0;
        Register = new UserLevel("Register", 4, 4, "注册会员", index);
        Coporate = new UserLevel("Coporate", 5, 5, "企业会员", index);
        VIP = new UserLevel("VIP", 6, 6, "VIP会员", R.drawable.user_level_icon_vip);
        Others = new UserLevel("Others", 7, -1, "其他", index);
        $VALUES = $values();
    }

    private UserLevel(String text2, int index, int index12, String text22, int index13) {
        super(text2, index);
        this.f40334id = index12;
        this.name = text22;
        this.tumbleResId = index13;
    }

    private static UserLevel getTypeById(int index) {
        for (UserLevel userLevel : values()) {
            if (index == userLevel.getId()) {
                return userLevel;
            }
        }
        return Others;
    }

    public static UserLevel valueOf(String text2) {
        return (UserLevel) Enum.valueOf(UserLevel.class, text2);
    }

    public static UserLevel[] values() {
        return (UserLevel[]) $VALUES.clone();
    }

    public int getId() {
        return this.f40334id;
    }

    public String getName() {
        return this.name;
    }

    public int getTumbleResId() {
        return this.tumbleResId;
    }

    public static UserLevel getTypeById(String text2) {
        int index;
        if (TextUtils.isEmpty(text2)) {
            return Others;
        }
        try {
            index = Integer.parseInt(text2);
        } catch (NumberFormatException unused) {
            index = -1;
        }
        return getTypeById(index);
    }
}
