package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fk6 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final boolean f;
    public final boolean g;
    public final long h;
    public final long i;
    public final String j;
    public final Integer k;

    public /* synthetic */ fk6(String str, String str2, String str3, String str4, String str5, boolean z, boolean z2, long j, long j2, String str6, Integer num, int i) {
        this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? true : z, (i & 64) != 0 ? false : z2, j, (i & 256) != 0 ? 0L : j2, (i & 512) != 0 ? null : str6, (i & 1024) != 0 ? null : num);
    }

    public static fk6 a(fk6 fk6Var, String str, String str2, String str3, String str4, boolean z, long j, Integer num, int i) {
        String str5 = fk6Var.a;
        String str6 = (i & 4) != 0 ? fk6Var.c : str2;
        String str7 = (i & 16) != 0 ? fk6Var.e : str4;
        boolean z2 = (i & 32) != 0 ? fk6Var.f : z;
        boolean z3 = fk6Var.g;
        long j2 = fk6Var.h;
        long j3 = (i & 256) != 0 ? fk6Var.i : j;
        String str8 = fk6Var.j;
        Integer num2 = (i & 1024) != 0 ? fk6Var.k : num;
        str5.getClass();
        str.getClass();
        return new fk6(str5, str, str6, str3, str7, z2, z3, j2, j3, str8, num2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fk6)) {
            return false;
        }
        fk6 fk6Var = (fk6) obj;
        return tt3.o0(this.a, fk6Var.a) && tt3.o0(this.b, fk6Var.b) && tt3.o0(this.c, fk6Var.c) && tt3.o0(this.d, fk6Var.d) && tt3.o0(this.e, fk6Var.e) && this.f == fk6Var.f && this.g == fk6Var.g && this.h == fk6Var.h && this.i == fk6Var.i && tt3.o0(this.j, fk6Var.j) && tt3.o0(this.k, fk6Var.k);
    }

    public final int hashCode() {
        int iC = u06.c(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iC2 = wl1.c(this.i, wl1.c(this.h, u06.d(u06.d((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.f), 31, this.g), 31), 31);
        String str4 = this.j;
        int iHashCode3 = (iC2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.k;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("PlaylistEntity(id=", this.a, ", title=", this.b, ", author=");
        um2.v(sbO, this.c, ", thumbnailUrl=", this.d, ", remoteId=");
        sbO.append(this.e);
        sbO.append(", editable=");
        sbO.append(this.f);
        sbO.append(", pinned=");
        sbO.append(this.g);
        sbO.append(", createdAt=");
        sbO.append(this.h);
        u06.B(sbO, ", updatedAt=", this.i, ", importedFrom=");
        sbO.append(this.j);
        sbO.append(", remoteSongCount=");
        sbO.append(this.k);
        sbO.append(")");
        return sbO.toString();
    }

    public fk6(String str, String str2, String str3, String str4, String str5, boolean z, boolean z2, long j, long j2, String str6, Integer num) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = z;
        this.g = z2;
        this.h = j;
        this.i = j2;
        this.j = str6;
        this.k = num;
    }
}
