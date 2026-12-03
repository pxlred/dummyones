package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ae0 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public ae0(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ae0)) {
            return false;
        }
        ae0 ae0Var = (ae0) obj;
        return Float.compare(this.a, ae0Var.a) == 0 && Float.compare(this.b, ae0Var.b) == 0 && Float.compare(this.c, ae0Var.c) == 0 && Float.compare(this.d, ae0Var.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + yf9.b(this.c, yf9.b(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbP = wl1.p("Box(left=", this.a, ", top=", this.b, ", right=");
        sbP.append(this.c);
        sbP.append(", bottom=");
        sbP.append(this.d);
        sbP.append(")");
        return sbP.toString();
    }
}
