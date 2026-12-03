package defpackage;

import android.os.SystemClock;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ag6 {
    public static final tf5 u = new tf5(new Object());
    public final la9 a;
    public final tf5 b;
    public final long c;
    public final long d;
    public final int e;
    public final hk2 f;
    public final boolean g;
    public final tc9 h;
    public final cd9 i;
    public final List j;
    public final tf5 k;
    public final boolean l;
    public final int m;
    public final int n;
    public final cg6 o;
    public final boolean p;
    public volatile long q;
    public volatile long r;
    public volatile long s;
    public volatile long t;

    public ag6(la9 la9Var, tf5 tf5Var, long j, long j2, int i, hk2 hk2Var, boolean z, tc9 tc9Var, cd9 cd9Var, List list, tf5 tf5Var2, boolean z2, int i2, int i3, cg6 cg6Var, long j3, long j4, long j5, long j6, boolean z3) {
        this.a = la9Var;
        this.b = tf5Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = hk2Var;
        this.g = z;
        this.h = tc9Var;
        this.i = cd9Var;
        this.j = list;
        this.k = tf5Var2;
        this.l = z2;
        this.m = i2;
        this.n = i3;
        this.o = cg6Var;
        this.q = j3;
        this.r = j4;
        this.s = j5;
        this.t = j6;
        this.p = z3;
    }

    public static ag6 k(cd9 cd9Var) {
        ha9 ha9Var = la9.a;
        tc9 tc9Var = tc9.d;
        xt2 xt2Var = fm3.Y;
        jd7 jd7Var = jd7.i0;
        cg6 cg6Var = cg6.d;
        tf5 tf5Var = u;
        return new ag6(ha9Var, tf5Var, -9223372036854775807L, 0L, 1, null, false, tc9Var, cd9Var, jd7Var, tf5Var, false, 1, 0, cg6Var, 0L, 0L, 0L, 0L, false);
    }

    public final ag6 a() {
        return new ag6(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, l(), SystemClock.elapsedRealtime(), this.p);
    }

    public final ag6 b(boolean z) {
        return new ag6(this.a, this.b, this.c, this.d, this.e, this.f, z, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final ag6 c(tf5 tf5Var) {
        return new ag6(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, tf5Var, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final ag6 d(tf5 tf5Var, long j, long j2, long j3, long j4, tc9 tc9Var, cd9 cd9Var, List list) {
        return new ag6(this.a, tf5Var, j2, j3, this.e, this.f, this.g, tc9Var, cd9Var, list, this.k, this.l, this.m, this.n, this.o, this.q, j4, j, SystemClock.elapsedRealtime(), this.p);
    }

    public final ag6 e(int i, int i2, boolean z) {
        return new ag6(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, z, i, i2, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final ag6 f(hk2 hk2Var) {
        return new ag6(this.a, this.b, this.c, this.d, this.e, hk2Var, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final ag6 g(cg6 cg6Var) {
        return new ag6(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, cg6Var, this.q, this.r, this.s, this.t, this.p);
    }

    public final ag6 h(int i) {
        return new ag6(this.a, this.b, this.c, this.d, i, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final ag6 i(boolean z) {
        return new ag6(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, z);
    }

    public final ag6 j(la9 la9Var) {
        return new ag6(la9Var, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final long l() {
        long j;
        long j2;
        if (!m()) {
            return this.s;
        }
        do {
            j = this.t;
            j2 = this.s;
        } while (j != this.t);
        return ao9.L(ao9.Z(j2) + ((long) ((SystemClock.elapsedRealtime() - j) * this.o.a)));
    }

    public final boolean m() {
        return this.e == 3 && this.l && this.n == 0;
    }
}
