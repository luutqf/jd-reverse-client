package com.jd.stat.common.relinker;

/**
 * 缺失库异常（原混淆类 {@code com.jd.stat.common.relinker.MissingLibraryException}，8 行）。
 *
 * <p>ReLinker 在 APK 中找不到目标 .so 时抛出（继承 RuntimeException）。
 */
public class MissingLibraryException extends RuntimeException {

    public MissingLibraryException(String library, String[] abis) {
        super("Could not find '" + library + "'. Looked for: "
                + java.util.Arrays.toString(abis));
    }
}
