package com.jingdong.jdsdk.network.toolbox;



/**
 * 逆向注释：`com/jingdong/jdsdk/network/toolbox/FileGuider.java`
 *
 * <p>模块：JD SDK 网络工具箱。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（18 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getAvailableSize</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getChildDirName</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getChildSndDirName</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getFileName</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getInternalType</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getMode</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getSpace</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getTotalSize</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>isImmutable</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>setAvailableSize</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>setChildDirName</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>setChildSndDirName</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>setFileName</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>setImmutable</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>setInternalType</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>setMode</code></td><td>1</td></tr>
 * <tr><td>17</td><td>public</td><td><code>setSpace</code></td><td>1</td></tr>
 * <tr><td>18</td><td>public</td><td><code>setTotalSize</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class FileGuider {
    private long availableSize;
    private String childDirName;
    private String childSndDirName;
    private String fileName;
    private boolean immutable;
    private int internalType;
    private int mode;
    private int space;
    private long totalSize;

    public long getAvailableSize() {
        return this.availableSize;
    }

    public String getChildDirName() {
        return this.childDirName;
    }

    public String getChildSndDirName() {
        return this.childSndDirName;
    }

    public String getFileName() {
        return this.fileName;
    }

    public int getInternalType() {
        return this.internalType;
    }

    public int getMode() {
        return this.mode;
    }

    public int getSpace() {
        return this.space;
    }

    public long getTotalSize() {
        return this.totalSize;
    }

    public boolean isImmutable() {
        return this.immutable;
    }

    public void setAvailableSize(long value) {
        this.availableSize = value;
    }

    public void setChildDirName(String text) {
        this.childDirName = text;
    }

    public void setChildSndDirName(String text) {
        this.childSndDirName = text;
    }

    public void setFileName(String text) {
        this.fileName = text;
    }

    public void setImmutable(boolean flag) {
        this.immutable = flag;
    }

    public void setInternalType(int index) {
        this.internalType = index;
    }

    public void setMode(int index) {
        this.mode = index;
    }

    public void setSpace(int index) {
        this.space = index;
    }

    public void setTotalSize(long value) {
        this.totalSize = value;
    }
}
