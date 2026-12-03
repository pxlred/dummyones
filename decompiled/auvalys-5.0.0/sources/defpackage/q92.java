package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class q92 extends pl5 {
    public final h13 b;

    public q92(h13 h13Var) {
        this.b = h13Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        return new li0(new ni0(), this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof q92) {
            return this.b == ((q92) obj).b;
        }
        return false;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        li0 li0Var = (li0) kl5Var;
        li0Var.u0 = this.b;
        li0Var.r1();
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
