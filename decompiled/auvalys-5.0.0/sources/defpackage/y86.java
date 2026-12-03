package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class y86 extends r96 {
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final boolean g;
    public final float h;
    public final float i;

    public y86(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5) {
        super(3);
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = z;
        this.g = z2;
        this.h = f4;
        this.i = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y86)) {
            return false;
        }
        y86 y86Var = (y86) obj;
        return Float.compare(this.c, y86Var.c) == 0 && Float.compare(this.d, y86Var.d) == 0 && Float.compare(this.e, y86Var.e) == 0 && this.f == y86Var.f && this.g == y86Var.g && Float.compare(this.h, y86Var.h) == 0 && Float.compare(this.i, y86Var.i) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.i) + yf9.b(this.h, u06.d(u06.d(yf9.b(this.e, yf9.b(this.d, Float.hashCode(this.c) * 31, 31), 31), 31, this.f), 31, this.g), 31);
    }

    public final String toString() {
        StringBuilder sbP = wl1.p("ArcTo(horizontalEllipseRadius=", this.c, ", verticalEllipseRadius=", this.d, ", theta=");
        sbP.append(this.e);
        sbP.append(", isMoreThanHalf=");
        sbP.append(this.f);
        sbP.append(", isPositiveArc=");
        sbP.append(this.g);
        sbP.append(", arcStartX=");
        sbP.append(this.h);
        sbP.append(", arcStartY=");
        sbP.append(this.i);
        sbP.append(")");
        return sbP.toString();
    }
}
