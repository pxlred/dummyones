package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class h22 {
    public final boolean a;
    public final boolean b;
    public final xs7 c;
    public final boolean d;
    public final boolean e;
    public final String f;
    public final byte g;
    public final float h;
    public final float i;
    public final float j;

    public h22(boolean z, boolean z2, boolean z3, boolean z4, int i) {
        z = (i & 1) != 0 ? true : z;
        z2 = (i & 2) != 0 ? true : z2;
        this.a = z;
        this.b = z2;
        this.c = xs7.X;
        this.d = z3;
        this.e = z4;
        this.f = "";
        this.g = (byte) 2;
        this.h = Float.NaN;
        this.i = Float.NaN;
        this.j = Float.NaN;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h22)) {
            return false;
        }
        h22 h22Var = (h22) obj;
        if (this.a != h22Var.a || this.b != h22Var.b || this.c != h22Var.c || this.d != h22Var.d || this.e != h22Var.e || this.g != h22Var.g || !d72.b(this.h, h22Var.h) || !d72.b(this.i, h22Var.i)) {
            return false;
        }
        float f = h22Var.j;
        float f2 = this.j;
        return (Float.isNaN(f2) && Float.isNaN(f)) || f2 == f;
    }

    public final int hashCode() {
        return yf9.b(this.j, yf9.b(this.i, yf9.b(this.h, (u06.d(u06.d((this.c.hashCode() + u06.d(Boolean.hashCode(this.a) * 31, 31, this.b)) * 31, 31, this.d), 31, this.e) + this.g) * 961, 31), 31), 31);
    }
}
