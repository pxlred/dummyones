package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dw3 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final float g;
    public final int h;
    public final int i;
    public final boolean j;
    public final boolean k;

    public dw3(int i, int i2, int i3, int i4, int i5, int i6, float f, int i7, int i8, boolean z, boolean z2) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = f;
        this.h = i7;
        this.i = i8;
        this.j = z;
        this.k = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dw3)) {
            return false;
        }
        dw3 dw3Var = (dw3) obj;
        return this.a == dw3Var.a && this.b == dw3Var.b && this.c == dw3Var.c && this.d == dw3Var.d && this.e == dw3Var.e && this.f == dw3Var.f && Float.compare(this.g, dw3Var.g) == 0 && this.h == dw3Var.h && this.i == dw3Var.i && this.j == dw3Var.j && this.k == dw3Var.k;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.k) + u06.d(fo0.d(this.i, fo0.d(this.h, yf9.b(this.g, fo0.d(this.f, fo0.d(this.e, fo0.d(this.d, fo0.d(this.c, fo0.d(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31, this.j);
    }

    public final String toString() {
        StringBuilder sbU = u06.u("IslandColors(top=", this.a, ", middle=", this.b, ", bottom=");
        u06.v(this.c, this.d, ", text=", ", accent=", sbU);
        u06.v(this.e, this.f, ", border=", ", borderDp=", sbU);
        sbU.append(this.g);
        sbU.append(", glow=");
        sbU.append(this.h);
        sbU.append(", eq=");
        sbU.append(this.i);
        sbU.append(", sheen=");
        sbU.append(this.j);
        sbU.append(", light=");
        return u06.t(sbU, this.k, ")");
    }
}
