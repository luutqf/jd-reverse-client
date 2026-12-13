package com.jingdong.jdsdk.utils.cache;

import android.graphics.Bitmap;
import com.facebook.common.logging.FLog;
import com.jingdong.JdImageToolKit;
import com.novoda.imageloader.core.cache.LruBitmapCache;
import java.util.HashMap;
import java.util.Map;

/**
 * 逆向注释：`com/jingdong/jdsdk/utils/cache/GlobalImageCache.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`STATE_FAILURE`、`STATE_LOADING`、`STATE_NONE`、`STATE_SUCCESS`。
 *
 * <h3>成员方法（31 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>equals</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getCustom</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getHeight</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getMoreParameter</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getPosition</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getRound</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getUrl</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getWidth</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>hashCode</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>isAllowRecycle</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>isLarge</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>putMoreParameter</code></td><td>2</td></tr>
 * <tr><td>13</td><td>public</td><td><code>setAllowRecycle</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>setCustom</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>setHeight</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>setLarge</code></td><td>1</td></tr>
 * <tr><td>17</td><td>public</td><td><code>setPosition</code></td><td>1</td></tr>
 * <tr><td>18</td><td>public</td><td><code>setRound</code></td><td>1</td></tr>
 * <tr><td>19</td><td>public</td><td><code>setUrl</code></td><td>1</td></tr>
 * <tr><td>20</td><td>public</td><td><code>setWidth</code></td><td>1</td></tr>
 * <tr><td>21</td><td>public</td><td><code>failure</code></td><td>0</td></tr>
 * <tr><td>22</td><td>public</td><td><code>getBitmap</code></td><td>0</td></tr>
 * <tr><td>23</td><td>public</td><td><code>getState</code></td><td>0</td></tr>
 * <tr><td>24</td><td>public</td><td><code>loading</code></td><td>0</td></tr>
 * <tr><td>25</td><td>public</td><td><code>none</code></td><td>0</td></tr>
 * <tr><td>26</td><td>public</td><td><code>success</code></td><td>1</td></tr>
 * <tr><td>27</td><td>public</td><td><code>toString</code></td><td>0</td></tr>
 * <tr><td>28</td><td>public</td><td><code>getBitmapDigest</code></td><td>1</td></tr>
 * <tr><td>29</td><td>public</td><td><code>getImageState</code></td><td>1</td></tr>
 * <tr><td>30</td><td>public</td><td><code>getLruBitmapCache</code></td><td>0</td></tr>
 * <tr><td>31</td><td>public</td><td><code>remove</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class GlobalImageCache {
    public static final int STATE_FAILURE = 2;
    public static final int STATE_LOADING = 1;
    public static final int STATE_NONE = 0;
    public static final int STATE_SUCCESS = 3;
    private static LruBitmapCache lruBitmapCache;
    private static final Map<BitmapDigest, ImageState> imageMap = new HashMap();
    private static final Map<ImageState, BitmapDigest> digestMap = new HashMap();

    public static class BitmapDigest {
        private String custom;
        private int height;
        private Map<String, Object> moreParameter;
        private int position;
        private int round;
        private String url;
        private int width;
        private boolean allowRecycle = true;
        private boolean large = false;

        public BitmapDigest(String text) {
            this.url = text;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            BitmapDigest bitmapDigest = (BitmapDigest) obj;
            if (this.allowRecycle != bitmapDigest.allowRecycle) {
                return false;
            }
            String text = this.custom;
            if (text == null) {
                if (bitmapDigest.custom != null) {
                    return false;
                }
            } else if (!text.equals(bitmapDigest.custom)) {
                return false;
            }
            if (this.height != bitmapDigest.height || this.position != bitmapDigest.position || this.round != bitmapDigest.round) {
                return false;
            }
            String text2 = this.url;
            if (text2 == null) {
                if (bitmapDigest.url != null) {
                    return false;
                }
            } else if (!text2.equals(bitmapDigest.url)) {
                return false;
            }
            return this.width == bitmapDigest.width;
        }

        public String getCustom() {
            return this.custom;
        }

        public int getHeight() {
            return this.height;
        }

        public Object getMoreParameter(String text) {
            Map<String, Object> map = this.moreParameter;
            if (map == null) {
                return null;
            }
            return map.get(text);
        }

        public int getPosition() {
            return this.position;
        }

        public int getRound() {
            return this.round;
        }

        public String getUrl() {
            return this.url;
        }

        public int getWidth() {
            return this.width;
        }

        public int hashCode() {
            int index = ((this.allowRecycle ? 1231 : 1237) + 31) * 31;
            String text = this.custom;
            int iHashCode = (((((((index + (text == null ? 0 : text.hashCode())) * 31) + this.height) * 31) + this.position) * 31) + this.round) * 31;
            String text2 = this.url;
            return ((iHashCode + (text2 != null ? text2.hashCode() : 0)) * 31) + this.width;
        }

        public boolean isAllowRecycle() {
            return this.allowRecycle;
        }

        public boolean isLarge() {
            return this.large;
        }

        public void putMoreParameter(String text, Object obj) {
            if (this.moreParameter == null) {
                this.moreParameter = new HashMap();
            }
            this.moreParameter.put(text, obj);
        }

        public void setAllowRecycle(boolean flag) {
            this.allowRecycle = flag;
        }

        public void setCustom(String text) {
            this.custom = text;
        }

        public void setHeight(int index) {
            this.height = index;
        }

        public void setLarge(boolean flag) {
            this.large = flag;
        }

        public void setPosition(int index) {
            this.position = index;
        }

        public void setRound(int index) {
            this.round = index;
        }

        public void setUrl(String text) {
            this.url = text;
        }

        public void setWidth(int index) {
            this.width = index;
        }
    }

    public static class ImageState {
        private int mState = 0;

        public void failure() {
            this.mState = 2;
        }

        public Bitmap getBitmap() {
            BitmapDigest bitmapDigest = GlobalImageCache.getBitmapDigest(this);
            if (bitmapDigest != null) {
                return GlobalImageCache.getLruBitmapCache().get(bitmapDigest);
            }
            return null;
        }

        public int getState() {
            if (this.mState == 3 && getBitmap() == null) {
                this.mState = 0;
            }
            return this.mState;
        }

        public void loading() {
            FLog.d(GlobalImageCache.class.getName(), "loading() -->> ");
            this.mState = 1;
        }

        public void none() {
            this.mState = 0;
        }

        public void success(Bitmap bitmap) {
            FLog.d(GlobalImageCache.class.getName(), "success() b -->> " + bitmap);
            try {
                GlobalImageCache.getLruBitmapCache().put(GlobalImageCache.getBitmapDigest(this), bitmap);
                this.mState = 3;
            } catch (NullPointerException error11) {
                FLog.e((Class<?>) GlobalImageCache.class, error11.toString());
                failure();
            }
        }

        public String toString() {
            return "ImageState [bitmap=" + getBitmap() + ", mState=" + this.mState + "]";
        }
    }

    public static BitmapDigest getBitmapDigest(ImageState imageState) {
        return digestMap.get(imageState);
    }

    public static synchronized ImageState getImageState(BitmapDigest bitmapDigest) {
        ImageState imageState;
        Map<BitmapDigest, ImageState> map = imageMap;
        imageState = map.get(bitmapDigest);
        if (imageState == null) {
            imageState = new ImageState();
            map.put(bitmapDigest, imageState);
            digestMap.put(imageState, bitmapDigest);
        }
        return imageState;
    }

    public static synchronized LruBitmapCache getLruBitmapCache() {
        try {
            if (lruBitmapCache == null) {
                lruBitmapCache = new LruBitmapCache(JdImageToolKit.getContext(), 30);
            }
        } catch (Throwable error2) {
            throw error2;
        }
        return lruBitmapCache;
    }

    public static void remove(BitmapDigest bitmapDigest) {
        FLog.d(GlobalImageCache.class.getName(), "remove() bitmapDigest -->> " + bitmapDigest);
        digestMap.remove(imageMap.remove(bitmapDigest));
    }
}
