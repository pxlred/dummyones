package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class f76 extends kl5 implements h74, m92 {
    public d76 s0;
    public boolean t0;
    public qd u0;
    public lj1 v0;
    public float w0;
    public s81 x0;

    public static boolean s1(long j) {
        return !f68.a(j, 9205357640488583168L) && (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L))) & Integer.MAX_VALUE) < 2139095040;
    }

    public static boolean t1(long j) {
        return !f68.a(j, 9205357640488583168L) && (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j >> 32))) & Integer.MAX_VALUE) < 2139095040;
    }

    @Override // defpackage.h74
    public final int G0(iz4 iz4Var, x75 x75Var, int i) {
        if (!r1()) {
            return x75Var.s0(i);
        }
        long jU1 = u1(ri1.b(0, i, 0, 0, 13));
        return Math.max(qi1.i(jU1), x75Var.s0(i));
    }

    @Override // defpackage.m92
    public final void K0(r74 r74Var) {
        lt0 lt0Var = r74Var.X;
        long jG = this.s0.g();
        long jFloatToRawIntBits = (Float.floatToRawIntBits(t1(jG) ? Float.intBitsToFloat((int) (jG >> 32)) : Float.intBitsToFloat((int) (lt0Var.b() >> 32))) << 32) | (Float.floatToRawIntBits(s1(jG) ? Float.intBitsToFloat((int) (jG & 4294967295L)) : Float.intBitsToFloat((int) (lt0Var.b() & 4294967295L))) & 4294967295L);
        long jC0 = (Float.intBitsToFloat((int) (lt0Var.b() >> 32)) == 0.0f || Float.intBitsToFloat((int) (lt0Var.b() & 4294967295L)) == 0.0f) ? 0L : y32.c0(jFloatToRawIntBits, this.v0.b(jFloatToRawIntBits, lt0Var.b()));
        long jA = this.u0.a((Math.round(Float.intBitsToFloat((int) (jC0 >> 32))) << 32) | (Math.round(Float.intBitsToFloat((int) (jC0 & 4294967295L))) & 4294967295L), (Math.round(Float.intBitsToFloat((int) (lt0Var.b() >> 32))) << 32) | (Math.round(Float.intBitsToFloat((int) (lt0Var.b() & 4294967295L))) & 4294967295L), r74Var.getLayoutDirection());
        float f = (int) (jA >> 32);
        float f2 = (int) (jA & 4294967295L);
        ((n85) lt0Var.Y.Y).J(f, f2);
        try {
            this.s0.e(r74Var, jC0, this.w0, this.x0);
            ((n85) lt0Var.Y.Y).J(-f, -f2);
            r74Var.d();
        } catch (Throwable th) {
            ((n85) lt0Var.Y.Y).J(-f, -f2);
            throw th;
        }
    }

    @Override // defpackage.h74
    public final int O0(iz4 iz4Var, x75 x75Var, int i) {
        if (!r1()) {
            return x75Var.E(i);
        }
        long jU1 = u1(ri1.b(0, 0, 0, i, 7));
        return Math.max(qi1.j(jU1), x75Var.E(i));
    }

    @Override // defpackage.kl5
    public final boolean g1() {
        return false;
    }

    @Override // defpackage.h74
    public final c85 j(e85 e85Var, x75 x75Var, long j) {
        ud6 ud6VarS = x75Var.S(u1(j));
        return e85Var.c0(ud6VarS.X, ud6VarS.Y, he2.X, new z0(ud6VarS, (byte) 18));
    }

    public final boolean r1() {
        return this.t0 && this.s0.g() != 9205357640488583168L;
    }

    public final String toString() {
        return "PainterModifier(painter=" + this.s0 + ", sizeToIntrinsics=" + this.t0 + ", alignment=" + this.u0 + ", alpha=" + this.w0 + ", colorFilter=" + this.x0 + ")";
    }

    @Override // defpackage.h74
    public final int u(iz4 iz4Var, x75 x75Var, int i) {
        if (!r1()) {
            return x75Var.P(i);
        }
        long jU1 = u1(ri1.b(0, 0, 0, i, 7));
        return Math.max(qi1.j(jU1), x75Var.P(i));
    }

    public final long u1(long j) {
        boolean z = false;
        boolean z2 = qi1.d(j) && qi1.c(j);
        if (qi1.f(j) && qi1.e(j)) {
            z = true;
        }
        if ((!r1() && z2) || z) {
            return qi1.a(qi1.h(j), 0, qi1.g(j), 0, 10, j);
        }
        long jG = this.s0.g();
        int iRound = t1(jG) ? Math.round(Float.intBitsToFloat((int) (jG >> 32))) : qi1.j(j);
        int iRound2 = s1(jG) ? Math.round(Float.intBitsToFloat((int) (jG & 4294967295L))) : qi1.i(j);
        int iG = ri1.g(iRound, j);
        long jFloatToRawIntBits = (Float.floatToRawIntBits(ri1.f(iRound2, j)) & 4294967295L) | (Float.floatToRawIntBits(iG) << 32);
        if (r1()) {
            long jFloatToRawIntBits2 = (Float.floatToRawIntBits(!t1(this.s0.g()) ? Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) : Float.intBitsToFloat((int) (this.s0.g() >> 32))) << 32) | (Float.floatToRawIntBits(!s1(this.s0.g()) ? Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) : Float.intBitsToFloat((int) (this.s0.g() & 4294967295L))) & 4294967295L);
            jFloatToRawIntBits = (Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) == 0.0f || Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) == 0.0f) ? 0L : y32.c0(jFloatToRawIntBits2, this.v0.b(jFloatToRawIntBits2, jFloatToRawIntBits));
        }
        return qi1.a(ri1.g(Math.round(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32))), j), 0, ri1.f(Math.round(Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L))), j), 0, 10, j);
    }

    @Override // defpackage.h74
    public final int x0(iz4 iz4Var, x75 x75Var, int i) {
        if (!r1()) {
            return x75Var.j(i);
        }
        long jU1 = u1(ri1.b(0, i, 0, 0, 13));
        return Math.max(qi1.i(jU1), x75Var.j(i));
    }
}
