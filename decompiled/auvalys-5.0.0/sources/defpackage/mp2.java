package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class mp2 extends pl5 {
    public final d32 b;
    public final float c;

    public mp2(d32 d32Var, float f) {
        this.b = d32Var;
        this.c = f;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        np2 np2Var = new np2();
        np2Var.s0 = this.b;
        np2Var.t0 = this.c;
        return np2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mp2)) {
            return false;
        }
        mp2 mp2Var = (mp2) obj;
        return this.b == mp2Var.b && this.c == mp2Var.c;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        np2 np2Var = (np2) kl5Var;
        np2Var.s0 = this.b;
        np2Var.t0 = this.c;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + (this.b.hashCode() * 31);
    }
}
