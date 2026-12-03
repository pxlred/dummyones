package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class it3 extends pl5 {
    public final mt3 b;

    public it3(mt3 mt3Var) {
        this.b = mt3Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        jt3 jt3Var = new jt3((byte) 0);
        jt3Var.t0 = this.b;
        jt3Var.u0 = true;
        return jt3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        it3 it3Var = obj instanceof it3 ? (it3) obj : null;
        return it3Var != null && this.b == it3Var.b;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        jt3 jt3Var = (jt3) kl5Var;
        jt3Var.t0 = this.b;
        jt3Var.u0 = true;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (this.b.hashCode() * 31);
    }
}
