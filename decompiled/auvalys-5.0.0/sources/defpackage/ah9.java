package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ah9 {
    public static final ah9 d = new ah9(1.0f, 1.0f, 0.0f);
    public final float a;
    public final float b;
    public final float c;

    public ah9(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ah9)) {
            return false;
        }
        ah9 ah9Var = (ah9) obj;
        return Float.compare(this.a, ah9Var.a) == 0 && Float.compare(this.b, ah9Var.b) == 0 && Float.compare(this.c, ah9Var.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + yf9.b(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbP = wl1.p("Twinkle(alpha=", this.a, ", scale=", this.b, ", turn=");
        sbP.append(this.c);
        sbP.append(")");
        return sbP.toString();
    }
}
