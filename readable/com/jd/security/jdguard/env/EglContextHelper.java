package com.jd.security.jdguard.env;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import androidx.annotation.RequiresApi;

/**
 * EGL 上下文辅助（原混淆类 {@code zs.c}，113 行，@RequiresApi(17)）。
 *
 * <p>JDG EVA 环境扫描的 **GPU/EGL 维度**（dim 15/16）：
 * 创建 EGL Display/Config/Context/Surface，供 GPU 信息采集（GL_RENDERER/GL_VENDOR 等）使用。
 *
 * <p>可读化说明：原字段 field75266/field75267/field75268、方法 a/b/c 已语义化。
 */
@RequiresApi(api = 17)
public class EglContextHelper {

    /** EGL 配置（原 field75266）。 */
    private EGLConfig eglConfig;

    /** EGL 上下文（原 field75267）。 */
    private EGLContext eglContext;

    /** EGL 显示（原 field75268）。 */
    private EGLDisplay eglDisplay;

    public EglContextHelper() {
        this(null, 2);
    }

    public EglContextHelper(EGLContext sharedContext, int flags) {
        this.eglDisplay = EGL14.eglGetDisplay(EGL14.EGL_DEFAULT_DISPLAY);
        if (EGL14.eglInitialize(this.eglDisplay, new int[2], 0, new int[2], 0)) {
            initConfig(sharedContext, flags);
        }
    }

    /** 创建上下文（原私有方法 a）：GLES 3 → 2 回退。 */
    private EGLContext createContext(EGLContext sharedContext, int version) {
        if (EGL14.eglGetError() != EGL14.EGL_SUCCESS) {
            return EGL14.EGL_NO_CONTEXT;
        }
        return EGL14.eglCreateContext(this.eglDisplay, this.eglConfig,
                sharedContext, new int[]{EGL14.EGL_CONTEXT_CLIENT_VERSION, version,
                        EGL14.EGL_NONE}, 0);
    }

    /** 初始化配置与上下文（原私有方法 b）：GLES 3 优先，失败回退 GLES 2。 */
    private void initConfig(EGLContext sharedContext, int flags) {
        if ((flags & 2) != 0) {
            this.eglConfig = chooseConfig(3);
            if (this.eglConfig != null) {
                this.eglContext = createContext(sharedContext, 3);
            }
        }
        if (this.eglContext == EGL14.EGL_NO_CONTEXT) {
            this.eglConfig = chooseConfig(2);
            if (this.eglConfig != null) {
                this.eglContext = createContext(sharedContext, 2);
            }
        }
    }

    /** 选择配置（原私有方法 f）。 */
    private EGLConfig chooseConfig(int version) {
        int[] attribs = {
                EGL14.EGL_RENDERABLE_TYPE,
                version == 3 ? EGL14.EGL_OPENGL_ES3_BIT : EGL14.EGL_OPENGL_ES2_BIT,
                EGL14.EGL_RED_SIZE, 8,
                EGL14.EGL_GREEN_SIZE, 8,
                EGL14.EGL_BLUE_SIZE, 8,
                EGL14.EGL_ALPHA_SIZE, 8,
                EGL14.EGL_DEPTH_SIZE, 0,
                EGL14.EGL_STENCIL_SIZE, 0,
                EGL14.EGL_NONE
        };
        EGLConfig[] configs = new EGLConfig[1];
        int[] count = new int[1];
        if (!EGL14.eglChooseConfig(this.eglDisplay, attribs, 0, configs, 0,
                configs.length, count, 0)) {
            return null;
        }
        return count[0] > 0 ? configs[0] : null;
    }

    /** 当前上下文（原方法 c）。 */
    public EGLContext getCurrent() {
        return this.eglContext;
    }

    /** 当前显示（原方法 d）。 */
    public EGLDisplay getCurrent2() {
        return this.eglDisplay;
    }

    /** 当前配置（原方法 e）。 */
    public EGLConfig getCurrentConfig() {
        return this.eglConfig;
    }

    /** 创建离屏 Surface（原方法 a(EGLContext) 语义）。 */
    public EGLSurface createPbufferSurface(int width, int height) {
        int[] attribs = {
                EGL14.EGL_WIDTH, width,
                EGL14.EGL_HEIGHT, height,
                EGL14.EGL_NONE
        };
        return EGL14.eglCreatePbufferSurface(this.eglDisplay, this.eglConfig,
                attribs, 0);
    }

    /** 释放（原方法 g 语义）。 */
    public void release() {
        if (this.eglContext != EGL14.EGL_NO_CONTEXT) {
            EGL14.eglDestroyContext(this.eglDisplay, this.eglContext);
            this.eglContext = EGL14.EGL_NO_CONTEXT;
        }
        if (this.eglDisplay != EGL14.EGL_NO_DISPLAY) {
            EGL14.eglTerminate(this.eglDisplay);
            this.eglDisplay = EGL14.EGL_NO_DISPLAY;
        }
    }
}
