package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class g68 extends pl5 {
    public final zg9 b;

    public g68(zg9 zg9Var) {
        this.b = zg9Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        return new j68(this.b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g68) || !((g68) obj).b.equals(this.b)) {
            return false;
        }
        nb0 nb0Var = t.j0;
        return nb0Var.equals(nb0Var);
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        ((j68) kl5Var).t0 = this.b;
    }

    public final int hashCode() {
        return (Float.hashCode(-1.0f) + (Float.hashCode(-1.0f) * 31) + (this.b.hashCode() * 31)) * 31;
    }
}
