package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class eb4 extends pl5 {
    public final f13 b;
    public final bb4 c;
    public final q26 d;
    public final boolean e;
    public final boolean f;

    public eb4(f13 f13Var, bb4 bb4Var, q26 q26Var, boolean z, boolean z2) {
        this.b = f13Var;
        this.c = bb4Var;
        this.d = q26Var;
        this.e = z;
        this.f = z2;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        return new hb4(this.b, this.c, this.d, this.e, this.f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eb4)) {
            return false;
        }
        eb4 eb4Var = (eb4) obj;
        return this.b == eb4Var.b && tt3.o0(this.c, eb4Var.c) && this.d == eb4Var.d && this.e == eb4Var.e && this.f == eb4Var.f;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        hb4 hb4Var = (hb4) kl5Var;
        hb4Var.s0 = this.b;
        hb4Var.t0 = this.c;
        q26 q26Var = hb4Var.u0;
        q26 q26Var2 = this.d;
        if (q26Var != q26Var2) {
            hb4Var.u0 = q26Var2;
            y32.L(hb4Var);
        }
        boolean z = hb4Var.v0;
        boolean z2 = this.e;
        boolean z3 = this.f;
        if (z == z2 && hb4Var.w0 == z3) {
            return;
        }
        hb4Var.v0 = z2;
        hb4Var.w0 = z3;
        hb4Var.r1();
        y32.L(hb4Var);
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + u06.d((this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31)) * 31, 31, this.e);
    }
}
