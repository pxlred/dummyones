package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pr2 {
    public final byte a;

    static {
        r55.Z(new pr2(0), new pr2(1), new pr2(2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ pr2(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pr2) {
            return this.a == ((pr2) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return u06.l("FlashMode(value=", this.a, ")");
    }
}
