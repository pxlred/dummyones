package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class mf2 extends pl5 {
    public final oe9 b;
    public final he9 c;
    public final he9 d;
    public final he9 e;
    public final vf2 f;
    public final zj2 g;
    public final p28 h;
    public final f13 i;
    public final nf2 j;

    public mf2(oe9 oe9Var, he9 he9Var, he9 he9Var2, he9 he9Var3, vf2 vf2Var, zj2 zj2Var, p28 p28Var, f13 f13Var, nf2 nf2Var) {
        this.b = oe9Var;
        this.c = he9Var;
        this.d = he9Var2;
        this.e = he9Var3;
        this.f = vf2Var;
        this.g = zj2Var;
        this.h = p28Var;
        this.i = f13Var;
        this.j = nf2Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        return new uf2(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof mf2)) {
            return false;
        }
        mf2 mf2Var = (mf2) obj;
        return mf2Var.b == this.b && tt3.o0(mf2Var.c, this.c) && tt3.o0(mf2Var.d, this.d) && tt3.o0(mf2Var.e, this.e) && mf2Var.f.equals(this.f) && tt3.o0(mf2Var.g, this.g) && mf2Var.h == this.h && mf2Var.i == this.i && tt3.o0(mf2Var.j, this.j);
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        uf2 uf2Var = (uf2) kl5Var;
        uf2Var.t0 = this.b;
        j58 j58Var = uf2Var.C0;
        uf2Var.u0 = this.c;
        uf2Var.v0 = this.d;
        uf2Var.w0 = this.e;
        uf2Var.x0 = this.f;
        uf2Var.y0 = this.g;
        p28 p28Var = uf2Var.B0;
        p28 p28Var2 = this.h;
        if (p28Var != p28Var2) {
            uf2Var.B0 = p28Var2;
            ww6 ww6Var = r55.l;
            if (j58Var == ie2.k0) {
                gq3.a("In order to provide locals you must override providedValues: ModifierLocalMap");
            }
            if (!j58Var.r(ww6Var)) {
                gq3.a("Any provided key must be initially provided in the overridden providedValues: ModifierLocalMap property. Key " + ww6Var + " was not found.");
            }
            j58Var.k0.setValue(p28Var2);
        }
        uf2Var.z0 = this.i;
        uf2Var.A0 = this.j;
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        he9 he9Var = this.c;
        int iHashCode2 = (iHashCode + (he9Var != null ? he9Var.hashCode() : 0)) * 31;
        he9 he9Var2 = this.d;
        int iHashCode3 = (iHashCode2 + (he9Var2 != null ? he9Var2.hashCode() : 0)) * 31;
        he9 he9Var3 = this.e;
        return this.h.hashCode() + (this.j.hashCode() * 31) + ((this.i.hashCode() + ((this.g.a.hashCode() + ((this.f.a.hashCode() + ((iHashCode3 + (he9Var3 != null ? he9Var3.hashCode() : 0)) * 31)) * 31)) * 31)) * 31);
    }
}
