package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class np4 {
    public static final mp4 Companion = new mp4();
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final String e;

    public /* synthetic */ np4(int i, long j, String str, String str2, String str3, String str4) {
        if (1 != (i & 1)) {
            kz7.F0(i, 1, lp4.a.d());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = "";
        } else {
            this.c = str3;
        }
        this.d = (i & 8) == 0 ? 0L : j;
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof np4)) {
            return false;
        }
        np4 np4Var = (np4) obj;
        return tt3.o0(this.a, np4Var.a) && tt3.o0(this.b, np4Var.b) && tt3.o0(this.c, np4Var.c) && this.d == np4Var.d && tt3.o0(this.e, np4Var.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iC = wl1.c(this.d, u06.c((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.c), 31);
        String str2 = this.e;
        return iC + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("LiveMember(id=", this.a, ", username=", this.b, ", name=");
        sbO.append(this.c);
        sbO.append(", joinedAt=");
        sbO.append(this.d);
        sbO.append(", avatar=");
        sbO.append(this.e);
        sbO.append(")");
        return sbO.toString();
    }
}
