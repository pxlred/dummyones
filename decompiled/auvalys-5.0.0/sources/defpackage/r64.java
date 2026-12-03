package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class r64 extends pl5 {
    public final q64 b;

    public r64(q64 q64Var) {
        q64Var.getClass();
        this.b = q64Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        q64 q64Var = this.b;
        q64Var.getClass();
        s64 s64Var = new s64();
        s64Var.s0 = q64Var;
        return s64Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof r64) {
            return tt3.o0(this.b, ((r64) obj).b);
        }
        return false;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        s64 s64Var = (s64) kl5Var;
        s64Var.getClass();
        q64 q64Var = s64Var.s0;
        q64 q64Var2 = this.b;
        if (!tt3.o0(q64Var, q64Var2)) {
            s64Var.s0.d(null);
            q64Var2.getClass();
            s64Var.s0 = q64Var2;
        }
        y12.i0(s64Var);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
