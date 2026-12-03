package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ak implements on6 {
    public final short b;

    /* JADX WARN: Multi-variable type inference failed */
    public ak(int i) {
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!ak.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        return this.b == ((ak) obj).b;
    }

    public final int hashCode() {
        return this.b;
    }

    public final String toString() {
        return u06.l("AndroidPointerIcon(type=", this.b, ")");
    }
}
