package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lb0 {
    public final float a;

    public lb0(float f) {
        this.a = f;
    }

    public final int a(int i, int i2, y64 y64Var) {
        float f = (i2 - i) / 2.0f;
        y64 y64Var2 = y64.X;
        float f2 = this.a;
        if (y64Var != y64Var2) {
            f2 *= -1.0f;
        }
        return Math.round((1.0f + f2) * f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof lb0) && Float.compare(this.a, ((lb0) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return "Horizontal(bias=" + this.a + ")";
    }
}
