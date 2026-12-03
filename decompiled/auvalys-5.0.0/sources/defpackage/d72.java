package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class d72 implements Comparable {
    public final float X;

    public static int a(float f, float f2) {
        if (Float.isNaN(f) || Float.isNaN(f2)) {
            return 0;
        }
        return Float.compare(f, f2);
    }

    public static final boolean b(float f, float f2) {
        return Float.compare(f, f2) == 0;
    }

    public static String c(float f) {
        if (Float.isNaN(f)) {
            return "Dp.Unspecified";
        }
        return f + ".dp";
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return a(this.X, ((d72) obj).X);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d72) {
            return Float.compare(this.X, ((d72) obj).X) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.X);
    }

    public final String toString() {
        return c(this.X);
    }
}
