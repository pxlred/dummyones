package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ku1 implements lh6, zf5, fa2 {
    public final zw8 X;
    public final ia9 Y;
    public final ka9 Z;
    public final w30 h0;
    public final SparseArray i0;
    public mu2 j0;
    public nh6 k0;
    public dx8 l0;
    public boolean m0;

    public ku1(zw8 zw8Var) {
        zw8Var.getClass();
        this.X = zw8Var;
        this.j0 = new mu2(ao9.t());
        ia9 ia9Var = new ia9();
        this.Y = ia9Var;
        this.Z = new ka9();
        w30 w30Var = new w30();
        w30Var.a = ia9Var;
        xt2 xt2Var = fm3.Y;
        w30Var.b = jd7.i0;
        w30Var.c = od7.k0;
        this.h0 = w30Var;
        this.i0 = new SparseArray();
    }

    @Override // defpackage.lh6
    public final void A(vf6 vf6Var) {
        tf5 tf5Var;
        a0((!(vf6Var instanceof hk2) || (tf5Var = ((hk2) vf6Var).s0) == null) ? V() : W(tf5Var), 10, new k91((byte) 13));
    }

    @Override // defpackage.lh6
    public final void B(int i, boolean z) {
        a0(V(), 30, new k91((byte) 14));
    }

    @Override // defpackage.lh6
    public final void C(long j) {
        a0(V(), 16, new gu1((byte) 1));
    }

    @Override // defpackage.lh6
    public final void D(int i, mh6 mh6Var, mh6 mh6Var2) {
        if (i == 1) {
            this.m0 = false;
        }
        nh6 nh6Var = this.k0;
        nh6Var.getClass();
        w30 w30Var = this.h0;
        w30Var.d = w30.d(nh6Var, (fm3) w30Var.b, (tf5) w30Var.e, (ia9) w30Var.a);
        ye yeVarV = V();
        a0(yeVarV, 11, new fu1(yeVarV, i, mh6Var, mh6Var2));
    }

    @Override // defpackage.lh6
    public final void E(wc5 wc5Var) {
        a0(V(), 14, new k91((byte) 24));
    }

    @Override // defpackage.lh6
    public final void F(wc5 wc5Var) {
        a0(V(), 15, new k91((byte) 22));
    }

    @Override // defpackage.lh6
    public final void G(long j) {
        a0(V(), 17, new gu1((byte) 8));
    }

    @Override // defpackage.lh6
    public final void H(la9 la9Var, int i) {
        nh6 nh6Var = this.k0;
        nh6Var.getClass();
        w30 w30Var = this.h0;
        w30Var.d = w30.d(nh6Var, (fm3) w30Var.b, (tf5) w30Var.e, (ia9) w30Var.a);
        w30Var.o(nh6Var.v0());
        a0(V(), 0, new ju1((byte) 0));
    }

    @Override // defpackage.lh6
    public final void J(boolean z) {
        a0(Z(), 23, new ju1((byte) 2));
    }

    @Override // defpackage.lh6
    public final void K(List list) {
        a0(V(), 27, new gu1((byte) 10));
    }

    @Override // defpackage.lh6
    public final void L(int i, boolean z) {
        a0(V(), -1, new k91((byte) 7));
    }

    @Override // defpackage.fa2
    public final void M(int i, tf5 tf5Var) {
        a0(Y(i, tf5Var), 1027, new gu1((byte) 22));
    }

    @Override // defpackage.lh6
    public final void N(cg6 cg6Var) {
        a0(V(), 12, new k91((byte) 5));
    }

    @Override // defpackage.lh6
    public final void O(jh6 jh6Var) {
        a0(V(), 13, new gu1((byte) 21));
    }

    @Override // defpackage.lh6
    public final void P(q12 q12Var) {
        a0(V(), 29, new k91((byte) 20));
    }

    @Override // defpackage.lh6
    public final void Q(long j) {
        a0(V(), 18, new gu1((byte) 4));
    }

    @Override // defpackage.lh6
    public final void R(int i, int i2) {
        a0(Z(), 24, new k91((byte) 29));
    }

    @Override // defpackage.fa2
    public final void S(int i, tf5 tf5Var, r24 r24Var) {
        a0(Y(i, tf5Var), 1023, new gu1((byte) 24));
    }

    @Override // defpackage.zf5
    public final void T(int i, tf5 tf5Var, qu4 qu4Var, uc5 uc5Var, int i2) {
        a0(Y(i, tf5Var), 1000, new gu1((byte) 3));
    }

    @Override // defpackage.lh6
    public final void U(boolean z) {
        a0(V(), 7, new k91((byte) 9));
    }

    public final ye V() {
        return W((tf5) this.h0.d);
    }

    public final ye W(tf5 tf5Var) {
        this.k0.getClass();
        la9 la9Var = tf5Var == null ? null : (la9) ((od7) this.h0.c).get(tf5Var);
        if (tf5Var != null && la9Var != null) {
            return X(la9Var, la9Var.g(tf5Var.a, this.Y).c, tf5Var);
        }
        int iM0 = this.k0.m0();
        la9 la9VarV0 = this.k0.v0();
        if (iM0 >= la9VarV0.o()) {
            la9VarV0 = la9.a;
        }
        return X(la9VarV0, iM0, null);
    }

    public final ye X(la9 la9Var, int i, tf5 tf5Var) {
        tf5 tf5Var2 = la9Var.p() ? null : tf5Var;
        this.X.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = la9Var.equals(this.k0.v0()) && i == this.k0.m0();
        long jZ = 0;
        if (tf5Var2 == null || !tf5Var2.b()) {
            if (z) {
                jZ = this.k0.Y();
            } else if (!la9Var.p()) {
                jZ = ao9.Z(la9Var.m(i, this.Z, 0L).j);
            }
        } else if (z && this.k0.l0() == tf5Var2.b && this.k0.L() == tf5Var2.c) {
            jZ = this.k0.K0();
        }
        return new ye(jElapsedRealtime, la9Var, i, tf5Var2, jZ, this.k0.v0(), this.k0.m0(), (tf5) this.h0.d, this.k0.K0(), this.k0.o());
    }

    public final ye Y(int i, tf5 tf5Var) {
        this.k0.getClass();
        if (tf5Var != null) {
            return ((la9) ((od7) this.h0.c).get(tf5Var)) != null ? W(tf5Var) : X(la9.a, i, tf5Var);
        }
        la9 la9VarV0 = this.k0.v0();
        if (i >= la9VarV0.o()) {
            la9VarV0 = la9.a;
        }
        return X(la9VarV0, i, null);
    }

    public final ye Z() {
        return W((tf5) this.h0.f);
    }

    @Override // defpackage.lh6
    public final void a(it9 it9Var) {
        ye yeVarZ = Z();
        a0(yeVarZ, 25, new hu1(yeVarZ, it9Var));
    }

    public final void a0(ye yeVar, int i, bl4 bl4Var) {
        this.i0.put(i, yeVar);
        this.j0.g(i, bl4Var);
    }

    @Override // defpackage.fa2
    public final void b(int i, tf5 tf5Var, Exception exc) {
        a0(Y(i, tf5Var), 1024, new gu1((byte) 16));
    }

    public final void b0(el2 el2Var, Looper looper) {
        w02.L(this.k0 == null || ((fm3) this.h0.b).isEmpty());
        el2Var.getClass();
        this.k0 = el2Var;
        zw8 zw8Var = this.X;
        this.l0 = zw8Var.a(looper, null);
        mu2 mu2Var = this.j0;
        tc tcVar = new tc((Object) this, (Object) el2Var, (byte) 4);
        w02.L(zw8Var != null);
        this.j0 = new mu2((CopyOnWriteArraySet) mu2Var.g, looper, looper.getThread(), zw8Var, tcVar, mu2Var.b);
    }

    @Override // defpackage.lh6
    public final void d(vf6 vf6Var) {
        tf5 tf5Var;
        ye yeVarV = (!(vf6Var instanceof hk2) || (tf5Var = ((hk2) vf6Var).s0) == null) ? V() : W(tf5Var);
        a0(yeVarV, 10, new eu1(yeVarV, vf6Var));
    }

    @Override // defpackage.lh6
    public final void e(int i) {
        a0(V(), 8, new k91((byte) 25));
    }

    @Override // defpackage.lh6
    public final void f(int i) {
        a0(V(), 6, new k91((byte) 11));
    }

    @Override // defpackage.zf5
    public final void h(int i, tf5 tf5Var, uc5 uc5Var) {
        ye yeVarY = Y(i, tf5Var);
        a0(yeVarY, 1004, new tc((Object) yeVarY, (Object) uc5Var, (byte) 5));
    }

    @Override // defpackage.lh6
    public final void i(ty tyVar) {
        a0(Z(), 20, new k91((byte) 8));
    }

    @Override // defpackage.lh6
    public final void j(bd9 bd9Var) {
        a0(V(), 19, new gu1((byte) 5));
    }

    @Override // defpackage.fa2
    public final void k(int i, tf5 tf5Var, int i2) {
        ye yeVarY = Y(i, tf5Var);
        a0(yeVarY, 1022, new gu1(yeVarY, i2));
    }

    @Override // defpackage.lh6
    public final void l(boolean z) {
        a0(V(), 3, new gu1((byte) 2));
    }

    @Override // defpackage.lh6
    public final void m(li5 li5Var) {
        a0(V(), 28, new gu1((byte) 27));
    }

    @Override // defpackage.lh6
    public final void n(int i, boolean z) {
        a0(V(), 5, new k91((byte) 16));
    }

    @Override // defpackage.lh6
    public final void o(float f) {
        a0(Z(), 22, new ju1((byte) 3));
    }

    @Override // defpackage.lh6
    public final void p(int i, fc5 fc5Var) {
        a0(V(), 1, new ju1((byte) 1));
    }

    @Override // defpackage.zf5
    public final void q(int i, tf5 tf5Var, qu4 qu4Var, uc5 uc5Var) {
        a0(Y(i, tf5Var), 1002, new gu1((byte) 13));
    }

    @Override // defpackage.lh6
    public final void r(int i) {
        a0(Z(), 21, new k91((byte) 21));
    }

    @Override // defpackage.lh6
    public final void s(int i) {
        a0(V(), 4, new k91((byte) 19));
    }

    @Override // defpackage.zf5
    public final void t(int i, tf5 tf5Var, qu4 qu4Var, uc5 uc5Var) {
        a0(Y(i, tf5Var), 1001, new gu1((byte) 17));
    }

    @Override // defpackage.lh6
    public final void u(boolean z) {
        a0(V(), 9, new k91((byte) 28));
    }

    @Override // defpackage.zf5
    public final void v(int i, tf5 tf5Var, qu4 qu4Var, uc5 uc5Var, IOException iOException, boolean z) {
        ye yeVarY = Y(i, tf5Var);
        a0(yeVarY, 1003, new vl1(yeVarY, qu4Var, uc5Var, iOException, z));
    }

    @Override // defpackage.lh6
    public final void w(lq1 lq1Var) {
        a0(V(), 27, new gu1((byte) 0));
    }

    @Override // defpackage.fa2
    public final void x(int i, tf5 tf5Var) {
        a0(Y(i, tf5Var), 1025, new gu1((byte) 25));
    }

    @Override // defpackage.lh6
    public final void y(id9 id9Var) {
        a0(V(), 2, new k91((byte) 15));
    }

    @Override // defpackage.lh6
    public final void I() {
    }

    @Override // defpackage.lh6
    public final void c(int i) {
    }

    @Override // defpackage.lh6
    public final void g(boolean z) {
    }

    @Override // defpackage.lh6
    public final void z(nh6 nh6Var, kh6 kh6Var) {
    }
}
