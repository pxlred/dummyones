package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class y46 extends pl5 {
    public final x46 b;

    public y46(x46 x46Var) {
        this.b = x46Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        a56 a56Var = new a56();
        a56Var.s0 = this.b;
        return a56Var;
    }

    public final boolean equals(Object obj) {
        y46 y46Var = obj instanceof y46 ? (y46) obj : null;
        if (y46Var == null) {
            return false;
        }
        return tt3.o0(this.b, y46Var.b);
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        ((a56) kl5Var).s0 = this.b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
