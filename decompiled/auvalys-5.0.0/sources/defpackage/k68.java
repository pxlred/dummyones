package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class k68 extends pl5 {
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;

    public /* synthetic */ k68(float f, float f2, float f3, float f4, int i) {
        this((i & 1) != 0 ? Float.NaN : f, (i & 2) != 0 ? Float.NaN : f2, (i & 4) != 0 ? Float.NaN : f3, (i & 8) != 0 ? Float.NaN : f4, true);
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        m68 m68Var = new m68();
        m68Var.s0 = this.b;
        m68Var.t0 = this.c;
        m68Var.u0 = this.d;
        m68Var.v0 = this.e;
        m68Var.w0 = this.f;
        return m68Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k68)) {
            return false;
        }
        k68 k68Var = (k68) obj;
        return d72.b(this.b, k68Var.b) && d72.b(this.c, k68Var.c) && d72.b(this.d, k68Var.d) && d72.b(this.e, k68Var.e) && this.f == k68Var.f;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        m68 m68Var = (m68) kl5Var;
        m68Var.s0 = this.b;
        m68Var.t0 = this.c;
        m68Var.u0 = this.d;
        m68Var.v0 = this.e;
        m68Var.w0 = this.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + yf9.b(this.e, yf9.b(this.d, yf9.b(this.c, Float.hashCode(this.b) * 31, 31), 31), 31);
    }

    public k68(float f, float f2, float f3, float f4, boolean z) {
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = z;
    }
}
