package com.jd.security.jdguard.scene;

import com.jd.security.jdguard.core.Bridge;
import com.jingdong.sdk.baseinfo.BaseInfo;
import java.util.List;
import java.util.Map;

/**
 * JDG 设备信息分发器（原混淆类 {@code us.b}，286 行，implements {@link qs.JdgDeviceInfoBridge}）。
 *
 * <p>qs.a 的默认实现：所有方法标注 {@code @Bridge.JDG}，内部转发：
 * <pre>
 * dispatchCommand(cmd, args...) → Bridge.entry(102, [cmd, args...])
 * </pre>
 *
 * <h3>命令码表（cmd → JdgDeviceInfoBridge 方法）</h3>
 * <table border="1">
 *   <tr><th>cmd</th><th>方法</th><th>返回</th><th>说明</th></tr>
 *   <tr><td>"0"</td><td>deviceInfo0()</td><td>int</td><td>设备信息 0（<0 归 0）</td></tr>
 *   <tr><td>"1"</td><td>deviceInfo1(str)</td><td>String</td><td>设备信息 1（包名/路径）</td></tr>
 *   <tr><td>"2"</td><td>deviceInfo2()</td><td>String</td><td>设备信息 2</td></tr>
 *   <tr><td>"3"</td><td>getSdkVersion()</td><td>String</td><td>SDK 版本</td></tr>
 *   <tr><td>"4"</td><td>deviceInfo4()</td><td>String</td><td>设备信息 4</td></tr>
 *   <tr><td>"5"</td><td>deviceInfo5()</td><td>String</td><td>设备信息 5</td></tr>
 *   <tr><td>"6"</td><td>deviceInfo6(int)</td><td>String</td><td>设备信息 6</td></tr>
 *   <tr><td>"7"</td><td>deviceInfo7(int)</td><td>String</td><td>设备信息 7</td></tr>
 *   <tr><td>"8"</td><td>deviceInfo8()</td><td>String</td><td>设备信息 8</td></tr>
 *   <tr><td>"9"</td><td>deviceInfo9(byte[],str)</td><td>String</td><td>设备信息 9</td></tr>
 *   <tr><td>"10"</td><td>deviceInfo10()</td><td>String</td><td>设备信息 10</td></tr>
 *   <tr><td>"11"</td><td>deviceInfo11()</td><td>String</td><td>设备信息 11</td></tr>
 *   <tr><td>"12"</td><td>deviceInfo12(str)</td><td>String</td><td>设备信息 12</td></tr>
 *   <tr><td>"13"</td><td>deviceInfo13(str)</td><td>String</td><td>设备信息 13</td></tr>
 *   <tr><td>"14"</td><td>deviceInfo14(str,int)</td><td>String</td><td>设备信息 14</td></tr>
 *   <tr><td>"15"</td><td>deviceInfo15(str)</td><td>String</td><td>设备信息 15</td></tr>
 *   <tr><td>"16"</td><td>deviceInfo16(str)</td><td>String</td><td>设备信息 16</td></tr>
 *   <tr><td>"17"</td><td>deviceInfo17(str)</td><td>String</td><td>设备信息 17</td></tr>
 *   <tr><td>"18"</td><td>deviceInfo18(str)</td><td>int</td><td>设备信息 18</td></tr>
 *   <tr><td>"19"</td><td>deviceInfo19(str)</td><td>String</td><td>设备信息 19</td></tr>
 *   <tr><td>"20"</td><td>deviceInfo20(str)</td><td>int</td><td>设备信息 20</td></tr>
 *   <tr><td>"21"</td><td>deviceInfo21(String[])</td><td>String</td><td>设备信息 21</td></tr>
 *   <tr><td>"22"</td><td>deviceInfo22()</td><td>String</td><td>设备信息 22</td></tr>
 *   <tr><td>"23"</td><td>deviceInfo23()</td><td>String</td><td>设备信息 23</td></tr>
 *   <tr><td>"24"</td><td>deviceInfo24(int,String[])</td><td>String</td><td>设备信息 24</td></tr>
 *   <tr><td>"25"</td><td>deviceInfo25(int)</td><td>void</td><td>设备信息 25</td></tr>
 *   <tr><td>"27"</td><td>deviceInfo27()</td><td>String</td><td>设备信息 27</td></tr>
 *   <tr><td>"28"</td><td>collectSensorFrequencies(Map)</td><td>Map&lt;String,Long&gt;</td><td>传感器/频率</td></tr>
 *   <tr><td>"29"</td><td>collectMultiValueInfo(Map)</td><td>Map&lt;String,String&gt;</td><td>多值信息</td></tr>
 *   <tr><td>"30"</td><td>deviceInfo30(str)</td><td>String</td><td>设备信息 30</td></tr>
 *   <tr><td>其他</td><td>deviceInfo36()/w()</td><td>String</td><td>设备信息 26/31（保留）</td></tr>
 * </table>
 *
 * <h3>实测语义（NATIVE §10.73，Farm 实例真实返回）</h3>
 * <table border="1">
 *   <tr><th>cmd</th><th>实测返回</th><th>语义</th></tr>
 *   <tr><td>"5"</td><td>`/dev/qemu_pipe`</td><td>模拟器管道检测（mask 后返回空）</td></tr>
 *   <tr><td>"10"</td><td>`[bootreceiver.enable]: [1];...`</td><td>系统属性白名单 dump</td></tr>
 *   <tr><td>"12"</td><td>`6fda9000-... r-xp ... /apex/...`</td><td>/proc/self/maps 扫描（Frida 检测）</td></tr>
 *   <tr><td>"13"</td><td>`com.jingdong.app.mall`</td><td>包名</td></tr>
 *   <tr><td>"14"</td><td>`lockagent.jar;...`</td><td>系统 jar 列表</td></tr>
 *   <tr><td>"15"</td><td>`(addr)`</td><td>内存地址/符号定位</td></tr>
 *   <tr><td>"16"</td><td>`processor : 0 ...`</td><td>/proc/cpuinfo</td></tr>
 *   <tr><td>"17"</td><td>`/data/user/0/com.jingdong.app.mall/files`</td><td>应用数据目录</td></tr>
 *   <tr><td>"20"</td><td>`com.googlecode.pythonforandroid → 0`</td><td>自动化框架安装检测</td></tr>
 *   <tr><td>"22"</td><td>`Linux localhost 5.10.110-android12-9-...`</td><td>uname</td></tr>
 *   <tr><td>"28"/"29"</td><td>`{libc.so=1077952576}` / `{libc.so=/8ME0f...==}`</td><td>libc 基址/哈希</td></tr>
 *   <tr><td>"34"/"35"</td><td>/proc/mounts 内容（base64）/ 路径探测</td><td>挂载信息扫描</td></tr>
 *   <tr><td>"36"</td><td>`6.1.1`</td><td>JMA SDK 版本</td></tr>
 *   <tr><td>"38"</td><td>`libjdg.so, open → -1`</td><td>libjdg 防篡改检测</td></tr>
 *   <tr><td>"39"</td><td>`/system/bin/linker64|addr|...`</td><td>linker/app_process 信息</td></tr>
 * </table>
 *
 * <p>完整命令表与风控屏蔽策略见 NATIVE §10.73/§10.74。
 *
 * <p>可读化说明：方法按命令码命名（deviceInfoN）；桥接细节见 {@link #dispatchCommand(Object...)}。
 */
