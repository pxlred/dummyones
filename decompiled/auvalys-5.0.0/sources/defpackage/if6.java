package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class if6 {
    public final long a;
    public final String b;
    public final long c;
    public final long d;

    public if6(long j, long j2, long j3, String str) {
        str.getClass();
        this.a = j;
        this.b = str;
        this.c = j2;
        this.d = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof if6)) {
            return false;
        }
        if6 if6Var = (if6) obj;
        return this.a == if6Var.a && tt3.o0(this.b, if6Var.b) && this.c == if6Var.c && this.d == if6Var.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + wl1.c(this.c, u06.c(Long.hashCode(this.a) * 31, 31, this.b), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlayRemovalEntity(id=");
        sb.append(this.a);
        sb.append(", songId=");
        sb.append(this.b);
        u06.B(sb, ", day=", this.c, ", at=");
        return u06.q(sb, this.d, ")");
    }
}
