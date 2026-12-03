package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ng3 implements Closeable {
    public static final Logger j0 = Logger.getLogger(uf3.class.getName());
    public final kg0 X;
    public final tf0 Y;
    public int Z;
    public boolean h0;
    public final mf3 i0;

    public ng3(z67 z67Var) {
        z67Var.getClass();
        this.X = z67Var;
        tf0 tf0Var = new tf0();
        this.Y = tf0Var;
        this.Z = 16384;
        this.i0 = new mf3(tf0Var);
    }

    public final synchronized void B(int i, long j) {
        if (this.h0) {
            throw new IOException("closed");
        }
        if (j == 0 || j > 2147483647L) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j).toString());
        }
        l(i, 4, 8, 0);
        this.X.writeInt((int) j);
        this.X.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.h0 = true;
        this.X.close();
    }

    public final synchronized void d(mz7 mz7Var) {
        try {
            mz7Var.getClass();
            if (this.h0) {
                throw new IOException("closed");
            }
            int i = this.Z;
            int i2 = mz7Var.a;
            if ((i2 & 32) != 0) {
                i = mz7Var.b[5];
            }
            this.Z = i;
            if (((i2 & 2) != 0 ? mz7Var.b[1] : -1) != -1) {
                mf3 mf3Var = this.i0;
                int iMin = Math.min((i2 & 2) != 0 ? mz7Var.b[1] : -1, 16384);
                int i3 = mf3Var.d;
                if (i3 != iMin) {
                    if (iMin < i3) {
                        mf3Var.b = Math.min(mf3Var.b, iMin);
                    }
                    mf3Var.c = true;
                    mf3Var.d = iMin;
                    int i4 = mf3Var.h;
                    if (iMin < i4) {
                        if (iMin == 0) {
                            h93[] h93VarArr = mf3Var.e;
                            rt.F0(0, h93VarArr.length, null, h93VarArr);
                            mf3Var.f = mf3Var.e.length - 1;
                            mf3Var.g = 0;
                            mf3Var.h = 0;
                        } else {
                            mf3Var.a(i4 - iMin);
                        }
                    }
                }
            }
            l(0, 0, 4, 1);
            this.X.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void flush() {
        if (this.h0) {
            throw new IOException("closed");
        }
        this.X.flush();
    }

    public final synchronized void j(boolean z, int i, tf0 tf0Var, int i2) {
        if (this.h0) {
            throw new IOException("closed");
        }
        l(i, i2, 0, z ? 1 : 0);
        if (i2 > 0) {
            kg0 kg0Var = this.X;
            tf0Var.getClass();
            kg0Var.m0(tf0Var, i2);
        }
    }

    public final void l(int i, int i2, int i3, int i4) {
        Level level = Level.FINE;
        Logger logger = j0;
        if (logger.isLoggable(level)) {
            logger.fine(uf3.a(false, i, i2, i3, i4));
        }
        if (i2 > this.Z) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.Z + ": " + i2).toString());
        }
        if ((Integer.MIN_VALUE & i) != 0) {
            qi0.m(u06.k(i, "reserved bit set: "));
            return;
        }
        byte[] bArr = zn9.a;
        kg0 kg0Var = this.X;
        kg0Var.writeByte((i2 >>> 16) & 255);
        kg0Var.writeByte((i2 >>> 8) & 255);
        kg0Var.writeByte(i2 & 255);
        kg0Var.writeByte(i3 & 255);
        kg0Var.writeByte(i4 & 255);
        kg0Var.writeInt(i & Integer.MAX_VALUE);
    }

    public final synchronized void p(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            throw null;
        }
        if (this.h0) {
            throw new IOException("closed");
        }
        if (fo0.b(i2) == -1) {
            throw new IllegalArgumentException("errorCode.httpCode == -1");
        }
        l(0, bArr.length + 8, 7, 0);
        this.X.writeInt(i);
        this.X.writeInt(fo0.b(i2));
        if (bArr.length != 0) {
            this.X.write(bArr);
        }
        this.X.flush();
    }

    public final synchronized void s(boolean z, int i, ArrayList arrayList) {
        if (this.h0) {
            throw new IOException("closed");
        }
        this.i0.d(arrayList);
        long j = this.Y.Y;
        long jMin = Math.min(this.Z, j);
        int i2 = j == jMin ? 4 : 0;
        if (z) {
            i2 |= 1;
        }
        l(i, (int) jMin, 1, i2);
        this.X.m0(this.Y, jMin);
        if (j > jMin) {
            long j2 = j - jMin;
            while (j2 > 0) {
                long jMin2 = Math.min(this.Z, j2);
                j2 -= jMin2;
                l(i, (int) jMin2, 9, j2 == 0 ? 4 : 0);
                this.X.m0(this.Y, jMin2);
            }
        }
    }

    public final synchronized void w(int i, int i2, boolean z) {
        if (this.h0) {
            throw new IOException("closed");
        }
        l(0, 8, 6, z ? 1 : 0);
        this.X.writeInt(i);
        this.X.writeInt(i2);
        this.X.flush();
    }

    public final synchronized void y(int i, int i2) {
        if (i2 == 0) {
            throw null;
        }
        if (this.h0) {
            throw new IOException("closed");
        }
        if (fo0.b(i2) == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        l(i, 4, 3, 0);
        this.X.writeInt(fo0.b(i2));
        this.X.flush();
    }
}
