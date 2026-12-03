package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class r36 {
    public final long a;

    public /* synthetic */ r36(long j) {
        this.a = j;
    }

    public static String a(long j) {
        return fo0.p(j, "DynamicRangeProfile(value=", ")");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r36) {
            return this.a == ((r36) obj).a;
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
