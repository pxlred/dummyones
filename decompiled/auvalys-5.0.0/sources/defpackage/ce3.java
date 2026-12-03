package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ce3 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final int i;
    public final int j;
    public final float k;

    public ce3(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, int i, int i2, float f9) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
        this.f = f6;
        this.g = f7;
        this.h = f8;
        this.i = i;
        this.j = i2;
        this.k = f9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ce3)) {
            return false;
        }
        ce3 ce3Var = (ce3) obj;
        return Float.compare(this.a, ce3Var.a) == 0 && Float.compare(this.b, ce3Var.b) == 0 && Float.compare(this.c, ce3Var.c) == 0 && Float.compare(this.d, ce3Var.d) == 0 && Float.compare(this.e, ce3Var.e) == 0 && Float.compare(this.f, ce3Var.f) == 0 && Float.compare(this.g, ce3Var.g) == 0 && Float.compare(this.h, ce3Var.h) == 0 && this.i == ce3Var.i && this.j == ce3Var.j && Float.compare(this.k, ce3Var.k) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.k) + fo0.d(this.j, fo0.d(this.i, yf9.b(this.h, yf9.b(this.g, yf9.b(this.f, yf9.b(this.e, yf9.b(this.d, yf9.b(this.c, yf9.b(this.b, Float.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbP = wl1.p("HomeMetrics(width=", this.a, ", tile=", this.b, ", wide=");
        u06.A(sbP, this.c, ", feature=", this.d, ", hero=");
        u06.A(sbP, this.e, ", heroHeight=", this.f, ", songColumn=");
        u06.A(sbP, this.g, ", mood=", this.h, ", dialColumns=");
        u06.v(this.i, this.j, ", dialRows=", ", dialCell=", sbP);
        sbP.append(this.k);
        sbP.append(")");
        return sbP.toString();
    }
}
