package com.jingdong.common.utils.adapter;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import com.jingdong.common.utils.SimpleBeanAdapter;
import com.jingdong.common.utils.SimpleSubViewBinder;
import com.jingdong.common.utils.SubViewBinder;
import com.jingdong.jdsdk.utils.cache.GlobalImageCache;
import com.jingdong.sdk.oklog.OKLog;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/**
 * 逆向注释：`com/jingdong/common/utils/adapter/MyBitmapDrawable.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（23 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>draw</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>gc</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getChangingConfigurations</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getGravity</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getIntrinsicHeight</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getIntrinsicWidth</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getOpacity</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getTileModeX</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getTileModeY</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>inflate</code></td><td>3</td></tr>
 * <tr><td>11</td><td>public</td><td><code>mutate</code></td><td>0</td></tr>
 * <tr><td>12</td><td>protected</td><td><code>onBoundsChange</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>setAlpha</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>setAntiAlias</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>setColorFilter</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>setDither</code></td><td>1</td></tr>
 * <tr><td>17</td><td>public</td><td><code>setFilterBitmap</code></td><td>1</td></tr>
 * <tr><td>18</td><td>public</td><td><code>setGravity</code></td><td>1</td></tr>
 * <tr><td>19</td><td>public</td><td><code>setTargetDensity</code></td><td>1</td></tr>
 * <tr><td>20</td><td>public</td><td><code>setTileModeX</code></td><td>1</td></tr>
 * <tr><td>21</td><td>public</td><td><code>setTileModeXY</code></td><td>2</td></tr>
 * <tr><td>22</td><td>public</td><td><code>setTargetDensity</code></td><td>1</td></tr>
 * <tr><td>23</td><td>public</td><td><code>setTargetDensity</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class MyBitmapDrawable extends BitmapDrawable {
    private GlobalImageCache.BitmapDigest digest;
    private boolean isGc;
    private SimpleBeanAdapter.SubViewHolder subViewHolder;

    public MyBitmapDrawable(Resources resources, SimpleBeanAdapter.SubViewHolder subViewHolder, GlobalImageCache.BitmapDigest bitmapDigest, Bitmap bitmap) {
        super(resources, bitmap);
        this.subViewHolder = subViewHolder;
        this.digest = bitmapDigest;
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        try {
            super.draw(canvas);
            if (OKLog.D) {
                OKLog.d(MyBitmapDrawable.class.getSimpleName(), "draw() position=" + this.subViewHolder.getPosition() + " super.draw() -->> ");
            }
        } catch (Throwable unused) {
            if (getBitmap() == null || !getBitmap().isRecycled()) {
                return;
            }
            if (this.isGc) {
                if (OKLog.D) {
                    OKLog.d(MyBitmapDrawable.class.getSimpleName(), "draw() isGc -->> ");
                    return;
                }
                return;
            }
            if (OKLog.D) {
                OKLog.d(MyBitmapDrawable.class.getSimpleName(), "draw() position=" + this.subViewHolder.getPosition() + " isRecycled -->> ");
            }
            SubViewBinder viewBinder = this.subViewHolder.getAdapter().getViewBinder();
            if (viewBinder instanceof SimpleSubViewBinder) {
                SimpleImageProcessor simpleImageProcessor = ((SimpleSubViewBinder) viewBinder).getSimpleImageProcessor();
                GlobalImageCache.ImageState imageState = GlobalImageCache.getImageState(this.digest);
                imageState.none();
                simpleImageProcessor.show(this.subViewHolder, imageState);
                gc();
            }
        }
    }

    public void gc() {
        this.subViewHolder = null;
        this.digest = null;
        this.isGc = true;
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return super.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.BitmapDrawable
    public int getGravity() {
        return super.getGravity();
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return super.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return super.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public int getOpacity() {
        return super.getOpacity();
    }

    @Override // android.graphics.drawable.BitmapDrawable
    public Shader.TileMode getTileModeX() {
        return super.getTileModeX();
    }

    @Override // android.graphics.drawable.BitmapDrawable
    public Shader.TileMode getTileModeY() {
        return super.getTileModeY();
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        super.inflate(resources, xmlPullParser, attributeSet);
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public Drawable mutate() {
        return super.mutate();
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void setAlpha(int index) {
        super.setAlpha(index);
    }

    @Override // android.graphics.drawable.BitmapDrawable
    public void setAntiAlias(boolean flag) {
        super.setAntiAlias(flag);
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void setDither(boolean flag) {
        super.setDither(flag);
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean flag) {
        super.setFilterBitmap(flag);
    }

    @Override // android.graphics.drawable.BitmapDrawable
    public void setGravity(int index) {
        super.setGravity(index);
    }

    @Override // android.graphics.drawable.BitmapDrawable
    public void setTargetDensity(int index) {
        super.setTargetDensity(index);
    }

    @Override // android.graphics.drawable.BitmapDrawable
    public void setTileModeX(Shader.TileMode tileMode) {
        super.setTileModeX(tileMode);
    }

    @Override // android.graphics.drawable.BitmapDrawable
    public void setTileModeXY(Shader.TileMode tileMode, Shader.TileMode tileMode2) {
        super.setTileModeXY(tileMode, tileMode2);
    }

    @Override // android.graphics.drawable.BitmapDrawable
    public void setTargetDensity(Canvas canvas) {
        super.setTargetDensity(canvas);
    }

    @Override // android.graphics.drawable.BitmapDrawable
    public void setTargetDensity(DisplayMetrics displayMetrics) {
        super.setTargetDensity(displayMetrics);
    }
}
