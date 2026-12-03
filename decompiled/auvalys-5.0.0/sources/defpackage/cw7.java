package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cw7 extends pl5 {
    public final hw7 b;
    public final long c;
    public final xu7 d;

    public cw7(hw7 hw7Var, long j, xu7 xu7Var) {
        this.b = hw7Var;
        this.c = j;
        this.d = xu7Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        ew7 ew7Var = new ew7();
        ew7Var.u0 = this.b;
        ew7Var.v0 = this.c;
        ew7Var.w0 = this.d;
        cu8 cu8VarA = xt8.a(new zh(ew7Var, (byte) 6));
        ew7Var.r1(cu8VarA);
        ew7Var.x0 = cu8VarA;
        hw7 hw7Var = ew7Var.u0;
        ew7Var.y0 = new fw7(new dw7(ew7Var, (byte) 2), new dw7(ew7Var, (byte) 3), hw7Var);
        ew7Var.z0 = new gw7(new dw7(ew7Var, (byte) 0), hw7Var, new dw7(ew7Var, (byte) 1));
        return ew7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof cw7) {
            cw7 cw7Var = (cw7) obj;
            if (this.b == cw7Var.b && this.c == cw7Var.c && this.d == cw7Var.d) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        ew7 ew7Var = (ew7) kl5Var;
        hw7 hw7Var = ew7Var.u0;
        hw7 hw7Var2 = this.b;
        boolean z = hw7Var2 == hw7Var;
        ew7Var.u0 = hw7Var2;
        ew7Var.v0 = this.c;
        ew7Var.w0 = this.d;
        if (!z) {
            ew7Var.y0 = new fw7(new dw7(ew7Var, (byte) 2), new dw7(ew7Var, (byte) 3), hw7Var2);
            ew7Var.z0 = new gw7(new dw7(ew7Var, (byte) 0), hw7Var2, new dw7(ew7Var, (byte) 1));
        }
        ew7Var.x0.t1();
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.b.hashCode() + (Long.hashCode(this.c) * 31)) * 31);
    }
}
