package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class on3 {
    public final String a;
    public final String b;
    public final int c;
    public final ArrayList d;
    public final Integer e;
    public final int f;
    public final String g;

    public on3(int i, int i2, Integer num, String str, String str2, String str3, ArrayList arrayList) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = arrayList;
        this.e = num;
        this.f = i2;
        this.g = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof on3)) {
            return false;
        }
        on3 on3Var = (on3) obj;
        return tt3.o0(this.a, on3Var.a) && tt3.o0(this.b, on3Var.b) && this.c == on3Var.c && this.d.equals(on3Var.d) && tt3.o0(this.e, on3Var.e) && this.f == on3Var.f && tt3.o0(this.g, on3Var.g);
    }

    public final int hashCode() {
        int iB = um2.b(this.d, fo0.d(this.c, u06.c(this.a.hashCode() * 31, 31, this.b), 31), 31);
        Integer num = this.e;
        int iD = fo0.d(this.f, (iB + (num == null ? 0 : num.hashCode())) * 31, 31);
        String str = this.g;
        return iD + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("ImportResult(playlistId=", this.a, ", name=", this.b, ", saved=");
        sbO.append(this.c);
        sbO.append(", missing=");
        sbO.append(this.d);
        sbO.append(", declared=");
        sbO.append(this.e);
        sbO.append(", read=");
        sbO.append(this.f);
        sbO.append(", longReadFailure=");
        return u06.s(sbO, this.g, ")");
    }
}
