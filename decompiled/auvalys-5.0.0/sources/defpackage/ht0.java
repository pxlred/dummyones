package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ht0 {
    public final fe8 a;
    public final b15 b;
    public final String c;
    public final String d;
    public final Long e;
    public final boolean f;
    public final boolean g;
    public final String h;

    public ht0(fe8 fe8Var, b15 b15Var, String str, String str2, Long l, boolean z, boolean z2, String str3, int i) {
        z = (i & 32) != 0 ? str != null : z;
        z2 = (i & 64) != 0 ? false : z2;
        str3 = (i & 128) != 0 ? null : str3;
        fe8Var.getClass();
        b15Var.getClass();
        this.a = fe8Var;
        this.b = b15Var;
        this.c = str;
        this.d = str2;
        this.e = l;
        this.f = z;
        this.g = z2;
        this.h = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ht0)) {
            return false;
        }
        ht0 ht0Var = (ht0) obj;
        return this.a == ht0Var.a && tt3.o0(this.b, ht0Var.b) && tt3.o0(this.c, ht0Var.c) && tt3.o0(this.d, ht0Var.d) && tt3.o0(this.e, ht0Var.e) && this.f == ht0Var.f && this.g == ht0Var.g && tt3.o0(this.h, ht0Var.h);
    }

    public final int hashCode() {
        int iF = fo0.f(this.a.hashCode() * 31, 31, this.b.a);
        String str = this.c;
        int iHashCode = (iF + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.e;
        int iD = u06.d(u06.d((iHashCode2 + (l == null ? 0 : l.hashCode())) * 31, 31, this.f), 31, this.g);
        String str3 = this.h;
        return iD + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Candidate(source=");
        sb.append(this.a);
        sb.append(", doc=");
        sb.append(this.b);
        sb.append(", title=");
        um2.v(sb, this.c, ", artist=", this.d, ", durationMs=");
        sb.append(this.e);
        sb.append(", reportsMatch=");
        sb.append(this.f);
        sb.append(", versionDropped=");
        sb.append(this.g);
        sb.append(", note=");
        sb.append(this.h);
        sb.append(")");
        return sb.toString();
    }
}
