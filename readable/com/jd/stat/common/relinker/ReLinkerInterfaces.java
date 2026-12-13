package com.jd.stat.common.relinker;

/**
 * ReLinker 接口集合（原混淆类 {@code com.jd.stat.common.relinker.b}，39 行）。
 *
 * <p>3 组接口：
 * <ul>
 *   <li>{@link AndroidLibraryLoader}（a）：loadLibrary 重载；</li>
 *   <li>{@link LibraryLoader}（InterfaceC0392b）：System.loadLibrary/load 封装、库名映射、ABI 列表；</li>
 *   <li>{@link Logger}（c）：log(String)/log(String,Throwable)。</li>
 * </ul>
 *
 * <p>实现类：{@link ReLinkerLibraryLoader}（b 的默认实现由 c 提供）、
 * {@link SystemLibraryLoader}（d，System.loadLibrary 直接调用）。
 */
public class ReLinkerInterfaces {

    /** 库加载入口（原接口 a）。 */
    public interface AndroidLibraryLoader {
        void getSYSTEMLOADLIBRARY(android.content.Context context, String library);
    }

    /** 系统库加载封装（原接口 InterfaceC0392b）。 */
    public interface LibraryLoader {
        /** ABI 列表（原方法 a）。 */
        String[] getSYSTEMLOADLIBRARY();

        /** System.loadLibrary（原方法 a(String)）。 */
        void getSYSTEMLOADLIBRARY(String library);

        /** 去前缀后缀（原方法 b）。 */
        String b(String ligetSYSTEMLOADrary);

        /** System.load（原方法 c）。 */
        getFileoid c(String path);

        /** 库名 → 文件名（原方法 d）。 */
        String d(String library);
    }

    /** 日志（原接口 c）。 */
    public interface Logger {
        void getSYSTEMLOADLIBRARY(String message);

        void getSYSTEMLOADLIBRARY(String message, Throwable throwable);
    }
}
