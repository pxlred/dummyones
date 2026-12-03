package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hk3 extends d76 {
    public final ti3 j0;

    public hk3(ti3 ti3Var) {
        this.j0 = ti3Var;
    }

    @Override // defpackage.d76
    public final long g() {
        ti3 ti3Var = this.j0;
        int iB = ti3Var.b();
        float f = iB > 0 ? iB : Float.NaN;
        return (Float.floatToRawIntBits(ti3Var.a() > 0 ? r6 : Float.NaN) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    @Override // defpackage.d76
    public final void h(n92 n92Var) {
        ti3 ti3Var = this.j0;
        int iB = ti3Var.b();
        float fIntBitsToFloat = iB > 0 ? Float.intBitsToFloat((int) (n92Var.b() >> 32)) / iB : 1.0f;
        int iA = ti3Var.a();
        float fIntBitsToFloat2 = iA > 0 ? Float.intBitsToFloat((int) (n92Var.b() & 4294967295L)) / iA : 1.0f;
        eq eqVarH0 = n92Var.H0();
        long jF = eqVarH0.F();
        eqVarH0.z().i();
        try {
            ((n85) eqVarH0.Y).I(fIntBitsToFloat, fIntBitsToFloat2, 0L);
            ti3Var.e(xf.b(n92Var.H0().z()));
        } finally {
            wl1.t(eqVarH0, jF);
        }
    }
}
