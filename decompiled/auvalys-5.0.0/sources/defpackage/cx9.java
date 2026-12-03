package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.util.Random;
import java.util.zip.Deflater;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cx9 implements Closeable {
    public final kg0 X;
    public final Random Y;
    public final boolean Z;
    public final boolean h0;
    public final short i0;
    public final tf0 k0;
    public boolean l0;
    public di5 m0;
    public final tf0 j0 = new tf0();
    public final byte[] n0 = new byte[4];
    public final rf0 o0 = new rf0();

    /* JADX WARN: Type inference failed for: r2v1, types: [int, short] */
    public cx9(kg0 kg0Var, Random random, boolean z, boolean z2, long j) {
        this.X = kg0Var;
        this.Y = random;
        this.Z = z;
        this.h0 = z2;
        this.i0 = (int) j;
        this.k0 = kg0Var.c();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        di5 di5Var = this.m0;
        if (di5Var != null) {
            di5Var.close();
        }
    }

    public final void d(int i, ci0 ci0Var) {
        if (this.l0) {
            ju1.q("closed");
            return;
        }
        int iD = ci0Var.d();
        if (iD > 125) {
            qi0.n("Payload size must be less than or equal to 125");
            return;
        }
        tf0 tf0Var = this.k0;
        tf0Var.n0(i | 128);
        tf0Var.n0(iD | 128);
        byte[] bArr = this.n0;
        bArr.getClass();
        this.Y.nextBytes(bArr);
        tf0Var.g0(bArr.length, bArr);
        if (iD > 0) {
            long j = tf0Var.Y;
            tf0Var.h0(ci0Var);
            rf0 rf0Var = this.o0;
            rf0Var.getClass();
            tf0Var.B(rf0Var);
            rf0Var.j(j);
            jl8.s(rf0Var, bArr);
            rf0Var.close();
        }
        this.X.flush();
    }

    public final void j(ci0 ci0Var) throws IOException {
        int i;
        if (this.l0) {
            ju1.q("closed");
            return;
        }
        tf0 tf0Var = this.j0;
        tf0Var.h0(ci0Var);
        if (!this.Z || ci0Var.X.length < this.i0) {
            i = 129;
        } else {
            di5 di5Var = this.m0;
            if (di5Var == null) {
                di5Var = new di5((byte) 0, this.h0);
                this.m0 = di5Var;
            }
            yz1 yz1Var = (yz1) di5Var.i0;
            tf0 tf0Var2 = di5Var.Z;
            if (tf0Var2.Y != 0) {
                qi0.n("Failed requirement.");
                return;
            }
            if (di5Var.Y) {
                ((Deflater) di5Var.h0).reset();
            }
            yz1Var.m0(tf0Var, tf0Var.Y);
            yz1Var.flush();
            if (tf0Var2.y(tf0Var2.Y - r1.X.length, ei5.a)) {
                long j = tf0Var2.Y - 4;
                rf0 rf0Var = new rf0();
                tf0Var2.B(rf0Var);
                try {
                    rf0Var.d(j);
                    rf0Var.close();
                } finally {
                }
            } else {
                tf0Var2.n0(0);
            }
            tf0Var.m0(tf0Var2, tf0Var2.Y);
            i = 193;
        }
        long j2 = tf0Var.Y;
        tf0 tf0Var3 = this.k0;
        tf0Var3.n0(i);
        if (j2 <= 125) {
            tf0Var3.n0(((int) j2) | 128);
        } else if (j2 <= 65535) {
            tf0Var3.n0(254);
            tf0Var3.C0((int) j2);
        } else {
            tf0Var3.n0(255);
            pt7 pt7VarF0 = tf0Var3.f0(8);
            byte[] bArr = pt7VarF0.a;
            int i2 = pt7VarF0.c;
            bArr[i2] = (byte) ((j2 >>> 56) & 255);
            bArr[i2 + 1] = (byte) ((j2 >>> 48) & 255);
            bArr[i2 + 2] = (byte) ((j2 >>> 40) & 255);
            bArr[i2 + 3] = (byte) ((j2 >>> 32) & 255);
            bArr[i2 + 4] = (byte) ((j2 >>> 24) & 255);
            bArr[i2 + 5] = (byte) ((j2 >>> 16) & 255);
            bArr[i2 + 6] = (byte) ((j2 >>> 8) & 255);
            bArr[i2 + 7] = (byte) (j2 & 255);
            pt7VarF0.c = i2 + 8;
            tf0Var3.Y += 8;
        }
        byte[] bArr2 = this.n0;
        bArr2.getClass();
        this.Y.nextBytes(bArr2);
        tf0Var3.g0(bArr2.length, bArr2);
        if (j2 > 0) {
            rf0 rf0Var2 = this.o0;
            rf0Var2.getClass();
            tf0Var.B(rf0Var2);
            rf0Var2.j(0L);
            jl8.s(rf0Var2, bArr2);
            rf0Var2.close();
        }
        tf0Var3.m0(tf0Var, j2);
        this.X.o();
    }
}