public class JdgDeviceInfoDispatcher implements qs.JdgDeviceInfoBridge {

    /** 单例（原 field70965）。 */
    private static JdgDeviceInfoDispatcher instance;

    /** 命令分发（原方法 M）：Bridge.entry(102, args)。 */
    @Bridge.JDG
    private <T> T dispatchCommand(Object... args) {
        Object[] result = Bridge.entry(102, args);
        if (result == null) {
            return null;
        }
        return (T) result[0];
    }

    /** 单例（原方法 N）。 */
    @Bridge.JDG
    public static JdgDeviceInfoDispatcher getInstance() {
        if (instance == null) {
            synchronized (JdgDeviceInfoDispatcher.class) {
                if (instance == null) {
                    instance = new JdgDeviceInfoDispatcher();
                }
            }
        }
        return instance;
    }

    @Override
    @Bridge.JDG
    public void deviceInfo25(int value) {
        ((Integer) dispatchCommand("25", Integer.valueOf(value))).intValue();
    }

    @Override
    @Bridge.JDG
    public String deviceInfo23() {
        return String.valueOf(((Integer) dispatchCommand("23")).intValue());
    }

    @Override
    @Bridge.JDG
    public String deviceInfo11() {
        return (String) dispatchCommand("11");
    }

    @Override
    @Bridge.JDG
    public String deviceInfo12(String arg) {
        return (String) dispatchCommand("12", arg);
    }

    @Override
    @Bridge.JDG
    public int deviceInfo0() {
        int value = ((Integer) dispatchCommand("0")).intValue();
        return value < 0 ? 0 : value;
    }

    @Override
    @Bridge.JDG
    public String deviceInfo7(int arg) {
        return (String) dispatchCommand("7", String.valueOf(arg));
    }

