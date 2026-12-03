package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fu2 {
    public final float a;
    public final ae0 b;
    public final ae0 c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;
    public final float j;
    public final float k;
    public final float l;
    public final float m;
    public final ae0 n;
    public final float o;
    public final float p;
    public final boolean q;

    public fu2(float f, ae0 ae0Var, ae0 ae0Var2, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, ae0 ae0Var3, float f12, float f13, boolean z) {
        this.a = f;
        this.b = ae0Var;
        this.c = ae0Var2;
        this.d = f2;
        this.e = f3;
        this.f = f4;
        this.g = f5;
        this.h = f6;
        this.i = f7;
        this.j = f8;
        this.k = f9;
        this.l = f10;
        this.m = f11;
        this.n = ae0Var3;
        this.o = f12;
        this.p = f13;
        this.q = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fu2)) {
            return false;
        }
        fu2 fu2Var = (fu2) obj;
        return Float.compare(this.a, fu2Var.a) == 0 && tt3.o0(this.b, fu2Var.b) && this.c.equals(fu2Var.c) && Float.compare(this.d, fu2Var.d) == 0 && Float.compare(this.e, fu2Var.e) == 0 && Float.compare(this.f, fu2Var.f) == 0 && Float.compare(this.g, fu2Var.g) == 0 && Float.compare(this.h, fu2Var.h) == 0 && Float.compare(this.i, fu2Var.i) == 0 && Float.compare(this.j, fu2Var.j) == 0 && Float.compare(this.k, fu2Var.k) == 0 && Float.compare(this.l, fu2Var.l) == 0 && Float.compare(this.m, fu2Var.m) == 0 && this.n.equals(fu2Var.n) && Float.compare(this.o, fu2Var.o) == 0 && Float.compare(this.p, fu2Var.p) == 0 && this.q == fu2Var.q;
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.a) * 31;
        ae0 ae0Var = this.b;
        return Boolean.hashCode(this.q) + yf9.b(this.p, yf9.b(this.o, (this.n.hashCode() + yf9.b(this.m, yf9.b(this.l, yf9.b(this.k, yf9.b(this.j, yf9.b(this.i, yf9.b(this.h, yf9.b(this.g, yf9.b(this.f, yf9.b(this.e, yf9.b(this.d, (this.c.hashCode() + ((iHashCode + (ae0Var == null ? 0 : ae0Var.hashCode())) * 31)) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31)) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FocusGeometry(unit=");
        sb.append(this.a);
        sb.append(", panel=");
        sb.append(this.b);
        sb.append(", cover=");
        sb.append(this.c);
        sb.append(", textLeft=");
        sb.append(this.d);
        sb.append(", textRight=");
        u06.A(sb, this.e, ", titleBase=", this.f, ", artistBase=");
        u06.A(sb, this.g, ", titleSize=", this.h, ", artistSize=");
        u06.A(sb, this.i, ", markLeft=", this.j, ", markTop=");
        u06.A(sb, this.k, ", markSize=", this.l, ", nameSize=");
        sb.append(this.m);
        sb.append(", area=");
        sb.append(this.n);
        sb.append(", textUnits=");
        u06.A(sb, this.o, ", anchorShare=", this.p, ", landscape=");
        return u06.t(sb, this.q, ")");
    }
}
