package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kg3 implements zd8 {
    public final long X;
    public boolean Y;
    public final tf0 Z = new tf0();
    public final tf0 h0 = new tf0();
    public boolean i0;
    public final /* synthetic */ mg3 j0;

    public kg3(mg3 mg3Var, long j, boolean z) {
        this.j0 = mg3Var;
        this.X = j;
        this.Y = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x003c A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:7:0x0015, B:9:0x0018, B:12:0x001c, B:14:0x0020, B:16:0x0024, B:17:0x0026, B:19:0x0029, B:21:0x002c, B:25:0x0034, B:28:0x0037, B:29:0x0038, B:31:0x003c, B:33:0x0047, B:35:0x005d, B:37:0x006c, B:38:0x0078, B:41:0x0082, B:44:0x0088, B:45:0x0094, B:58:0x00ac, B:59:0x00b3, B:62:0x00b6, B:8:0x0016, B:18:0x0027), top: B:69:0x0015, outer: #3, inners: #1, #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009d A[LOOP:0: B:4:0x000d->B:49:0x009d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ac A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00a1 A[SYNTHETIC] */
    @Override // defpackage.zd8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long M(tf0 tf0Var, long j) throws Throwable {
        int i;
        Throwable th;
        boolean z;
        long j2;
        long jM;
        tf0Var.getClass();
        long j3 = 0;
        if (j < 0) {
            qi0.m(um2.i("byteCount < 0: ", j));
            return 0L;
        }
        while (true) {
            mg3 mg3Var = this.j0;
            synchronized (mg3Var) {
                mg3Var.k.i();
                try {
                    synchronized (mg3Var) {
                        i = mg3Var.m;
                    }
                    if (z) {
                        if (jM != -1) {
                            return jM;
                        }
                        if (th == null) {
                            return -1L;
                        }
                        throw th;
                    }
                    j3 = j2;
                } catch (Throwable th2) {
                    mg3Var.k.l();
                    throw th2;
                }
            }
            th = null;
            if (i != 0 && !this.Y) {
                Throwable zn8Var = mg3Var.n;
                if (zn8Var == null) {
                    synchronized (mg3Var) {
                        int i2 = mg3Var.m;
                        if (i2 == 0) {
                            throw null;
                        }
                        zn8Var = new zn8(i2);
                    }
                }
                th = zn8Var;
                if (!this.i0) {
                }
            } else {
                if (!this.i0) {
                    throw new IOException("stream closed");
                }
                tf0 tf0Var2 = this.h0;
                long j4 = tf0Var2.Y;
                z = false;
                if (j4 > j3) {
                    jM = tf0Var2.M(tf0Var, Math.min(j, j4));
                    long j5 = mg3Var.c + jM;
                    mg3Var.c = j5;
                    j2 = j3;
                    long j6 = j5 - mg3Var.d;
                    if (th == null && j6 >= mg3Var.b.u0.a() / 2) {
                        mg3Var.b.B(mg3Var.a, j6);
                        mg3Var.d = mg3Var.c;
                    }
                } else {
                    j2 = j3;
                    if (!this.Y && th == null) {
                        try {
                            mg3Var.wait();
                            z = true;
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    }
                    jM = -1;
                }
                mg3Var.k.l();
                if (z) {
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        long j;
        mg3 mg3Var = this.j0;
        synchronized (mg3Var) {
            this.i0 = true;
            tf0 tf0Var = this.h0;
            j = tf0Var.Y;
            tf0Var.skip(j);
            mg3Var.notifyAll();
        }
        if (j > 0) {
            mg3 mg3Var2 = this.j0;
            byte[] bArr = zn9.a;
            mg3Var2.b.s(j);
        }
        this.j0.a();
    }

    @Override // defpackage.zd8
    public final oa9 f() {
        return this.j0.k;
    }
}
