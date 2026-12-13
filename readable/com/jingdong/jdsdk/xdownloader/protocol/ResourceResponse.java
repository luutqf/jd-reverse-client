package com.jingdong.jdsdk.xdownloader.protocol;



/**
 * 逆向注释：`com/jingdong/jdsdk/xdownloader/protocol/ResourceResponse.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`ERROR_CANCEL_DOWNLOAD`、`ERROR_NORMAL`、`ERROR_VERSION_MISMATCH`、`FILE_SOURCE_DIFF`、`FILE_SOURCE_DIFF_FALLBACK_FULL`、`FILE_SOURCE_FULL`、`FILE_SOURCE_UNKNOWN`。
 *
 * <h3>成员方法（39 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>copy</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getCdnUrl</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getError</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getErrorCode</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getFileMd5</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getFilePath</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getFileSource</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getMissReason</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getResourceInfo</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getResourceInfoSource</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>getServerMd5</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>getZipType</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>hasDiffInfo</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>isDiffApplied</code></td><td>0</td></tr>
 * <tr><td>15</td><td>public</td><td><code>isDiffFallback</code></td><td>0</td></tr>
 * <tr><td>16</td><td>public</td><td><code>isHitCache</code></td><td>0</td></tr>
 * <tr><td>17</td><td>public</td><td><code>isNormalizedZip</code></td><td>0</td></tr>
 * <tr><td>18</td><td>public</td><td><code>isObsoleteResource</code></td><td>0</td></tr>
 * <tr><td>19</td><td>public</td><td><code>isRequesting</code></td><td>0</td></tr>
 * <tr><td>20</td><td>public</td><td><code>isSuccess</code></td><td>0</td></tr>
 * <tr><td>21</td><td>public</td><td><code>setCdnUrl</code></td><td>1</td></tr>
 * <tr><td>22</td><td>public</td><td><code>setDiffApplied</code></td><td>1</td></tr>
 * <tr><td>23</td><td>public</td><td><code>setDiffFallback</code></td><td>1</td></tr>
 * <tr><td>24</td><td>public</td><td><code>setError</code></td><td>1</td></tr>
 * <tr><td>25</td><td>public</td><td><code>setErrorCode</code></td><td>1</td></tr>
 * <tr><td>26</td><td>public</td><td><code>setFileMd5</code></td><td>1</td></tr>
 * <tr><td>27</td><td>public</td><td><code>setFilePath</code></td><td>1</td></tr>
 * <tr><td>28</td><td>public</td><td><code>setFileSource</code></td><td>1</td></tr>
 * <tr><td>29</td><td>public</td><td><code>setHasDiffInfo</code></td><td>1</td></tr>
 * <tr><td>30</td><td>public</td><td><code>setHitCache</code></td><td>1</td></tr>
 * <tr><td>31</td><td>public</td><td><code>setMissReason</code></td><td>1</td></tr>
 * <tr><td>32</td><td>public</td><td><code>setNormalizedZip</code></td><td>1</td></tr>
 * <tr><td>33</td><td>public</td><td><code>setObsoleteResource</code></td><td>1</td></tr>
 * <tr><td>34</td><td>public</td><td><code>setRequesting</code></td><td>1</td></tr>
 * <tr><td>35</td><td>public</td><td><code>setResourceInfo</code></td><td>1</td></tr>
 * <tr><td>36</td><td>public</td><td><code>setResourceInfoSource</code></td><td>1</td></tr>
 * <tr><td>37</td><td>public</td><td><code>setServerMd5</code></td><td>1</td></tr>
 * <tr><td>38</td><td>public</td><td><code>setSuccess</code></td><td>1</td></tr>
 * <tr><td>39</td><td>public</td><td><code>setZipType</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class ResourceResponse implements Cloneable {
    public static final int ERROR_CANCEL_DOWNLOAD = 1;
    public static final int ERROR_NORMAL = 0;
    public static final int ERROR_VERSION_MISMATCH = -1006;
    public static final int FILE_SOURCE_DIFF = 2;
    public static final int FILE_SOURCE_DIFF_FALLBACK_FULL = 3;
    public static final int FILE_SOURCE_FULL = 1;
    public static final int FILE_SOURCE_UNKNOWN = 0;
    private String cdnUrl;
    private boolean diffApplied;
    private boolean diffFallback;
    private Throwable error;
    private int errorCode;
    private String fileMd5;
    private String filePath;
    private int fileSource;
    private boolean hasDiffInfo;
    private boolean isHitCache;
    private boolean isNormalizedZip;
    private boolean isObsoleteResource;
    private boolean isRequesting;
    private boolean isSuccess;
    private String missReason;
    private TaskEntry resourceInfo;
    private String resourceInfoSource;
    private String serverMd5;
    private String zipType;

    public ResourceResponse() {
        this(false, false, null, null, null);
    }

    public ResourceResponse copy() {
        ResourceResponse resourceResponse = new ResourceResponse(this.isSuccess, this.isHitCache, this.cdnUrl, this.filePath, this.error);
        resourceResponse.isObsoleteResource = this.isObsoleteResource;
        resourceResponse.resourceInfo = this.resourceInfo;
        resourceResponse.resourceInfoSource = this.resourceInfoSource;
        resourceResponse.missReason = this.missReason;
        resourceResponse.errorCode = this.errorCode;
        resourceResponse.serverMd5 = this.serverMd5;
        resourceResponse.fileMd5 = this.fileMd5;
        resourceResponse.fileSource = this.fileSource;
        resourceResponse.diffApplied = this.diffApplied;
        resourceResponse.diffFallback = this.diffFallback;
        resourceResponse.zipType = this.zipType;
        resourceResponse.isNormalizedZip = this.isNormalizedZip;
        resourceResponse.hasDiffInfo = this.hasDiffInfo;
        resourceResponse.isRequesting = this.isRequesting;
        return resourceResponse;
    }

    public String getCdnUrl() {
        return this.cdnUrl;
    }

    public Throwable getError() {
        return this.error;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getFileMd5() {
        String text;
        String text2 = this.fileMd5;
        if (text2 != null && text2.length() > 0) {
            return this.fileMd5;
        }
        TaskEntry taskEntry = this.resourceInfo;
        if (taskEntry == null) {
            return null;
        }
        String text3 = taskEntry.fileMd5;
        if (text3 != null && text3.length() > 0) {
            return this.resourceInfo.fileMd5;
        }
        int index = this.fileSource;
        if (index == 0) {
            index = this.resourceInfo.fileSource;
        }
        if (index == 2 || !this.isSuccess || (text = this.filePath) == null || text.length() <= 0) {
            return null;
        }
        return this.resourceInfo.md5;
    }

    public String getFilePath() {
        return this.filePath;
    }

    public int getFileSource() {
        String text;
        TaskEntry taskEntry;
        int index;
        int index12 = this.fileSource;
        if (index12 != 0) {
            return index12;
        }
        boolean flag = this.isSuccess;
        if (!flag || (taskEntry = this.resourceInfo) == null || (index = taskEntry.fileSource) == 0) {
            return (!flag || (text = this.filePath) == null || text.length() <= 0) ? 0 : 1;
        }
        return index;
    }

    public String getMissReason() {
        return this.missReason;
    }

    public TaskEntry getResourceInfo() {
        String text;
        TaskEntry taskEntry = this.resourceInfo;
        if (taskEntry != null) {
            taskEntry.completeFileMetadata();
            if (this.isSuccess && (text = this.filePath) != null && text.length() > 0) {
                TaskEntry taskEntry2 = this.resourceInfo;
                taskEntry2.filePath = this.filePath;
                int index = taskEntry2.fileSource;
                if (index == 0) {
                    index = this.fileSource;
                }
                String text2 = taskEntry2.fileMd5;
                if ((text2 == null || text2.length() == 0) && index != 2) {
                    TaskEntry taskEntry3 = this.resourceInfo;
                    taskEntry3.fileMd5 = taskEntry3.md5;
                }
                TaskEntry taskEntry4 = this.resourceInfo;
                if (taskEntry4.fileSource == 0) {
                    if (index == 0) {
                        index = 1;
                    }
                    taskEntry4.fileSource = index;
                }
                taskEntry4.completeFileMetadata();
            }
        }
        return this.resourceInfo;
    }

    public String getResourceInfoSource() {
        return this.resourceInfoSource;
    }

    public String getServerMd5() {
        String text = this.serverMd5;
        if (text != null && text.length() > 0) {
            return this.serverMd5;
        }
        TaskEntry taskEntry = this.resourceInfo;
        if (taskEntry == null) {
            return null;
        }
        String text2 = taskEntry.serverMd5;
        return (text2 == null || text2.length() == 0) ? this.resourceInfo.md5 : this.resourceInfo.serverMd5;
    }

    public String getZipType() {
        String text = this.zipType;
        if (text != null) {
            return text;
        }
        TaskEntry taskEntry = this.resourceInfo;
        if (taskEntry == null) {
            return null;
        }
        return taskEntry.zipType;
    }

    public boolean hasDiffInfo() {
        return this.hasDiffInfo;
    }

    public boolean isDiffApplied() {
        TaskEntry taskEntry;
        return this.isSuccess && (this.diffApplied || ((taskEntry = this.resourceInfo) != null && taskEntry.isDiffApplied));
    }

    public boolean isDiffFallback() {
        TaskEntry taskEntry;
        return this.isSuccess && (this.diffFallback || ((taskEntry = this.resourceInfo) != null && taskEntry.isDiffFallback));
    }

    public boolean isHitCache() {
        return this.isHitCache;
    }

    public boolean isNormalizedZip() {
        TaskEntry taskEntry;
        return this.isSuccess && (this.isNormalizedZip || ((taskEntry = this.resourceInfo) != null && taskEntry.isNormalizedZip));
    }

    public boolean isObsoleteResource() {
        return this.isObsoleteResource;
    }

    public boolean isRequesting() {
        return this.isRequesting;
    }

    public boolean isSuccess() {
        return this.isSuccess;
    }

    public void setCdnUrl(String text) {
        this.cdnUrl = text;
    }

    public void setDiffApplied(boolean flag) {
        this.diffApplied = flag;
    }

    public void setDiffFallback(boolean flag) {
        this.diffFallback = flag;
    }

    public void setError(Throwable error2) {
        this.error = error2;
    }

    public void setErrorCode(int index) {
        this.errorCode = index;
    }

    public void setFileMd5(String text) {
        this.fileMd5 = text;
    }

    public void setFilePath(String text) {
        this.filePath = text;
    }

    public void setFileSource(int index) {
        this.fileSource = index;
    }

    public void setHasDiffInfo(boolean flag) {
        this.hasDiffInfo = flag;
    }

    public void setHitCache(boolean flag) {
        this.isHitCache = flag;
    }

    public void setMissReason(String text) {
        this.missReason = text;
    }

    public void setNormalizedZip(boolean flag) {
        this.isNormalizedZip = flag;
    }

    public void setObsoleteResource(boolean flag) {
        this.isObsoleteResource = flag;
    }

    public void setRequesting(boolean flag) {
        this.isRequesting = flag;
    }

    public void setResourceInfo(TaskEntry taskEntry) {
        this.resourceInfo = taskEntry;
    }

    public void setResourceInfoSource(String text) {
        this.resourceInfoSource = text;
    }

    public void setServerMd5(String text) {
        this.serverMd5 = text;
    }

    public void setSuccess(boolean flag) {
        this.isSuccess = flag;
    }

    public void setZipType(String text) {
        this.zipType = text;
    }

    public ResourceResponse(boolean flag, boolean flag12, String text, String text2, Throwable error2) {
        this.errorCode = 0;
        this.fileSource = 0;
        this.filePath = text2;
        this.error = error2;
        this.isSuccess = flag;
        this.isHitCache = flag12;
        this.cdnUrl = text;
    }
}
