package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ic9 {
    public final int a;

    public final boolean equals(Object obj) {
        if (obj instanceof ic9) {
            return this.a == ((ic9) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return u06.l("TorchMode(value=", this.a, ")");
    }
}
