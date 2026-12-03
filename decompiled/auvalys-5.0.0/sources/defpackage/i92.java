package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class i92 extends pl5 {
    public final h13 b;

    public i92(h13 h13Var) {
        this.b = h13Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        h92 h92Var = new h92();
        h92Var.s0 = this.b;
        return h92Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i92) {
            return this.b == ((i92) obj).b;
        }
        return false;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        ((h92) kl5Var).s0 = this.b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
