package com.jingdong.common.utils;

import android.content.Context;
import android.media.SoundPool;
import com.jd.lib.un.global.theme.UnWidgetThemeController;

/**
 * 逆向注释：`com/jingdong/common/utils/UnSoundPlayer.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（7 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>load</code></td><td>3</td></tr>
 * <tr><td>2</td><td>public</td><td><code>pause</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>play</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>stop</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>load</code></td><td>2</td></tr>
 * <tr><td>6</td><td>public</td><td><code>play</code></td><td>3</td></tr>
 * <tr><td>7</td><td>public</td><td><code>play</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class UnSoundPlayer {
    private SoundPool soundPool;

    public UnSoundPlayer(int index) {
        this.soundPool = new SoundPool(index, 1, 5);
    }

    public UnSoundPlayer load(Context context, int index, int index12) {
        SoundPool soundPool = this.soundPool;
        if (soundPool == null) {
            return this;
        }
        soundPool.load(context, index, index12);
        return this;
    }

    public void pause(int index) {
        SoundPool soundPool = this.soundPool;
        if (soundPool == null) {
            return;
        }
        soundPool.pause(index);
    }

    public int play(int index) {
        return play(index, 0.5f, false);
    }

    public void stop(int index) {
        SoundPool soundPool = this.soundPool;
        if (soundPool == null) {
            return;
        }
        soundPool.stop(index);
    }

    public UnSoundPlayer(Context context, Integer... numArr) {
        if (context == null || numArr == null) {
            return;
        }
        this.soundPool = new SoundPool(numArr.length, 1, 5);
        int index = 0;
        while (index < numArr.length) {
            SoundPool soundPool = this.soundPool;
            int iIntValue = numArr[index].intValue();
            index++;
            soundPool.load(context, iIntValue, index);
        }
    }

    public UnSoundPlayer load(String text, int index) {
        SoundPool soundPool = this.soundPool;
        if (soundPool == null) {
            return this;
        }
        soundPool.load(text, index);
        return this;
    }

    public int play(int index, float floatValue11, boolean flag) {
        if (this.soundPool != null && UnWidgetThemeController.getInstance().isVoiceEnable()) {
            float floatValue12 = floatValue11 > 1.0f ? 1.0f : floatValue11;
            try {
                return this.soundPool.play(index, floatValue12, floatValue12, 1, flag ? 1 : 0, 1.0f);
            } catch (Exception unused) {
            }
        }
        return -1;
    }

    public UnSoundPlayer(String... strArr) {
        if (strArr == null) {
            return;
        }
        this.soundPool = new SoundPool(strArr.length, 1, 5);
        int index = 0;
        while (index < strArr.length) {
            SoundPool soundPool = this.soundPool;
            String text = strArr[index];
            index++;
            soundPool.load(text, index);
        }
    }

    public int play(int index, boolean flag) {
        return play(index, 0.5f, flag);
    }
}
