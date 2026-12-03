package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qp1 {
    public final float a;
    public final float b;
    public final float c;

    public qp1(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qp1)) {
            return false;
        }
        qp1 qp1Var = (qp1) obj;
        return Float.compare(this.a, qp1Var.a) == 0 && Float.compare(this.b, qp1Var.b) == 0 && Float.compare(this.c, qp1Var.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + yf9.b(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbP = wl1.p("CropFrame(scale=", this.a, ", x=", this.b, ", y=");
        sbP.append(this.c);
        sbP.append(")");
        return sbP.toString();
    }
}
