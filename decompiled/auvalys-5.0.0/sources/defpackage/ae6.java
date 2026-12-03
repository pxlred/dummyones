package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ae6 {
    public final hx2 a;
    public final boolean b;
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final float k;
    public final float l;
    public final float m;
    public final f90 n;

    public ae6(hx2 hx2Var, boolean z, float f, float f2, float f3, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, float f4, float f5, float f6, f90 f90Var) {
        this.a = hx2Var;
        this.b = z;
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = z2;
        this.g = z3;
        this.h = z4;
        this.i = z5;
        this.j = z6;
        this.k = f4;
        this.l = f5;
        this.m = f6;
        this.n = f90Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ae6)) {
            return false;
        }
        ae6 ae6Var = (ae6) obj;
        return this.a == ae6Var.a && this.b == ae6Var.b && Float.compare(this.c, ae6Var.c) == 0 && Float.compare(this.d, ae6Var.d) == 0 && Float.compare(this.e, ae6Var.e) == 0 && this.f == ae6Var.f && this.g == ae6Var.g && this.h == ae6Var.h && this.i == ae6Var.i && this.j == ae6Var.j && Float.compare(this.k, ae6Var.k) == 0 && Float.compare(this.l, ae6Var.l) == 0 && Float.compare(this.m, ae6Var.m) == 0 && this.n == ae6Var.n;
    }

    public final int hashCode() {
        return this.n.hashCode() + yf9.b(this.m, yf9.b(this.l, yf9.b(this.k, u06.d(u06.d(u06.d(u06.d(u06.d(yf9.b(this.e, yf9.b(this.d, yf9.b(this.c, u06.d(this.a.hashCode() * 31, 31, this.b), 31), 31), 31), 31, this.f), 31, this.g), 31, this.h), 31, this.i), 31, this.j), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Plan(form=");
        sb.append(this.a);
        sb.append(", legacy=");
        sb.append(this.b);
        sb.append(", paddingDp=");
        u06.A(sb, this.c, ", coverDp=", this.d, ", buttonDp=");
        sb.append(this.e);
        sb.append(", showButtons=");
        sb.append(this.f);
        sb.append(", showLike=");
        u06.C(sb, this.g, ", showPrevNext=", this.h, ", showProgress=");
        u06.C(sb, this.i, ", showTime=", this.j, ", titleSp=");
        u06.A(sb, this.k, ", artistSp=", this.l, ", timeSp=");
        sb.append(this.m);
        sb.append(", badge=");
        sb.append(this.n);
        sb.append(")");
        return sb.toString();
    }
}
