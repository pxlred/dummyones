package defpackage;

import android.os.SystemClock;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dq1 {
    public final aj0 a;
    public final im1 b;
    public final eg6 c;
    public final eg6 d;
    public final aw9 e;
    public final eg6 f;
    public bq1 g;
    public el2 h;
    public yi8 i;
    public long j;
    public long k;
    public long l;
    public String m;
    public float n;
    public float o;

    public dq1(aj0 aj0Var, ck1 ck1Var, eg6 eg6Var, eg6 eg6Var2, aw9 aw9Var, eg6 eg6Var3) {
        aj0Var.getClass();
        ck1Var.getClass();
        aw9Var.getClass();
        this.a = aj0Var;
        this.b = ck1Var;
        this.c = eg6Var;
        this.d = eg6Var2;
        this.e = aw9Var;
        this.f = eg6Var3;
        this.g = bq1.X;
        this.j = 5000L;
        this.n = 1.0f;
    }

    public final void a() {
        aw9 aw9Var = this.e;
        float f = aw9Var.b * aw9Var.c * aw9Var.d * aw9Var.e;
        try {
            ((el2) this.c.a()).f(this.n * f);
        } catch (Throwable unused) {
        }
        el2 el2Var = this.h;
        if (el2Var != null) {
            try {
                el2Var.f(f * this.o);
            } catch (Throwable unused2) {
            }
        }
    }

    public final void b() {
        if (this.g == bq1.X && this.n == 1.0f) {
            return;
        }
        d();
    }

    public final boolean c(el2 el2Var) {
        fc5 fc5VarA;
        if (!el2Var.h0() || ((Boolean) this.f.a()).booleanValue()) {
            return false;
        }
        long duration = el2Var.getDuration();
        if (duration == -9223372036854775807L || duration <= 0) {
            return false;
        }
        du6 du6Var = dg6.h;
        aj0 aj0Var = this.a;
        long jB = v62.B((int) ((Number) aj0Var.T0(du6Var)).floatValue(), 1, 15) * 1000;
        this.j = jB;
        if (duration < jB + 2000 || (fc5VarA = el2Var.a()) == null) {
            return false;
        }
        el2Var.B1();
        if (el2Var.H != 1) {
            if (!el2Var.f0()) {
                return false;
            }
            fc5 fc5VarM0 = el2Var.M0(el2Var.b1());
            fc5VarM0.getClass();
            if (((Boolean) aj0Var.T0(dg6.i)).booleanValue()) {
                CharSequence charSequence = fc5VarA.d.c;
                String string = charSequence != null ? charSequence.toString() : null;
                if (string != null && !rp8.e0(string)) {
                    CharSequence charSequence2 = fc5VarM0.d.c;
                    if (string.equals(charSequence2 != null ? charSequence2.toString() : null)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public final void d() {
        this.g = bq1.X;
        el2 el2Var = this.h;
        if (el2Var != null) {
            el2Var.stop();
            el2Var.t();
        }
        this.n = 1.0f;
        this.o = 0.0f;
        a();
        this.m = null;
        sj8 sj8Var = yf6.a;
        sj8 sj8Var2 = yf6.t;
        Boolean bool = Boolean.FALSE;
        sj8Var2.getClass();
        sj8Var2.n(null, bool);
    }

    public final void e() {
        fc5 fc5VarA;
        el2 el2Var = (el2) this.c.a();
        boolean zBooleanValue = ((Boolean) this.a.T0(dg6.g)).booleanValue();
        bq1 bq1Var = this.g;
        if (!zBooleanValue) {
            if (bq1Var != bq1.X) {
                b();
                return;
            }
            return;
        }
        int iOrdinal = bq1Var.ordinal();
        if (iOrdinal == 0) {
            if (c(el2Var)) {
                float f = el2Var.d().a;
                float f2 = f >= 0.25f ? f : 0.25f;
                long duration = el2Var.getDuration() - el2Var.K0();
                long j = this.j;
                if (duration <= ((long) (6000.0f * f2)) + j && duration > j && (fc5VarA = el2Var.a()) != null) {
                    el2 el2Var2 = this.h;
                    if (el2Var2 == null) {
                        el2Var2 = (el2) this.d.a();
                        this.h = el2Var2;
                    }
                    el2Var2.r(fc5VarA, el2Var.getDuration() - this.j);
                    el2Var2.b(el2Var.d());
                    el2Var2.f(0.0f);
                    el2Var2.V(false);
                    el2Var2.c();
                    this.m = fc5VarA.a;
                    this.g = bq1.Y;
                    return;
                }
                return;
            }
            return;
        }
        if (iOrdinal == 1) {
            el2 el2Var3 = this.h;
            if (el2Var3 == null) {
                b();
                return;
            }
            fc5 fc5VarA2 = el2Var.a();
            if (!tt3.o0(fc5VarA2 != null ? fc5VarA2.a : null, this.m) || (!el2Var.h0() && el2Var.i() != 3)) {
                b();
                return;
            }
            if (!c(el2Var)) {
                b();
                return;
            }
            if (el2Var.getDuration() - el2Var.K0() > this.j) {
                return;
            }
            if (el2Var3.i() != 3) {
                b();
                return;
            }
            this.g = bq1.Z;
            el2Var3.m1(el2Var.K0() + 60);
            el2Var3.f(0.0f);
            el2Var3.V(true);
            rr5.Y(this.b, null, null, new cq1(el2Var3, this, null), 3);
            return;
        }
        if (iOrdinal != 2) {
            if (iOrdinal != 3) {
                k91.d();
                return;
            }
            el2 el2Var4 = this.h;
            if (el2Var4 == null) {
                b();
                return;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (!el2Var.s()) {
                if (el2Var4.s()) {
                    el2Var4.V(false);
                }
                this.l = jElapsedRealtime;
                return;
            }
            if (!el2Var4.s()) {
                el2Var4.V(true);
            }
            this.k = (jElapsedRealtime - this.l) + this.k;
            this.l = jElapsedRealtime;
            float f3 = el2Var.d().a;
            float fA = v62.A(this.k / (this.j / (f3 >= 0.25f ? f3 : 0.25f)), 0.0f, 1.0f);
            float f4 = 1.0f - fA;
            float f5 = f4 * f4;
            this.n = 1.0f - f5;
            this.o = f5;
            a();
            if (fA >= 1.0f || el2Var4.i() == 4) {
                d();
            }
        }
    }
}
