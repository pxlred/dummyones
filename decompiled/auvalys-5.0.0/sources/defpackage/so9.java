package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class so9 extends d76 {
    public final e86 j0 = n62.N(new f68(0));
    public final e86 k0 = n62.N(Boolean.FALSE);
    public final po9 l0;
    public final e86 m0;
    public float n0;
    public s81 o0;

    public so9(l73 l73Var) {
        po9 po9Var = new po9(l73Var);
        po9Var.f = new qg8((Object) this, (byte) 17);
        this.l0 = po9Var;
        this.m0 = new e86(dj9.a, js5.Z);
        this.n0 = 1.0f;
    }

    @Override // defpackage.d76
    public final boolean a(float f) {
        this.n0 = f;
        return true;
    }

    @Override // defpackage.d76
    public final boolean c(s81 s81Var) {
        this.o0 = s81Var;
        return true;
    }

    @Override // defpackage.d76
    public final long g() {
        return ((f68) this.j0.getValue()).a;
    }

    @Override // defpackage.d76
    public final void h(n92 n92Var) {
        s81 s81Var = this.o0;
        po9 po9Var = this.l0;
        if (s81Var == null) {
            s81Var = (s81) po9Var.g.getValue();
        }
        if (((Boolean) this.k0.getValue()).booleanValue() && n92Var.getLayoutDirection() == y64.Y) {
            long jP0 = n92Var.P0();
            eq eqVarH0 = n92Var.H0();
            long jF = eqVarH0.F();
            eqVarH0.z().i();
            try {
                ((n85) eqVarH0.Y).I(-1.0f, 1.0f, jP0);
                po9Var.e(n92Var, this.n0, s81Var);
            } finally {
                wl1.t(eqVarH0, jF);
            }
        } else {
            po9Var.e(n92Var, this.n0, s81Var);
        }
        this.m0.getValue();
    }
}
