package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class y82 extends pl5 {
    public static final o22 f = new o22(17);
    public final gv1 b;
    public final boolean c;
    public final x13 d;
    public final x13 e;

    public y82(gv1 gv1Var, boolean z, x13 x13Var, x13 x13Var2) {
        this.b = gv1Var;
        this.c = z;
        this.d = x13Var;
        this.e = x13Var2;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        c92 c92Var = new c92(f, this.c, null, q26.X);
        c92Var.P0 = this.b;
        c92Var.Q0 = this.d;
        c92Var.R0 = this.e;
        return c92Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || y82.class != obj.getClass()) {
            return false;
        }
        y82 y82Var = (y82) obj;
        return tt3.o0(this.b, y82Var.b) && this.c == y82Var.c && tt3.o0(this.d, y82Var.d) && tt3.o0(this.e, y82Var.e);
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        boolean z;
        c92 c92Var = (c92) kl5Var;
        gv1 gv1Var = c92Var.P0;
        gv1 gv1Var2 = this.b;
        if (tt3.o0(gv1Var, gv1Var2)) {
            z = false;
        } else {
            c92Var.P0 = gv1Var2;
            z = true;
        }
        boolean z2 = z;
        c92Var.Q0 = this.d;
        c92Var.R0 = this.e;
        c92Var.L1(f, this.c, null, q26.X, z2);
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + ((this.e.hashCode() + ((this.d.hashCode() + u06.d(u06.d((q26.X.hashCode() + (this.b.hashCode() * 31)) * 31, 961, this.c), 31, false)) * 31)) * 31);
    }
}
