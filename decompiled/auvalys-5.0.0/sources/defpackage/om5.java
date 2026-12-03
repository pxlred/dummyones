package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class om5 {
    public final long a;

    public /* synthetic */ om5(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof om5) {
            return this.a == ((om5) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return fo0.p(this.a, "IndirectPointerEventData(packedValue=", ")");
    }
}
