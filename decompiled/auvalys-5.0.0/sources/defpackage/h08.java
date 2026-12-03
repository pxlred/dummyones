package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class h08 extends pl5 {
    public final s08 b;
    public final f13 c;

    public h08(s08 s08Var, f13 f13Var) {
        this.b = s08Var;
        this.c = f13Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        return new l08(this.b, this.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h08) {
            h08 h08Var = (h08) obj;
            if (this.b == h08Var.b && this.c.equals(h08Var.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        l08 l08Var = (l08) kl5Var;
        l08Var.getClass();
        l08Var.s0 = this.b;
        l08Var.t0 = this.c;
        y12.i0(l08Var);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }
}