    @Override
    @Bridge.JDG
    public String deviceInfo31(int arg) {
        return (String) dispatchCommand("31", Integer.valueOf(arg));
    }

    @Override
    @Bridge.JDG
    public String deviceInfo15(String arg) {
        return (String) dispatchCommand("15", arg);
    }

    @Override
    @Bridge.JDG
    public String deviceInfo2() {
        return (String) dispatchCommand("2");
    }

    @Override
    @Bridge.JDG
    public String deviceInfo5() {
        return (String) dispatchCommand("5");
    }

    @Override
    @Bridge.JDG
    public String deviceInfo26() {
        return (String) dispatchCommand("26");
    }

    @Override
    @Bridge.JDG
    public int deviceInfo18(String arg) {
        return ((Integer) dispatchCommand("18", arg)).intValue();
    }

    @Override
    @Bridge.JDG
    public String deviceInfo32(String arg1, String arg2) {
        return (String) dispatchCommand("32", arg1, arg2);
    }

    @Override
    @Bridge.JDG
    public String deviceInfo8() {
        return (String) dispatchCommand("8");
    }

    @Override
    @Bridge.JDG
    public String deviceInfo33() {
        return (String) dispatchCommand("33");
    }

    @Override
    @Bridge.JDG
    public String deviceInfo13(String arg) {
        return (String) dispatchCommand("13", arg);
    }

    @Override
    @Bridge.JDG
    public int deviceInfo20(String arg) {
        return ((Integer) dispatchCommand("20", arg)).intValue();
    }

    @Override
    @Bridge.JDG
    public Map<String, Long> collectSensorFrequencies(Map<String, String[]> arg) {
        return (Map<String, Long>) dispatchCommand("28", arg);
    }

    @Override
    @Bridge.JDG
    public String deviceInfo6(int arg) {
        return (String) dispatchCommand("6", Integer.valueOf(arg));
    }

    @Override
    @Bridge.JDG
    public String deviceInfo34() {
        return (String) dispatchCommand("34");
    }

    @Override
    @Bridge.JDG
    public String deviceInfo21(String[] arg) {
        return (String) dispatchCommand("21", (Object) arg);
    }

    @Override
    @Bridge.JDG
    public String deviceInfo22() {
        return (String) dispatchCommand("22");
    }

    @Override
    @Bridge.JDG
    public String deviceInfo1(String arg) {
        return (String) dispatchCommand("1", arg);
    }

    @Override
    @Bridge.JDG
    public String deviceInfo14(String arg, int arg2) {
        return (String) dispatchCommand("14", arg, Integer.valueOf(arg2));
    }

    @Override
    @Bridge.JDG
    public String deviceInfo10() {
        return (String) dispatchCommand("10");
    }

    @Override
    @Bridge.JDG
    public String deviceInfo17(String arg) {
        return (String) dispatchCommand("17", arg);
    }

    @Override
    @Bridge.JDG
    public String deviceInfo35() {
        return (String) dispatchCommand("35");
    }

    @Override
    @Bridge.JDG
    public String deviceInfo27() {
        return (String) dispatchCommand("27");
    }

    @Override
    @Bridge.JDG
    public String deviceInfo24(int arg, String[] arg2) {
        return (String) dispatchCommand("24", Integer.valueOf(arg), arg2);
    }

    @Override
    @Bridge.JDG
    public Map<String, String> collectMultiValueInfo(Map<String, String[]> arg) {
        return (Map<String, String>) dispatchCommand("29", arg);
    }

    @Override
    @Bridge.JDG
    public String deviceInfo9(byte[] arg, String arg2) {
        return (String) dispatchCommand("9", arg, arg2);
    }

    @Override
    @Bridge.JDG
    public String deviceInfo19(String arg) {
        return (String) dispatchCommand("19", arg);
    }

    @Override
    @Bridge.JDG
    public String deviceInfo36() {
        return (String) dispatchCommand("36");
    }

    @Override
    @Bridge.JDG
    public String getSdkVersion() {
        return (String) dispatchCommand("3");
    }

    @Override
    @Bridge.JDG
    public String deviceInfo37() {
        return (String) dispatchCommand("37");
    }

    @Override
    @Bridge.JDG
    public String deviceInfo16(String arg) {
        return (String) dispatchCommand("16", arg);
    }

    @Override
    @Bridge.JDG
    public String deviceInfo4() {
        return (String) dispatchCommand("4");
    }

    @Override
    @Bridge.JDG
    public String deviceInfo30(String arg) {
        return (String) dispatchCommand("30", arg);
    }
}
