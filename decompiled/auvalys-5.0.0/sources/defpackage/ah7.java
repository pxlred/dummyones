package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ah7 {
    public final float a;
    public final float b;

    public ah7(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public static float a(ah7 ah7Var, ah7 ah7Var2) {
        float f = ah7Var.a;
        float f2 = ah7Var.b;
        double d = f - ah7Var2.a;
        double d2 = f2 - ah7Var2.b;
        return (float) Math.sqrt((d2 * d2) + (d * d));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ah7) {
            ah7 ah7Var = (ah7) obj;
            if (this.a == ah7Var.a && this.b == ah7Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.b) + (Float.floatToIntBits(this.a) * 31);
    }

    public final String toString() {
        return "(" + this.a + ',' + this.b + ')';
    }
}
