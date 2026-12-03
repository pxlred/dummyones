package defpackage;

import java.io.InterruptedIOException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jg3 implements c68 {
    public final boolean X;
    public final tf0 Y = new tf0();
    public boolean Z;
    public final /* synthetic */ mg3 h0;

    public jg3(mg3 mg3Var, boolean z) {
        this.h0 = mg3Var;
        this.X = z;
    }

    @Override // defpackage.c68, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean z;
        mg3 mg3Var = this.h0;
        byte[] bArr = zn9.a;
        synchronized (mg3Var) {
            if (this.Z) {
                return;
            }
            synchronized (mg3Var) {
                z = mg3Var.m == 0;
            }
            mg3 mg3Var2 = this.h0;
            if (!mg3Var2.j.X) {
                if (this.Y.Y > 0) {
                    while (this.Y.Y > 0) {
                        d(true);
                    }
                } else if (z) {
                    mg3Var2.b.w(mg3Var2.a, true, null, 0L);
                }
            }
            synchronized (this.h0) {
                this.Z = true;
            }
            this.h0.b.flush();
            this.h0.a();
        }
    }

    /* JADX WARN: Finally extract failed */
    public final void d(boolean z) {
        long jMin;
        boolean z2;
        mg3 mg3Var = this.h0;
        synchronized (mg3Var) {
            mg3Var.l.i();
            while (mg3Var.e >= mg3Var.f && !this.X && !this.Z) {
                try {
                    synchronized (mg3Var) {
                        int i = mg3Var.m;
                        if (i != 0) {
                            break;
                        }
                        try {
                            mg3Var.wait();
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    }
                } catch (Throwable th) {
                    mg3Var.l.l();
                    throw th;
                }
            }
            mg3Var.l.l();
            mg3Var.b();
            jMin = Math.min(mg3Var.f - mg3Var.e, this.Y.Y);
            mg3Var.e += jMin;
            z2 = z && jMin == this.Y.Y;
        }
        this.h0.l.i();
        try {
            mg3 mg3Var2 = this.h0;
            mg3Var2.b.w(mg3Var2.a, z2, this.Y, jMin);
        } finally {
            this.h0.l.l();
        }
    }

    @Override // defpackage.c68
    public final oa9 f() {
        return this.h0.l;
    }

    @Override // defpackage.c68, java.io.Flushable
    public final void flush() {
        mg3 mg3Var = this.h0;
        byte[] bArr = zn9.a;
        synchronized (mg3Var) {
            mg3Var.b();
        }
        while (this.Y.Y > 0) {
            d(false);
            this.h0.b.flush();
        }
    }

    @Override // defpackage.c68
    public final void m0(tf0 tf0Var, long j) {
        tf0Var.getClass();
        byte[] bArr = zn9.a;
        tf0 tf0Var2 = this.Y;
        tf0Var2.m0(tf0Var, j);
        while (tf0Var2.Y >= 16384) {
            d(false);
        }
    }
}
