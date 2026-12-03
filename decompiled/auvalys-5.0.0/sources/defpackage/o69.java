package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class o69 {
    public static final o69 c = new o69(hk8.h(0), hk8.h(0));
    public final long a;
    public final long b;

    public o69(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o69)) {
            return false;
        }
        o69 o69Var = (o69) obj;
        return e89.a(this.a, o69Var.a) && e89.a(this.b, o69Var.b);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return u06.o("TextIndent(firstLine=", e89.e(this.a), ", restLine=", e89.e(this.b), ")");
    }
}
