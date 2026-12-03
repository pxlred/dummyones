package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class co8 {
    public final String a;
    public final List b;
    public final Long c;
    public final Double d;
    public final Integer e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final Double j;
    public final List k;

    public co8(String str, List list, Long l, Double d, Integer num, String str2, String str3, String str4, String str5, Double d2, List list2) {
        str4.getClass();
        this.a = str;
        this.b = list;
        this.c = l;
        this.d = d;
        this.e = num;
        this.f = str2;
        this.g = str3;
        this.h = str4;
        this.i = str5;
        this.j = d2;
        this.k = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof co8)) {
            return false;
        }
        co8 co8Var = (co8) obj;
        return this.a.equals(co8Var.a) && this.b.equals(co8Var.b) && tt3.o0(this.c, co8Var.c) && tt3.o0(this.d, co8Var.d) && tt3.o0(this.e, co8Var.e) && tt3.o0(this.f, co8Var.f) && tt3.o0(this.g, co8Var.g) && tt3.o0(this.h, co8Var.h) && this.i.equals(co8Var.i) && tt3.o0(this.j, co8Var.j) && this.k.equals(co8Var.k);
    }

    public final int hashCode() {
        int iF = fo0.f(this.a.hashCode() * 31, 31, this.b);
        Long l = this.c;
        int iHashCode = (iF + (l == null ? 0 : l.hashCode())) * 31;
        Double d = this.d;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        Integer num = this.e;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.f;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.g;
        int iC = u06.c(u06.c((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.h), 31, this.i);
        Double d2 = this.j;
        return this.k.hashCode() + ((iC + (d2 != null ? d2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StreamSet(videoId=");
        sb.append(this.a);
        sb.append(", formats=");
        sb.append(this.b);
        sb.append(", expiresAt=");
        sb.append(this.c);
        sb.append(", loudnessDb=");
        sb.append(this.d);
        sb.append(", durationSec=");
        sb.append(this.e);
        sb.append(", title=");
        sb.append(this.f);
        sb.append(", author=");
        um2.v(sb, this.g, ", clientName=", this.h, ", userAgent=");
        sb.append(this.i);
        sb.append(", perceptualLoudnessDb=");
        sb.append(this.j);
        sb.append(", videos=");
        sb.append(this.k);
        sb.append(")");
        return sb.toString();
    }
}
