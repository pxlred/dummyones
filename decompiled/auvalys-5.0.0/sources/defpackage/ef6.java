package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ef6 {
    public final long a;
    public final String b;
    public final long c;
    public final long d;

    public ef6(long j, long j2, long j3, String str) {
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
        if (!(obj instanceof ef6)) {
            return false;
        }
        ef6 ef6Var = (ef6) obj;
        return this.a == ef6Var.a && tt3.o0(this.b, ef6Var.b) && this.c == ef6Var.c && this.d == ef6Var.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + wl1.c(this.c, u06.c(Long.hashCode(this.a) * 31, 31, this.b), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlayEventEntity(id=");
        sb.append(this.a);
        sb.append(", songId=");
        sb.append(this.b);
        u06.B(sb, ", startedAt=", this.c, ", playedMs=");
        return u06.q(sb, this.d, ")");
    }

    public /* synthetic */ ef6(long j, long j2, String str) {
        this(0L, j, j2, str);
    }
}
