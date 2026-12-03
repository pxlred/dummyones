package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rf7 {
    public final long a;

    public final boolean equals(Object obj) {
        if (obj instanceof rf7) {
            return this.a == ((rf7) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return fo0.p(this.a, "RequestNumber(value=", ")");
    }
}
