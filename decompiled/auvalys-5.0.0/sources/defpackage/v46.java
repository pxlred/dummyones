package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class v46 extends pl5 {
    public final float b;
    public final float c;
    public final float d;
    public final float e;

    public v46(float f, float f2, float f3, float f4) {
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        boolean z = true;
        boolean z2 = (f >= 0.0f || Float.isNaN(f)) & (f2 >= 0.0f || Float.isNaN(f2)) & (f3 >= 0.0f || Float.isNaN(f3));
        if (f4 < 0.0f && !Float.isNaN(f4)) {
            z = false;
        }
        if (!z2 || !z) {
            eq3.a("Padding must be non-negative");
        }
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        w46 w46Var = new w46();
        w46Var.s0 = this.b;
        w46Var.t0 = this.c;
        w46Var.u0 = this.d;
        w46Var.v0 = this.e;
        w46Var.w0 = true;
        return w46Var;
    }

    public final boolean equals(Object obj) {
        v46 v46Var = obj instanceof v46 ? (v46) obj : null;
        return v46Var != null && d72.b(this.b, v46Var.b) && d72.b(this.c, v46Var.c) && d72.b(this.d, v46Var.d) && d72.b(this.e, v46Var.e);
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        w46 w46Var = (w46) kl5Var;
        w46Var.s0 = this.b;
        w46Var.t0 = this.c;
        w46Var.u0 = this.d;
        w46Var.v0 = this.e;
        w46Var.w0 = true;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + yf9.b(this.e, yf9.b(this.d, yf9.b(this.c, Float.hashCode(this.b) * 31, 31), 31), 31);
    }
}
