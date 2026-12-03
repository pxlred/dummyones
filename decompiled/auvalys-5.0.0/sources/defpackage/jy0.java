package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jy0 extends pl5 {
    public final qg0 b;

    public jy0(qg0 qg0Var) {
        this.b = qg0Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        iy0 iy0Var = new iy0();
        iy0Var.s0 = this.b;
        return iy0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof jy0) {
            return this.b == ((jy0) obj).b;
        }
        return false;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        iy0 iy0Var = (iy0) kl5Var;
        iy0Var.s0 = this.b;
        y32.L(iy0Var);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
