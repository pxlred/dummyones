package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ax5 {
    public final String a;
    public final n17 b;
    public final String c;
    public final String d;
    public final Integer e;
    public final rc0 f;
    public final Integer g;
    public final Integer h;
    public final Integer i;
    public final mg1 j;
    public final Integer k;
    public final Boolean l;
    public final m17 m;
    public final boolean n;
    public final boolean o;
    public final fa3 p;

    public ax5(String str, n17 n17Var, String str2, String str3, Integer num, rc0 rc0Var, Integer num2, Integer num3, Integer num4, mg1 mg1Var, Integer num5, Boolean bool, m17 m17Var, boolean z, boolean z2, fa3 fa3Var, int i) {
        str3 = (i & 8) != 0 ? null : str3;
        Integer num6 = (i & 256) != 0 ? null : num4;
        mg1 mg1Var2 = (i & 512) != 0 ? mg1.X : mg1Var;
        Integer num7 = (i & 1024) != 0 ? null : num5;
        Boolean bool2 = (i & 2048) != 0 ? null : bool;
        m17 m17Var2 = (i & 4096) != 0 ? null : m17Var;
        boolean z3 = (i & 8192) != 0 ? false : z;
        boolean z4 = (i & 16384) == 0 ? z2 : false;
        fa3 fa3Var2 = (i & 32768) == 0 ? fa3Var : null;
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = n17Var;
        this.c = str2;
        this.d = str3;
        this.e = num;
        this.f = rc0Var;
        this.g = num2;
        this.h = num3;
        this.i = num6;
        this.j = mg1Var2;
        this.k = num7;
        this.l = bool2;
        this.m = m17Var2;
        this.n = z3;
        this.o = z4;
        this.p = fa3Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ax5)) {
            return false;
        }
        ax5 ax5Var = (ax5) obj;
        return tt3.o0(this.a, ax5Var.a) && this.b == ax5Var.b && tt3.o0(this.c, ax5Var.c) && tt3.o0(this.d, ax5Var.d) && tt3.o0(this.e, ax5Var.e) && this.f == ax5Var.f && tt3.o0(this.g, ax5Var.g) && tt3.o0(this.h, ax5Var.h) && tt3.o0(this.i, ax5Var.i) && this.j == ax5Var.j && tt3.o0(this.k, ax5Var.k) && tt3.o0(this.l, ax5Var.l) && tt3.o0(this.m, ax5Var.m) && this.n == ax5Var.n && this.o == ax5Var.o && this.p == ax5Var.p;
    }

    public final int hashCode() {
        int iC = u06.c((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
        String str = this.d;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.e;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        rc0 rc0Var = this.f;
        int iHashCode3 = (iHashCode2 + (rc0Var == null ? 0 : rc0Var.hashCode())) * 31;
        Integer num2 = this.g;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.h;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.i;
        int iHashCode6 = (this.j.hashCode() + ((iHashCode5 + (num4 == null ? 0 : num4.hashCode())) * 31)) * 31;
        Integer num5 = this.k;
        int iHashCode7 = (iHashCode6 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Boolean bool = this.l;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        m17 m17Var = this.m;
        int iD = u06.d(u06.d((iHashCode8 + (m17Var == null ? 0 : m17Var.hashCode())) * 31, 31, this.n), 31, this.o);
        fa3 fa3Var = this.p;
        return iD + (fa3Var != null ? fa3Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NowQuality(mediaId=");
        sb.append(this.a);
        sb.append(", source=");
        sb.append(this.b);
        sb.append(", codec=");
        um2.v(sb, this.c, ", container=", this.d, ", bitrate=");
        sb.append(this.e);
        sb.append(", bitrateKind=");
        sb.append(this.f);
        sb.append(", sampleRate=");
        sb.append(this.g);
        sb.append(", channels=");
        sb.append(this.h);
        sb.append(", bitDepth=");
        sb.append(this.i);
        sb.append(", compression=");
        sb.append(this.j);
        sb.append(", itag=");
        sb.append(this.k);
        sb.append(", best=");
        sb.append(this.l);
        sb.append(", setting=");
        sb.append(this.m);
        sb.append(", otherUpload=");
        sb.append(this.n);
        sb.append(", fromCache=");
        sb.append(this.o);
        sb.append(", hifi=");
        sb.append(this.p);
        sb.append(")");
        return sb.toString();
    }
}
