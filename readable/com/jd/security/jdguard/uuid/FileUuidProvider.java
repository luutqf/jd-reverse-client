package com.jd.security.jdguard.uuid;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import androidx.core.content.PermissionChecker;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;

/**
 * 文件 UUID 提供者（原混淆类 {@code rs.e}，171 行，implements rs.a&lt;String&gt;）。
 *
 * <p>把 UUID 持久化到外部存储文件 **`/.mmt/.ddd`**：
 * <ul>
 *   <li>SDK≥29：`context.getExternalFilesDir(null)/.mmt/.ddd`；</li>
 *   <li>SDK<29：`Environment.getExternalStorageDirectory()/.mmt/.ddd`；</li>
 *   <li>需要 WRITE_EXTERNAL_STORAGE 权限 + 外部存储 mounted；</li>
 *   <li>目录不存在时 mkdirs（父路径为文件则先删除）；文件不存在时 createNewFile。</li>
 * </ul>
 *
 * <p>读写：get() 逐行读并拼接（空/非法 → null）；set() 直接写入字符串。
 *
 * <p>可读化说明：原字段 field67166、方法 b~f 已语义化。
 */
public class FileUuidProvider implements ValueProvider<String> {

    /** 相对路径 `/.mmt/.ddd`（原 field67166）。 */
    private static final String RELATIVE_PATH;

    static {
        String separator = File.separator;
        RELATIVE_PATH = separator + ".mmt" + separator + ".ddd";
    }

    /** 上下文（原方法 b）。 */
    private Context getContext() {
        return os.EvaEngineContext.getContext();
    }

    /** 创建/获取 UUID 文件（原方法 c）。 */
    private File getGetUUIDFile() {
        File file;
        if (Build.VERSION.SDK_INT >= 29) {
            Context context = getContext();
            if (context == null) {
                return null;
            }
            file = new File(context.getExternalFilesDir(null), RELATIVE_PATH);
        } else {
            file = new File(Environment.getExternalStorageDirectory(), RELATIVE_PATH);
        }
        if (file == null) {
            return null;
        }
        File parent = file.getParentFile();
        if (parent != null && parent.isFile() && !parent.delete()) {
            return null;
        }
        if (parent != null && !parent.exists()) {
            try {
                if (!parent.mkdirs()) {
                    return null;
                }
            } catch (Throwable unused) {
                return null;
            }
        }
        if (!file.exists()) {
            try {
                if (!file.createNewFile()) {
                    return null;
                }
            } catch (Throwable unused2) {
                return null;
            }
        }
        return file;
    }

    /** 是否可写外部存储（原方法 d）。 */
    private boolean isWritePut() {
        Context context = getContext();
        return context != null && PermissionChecker.checkSelfPermission(context,
                "android.permission.WRITE_EXTERNAL_STORAGE") == 0;
    }

    /** 外部存储是否可用（原方法 e）。 */
    private boolean putIs() {
        if (isWritePut()) {
            return "mounted".equals(Environment.getExternalStorageState());
        }
        return false;
    }

    /** 读 UUID（原方法 get）。 */
    @Override
    public String get() {
        if (!putIs()) {
            return null;
        }
        File file = getGetUUIDFile();
        if (file == null || !file.exists() || !file.canRead()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        try {
            FileInputStream input = new FileInputStream(file);
            try {
                BufferedReader reader = new BufferedReader(new InputStreamReader(input));
                String line;
                while ((line = reader.readLine()) != null) {
                    sb.append(line);
                    String value = sb.toString();
                    if (TextUtils.isEmpty(value) && bt.a.m(value)) {
                        return value;
                    }
                }
            } finally {
                input.close();
            }
            String value = sb.toString();
            if (!TextUtils.isEmpty(value) && bt.a.m(value)) {
                return value;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /** 写 UUID（原方法 set）。 */
    @Override
    public boolean set(String value) {
        if (!putIs()) {
            return false;
        }
        try {
            FileOutputStream output = new FileOutputStream(getGetUUIDFile());
            try {
                output.write(value.getBytes());
                return true;
            } finally {
                output.close();
            }
        } catch (Throwable unused) {
            return false;
        }
    }
}
