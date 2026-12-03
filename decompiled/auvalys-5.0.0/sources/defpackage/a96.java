package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class a96 extends r96 {
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;

    public a96(float f, float f2, float f3, float f4, float f5, float f6) {
        super(2);
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
        this.g = f5;
        this.h = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a96)) {
            return false;
        }
        a96 a96Var = (a96) obj;
        return Float.compare(this.c, a96Var.c) == 0 && Float.compare(this.d, a96Var.d) == 0 && Float.compare(this.e, a96Var.e) == 0 && Float.compare(this.f, a96Var.f) == 0 && Float.compare(this.g, a96Var.g) == 0 && Float.compare(this.h, a96Var.h) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.h) + yf9.b(this.g, yf9.b(this.f, yf9.b(this.e, yf9.b(this.d, Float.hashCode(this.c) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbP = wl1.p("CurveTo(x1=", this.c, ", y1=", this.d, ", x2=");
        u06.A(sbP, this.e, ", y2=", this.f, ", x3=");
        sbP.append(this.g);
        sbP.append(", y3=");
        sbP.append(this.h);
        sbP.append(")");
        return sbP.toString();
    }
}
