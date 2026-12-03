package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class ey5 extends pl5 {
    public final float b;
    public final float c;

    public ey5(float f, float f2) {
        this.b = f;
        this.c = f2;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        hy5 hy5Var = new hy5();
        hy5Var.s0 = this.b;
        hy5Var.t0 = this.c;
        hy5Var.u0 = true;
        return hy5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        ey5 ey5Var = obj instanceof ey5 ? (ey5) obj : null;
        return ey5Var != null && d72.b(this.b, ey5Var.b) && d72.b(this.c, ey5Var.c);
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        hy5 hy5Var = (hy5) kl5Var;
        float f = hy5Var.s0;
        float f2 = this.b;
        boolean zB = d72.b(f, f2);
        float f3 = this.c;
        if (!zB || !d72.b(hy5Var.t0, f3) || !hy5Var.u0) {
            eh9.A0(hy5Var).V(false);
        }
        hy5Var.s0 = f2;
        hy5Var.t0 = f3;
        hy5Var.u0 = true;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + yf9.b(this.c, Float.hashCode(this.b) * 31, 31);
    }

    public final String toString() {
        return u06.o("OffsetModifierElement(x=", d72.c(this.b), ", y=", d72.c(this.c), ", rtlAware=true)");
    }
}
