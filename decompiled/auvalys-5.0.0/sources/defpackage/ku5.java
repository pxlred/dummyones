package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class ku5 extends pl5 {
    public final gu5 b;
    public final ju5 c;

    public ku5(gu5 gu5Var, ju5 ju5Var) {
        this.b = gu5Var;
        this.c = ju5Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        return new nu5(this.b, this.c);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ku5)) {
            return false;
        }
        ku5 ku5Var = (ku5) obj;
        return tt3.o0(ku5Var.b, this.b) && tt3.o0(ku5Var.c, this.c);
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        nu5 nu5Var = (nu5) kl5Var;
        nu5Var.s0 = this.b;
        ju5 ju5Var = nu5Var.t0;
        if (ju5Var.a == nu5Var) {
            ju5Var.a = null;
            ju5Var.d = null;
            ju5Var.c = pu5.a;
        }
        ju5 ju5Var2 = this.c;
        if (ju5Var2 == null) {
            ju5Var = new ju5();
            nu5Var.t0 = ju5Var;
        } else if (ju5Var2 != ju5Var) {
            nu5Var.t0 = ju5Var2;
            ju5Var = ju5Var2;
        }
        if (nu5Var.r0) {
            ju5Var.a = nu5Var;
            ju5Var.b = null;
            nu5Var.u0 = null;
            ju5Var.c = new il1(nu5Var, (byte) 28);
            ju5Var.d = nu5Var.f1();
        }
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        ju5 ju5Var = this.c;
        return iHashCode + (ju5Var != null ? ju5Var.hashCode() : 0);
    }
}
