package com.jd.security.jdguard.module;

import qs.g;

/**
 * UUID 提供者的 DI 包装（原混淆类 {@code ks.c}）。
 *
 * <p>通过 JDG 内部 DI 容器 {@code b.t().i(ls.d.class)} 取到
 * {@link ls.UuidProvider}，再委托 getUUID()/getUUID01()。
 *
 * <p>调用链：`ts.b`（uuidProvider）→ 本类 → `ls.d`（UuidProvider）。

 * <p><b>版本说明</b>：本文件为第 21 号早期语义化版本（原类 ks.c），
 * 最新/完整版见 {@code readable/ks/UuidProviderAdapter.java}（#287）。
 */
public class DiUuidProvider implements g {

    /** 返回 UUID（原方法 getUUID()）。 */
    @Override
    public String getUUID() {
        return ((ls.d) b.t().i(ls.d.class)).a();
    }

    /** 返回 UUID 类型 0/1（原方法 getUUID01()）。 */
    @Override
    public int getUUID01() {
        return ((ls.d) b.t().i(ls.d.class)).b();
    }
}
