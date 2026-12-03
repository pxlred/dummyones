package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yd6 extends HandlerThread implements Handler.Callback {
    public cc2 X;
    public Handler Y;
    public Error Z;
    public RuntimeException h0;
    public zd6 i0;

    public final void a(int i) throws k43 {
        EGLSurface eGLSurfaceEglCreatePbufferSurface;
        this.X.getClass();
        cc2 cc2Var = this.X;
        int[] iArr = cc2Var.Y;
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        k75.s("eglGetDisplay failed", eGLDisplayEglGetDisplay != null);
        int[] iArr2 = new int[2];
        k75.s("eglInitialize failed", EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr2, 0, iArr2, 1));
        cc2Var.Z = eGLDisplayEglGetDisplay;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr3 = new int[1];
        boolean zEglChooseConfig = EGL14.eglChooseConfig(eGLDisplayEglGetDisplay, cc2.k0, 0, eGLConfigArr, 0, 1, iArr3, 0);
        boolean z = zEglChooseConfig && iArr3[0] > 0 && eGLConfigArr[0] != null;
        Object[] objArr = {Boolean.valueOf(zEglChooseConfig), Integer.valueOf(iArr3[0]), eGLConfigArr[0]};
        String str = ao9.a;
        k75.s(String.format(Locale.US, "eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", objArr), z);
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(cc2Var.Z, eGLConfig, EGL14.EGL_NO_CONTEXT, i == 0 ? new int[]{12440, 2, 12344} : new int[]{12440, 2, 12992, 1, 12344}, 0);
        k75.s("eglCreateContext failed", eGLContextEglCreateContext != null);
        cc2Var.h0 = eGLContextEglCreateContext;
        EGLDisplay eGLDisplay = cc2Var.Z;
        if (i == 1) {
            eGLSurfaceEglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
        } else {
            eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, i == 2 ? new int[]{12375, 1, 12374, 1, 12992, 1, 12344} : new int[]{12375, 1, 12374, 1, 12344}, 0);
            k75.s("eglCreatePbufferSurface failed", eGLSurfaceEglCreatePbufferSurface != null);
        }
        k75.s("eglMakeCurrent failed", EGL14.eglMakeCurrent(eGLDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext));
        cc2Var.i0 = eGLSurfaceEglCreatePbufferSurface;
        GLES20.glGenTextures(1, iArr, 0);
        k75.r();
        SurfaceTexture surfaceTexture = new SurfaceTexture(iArr[0]);
        cc2Var.j0 = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(cc2Var);
        SurfaceTexture surfaceTexture2 = this.X.j0;
        surfaceTexture2.getClass();
        this.i0 = new zd6(this, surfaceTexture2, i != 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b() {
        this.X.getClass();
        cc2 cc2Var = this.X;
        cc2Var.X.removeCallbacks(cc2Var);
        try {
            SurfaceTexture surfaceTexture = cc2Var.j0;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                GLES20.glDeleteTextures(1, cc2Var.Y, 0);
            }
        } finally {
            EGLDisplay eGLDisplay = cc2Var.Z;
            if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                EGLDisplay eGLDisplay2 = cc2Var.Z;
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface2 = cc2Var.i0;
            if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(cc2Var.Z, cc2Var.i0);
            }
            EGLContext eGLContext = cc2Var.h0;
            if (eGLContext != null) {
                EGL14.eglDestroyContext(cc2Var.Z, eGLContext);
            }
            EGL14.eglReleaseThread();
            EGLDisplay eGLDisplay3 = cc2Var.Z;
            if (eGLDisplay3 != null && !eGLDisplay3.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglTerminate(cc2Var.Z);
            }
            cc2Var.Z = null;
            cc2Var.h0 = null;
            cc2Var.i0 = null;
            cc2Var.j0 = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        try {
            if (i == 1) {
                try {
                    a(message.arg1);
                    synchronized (this) {
                        notify();
                    }
                    return true;
                } catch (Error e) {
                    r55.N("PlaceholderSurface", "Failed to initialize placeholder surface", e);
                    this.Z = e;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e2) {
                    r55.N("PlaceholderSurface", "Failed to initialize placeholder surface", e2);
                    this.h0 = e2;
                    synchronized (this) {
                        notify();
                    }
                } catch (k43 e3) {
                    r55.N("PlaceholderSurface", "Failed to initialize placeholder surface", e3);
                    this.h0 = new IllegalStateException(e3);
                    synchronized (this) {
                        notify();
                    }
                }
            } else if (i == 2) {
                try {
                    b();
                    return true;
                } catch (Throwable th) {
                    try {
                        r55.N("PlaceholderSurface", "Failed to release placeholder surface", th);
                        return true;
                    } finally {
                        quit();
                    }
                }
            }
            return true;
        } catch (Throwable th2) {
            synchronized (this) {
                notify();
                throw th2;
            }
        }
    }
}
