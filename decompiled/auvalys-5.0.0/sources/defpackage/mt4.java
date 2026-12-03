package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mt4 {
    public static final lt4 Companion = new lt4();
    public static final g84[] g = {null, null, q42.I(fc4.X, new bd4(26)), null, null, null};
    public final String a;
    public final String b;
    public final List c;
    public final String d;
    public final Integer e;
    public final du4 f;

    public /* synthetic */ mt4(int i, String str, String str2, List list, String str3, Integer num, du4 du4Var) {
        if (1 != (i & 1)) {
            kz7.F0(i, 1, kt4.a.d());
            throw null;
        }
        this.a = str;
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
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = du4Var;
        }
    }

    public static mt4 a(mt4 mt4Var, String str, du4 du4Var, int i) {
        String str2 = mt4Var.a;
        String str3 = mt4Var.b;
        List list = mt4Var.c;
        if ((i & 8) != 0) {
            str = mt4Var.d;
        }
        String str4 = str;
        Integer num = mt4Var.e;
        if ((i & 32) != 0) {
            du4Var = mt4Var.f;
        }
        mt4Var.getClass();
        str2.getClass();
        str3.getClass();
        list.getClass();
        return new mt4(str2, str3, list, str4, num, du4Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mt4)) {
            return false;
        }
        mt4 mt4Var = (mt4) obj;
        return tt3.o0(this.a, mt4Var.a) && tt3.o0(this.b, mt4Var.b) && tt3.o0(this.c, mt4Var.c) && tt3.o0(this.d, mt4Var.d) && tt3.o0(this.e, mt4Var.e) && tt3.o0(this.f, mt4Var.f);
    }

    public final int hashCode() {
        int iF = fo0.f(u06.c(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        int iHashCode = (iF + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.e;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        du4 du4Var = this.f;
        return iHashCode2 + (du4Var != null ? du4Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("LiveSong(id=", this.a, ", title=", this.b, ", artists=");
        sbO.append(this.c);
        sbO.append(", thumb=");
        sbO.append(this.d);
        sbO.append(", dur=");
        sbO.append(this.e);
        sbO.append(", by=");
        sbO.append(this.f);
        sbO.append(")");
        return sbO.toString();
    }

    public mt4(String str, String str2, List list, String str3, Integer num, du4 du4Var) {
        str.getClass();
        list.getClass();
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = str3;
        this.e = num;
        this.f = du4Var;
    }
}
