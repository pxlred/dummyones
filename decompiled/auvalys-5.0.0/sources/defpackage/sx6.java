package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sx6 {
    public static final rx6 Companion = new rx6();
    public static final g84[] f = {null, null, q42.I(fc4.X, new yi6((byte) 20)), null, null};
    public final String a;
    public final String b;
    public final List c;
    public final String d;
    public final Integer e;

    public /* synthetic */ sx6(int i, String str, String str2, List list, String str3, Integer num) {
        if ((i & 1) == 0) {
            this.a = "";
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = "";
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = ge2.X;
        } else {
            this.c = list;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str3;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = num;
        }
    }

    public static sx6 a(sx6 sx6Var, String str, String str2, int i) {
        String str3 = sx6Var.a;
        if ((i & 2) != 0) {
            str = sx6Var.b;
        }
        String str4 = str;
        List list = sx6Var.c;
        Integer num = sx6Var.e;
        sx6Var.getClass();
        str3.getClass();
        str4.getClass();
        list.getClass();
        return new sx6(str3, str4, list, str2, num);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sx6)) {
            return false;
        }
        sx6 sx6Var = (sx6) obj;
        return tt3.o0(this.a, sx6Var.a) && tt3.o0(this.b, sx6Var.b) && tt3.o0(this.c, sx6Var.c) && tt3.o0(this.d, sx6Var.d) && tt3.o0(this.e, sx6Var.e);
    }

    public final int hashCode() {
        int iF = fo0.f(u06.c(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        int iHashCode = (iF + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.e;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("ProfileSong(id=", this.a, ", title=", this.b, ", artists=");
        sbO.append(this.c);
        sbO.append(", thumb=");
        sbO.append(this.d);
        sbO.append(", dur=");
        sbO.append(this.e);
        sbO.append(")");
        return sbO.toString();
    }

    public sx6(String str, String str2, List list, String str3, Integer num) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = str3;
        this.e = num;
    }
}
