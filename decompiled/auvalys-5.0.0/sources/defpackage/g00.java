package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class g00 {
    public final byte a;

    public final boolean equals(Object obj) {
        if (obj instanceof g00) {
            return this.a == ((g00) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return u06.l("AudioRestrictionMode(value=", this.a, ")");
    }
}
