package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class q64 implements f80 {
    public final v63 a;
    public final h13 b;
    public final e86 c;
    public hu3 d;

    public q64(v63 v63Var, h13 h13Var) {
        v63Var.getClass();
        h13Var.getClass();
        this.a = v63Var;
        this.b = h13Var;
        this.c = n62.N(null);
    }

    @Override // defpackage.f80
    public final boolean a() {
        return true;
    }

    @Override // defpackage.f80
    public final void b(n92 n92Var, r02 r02Var, x64 x64Var, h13 h13Var) {
        x64 x64Var2;
        long jE;
        r02Var.getClass();
        if (x64Var == null || (x64Var2 = (x64) this.c.getValue()) == null) {
            return;
        }
        eq eqVarH0 = n92Var.H0();
        long jF = eqVarH0.F();
        eqVarH0.z().i();
        try {
            n85 n85Var = (n85) eqVarH0.Y;
            if (h13Var != null) {
                c().d(n85Var, r02Var, h13Var);
            }
            try {
                jE = x64Var2.i0(x64Var, 0L);
            } catch (Exception unused) {
                jE = dy5.e(x64Var.l(0L), x64Var2.l(0L));
            }
            n85Var.J(-Float.intBitsToFloat((int) (jE >> 32)), -Float.intBitsToFloat((int) (jE & 4294967295L)));
            a52.y(n92Var, this.a);
        } finally {
            wl1.t(eqVarH0, jF);
        }
    }

    public final hu3 c() {
        hu3 hu3Var = this.d;
        if (hu3Var != null) {
            hu3Var.X = 9205357640488583168L;
            hu3Var.Y = 1.0f;
            hu3Var.Z = 1.0f;
            hu3Var.h0 = 1.0f;
            hu3Var.i0 = 1.0f;
            hu3Var.j0 = 0.0f;
            ut8.a(0.5f, 0.5f);
            hu3Var.k0 = null;
            return hu3Var;
        }
        hu3 hu3Var2 = new hu3();
        hu3Var2.X = 9205357640488583168L;
        hu3Var2.Y = 1.0f;
        hu3Var2.Z = 1.0f;
        hu3Var2.h0 = 1.0f;
        hu3Var2.i0 = 1.0f;
        ut8.a(0.5f, 0.5f);
        this.d = hu3Var2;
        return hu3Var2;
    }

    public final void d(yv5 yv5Var) {
        this.c.setValue(yv5Var);
    }
}
