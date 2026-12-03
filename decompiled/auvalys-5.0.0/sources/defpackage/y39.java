package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class y39 extends pl5 {
    public final v13 b;

    public y39(v13 v13Var) {
        this.b = v13Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        return new a49(this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof y39) {
            return this.b == ((y39) obj).b;
        }
        return false;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        ((a49) kl5Var).u0 = this.b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
