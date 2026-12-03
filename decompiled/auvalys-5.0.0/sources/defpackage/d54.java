package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class d54 extends pl5 {
    public final h13 b;
    public final h13 c;

    public d54(h13 h13Var, h13 h13Var2) {
        this.b = h13Var;
        this.c = h13Var2;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        f54 f54Var = new f54();
        f54Var.s0 = this.b;
        f54Var.t0 = this.c;
        return f54Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d54)) {
            return false;
        }
        d54 d54Var = (d54) obj;
        return this.b == d54Var.b && this.c == d54Var.c;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        f54 f54Var = (f54) kl5Var;
        f54Var.s0 = this.b;
        f54Var.t0 = this.c;
    }

    public final int hashCode() {
        h13 h13Var = this.b;
        int iHashCode = (h13Var != null ? h13Var.hashCode() : 0) * 31;
        h13 h13Var2 = this.c;
        return iHashCode + (h13Var2 != null ? h13Var2.hashCode() : 0);
    }
}
