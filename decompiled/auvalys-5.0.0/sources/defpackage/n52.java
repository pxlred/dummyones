package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class n52 {
    public final String a;
    public final String b;
    public final long c;
    public final long d;

    public n52(long j, long j2, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n52)) {
            return false;
        }
        n52 n52Var = (n52) obj;
        return tt3.o0(this.a, n52Var.a) && tt3.o0(this.b, n52Var.b) && this.c == n52Var.c && this.d == n52Var.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + wl1.c(this.c, u06.c(this.a.hashCode() * 31, 31, this.b), 31);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("Active(songId=", this.a, ", title=", this.b, ", bytes=");
        sbO.append(this.c);
        return u06.r(sbO, ", total=", this.d, ")");
    }
}
