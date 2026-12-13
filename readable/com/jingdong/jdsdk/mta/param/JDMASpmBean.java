package com.jingdong.jdsdk.mta.param;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;

/**
 * 逆向注释：`com/jingdong/jdsdk/mta/param/JDMASpmBean.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（12 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>build</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>setBiz_type</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>setEventId</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>setPageId</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>setScene</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>setScm</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getBiz_type</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getEventId</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getPageId</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getScene</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>getScm</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>getSpm</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDMASpmBean {
    private String biz_type;
    private String eventId;
    private String pageId;
    private String scene;
    private String scm;
    private String spm;

    public static class Builder {
        private String spm;
        private String scm = "";
        private String biz_type = "";
        private String scene = "";
        private String eventId = "";
        private String pageId = "";

        public Builder(@NonNull String text) {
            this.spm = text;
        }

        public JDMASpmBean build() {
            return new JDMASpmBean(this);
        }

        public Builder setBiz_type(String text) {
            this.biz_type = text;
            return this;
        }

        public Builder setEventId(String text) {
            this.eventId = text;
            return this;
        }

        public Builder setPageId(String text) {
            this.pageId = text;
            return this;
        }

        public Builder setScene(String text) {
            this.scene = text;
            return this;
        }

        public Builder setScm(String text) {
            this.scm = text;
            return this;
        }
    }

    private JDMASpmBean(Builder builder) {
        this.spm = "";
        this.scm = "";
        this.biz_type = "";
        this.scene = "";
        this.eventId = "";
        this.pageId = "";
        this.spm = builder.spm;
        this.scm = builder.scm;
        this.pageId = builder.pageId;
        this.eventId = builder.eventId;
        this.biz_type = builder.biz_type;
        this.scene = builder.scene;
    }

    public String getBiz_type() {
        return this.biz_type;
    }

    public String getEventId() {
        return this.eventId;
    }

    public String getPageId() {
        return this.pageId;
    }

    public String getScene() {
        return this.scene;
    }

    public String getScm() {
        return this.scm;
    }

    public String getSpm() {
        return this.spm;
    }
}
