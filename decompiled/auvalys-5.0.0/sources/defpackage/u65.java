package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class u65 extends pl5 {
    public final int b;
    public final int c;
    public final w65 d;
    public final float e;

    public u65(int i, int i2, w65 w65Var, float f) {
        this.b = i;
        this.c = i2;
        this.d = w65Var;
        this.e = f;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        return new v65(this.b, this.c, this.d, this.e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u65)) {
            return false;
        }
        u65 u65Var = (u65) obj;
        return this.b == u65Var.b && this.c == u65Var.c && tt3.o0(this.d, u65Var.d) && d72.b(this.e, u65Var.e);
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        v65 v65Var = (v65) kl5Var;
        v65Var.B0.setValue(this.d);
        v65Var.C0.setValue(new t65());
        int i = v65Var.s0;
        int i2 = this.b;
        int i3 = this.c;
        float f = this.e;
        if (i == i2 && v65Var.t0 == 1200 && v65Var.u0 == i3 && d72.b(v65Var.v0, f)) {
            return;
        }
        v65Var.s0 = i2;
        v65Var.t0 = (short) 1200;
        v65Var.u0 = i3;
        v65Var.v0 = f;
        v65Var.s1();
    }

    public final int hashCode() {
        return Float.hashCode(this.e) + ((this.d.hashCode() + fo0.d(this.c, fo0.d(1200, fo0.d(0, Integer.hashCode(this.b) * 31, 31), 31), 31)) * 31);
    }

    public final String toString() {
        String strC = d72.c(this.e);
        StringBuilder sbU = u06.u("MarqueeModifierElement(iterations=", this.b, ", animationMode=Immediately, delayMillis=1200, initialDelayMillis=", this.c, ", spacing=");
        sbU.append(this.d);
        sbU.append(", velocity=");
        sbU.append(strC);
        sbU.append(")");
        return sbU.toString();
    }
}
