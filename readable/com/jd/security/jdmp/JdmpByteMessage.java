package com.jd.security.jdmp;



/**
 * 逆向注释：`com/jd/security/jdmp/g.java`
 *
 * <p>模块：逆向语义化模块。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
class JdmpByteMessage {

    /* JADX INFO: renamed from: JdmpMessageCallback, reason: collision with root package name */
    String field23364;

    /* JADX INFO: renamed from: JdmpAlertReporter, reason: collision with root package name */
    byte[] field23365;

    public JdmpByteMessage(String text, byte[] bytes) {
        this.field23364 = text;
        this.field23365 = bytes;
    }
}
