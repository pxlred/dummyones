package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ny2 {
    public final long a;

    public static String a(long j) {
        return um2.i("Frame-", j);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ny2) {
            return this.a == ((ny2) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return a(this.a);
    }
}
