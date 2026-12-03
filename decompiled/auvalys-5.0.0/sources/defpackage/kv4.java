package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kv4 {
    public final String a;
    public final long b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final long g;
    public final int h;
    public final long i;
    public final Long j;

    public kv4(String str, long j, String str2, String str3, String str4, String str5, long j2, int i, long j3, Long l) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        this.a = str;
        this.b = j;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = j2;
        this.h = i;
        this.i = j3;
        this.j = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kv4)) {
            return false;
        }
        kv4 kv4Var = (kv4) obj;
        return tt3.o0(this.a, kv4Var.a) && this.b == kv4Var.b && tt3.o0(this.c, kv4Var.c) && tt3.o0(this.d, kv4Var.d) && tt3.o0(this.e, kv4Var.e) && tt3.o0(this.f, kv4Var.f) && this.g == kv4Var.g && this.h == kv4Var.h && this.i == kv4Var.i && tt3.o0(this.j, kv4Var.j);
    }

    public final int hashCode() {
        int iC = wl1.c(this.i, fo0.d(this.h, wl1.c(this.g, u06.c(u06.c(u06.c(u06.c(wl1.c(this.b, this.a.hashCode() * 31, 31), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31), 31), 31);
        Long l = this.j;
        return iC + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        StringBuilder sbQ = wl1.q("LocalFileEntity(songId=", this.a, ", mediaId=", this.b);
        um2.v(sbQ, ", uri=", this.c, ", folder=", this.d);
        um2.v(sbQ, ", fileName=", this.e, ", volume=", this.f);
        u06.B(sbQ, ", dateModified=", this.g, ", durationSec=");
        sbQ.append(this.h);
        sbQ.append(", sizeBytes=");
        sbQ.append(this.i);
        sbQ.append(", missingSince=");
        sbQ.append(this.j);
        sbQ.append(")");
        return sbQ.toString();
    }
}
