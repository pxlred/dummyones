package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class k76 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final long i;
    public final long j;
    public final long k;
    public final long l;
    public final long m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final long q;
    public final long r;
    public final long s;
    public final long t;
    public final long u;
    public final long v;

    /* JADX WARN: Illegal instructions before constructor call */
    public k76(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, int i) {
        long j10 = (i & 1) != 0 ? -68948110730067968L : j;
        long j11 = (i & 2) != 0 ? -66121210500481024L : j2;
        long j12 = (i & 4) != 0 ? -63576889054199808L : -5366776384716800L;
        long j13 = (i & 8) != 0 ? 1945555034729086976L : j3;
        long j14 = (i & 16) != 0 ? -3671307979849728L : -68098158177026048L;
        long j15 = (i & 32) != 0 ? -21186738663718912L : -51138973002629120L;
        long j16 = (i & 64) != 0 ? -32771356382724096L : -43509350148341760L;
        long j17 = (i & 128) != 0 ? -3671307979849728L : -68098158177026048L;
        long j18 = (i & 256) != 0 ? 2302171701233844224L : j4;
        long j19 = j17;
        this(j10, j11, j12, j13, j14, j15, j16, j19, j18, (i & 512) != 0 ? -68948110730067968L : j5, (i & 1024) != 0 ? -60467410041307136L : -9039188171161600L, (i & 2048) != 0 ? -8358680908399640576L : j6, (i & 4096) != 0 ? -129192616263680L : -16281396385415168L, (i & 8192) != 0, (i & 16384) == 0, true, (65536 & i) != 0 ? -41990409194307584L : -66339609587482624L, k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u), (262144 & i) == 0 ? j7 : -66121210500481024L, (524288 & i) != 0 ? -58209008862887936L : j8, (1048576 & i) == 0 ? -4294967296L : -68948110730067968L, (i & 2097152) != 0 ? -60768783601500160L : j9);
    }

    public static k76 a(k76 k76Var, long j, long j2, long j3, long j4, long j5, int i) {
        return new k76(k76Var.a, k76Var.b, k76Var.c, k76Var.d, k76Var.e, k76Var.f, k76Var.g, (i & 128) != 0 ? k76Var.h : j, (i & 256) != 0 ? k76Var.i : j2, (i & 512) != 0 ? k76Var.j : j3, k76Var.k, k76Var.l, k76Var.m, k76Var.n, k76Var.o, (i & 32768) != 0 ? k76Var.p : false, (i & 65536) != 0 ? k76Var.q : j4, (i & 131072) != 0 ? k76Var.r : j5, k76Var.s, k76Var.t, k76Var.u, k76Var.v);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k76)) {
            return false;
        }
        k76 k76Var = (k76) obj;
        return di9.a(this.a, k76Var.a) && di9.a(this.b, k76Var.b) && di9.a(this.c, k76Var.c) && di9.a(this.d, k76Var.d) && di9.a(this.e, k76Var.e) && di9.a(this.f, k76Var.f) && di9.a(this.g, k76Var.g) && di9.a(this.h, k76Var.h) && di9.a(this.i, k76Var.i) && di9.a(this.j, k76Var.j) && di9.a(this.k, k76Var.k) && di9.a(this.l, k76Var.l) && di9.a(this.m, k76Var.m) && this.n == k76Var.n && this.o == k76Var.o && this.p == k76Var.p && di9.a(this.q, k76Var.q) && di9.a(this.r, k76Var.r) && di9.a(this.s, k76Var.s) && di9.a(this.t, k76Var.t) && di9.a(this.u, k76Var.u) && di9.a(this.v, k76Var.v);
    }

    public final int hashCode() {
        return Long.hashCode(this.v) + wl1.c(this.u, wl1.c(this.t, wl1.c(this.s, wl1.c(this.r, wl1.c(this.q, u06.d(u06.d(u06.d(wl1.c(this.m, wl1.c(this.l, wl1.c(this.k, wl1.c(this.j, wl1.c(this.i, wl1.c(this.h, wl1.c(this.g, wl1.c(this.f, wl1.c(this.e, wl1.c(this.d, wl1.c(this.c, wl1.c(this.b, Long.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31, this.n), 31, this.o), 31, this.p), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        String strI = p81.i(this.a);
        String strI2 = p81.i(this.b);
        String strI3 = p81.i(this.c);
        String strI4 = p81.i(this.d);
        String strI5 = p81.i(this.e);
        String strI6 = p81.i(this.f);
        String strI7 = p81.i(this.g);
        String strI8 = p81.i(this.h);
        String strI9 = p81.i(this.i);
        String strI10 = p81.i(this.j);
        String strI11 = p81.i(this.k);
        String strI12 = p81.i(this.l);
        String strI13 = p81.i(this.m);
        String strI14 = p81.i(this.q);
        String strI15 = p81.i(this.r);
        String strI16 = p81.i(this.s);
        String strI17 = p81.i(this.t);
        String strI18 = p81.i(this.u);
        String strI19 = p81.i(this.v);
        StringBuilder sbO = um2.o("Palette(background=", strI, ", surface=", strI2, ", surfaceHigh=");
        um2.v(sbO, strI3, ", line=", strI4, ", text=");
        um2.v(sbO, strI5, ", muted=", strI6, ", faint=");
        um2.v(sbO, strI7, ", accent=", strI8, ", accentSoft=");
        um2.v(sbO, strI9, ", onAccent=", strI10, ", surfaceHigher=");
        um2.v(sbO, strI11, ", scrim=", strI12, ", error=");
        sbO.append(strI13);
        sbO.append(", dark=");
        sbO.append(this.n);
        sbO.append(", pureBlack=");
        u06.C(sbO, this.o, ", neutral=", this.p, ", tertiary=");
        um2.v(sbO, strI14, ", coverTint=", strI15, ", sheet=");
        um2.v(sbO, strI16, ", sheetGroup=", strI17, ", onError=");
        return um2.l(sbO, strI18, ", errorContainer=", strI19, ")");
    }

    public k76(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, boolean z, boolean z2, boolean z3, long j14, long j15, long j16, long j17, long j18, long j19) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
        this.g = j7;
        this.h = j8;
        this.i = j9;
        this.j = j10;
        this.k = j11;
        this.l = j12;
        this.m = j13;
        this.n = z;
        this.o = z2;
        this.p = z3;
        this.q = j14;
        this.r = j15;
        this.s = j16;
        this.t = j17;
        this.u = j18;
        this.v = j19;
    }
}
