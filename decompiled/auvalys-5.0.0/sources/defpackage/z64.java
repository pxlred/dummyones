package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class z64 extends pl5 {
    public final x13 b;

    public z64(x13 x13Var) {
        this.b = x13Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        g74 g74Var = new g74();
        g74Var.s0 = this.b;
        return g74Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof z64) {
            return this.b == ((z64) obj).b;
        }
        return false;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        ((g74) kl5Var).s0 = this.b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
