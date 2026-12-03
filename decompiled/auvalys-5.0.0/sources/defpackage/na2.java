package defpackage;

import android.graphics.Color;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Size;
import android.view.Surface;
import java.util.HashMap;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class na2 extends x06 {
    public final xd5 p;
    public final xd5 q;
    public int n = -1;
    public int o = -1;
    public final float[] r = new float[4];

    public na2(xd5 xd5Var, xd5 xd5Var2) {
        this.p = xd5Var;
        this.q = xd5Var2;
    }

    @Override // defpackage.x06
    public final void h() {
        super.h();
        this.n = -1;
        this.o = -1;
    }

    public final void m(long j, Surface surface, it8 it8Var, SurfaceTexture surfaceTexture, SurfaceTexture surfaceTexture2) {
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
        v30 v30Var = v30VarB;
        EGLSurface eGLSurface = v30Var.a;
        if (surface != this.i) {
            f(eGLSurface);
            this.i = surface;
        }
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16384);
        xd5 xd5Var = this.p;
        xd5Var.getClass();
        this.q.getClass();
        n(v30Var, it8Var, surfaceTexture, xd5Var, this.n, true);
        n(v30Var, it8Var, surfaceTexture2, this.q, this.o, false);
        EGLExt.eglPresentationTimeANDROID(this.d, eGLSurface, j);
        if (EGL14.eglSwapBuffers(this.d, eGLSurface)) {
            return;
        }
        o32.e0("DualOpenGlRenderer", "Failed to swap buffers with EGL error: 0x" + Integer.toHexString(EGL14.eglGetError()));
        j(surface, false);
    }

    public final void n(v30 v30Var, it8 it8Var, SurfaceTexture surfaceTexture, xd5 xd5Var, int i, boolean z) {
        l(i);
        int i2 = v30Var.b;
        int i3 = v30Var.c;
        GLES20.glViewport(0, 0, i2, i3);
        GLES20.glScissor(0, 0, i2, i3);
        float[] fArr = new float[16];
        surfaceTexture.getTransformMatrix(fArr);
        float[] fArr2 = new float[16];
        Matrix.multiplyMM(fArr2, 0, fArr, 0, z ? it8Var.i0 : it8Var.j0, 0);
        t23 t23Var = this.k;
        t23Var.getClass();
        boolean z2 = t23Var.i;
        if (t23Var instanceof u23) {
            GLES20.glUniformMatrix4fv(((u23) t23Var).k, 1, false, fArr2, 0);
            v23.b("glUniformMatrix4fv");
        }
        h76 h76Var = (h76) xd5Var.Z;
        Object obj = h76Var.a;
        Object obj2 = h76Var.b;
        Size size = new Size((int) (((Float) h76Var.a).floatValue() * i2), (int) (((Float) obj2).floatValue() * i3));
        Size size2 = new Size(i2, i3);
        float[] fArr3 = new float[16];
        Matrix.setIdentityM(fArr3, 0);
        float[] fArr4 = new float[16];
        Matrix.setIdentityM(fArr4, 0);
        float[] fArr5 = new float[16];
        Matrix.setIdentityM(fArr5, 0);
        Matrix.scaleM(fArr3, 0, size.getWidth() / size2.getWidth(), size.getHeight() / size2.getHeight(), 1.0f);
        h76 h76Var2 = (h76) xd5Var.Y;
        if (((Float) obj).floatValue() != 0.0f || ((Float) obj2).floatValue() != 0.0f) {
            Matrix.translateM(fArr4, 0, ((Float) h76Var2.a).floatValue() / ((Float) obj).floatValue(), ((Float) h76Var2.b).floatValue() / ((Float) obj2).floatValue(), 0.0f);
        }
        Matrix.multiplyMM(fArr5, 0, fArr3, 0, fArr4, 0);
        GLES20.glUniformMatrix4fv(t23Var.b, 1, false, fArr5, 0);
        v23.b("glUniformMatrix4fv");
        GLES20.glUniform1f(t23Var.c, 1.0f);
        v23.b("glUniform1f");
        if (z2) {
            GLES20.glUniform1f(t23Var.d, 0.0f);
            v23.b("glUniform1f");
            GLES20.glUniform1f(t23Var.e, 1.0f);
            v23.b("glUniform1f");
        }
        float[] fArr6 = this.r;
        fArr6[0] = Color.red(-1) / 255.0f;
        fArr6[1] = Color.green(-1) / 255.0f;
        fArr6[2] = Color.blue(-1) / 255.0f;
        fArr6[3] = Color.alpha(-1) / 255.0f;
        if (z2) {
            GLES20.glUniform1f(t23Var.f, 0.0f);
            v23.b("glUniform1f");
            GLES20.glUniform4fv(t23Var.g, 1, fArr6, 0);
            v23.b("glUniform4fv");
        }
        GLES20.glEnable(3042);
        GLES20.glBlendFuncSeparate(770, 771, 1, 771);
        GLES20.glDrawArrays(5, 0, 4);
        v23.b("glDrawArrays");
        GLES20.glDisable(3042);
    }
}
