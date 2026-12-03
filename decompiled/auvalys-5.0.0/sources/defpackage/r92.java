package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class r92 extends pl5 {
    public final h13 b;

    public r92(h13 h13Var) {
        this.b = h13Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        s92 s92Var = new s92();
        s92Var.s0 = this.b;
        return s92Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof r92) {
            return this.b == ((r92) obj).b;
        }
        return false;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        ((s92) kl5Var).s0 = this.b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
