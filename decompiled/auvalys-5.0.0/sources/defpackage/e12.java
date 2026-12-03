package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class e12 extends pl5 {
    public final zy9 b;
    public final w57 c;

    public e12(zy9 zy9Var, w57 w57Var) {
        this.b = zy9Var;
        this.c = w57Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        f12 f12Var = new f12();
        f12Var.u0 = this.b;
        f12Var.v0 = this.c;
        f12Var.w0 = sd0.r;
        return f12Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e12)) {
            return false;
        }
        e12 e12Var = (e12) obj;
        return tt3.o0(this.b, e12Var.b) && this.c == e12Var.c;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        f12 f12Var = (f12) kl5Var;
        zy9 zy9Var = f12Var.u0;
        zy9 zy9Var2 = this.b;
        boolean zO0 = tt3.o0(zy9Var, zy9Var2);
        w57 w57Var = this.c;
        if (zO0 && w57Var == f12Var.v0) {
            return;
        }
        f12Var.u0 = zy9Var2;
        f12Var.v0 = w57Var;
        f12Var.w0 = new jj2(zy9Var2, f12Var.s0);
        d6.O(f12Var);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }
}
