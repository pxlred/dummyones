package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qz8 {
    public static final pz8 Companion = new pz8();
    public static final g84[] k = {null, null, q42.I(fc4.X, new zg8((byte) 20)), null, null, null, null, null, null, null};
    public final String a;
    public final String b;
    public final List c;
    public final Integer d;
    public final String e;
    public final int f;
    public final String g;
    public final String h;
    public final Integer i;
    public final boolean j;

    public /* synthetic */ qz8(int i, String str, String str2, List list, Integer num, String str3, int i2, String str4, String str5, Integer num2, boolean z) {
        if (1 != (i & 1)) {
            kz7.F0(i, 1, oz8.a.d());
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
            this.d = num;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str3;
        }
        if ((i & 32) == 0) {
            this.f = 1;
        } else {
            this.f = i2;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str4;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = str5;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = num2;
        }
        if ((i & 512) == 0) {
            this.j = false;
        } else {
            this.j = z;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qz8)) {
            return false;
        }
        qz8 qz8Var = (qz8) obj;
        return tt3.o0(this.a, qz8Var.a) && tt3.o0(this.b, qz8Var.b) && tt3.o0(this.c, qz8Var.c) && tt3.o0(this.d, qz8Var.d) && tt3.o0(this.e, qz8Var.e) && this.f == qz8Var.f && tt3.o0(this.g, qz8Var.g) && tt3.o0(this.h, qz8Var.h) && tt3.o0(this.i, qz8Var.i) && this.j == qz8Var.j;
    }

    public final int hashCode() {
        int iF = fo0.f(u06.c(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        Integer num = this.d;
        int iHashCode = (iF + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.e;
        int iD = fo0.d(this.f, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
        String str2 = this.g;
        int iHashCode2 = (iD + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.h;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.i;
        return Boolean.hashCode(this.j) + ((iHashCode3 + (num2 != null ? num2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("TasteSong(id=", this.a, ", t=", this.b, ", a=");
        sbO.append(this.c);
        sbO.append(", d=");
        sbO.append(this.d);
        sbO.append(", th=");
        sbO.append(this.e);
        sbO.append(", w=");
        sbO.append(this.f);
        sbO.append(", l=");
        um2.v(sbO, this.g, ", k=", this.h, ", e=");
        sbO.append(this.i);
        sbO.append(", r=");
        sbO.append(this.j);
        sbO.append(")");
        return sbO.toString();
    }

    public qz8(String str, String str2, List list, Integer num, String str3, int i, String str4, String str5, Integer num2, boolean z) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = num;
        this.e = str3;
        this.f = i;
        this.g = str4;
        this.h = str5;
        this.i = num2;
        this.j = z;
    }
}
