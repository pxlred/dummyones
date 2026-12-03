package defpackage;

import android.graphics.RectF;
import android.opengl.Matrix;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class it8 implements Closeable {
    public final Surface Y;
    public final int Z;
    public final Size h0;
    public final float[] i0;
    public final float[] j0;
    public vi1 k0;
    public Executor l0;
    public final tj0 o0;
    public final qj0 p0;
    public final Object X = new Object();
    public boolean m0 = false;
    public boolean n0 = false;

    public it8(Surface surface, int i, Size size, a40 a40Var, a40 a40Var2) {
        float[] fArr = new float[16];
        this.i0 = fArr;
        float[] fArr2 = new float[16];
        this.j0 = fArr2;
        this.Y = surface;
        this.Z = i;
        this.h0 = size;
        d(fArr, new float[16], a40Var);
        d(fArr2, new float[16], a40Var2);
        qj0 qj0Var = new qj0();
        qj0Var.c = new zf7();
        tj0 tj0Var = new tj0(qj0Var);
        qj0Var.b = tj0Var;
        try {
            this.p0 = qj0Var;
            qj0Var.a = "SurfaceOutputImpl close future complete";
        } catch (Exception e) {
            tj0Var.b(e);
        }
        this.o0 = tj0Var;
    }

    public static void d(float[] fArr, float[] fArr2, a40 a40Var) {
        Matrix.setIdentityM(fArr, 0);
        if (a40Var == null) {
            return;
        }
        Size size = a40Var.a;
        boolean z = a40Var.e;
        int i = a40Var.d;
        q42.R(fArr);
        q42.Q(fArr, i);
        if (z) {
            Matrix.translateM(fArr, 0, 1.0f, 0.0f, 0.0f);
            Matrix.scaleM(fArr, 0, -1.0f, 1.0f, 1.0f);
        }
        android.graphics.Matrix matrixA = rd9.a(rd9.h(size), rd9.h(rd9.g(i, size)), i, z);
        RectF rectF = new RectF(a40Var.b);
        matrixA.mapRect(rectF);
        float width = rectF.left / r7.getWidth();
        float height = ((r7.getHeight() - rectF.height()) - rectF.top) / r7.getHeight();
        float fWidth = rectF.width() / r7.getWidth();
        float fHeight = rectF.height() / r7.getHeight();
        Matrix.translateM(fArr, 0, width, height, 0.0f);
        Matrix.scaleM(fArr, 0, fWidth, fHeight, 1.0f);
        ep0 ep0Var = a40Var.c;
        Matrix.setIdentityM(fArr2, 0);
        q42.R(fArr2);
        if (ep0Var != null) {
            d6.w("Camera has no transform.", ep0Var.p());
            q42.Q(fArr2, ep0Var.b().f());
            if (ep0Var.d()) {
                Matrix.translateM(fArr2, 0, 1.0f, 0.0f, 0.0f);
                Matrix.scaleM(fArr2, 0, -1.0f, 1.0f, 1.0f);
            }
        }
        Matrix.invertM(fArr2, 0, fArr2, 0);
        Matrix.multiplyMM(fArr, 0, fArr2, 0, fArr, 0);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.X) {
            try {
                if (!this.n0) {
                    this.n0 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.p0.a(null);
    }

    public final Surface j(u83 u83Var, vi1 vi1Var) {
        boolean z;
        synchronized (this.X) {
            this.l0 = u83Var;
            this.k0 = vi1Var;
            z = this.m0;
        }
        if (z) {
            l();
        }
        return this.Y;
    }

    public final void l() {
        Executor executor;
        vi1 vi1Var;
        AtomicReference atomicReference = new AtomicReference();
        synchronized (this.X) {
            try {
                if (this.l0 == null || (vi1Var = this.k0) == null) {
                    this.m0 = true;
                } else if (!this.n0) {
                    atomicReference.set(vi1Var);
                    executor = this.l0;
                    this.m0 = false;
                }
                executor = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (executor != null) {
            try {
                executor.execute(new vl5((Object) this, (Object) atomicReference, (byte) 14));
            } catch (RejectedExecutionException e) {
                if (o32.P(3, "SurfaceOutputImpl")) {
                    Log.d("SurfaceOutputImpl", "Processor executor closed. Close request not posted.", e);
                }
                close();
            }
        }
    }
}
