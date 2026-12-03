package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tr6 {
    public static final sr6 Companion = new sr6();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Integer e;

    public /* synthetic */ tr6(int i, String str, String str2, String str3, String str4, Integer num) {
        if (7 != (i & 7)) {
            kz7.F0(i, 7, rr6.a.d());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str4;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = num;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tr6)) {
            return false;
        }
        tr6 tr6Var = (tr6) obj;
        return tt3.o0(this.a, tr6Var.a) && tt3.o0(this.b, tr6Var.b) && tt3.o0(this.c, tr6Var.c) && tt3.o0(this.d, tr6Var.d) && tt3.o0(this.e, tr6Var.e);
    }

    public final int hashCode() {
        int iC = u06.c(u06.c(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.e;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("PosterSong(id=", this.a, ", title=", this.b, ", artist=");
        um2.v(sbO, this.c, ", coverUrl=", this.d, ", durationSec=");
        sbO.append(this.e);
        sbO.append(")");
        return sbO.toString();
    }

    public tr6(String str, String str2, String str3, String str4, Integer num) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = num;
    }
}
