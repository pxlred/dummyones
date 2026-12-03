package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class ex8 extends pl5 {
    public final h13 b;

    public ex8(h13 h13Var) {
        this.b = h13Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        fx8 fx8Var = new fx8(sd0.r);
        fx8Var.v0 = this.b;
        return fx8Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ex8) {
            return this.b == ((ex8) obj).b;
        }
        return false;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        fx8 fx8Var = (fx8) kl5Var;
        h13 h13Var = fx8Var.v0;
        h13 h13Var2 = this.b;
        if (h13Var != h13Var2) {
            fx8Var.v0 = h13Var2;
            f0a f0aVar = fx8Var.w0;
            if (f0aVar != null) {
                zy9 zy9Var = (zy9) h13Var2.b(f0aVar);
                if (tt3.o0(zy9Var, fx8Var.u0)) {
                    return;
                }
                fx8Var.u0 = zy9Var;
                fx8Var.r1();
            }
        }
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
