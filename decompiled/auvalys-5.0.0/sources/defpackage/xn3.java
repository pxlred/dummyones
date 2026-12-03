package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xn3 implements yn3 {
    public final float a;
    public final String b;

    public xn3(String str, float f) {
        str.getClass();
        this.a = f;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xn3)) {
            return false;
        }
        xn3 xn3Var = (xn3) obj;
        return Float.compare(this.a, xn3Var.a) == 0 && tt3.o0(this.b, xn3Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Resolving(progress=" + this.a + ", current=" + this.b + ")";
    }
}
