package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class x50 {
    public final long a;
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;

    public x50(int i, long j, String str, String str2, String str3, String str4) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = str3;
        this.f = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x50)) {
            return false;
        }
        x50 x50Var = (x50) obj;
        return this.a == x50Var.a && this.b.equals(x50Var.b) && this.c.equals(x50Var.c) && this.d == x50Var.d && this.e.equals(x50Var.e) && this.f.equals(x50Var.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + u06.c(fo0.d(this.d, u06.c(u06.c(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31), 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AuvalysTrack(id=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", artist=");
        sb.append(this.c);
        sb.append(", durationSec=");
        sb.append(this.d);
        um2.v(sb, ", streamUrl=", this.e, ", coverUrl=", this.f);
        sb.append(")");
        return sb.toString();
    }
}
