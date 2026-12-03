package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class t07 extends pl5 {
    public final boolean b;
    public final f13 c;
    public final boolean d;
    public final b17 e;
    public final float f;

    public t07(boolean z, f13 f13Var, boolean z2, b17 b17Var, float f) {
        this.b = z;
        this.c = f13Var;
        this.d = z2;
        this.e = b17Var;
        this.f = f;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        return new a17(this.b, this.c, this.d, this.e, this.f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t07)) {
            return false;
        }
        t07 t07Var = (t07) obj;
        return this.b == t07Var.b && this.d == t07Var.d && this.c == t07Var.c && tt3.o0(this.e, t07Var.e) && d72.b(this.f, t07Var.f);
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        a17 a17Var = (a17) kl5Var;
        a17Var.v0 = this.c;
        a17Var.w0 = this.d;
        a17Var.x0 = this.e;
        a17Var.y0 = this.f;
        boolean z = a17Var.u0;
        boolean z2 = this.b;
        if (z != z2) {
            a17Var.u0 = z2;
            rr5.Y(a17Var.f1(), null, null, new lv(a17Var, null, (byte) 8), 3);
        }
    }

    public final int hashCode() {
        return Float.hashCode(this.f) + ((this.e.hashCode() + ((this.c.hashCode() + u06.d(Boolean.hashCode(this.b) * 31, 31, this.d)) * 31)) * 31);
    }
}
