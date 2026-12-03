package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class h72 {
    public final long a;

    public static final float a(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L)) + 0.0f;
    }

    public static final float b(long j) {
        return Float.intBitsToFloat((int) (j >> 32)) + 0.0f;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h72) {
            return this.a == ((h72) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        long j = this.a;
        return j != 9205357640488583168L ? u06.n(d72.c(b(j)), " x ", d72.c(a(j))) : "DpSize.Unspecified";
    }
}
