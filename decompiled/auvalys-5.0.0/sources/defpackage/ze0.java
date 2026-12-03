package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class ze0 extends pl5 {
    public final bf0 b;

    public ze0(bf0 bf0Var) {
        this.b = bf0Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        cf0 cf0Var = new cf0();
        cf0Var.s0 = this.b;
        return cf0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ze0) {
            return tt3.o0(this.b, ((ze0) obj).b);
        }
        return false;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        cf0 cf0Var = (cf0) kl5Var;
        bf0 bf0Var = cf0Var.s0;
        if (bf0Var != null) {
            bf0Var.a.j(cf0Var);
        }
        bf0 bf0Var2 = this.b;
        if (bf0Var2 != null) {
            bf0Var2.a.b(cf0Var);
        }
        cf0Var.s0 = bf0Var2;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
