package com.jingdong.common.utils;

import android.content.Context;
import androidx.annotation.NonNull;

/**
 * 逆向注释：`com/jingdong/common/utils/UnRefreshSoundPlay.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getInstance</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>playRefreshEnd</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>playRefreshStart</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class UnRefreshSoundPlay {
    private static UnRefreshSoundPlay play;
    private UnSoundPlayer soundPlayer;

    private UnRefreshSoundPlay(@NonNull Context context) {
    }

    public static UnRefreshSoundPlay getInstance(Context context) {
        UnRefreshSoundPlay unRefreshSoundPlay;
        UnRefreshSoundPlay unRefreshSoundPlay2 = play;
        if (unRefreshSoundPlay2 != null) {
            return unRefreshSoundPlay2;
        }
        synchronized (UnRefreshSoundPlay.class) {
            try {
                if (play == null) {
                    play = new UnRefreshSoundPlay(context);
                }
                unRefreshSoundPlay = play;
            } catch (Throwable error2) {
                throw error2;
            }
        }
        return unRefreshSoundPlay;
    }

    public void playRefreshEnd() {
        UnSoundPlayer unSoundPlayer = this.soundPlayer;
        if (unSoundPlayer != null) {
            unSoundPlayer.play(2);
        }
    }

    public void playRefreshStart() {
        UnSoundPlayer unSoundPlayer = this.soundPlayer;
        if (unSoundPlayer != null) {
            unSoundPlayer.play(1);
        }
    }
}
