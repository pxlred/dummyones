package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fg3 implements Closeable {
    public static final mz7 E0;
    public final Socket A0;
    public final ng3 B0;
    public final w8 C0;
    public final LinkedHashSet D0;
    public final xf3 X;
    public final LinkedHashMap Y = new LinkedHashMap();
    public final String Z;
    public int h0;
    public int i0;
    public boolean j0;
    public final yy8 k0;
    public final xy8 l0;
    public final xy8 m0;
    public final xy8 n0;
    public final js5 o0;
    public long p0;
    public long q0;
    public long r0;
    public long s0;
    public long t0;
    public final mz7 u0;
    public mz7 v0;
    public long w0;
    public long x0;
    public long y0;
    public long z0;

    static {
        mz7 mz7Var = new mz7();
        mz7Var.b(7, 65535);
        mz7Var.b(5, 16384);
        E0 = mz7Var;
    }

    public fg3(vf3 vf3Var) {
        this.X = vf3Var.f;
        String str = vf3Var.c;
        if (str == null) {
            tt3.N0("connectionName");
            throw null;
        }
        this.Z = str;
        this.i0 = 3;
        yy8 yy8Var = vf3Var.a;
        this.k0 = yy8Var;
        xy8 xy8VarD = yy8Var.d();
        this.l0 = xy8VarD;
        this.m0 = yy8Var.d();
        this.n0 = yy8Var.d();
        this.o0 = js5.J0;
        mz7 mz7Var = new mz7();
        mz7Var.b(7, 16777216);
        this.u0 = mz7Var;
        this.v0 = E0;
        this.z0 = r2.a();
        Socket socket = vf3Var.b;
        if (socket == null) {
            tt3.N0("socket");
            throw null;
        }
        this.A0 = socket;
        z67 z67Var = vf3Var.e;
        if (z67Var == null) {
            tt3.N0("sink");
            throw null;
        }
        this.B0 = new ng3(z67Var);
        a77 a77Var = vf3Var.d;
        if (a77Var == null) {
            tt3.N0("source");
            throw null;
        }
        this.C0 = new w8(this, new ig3(a77Var), false, (byte) 4);
        this.D0 = new LinkedHashSet();
        int i = vf3Var.g;
        if (i != 0) {
            long nanos = TimeUnit.MILLISECONDS.toNanos(i);
            xy8VarD.c(new dg3(str.concat(" ping"), this, nanos, (byte) 0), nanos);
        }
    }

    public final void B(int i, long j) {
        this.l0.c(new eg3(this.Z + '[' + i + "] windowUpdate", this, i, j), 0L);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        d(1, 9, null);
    }

    public final void d(int i, int i2, IOException iOException) throws IOException {
        int i3;
        Object[] array = null;
        if (i == 0 || i2 == 0) {
            throw null;
        }
        byte[] bArr = zn9.a;
        try {
            p(i);
        } catch (IOException unused) {
        }
        synchronized (this) {
            if (!this.Y.isEmpty()) {
                array = this.Y.values().toArray(new mg3[0]);
                this.Y.clear();
            }
        }
        mg3[] mg3VarArr = (mg3[]) array;
        if (mg3VarArr != null) {
            for (mg3 mg3Var : mg3VarArr) {
                try {
                    mg3Var.c(i2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.B0.close();
        } catch (IOException unused3) {
        }
        try {
            this.A0.close();
        } catch (IOException unused4) {
        }
        this.l0.e();
        this.m0.e();
        this.n0.e();
    }

    public final void flush() {
        this.B0.flush();
    }

    public final synchronized mg3 j(int i) {
        return (mg3) this.Y.get(Integer.valueOf(i));
    }

    public final synchronized mg3 l(int i) {
        mg3 mg3Var;
        mg3Var = (mg3) this.Y.remove(Integer.valueOf(i));
        notifyAll();
        return mg3Var;
    }

    public final void p(int i) {
        if (i == 0) {
            throw null;
        }
        synchronized (this.B0) {
            synchronized (this) {
                if (this.j0) {
                    return;
                }
                this.j0 = true;
                this.B0.p(zn9.a, this.h0, i);
            }
        }
    }

    public final synchronized void s(long j) {
        long j2 = this.w0 + j;
        this.w0 = j2;
        long j3 = j2 - this.x0;
        if (j3 >= this.u0.a() / 2) {
            B(0, j3);
            this.x0 += j3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0035, code lost:
    
        r2 = java.lang.Math.min((int) java.lang.Math.min(r12, r6 - r4), r8.B0.Z);
        r6 = r2;
        r8.y0 += r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w(int i, boolean z, tf0 tf0Var, long j) {
        int iMin;
        long j2;
        if (j == 0) {
            this.B0.j(z, i, tf0Var, 0);
            return;
        }
        while (j > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        try {
                            long j3 = this.y0;
                            long j4 = this.z0;
                            if (j3 < j4) {
                                break;
                            } else {
                                if (!this.Y.containsKey(Integer.valueOf(i))) {
                                    throw new IOException("stream closed");
                                }
                                wait();
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            j -= j2;
            this.B0.j(z && j == 0, i, tf0Var, iMin);
        }
    }

    public final void y(int i, int i2) {
        if (i2 == 0) {
            throw null;
        }
        this.l0.c(new zf3(this.Z + '[' + i + "] writeSynReset", this, i, i2, (byte) 2), 0L);
    }
}
