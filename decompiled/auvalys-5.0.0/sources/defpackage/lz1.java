package defpackage;

import android.view.Surface;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lz1 implements ht9 {
    public final fr9 a;
    public final gr9 b;
    public final mr9 c;
    public final ArrayDeque d;
    public Surface e;
    public jx2 f;
    public long g;
    public et9 h;
    public Executor i;
    public uq9 j;

    public lz1(fr9 fr9Var, gr9 gr9Var, zw8 zw8Var) {
        this.a = fr9Var;
        this.b = gr9Var;
        fr9Var.l = zw8Var;
        this.c = new mr9(new xd5(this), fr9Var, gr9Var);
        this.d = new ArrayDeque();
        this.f = new jx2(new ix2());
        this.g = -9223372036854775807L;
        this.h = et9.a;
        this.i = new ss((byte) 5);
        this.j = new jz1();
    }

    @Override // defpackage.ht9
    public final void b() {
        mr9 mr9Var = this.c;
        long j = mr9Var.h;
        if (j == -9223372036854775807L) {
            j = Long.MIN_VALUE;
            mr9Var.h = Long.MIN_VALUE;
            mr9Var.i = Long.MIN_VALUE;
        }
        mr9Var.j = j;
    }

    @Override // defpackage.ht9
    public final boolean c() {
        mr9 mr9Var = this.c;
        long j = mr9Var.j;
        return j != -9223372036854775807L && mr9Var.i == j;
    }

    @Override // defpackage.ht9
    public final void d() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.ht9
    public final boolean e(long j, ft9 ft9Var) {
        this.d.add(ft9Var);
        mr9 mr9Var = this.c;
        mr9Var.f.a(j);
        mr9Var.h = j;
        mr9Var.j = -9223372036854775807L;
        this.i.execute(new x0((Object) this, (byte) 24));
        return true;
    }

    @Override // defpackage.ht9
    public final void f() {
        this.b.b();
        fr9 fr9Var = this.a;
        fr9Var.d = false;
        fr9Var.i = -9223372036854775807L;
        lr9 lr9Var = fr9Var.b;
        lr9Var.d = false;
        ir9 ir9Var = lr9Var.c;
        if (ir9Var != null) {
            ir9Var.b();
        }
        lr9Var.a();
    }

    @Override // defpackage.ht9
    public final void g(float f) {
        this.a.h(f);
    }

    @Override // defpackage.ht9
    public final Surface getInputSurface() {
        Surface surface = this.e;
        surface.getClass();
        return surface;
    }

    @Override // defpackage.ht9
    public final void h() {
        this.b.b();
        this.a.d();
    }

    @Override // defpackage.ht9
    public final void i(long j) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.ht9
    public final void j(int i) {
        lr9 lr9Var = this.a.b;
        if (lr9Var.j == i) {
            return;
        }
        lr9Var.j = i;
        lr9Var.d(true);
    }

    @Override // defpackage.ht9
    public final void k() {
        this.e = null;
        this.a.g(null);
    }

    @Override // defpackage.ht9
    public final void l(q95 q95Var) {
        this.h = q95Var;
        this.i = z22.X;
    }

    @Override // defpackage.ht9
    public final boolean m(jx2 jx2Var) {
        return true;
    }

    @Override // defpackage.ht9
    public final void n(boolean z) {
        if (z) {
            fr9 fr9Var = this.a;
            fr9Var.b.b();
            fr9Var.h = -9223372036854775807L;
            fr9Var.f = -9223372036854775807L;
            fr9Var.e = Math.min(fr9Var.e, 1);
            fr9Var.i = -9223372036854775807L;
            fr9Var.n = false;
        }
        this.b.b();
        mr9 mr9Var = this.c;
        n86 n86Var = mr9Var.d;
        xc2 xc2Var = mr9Var.f;
        xc2Var.b = 0;
        xc2Var.c = -1;
        xc2Var.d = 0;
        mr9Var.h = -9223372036854775807L;
        mr9Var.i = -9223372036854775807L;
        mr9Var.j = -9223372036854775807L;
        n86 n86Var2 = mr9Var.e;
        if (n86Var2.t() > 0) {
            w02.A(n86Var2.t() > 0);
            while (n86Var2.t() > 1) {
                n86Var2.m();
            }
            Object objM = n86Var2.m();
            objM.getClass();
            mr9Var.l = ((Long) objM).longValue();
        }
        if (n86Var.t() > 0) {
            w02.A(n86Var.t() > 0);
            while (n86Var.t() > 1) {
                n86Var.m();
            }
            Object objM2 = n86Var.m();
            objM2.getClass();
            n86Var.a(0L, (it9) objM2);
        }
        this.d.clear();
    }

    @Override // defpackage.ht9
    public final void o(List list) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.ht9
    public final void p(long j, long j2) {
        try {
            this.c.a(j, j2);
        } catch (hk2 e) {
            throw new gt9(e, this.f);
        }
    }

    @Override // defpackage.ht9
    public final void q(boolean z) {
        this.a.c(z);
    }

    @Override // defpackage.ht9
    public final boolean r(boolean z) {
        return this.a.b(z);
    }

    @Override // defpackage.ht9
    public final void s(uq9 uq9Var) {
        this.j = uq9Var;
    }

    @Override // defpackage.ht9
    public final void t(Surface surface, d68 d68Var) {
        this.e = surface;
        this.a.g(surface);
    }

    @Override // defpackage.ht9
    public final boolean u() {
        return true;
    }

    @Override // defpackage.ht9
    public final void v(int i, long j, jx2 jx2Var, List list) {
        w02.L(list.isEmpty());
        int i2 = jx2Var.v;
        int i3 = jx2Var.w;
        jx2 jx2Var2 = this.f;
        int i4 = jx2Var2.v;
        mr9 mr9Var = this.c;
        if (i2 != i4 || i3 != jx2Var2.w) {
            n86 n86Var = mr9Var.d;
            long j2 = mr9Var.h;
            n86Var.a(j2 == -9223372036854775807L ? 0L : j2 + 1, new it9(i2, i3));
        }
        float f = jx2Var.z;
        if (f != this.f.z) {
            this.a.f(f);
        }
        this.f = jx2Var;
        if (j != this.g) {
            if (mr9Var.f.d == 0) {
                mr9Var.b.e(i);
                mr9Var.l = j;
            } else {
                n86 n86Var2 = mr9Var.e;
                long j3 = mr9Var.h;
                n86Var2.a(j3 == -9223372036854775807L ? -4611686018427387904L : j3 + 1, Long.valueOf(j));
            }
            this.g = j;
        }
    }

    @Override // defpackage.ht9
    public final void w() {
        fr9 fr9Var = this.a;
        if (fr9Var.e == 0) {
            fr9Var.e = 1;
        }
    }

    @Override // defpackage.ht9
    public final void a() {
    }
}
