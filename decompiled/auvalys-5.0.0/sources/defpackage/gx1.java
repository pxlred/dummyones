package defpackage;

import java.io.EOFException;
import java.io.IOException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gx1 implements py5 {
    public final oy5 X;
    public final long Y;
    public final long Z;
    public final yn8 h0;
    public byte i0;
    public long j0;
    public long k0;
    public long l0;
    public long m0;
    public long n0;
    public long o0;
    public long p0;

    public gx1(yn8 yn8Var, long j, long j2, long j3, long j4, boolean z) {
        w02.A(j >= 0 && j2 > j);
        this.h0 = yn8Var;
        this.Y = j;
        this.Z = j2;
        if (j3 == j2 - j || z) {
            this.j0 = j4;
            this.i0 = (byte) 4;
        } else {
            this.i0 = (byte) 0;
        }
        this.X = new oy5();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00c1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c2  */
    @Override // defpackage.py5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long a(en2 en2Var) throws IOException {
        long j;
        long j2;
        long jI;
        byte b = this.i0;
        long j3 = this.Z;
        oy5 oy5Var = this.X;
        if (b == 0) {
            j = 0;
            long position = en2Var.getPosition();
            this.k0 = position;
            this.i0 = (byte) 1;
            long j4 = j3 - 65307;
            if (j4 > position) {
                return j4;
            }
        } else if (b != 1) {
            if (b == 2) {
                if (this.m0 == this.n0) {
                    jI = -1;
                } else {
                    long position2 = en2Var.getPosition();
                    if (oy5Var.b(en2Var, this.n0)) {
                        oy5Var.a(en2Var, false);
                        en2Var.v();
                        long j5 = this.l0;
                        long j6 = oy5Var.b;
                        long j7 = j5 - j6;
                        j2 = 2;
                        int i = oy5Var.d + oy5Var.e;
                        if (0 > j7 || j7 >= 72000) {
                            if (j7 < 0) {
                                this.n0 = position2;
                                this.p0 = j6;
                            } else {
                                this.m0 = en2Var.getPosition() + i;
                                this.o0 = oy5Var.b;
                            }
                            long j8 = this.n0;
                            long j9 = this.m0;
                            if (j8 - j9 < 100000) {
                                this.n0 = j9;
                                jI = j9;
                            } else {
                                long position3 = en2Var.getPosition() - (i * (j7 <= 0 ? 2L : 1L));
                                long j10 = this.n0;
                                long j11 = this.m0;
                                jI = ao9.i((((j10 - j11) * j7) / (this.p0 - this.o0)) + position3, j11, j10 - 1);
                            }
                        } else {
                            jI = -1;
                        }
                        if (jI == -1) {
                            return jI;
                        }
                        this.i0 = (byte) 3;
                    } else {
                        jI = this.m0;
                        if (jI == position2) {
                            ju1.q("No ogg page can be found.");
                            return 0L;
                        }
                    }
                }
                j2 = 2;
                if (jI == -1) {
                }
            } else {
                if (b != 3) {
                    if (b == 4) {
                        return -1L;
                    }
                    w57.m();
                    return 0L;
                }
                j2 = 2;
            }
            while (true) {
                oy5Var.b(en2Var, -1L);
                oy5Var.a(en2Var, false);
                if (oy5Var.b > this.l0) {
                    en2Var.v();
                    this.i0 = (byte) 4;
                    return -(this.o0 + j2);
                }
                en2Var.w(oy5Var.d + oy5Var.e);
                this.m0 = en2Var.getPosition();
                this.o0 = oy5Var.b;
            }
        } else {
            j = 0;
        }
        oy5Var.a = (short) 0;
        oy5Var.b = j;
        oy5Var.c = (short) 0;
        oy5Var.d = 0;
        oy5Var.e = 0;
        if (!oy5Var.b(en2Var, -1L)) {
            throw new EOFException();
        }
        oy5Var.a(en2Var, false);
        en2Var.w(oy5Var.d + oy5Var.e);
        long j12 = oy5Var.b;
        while ((oy5Var.a & 4) != 4 && oy5Var.b(en2Var, -1L) && en2Var.getPosition() < j3 && oy5Var.a(en2Var, true)) {
            try {
                en2Var.w(oy5Var.d + oy5Var.e);
                j12 = oy5Var.b;
            } catch (EOFException unused) {
            }
        }
        this.j0 = j12;
        this.i0 = (byte) 4;
        return this.k0;
    }

    @Override // defpackage.py5
    public final ht7 e() {
        if (this.j0 != 0) {
            return new fx1(this);
        }
        return null;
    }

    @Override // defpackage.py5
    public final void f(long j) {
        this.l0 = ao9.i(j, 0L, this.j0 - 1);
        this.i0 = (byte) 2;
        this.m0 = this.Y;
        this.n0 = this.Z;
        this.o0 = 0L;
        this.p0 = this.j0;
    }
}
