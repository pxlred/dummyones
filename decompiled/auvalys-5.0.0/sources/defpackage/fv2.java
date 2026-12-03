package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class fv2 extends pl5 {
    public final hv2 b;

    public fv2(hv2 hv2Var) {
        this.b = hv2Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        jv2 jv2Var = new jv2();
        jv2Var.s0 = this.b;
        return jv2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof fv2) && this.b.equals(((fv2) obj).b);
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        ((jv2) kl5Var).s0 = this.b;
    }

    public final int hashCode() {
        return this.b.a.hashCode();
    }

    public final String toString() {
        return "FocusPropertiesElement(scope=" + this.b + ")";
    }
}
