package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class m62 {
    public final String a;
    public final String b;
    public final long c;
    public final long d;
    public final Integer e;
    public final long f;
    public final String g;
    public final Long h;
    public final String i;
    public final String j;

    public m62(String str, String str2, long j, long j2, Integer num, long j3, String str3, Long l, String str4, String str5) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = j2;
        this.e = num;
        this.f = j3;
        this.g = str3;
        this.h = l;
        this.i = str4;
        this.j = str5;
    }

    public static m62 a(m62 m62Var, String str, long j, long j2, Integer num, long j3, String str2, Long l, String str3, String str4, int i) {
        String str5 = str;
        String str6 = m62Var.a;
        if ((i & 2) != 0) {
            str5 = m62Var.b;
        }
        if ((i & 4) != 0) {
            j = m62Var.c;
        }
        if ((i & 8) != 0) {
            j2 = m62Var.d;
        }
        if ((i & 16) != 0) {
            num = m62Var.e;
        }
        if ((i & 32) != 0) {
            j3 = m62Var.f;
        }
        if ((i & 64) != 0) {
            str2 = m62Var.g;
        }
        if ((i & 128) != 0) {
            l = m62Var.h;
        }
        if ((i & 256) != 0) {
            str3 = m62Var.i;
        }
        if ((i & 512) != 0) {
            str4 = m62Var.j;
        }
        String str7 = str4;
        m62Var.getClass();
        str6.getClass();
        str5.getClass();
        String str8 = str3;
        long j4 = j3;
        long j5 = j;
        return new m62(str6, str5, j5, j2, num, j4, str2, l, str8, str7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m62)) {
            return false;
        }
        m62 m62Var = (m62) obj;
        return tt3.o0(this.a, m62Var.a) && tt3.o0(this.b, m62Var.b) && this.c == m62Var.c && this.d == m62Var.d && tt3.o0(this.e, m62Var.e) && this.f == m62Var.f && tt3.o0(this.g, m62Var.g) && tt3.o0(this.h, m62Var.h) && tt3.o0(this.i, m62Var.i) && tt3.o0(this.j, m62Var.j);
    }

    public final int hashCode() {
        int iC = wl1.c(this.d, wl1.c(this.c, u06.c(this.a.hashCode() * 31, 31, this.b), 31), 31);
        Integer num = this.e;
        int iC2 = wl1.c(this.f, (iC + (num == null ? 0 : num.hashCode())) * 31, 31);
        String str = this.g;
        int iHashCode = (iC2 + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.h;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.i;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.j;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("DownloadEntity(songId=", this.a, ", state=", this.b, ", bytes=");
        sbO.append(this.c);
        u06.B(sbO, ", totalBytes=", this.d, ", itag=");
        sbO.append(this.e);
        sbO.append(", createdAt=");
        sbO.append(this.f);
        sbO.append(", error=");
        sbO.append(this.g);
        sbO.append(", doneAt=");
        sbO.append(this.h);
        um2.v(sbO, ", filePath=", this.i, ", mimeType=", this.j);
        sbO.append(")");
        return sbO.toString();
    }
}
