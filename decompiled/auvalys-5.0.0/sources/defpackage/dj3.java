package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.ImageWriter;
import androidx.camera.core.ImageProcessingUtil;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class dj3 implements qk3 {
    public vi3 X;
    public volatile int Y;
    public volatile int Z;
    public volatile boolean i0;
    public volatile boolean j0;
    public Executor k0;
    public r77 l0;
    public ImageWriter m0;
    public ByteBuffer r0;
    public ByteBuffer s0;
    public ByteBuffer t0;
    public ByteBuffer u0;
    public ByteBuffer v0;
    public ByteBuffer w0;
    public volatile int h0 = 1;
    public Rect n0 = new Rect();
    public Rect o0 = new Rect();
    public Matrix p0 = new Matrix();
    public Matrix q0 = new Matrix();
    public final Object x0 = new Object();
    public boolean y0 = true;

    public nk3 a(rk3 rk3Var) {
        return rk3Var.r();
    }

    public final tk4 b(final nk3 nk3Var) throws Throwable {
        Object obj;
        final Executor executor;
        final vi3 vi3Var;
        boolean z;
        r77 r77Var;
        ImageWriter imageWriter;
        ByteBuffer byteBuffer;
        ByteBuffer byteBuffer2;
        ByteBuffer byteBuffer3;
        ByteBuffer byteBuffer4;
        ByteBuffer byteBuffer5;
        ByteBuffer byteBuffer6;
        hj3 hj3VarG;
        hj3 hj3Var;
        int i = this.i0 ? this.Y : 0;
        Object obj2 = this.x0;
        synchronized (obj2) {
            try {
                try {
                    executor = this.k0;
                    vi3Var = this.X;
                    z = this.i0 && i != this.Z;
                    if (z) {
                        h(nk3Var, i);
                    }
                    if (this.i0 || this.h0 == 3) {
                        d(nk3Var);
                    }
                    try {
                        r77Var = this.l0;
                        try {
                            imageWriter = this.m0;
                            byteBuffer = this.r0;
                            byteBuffer2 = this.s0;
                            byteBuffer3 = this.t0;
                            byteBuffer4 = this.u0;
                            byteBuffer5 = this.v0;
                            byteBuffer6 = this.w0;
                        } catch (Throwable th) {
                            th = th;
                            obj = obj2;
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        obj = obj2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                obj = obj2;
            }
        }
        if (vi3Var == null || executor == null || !this.y0) {
            return new sl3(new id1("No analyzer or executor currently set."), (byte) 1);
        }
        int i2 = this.h0;
        if (r77Var != null) {
            if (i2 == 2) {
                hj3VarG = ImageProcessingUtil.b(nk3Var, r77Var, byteBuffer, i, this.j0);
            } else {
                if (this.h0 == 1) {
                    if (this.j0) {
                        ImageProcessingUtil.a(nk3Var);
                    }
                    if (imageWriter != null && byteBuffer2 != null && byteBuffer3 != null && byteBuffer4 != null) {
                        hj3VarG = ImageProcessingUtil.f(nk3Var, r77Var, imageWriter, byteBuffer2, byteBuffer3, byteBuffer4, i);
                    }
                }
                hj3Var = null;
            }
            hj3Var = hj3VarG;
        } else {
            if (i2 == 3) {
                if (this.j0) {
                    ImageProcessingUtil.a(nk3Var);
                }
                if (byteBuffer2 != null && byteBuffer3 != null && byteBuffer4 != null && byteBuffer5 != null && byteBuffer6 != null) {
                    hj3VarG = ImageProcessingUtil.g(nk3Var, byteBuffer2, byteBuffer3, byteBuffer4, byteBuffer5, byteBuffer6, i);
                    hj3Var = hj3VarG;
                }
            }
            hj3Var = null;
        }
        boolean z2 = hj3Var == null;
        final nk3 nk3Var2 = z2 ? nk3Var : hj3Var;
        final Rect rect = new Rect();
        final Matrix matrix = new Matrix();
        synchronized (this.x0) {
            if (z && (!z2 || i == 0)) {
                try {
                    f(nk3Var.b(), nk3Var.a(), nk3Var2.b(), nk3Var2.a());
                } finally {
                }
            }
            this.Z = i;
            rect.set(this.o0);
            matrix.set(this.q0);
        }
        return sg0.T(new rj0() { // from class: bj3
            @Override // defpackage.rj0
            public final Object o(qj0 qj0Var) {
                qj0 qj0Var2;
                dj3 dj3Var = this.X;
                Executor executor2 = executor;
                nk3 nk3Var3 = nk3Var;
                Matrix matrix2 = matrix;
                nk3 nk3Var4 = nk3Var2;
                try {
                    qj0Var2 = qj0Var;
                } catch (RejectedExecutionException e) {
                    e = e;
                    qj0Var2 = qj0Var;
                }
                try {
                    executor2.execute(new cj3(dj3Var, nk3Var3, matrix2, nk3Var4, rect, vi3Var, qj0Var2));
                    return "analyzeImage";
                } catch (RejectedExecutionException e2) {
                    e = e2;
                    RejectedExecutionException rejectedExecutionException = e;
                    if (nk3Var4 != nk3Var3) {
                        nk3Var4.close();
                    }
                    qj0Var2.c(rejectedExecutionException);
                    return "analyzeImage";
                }
            }
        });
    }

    public final void d(nk3 nk3Var) {
        if (this.h0 != 1 && this.h0 != 3) {
            if (this.h0 == 2 && this.r0 == null) {
                this.r0 = ByteBuffer.allocateDirect(nk3Var.a() * nk3Var.b() * 4);
                return;
            }
            return;
        }
        ByteBuffer byteBufferAllocateDirect = this.s0;
        if (byteBufferAllocateDirect == null) {
            byteBufferAllocateDirect = ByteBuffer.allocateDirect(nk3Var.a() * nk3Var.b());
            this.s0 = byteBufferAllocateDirect;
        }
        byteBufferAllocateDirect.position(0);
        ByteBuffer byteBufferAllocateDirect2 = this.t0;
        if (byteBufferAllocateDirect2 == null) {
            byteBufferAllocateDirect2 = ByteBuffer.allocateDirect((nk3Var.a() * nk3Var.b()) / 4);
            this.t0 = byteBufferAllocateDirect2;
        }
        byteBufferAllocateDirect2.position(0);
        ByteBuffer byteBufferAllocateDirect3 = this.u0;
        if (byteBufferAllocateDirect3 == null) {
            byteBufferAllocateDirect3 = ByteBuffer.allocateDirect((nk3Var.a() * nk3Var.b()) / 4);
            this.u0 = byteBufferAllocateDirect3;
        }
        byteBufferAllocateDirect3.position(0);
        if (this.h0 == 3) {
            ByteBuffer byteBufferAllocateDirect4 = this.v0;
            if (byteBufferAllocateDirect4 == null) {
                byteBufferAllocateDirect4 = ByteBuffer.allocateDirect(nk3Var.a() * nk3Var.b());
                this.v0 = byteBufferAllocateDirect4;
            }
            byteBufferAllocateDirect4.position(0);
            ByteBuffer byteBufferAllocateDirect5 = this.w0;
            if (byteBufferAllocateDirect5 == null) {
                byteBufferAllocateDirect5 = ByteBuffer.allocateDirect((nk3Var.a() * nk3Var.b()) / 2);
                this.w0 = byteBufferAllocateDirect5;
            }
            byteBufferAllocateDirect5.position(0);
        }
    }

    public void e(nk3 nk3Var) throws Throwable {
        tk4 tk4VarB = b(nk3Var);
        or1 or1Var = new or1((Object) nk3Var, (byte) 18);
        tk4VarB.a(new n23(tk4VarB, or1Var, (byte) 0), a32.a());
    }

    public final void f(int i, int i2, int i3, int i4) {
        int i5 = this.Y;
        Matrix matrix = new Matrix();
        if (i5 > 0) {
            RectF rectF = new RectF(0.0f, 0.0f, i, i2);
            RectF rectF2 = rd9.a;
            Matrix.ScaleToFit scaleToFit = Matrix.ScaleToFit.FILL;
            matrix.setRectToRect(rectF, rectF2, scaleToFit);
            matrix.postRotate(i5);
            RectF rectF3 = new RectF(0.0f, 0.0f, i3, i4);
            Matrix matrix2 = new Matrix();
            matrix2.setRectToRect(rectF2, rectF3, scaleToFit);
            matrix.postConcat(matrix2);
        }
        RectF rectF4 = new RectF(this.n0);
        matrix.mapRect(rectF4);
        Rect rect = new Rect();
        rectF4.round(rect);
        this.o0 = rect;
        this.q0.setConcat(this.p0, matrix);
    }

    @Override // defpackage.qk3
    public final void g(rk3 rk3Var) throws Throwable {
        try {
            nk3 nk3VarA = a(rk3Var);
            if (nk3VarA != null) {
                e(nk3VarA);
            }
        } catch (IllegalStateException e) {
            o32.E("ImageAnalysisAnalyzer", "Failed to acquire image.", e);
        }
    }

    public final void h(nk3 nk3Var, int i) {
        r77 r77Var = this.l0;
        if (r77Var == null) {
            return;
        }
        r77Var.i();
        int iB = nk3Var.b();
        int iA = nk3Var.a();
        int iF = this.l0.f();
        int iQ = this.l0.q();
        boolean z = i == 90 || i == 270;
        this.l0 = new r77(x32.k(z ? iA : iB, z ? iB : iA, iF, iQ, 0L));
        if (this.h0 == 1) {
            ImageWriter imageWriter = this.m0;
            if (imageWriter != null) {
                imageWriter.close();
            }
            this.m0 = ImageWriter.newInstance(this.l0.getSurface(), this.l0.q());
        }
    }

    public final void i(ExecutorService executorService, vi3 vi3Var) {
        if (vi3Var == null) {
            c();
        }
        synchronized (this.x0) {
            this.X = vi3Var;
            this.k0 = executorService;
        }
    }

    public final void j(Matrix matrix) {
        synchronized (this.x0) {
            this.p0 = matrix;
            this.q0 = new Matrix(this.p0);
        }
    }

    public final void k(Rect rect) {
        synchronized (this.x0) {
            this.n0 = rect;
            this.o0 = new Rect(this.n0);
        }
    }

    public void c() {
    }
}
