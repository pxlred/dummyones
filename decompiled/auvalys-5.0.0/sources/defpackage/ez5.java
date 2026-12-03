package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ez5 {
    public final String a;
    public final String b;
    public final String c;
    public final Long d;
    public final Long e;
    public final boolean f;
    public final Long g;
    public final Integer h;
    public final String i;

    public ez5(String str, String str2, String str3, Long l, Long l2, boolean z, Long l3, Integer num, String str4) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = l;
        this.e = l2;
        this.f = z;
        this.g = l3;
        this.h = num;
        this.i = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ez5)) {
            return false;
        }
        ez5 ez5Var = (ez5) obj;
        return this.a.equals(ez5Var.a) && tt3.o0(this.b, ez5Var.b) && tt3.o0(this.c, ez5Var.c) && tt3.o0(this.d, ez5Var.d) && tt3.o0(this.e, ez5Var.e) && this.f == ez5Var.f && tt3.o0(this.g, ez5Var.g) && tt3.o0(this.h, ez5Var.h) && tt3.o0(this.i, ez5Var.i);
    }

    public final int hashCode() {
        int iC = u06.c(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.d;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.e;
        int iD = u06.d((iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31, 31, this.f);
        Long l3 = this.g;
        int iHashCode3 = (iD + (l3 == null ? 0 : l3.hashCode())) * 31;
        Integer num = this.h;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.i;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("OldPlaylist(id=", this.a, ", name=", this.b, ", remoteId=");
        sbO.append(this.c);
        sbO.append(", createdAt=");
        sbO.append(this.d);
        sbO.append(", updatedAt=");
        sbO.append(this.e);
        sbO.append(", editable=");
        sbO.append(this.f);
        sbO.append(", savedAt=");
        sbO.append(this.g);
        sbO.append(", remoteSongCount=");
        sbO.append(this.h);
        sbO.append(", thumbnailUrl=");
        return u06.s(sbO, this.i, ")");
    }
}
