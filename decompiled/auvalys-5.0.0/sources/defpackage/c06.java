package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class c06 extends pl5 {
    public final h13 b;

    public c06(h13 h13Var) {
        this.b = h13Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        d06 d06Var = new d06();
        d06Var.s0 = this.b;
        d06Var.t0 = -9223372034707292160L;
        return d06Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c06) {
            return this.b == ((c06) obj).b;
        }
        return false;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        d06 d06Var = (d06) kl5Var;
        d06Var.s0 = this.b;
        d06Var.t0 = -9223372034707292160L;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
