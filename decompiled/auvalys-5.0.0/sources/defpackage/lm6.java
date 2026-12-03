package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lm6 {
    public final String a;
    public final int b;
    public final long c;

    public lm6(long j, int i, String str) {
        str.getClass();
        this.a = str;
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lm6)) {
            return false;
        }
        lm6 lm6Var = (lm6) obj;
        return tt3.o0(this.a, lm6Var.a) && this.b == lm6Var.b && this.c == lm6Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + fo0.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaylistStats(playlistId=");
        sb.append(this.a);
        sb.append(", count=");
        sb.append(this.b);
        sb.append(", totalSec=");
        return u06.q(sb, this.c, ")");
    }
}
