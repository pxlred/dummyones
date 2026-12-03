package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class g72 {
    public final long a;

    public static final float a(long j) {
        return Float.intBitsToFloat((int) (j >> 32)) + 0.0f;
    }

    public static final float b(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L)) + 0.0f;
    }

    public static String c(long j) {
        return j != 9205357640488583168L ? u06.o("(", d72.c(a(j)), ", ", d72.c(b(j)), ")") : "DpOffset.Unspecified";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g72) {
            return this.a == ((g72) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return c(this.a);
    }
}
