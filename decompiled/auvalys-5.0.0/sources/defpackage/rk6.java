package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rk6 {
    public final String a;
    public final Integer b;
    public final long c;
    public final long d;

    public /* synthetic */ rk6(String str, Integer num, long j, int i) {
        this(str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? 0L : j, 0L);
    }

    public static rk6 a(rk6 rk6Var, Integer num, long j, long j2, int i) {
        Integer num2 = num;
        String str = rk6Var.a;
        if ((i & 2) != 0) {
            num2 = rk6Var.b;
        }
        if ((i & 4) != 0) {
            j = rk6Var.c;
        }
        if ((i & 8) != 0) {
            j2 = rk6Var.d;
        }
        str.getClass();
        long j3 = j;
        return new rk6(str, num2, j3, j2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rk6)) {
            return false;
        }
        rk6 rk6Var = (rk6) obj;
        return tt3.o0(this.a, rk6Var.a) && tt3.o0(this.b, rk6Var.b) && this.c == rk6Var.c && this.d == rk6Var.d;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        return Long.hashCode(this.d) + wl1.c(this.c, (iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaylistRemoteEntity(playlistId=");
        sb.append(this.a);
        sb.append(", remoteCount=");
        sb.append(this.b);
        sb.append(", syncedAt=");
        sb.append(this.c);
        return u06.r(sb, ", editingUntil=", this.d, ")");
    }

    public rk6(String str, Integer num, long j, long j2) {
        str.getClass();
        this.a = str;
        this.b = num;
        this.c = j;
        this.d = j2;
    }
}
