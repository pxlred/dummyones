package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class du8 {
    public final float a;
    public final cd9 b = yd5.j();
    public final ej4 c;
    public final ej4 d;
    public qc7 e;

    public du8(float f) {
        this.a = f;
        Float fValueOf = Float.valueOf(0.0f);
        g76 g76Var = new g76(fValueOf, new p81(0L));
        Float fValueOf2 = Float.valueOf(1.0f);
        this.c = n69.r(new g76[]{g76Var, new g76(fValueOf2, new p81(-72057594037927936L))}, 0.0f, f);
        this.d = n69.r(new g76[]{new g76(fValueOf, new p81(-72057594037927936L)), new g76(fValueOf2, new p81(0L))}, 0.0f, f);
        this.e = qc7.e;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0195  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(du8 du8Var, n92 n92Var, c79 c79Var, float f, long j, long j2) throws Throwable {
        float f2;
        float f3;
        oo5 oo5Var;
        it0 it0Var;
        float f4;
        int i;
        int i2;
        float f5;
        float f6;
        eq eqVar;
        long j3;
        float f7;
        float f8 = f;
        float f9 = du8Var.a;
        c79Var.getClass();
        oo5 oo5Var2 = c79Var.b;
        int length = c79Var.a.a.Y.length();
        if (f8 <= 0.0f || length == 0) {
            aq8.d(n92Var, c79Var, j2, 0L, 252);
            return;
        }
        if (f8 >= length) {
            aq8.d(n92Var, c79Var, j, 0L, 252);
            return;
        }
        c79 c79Var2 = c79Var;
        aq8.d(n92Var, c79Var2, j2, 0L, 252);
        long j4 = c79Var2.c;
        float f10 = (int) (j4 >> 32);
        float f11 = (int) (j4 & 4294967295L);
        qc7 qc7Var = du8Var.e;
        if (qc7Var.c - qc7Var.a != (2.0f * f9) + f10 || qc7Var.d - qc7Var.b != f11) {
            du8Var.e = new qc7(-f9, 0.0f, f10 + f9, f11);
        }
        it0 it0VarZ = n92Var.H0().z();
        it0VarZ.h(du8Var.e, du8Var.b);
        int i3 = oo5Var2.f;
        int i4 = 0;
        while (i4 < i3) {
            int i5 = c79Var2.i(i4);
            if (f8 <= i5) {
                break;
            }
            int iC = oo5Var2.c(i4, true);
            float f12 = oo5Var2.f(i4);
            float fB = oo5Var2.b(i4);
            float fG = c79Var2.g(i4);
            float fH = c79Var2.h(i4);
            boolean z = c79Var2.j(i5) == bg7.Y;
            boolean z2 = f8 >= ((float) iC);
            if (z2) {
                if (!z) {
                    f2 = fH;
                }
                if (z) {
                    float f13 = -f9;
                    eq eqVarH0 = n92Var.H0();
                    long jF = eqVarH0.F();
                    eqVarH0.z().i();
                    try {
                        float f14 = f2;
                        ((n85) eqVarH0.Y).x(f13, f12, f14, fB, 1);
                        eqVar = eqVarH0;
                        f3 = f9;
                        oo5Var = oo5Var2;
                        j3 = jF;
                        try {
                            aq8.d(n92Var, c79Var2, j, 0L, 252);
                            wl1.t(eqVar, j3);
                            if (z2) {
                                it0Var = it0VarZ;
                                f4 = f10;
                                i = i3;
                                i2 = i4;
                            } else {
                                float f15 = f14 - f3;
                                ((n85) n92Var.H0().Y).J(f15, f12);
                                try {
                                    f4 = f10;
                                    i = i3;
                                    i2 = i4;
                                    it0Var = it0VarZ;
                                    f7 = f12;
                                    try {
                                        n92.T0(n92Var, du8Var.c, 0L, (Float.floatToRawIntBits(f3) << 32) | (Float.floatToRawIntBits(fB - f12) & 4294967295L), 0.0f, null, 8, 58);
                                        ((n85) n92Var.H0().Y).J(-f15, -f7);
                                    } catch (Throwable th) {
                                        th = th;
                                        ((n85) n92Var.H0().Y).J(-f15, -f7);
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    f7 = f12;
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            wl1.t(eqVar, j3);
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        eqVar = eqVarH0;
                        j3 = jF;
                    }
                } else {
                    f3 = f9;
                    oo5Var = oo5Var2;
                    it0Var = it0VarZ;
                    f4 = f10;
                    i = i3;
                    i2 = i4;
                    float f16 = f4 + f3;
                    eq eqVarH02 = n92Var.H0();
                    long jF2 = eqVarH02.F();
                    eqVarH02.z().i();
                    try {
                        ((n85) eqVarH02.Y).x(f2, f12, f16, fB, 1);
                        float f17 = f2;
                        aq8.d(n92Var, c79Var, j, 0L, 252);
                        if (z2) {
                            continue;
                        } else {
                            ((n85) n92Var.H0().Y).J(f17, f12);
                            try {
                                f6 = f17;
                                f5 = f12;
                                try {
                                    n92.T0(n92Var, du8Var.d, 0L, (Float.floatToRawIntBits(f3) << 32) | (Float.floatToRawIntBits(fB - f12) & 4294967295L), 0.0f, null, 8, 58);
                                    ((n85) n92Var.H0().Y).J(-f6, -f5);
                                } catch (Throwable th5) {
                                    th = th5;
                                    ((n85) n92Var.H0().Y).J(-f6, -f5);
                                    throw th;
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                f5 = f12;
                                f6 = f17;
                            }
                        }
                    } finally {
                        wl1.t(eqVarH02, jF2);
                    }
                }
                i4 = i2 + 1;
                c79Var2 = c79Var;
                f8 = f;
                f9 = f3;
                oo5Var2 = oo5Var;
                f10 = f4;
                it0VarZ = it0Var;
                i3 = i;
            } else {
                int iB = v62.B((int) f8, i5, iC);
                float f18 = f8 - iB;
                float f19 = c79Var2.f(iB, true);
                int i6 = iB + 1;
                fG = wl1.b(i6 >= iC ? z ? fG : fH : c79Var2.f(i6, true), f19, f18, f19);
            }
            f2 = fG;
            if (z) {
            }
            i4 = i2 + 1;
            c79Var2 = c79Var;
            f8 = f;
            f9 = f3;
            oo5Var2 = oo5Var;
            f10 = f4;
            it0VarZ = it0Var;
            i3 = i;
        }
        it0VarZ.q();
    }

    public final void a(n92 n92Var, c79 c79Var, float f, long j, long j2) throws Throwable {
        it0 it0Var;
        float f2;
        eq eqVar;
        long j3;
        c79Var.getClass();
        oo5 oo5Var = c79Var.b;
        if (f <= 0.0f) {
            aq8.d(n92Var, c79Var, j2, 0L, 252);
            return;
        }
        c79 c79Var2 = c79Var;
        aq8.d(n92Var, c79Var2, j2, 0L, 252);
        long j4 = c79Var2.c;
        char c = ' ';
        float f3 = (int) (j4 >> 32);
        float f4 = (int) (j4 & 4294967295L);
        qc7 qc7Var = this.e;
        float f5 = qc7Var.c - qc7Var.a;
        float f6 = this.a;
        if (f5 != (2.0f * f6) + f3 || qc7Var.d - qc7Var.b != f4) {
            this.e = new qc7(-f6, 0.0f, f3 + f6, f4);
        }
        it0 it0VarZ = n92Var.H0().z();
        it0VarZ.h(this.e, this.b);
        int i = oo5Var.f;
        int i2 = 0;
        float f7 = 0.0f;
        while (true) {
            if (i2 >= i) {
                it0Var = it0VarZ;
                break;
            }
            float fG = c79Var2.g(i2);
            float fH = c79Var2.h(i2);
            float f8 = oo5Var.f(i2);
            float fB = oo5Var.b(i2);
            float f9 = (fH - fG) + f6 + f7;
            if (f >= f9) {
                float f10 = -f6;
                float f11 = f3 + f6;
                eq eqVarH0 = n92Var.H0();
                long jF = eqVarH0.F();
                eqVarH0.z().i();
                try {
                    ((n85) eqVarH0.Y).x(f10, f8, f11, fB, 1);
                    char c2 = c;
                    int i3 = i;
                    float f12 = f3;
                    j3 = jF;
                    try {
                        aq8.d(n92Var, c79Var2, j, 0L, 252);
                        eqVarH0.z().q();
                        eqVarH0.R(j3);
                        i2++;
                        c79Var2 = c79Var;
                        c = c2;
                        i = i3;
                        f3 = f12;
                        f7 = f9;
                    } catch (Throwable th) {
                        th = th;
                        eqVar = eqVarH0;
                        wl1.t(eqVar, j3);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    eqVar = eqVarH0;
                    j3 = jF;
                }
            } else {
                char c3 = c;
                float f13 = (f - f7) + fG;
                float f14 = -f6;
                eq eqVarH02 = n92Var.H0();
                long jF2 = eqVarH02.F();
                eqVarH02.z().i();
                try {
                    ((n85) eqVarH02.Y).x(f14, f8, f13, fB, 1);
                    aq8.d(n92Var, c79Var, j, 0L, 252);
                    eqVarH02.z().q();
                    eqVarH02.R(jF2);
                    float f15 = f13 - f6;
                    ((n85) n92Var.H0().Y).J(f15, f8);
                    try {
                        it0Var = it0VarZ;
                        f2 = f8;
                        try {
                            n92.T0(n92Var, this.c, 0L, (Float.floatToRawIntBits(f6) << c3) | (Float.floatToRawIntBits(fB - f8) & 4294967295L), 0.0f, null, 8, 58);
                            ((n85) n92Var.H0().Y).J(-f15, -f2);
                            break;
                        } catch (Throwable th3) {
                            th = th3;
                            ((n85) n92Var.H0().Y).J(-f15, -f2);
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        f2 = f8;
                    }
                } catch (Throwable th5) {
                    wl1.t(eqVarH02, jF2);
                    throw th5;
                }
            }
        }
        it0Var.q();
    }
}
