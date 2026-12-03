package defpackage;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class x06 {
    public Thread c;
    public EGLConfig g;
    public Surface i;
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final HashMap b = new HashMap();
    public EGLDisplay d = EGL14.EGL_NO_DISPLAY;
    public EGLContext e = EGL14.EGL_NO_CONTEXT;
    public int[] f = v23.a;
    public EGLSurface h = EGL14.EGL_NO_SURFACE;
    public Map j = Collections.EMPTY_MAP;
    public t23 k = null;
    public s23 l = s23.X;
    public int m = -1;

    public final void a(sb2 sb2Var, p30 p30Var) {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        this.d = eGLDisplayEglGetDisplay;
        if (Objects.equals(eGLDisplayEglGetDisplay, EGL14.EGL_NO_DISPLAY)) {
            qi0.p("Unable to get EGL14 display");
            return;
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(this.d, iArr, 0, iArr, 1)) {
            this.d = EGL14.EGL_NO_DISPLAY;
            qi0.p("Unable to initialize EGL14");
            return;
        }
        if (p30Var != null) {
            p30Var.b = iArr[0] + "." + iArr[1];
        }
        int i = sb2Var.a() ? 10 : 8;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!EGL14.eglChooseConfig(this.d, new int[]{12324, i, 12323, i, 12322, i, 12321, sb2Var.a() ? 2 : 8, 12325, 0, 12326, 0, 12352, sb2Var.a() ? 64 : 4, 12610, sb2Var.a() ? -1 : 1, 12339, 5, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            qi0.p("Unable to find a suitable EGLConfig");
            return;
        }
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(this.d, eGLConfig, EGL14.EGL_NO_CONTEXT, new int[]{12440, sb2Var.a() ? 3 : 2, 12344}, 0);
        v23.a("eglCreateContext");
        this.g = eGLConfig;
        this.e = eGLContextEglCreateContext;
        int[] iArr2 = new int[1];
        EGL14.eglQueryContext(this.d, eGLContextEglCreateContext, 12440, iArr2, 0);
        Log.d("OpenGlRenderer", "EGLContext created, client version " + iArr2[0]);
    }

    public final v30 b(Surface surface) {
        try {
            EGLDisplay eGLDisplay = this.d;
            EGLConfig eGLConfig = this.g;
            Objects.requireNonNull(eGLConfig);
            EGLSurface eGLSurfaceI = v23.i(eGLDisplay, eGLConfig, surface, this.f);
            EGLDisplay eGLDisplay2 = this.d;
            int[] iArr = new int[1];
            EGL14.eglQuerySurface(eGLDisplay2, eGLSurfaceI, 12375, iArr, 0);
            int i = iArr[0];
            int[] iArr2 = new int[1];
            EGL14.eglQuerySurface(eGLDisplay2, eGLSurfaceI, 12374, iArr2, 0);
            Size size = new Size(i, iArr2[0]);
            return new v30(eGLSurfaceI, size.getWidth(), size.getHeight());
        } catch (IllegalArgumentException | IllegalStateException e) {
            o32.f0("OpenGlRenderer", "Failed to create EGL surface: " + e.getMessage(), e);
            return null;
        }
    }

    public final void c() {
        EGLDisplay eGLDisplay = this.d;
        EGLConfig eGLConfig = this.g;
        Objects.requireNonNull(eGLConfig);
        int[] iArr = v23.a;
        EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, new int[]{12375, 1, 12374, 1, 12344}, 0);
        v23.a("eglCreatePbufferSurface");
        if (eGLSurfaceEglCreatePbufferSurface != null) {
            this.h = eGLSurfaceEglCreatePbufferSurface;
        } else {
            qi0.p("surface was null");
        }
    }

    public final h76 d(sb2 sb2Var) {
        v23.d(this.a, false);
        try {
            a(sb2Var, null);
            c();
            f(this.h);
            String strGlGetString = GLES20.glGetString(7939);
            String strEglQueryString = EGL14.eglQueryString(this.d, 12373);
            if (strGlGetString == null) {
                strGlGetString = "";
            }
            if (strEglQueryString == null) {
                strEglQueryString = "";
            }
            return new h76(strGlGetString, strEglQueryString);
        } catch (IllegalStateException e) {
            o32.f0("OpenGlRenderer", "Failed to get GL or EGL extensions: " + e.getMessage(), e);
            return new h76("", "");
        } finally {
            i();
        }
    }

    public final q30 e(sb2 sb2Var, boolean z) {
        Map map = Collections.EMPTY_MAP;
        AtomicBoolean atomicBoolean = this.a;
        v23.d(atomicBoolean, false);
        p30 p30Var = new p30();
        p30Var.a = "0.0";
        p30Var.b = "0.0";
        p30Var.c = "";
        p30Var.d = "";
        try {
            if (sb2Var.a()) {
                h76 h76VarD = d(sb2Var);
                String str = (String) h76VarD.a;
                str.getClass();
                String str2 = (String) h76VarD.b;
                str2.getClass();
                if (!str.contains("GL_EXT_YUV_target")) {
                    o32.e0("OpenGlRenderer", "Device does not support GL_EXT_YUV_target. Fallback to SDR.");
                    sb2Var = sb2.d;
                }
                this.f = v23.f(str2, sb2Var);
                p30Var.c = str;
                p30Var.d = str2;
            }
            a(sb2Var, p30Var);
            c();
            f(this.h);
            p30Var.a = v23.j();
            this.j = v23.g(sb2Var, z);
            int iH = v23.h();
            this.m = iH;
            l(iH);
            this.c = Thread.currentThread();
            atomicBoolean.set(true);
            if ("".isEmpty()) {
                return new q30(p30Var.a, p30Var.b, p30Var.c, p30Var.d);
            }
            qi0.p("Missing required properties:".concat(""));
            return null;
        } catch (IllegalArgumentException e) {
            e = e;
            i();
            throw e;
        } catch (IllegalStateException e2) {
            e = e2;
            i();
            throw e;
        }
    }

    public final void f(EGLSurface eGLSurface) {
        this.d.getClass();
        this.e.getClass();
        if (EGL14.eglMakeCurrent(this.d, eGLSurface, eGLSurface, this.e)) {
            return;
        }
        qi0.p("eglMakeCurrent failed");
    }

    public final void g(Surface surface) {
        v23.d(this.a, true);
        v23.c(this.c);
        HashMap map = this.b;
        if (map.containsKey(surface)) {
            return;
        }
        map.put(surface, v23.e);
    }

    public void h() {
        if (this.a.getAndSet(false)) {
            v23.c(this.c);
            i();
        }
    }

    public final void i() {
        Iterator it = this.j.values().iterator();
        while (it.hasNext()) {
            GLES20.glDeleteProgram(((t23) it.next()).a);
        }
        this.j = Collections.EMPTY_MAP;
        this.k = null;
        if (!Objects.equals(this.d, EGL14.EGL_NO_DISPLAY)) {
            EGLDisplay eGLDisplay = this.d;
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            HashMap map = this.b;
            for (v30 v30Var : map.values()) {
                if (!Objects.equals(v30Var.a, EGL14.EGL_NO_SURFACE) && !EGL14.eglDestroySurface(this.d, v30Var.a)) {
                    try {
                        v23.a("eglDestroySurface");
                    } catch (IllegalStateException e) {
                        o32.E("GLUtils", e.toString(), e);
                    }
                }
            }
            map.clear();
            if (!Objects.equals(this.h, EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.d, this.h);
                this.h = EGL14.EGL_NO_SURFACE;
            }
            if (!Objects.equals(this.e, EGL14.EGL_NO_CONTEXT)) {
                EGL14.eglDestroyContext(this.d, this.e);
                this.e = EGL14.EGL_NO_CONTEXT;
            }
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(this.d);
            this.d = EGL14.EGL_NO_DISPLAY;
        }
        this.g = null;
        this.m = -1;
        this.l = s23.X;
        this.i = null;
        this.c = null;
    }

    public final void j(Surface surface, boolean z) {
        if (this.i == surface) {
            this.i = null;
            f(this.h);
        }
        HashMap map = this.b;
        v30 v30Var = z ? (v30) map.remove(surface) : (v30) map.put(surface, v23.e);
        if (v30Var == null || v30Var == v23.e) {
            return;
        }
        try {
            EGL14.eglDestroySurface(this.d, v30Var.a);
        } catch (RuntimeException e) {
            o32.f0("OpenGlRenderer", "Failed to destroy EGL surface: " + e.getMessage(), e);
        }
    }

    public final void k(long j, float[] fArr, Surface surface) {
        v23.d(this.a, true);
        v23.c(this.c);
        HashMap map = this.b;
        d6.w("The surface is not registered.", map.containsKey(surface));
        v30 v30VarB = (v30) map.get(surface);
        Objects.requireNonNull(v30VarB);
        if (v30VarB == v23.e) {
            v30VarB = b(surface);
            if (v30VarB == null) {
                return;
            } else {
                map.put(surface, v30VarB);
            }
        }
        int i = v30VarB.c;
        int i2 = v30VarB.b;
        EGLSurface eGLSurface = v30VarB.a;
        if (surface != this.i) {
            f(eGLSurface);
            this.i = surface;
            GLES20.glViewport(0, 0, i2, i);
            GLES20.glScissor(0, 0, i2, i);
        }
        t23 t23Var = this.k;
        t23Var.getClass();
        if (t23Var instanceof u23) {
            GLES20.glUniformMatrix4fv(((u23) t23Var).k, 1, false, fArr, 0);
            v23.b("glUniformMatrix4fv");
        }
        GLES20.glDrawArrays(5, 0, 4);
        v23.b("glDrawArrays");
        EGLExt.eglPresentationTimeANDROID(this.d, eGLSurface, j);
        if (EGL14.eglSwapBuffers(this.d, eGLSurface)) {
            return;
        }
        o32.e0("OpenGlRenderer", "Failed to swap buffers with EGL error: 0x" + Integer.toHexString(EGL14.eglGetError()));
        j(surface, false);
    }

    public final void l(int i) {
        t23 t23Var = (t23) this.j.get(this.l);
        if (t23Var == null) {
            df5.r("Unable to configure program for input format: ", this.l);
            return;
        }
        if (this.k != t23Var) {
            this.k = t23Var;
            t23Var.b();
            Log.d("OpenGlRenderer", "Using program for input format " + this.l + ": " + this.k);
        }
        GLES20.glActiveTexture(33984);
        v23.b("glActiveTexture");
        GLES20.glBindTexture(36197, i);
        v23.b("glBindTexture");
    }
}
