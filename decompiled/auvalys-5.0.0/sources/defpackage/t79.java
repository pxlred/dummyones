package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class t79 {
    public final long a;
    public final long b;

    public t79(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t79)) {
            return false;
        }
        t79 t79Var = (t79) obj;
        return di9.a(this.a, t79Var.a) && di9.a(this.b, t79Var.b);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return u06.o("SelectionColors(selectionHandleColor=", p81.i(this.a), ", selectionBackgroundColor=", p81.i(this.b), ")");
    }
}
