package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class jy5 extends pl5 {
    public final h13 b;

    public jy5(h13 h13Var) {
        this.b = h13Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        ky5 ky5Var = new ky5();
        ky5Var.s0 = this.b;
        ky5Var.t0 = true;
        return ky5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        jy5 jy5Var = obj instanceof jy5 ? (jy5) obj : null;
        return jy5Var != null && this.b == jy5Var.b;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        ky5 ky5Var = (ky5) kl5Var;
        h13 h13Var = ky5Var.s0;
        h13 h13Var2 = this.b;
        if (h13Var != h13Var2 || !ky5Var.t0) {
            eh9.A0(ky5Var).V(false);
        }
        ky5Var.s0 = h13Var2;
        ky5Var.t0 = true;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "OffsetPxModifier(offset=" + this.b + ", rtlAware=true)";
    }
}
