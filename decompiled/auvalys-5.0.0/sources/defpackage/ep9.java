package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class ep9 extends pl5 {
    public final oe9 b;
    public final he9 c;
    public final vf2 d;
    public final zj2 e;
    public final p28 f;

    public ep9(oe9 oe9Var, he9 he9Var, vf2 vf2Var, zj2 zj2Var, p28 p28Var) {
        this.b = oe9Var;
        this.c = he9Var;
        this.d = vf2Var;
        this.e = zj2Var;
        this.f = p28Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        fp9 fp9Var = new fp9();
        fp9Var.s0 = this.c;
        fp9Var.t0 = this.d;
        fp9Var.u0 = this.e;
        fp9Var.v0 = this.f;
        return fp9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ep9) {
            ep9 ep9Var = (ep9) obj;
            return this.b == ep9Var.b && tt3.o0(this.c, ep9Var.c) && this.d.equals(ep9Var.d) && tt3.o0(this.e, ep9Var.e) && this.f == ep9Var.f;
        }
        return false;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        fp9 fp9Var = (fp9) kl5Var;
        fp9Var.getClass();
        fp9Var.s0 = this.c;
        fp9Var.t0 = this.d;
        fp9Var.u0 = this.e;
        fp9Var.v0 = this.f;
    }

    public final int hashCode() {
        return this.f.hashCode() + ((this.e.a.hashCode() + ((this.d.a.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "VeilModifierElement(transition=" + this.b + ", veilAnimation=" + this.c + ", enter=" + this.d + ", exit=" + this.e + ", mutableTransformState=" + this.f + ")";
    }
}
