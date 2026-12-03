package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class pf9 extends pl5 {
    public final xa4 b;

    public pf9(xa4 xa4Var) {
        this.b = xa4Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        qf9 qf9Var = new qf9();
        qf9Var.s0 = this.b;
        return qf9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof pf9) && tt3.o0(this.b, ((pf9) obj).b);
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        ((qf9) kl5Var).s0 = this.b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "TraversablePrefetchStateModifierElement(prefetchState=" + this.b + ")";
    }
}
