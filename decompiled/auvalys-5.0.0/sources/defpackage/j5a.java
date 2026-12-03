package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class j5a {
    public static final i5a Companion = new i5a();
    public final String a;
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;

    public /* synthetic */ j5a(int i, String str, String str2, String str3, int i2, String str4, String str5, String str6, String str7) {
        if (1 != (i & 1)) {
            kz7.F0(i, 1, h5a.a.d());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str3;
        }
        if ((i & 8) == 0) {
            this.d = 0;
        } else {
            this.d = i2;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str4;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str5;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str6;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = str7;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j5a)) {
            return false;
        }
        j5a j5aVar = (j5a) obj;
        return tt3.o0(this.a, j5aVar.a) && tt3.o0(this.b, j5aVar.b) && tt3.o0(this.c, j5aVar.c) && this.d == j5aVar.d && tt3.o0(this.e, j5aVar.e) && tt3.o0(this.f, j5aVar.f) && tt3.o0(this.g, j5aVar.g) && tt3.o0(this.h, j5aVar.h);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iD = fo0.d(this.d, (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        String str3 = this.e;
        int iHashCode3 = (iD + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.g;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.h;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("Data(cookie=", this.a, ", visitorData=", this.b, ", dataSyncId=");
        sbO.append(this.c);
        sbO.append(", authUser=");
        sbO.append(this.d);
        sbO.append(", name=");
        um2.v(sbO, this.e, ", email=", this.f, ", handle=");
        return um2.l(sbO, this.g, ", avatarUrl=", this.h, ")");
    }

    public j5a(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = i;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = str7;
    }
}
