package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class a06 extends pl5 {
    public final h13 b;

    public a06(h13 h13Var) {
        this.b = h13Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        b06 b06Var = new b06();
        b06Var.s0 = this.b;
        return b06Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a06) {
            return this.b == ((a06) obj).b;
        }
        return false;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        ((b06) kl5Var).s0 = this.b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
