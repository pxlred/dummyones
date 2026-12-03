package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class c74 extends pl5 {
    public final Object b;

    public c74(Object obj) {
        this.b = obj;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        d74 d74Var = new d74();
        d74Var.s0 = this.b;
        return d74Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c74) && this.b.equals(((c74) obj).b);
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        ((d74) kl5Var).s0 = this.b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "LayoutIdElement(layoutId=" + this.b + ")";
    }
}
