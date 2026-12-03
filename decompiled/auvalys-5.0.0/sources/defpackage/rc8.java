package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rc8 {
    public final String a;
    public final b15 b;
    public final v45 c;
    public final String d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final List h;
    public final String i;
    public final String j;
    public final String k;

    public rc8(String str, b15 b15Var, v45 v45Var, String str2, long j, boolean z, boolean z2, List list, String str3, String str4, String str5) {
        str.getClass();
        b15Var.getClass();
        v45Var.getClass();
        str2.getClass();
        this.a = str;
        this.b = b15Var;
        this.c = v45Var;
        this.d = str2;
        this.e = j;
        this.f = z;
        this.g = z2;
        this.h = list;
        this.i = str3;
        this.j = str4;
        this.k = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rc8)) {
            return false;
        }
        rc8 rc8Var = (rc8) obj;
        return tt3.o0(this.a, rc8Var.a) && tt3.o0(this.b, rc8Var.b) && tt3.o0(this.c, rc8Var.c) && tt3.o0(this.d, rc8Var.d) && this.e == rc8Var.e && this.f == rc8Var.f && this.g == rc8Var.g && tt3.o0(this.h, rc8Var.h) && tt3.o0(this.i, rc8Var.i) && tt3.o0(this.j, rc8Var.j) && this.k.equals(rc8Var.k);
    }

    public final int hashCode() {
        int iD = u06.d(u06.d(wl1.c(this.e, u06.c((this.c.hashCode() + fo0.f(this.a.hashCode() * 31, 31, this.b.a)) * 31, 31, this.d), 31), 31, this.f), 31, this.g);
        List list = this.h;
        int iHashCode = (iD + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.i;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.j;
        return this.k.hashCode() + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SongLyrics(songId=");
        sb.append(this.a);
        sb.append(", doc=");
        sb.append(this.b);
        sb.append(", timeline=");
        sb.append(this.c);
        sb.append(", source=");
        sb.append(this.d);
        sb.append(", offsetMs=");
        sb.append(this.e);
        sb.append(", handMade=");
        sb.append(this.f);
        sb.append(", romanize=");
        sb.append(this.g);
        sb.append(", translation=");
        sb.append(this.h);
        um2.v(sb, ", translationLang=", this.i, ", translationMode=", this.j);
        sb.append(", text=");
        sb.append(this.k);
        sb.append(")");
        return sb.toString();
    }
}
