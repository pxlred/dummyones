package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class e96 extends r96 {
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public e96(float f, float f2, float f3, float f4) {
        super(1);
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e96)) {
            return false;
        }
        e96 e96Var = (e96) obj;
        return Float.compare(this.c, e96Var.c) == 0 && Float.compare(this.d, e96Var.d) == 0 && Float.compare(this.e, e96Var.e) == 0 && Float.compare(this.f, e96Var.f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f) + yf9.b(this.e, yf9.b(this.d, Float.hashCode(this.c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbP = wl1.p("QuadTo(x1=", this.c, ", y1=", this.d, ", x2=");
        sbP.append(this.e);
        sbP.append(", y2=");
        sbP.append(this.f);
        sbP.append(")");
        return sbP.toString();
    }
}
