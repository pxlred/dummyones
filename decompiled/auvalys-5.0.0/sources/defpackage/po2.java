package defpackage;

import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class po2 implements zd8 {
    public final l44 X;
    public long Y;
    public boolean Z;

    public po2(l44 l44Var, long j) {
        this.X = l44Var;
        this.Y = j;
    }

    @Override // defpackage.zd8
    public final long M(tf0 tf0Var, long j) {
        long j2;
        long j3;
        int i;
        tf0Var.getClass();
        if (this.Z) {
            qi0.p("closed");
            return 0L;
        }
        l44 l44Var = this.X;
        long j4 = this.Y;
        if (j < 0) {
            qi0.m(um2.i("byteCount < 0: ", j));
            return 0L;
        }
        long j5 = j + j4;
        long j6 = j4;
        while (true) {
            if (j6 >= j5) {
                j2 = -1;
                break;
            }
            pt7 pt7VarF0 = tf0Var.f0(1);
            byte[] bArr = pt7VarF0.a;
            int i2 = pt7VarF0.c;
            j2 = -1;
            int iMin = (int) Math.min(j5 - j6, 8192 - i2);
            synchronized (l44Var) {
                bArr.getClass();
                l44Var.h0.seek(j6);
                i = 0;
                while (true) {
                    if (i >= iMin) {
                        break;
                    }
                    int i3 = l44Var.h0.read(bArr, i2, iMin - i);
                    if (i3 != -1) {
                        i += i3;
                    } else if (i == 0) {
                        i = -1;
                    }
                }
            }
            if (i == -1) {
                if (pt7VarF0.b == pt7VarF0.c) {
                    tf0Var.X = pt7VarF0.a();
                    st7.a(pt7VarF0);
                }
                if (j4 == j6) {
                    j3 = -1;
                }
            } else {
                pt7VarF0.c += i;
                long j7 = i;
                j6 += j7;
                tf0Var.Y += j7;
            }
        }
        j3 = j6 - j4;
        if (j3 != j2) {
            this.Y += j3;
        }
        return j3;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        l44 l44Var = this.X;
        if (this.Z) {
            return;
        }
        this.Z = true;
        ReentrantLock reentrantLock = l44Var.Z;
        reentrantLock.lock();
        try {
            int i = l44Var.Y - 1;
            l44Var.Y = i;
            if (i == 0) {
                if (l44Var.X) {
                    synchronized (l44Var) {
                        l44Var.h0.close();
                    }
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // defpackage.zd8
    public final oa9 f() {
        return oa9.d;
    }
}
