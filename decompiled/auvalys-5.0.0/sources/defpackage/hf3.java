package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class hf3 extends pl5 {
    public final aq5 b;

    public hf3(aq5 aq5Var) {
        this.b = aq5Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        lf3 lf3Var = new lf3();
        lf3Var.s0 = this.b;
        return lf3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof hf3) && tt3.o0(((hf3) obj).b, this.b);
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        lf3 lf3Var = (lf3) kl5Var;
        aq5 aq5Var = lf3Var.s0;
        aq5 aq5Var2 = this.b;
        if (tt3.o0(aq5Var, aq5Var2)) {
            return;
        }
        lf3Var.t1();
        lf3Var.s0 = aq5Var2;
    }

    public final int hashCode() {
        return this.b.hashCode() * 31;
    }
}
