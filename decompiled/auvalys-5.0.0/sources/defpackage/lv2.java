package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class lv2 extends pl5 {
    public final kv2 b;

    public lv2(kv2 kv2Var) {
        this.b = kv2Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        nv2 nv2Var = new nv2();
        nv2Var.s0 = this.b;
        return nv2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof lv2) && tt3.o0(this.b, ((lv2) obj).b);
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        nv2 nv2Var = (nv2) kl5Var;
        nv2Var.s0.a.j(nv2Var);
        kv2 kv2Var = this.b;
        nv2Var.s0 = kv2Var;
        kv2Var.a.b(nv2Var);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "FocusRequesterElement(focusRequester=" + this.b + ")";
    }
}
