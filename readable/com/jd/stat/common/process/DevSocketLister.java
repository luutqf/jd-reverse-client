package com.jd.stat.common.process;

import java.io.File;

/**
 * /dev/socket 枚举器（原混淆类 {@code com.jd.stat.common.process.DevSocketLister}，33 行）。
 *
 * <p>列出设备 `/dev/socket` 下的套接字文件名（";" 分隔），用于检测：
 * <ul>
 *   <li>usap_pool / zygote 相关 socket（进程池特征）；</li>
 *   <li>magisk / 自定义守护进程的 socket（Root 线索）；</li>
 *   <li>模拟器/容器特有 socket。</li>
 * </ul>
 *
 * <p>结果示例：`"usap_pool_primary;zygote;property_service;..."`；目录不存在返回 ""。
 */
public class DevSocketLister {

    /** 枚举 socket 名（原方法 MapsScanner）。 */
    public static String listSockets() {
        File dir = new File("/dev/socket");
        if (!dir.exists()) {
            return "";
        }
        String[] names = dir.list();
        if (names == null || names.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < names.length; i++) {
            sb.append(names[i]);
            if (i < names.length - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }
}
