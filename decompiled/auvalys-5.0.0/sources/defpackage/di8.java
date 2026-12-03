package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class di8 {
    public final String a;
    public final List b;
    public final String c;
    public final Long d;
    public final String e;
    public final String f;
    public final String g;

    public di8(String str, List list, String str2, Long l, String str3, String str4, String str5) {
        this.a = str;
        this.b = list;
        this.c = str2;
        this.d = l;
        this.e = str3;
        this.f = str4;
        this.g = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof di8)) {
            return false;
        }
        di8 di8Var = (di8) obj;
        return this.a.equals(di8Var.a) && this.b.equals(di8Var.b) && tt3.o0(this.c, di8Var.c) && tt3.o0(this.d, di8Var.d) && tt3.o0(this.e, di8Var.e) && tt3.o0(this.f, di8Var.f) && tt3.o0(this.g, di8Var.g);
    }

    public final int hashCode() {
        int iF = fo0.f(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iF + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.d;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.g;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpotifyTrack(title=");
        sb.append(this.a);
        sb.append(", artists=");
        sb.append(this.b);
        sb.append(", album=");
        sb.append(this.c);
        sb.append(", durationMs=");
        sb.append(this.d);
        sb.append(", uri=");
        um2.v(sb, this.e, ", albumUri=", this.f, ", coverUrl=");
        return u06.s(sb, this.g, ")");
    }
}
