package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class t5 {
    public final String a;
    public final String b;
    public final String c;
    public final ArrayList d;
    public final boolean e;
    public final boolean f;
    public final String g;
    public final String h;
    public final String i;

    public t5(String str, String str2, String str3, ArrayList arrayList, boolean z, boolean z2, String str4, String str5, String str6) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = arrayList;
        this.e = z;
        this.f = z2;
        this.g = str4;
        this.h = str5;
        this.i = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t5)) {
            return false;
        }
        t5 t5Var = (t5) obj;
        return this.a.equals(t5Var.a) && tt3.o0(this.b, t5Var.b) && tt3.o0(this.c, t5Var.c) && this.d.equals(t5Var.d) && this.e == t5Var.e && this.f == t5Var.f && tt3.o0(this.g, t5Var.g) && tt3.o0(this.h, t5Var.h) && tt3.o0(this.i, t5Var.i);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iD = u06.d(u06.d(um2.b(this.d, (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31, this.e), 31, this.f);
        String str3 = this.g;
        int iHashCode3 = (iD + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.h;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.i;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("AccountChannel(name=", this.a, ", handle=", this.b, ", byline=");
        sbO.append(this.c);
        sbO.append(", thumbnails=");
        sbO.append(this.d);
        sbO.append(", selected=");
        u06.C(sbO, this.e, ", hasChannel=", this.f, ", pageId=");
        um2.v(sbO, this.g, ", dataSyncId=", this.h, ", signInUrl=");
        return u06.s(sbO, this.i, ")");
    }
}
