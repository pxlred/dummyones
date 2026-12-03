package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ma3 extends pl5 {
    public final s08 b;
    public final f13 c;

    public ma3(s08 s08Var, f13 f13Var) {
        this.b = s08Var;
        this.c = f13Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        return new na3(this.b, this.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ma3) {
            ma3 ma3Var = (ma3) obj;
            if (this.b == ma3Var.b && this.c.equals(ma3Var.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        na3 na3Var = (na3) kl5Var;
        na3Var.getClass();
        na3Var.s0 = this.b;
        na3Var.t0 = this.c;
        y12.i0(na3Var);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }
}
