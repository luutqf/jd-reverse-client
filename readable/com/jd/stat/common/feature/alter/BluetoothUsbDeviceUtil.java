package com.jd.stat.common.feature.alter;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbManager;
import android.os.Build;
import androidx.annotation.RequiresApi;
import java.util.HashMap;
import java.util.Set;

/**
 * 蓝牙/USB 设备采集（原混淆类 {@code com.jd.stat.common.feature.alter.BluetoothUsbDeviceUtil}，95 行）。
 *
 * <p>{@link #CdnStats(Context)}：已配对蓝牙设备（最多 5 个）：
 * <pre>
 * name|alias|address|type|bondState|bluetoothClass;
 * </pre>
 *
 * <p>{@link #getUSB(Context)}：USB 设备（最多 5 个）：
 * <pre>
 * deviceId|deviceName|manufacturer|productId|productName|deviceClass|interfaceClass#...;
 * </pre>
 *
 * <p>权限：蓝牙需 BLUETOOTH_CONNECT（Android 12+）。
 * 被环境扫描维度 14（qk）与 alter 特征使用。
 */
public class BluetoothUsbDeviceUtil {

    /** 已配对蓝牙设备（原方法 CdnStats）。 */
    @SuppressLint({"MissingPermission"})
    public static String CdnStats(Context context) {
        StringBuilder sb = new StringBuilder();
        try {
            BluetoothAdapter adapter = BluetoothAdapter.getDefaultAdapter();
            if (adapter == null) {
                return "";
            }
            if (com.jd.stat.common.PermissionChecker.is(context,
                    "android.permission.BLUETOOTH_CONNECT")) {
                Set<BluetoothDevice> bonded = adapter.getBondedDevices();
                if (bonded != null && !bonded.isEmpty()) {
                    int limit = 5;
                    for (BluetoothDevice device : bonded) {
                        if (limit <= 0) {
                            break;
                        }
                        String alias = Build.VERSION.SDK_INT >= 30 ? device.getAlias() : "";
                        sb.append(device.getName());
                        sb.append("|");
                        sb.append(alias);
                        sb.append("|");
                        sb.append(device.getAddress());
                        sb.append("|");
                        sb.append(device.getType());
                        sb.append("|");
                        sb.append(device.getBondState());
                        sb.append("|");
                        sb.append(device.getBluetoothClass().toString());
                        sb.append(";");
                        limit--;
                    }
                }
            }
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.InputDeviceUtil",
                    "getUsbConnectedDevices error : " + error2);
        }
        return sb.toString();
    }

    /** USB 设备（原方法 b）。 */
    @RequiresApi(api = 21)
    public static String getUSB(Context context) {
        StringBuilder sb = new StringBuilder();
        try {
            HashMap<String, UsbDevice> devices =
                    ((UsbManager) context.getSystemService("usb")).getDeviceList();
            if (devices != null && !devices.isEmpty()) {
                int limit = 5;
                for (UsbDevice device : devices.values()) {
                    if (limit <= 0) {
                        break;
                    }
                    int deviceClass = device.getDeviceClass();
                    StringBuilder interfaces = new StringBuilder();
                    if (deviceClass == 0) {
                        for (int i = 0; i < device.getInterfaceCount(); i++) {
                            interfaces.append(device.getInterface(i).getInterfaceClass());
                            interfaces.append("#");
                        }
                    }
                    sb.append(device.getDeviceId());
                    sb.append("|");
                    sb.append(device.getDeviceName());
                    sb.append("|");
                    sb.append(device.getManufacturerName());
                    sb.append("|");
                    sb.append(device.getProductId());
                    sb.append("|");
                    sb.append(device.getProductName());
                    sb.append("|");
                    sb.append(device.getDeviceClass());
                    sb.append("|");
                    sb.append(interfaces);
                    sb.append(";");
                    limit--;
                }
            }
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.InputDeviceUtil",
                    "getUsbConnectedDevices error : " + error2);
        }
        return sb.toString();
    }
}
