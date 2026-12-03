package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hh {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ hh(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hh) {
            return this.a == ((hh) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return u06.l("AndroidContentDataType(androidAutofillType=", this.a, ")");
    }
}
