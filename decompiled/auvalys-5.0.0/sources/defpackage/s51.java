package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class s51 implements t51 {
    public final rj5 a;
    public final float b;

    public s51(rj5 rj5Var, float f) {
        rj5Var.getClass();
        this.a = rj5Var;
        this.b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s51)) {
            return false;
        }
        s51 s51Var = (s51) obj;
        return this.a == s51Var.a && Float.compare(this.b, s51Var.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Running(step=" + this.a + ", progress=" + this.b + ")";
    }
}
