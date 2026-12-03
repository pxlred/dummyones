package defpackage;

import android.os.SystemClock;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mf6 {
    public final nh6 a;
    public final bq b;
    public final im1 c;
    public fc5 d;
    public long e;
    public long f;
    public long g;

    public mf6(nh6 nh6Var, bq bqVar, ck1 ck1Var) {
        ck1Var.getClass();
        this.a = nh6Var;
        this.b = bqVar;
        this.c = ck1Var;
        this.g = -1L;
        nh6Var.x(new lf6(this));
        a(nh6Var.a());
    }

    public final void a(fc5 fc5Var) {
        this.d = fc5Var;
        this.e = System.currentTimeMillis();
        this.f = 0L;
        this.g = this.a.h0() ? SystemClock.elapsedRealtime() : -1L;
        if (fc5Var != null) {
            xb8 xb8VarC0 = n72.c0(fc5Var);
            px1 px1Var = w32.a;
            rr5.Y(this.c, mw1.Z, null, new bn(this, fc5Var, xb8VarC0, (ek1) null), 2);
        }
    }

    public final void b() {
        if (this.g >= 0) {
            this.f = (SystemClock.elapsedRealtime() - this.g) + this.f;
            this.g = -1L;
        }
        fc5 fc5Var = this.d;
        if (fc5Var == null) {
            return;
        }
        long j = this.f;
        long j2 = this.e;
        this.f = 0L;
        if (this.a.h0()) {
            this.g = SystemClock.elapsedRealtime();
        }
        if (j < 30000 || ((Boolean) this.b.e.T0(dg6.Q)).booleanValue()) {
            return;
        }
        px1 px1Var = w32.a;
        rr5.Y(this.c, mw1.Z, null, new kf6(this, fc5Var, j2, j, null), 2);
    }

    public final long c() {
        return this.f + (this.g >= 0 ? SystemClock.elapsedRealtime() - this.g : 0L);
    }
}
