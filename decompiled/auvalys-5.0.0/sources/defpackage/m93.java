package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class m93 extends pl5 {
    public final b89 b;
    public final byte c;
    public final int d;

    /* JADX WARN: Multi-variable type inference failed */
    public m93(b89 b89Var, int i, int i2) {
        this.b = b89Var;
        this.c = i;
        this.d = i2;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        o93 o93Var = new o93();
        o93Var.s0 = this.b;
        o93Var.t0 = this.c;
        o93Var.u0 = this.d;
        o93Var.w0 = -1;
        o93Var.x0 = -1;
        return o93Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m93)) {
            return false;
        }
        m93 m93Var = (m93) obj;
        return tt3.o0(this.b, m93Var.b) && this.c == m93Var.c && this.d == m93Var.d;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        o93 o93Var = (o93) kl5Var;
        b89 b89Var = o93Var.s0;
        b89 b89Var2 = this.b;
        boolean zO0 = tt3.o0(b89Var, b89Var2);
        byte b = this.c;
        int i = this.d;
        if (zO0 && o93Var.t0 == b && o93Var.u0 == i) {
            return;
        }
        o93Var.s0 = b89Var2;
        o93Var.t0 = b;
        o93Var.u0 = i;
        o93Var.y0 = ut8.p(b89Var2, eh9.A0(o93Var).D0);
        o93Var.v0 = true;
        d6.O(o93Var);
    }

    public final int hashCode() {
        return (((this.b.hashCode() * 31) + this.c) * 31) + this.d;
    }
}
