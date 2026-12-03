package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class f42 extends pl5 {
    public final ga4 b;

    public f42(ga4 ga4Var) {
        this.b = ga4Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        g42 g42Var = new g42();
        g42Var.s0 = this.b;
        return g42Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f42) && tt3.o0(this.b, ((f42) obj).b);
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        g42 g42Var = (g42) kl5Var;
        ga4 ga4Var = g42Var.s0;
        ga4 ga4Var2 = this.b;
        if (tt3.o0(ga4Var, ga4Var2) || !g42Var.X.r0) {
            return;
        }
        ga4 ga4Var3 = g42Var.s0;
        ga4Var3.e();
        ga4Var3.b = null;
        ga4Var3.c = -1;
        ga4Var2.j = g42Var;
        g42Var.s0 = ga4Var2;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "DisplayingDisappearingItemsElement(animator=" + this.b + ")";
    }
}
