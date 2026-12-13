package com.jingdong.jdsdk.network.dependency;

import java.util.List;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/dependency/IDictionaryProvider.java`
 *
 * <p>模块：JD SDK 网络层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`availableDictionary`、`bytes`、`f40378id`、`priority`、`rawHash`。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface IDictionaryProvider {

    public static final class DictionarySnapshot {
        public final String availableDictionary;
        public final byte[] bytes;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        public final String f40378id;
        public final int priority;
        public final byte[] rawHash;

        public DictionarySnapshot(String text, String text2, byte[] bytes3, byte[] bytes2) {
            this(text, text2, bytes3, bytes2, 0);
        }

        public DictionarySnapshot(String text, String text2, byte[] bytes3, byte[] bytes2, int index) {
            this.f40378id = text;
            this.availableDictionary = text2;
            this.rawHash = bytes3;
            this.bytes = bytes2;
            this.priority = index;
        }
    }

    DictionarySnapshot acquire(String text);

    boolean isReady(String text);

    void onUsableMicroApps(String text, List<String> list);
}
