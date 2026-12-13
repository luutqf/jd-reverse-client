package com.jd.security.jdguard.stat;

/**
 * EVA 阶段枚举（原混淆枚举 {@code ss.a}，20 行）。
 *
 * <p>JDG EVA 各阶段，上报时将 name() 作为 eventName：
 * <table border="1">
 *   <tr><th>枚举</th><th>code</th><th>含义</th></tr>
 *   <tr><td>init</td><td>0</td><td>SDK 初始化</td></tr>
 *   <tr><td>sign</td><td>1</td><td>签名（101 解密）</td></tr>
 *   <tr><td>eid</td><td>2</td><td>设备指纹 eid</td></tr>
 *   <tr><td>eva</td><td>3</td><td>EVA 主流程</td></tr>
 *   <tr><td>env</td><td>4</td><td>环境扫描</td></tr>
 * </table>
 */
public enum EvaStage {
    init(0),
    sign(1),
    eid(2),
    eva(3),
    env(4);

    private final int code;

    EvaStage(int code) {
        this.code = code;
    }

    /** 阶段码（原方法 getCode）。 */
    public int getCode() {
        return this.code;
    }
}
