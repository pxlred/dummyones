package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class wz5 extends pl5 {
    public final h13 b;

    public wz5(h13 h13Var) {
        this.b = h13Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        xz5 xz5Var = new xz5();
        xz5Var.s0 = this.b;
        return xz5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof wz5) {
            return this.b == ((wz5) obj).b;
        }
        return false;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        ((xz5) kl5Var).s0 = this.b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
