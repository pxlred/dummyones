package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class rf9 extends pl5 {
    public final tb9 b;
    public final aq5 c;
    public final ep3 d;
    public final boolean e;
    public final zi7 f;
    public final f13 g;

    public rf9(tb9 tb9Var, aq5 aq5Var, ep3 ep3Var, boolean z, zi7 zi7Var, f13 f13Var) {
        this.b = tb9Var;
        this.c = aq5Var;
        this.d = ep3Var;
        this.e = z;
        this.f = zi7Var;
        this.g = f13Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        sf9 sf9Var = new sf9(this.c, this.d, false, this.e, null, this.f, this.g);
        sf9Var.Q0 = this.b;
        return sf9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || rf9.class != obj.getClass()) {
            return false;
        }
        rf9 rf9Var = (rf9) obj;
        return this.b == rf9Var.b && tt3.o0(this.c, rf9Var.c) && tt3.o0(this.d, rf9Var.d) && this.e == rf9Var.e && this.f.equals(rf9Var.f) && this.g == rf9Var.g;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        sf9 sf9Var = (sf9) kl5Var;
        tb9 tb9Var = sf9Var.Q0;
        tb9 tb9Var2 = this.b;
        if (tb9Var != tb9Var2) {
            sf9Var.Q0 = tb9Var2;
            y32.L(sf9Var);
        }
        sf9Var.H1(this.c, this.d, false, this.e, null, this.f, this.g);
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        aq5 aq5Var = this.c;
        int iHashCode2 = (iHashCode + (aq5Var != null ? aq5Var.hashCode() : 0)) * 31;
        ep3 ep3Var = this.d;
        return this.g.hashCode() + fo0.d(this.f.a, u06.d(u06.d((iHashCode2 + (ep3Var != null ? ep3Var.hashCode() : 0)) * 31, 31, false), 31, this.e), 31);
    }
}
