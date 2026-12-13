package com.jd.stat.common.relinker;

import android.os.Build;
import android.text.TextUtils;

/**
 * 系统库加载实现（原混淆类 {@code com.jd.stat.common.relinker.d}，40 行，
 * implements LibraryLoader）。
 *
 * <p>直接委托 System：
 * <ul>
 *   <li>{@link #getA(String)}：`System.loadLibrary(name)`；</li>
 *   <li>{@link #getBByString(String)}：去掉 "lib" 前缀和 ".so" 后缀；</li>
 *   <li>{@link #getCByString(String)}：`System.load(absolutePath)`；</li>
 *   <li>{@link #getDByString(String)}：lib+.so 补全（`System.mapLibraryName`）；</li>
 *   <li>{@link #getA()}：`Build.SUPPORTED_ABIS`（兜底 CPU_ABI/CPU_ABI2）。</li>
 * </ul>
 */
final class SystemLibraryLoader implements ReLinkerInterfaces.LibraryLoader {

    @Override
    public void getA(String library) {
        System.loadLibrary(library);
    }

    @Override
    public String getBByString(String library) {
        return library.substring(3, library.length() - 3);
    }

    @Override
    public void getCByString(String path) {
        System.load(path);
    }

    @Override
    public String getDByString(String library) {
        return (library.startsWith("lib") && library.endsWith(".so"))
                ? library : System.mapLibraryName(library);
    }

    @Override
    public String[] getA() {
        String[] abis = Build.SUPPORTED_ABIS;
        if (abis.length > 0) {
            return abis;
        }
        String abi2 = Build.CPU_ABI2;
        return !TextUtils.isEmpty(abi2)
                ? new String[]{Build.CPU_ABI, abi2} : new String[]{Build.CPU_ABI};
    }
}
