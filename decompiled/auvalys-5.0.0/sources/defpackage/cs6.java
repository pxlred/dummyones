package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cs6 {
    public static final bs6 Companion = new bs6();
    public final String a;
    public final long b;
    public final int c;
    public final int d;
    public final boolean e;
    public final long f;

    public /* synthetic */ cs6(int i, String str, long j, int i2, int i3, boolean z, long j2) {
        if (31 != (i & 31)) {
            kz7.F0(i, 31, as6.a.d());
            throw null;
        }
        this.a = str;
        this.b = j;
        this.c = i2;
        this.d = i3;
        this.e = z;
        if ((i & 32) == 0) {
            this.f = 0L;
        } else {
            this.f = j2;
        }
    }

    public static cs6 a(cs6 cs6Var, long j) {
        String str = cs6Var.a;
        long j2 = cs6Var.b;
        int i = cs6Var.c;
        int i2 = cs6Var.d;
        boolean z = cs6Var.e;
        cs6Var.getClass();
        str.getClass();
        return new cs6(str, j2, i, i2, z, j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cs6)) {
            return false;
        }
        cs6 cs6Var = (cs6) obj;
        return tt3.o0(this.a, cs6Var.a) && this.b == cs6Var.b && this.c == cs6Var.c && this.d == cs6Var.d && this.e == cs6Var.e && this.f == cs6Var.f;
    }

    public final int hashCode() {
        return Long.hashCode(this.f) + u06.d(fo0.d(this.d, fo0.d(this.c, wl1.c(this.b, this.a.hashCode() * 31, 31), 31), 31), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbQ = wl1.q("PosterVideo(uri=", this.a, ", durationMs=", this.b);
        wl1.s(this.c, this.d, ", width=", ", height=", sbQ);
        sbQ.append(", hasAudio=");
        sbQ.append(this.e);
        sbQ.append(", startMs=");
        return u06.q(sbQ, this.f, ")");
    }

    public cs6(String str, long j, int i, int i2, boolean z, long j2) {
        this.a = str;
        this.b = j;
        this.c = i;
        this.d = i2;
        this.e = z;
        this.f = j2;
    }
}
