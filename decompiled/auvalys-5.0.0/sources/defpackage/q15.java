package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class q15 {
    public final o79 a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final float g;
    public final float h;
    public final long i;
    public final boolean j;
    public final boolean k;
    public final aw2 l;
    public final long m;
    public final float n;
    public final boolean o;

    public q15(o79 o79Var, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, float f, float f2, long j, boolean z6, boolean z7, aw2 aw2Var, long j2, float f3, boolean z8) {
        o79Var.getClass();
        this.a = o79Var;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = z4;
        this.f = z5;
        this.g = f;
        this.h = f2;
        this.i = j;
        this.j = z6;
        this.k = z7;
        this.l = aw2Var;
        this.m = j2;
        this.n = f3;
        this.o = z8;
    }

    public static q15 a(q15 q15Var, int i) {
        o79 o79Var = q15Var.a;
        boolean z = q15Var.b;
        boolean z2 = q15Var.c;
        boolean z3 = q15Var.d;
        boolean z4 = q15Var.e;
        boolean z5 = q15Var.f;
        float f = q15Var.g;
        float f2 = q15Var.h;
        long j = q15Var.i;
        boolean z6 = q15Var.j;
        boolean z7 = (i & 1024) != 0 ? q15Var.k : false;
        aw2 aw2Var = q15Var.l;
        boolean z8 = z7;
        long j2 = q15Var.m;
        float f3 = (i & 8192) != 0 ? q15Var.n : 24.0f;
        boolean z9 = (i & 16384) != 0 ? q15Var.o : true;
        q15Var.getClass();
        o79Var.getClass();
        return new q15(o79Var, z, z2, z3, z4, z5, f, f2, j, z6, z8, aw2Var, j2, f3, z9);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q15)) {
            return false;
        }
        q15 q15Var = (q15) obj;
        return this.a == q15Var.a && this.b == q15Var.b && this.c == q15Var.c && this.d == q15Var.d && this.e == q15Var.e && this.f == q15Var.f && Float.compare(this.g, q15Var.g) == 0 && Float.compare(this.h, q15Var.h) == 0 && di9.a(this.i, q15Var.i) && this.j == q15Var.j && this.k == q15Var.k && tt3.o0(this.l, q15Var.l) && di9.a(this.m, q15Var.m) && Float.compare(this.n, q15Var.n) == 0 && this.o == q15Var.o;
    }

    public final int hashCode() {
        int iD = u06.d(u06.d(wl1.c(this.i, yf9.b(this.h, yf9.b(this.g, u06.d(u06.d(u06.d(u06.d(u06.d(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31), 31), 31), 31, this.j), 31, this.k);
        aw2 aw2Var = this.l;
        return Boolean.hashCode(this.o) + yf9.b(this.n, wl1.c(this.m, (iD + (aw2Var == null ? 0 : aw2Var.hashCode())) * 31, 31), 31);
    }

    public final String toString() {
        String strI = p81.i(this.i);
        String strI2 = p81.i(this.m);
        StringBuilder sb = new StringBuilder("LyricsLook(position=");
        sb.append(this.a);
        sb.append(", agentPositions=");
        sb.append(this.b);
        sb.append(", blur=");
        u06.C(sb, this.c, ", intervalDots=", this.d, ", tapToSeek=");
        u06.C(sb, this.e, ", autoScroll=", this.f, ", sizeScale=");
        u06.A(sb, this.g, ", spacingScale=", this.h, ", ink=");
        sb.append(strI);
        sb.append(", animations=");
        sb.append(this.j);
        sb.append(", romanAsMain=");
        sb.append(this.k);
        sb.append(", fontFamily=");
        sb.append(this.l);
        sb.append(", selectionColor=");
        sb.append(strI2);
        sb.append(", markSpace=");
        sb.append(this.n);
        sb.append(", chordRows=");
        return u06.t(sb, this.o, ")");
    }
}
