package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class ln<S> extends pl5 {
    public final he9 b;
    public final zq5 c;
    public final pn d;

    public ln(he9 he9Var, zq5 zq5Var, pn pnVar) {
        this.b = he9Var;
        this.c = zq5Var;
        this.d = pnVar;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        return new on(this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ln)) {
            return false;
        }
        ln lnVar = (ln) obj;
        return tt3.o0(lnVar.b, this.b) && lnVar.c.equals(this.c);
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        on onVar = (on) kl5Var;
        onVar.t0 = this.b;
        onVar.u0 = this.c;
        onVar.v0 = this.d;
    }

    public final int hashCode() {
        int iHashCode = this.d.hashCode() * 31;
        he9 he9Var = this.b;
        return this.c.hashCode() + ((iHashCode + (he9Var != null ? he9Var.hashCode() : 0)) * 31);
    }
}
