package com.jingdong.jdsdk.network.toolbox;

import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import com.jingdong.jdsdk.network.JDHttpTookit;
import com.jingdong.sdk.oklog.OKLog;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Comparator;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/toolbox/FileService.java`
 *
 * <p>模块：JD SDK 网络工具箱。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`CACHE_EXT_NAME_IMAGE`、`CACHE_EXT_NAME_JSON`、`CAMERA_DIR`、`CRASH_FILE_NAME`、`FILE_DIR`、`FILE_MODE_WORLD_ACCESS`、`FILE_MODE_WORLD_READABLE`、`FILE_MODE_WORLD_WRITEABLE`、`IMAGE_DIR`、`INTERNAL_TYPE_CACHE`、`INTERNAL_TYPE_FILE`、`JSON_DIR`。
 *
 * <h3>成员方法（63 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>checkExists</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getDir</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getPath</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getSpace</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>setDir</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>setPath</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>setSpace</code></td><td>1</td></tr>
 * <tr><td>9</td><td>private</td><td><code>createDirectory</code></td><td>0</td></tr>
 * <tr><td>10</td><td>private</td><td><code>setupStorageState</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>getDirectory</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>needReSetupStorageState</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>compare</code></td><td>2</td></tr>
 * <tr><td>14</td><td>public</td><td><code>chModFile</code></td><td>2</td></tr>
 * <tr><td>15</td><td>public</td><td><code>clearAllCacheImages</code></td><td>0</td></tr>
 * <tr><td>16</td><td>public</td><td><code>clearCacheFiles</code></td><td>0</td></tr>
 * <tr><td>17</td><td>public</td><td><code>clearInternalCacheImages</code></td><td>0</td></tr>
 * <tr><td>18</td><td>private</td><td><code>deleteAllFilseForDirectory</code></td><td>1</td></tr>
 * <tr><td>19</td><td>public</td><td><code>deleteOverImageWithDir</code></td><td>1</td></tr>
 * <tr><td>20</td><td>public</td><td><code>externalMemoryAvailable</code></td><td>0</td></tr>
 * <tr><td>21</td><td>public</td><td><code>getAvailableInternalMemorySize</code></td><td>0</td></tr>
 * <tr><td>22</td><td>private</td><td><code>getCameraDirectory</code></td><td>0</td></tr>
 * <tr><td>23</td><td>public</td><td><code>getDirectory</code></td><td>1</td></tr>
 * <tr><td>24</td><td>public</td><td><code>getDirectoryByImageSize</code></td><td>1</td></tr>
 * <tr><td>25</td><td>public</td><td><code>getDirectoryByJsonSize</code></td><td>1</td></tr>
 * <tr><td>26</td><td>public</td><td><code>getDirectoryByJsonSizeSD</code></td><td>1</td></tr>
 * <tr><td>27</td><td>private</td><td><code>getDirectoryByPersistFileSize</code></td><td>1</td></tr>
 * <tr><td>28</td><td>public</td><td><code>getExternalCacheDir</code></td><td>0</td></tr>
 * <tr><td>29</td><td>public</td><td><code>getExternalDirectory</code></td><td>1</td></tr>
 * <tr><td>30</td><td>public</td><td><code>getExternalFilesDir</code></td><td>1</td></tr>
 * <tr><td>31</td><td>public</td><td><code>getFileAbsolutePath</code></td><td>1</td></tr>
 * <tr><td>32</td><td>private</td><td><code>getFileDirectory</code></td><td>0</td></tr>
 * <tr><td>33</td><td>public</td><td><code>getInternalDirectory</code></td><td>3</td></tr>
 * <tr><td>34</td><td>private</td><td><code>getPersistDirectory</code></td><td>0</td></tr>
 * <tr><td>35</td><td>private</td><td><code>getSubFilesNum</code></td><td>1</td></tr>
 * <tr><td>36</td><td>public</td><td><code>getTotalInternalMemorySize</code></td><td>0</td></tr>
 * <tr><td>37</td><td>private</td><td><code>incrementImageNum</code></td><td>1</td></tr>
 * <tr><td>38</td><td>public</td><td><code>isReady</code></td><td>0</td></tr>
 * <tr><td>39</td><td>public</td><td><code>openFileOutput</code></td><td>1</td></tr>
 * <tr><td>40</td><td>public</td><td><code>removeFileFromSDCard</code></td><td>2</td></tr>
 * <tr><td>…</td><td>—</td><td>其余 23 个方法</td><td>—</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class FileService {
    public static final String CACHE_EXT_NAME_IMAGE = ".image";
    public static final String CACHE_EXT_NAME_JSON = ".json";
    private static final String CAMERA_CHILD_DIR = "/camera";
    public static final int CAMERA_DIR = 3;
    public static final String CRASH_FILE_NAME = "crash";
    private static final int ERROR = -1;
    private static final String FILE_CHILD_DIR = "/file";
    public static final int FILE_DIR = 6;
    public static final String FILE_MODE_WORLD_ACCESS = "755";
    public static final String FILE_MODE_WORLD_READABLE = "644";
    public static final String FILE_MODE_WORLD_WRITEABLE = "622";
    public static final int IMAGE_DIR = 1;
    public static final int INTERNAL_TYPE_CACHE = 2;
    public static final int INTERNAL_TYPE_FILE = 1;
    public static final int JSON_DIR = 2;
    public static final int JSON_DIR_SD = 5;
    private static final int MAX_IMAGE_SAVE_NUM = 4096;
    private static final String PERSIST_CHILD_DIR = "/persist";
    public static final int PERSIST_DIR = 4;
    private static final long PERSIST_FILE_SIZE = 8388608;
    private static final String SHARE_IMAGE_NAME = "shareimage.jpg";
    public static final String SYSTEM_OPERATOR = "/";
    private static final String TAG = "FileService";
    private static final long THRESHOLD_IMAGE_CLEAR_SIZE = 52428800;
    private static final long THRESHOLD_IMAGE_SIZE = 8388608;
    private static final long THRESHOLD_JSON_SIZE = 1048576;
    private static final int UN_KNOW = -20;
    private static final String applicationDir = "/jingdong";
    private static DeleteOverImageThread deleteOverImageThread = null;
    private static int phoneMemoryImageCacheNum = -20;
    private static int sdCardImageCacheNum = -20;
    private static final String JSON_CHILD_DIR = "/json";
    private static DirectoryController jsonDirCtrl = new DirectoryController(2, JSON_CHILD_DIR);
    private static DirectoryController jsonSDDirCtrl = new DirectoryController(5, JSON_CHILD_DIR);
    public static final String IMAGE_CHILD_DIR = "/image";
    private static DirectoryController imageDirCtrl = new DirectoryController(1, IMAGE_CHILD_DIR);

    private static class DeleteOverImageThread extends Thread {
        private File imageDir;

        public DeleteOverImageThread(File file) {
            this.imageDir = file;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                FileService.deleteOverImageWithDir(this.imageDir);
            } catch (Throwable error2) {
                if (OKLog.D) {
                    error2.printStackTrace();
                }
            }
            FileService.resetPhoneMemoryImageNum(-20);
            FileService.resetSdcardImageNum(-20);
            DeleteOverImageThread unused = FileService.deleteOverImageThread = null;
        }
    }

    public static class Directory {
        public static final int EXTERNAL = 2;
        public static final int EXTERNAL_PUBLIC = 3;
        public static final int INTERNAL = 1;
        private File dir;
        private String path;
        private int space;

        public Directory(File file, int index) {
            this.dir = file;
            this.space = index;
        }

        public void checkExists() {
            File file = this.dir;
            if (file == null || file.exists()) {
                return;
            }
            this.dir.mkdirs();
        }

        public File getDir() {
            return this.dir;
        }

        public String getPath() {
            File file;
            if (this.path == null && (file = this.dir) != null) {
                this.path = file.getAbsolutePath();
            }
            return this.path;
        }

        public int getSpace() {
            return this.space;
        }

        public void setDir(File file) {
            this.dir = file;
        }

        public void setPath(String text2) {
            if (getPath() == null || !getPath().equals(text2)) {
                this.dir = new File(text2);
                this.path = text2;
            }
        }

        public void setSpace(int index) {
            this.space = index;
        }

        public Directory(String text2, int index) {
            this(new File(text2), index);
        }
    }

    public static class DirectoryController {
        private String childDirName;
        private Directory dir;
        private int dirState;
        private int dirType;
        public boolean isNeedReSetupStorageState = true;

        public DirectoryController(int index, String text2) {
            this.dirType = index;
            this.childDirName = text2;
        }

        private Directory createDirectory() {
            int index = this.dirType;
            if (index == 2) {
                return FileService.getDirectoryByJsonSize(this.childDirName);
            }
            if (index == 1) {
                return FileService.getDirectoryByImageSize(this.childDirName);
            }
            if (index == 5) {
                return FileService.getDirectoryByJsonSizeSD(this.childDirName);
            }
            return null;
        }

        private Directory setupStorageState() {
            if (OKLog.D) {
                OKLog.d(FileService.TAG, this.dirType + "setupStorageState() -->> ");
            }
            Directory directoryCreateDirectory = createDirectory();
            if (directoryCreateDirectory == null) {
                if (OKLog.D) {
                    OKLog.d(FileService.TAG, this.dirType + "setupStorageState() no free size -->> ");
                }
                this.dirState = -1;
                return null;
            }
            if (OKLog.D) {
                OKLog.d(FileService.TAG, this.dirType + "setupStorageState() has free size -->> ");
            }
            this.dir = directoryCreateDirectory;
            this.dirState = directoryCreateDirectory.getSpace();
            this.isNeedReSetupStorageState = false;
            return this.dir;
        }

        public Directory getDirectory() {
            if (OKLog.D) {
                OKLog.d(FileService.TAG, this.dirType + "getDirectory() dirState -->> " + this.dirState);
                OKLog.d(FileService.TAG, this.dirType + "getDirectory() dir -->> " + this.dir);
            }
            if (this.isNeedReSetupStorageState) {
                return setupStorageState();
            }
            Directory directory = this.dir;
            if (directory == null) {
                return null;
            }
            directory.checkExists();
            return this.dir;
        }

        public void needReSetupStorageState() {
            this.isNeedReSetupStorageState = true;
        }
    }

    private static class FileSorter implements Comparator<File> {
        private FileSorter() {
        }

        @Override // java.util.Comparator
        public int compare(File file, File file2) {
            if (file == null || file2 == null || file == file2) {
                return 0;
            }
            long jLastModified = file.lastModified();
            long jLastModified2 = file2.lastModified();
            if (jLastModified == jLastModified2) {
                return 0;
            }
            return jLastModified > jLastModified2 ? 1 : -1;
        }
    }

    @Deprecated
    public static void chModFile(String text2, File file) {
        try {
            if (file.exists()) {
                return;
            }
            file.createNewFile();
        } catch (Exception error11) {
            error11.printStackTrace();
        }
    }

    public static void clearAllCacheImages() {
        if (externalMemoryAvailable()) {
            deleteAllFilseForDirectory(new Directory(getExternalDirectory(IMAGE_CHILD_DIR), 2));
            resetSdcardImageNum(-20);
        }
        deleteAllFilseForDirectory(new Directory(getInternalDirectory(IMAGE_CHILD_DIR, false), 1));
        resetPhoneMemoryImageNum(-20);
    }

    public static void clearCacheFiles() {
        JDHttpTookit.getEngine().getAppProxy().clearCacheFiles();
        resetPhoneMemoryImageNum(-20);
        resetSdcardImageNum(-20);
    }

    public static void clearInternalCacheImages() {
        Directory directory = imageDirCtrl.getDirectory();
        if (directory == null || directory.getSpace() != 1 || getAvailableInternalMemorySize() >= THRESHOLD_IMAGE_CLEAR_SIZE) {
            return;
        }
        deleteAllFilseForDirectory(directory);
        resetPhoneMemoryImageNum(-20);
    }

    private static void deleteAllFilseForDirectory(Directory directory) {
        File dir;
        String[] list;
        if (directory == null || (dir = directory.getDir()) == null || !dir.exists() || (list = dir.list()) == null) {
            return;
        }
        for (String text2 : list) {
            File file = new File(dir, text2);
            if (file.exists()) {
                file.delete();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void deleteOverImageWithDir(File file) {
        File[] fileArrListFiles;
        int length;
        if (file == null || !file.exists() || (fileArrListFiles = file.listFiles()) == null || (length = fileArrListFiles.length) < 1) {
            return;
        }
        Arrays.sort(fileArrListFiles, new FileSorter());
        int index = length - 2048;
        if (OKLog.D) {
            OKLog.d(TAG, "deleteOverImageWithDir needDeleteNum:" + index);
        }
        if (index < 0) {
            return;
        }
        for (int index12 = 0; index12 < index && index12 <= length; index12++) {
            File file2 = fileArrListFiles[index12];
            if (file2 != null && file2.exists()) {
                if (OKLog.D) {
                    OKLog.d(TAG, "deleteOverImageWithDir temp:" + file2);
                }
                file2.delete();
            }
        }
    }

    public static boolean externalMemoryAvailable() {
        try {
            return Environment.getExternalStorageState().equals("mounted");
        } catch (Throwable unused) {
            return false;
        }
    }

    public static long getAvailableInternalMemorySize() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
    }

    private static Directory getCameraDirectory() {
        return new Directory(getExternalDirectory(CAMERA_CHILD_DIR), 2);
    }

    public static Directory getDirectory(int index) {
        DirectoryController directoryController;
        switch (index) {
            case 1:
                directoryController = imageDirCtrl;
                break;
            case 2:
                directoryController = jsonDirCtrl;
                break;
            case 3:
                return getCameraDirectory();
            case 4:
                return getPersistDirectory();
            case 5:
                directoryController = jsonSDDirCtrl;
                break;
            case 6:
                return getFileDirectory();
            default:
                return null;
        }
        return directoryController.getDirectory();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Directory getDirectoryByImageSize(String text2) {
        if (OKLog.D) {
            OKLog.d(TAG, "getDirectoryByImageSize() -->> ");
        }
        if (externalMemoryAvailable()) {
            if (OKLog.D) {
                OKLog.d(TAG, "getDirectoryByImageSize() -->> EXTERNAL");
            }
            return new Directory(getExternalDirectory(text2), 2);
        }
        if (getAvailableInternalMemorySize() <= 8388608) {
            return null;
        }
        if (OKLog.D) {
            OKLog.d(TAG, "getDirectoryByImageSize() -->> INTERNAL");
        }
        return new Directory(getInternalDirectory(text2, false), 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Directory getDirectoryByJsonSize(String text2) {
        if (OKLog.D) {
            OKLog.d(TAG, "getDirectoryByJsonSize() -->> ");
        }
        if (getAvailableInternalMemorySize() > 1048576) {
            if (OKLog.D) {
                OKLog.d(TAG, "getDirectoryByJsonSize() -->> INTERNAL");
            }
            return new Directory(getInternalDirectory(text2, false), 1);
        }
        if (OKLog.D) {
            OKLog.d(TAG, "getDirectoryByJsonSize() -->> EXTERNAL");
        }
        return new Directory(getExternalDirectory(text2), 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Directory getDirectoryByJsonSizeSD(String text2) {
        if (OKLog.D) {
            OKLog.d(TAG, "getDirectoryByJsonSizeSD() -->> ");
        }
        return new Directory(getExternalDirectory(text2), 2);
    }

    private static Directory getDirectoryByPersistFileSize(String text2) {
        if (getAvailableInternalMemorySize() <= 8388608) {
            return null;
        }
        if (OKLog.D) {
            OKLog.d(TAG, "getDirectoryByJsonSize() -->> INTERNAL");
        }
        return new Directory(getInternalDirectory(text2, false), 1);
    }

    public static File getExternalCacheDir() {
        File externalCacheDir = JDHttpTookit.getEngine().getApplicationContext().getExternalCacheDir();
        if (externalCacheDir == null) {
            return JDHttpTookit.getEngine().getApplicationContext().getFilesDir();
        }
        if (externalCacheDir.exists() && externalCacheDir.isDirectory()) {
            return externalCacheDir;
        }
        externalCacheDir.mkdirs();
        return externalCacheDir;
    }

    public static File getExternalDirectory(String text2) {
        return getExternalFilesDir(text2);
    }

    public static File getExternalFilesDir(String text2) {
        File externalFilesDir = JDHttpTookit.getEngine().getApplicationContext().getExternalFilesDir(text2);
        if (externalFilesDir != null) {
            if (externalFilesDir.exists() && externalFilesDir.isDirectory()) {
                return externalFilesDir;
            }
        } else {
            if (TextUtils.isEmpty(text2)) {
                return JDHttpTookit.getEngine().getApplicationContext().getFilesDir();
            }
            externalFilesDir = new File(JDHttpTookit.getEngine().getApplicationContext().getFilesDir() + File.separator + text2);
            if (externalFilesDir.exists() && externalFilesDir.isDirectory()) {
                return externalFilesDir;
            }
        }
        externalFilesDir.mkdirs();
        return externalFilesDir;
    }

    public static String getFileAbsolutePath(FileGuider fileGuider) {
        return JDHttpTookit.getEngine().getApplicationContext().getFilesDir().getAbsolutePath() + "/" + fileGuider.getFileName();
    }

    private static Directory getFileDirectory() {
        if (OKLog.D) {
            OKLog.d(TAG, "getDirectoryByImageSize() -->> ");
        }
        if (externalMemoryAvailable()) {
            if (OKLog.D) {
                OKLog.d(TAG, "getDirectoryByImageSize() -->> EXTERNAL");
            }
            return new Directory(getExternalDirectory("/file"), 2);
        }
        if (getAvailableInternalMemorySize() <= 8388608) {
            return null;
        }
        if (OKLog.D) {
            OKLog.d(TAG, "getDirectoryByImageSize() -->> INTERNAL");
        }
        return new Directory(getInternalDirectory("/file", false), 1);
    }

    public static File getInternalDirectory(String text2, int index, boolean flag) {
        File filesDir;
        if (OKLog.D) {
            OKLog.d(TAG, "getInternalDirectory() -->> ");
        }
        if (index != 1) {
            filesDir = index != 2 ? null : JDHttpTookit.getEngine().getApplicationContext().getCacheDir();
        } else {
            filesDir = JDHttpTookit.getEngine().getApplicationContext().getFilesDir();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("/jingdong");
        if (text2 == null) {
            text2 = "";
        }
        sb2.append(text2);
        File file = new File(filesDir, sb2.toString());
        if (!file.exists()) {
            file.mkdirs();
        }
        if (flag) {
            chModFile("755", new File(filesDir, "/jingdong"));
            chModFile("755", file);
        }
        if (OKLog.D) {
            OKLog.d(TAG, "getInternalDirectory() dir.getAbsolutePath() -->> " + file.getAbsolutePath());
        }
        if (OKLog.D) {
            OKLog.d(TAG, "getInternalDirectory() dir.exists() -->> " + file.exists());
        }
        return file;
    }

    private static Directory getPersistDirectory() {
        return getDirectoryByPersistFileSize(PERSIST_CHILD_DIR);
    }

    private static int getSubFilesNum(File file) {
        String[] list;
        if (file == null || !file.exists() || (list = file.list()) == null) {
            return -20;
        }
        return list.length;
    }

    public static long getTotalInternalMemorySize() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockCount = ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
        if (OKLog.D) {
            OKLog.d(TAG, "getTotalInternalMemorySize() -->> " + blockCount);
        }
        return blockCount;
    }

    private static synchronized void incrementImageNum(Directory directory) {
        if (directory == null) {
            return;
        }
        try {
            File dir = directory.getDir();
            if (dir != null && dir.exists()) {
                int index = directory.space;
                if (index == 1) {
                    if (phoneMemoryImageCacheNum == -20) {
                        phoneMemoryImageCacheNum = getSubFilesNum(dir);
                    }
                    phoneMemoryImageCacheNum++;
                } else if (index == 2) {
                    if (sdCardImageCacheNum == -20) {
                        sdCardImageCacheNum = getSubFilesNum(dir);
                    }
                    sdCardImageCacheNum++;
                }
            }
        } catch (Throwable error2) {
            throw error2;
        }
    }

    public static boolean isReady() {
        return externalMemoryAvailable();
    }

    public static void needReSetupStorageState() {
        jsonDirCtrl.needReSetupStorageState();
        imageDirCtrl.needReSetupStorageState();
        jsonSDDirCtrl.needReSetupStorageState();
    }

    public static FileOutputStream openFileOutput(FileGuider fileGuider) throws FileNotFoundException {
        String text2;
        long availableSize = fileGuider.getAvailableSize();
        boolean zIsImmutable = fileGuider.isImmutable();
        OKLog.i(TAG, "availableSize : " + availableSize);
        if (0 != availableSize) {
            if (1 == fileGuider.getSpace() && getAvailableInternalMemorySize() < availableSize) {
                OKLog.i(TAG, "internal not enough: " + getAvailableInternalMemorySize());
                if (!zIsImmutable) {
                    return null;
                }
                OKLog.i(TAG, "internal not enough, try external");
                fileGuider.setSpace(2);
                fileGuider.setImmutable(false);
                return openFileOutput(fileGuider);
            }
            if (2 == fileGuider.getSpace()) {
                if (!zIsImmutable) {
                    return null;
                }
                OKLog.i(TAG, "external not enough, try internal");
                fileGuider.setSpace(1);
                fileGuider.setImmutable(false);
                return openFileOutput(fileGuider);
            }
        }
        if (!JDHttpTookit.getEngine().getRuntimeConfigImpl().getBoolean("plug_on_off", true)) {
            return new FileOutputStream(getExternalCacheDir() + File.pathSeparator + fileGuider.getFileName());
        }
        String absolutePath = JDHttpTookit.getEngine().getApplicationContext().getFilesDir().getAbsolutePath();
        String childDirName = fileGuider.getChildDirName();
        if (!TextUtils.isEmpty(childDirName)) {
            absolutePath = absolutePath + "/" + childDirName;
        }
        File file = new File(absolutePath);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, fileGuider.getFileName());
        int mode = fileGuider.getMode();
        if (mode != 1) {
            if (mode == 2) {
                text2 = FILE_MODE_WORLD_WRITEABLE;
            }
            return new FileOutputStream(file2);
        }
        text2 = FILE_MODE_WORLD_READABLE;
        chModFile(text2, file2);
        return new FileOutputStream(file2);
    }

    public static boolean removeFileFromSDCard(Directory directory, String text2) {
        StringBuilder sb2;
        if (directory != null && !TextUtils.isEmpty(text2)) {
            try {
                File file = new File(directory.getDir(), text2);
                if (file.exists()) {
                    if (file.delete()) {
                        if (!OKLog.D) {
                            return true;
                        }
                        OKLog.d(TAG, "文件" + file.getPath() + "删除成功");
                        return true;
                    }
                    if (OKLog.D) {
                        sb2 = new StringBuilder();
                        sb2.append("文件");
                        sb2.append(file.getPath());
                        sb2.append("删除失败");
                        OKLog.d(TAG, sb2.toString());
                    }
                } else if (OKLog.D) {
                    sb2 = new StringBuilder();
                    sb2.append("文件");
                    sb2.append(file.getPath());
                    sb2.append("不存在");
                    OKLog.d(TAG, sb2.toString());
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void resetPhoneMemoryImageNum(int index) {
        phoneMemoryImageCacheNum = index;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void resetSdcardImageNum(int index) {
        sdCardImageCacheNum = index;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0073 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x007a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.FileOutputStream] */
    public static String saveShareImage(File file) throws Throwable {
        FileInputStream fileInputStream;
        FileGuider fileGuider = new FileGuider();
        fileGuider.setSpace(1);
        fileGuider.setImmutable(true);
        Object OpenFileOutput = SHARE_IMAGE_NAME;
        fileGuider.setFileName(SHARE_IMAGE_NAME);
        fileGuider.setMode(1);
        Object r11 = 0;
        fileAbsolutePath = null;
        String fileAbsolutePath = null;
        try {
            try {
                OpenFileOutput = openFileOutput(fileGuider);
                try {
                    fileInputStream = new FileInputStream(file);
                    try {
                        com.jingdong.jdsdk.utils.CryptoUtils.a(fileInputStream, OpenFileOutput, null, new HttpGroup.StopController() { // from class: com.jingdong.jdsdk.network.toolbox.FileService.1
                            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.StopController
                            public boolean isStop() {
                                return false;
                            }

                            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.StopController
                            public void stop() {
                            }
                        });
                        fileAbsolutePath = getFileAbsolutePath(fileGuider);
                        if (OpenFileOutput != 0) {
                            try {
                                OpenFileOutput.close();
                            } catch (Throwable unused) {
                            }
                        }
                    } catch (Exception error11) {
                        error5 = error11;
                        if (OKLog.D) {
                            error5.printStackTrace();
                            OKLog.d(TAG, " saveShareImage-->> " + error5.getMessage());
                        }
                        if (OpenFileOutput != 0) {
                            try {
                                OpenFileOutput.close();
                            } catch (Throwable unused2) {
                            }
                        }
                        if (fileInputStream != null) {
                        }
                        return fileAbsolutePath;
                    }
                } catch (Exception error12) {
                    error5 = error12;
                    fileInputStream = null;
                } catch (Throwable error2) {
                    error = error2;
                    r11 = OpenFileOutput;
                    if (r11 != 0) {
                        try {
                            r11.close();
                        } catch (Throwable unused3) {
                        }
                    }
                    if (r11 != 0) {
                        throw error;
                    }
                    try {
                        r11.close();
                        throw error;
                    } catch (Throwable unused4) {
                        throw error;
                    }
                }
            } catch (Throwable error3) {
                error = error3;
            }
        } catch (Exception error13) {
            error5 = error13;
            OpenFileOutput = 0;
            fileInputStream = null;
        } catch (Throwable error4) {
            error = error4;
            if (r11 != 0) {
                r11.close();
            }
            if (r11 != 0) {
                throw error;
            }
            r11.close();
            throw error;
        }
        try {
            fileInputStream.close();
        } catch (Throwable unused5) {
        }
        return fileAbsolutePath;
    }

    public static boolean saveToSDCardWithType(Directory directory, String text2, String text22, int index) {
        if (TextUtils.isEmpty(text22)) {
            return false;
        }
        return saveToSDCardWithType(directory, text2, text22.getBytes(), index);
    }

    private static synchronized void tryCleanImageDir(Directory directory) {
        int index;
        try {
            File dir = directory.getDir();
            int index12 = directory.space;
            if (index12 == 1) {
                if (phoneMemoryImageCacheNum == -20) {
                    phoneMemoryImageCacheNum = getSubFilesNum(dir);
                }
                index = phoneMemoryImageCacheNum;
            } else if (index12 != 2) {
                index = 0;
            } else {
                if (sdCardImageCacheNum == -20) {
                    sdCardImageCacheNum = getSubFilesNum(dir);
                }
                index = sdCardImageCacheNum;
            }
            if (OKLog.D) {
                OKLog.d(TAG, "tryCleanImageDir currentNum:" + index);
            }
            if (index > 4096 && deleteOverImageThread == null) {
                DeleteOverImageThread deleteOverImageThread2 = new DeleteOverImageThread(dir);
                deleteOverImageThread = deleteOverImageThread2;
                deleteOverImageThread2.start();
            }
        } catch (Throwable error2) {
            throw error2;
        }
    }

    public String read(String text2) throws Exception {
        FileInputStream fileInputStream = null;
        try {
            try {
                FileInputStream fileInputStream2 = new FileInputStream(getExternalCacheDir() + File.pathSeparator + text2);
                try {
                    String text22 = new String(readInputStream(fileInputStream2));
                    fileInputStream2.close();
                    return text22;
                } catch (FileNotFoundException error11) {
                    error5 = error11;
                    error5.printStackTrace();
                    throw error5;
                } catch (Exception error12) {
                    error5 = error12;
                    error5.printStackTrace();
                    throw error5;
                } catch (Throwable error2) {
                    error = error2;
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    throw error;
                }
            } catch (Throwable error3) {
                error = error3;
            }
        } catch (FileNotFoundException error13) {
            error5 = error13;
        } catch (Exception error14) {
            error5 = error14;
        }
    }

    public byte[] readAsByteArray(String text2) throws Exception {
        return readInputStream(new FileInputStream(getExternalCacheDir() + File.pathSeparator + text2));
    }

    public byte[] readInputStream(FileInputStream fileInputStream) throws Exception {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bytes = new byte[1024];
        while (true) {
            int index = fileInputStream.read(bytes);
            if (index == -1) {
                fileInputStream.close();
                byteArrayOutputStream.close();
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bytes, 0, index);
        }
    }

    public void save(String text2, String text22) throws Exception {
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(getExternalCacheDir() + File.pathSeparator + text2);
                try {
                    fileOutputStream2.write(text22.getBytes());
                    fileOutputStream2.close();
                } catch (FileNotFoundException error11) {
                    error5 = error11;
                    error5.printStackTrace();
                    throw error5;
                } catch (IOException error12) {
                    error5 = error12;
                    error5.printStackTrace();
                    throw error5;
                } catch (Throwable error2) {
                    error = error2;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    throw error;
                }
            } catch (Throwable error3) {
                error = error3;
            }
        } catch (FileNotFoundException error13) {
            error5 = error13;
        } catch (IOException error14) {
            error5 = error14;
        }
    }

    public void saveAppend(String text2, String text22) throws Exception {
        FileOutputStream fileOutputStream = new FileOutputStream(getExternalCacheDir() + File.pathSeparator + text2, true);
        fileOutputStream.write(text22.getBytes());
        fileOutputStream.close();
    }

    public void saveReadable(String text2, String text22) throws Exception {
        FileOutputStream fileOutputStream = new FileOutputStream(getExternalCacheDir() + File.pathSeparator + text2);
        fileOutputStream.write(text22.getBytes());
        fileOutputStream.close();
    }

    public void saveReadableWriteable(String text2, String text22) throws Exception {
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(getExternalCacheDir() + File.pathSeparator + text2);
                try {
                    fileOutputStream2.write(text22.getBytes());
                    fileOutputStream2.close();
                } catch (FileNotFoundException error11) {
                    error5 = error11;
                    error5.printStackTrace();
                    throw error5;
                } catch (IOException error12) {
                    error5 = error12;
                    error5.printStackTrace();
                    throw error5;
                } catch (Throwable error2) {
                    error = error2;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    throw error;
                }
            } catch (Throwable error3) {
                error = error3;
            }
        } catch (FileNotFoundException error13) {
            error5 = error13;
        } catch (IOException error14) {
            error5 = error14;
        }
    }

    public void saveToSDCard(String text2, String text22) throws Exception {
        saveToSDCard((Directory) null, text2, text22);
    }

    public void saveWriteable(String text2, String text22) throws Exception {
        FileOutputStream fileOutputStream = new FileOutputStream(getExternalCacheDir() + File.pathSeparator + text2);
        fileOutputStream.write(text22.getBytes());
        fileOutputStream.close();
    }

    public static File getInternalDirectory(String text2, boolean flag) {
        return getInternalDirectory(text2, 2, flag);
    }

    public static String saveShareImage(byte[] bytes) {
        FileGuider fileGuider = new FileGuider();
        fileGuider.setSpace(1);
        fileGuider.setImmutable(true);
        fileGuider.setFileName(SHARE_IMAGE_NAME);
        fileGuider.setMode(1);
        try {
            FileOutputStream fileOutputStreamOpenFileOutput = openFileOutput(fileGuider);
            fileOutputStreamOpenFileOutput.write(bytes);
            fileOutputStreamOpenFileOutput.flush();
            fileOutputStreamOpenFileOutput.close();
            return getFileAbsolutePath(fileGuider);
        } catch (Exception error11) {
            if (OKLog.D) {
                error11.printStackTrace();
                OKLog.d(TAG, " saveShareImage-->> " + error11.getMessage());
            }
            return null;
        }
    }

    public static boolean saveToSDCard(Directory directory, String text2, String text22) {
        return saveToSDCard(directory, text2, text22, 0);
    }

    public static boolean saveToSDCardWithType(Directory directory, String text2, byte[] bytes, int index) {
        if (bytes == null || bytes.length < 1 || TextUtils.isEmpty(text2) || directory == null) {
            return false;
        }
        if (OKLog.D) {
            OKLog.d(TAG, "saveToSDCardWithType phoneMemoryImageCacheNum:" + phoneMemoryImageCacheNum);
            OKLog.d(TAG, "saveToSDCardWithType sdCardImageCacheNum:" + sdCardImageCacheNum);
        }
        if (index == 1) {
            tryCleanImageDir(directory);
        }
        boolean zSaveToSDCard = saveToSDCard(directory, text2, bytes);
        if (OKLog.D) {
            OKLog.d(TAG, "saveToSDCardWithType result:" + zSaveToSDCard);
        }
        if (zSaveToSDCard && index - 1 == 0) {
            incrementImageNum(directory);
        }
        return zSaveToSDCard;
    }

    public static boolean saveToSDCard(Directory directory, String text2, String text22, int index) {
        if (text22 == null) {
            return false;
        }
        return saveToSDCard(directory, text2, text22.getBytes(), index);
    }

    public static boolean saveToSDCard(Directory directory, String text2, byte[] bytes) {
        if (bytes == null) {
            return false;
        }
        return saveToSDCard(directory, text2, bytes, 0);
    }

    public static boolean saveToSDCard(Directory directory, String text2, byte[] bytes, int index) throws Throwable {
        String text22;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (directory == null || TextUtils.isEmpty(text2) || bytes == null) {
            return false;
        }
        File file = new File(directory.getDir(), text2);
        try {
            try {
                try {
                    try {
                        if (index != 1) {
                            if (index == 2) {
                                text22 = FILE_MODE_WORLD_WRITEABLE;
                            }
                            fileOutputStream = null;
                            fileOutputStream2 = new FileOutputStream(file);
                            fileOutputStream2.write(bytes);
                            fileOutputStream2.close();
                            return true;
                        }
                        text22 = FILE_MODE_WORLD_READABLE;
                        fileOutputStream2.close();
                    } catch (IOException unused) {
                    }
                    fileOutputStream2.write(bytes);
                    return true;
                } catch (Exception error11) {
                    error5 = error11;
                    fileOutputStream = fileOutputStream2;
                    error5.printStackTrace();
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    return false;
                } catch (Throwable error2) {
                    error = error2;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused3) {
                        }
                    }
                    throw error;
                }
                fileOutputStream2 = new FileOutputStream(file);
            } catch (Exception error12) {
                error5 = error12;
            }
        } catch (Throwable error3) {
            error = error3;
        }
        chModFile(text22, file);
        fileOutputStream = null;
    }
}
