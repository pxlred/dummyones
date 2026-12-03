package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xi7 implements ep3 {
    public final boolean a;
    public final float b;
    public final long c;
    public final p08 d;
    public final boolean e;

    public xi7(boolean z, float f, long j, p08 p08Var, boolean z2) {
        if (p08Var == null) {
            d72 d72Var = d72.b(f, Float.NaN) ? null : new d72(f);
            p08Var = d72Var != null ? hk7.b(d72Var.X) : null;
            if (p08Var == null) {
                p08Var = oz.z;
            }
        }
        this.a = z;
        this.b = f;
        this.c = j;
        this.d = p08Var;
        this.e = z2;
    }

    @Override // defpackage.ep3
    public final b02 a(aq5 aq5Var) {
        return new i02(aq5Var, this.a, this.b, new h02(this, (byte) 3), this.d, this.e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xi7)) {
            return false;
        }
        xi7 xi7Var = (xi7) obj;
        return this.a == xi7Var.a && d72.b(this.b, xi7Var.b) && di9.a(this.c, xi7Var.c) && this.d.equals(xi7Var.d) && this.e == xi7Var.e;
    }

    @Override // defpackage.ep3
    public final int hashCode() {
        return Boolean.hashCode(true) + u06.d(u06.d(u06.d((this.d.hashCode() + wl1.c(this.c, yf9.b(this.b, Boolean.hashCode(this.a) * 31, 961), 31)) * 31, 31, true), 31, this.e), 31, true);
    }
}
