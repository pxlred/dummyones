package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class eh6 implements ht9 {
    public final int a;
    public fm3 b;
    public jx2 c;
    public boolean d;
    public long e;
    public long f;
    public int g;
    public et9 h;
    public Executor i;
    public boolean j;
    public final /* synthetic */ hh6 k;

    public eh6(hh6 hh6Var, Context context) {
        this.k = hh6Var;
        this.a = ao9.F(context) ? 1 : 5;
        xt2 xt2Var = fm3.Y;
        this.b = jd7.i0;
        this.f = -9223372036854775807L;
        this.h = et9.a;
        this.i = hh6.B;
    }

    @Override // defpackage.ht9
    public final void a() {
        hh6 hh6Var = this.k;
        if (hh6Var.v == 2) {
            return;
        }
        dx8 dx8Var = hh6Var.o;
        if (dx8Var != null) {
            dx8Var.a.removeCallbacksAndMessages(null);
        }
        sr9 sr9Var = hh6Var.p;
        if (sr9Var != null) {
            sr9Var.a();
        }
        hh6Var.t = null;
        hh6Var.v = (byte) 2;
    }

    @Override // defpackage.ht9
    public final void b() {
        long j = this.f;
        hh6 hh6Var = this.k;
        hh6Var.x = j;
        if (hh6Var.w >= j) {
            hh6Var.e.b();
            hh6Var.y = true;
        }
    }

    @Override // defpackage.ht9
    public final boolean c() {
        if (!this.j) {
            return false;
        }
        hh6 hh6Var = this.k;
        return hh6Var.u == 0 && hh6Var.y && hh6Var.e.c();
    }

    @Override // defpackage.ht9
    public final void d() {
        if (this.j) {
            hh6 hh6Var = this.k;
            long j = hh6Var.w;
            hh6Var.d(false);
            sr9 sr9Var = hh6Var.p;
            sr9Var.getClass();
            sr9Var.d();
            hh6Var.w = j;
        }
    }

    @Override // defpackage.ht9
    public final boolean e(long j, ft9 ft9Var) {
        int i;
        w02.L(this.j);
        long j2 = j + this.e;
        hh6 hh6Var = this.k;
        gr9 gr9Var = hh6Var.j;
        long j3 = gr9Var.a == -9223372036854775807L ? -9223372036854775807L : (long) (((j2 - r2) * gr9Var.c) + gr9Var.b);
        if (j3 != -9223372036854775807L) {
            long j4 = hh6Var.i;
            if (j4 != -9223372036854775807L && j3 < j4 && (i = this.g) < 2) {
                this.g = i + 1;
                ((r95) ft9Var).b();
                return true;
            }
        }
        int i2 = hh6Var.z;
        if (i2 != -1 && i2 == hh6Var.A) {
            sr9 sr9Var = hh6Var.p;
            sr9Var.getClass();
            if (sr9Var.g(0) < this.a) {
                sr9 sr9Var2 = hh6Var.p;
                sr9Var2.getClass();
                if (sr9Var2.f(0)) {
                    this.f = j2;
                    ((r95) ft9Var).a(j2 * 1000);
                    this.g = 0;
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.ht9
    public final void f() {
        hh6 hh6Var = this.k;
        if (hh6Var.d) {
            hh6Var.e.f();
        }
    }

    @Override // defpackage.ht9
    public final void g(float f) {
        hh6 hh6Var = this.k;
        hh6Var.j.c(f);
        hh6Var.e.g(f);
    }

    @Override // defpackage.ht9
    public final Surface getInputSurface() {
        w02.L(this.j);
        sr9 sr9Var = this.k.p;
        sr9Var.getClass();
        return sr9Var.k(0);
    }

    @Override // defpackage.ht9
    public final void h() {
        hh6 hh6Var = this.k;
        if (hh6Var.d) {
            hh6Var.e.h();
        }
    }

    @Override // defpackage.ht9
    public final void i(long j) {
        this.e = j;
    }

    @Override // defpackage.ht9
    public final void j(int i) {
        this.k.e.j(i);
    }

    @Override // defpackage.ht9
    public final void k() {
        d68 d68Var = d68.c;
        int i = d68Var.a;
        int i2 = d68Var.b;
        hh6 hh6Var = this.k;
        hh6Var.f(null, i, i2);
        hh6Var.t = null;
    }

    @Override // defpackage.ht9
    public final void l(q95 q95Var) {
        this.h = q95Var;
        this.i = z22.X;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0047  */
    @Override // defpackage.ht9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m(jx2 jx2Var) throws gt9 {
        w02.L(!this.j);
        hh6 hh6Var = this.k;
        lz1 lz1Var = hh6Var.e;
        w02.L(hh6Var.v == 0);
        v81 v81VarA = jx2Var.E;
        if (v81VarA == null || !v81VarA.f()) {
            v81VarA = v81.h;
        }
        int i = v81VarA.c;
        if (i == 7) {
            try {
                if (Build.VERSION.SDK_INT >= 34 || !k75.V()) {
                    if (!(i == 6 ? k75.V() : i == 7 ? k75.W("EGL_EXT_gl_colorspace_bt2020_hlg") : true) && Build.VERSION.SDK_INT >= 29) {
                        Locale locale = Locale.US;
                        r55.p0("PlaybackVidGraphWrapper", "Color transfer " + i + " is not supported. Falling back to OpenGl tone mapping.");
                        v81VarA = v81.h;
                    } else if (i == 2 || i == 10) {
                        v81VarA = v81.h;
                    }
                } else {
                    u81 u81VarA = v81VarA.a();
                    u81VarA.c = 6;
                    v81VarA = u81VarA.a();
                }
            } catch (k43 e) {
                throw new gt9(e, jx2Var);
            }
        }
        v81 v81Var = v81VarA;
        zw8 zw8Var = hh6Var.g;
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        dx8 dx8VarA = zw8Var.a(looperMyLooper, null);
        hh6Var.o = dx8VarA;
        try {
            sr9 sr9VarA = hh6Var.b.a(hh6Var.a, v81Var, qi0.Z, hh6Var, new dl2(dx8VarA, (byte) 0), 0L, false);
            hh6Var.p = sr9VarA;
            sr9VarA.i(hh6Var.n);
            hh6Var.p.h(hh6Var.m);
            hh6Var.p.e();
            Pair pair = hh6Var.t;
            if (pair != null) {
                Surface surface = (Surface) pair.first;
                d68 d68Var = (d68) pair.second;
                hh6Var.f(surface, d68Var.a, d68Var.b);
            }
            lz1Var.getClass();
            ch6 ch6Var = new ch6(hh6Var);
            dx8 dx8Var = hh6Var.o;
            Objects.requireNonNull(dx8Var);
            dl2 dl2Var = new dl2(dx8Var, (byte) 1);
            lz1Var.h = ch6Var;
            lz1Var.i = dl2Var;
            hh6Var.v = (byte) 1;
            try {
                sr9 sr9Var = hh6Var.p;
                sr9Var.getClass();
                sr9Var.j(0);
                hh6Var.A++;
                this.j = true;
                return true;
            } catch (vq9 e2) {
                throw new gt9(e2, jx2Var);
            }
        } catch (vq9 e3) {
            throw new gt9(e3, jx2Var);
        }
    }

    @Override // defpackage.ht9
    public final void n(boolean z) {
        boolean z2 = this.j;
        hh6 hh6Var = this.k;
        if (z2) {
            sr9 sr9Var = hh6Var.p;
            sr9Var.getClass();
            sr9Var.flush();
        }
        this.f = -9223372036854775807L;
        hh6Var.d(z);
    }

    @Override // defpackage.ht9
    public final void o(List list) {
        if (this.b.equals(list)) {
            return;
        }
        this.b = fm3.k(list);
        jx2 jx2Var = this.c;
        if (jx2Var != null) {
            x(jx2Var);
        }
    }

    @Override // defpackage.ht9
    public final void p(long j, long j2) {
        this.k.e.p(j + this.e, j2);
    }

    @Override // defpackage.ht9
    public final void q(boolean z) {
        hh6 hh6Var = this.k;
        if (hh6Var.d) {
            hh6Var.e.q(z);
        }
    }

    @Override // defpackage.ht9
    public final boolean r(boolean z) {
        boolean z2 = false;
        boolean z3 = z && this.j;
        hh6 hh6Var = this.k;
        lz1 lz1Var = hh6Var.e;
        if (z3 && hh6Var.u == 0) {
            z2 = true;
        }
        return lz1Var.a.b(z2);
    }

    @Override // defpackage.ht9
    public final void s(uq9 uq9Var) {
        hh6 hh6Var = this.k;
        hh6Var.q = uq9Var;
        hh6Var.e.j = uq9Var;
    }

    @Override // defpackage.ht9
    public final void t(Surface surface, d68 d68Var) {
        hh6 hh6Var = this.k;
        Pair pair = hh6Var.t;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((d68) hh6Var.t.second).equals(d68Var)) {
            return;
        }
        hh6Var.t = Pair.create(surface, d68Var);
        hh6Var.f(surface, d68Var.a, d68Var.b);
    }

    @Override // defpackage.ht9
    public final boolean u() {
        return this.j;
    }

    @Override // defpackage.ht9
    public final void v(int i, long j, jx2 jx2Var, List list) {
        w02.L(this.j);
        this.b = fm3.k(list);
        this.d = true;
        this.c = jx2Var;
        hh6 hh6Var = this.k;
        hh6Var.x = -9223372036854775807L;
        hh6Var.y = false;
        x(jx2Var);
        long j2 = this.f;
        boolean z = j2 == -9223372036854775807L;
        if (hh6Var.d || z) {
            long j3 = z ? -4611686018427387904L : 1 + j2;
            hh6Var.k.a(j3, new gh6(this.e + j, j3, i));
        }
    }

    @Override // defpackage.ht9
    public final void w() {
        hh6 hh6Var = this.k;
        lz1 lz1Var = hh6Var.e;
        if (hh6Var.k.t() == 0) {
            lz1Var.w();
            return;
        }
        n86 n86Var = new n86();
        boolean z = true;
        while (hh6Var.k.t() > 0) {
            gh6 gh6Var = (gh6) hh6Var.k.m();
            gh6Var.getClass();
            if (z) {
                int i = gh6Var.b;
                if (i == 0 || i == 1) {
                    gh6Var = new gh6(gh6Var.a, gh6Var.c, 0);
                } else {
                    lz1Var.w();
                }
                z = false;
            }
            n86Var.a(gh6Var.c, gh6Var);
        }
        hh6Var.k = n86Var;
    }

    public final void x(jx2 jx2Var) {
        ix2 ix2VarA = jx2Var.a();
        v81 v81Var = jx2Var.E;
        if (v81Var == null || !v81Var.f()) {
            v81Var = v81.h;
        }
        ix2VarA.D = v81Var;
        jx2 jx2Var2 = new jx2(ix2VarA);
        int i = !this.d ? 2 : 1;
        sr9 sr9Var = this.k.p;
        sr9Var.getClass();
        sr9Var.m(0, i, jx2Var2, this.b, 0L);
    }
}
