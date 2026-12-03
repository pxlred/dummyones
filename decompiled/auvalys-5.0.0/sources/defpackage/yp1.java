package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yp1 extends d76 {
    public final d76 j0;
    public final lj1 k0;
    public final long l0;
    public final boolean m0;
    public fa9 o0;
    public boolean p0;
    public s81 r0;
    public d76 s0;
    public final long t0;
    public final b86 n0 = new b86(0);
    public float q0 = 1.0f;

    /* JADX WARN: Removed duplicated region for block: B:20:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public yp1(d76 d76Var, d76 d76Var2, lj1 lj1Var, long j, boolean z, boolean z2) {
        this.j0 = d76Var2;
        this.k0 = lj1Var;
        this.l0 = j;
        this.m0 = z;
        this.s0 = d76Var;
        long jG = d76Var != null ? d76Var.g() : 0L;
        long jG2 = d76Var2 != null ? d76Var2.g() : 0L;
        boolean z3 = jG != 9205357640488583168L;
        boolean z4 = jG2 != 9205357640488583168L;
        if (!z2) {
            jG = (z3 && z4) ? (Float.floatToRawIntBits(Math.max(Float.intBitsToFloat((int) (jG >> 32)), Float.intBitsToFloat((int) (jG2 >> 32)))) << 32) | (4294967295L & Float.floatToRawIntBits(Math.max(Float.intBitsToFloat((int) (jG & 4294967295L)), Float.intBitsToFloat((int) (jG2 & 4294967295L))))) : 9205357640488583168L;
        } else if (z4) {
            jG = jG2;
        } else if (!z3) {
        }
        this.t0 = jG;
    }

    @Override // defpackage.d76
    public final boolean a(float f) {
        this.q0 = f;
        return true;
    }

    @Override // defpackage.d76
    public final boolean c(s81 s81Var) {
        this.r0 = s81Var;
        return true;
    }

    @Override // defpackage.d76
    public final long g() {
        return this.t0;
    }

    @Override // defpackage.d76
    public final void h(n92 n92Var) {
        boolean z = this.p0;
        d76 d76Var = this.j0;
        if (z) {
            j(n92Var, d76Var, this.q0);
            return;
        }
        fa9 fa9Var = this.o0;
        if (fa9Var == null) {
            fa9Var = new fa9(rl5.a());
            this.o0 = fa9Var;
        }
        float fD = ta2.d(fa9.a(fa9Var.X)) / ta2.d(this.l0);
        float fA = v62.A(fD, 0.0f, 1.0f);
        float f = this.q0;
        float f2 = fA * f;
        if (this.m0) {
            f -= f2;
        }
        this.p0 = fD >= 1.0f;
        j(n92Var, this.s0, f);
        j(n92Var, d76Var, f2);
        if (this.p0) {
            this.s0 = null;
        } else {
            b86 b86Var = this.n0;
            b86Var.i(b86Var.h() + 1);
        }
    }

    public final void j(n92 n92Var, d76 d76Var, float f) {
        if (d76Var == null || f <= 0.0f) {
            return;
        }
        long jB = n92Var.b();
        long jG = d76Var.g();
        long jC0 = (jG == 9205357640488583168L || f68.c(jG) || jB == 9205357640488583168L || f68.c(jB)) ? jB : y32.c0(jG, this.k0.b(jG, jB));
        if (jB == 9205357640488583168L || f68.c(jB)) {
            d76Var.e(n92Var, jC0, f, this.r0);
            return;
        }
        float fIntBitsToFloat = (Float.intBitsToFloat((int) (jB >> 32)) - Float.intBitsToFloat((int) (jC0 >> 32))) / 2.0f;
        float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (jB & 4294967295L)) - Float.intBitsToFloat((int) (jC0 & 4294967295L))) / 2.0f;
        ((n85) n92Var.H0().Y).E(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat, fIntBitsToFloat2);
        try {
            d76Var.e(n92Var, jC0, f, this.r0);
        } finally {
            float f2 = -fIntBitsToFloat;
            float f3 = -fIntBitsToFloat2;
            ((n85) n92Var.H0().Y).E(f2, f3, f2, f3);
        }
    }
}
