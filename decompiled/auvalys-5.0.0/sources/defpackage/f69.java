package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class f69 extends pl5 {
    public final b89 b;

    public f69(b89 b89Var) {
        this.b = b89Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        return new g69(this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f69)) {
            return false;
        }
        return tt3.o0(this.b, ((f69) obj).b);
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        g69 g69Var = (g69) kl5Var;
        g69Var.getClass();
        b89 b89VarP = ut8.p(this.b, eh9.A0(g69Var).D0);
        g69Var.r1(b89VarP, (zv2) dt1.M(g69Var, jg1.l));
        s08 s08Var = g69Var.u0;
        if (s08Var == null) {
            throw um2.c("Min size state is not set.");
        }
        s08.a(s08Var, null, null, b89VarP, 23);
        d6.O(g69Var);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
