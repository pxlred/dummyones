package defpackage;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class z67 implements kg0 {
    public final c68 X;
    public final tf0 Y;
    public boolean Z;

    public z67(c68 c68Var) {
        c68Var.getClass();
        this.X = c68Var;
        this.Y = new tf0();
    }

    @Override // defpackage.kg0
    public final kg0 Q(String str) {
        str.getClass();
        if (this.Z) {
            qi0.p("closed");
            return null;
        }
        this.Y.E0(str);
        d();
        return this;
    }

    @Override // defpackage.kg0
    public final kg0 V(ci0 ci0Var) {
        ci0Var.getClass();
        if (this.Z) {
            qi0.p("closed");
            return null;
        }
        this.Y.h0(ci0Var);
        d();
        return this;
    }

    @Override // defpackage.kg0
    public final kg0 W(long j) {
        if (this.Z) {
            qi0.p("closed");
            return null;
        }
        this.Y.o0(j);
        d();
        return this;
    }

    @Override // defpackage.kg0
    public final tf0 c() {
        return this.Y;
    }

    @Override // defpackage.c68, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        c68 c68Var = this.X;
        if (this.Z) {
            return;
        }
        try {
            tf0 tf0Var = this.Y;
            long j = tf0Var.Y;
            if (j > 0) {
                c68Var.m0(tf0Var, j);
            }
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            c68Var.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.Z = true;
        if (th != null) {
            throw th;
        }
    }

    public final kg0 d() {
        if (this.Z) {
            qi0.p("closed");
            return null;
        }
        tf0 tf0Var = this.Y;
        long jD = tf0Var.d();
        if (jD > 0) {
            this.X.m0(tf0Var, jD);
        }
        return this;
    }

    @Override // defpackage.c68
    public final oa9 f() {
        return this.X.f();
    }

    @Override // defpackage.kg0, defpackage.c68, java.io.Flushable
    public final void flush() {
        if (this.Z) {
            qi0.p("closed");
            return;
        }
        tf0 tf0Var = this.Y;
        long j = tf0Var.Y;
        c68 c68Var = this.X;
        if (j > 0) {
            c68Var.m0(tf0Var, j);
        }
        c68Var.flush();
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.Z;
    }

    public final kg0 j(int i, byte[] bArr) {
        bArr.getClass();
        if (this.Z) {
            qi0.p("closed");
            return null;
        }
        this.Y.g0(i, bArr);
        d();
        return this;
    }

    public final kg0 l(long j) {
        boolean z;
        if (this.Z) {
            qi0.p("closed");
            return null;
        }
        tf0 tf0Var = this.Y;
        if (j == 0) {
            tf0Var.n0(48);
        } else {
            if (j < 0) {
                j = -j;
                if (j < 0) {
                    tf0Var.E0("-9223372036854775808");
                } else {
                    z = true;
                }
            } else {
                z = false;
            }
            byte[] bArr = b.a;
            int iNumberOfLeadingZeros = ((64 - Long.numberOfLeadingZeros(j)) * 10) >>> 5;
            int i = iNumberOfLeadingZeros + (j > b.b[iNumberOfLeadingZeros] ? 1 : 0);
            if (z) {
                i++;
            }
            pt7 pt7VarF0 = tf0Var.f0(i);
            byte[] bArr2 = pt7VarF0.a;
            int i2 = pt7VarF0.c + i;
            while (j != 0) {
                i2--;
                bArr2[i2] = b.a[(int) (j % 10)];
                j /= 10;
            }
            if (z) {
                bArr2[i2 - 1] = 45;
            }
            pt7VarF0.c += i;
            tf0Var.Y += i;
        }
        d();
        return this;
    }

    @Override // defpackage.c68
    public final void m0(tf0 tf0Var, long j) {
        tf0Var.getClass();
        if (this.Z) {
            qi0.p("closed");
        } else {
            this.Y.m0(tf0Var, j);
            d();
        }
    }

    @Override // defpackage.kg0
    public final kg0 o() {
        if (this.Z) {
            qi0.p("closed");
            return null;
        }
        tf0 tf0Var = this.Y;
        long j = tf0Var.Y;
        if (j > 0) {
            this.X.m0(tf0Var, j);
        }
        return this;
    }

    public final String toString() {
        return "buffer(" + this.X + ')';
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        if (this.Z) {
            qi0.p("closed");
            return 0;
        }
        int iWrite = this.Y.write(byteBuffer);
        d();
        return iWrite;
    }

    @Override // defpackage.kg0
    public final kg0 writeByte(int i) {
        if (this.Z) {
            qi0.p("closed");
            return null;
        }
        this.Y.n0(i);
        d();
        return this;
    }

    @Override // defpackage.kg0
    public final kg0 writeInt(int i) {
        if (this.Z) {
            qi0.p("closed");
            return null;
        }
        this.Y.x0(i);
        d();
        return this;
    }

    @Override // defpackage.kg0
    public final kg0 writeShort(int i) {
        if (this.Z) {
            qi0.p("closed");
            return null;
        }
        this.Y.C0(i);
        d();
        return this;
    }

    @Override // defpackage.kg0
    public final kg0 write(byte[] bArr) {
        if (!this.Z) {
            this.Y.g0(bArr.length, bArr);
            d();
            return this;
        }
        qi0.p("closed");
        return null;
    }
}
