package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public interface n92 extends r02 {
    static void E0(n92 n92Var, sj sjVar, nf0 nf0Var, float f, o92 o92Var, int i, int i2) {
        if ((i2 & 4) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        if ((i2 & 8) != 0) {
            o92Var = lp2.a;
        }
        o92 o92Var2 = o92Var;
        if ((i2 & 32) != 0) {
            i = 3;
        }
        n92Var.w(sjVar, nf0Var, f2, o92Var2, i);
    }

    static void I0(n92 n92Var, long j, long j2, long j3, float f, bq8 bq8Var, int i, int i2) {
        long j4 = (i2 & 2) != 0 ? 0L : j2;
        n92Var.L(j, j4, (i2 & 4) != 0 ? o0(n92Var.b(), j4) : j3, (i2 & 8) != 0 ? 1.0f : f, (i2 & 16) != 0 ? lp2.a : bq8Var, (i2 & 64) != 0 ? 3 : i);
    }

    static void M(n92 n92Var, long j, long j2, long j3, long j4, o92 o92Var, float f, int i) {
        long j5 = (i & 2) != 0 ? 0L : j2;
        n92Var.C0(j, j5, (i & 4) != 0 ? o0(n92Var.b(), j5) : j3, j4, (i & 16) != 0 ? lp2.a : o92Var, (i & 32) != 0 ? 1.0f : f);
    }

    static void R0(n92 n92Var, nf0 nf0Var, float f, long j, float f2, int i) {
        if ((i & 8) != 0) {
            f2 = 1.0f;
        }
        n92Var.T(nf0Var, f, j, f2, (i & 64) != 0 ? 3 : 12);
    }

    static void T0(n92 n92Var, nf0 nf0Var, long j, long j2, float f, o92 o92Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            j = 0;
        }
        long j3 = j;
        n92Var.q0(nf0Var, j3, (i2 & 4) != 0 ? o0(n92Var.b(), j3) : j2, (i2 & 8) != 0 ? 1.0f : f, (i2 & 16) != 0 ? lp2.a : o92Var, (i2 & 64) != 0 ? 3 : i);
    }

    static void X0(n92 n92Var, long j, float f, long j2, float f2, o92 o92Var, int i, int i2) {
        n92Var.p0(j, f, (i2 & 4) != 0 ? n92Var.P0() : j2, (i2 & 8) != 0 ? 1.0f : f2, (i2 & 16) != 0 ? lp2.a : o92Var, (i2 & 64) != 0 ? 3 : i);
    }

    static void Y(n92 n92Var, long j, float f, float f2, long j2, long j3, float f3, o92 o92Var, int i) {
        n92Var.O(j, f, f2, j2, j3, (i & 64) != 0 ? 1.0f : f3, o92Var);
    }

    static void b0(n92 n92Var, nf0 nf0Var, long j, long j2, long j3, float f, o92 o92Var, int i) {
        if ((i & 2) != 0) {
            j = 0;
        }
        long j4 = j;
        n92Var.z0(nf0Var, j4, (i & 4) != 0 ? o0(n92Var.b(), j4) : j2, j3, (i & 16) != 0 ? 1.0f : f, (i & 32) != 0 ? lp2.a : o92Var);
    }

    static void b1(n92 n92Var, long j, long j2, long j3, float f, int i, tj tjVar, int i2) {
        n92Var.B(j, j2, j3, f, (i2 & 16) != 0 ? 0 : i, (i2 & 32) != 0 ? null : tjVar, 3);
    }

    static void d1(n92 n92Var, sj sjVar, long j, float f, o92 o92Var, int i) {
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        if ((i & 8) != 0) {
            o92Var = lp2.a;
        }
        n92Var.A(sjVar, j, f2, o92Var, (i & 32) != 0 ? 3 : 0);
    }

    static void l0(n92 n92Var, lj3 lj3Var, ad0 ad0Var, int i) {
        if ((i & 16) != 0) {
            ad0Var = null;
        }
        n92Var.V(lj3Var, ad0Var);
    }

    static long o0(long j, long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (j2 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - Float.intBitsToFloat((int) (j2 & 4294967295L));
        return (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L);
    }

    static void v0(n92 n92Var, lj3 lj3Var, long j, long j2, long j3, long j4, float f, s81 s81Var, int i, int i2) {
        n92Var.t0(lj3Var, (i2 & 2) != 0 ? 0L : j, j2, (i2 & 8) != 0 ? 0L : j3, (i2 & 16) != 0 ? j2 : j4, (i2 & 32) != 0 ? 1.0f : f, (i2 & 128) != 0 ? null : s81Var, (i2 & 512) != 0 ? 1 : i);
    }

    void A(sj sjVar, long j, float f, o92 o92Var, int i);

    void B(long j, long j2, long j3, float f, int i, tj tjVar, int i2);

    void C0(long j, long j2, long j3, long j4, o92 o92Var, float f);

    eq H0();

    default void J(long j, h13 h13Var, v63 v63Var) {
        v63Var.e(this, getLayoutDirection(), j, new p70((Object) this, (Object) h13Var, (byte) 25));
    }

    void L(long j, long j2, long j3, float f, o92 o92Var, int i);

    void O(long j, float f, float f2, long j2, long j3, float f3, o92 o92Var);

    default long P0() {
        return w02.V(H0().F());
    }

    void T(nf0 nf0Var, float f, long j, float f2, int i);

    void V(lj3 lj3Var, s81 s81Var);

    default long b() {
        return H0().F();
    }

    y64 getLayoutDirection();

    void p0(long j, float f, long j2, float f2, o92 o92Var, int i);

    void q0(nf0 nf0Var, long j, long j2, float f, o92 o92Var, int i);

    void t0(lj3 lj3Var, long j, long j2, long j3, long j4, float f, s81 s81Var, int i);

    void w(sj sjVar, nf0 nf0Var, float f, o92 o92Var, int i);

    void z0(nf0 nf0Var, long j, long j2, long j3, float f, o92 o92Var);
}
