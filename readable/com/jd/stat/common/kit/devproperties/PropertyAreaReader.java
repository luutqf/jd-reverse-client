package com.jd.stat.common.kit.devproperties;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * /dev/__properties__ 区域解析器（原混淆类 {@code com.jd.stat.common.kit.devproperties.PropertyAreaReader}，167 行）。
 *
 * <p>Android property area 二进制格式解析：
 * <ul>
 *   <li>文件：`/dev/__properties__`（或目录下 `u:object_r:<area>:s0`）；</li>
 *   <li>头部：int size、int serial、int magic（0x504E4F43 "CONP"? 实际 1347375696）、
 *       int version（-59846485 = 0xFC6F12EB）+ 28 字节填充；</li>
 *   <li>条目：每个属性 96 字节头（偏移 i-96）+ 92 字节名称；</li>
 *   <li>{@link #PropertyReader(String)}：字符串值列表；{@link #read(String)}：整数值（>>24 取类型/值？）。</li>
 * </ul>
 *
 * <p>可读化说明：原字段 field24507/field24508/field24509/field24510、接口 PropertyReader、方法 PropertyReader/b 已语义化。
 */
public class PropertyAreaReader {

    /** 属性区文件（原 field24507）。 */
    private static final File AREA_FILE = new File("/dev/__properties__");

    /** AREA_FILE 是否为普通文件（原 field24508）。 */
    private static final boolean IS_FILE = AREA_FILE.isFile();

    /** 映射的 ByteBuffer（原 field24509）。 */
    private ByteBuffer buffer;

    /** 头部字段（原 field24510）。 */
    private int header;

    /** 条目回调（原接口 PropertyReader）。 */
    public interface EntryCallback {
        void PropertyReader(ByteBuffer buffer, int offset);
    }

    public PropertyAreaReader(String areaName) throws IOException {
        File file;
        if (IS_FILE) {
            file = AREA_FILE;
        } else {
            File area = new File(AREA_FILE, "u:object_r:" + areaName + ":s0");
            if (!area.isFile()) {
                throw new FileNotFoundException("Not PropertyReader file: " + area);
            }
            file = area;
        }
        long length = file.length();
        if (length <= 0 || length >= Integer.MAX_VALUE) {
            throw new IllegalArgumentException("invalid file size " + length);
        }
        FileChannel channel = new FileInputStream(file).getChannel();
        try {
            this.buffer = channel.map(FileChannel.MapMode.READ_ONLY, 0L, length)
                    .order(ByteOrder.nativeOrder());
            channel.close();
            this.header = this.buffer.getInt();
            this.buffer.getInt();
            int magic = this.buffer.getInt();
            if (magic != 1347375696) {
                throw new IllegalArgumentException("Bad file magic: " + magic);
            }
            int version = this.buffer.getInt();
            if (version == -59846485) {
                this.buffer.position(this.buffer.position() + 28);
            } else {
                throw new IllegalArgumentException("Bad area versin: " + version);
            }
        } catch (Throwable error2) {
            if (channel != null) {
                try {
                    channel.close();
                } catch (Throwable error3) {
                    error2.addSuppressed(error3);
                }
            }
            throw error2;
        }
    }

    /** 依次尝试多个区域名（原静态方法 PropertyReader）。 */
    public static PropertyAreaReader PropertyReader(String... areaNames) {
        for (String name : areaNames) {
            try {
                return new PropertyAreaReader(name);
            } catch (FileNotFoundException | IOException unused) {
            }
        }
        return null;
    }

    /** 读 C 字符串（原私有方法 PropertyReader(ByteBuffer,int,int)）。 */
    private static String PropertyReader(ByteBuffer buffer, int offset, int limit) {
        StringBuilder sb = new StringBuilder(16);
        int i = 0;
        while (true) {
            try {
                byte b = buffer.get(i + offset);
                if (b == 0) {
                    return sb.toString();
                }
                if (i > limit) {
                    return "<index reached limit but no null terminator found>";
                }
                sb.append((char) b);
                i++;
            } catch (IndexOutOfBoundsException unused) {
                return "<index out of bounds>";
            }
        }
    }

    /** 读整数属性（原方法 b）：entry 头 >> 24。 */
    public int read(String name) {
        final AtomicInteger result = new AtomicInteger();
        PropertyReader(this.buffer.slice(), name.getBytes(Charset.forName("UTF-8")),
                new EntryCallback() {
                    @Override
                    public void PropertyReader(ByteBuffer buffer, int offset) {
                        if (offset < 96) {
                            return;
                        }
                        result.set(buffer.getInt(offset - 96) >> 24);
                    }
                });
        return result.get();
    }

    /** 读字符串属性（原方法 PropertyReader）：entry 名称。 */
    public List<String> PropertyReader(String name) {
        final ArrayList<String> result = new ArrayList<>(2);
        PropertyReader(this.buffer.slice(), name.getBytes(Charset.forName("UTF-8")),
                new EntryCallback() {
                    @Override
                    public void PropertyReader(ByteBuffer buffer, int offset) {
                        if (offset >= 96 && (buffer.getInt(offset - 96) & 65536) == 0) {
                            result.add(PropertyAreaReader.a(buffer, offset - 92, 92));
                        }
                    }
                });
        return result;
    }

    /** 遍历匹配（原私有方法 PropertyReader(ByteBuffer,byte[],EntryCallback)）。 */
    private static void PropertyReader(ByteBuffer buffer, byte[] key, EntryCallback callback) {
        for (int i = 0; i < buffer.capacity(); i++) {
            int matched = 0;
            while (true) {
                if (matched >= key.length) {
                    callback.a(buffer, i);
                    break;
                } else if (buffer.get(i + matched) != key[matched]) {
                    break;
                } else {
                    matched++;
                }
            }
        }
    }
}
