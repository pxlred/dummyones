package defpackage;

import android.os.RemoteException;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class de5 implements lh6 {
    public final WeakReference X;
    public final WeakReference Y;

    public de5(tc5 tc5Var, jj6 jj6Var) {
        this.X = new WeakReference(tc5Var);
        this.Y = new WeakReference(jj6Var);
    }

    @Override // defpackage.lh6
    public final void B(int i, boolean z) {
        tc5 tc5VarB = b();
        if (tc5VarB == null) {
            return;
        }
        tc5VarB.G();
        if (((jj6) this.Y.get()) == null) {
            return;
        }
        tc5VarB.s = tc5VarB.s.c(i, z);
        tc5VarB.c.a(true, true);
        try {
            oe5 oe5Var = ((se5) tc5VarB.h.i.i0).p;
            if (oe5Var != null) {
                if (z) {
                    i = 0;
                }
                oe5Var.d = i;
                oe5Var.a().setCurrentVolume(i);
            }
        } catch (RemoteException e) {
            r55.N("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    @Override // defpackage.lh6
    public final void C(long j) {
        tc5 tc5VarB = b();
        if (tc5VarB == null) {
            return;
        }
        tc5VarB.G();
        if (((jj6) this.Y.get()) == null) {
            return;
        }
        zh6 zh6Var = tc5VarB.s;
        vf6 vf6Var = zh6Var.a;
        int i = zh6Var.b;
        sy7 sy7Var = zh6Var.c;
        mh6 mh6Var = zh6Var.d;
        mh6 mh6Var2 = zh6Var.e;
        int i2 = zh6Var.f;
        cg6 cg6Var = zh6Var.g;
        int i3 = zh6Var.h;
        boolean z = zh6Var.i;
        la9 la9Var = zh6Var.j;
        int i4 = zh6Var.k;
        it9 it9Var = zh6Var.l;
        wc5 wc5Var = zh6Var.m;
        float f = zh6Var.n;
        float f2 = zh6Var.o;
        int i5 = zh6Var.p;
        ty tyVar = zh6Var.q;
        lq1 lq1Var = zh6Var.r;
        q12 q12Var = zh6Var.s;
        int i6 = zh6Var.t;
        boolean z2 = zh6Var.u;
        boolean z3 = zh6Var.v;
        int i7 = zh6Var.w;
        boolean z4 = zh6Var.x;
        boolean z5 = zh6Var.y;
        int i8 = zh6Var.z;
        int i9 = zh6Var.A;
        wc5 wc5Var2 = zh6Var.B;
        long j2 = zh6Var.D;
        long j3 = zh6Var.E;
        id9 id9Var = zh6Var.F;
        bd9 bd9Var = zh6Var.G;
        w02.L(la9Var.p() || sy7Var.a.b < la9Var.o());
        tc5VarB.s = new zh6(vf6Var, i, sy7Var, mh6Var, mh6Var2, i2, cg6Var, i3, z, it9Var, la9Var, i4, wc5Var, f, f2, tyVar, i5, lq1Var, q12Var, i6, z2, z3, i7, i8, i9, z4, z5, wc5Var2, j, j2, j3, id9Var, bd9Var);
        tc5VarB.c.a(true, true);
        try {
            tc5VarB.h.i.getClass();
        } catch (RemoteException e) {
            r55.N("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    @Override // defpackage.lh6
    public final void D(int i, mh6 mh6Var, mh6 mh6Var2) {
        tc5 tc5VarB = b();
        if (tc5VarB == null) {
            return;
        }
        tc5VarB.G();
        if (((jj6) this.Y.get()) == null) {
            return;
        }
        tc5VarB.s = tc5VarB.s.h(i, mh6Var, mh6Var2);
        tc5VarB.c.a(true, true);
        try {
            se5 se5Var = (se5) tc5VarB.h.i.i0;
            se5Var.P(se5Var.g.t);
        } catch (RemoteException e) {
            r55.N("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    @Override // defpackage.lh6
    public final void E(wc5 wc5Var) {
        tc5 tc5VarB = b();
        if (tc5VarB == null) {
            return;
        }
        tc5VarB.G();
        if (((jj6) this.Y.get()) == null) {
            return;
        }
        zh6 zh6Var = tc5VarB.s;
        vf6 vf6Var = zh6Var.a;
        int i = zh6Var.b;
        sy7 sy7Var = zh6Var.c;
        mh6 mh6Var = zh6Var.d;
        mh6 mh6Var2 = zh6Var.e;
        int i2 = zh6Var.f;
        cg6 cg6Var = zh6Var.g;
        int i3 = zh6Var.h;
        boolean z = zh6Var.i;
        la9 la9Var = zh6Var.j;
        int i4 = zh6Var.k;
        it9 it9Var = zh6Var.l;
        wc5 wc5Var2 = zh6Var.m;
        float f = zh6Var.n;
        float f2 = zh6Var.o;
        int i5 = zh6Var.p;
        ty tyVar = zh6Var.q;
        lq1 lq1Var = zh6Var.r;
        q12 q12Var = zh6Var.s;
        int i6 = zh6Var.t;
        boolean z2 = zh6Var.u;
        boolean z3 = zh6Var.v;
        int i7 = zh6Var.w;
        boolean z4 = zh6Var.x;
        boolean z5 = zh6Var.y;
        int i8 = zh6Var.z;
        int i9 = zh6Var.A;
        long j = zh6Var.C;
        long j2 = zh6Var.D;
        long j3 = zh6Var.E;
        id9 id9Var = zh6Var.F;
        bd9 bd9Var = zh6Var.G;
        w02.L(la9Var.p() || sy7Var.a.b < la9Var.o());
        tc5VarB.s = new zh6(vf6Var, i, sy7Var, mh6Var, mh6Var2, i2, cg6Var, i3, z, it9Var, la9Var, i4, wc5Var2, f, f2, tyVar, i5, lq1Var, q12Var, i6, z2, z3, i7, i8, i9, z4, z5, wc5Var, j, j2, j3, id9Var, bd9Var);
        tc5VarB.c.a(true, true);
        try {
            tc5VarB.h.i.u();
        } catch (RemoteException e) {
            r55.N("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    @Override // defpackage.lh6
    public final void F(wc5 wc5Var) {
        tc5 tc5VarB = b();
        if (tc5VarB == null) {
            return;
        }
        tc5VarB.G();
        tc5VarB.s = tc5VarB.s.g(wc5Var);
        tc5VarB.c.a(true, true);
        try {
            tc5VarB.h.i.q(wc5Var);
        } catch (RemoteException e) {
            r55.N("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    @Override // defpackage.lh6
    public final void G(long j) {
        tc5 tc5VarB = b();
        if (tc5VarB == null) {
            return;
        }
        tc5VarB.G();
        if (((jj6) this.Y.get()) == null) {
            return;
        }
        zh6 zh6Var = tc5VarB.s;
        vf6 vf6Var = zh6Var.a;
        int i = zh6Var.b;
        sy7 sy7Var = zh6Var.c;
        mh6 mh6Var = zh6Var.d;
        mh6 mh6Var2 = zh6Var.e;
        int i2 = zh6Var.f;
        cg6 cg6Var = zh6Var.g;
        int i3 = zh6Var.h;
        boolean z = zh6Var.i;
        la9 la9Var = zh6Var.j;
        int i4 = zh6Var.k;
        it9 it9Var = zh6Var.l;
        wc5 wc5Var = zh6Var.m;
        float f = zh6Var.n;
        float f2 = zh6Var.o;
        int i5 = zh6Var.p;
        ty tyVar = zh6Var.q;
        lq1 lq1Var = zh6Var.r;
        q12 q12Var = zh6Var.s;
        int i6 = zh6Var.t;
        boolean z2 = zh6Var.u;
        boolean z3 = zh6Var.v;
        int i7 = zh6Var.w;
        boolean z4 = zh6Var.x;
        boolean z5 = zh6Var.y;
        int i8 = zh6Var.z;
        int i9 = zh6Var.A;
        wc5 wc5Var2 = zh6Var.B;
        long j2 = zh6Var.C;
        long j3 = zh6Var.E;
        id9 id9Var = zh6Var.F;
        bd9 bd9Var = zh6Var.G;
        w02.L(la9Var.p() || sy7Var.a.b < la9Var.o());
        tc5VarB.s = new zh6(vf6Var, i, sy7Var, mh6Var, mh6Var2, i2, cg6Var, i3, z, it9Var, la9Var, i4, wc5Var, f, f2, tyVar, i5, lq1Var, q12Var, i6, z2, z3, i7, i8, i9, z4, z5, wc5Var2, j2, j, j3, id9Var, bd9Var);
        tc5VarB.c.a(true, true);
        try {
            tc5VarB.h.i.getClass();
        } catch (RemoteException e) {
            r55.N("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    @Override // defpackage.lh6
    public final void H(la9 la9Var, int i) {
        tc5 tc5VarB = b();
        if (tc5VarB == null) {
            return;
        }
        tc5VarB.G();
        jj6 jj6Var = (jj6) this.Y.get();
        if (jj6Var == null) {
            return;
        }
        tc5VarB.s = tc5VarB.s.n(la9Var, jj6Var.V0(), i);
        tc5VarB.c.a(false, true);
        try {
            tc5VarB.h.i.t(la9Var);
        } catch (RemoteException e) {
            r55.N("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    @Override // defpackage.lh6
    public final void I() {
        tc5 tc5VarB = b();
        if (tc5VarB == null) {
            return;
        }
        tc5VarB.G();
        aj0 aj0Var = tc5VarB.g.h;
        fm3 fm3VarU0 = aj0Var.u0();
        for (int i = 0; i < fm3VarU0.size(); i++) {
            md5 md5Var = (md5) fm3VarU0.get(i);
            aj0Var.w0(md5Var);
            tc5VarB.c(md5Var, new w65((byte) 11));
        }
    }

    @Override // defpackage.lh6
    public final void N(cg6 cg6Var) {
        tc5 tc5VarB = b();
        if (tc5VarB == null) {
            return;
        }
        tc5VarB.G();
        if (((jj6) this.Y.get()) == null) {
            return;
        }
        tc5VarB.s = tc5VarB.s.e(cg6Var);
        tc5VarB.c.a(true, true);
        try {
            se5 se5Var = (se5) tc5VarB.h.i.i0;
            se5Var.P(se5Var.g.t);
        } catch (RemoteException e) {
            r55.N("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    @Override // defpackage.lh6
    public final void O(jh6 jh6Var) {
        tc5 tc5VarB = b();
        if (tc5VarB == null) {
            return;
        }
        tc5VarB.G();
        if (((jj6) this.Y.get()) == null) {
            return;
        }
        tc5VarB.f(jh6Var);
    }

    @Override // defpackage.lh6
    public final void P(q12 q12Var) {
        tc5 tc5VarB = b();
        if (tc5VarB == null) {
            return;
        }
        tc5VarB.G();
        if (((jj6) this.Y.get()) == null) {
            return;
        }
        zh6 zh6Var = tc5VarB.s;
        vf6 vf6Var = zh6Var.a;
        int i = zh6Var.b;
        sy7 sy7Var = zh6Var.c;
        mh6 mh6Var = zh6Var.d;
        mh6 mh6Var2 = zh6Var.e;
        int i2 = zh6Var.f;
        cg6 cg6Var = zh6Var.g;
        int i3 = zh6Var.h;
        boolean z = zh6Var.i;
        la9 la9Var = zh6Var.j;
        int i4 = zh6Var.k;
        it9 it9Var = zh6Var.l;
        wc5 wc5Var = zh6Var.m;
        float f = zh6Var.n;
        float f2 = zh6Var.o;
        int i5 = zh6Var.p;
        ty tyVar = zh6Var.q;
        lq1 lq1Var = zh6Var.r;
        int i6 = zh6Var.t;
        boolean z2 = zh6Var.u;
        boolean z3 = zh6Var.v;
        int i7 = zh6Var.w;
        boolean z4 = zh6Var.x;
        boolean z5 = zh6Var.y;
        int i8 = zh6Var.z;
        int i9 = zh6Var.A;
        wc5 wc5Var2 = zh6Var.B;
        long j = zh6Var.C;
        long j2 = zh6Var.D;
        long j3 = zh6Var.E;
        id9 id9Var = zh6Var.F;
        bd9 bd9Var = zh6Var.G;
        w02.L(la9Var.p() || sy7Var.a.b < la9Var.o());
        tc5VarB.s = new zh6(vf6Var, i, sy7Var, mh6Var, mh6Var2, i2, cg6Var, i3, z, it9Var, la9Var, i4, wc5Var, f, f2, tyVar, i5, lq1Var, q12Var, i6, z2, z3, i7, i8, i9, z4, z5, wc5Var2, j, j2, j3, id9Var, bd9Var);
        tc5VarB.c.a(true, true);
        try {
            tc5VarB.h.i.n();
        } catch (RemoteException e) {
            r55.N("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    @Override // defpackage.lh6
    public final void Q(long j) {
        tc5 tc5VarB = b();
        if (tc5VarB == null) {
            return;
        }
        tc5VarB.G();
        if (((jj6) this.Y.get()) == null) {
            return;
        }
        zh6 zh6Var = tc5VarB.s;
        vf6 vf6Var = zh6Var.a;
        int i = zh6Var.b;
        sy7 sy7Var = zh6Var.c;
        mh6 mh6Var = zh6Var.d;
        mh6 mh6Var2 = zh6Var.e;
        int i2 = zh6Var.f;
        cg6 cg6Var = zh6Var.g;
        int i3 = zh6Var.h;
        boolean z = zh6Var.i;
        la9 la9Var = zh6Var.j;
        int i4 = zh6Var.k;
        it9 it9Var = zh6Var.l;
        wc5 wc5Var = zh6Var.m;
        float f = zh6Var.n;
        float f2 = zh6Var.o;
        int i5 = zh6Var.p;
        ty tyVar = zh6Var.q;
        lq1 lq1Var = zh6Var.r;
        q12 q12Var = zh6Var.s;
        int i6 = zh6Var.t;
        boolean z2 = zh6Var.u;
        boolean z3 = zh6Var.v;
        int i7 = zh6Var.w;
        boolean z4 = zh6Var.x;
        boolean z5 = zh6Var.y;
        int i8 = zh6Var.z;
        int i9 = zh6Var.A;
        wc5 wc5Var2 = zh6Var.B;
        long j2 = zh6Var.C;
        long j3 = zh6Var.D;
        id9 id9Var = zh6Var.F;
        bd9 bd9Var = zh6Var.G;
        w02.L(la9Var.p() || sy7Var.a.b < la9Var.o());
        tc5VarB.s = new zh6(vf6Var, i, sy7Var, mh6Var, mh6Var2, i2, cg6Var, i3, z, it9Var, la9Var, i4, wc5Var, f, f2, tyVar, i5, lq1Var, q12Var, i6, z2, z3, i7, i8, i9, z4, z5, wc5Var2, j2, j3, j, id9Var, bd9Var);
        tc5VarB.c.a(true, true);
    }

    @Override // defpackage.lh6
    public final void R(int i, int i2) {
        tc5 tc5VarB = b();
        if (tc5VarB == null) {
            return;
        }
        tc5VarB.G();
        if (((jj6) this.Y.get()) == null) {
            return;
        }
        tc5VarB.d(new sk2(i, i2, (byte) 3));
    }

    @Override // defpackage.lh6
    public final void U(boolean z) {
        tc5 tc5VarB = b();
        if (tc5VarB == null) {
            return;
        }
        tc5VarB.G();
        if (((jj6) this.Y.get()) == null) {
            return;
        }
        zh6 zh6Var = tc5VarB.s;
        vf6 vf6Var = zh6Var.a;
        int i = zh6Var.b;
        sy7 sy7Var = zh6Var.c;
        mh6 mh6Var = zh6Var.d;
        mh6 mh6Var2 = zh6Var.e;
        int i2 = zh6Var.f;
        cg6 cg6Var = zh6Var.g;
        int i3 = zh6Var.h;
        boolean z2 = zh6Var.i;
        la9 la9Var = zh6Var.j;
        int i4 = zh6Var.k;
        it9 it9Var = zh6Var.l;
        wc5 wc5Var = zh6Var.m;
        float f = zh6Var.n;
        float f2 = zh6Var.o;
        int i5 = zh6Var.p;
        ty tyVar = zh6Var.q;
        lq1 lq1Var = zh6Var.r;
        q12 q12Var = zh6Var.s;
        int i6 = zh6Var.t;
        boolean z3 = zh6Var.u;
        boolean z4 = zh6Var.v;
        int i7 = zh6Var.w;
        boolean z5 = zh6Var.y;
        int i8 = zh6Var.z;
        int i9 = zh6Var.A;
        wc5 wc5Var2 = zh6Var.B;
        long j = zh6Var.C;
        long j2 = zh6Var.D;
        long j3 = zh6Var.E;
        id9 id9Var = zh6Var.F;
        bd9 bd9Var = zh6Var.G;
        w02.L(la9Var.p() || sy7Var.a.b < la9Var.o());
        tc5VarB.s = new zh6(vf6Var, i, sy7Var, mh6Var, mh6Var2, i2, cg6Var, i3, z2, it9Var, la9Var, i4, wc5Var, f, f2, tyVar, i5, lq1Var, q12Var, i6, z3, z4, i7, i8, i9, z, z5, wc5Var2, j, j2, j3, id9Var, bd9Var);
        tc5VarB.c.a(true, true);
        try {
            se5 se5Var = (se5) tc5VarB.h.i.i0;
            se5Var.P(se5Var.g.t);
        } catch (RemoteException e) {
            r55.N("MediaSessionImpl", "Exception in using media1 API", e);
        }
        tc5VarB.D();
    }

    @Override // defpackage.lh6
    public final void a(it9 it9Var) {
        tc5 tc5VarB = b();
        if (tc5VarB == null) {
            return;
        }
        tc5VarB.G();
        zh6 zh6Var = tc5VarB.s;
        vf6 vf6Var = zh6Var.a;
        int i = zh6Var.b;
        sy7 sy7Var = zh6Var.c;
        mh6 mh6Var = zh6Var.d;
        mh6 mh6Var2 = zh6Var.e;
        int i2 = zh6Var.f;
        cg6 cg6Var = zh6Var.g;
        int i3 = zh6Var.h;
        boolean z = zh6Var.i;
        la9 la9Var = zh6Var.j;
        int i4 = zh6Var.k;
        wc5 wc5Var = zh6Var.m;
        float f = zh6Var.n;
        float f2 = zh6Var.o;
        int i5 = zh6Var.p;
        ty tyVar = zh6Var.q;
        lq1 lq1Var = zh6Var.r;
        q12 q12Var = zh6Var.s;
        int i6 = zh6Var.t;
        boolean z2 = zh6Var.u;
        boolean z3 = zh6Var.v;
        int i7 = zh6Var.w;
        boolean z4 = zh6Var.x;
        boolean z5 = zh6Var.y;
        int i8 = zh6Var.z;
        int i9 = zh6Var.A;
        wc5 wc5Var2 = zh6Var.B;
        long j = zh6Var.C;
        long j2 = zh6Var.D;
        long j3 = zh6Var.E;
        id9 id9Var = zh6Var.F;
        bd9 bd9Var = zh6Var.G;
        w02.L(la9Var.p() || sy7Var.a.b < la9Var.o());
        tc5VarB.s = new zh6(vf6Var, i, sy7Var, mh6Var, mh6Var2, i2, cg6Var, i3, z, it9Var, la9Var, i4, wc5Var, f, f2, tyVar, i5, lq1Var, q12Var, i6, z2, z3, i7, i8, i9, z4, z5, wc5Var2, j, j2, j3, id9Var, bd9Var);
        tc5VarB.c.a(true, true);
        try {
            tc5VarB.h.i.getClass();
        } catch (RemoteException e) {
            r55.N("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final tc5 b() {
        return (tc5) this.X.get();
    }

    @Override // defpackage.lh6
    public final void d(vf6 vf6Var) {
        tc5 tc5VarB = b();
        if (tc5VarB == null) {
            return;
        }
        tc5VarB.G();
        if (((jj6) this.Y.get()) == null) {
            return;
        }
        zh6 zh6Var = tc5VarB.s;
        int i = zh6Var.b;
        sy7 sy7Var = zh6Var.c;
        mh6 mh6Var = zh6Var.d;
        mh6 mh6Var2 = zh6Var.e;
        int i2 = zh6Var.f;
        cg6 cg6Var = zh6Var.g;
        int i3 = zh6Var.h;
        boolean z = zh6Var.i;
        la9 la9Var = zh6Var.j;
        int i4 = zh6Var.k;
        it9 it9Var = zh6Var.l;
        wc5 wc5Var = zh6Var.m;
        float f = zh6Var.n;
        float f2 = zh6Var.o;
        int i5 = zh6Var.p;
        ty tyVar = zh6Var.q;
        lq1 lq1Var = zh6Var.r;
        q12 q12Var = zh6Var.s;
        int i6 = zh6Var.t;
        boolean z2 = zh6Var.u;
        boolean z3 = zh6Var.v;
        int i7 = zh6Var.w;
        boolean z4 = zh6Var.x;
        boolean z5 = zh6Var.y;
        int i8 = zh6Var.z;
        int i9 = zh6Var.A;
        wc5 wc5Var2 = zh6Var.B;
        long j = zh6Var.C;
        long j2 = zh6Var.D;
        long j3 = zh6Var.E;
        id9 id9Var = zh6Var.F;
        bd9 bd9Var = zh6Var.G;
        w02.L(la9Var.p() || sy7Var.a.b < la9Var.o());
        tc5VarB.s = new zh6(vf6Var, i, sy7Var, mh6Var, mh6Var2, i2, cg6Var, i3, z, it9Var, la9Var, i4, wc5Var, f, f2, tyVar, i5, lq1Var, q12Var, i6, z2, z3, i7, i8, i9, z4, z5, wc5Var2, j, j2, j3, id9Var, bd9Var);
        tc5VarB.c.a(true, true);
        try {
            se5 se5Var = (se5) tc5VarB.h.i.i0;
            se5Var.P(se5Var.g.t);
        } catch (RemoteException e) {
            r55.N("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    @Override // defpackage.lh6
    public final void e(int i) {
        tc5 tc5VarB = b();
        if (tc5VarB == null) {
            return;
        }
        tc5VarB.G();
        if (((jj6) this.Y.get()) == null) {
            return;
        }
        tc5VarB.s = tc5VarB.s.i(i);
        tc5VarB.c.a(true, true);
        try {
            tc5VarB.h.i.r(i);
        } catch (RemoteException e) {
            r55.N("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    @Override // defpackage.lh6
    public final void f(int i) {
        tc5 tc5VarB = b();
        if (tc5VarB == null) {
            return;
        }
        tc5VarB.G();
        if (((jj6) this.Y.get()) == null) {
            return;
        }
        zh6 zh6Var = tc5VarB.s;
        tc5VarB.s = zh6Var.d(zh6Var.w, i, zh6Var.v);
        tc5VarB.c.a(true, true);
        try {
            se5 se5Var = (se5) tc5VarB.h.i.i0;
            se5Var.P(se5Var.g.t);
        } catch (RemoteException e) {
            r55.N("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    @Override // defpackage.lh6
    public final void i(ty tyVar) {
        tc5 tc5VarB = b();
        if (tc5VarB == null) {
            return;
        }
        tc5VarB.G();
        if (((jj6) this.Y.get()) == null) {
            return;
        }
        tc5VarB.s = tc5VarB.s.a(tyVar);
        tc5VarB.c.a(true, true);
        try {
            se5 se5Var = (se5) tc5VarB.h.i.i0;
            if (se5Var.g.t.G().a == 0) {
                ((sd5) se5Var.m.Y).a.setPlaybackToLocal(tyVar.c());
            }
        } catch (RemoteException e) {
            r55.N("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    @Override // defpackage.lh6
    public final void j(bd9 bd9Var) {
        tc5 tc5VarB = b();
        if (tc5VarB == null) {
            return;
        }
        tc5VarB.G();
        if (((jj6) this.Y.get()) == null) {
            return;
        }
        tc5VarB.s = tc5VarB.s.o(bd9Var);
        tc5VarB.c.a(true, true);
        tc5VarB.d(new w65((byte) 10));
    }

    @Override // defpackage.lh6
    public final void l(boolean z) {
        tc5 tc5VarB = b();
        if (tc5VarB == null) {
            return;
        }
        tc5VarB.G();
        if (((jj6) this.Y.get()) == null) {
            return;
        }
        zh6 zh6Var = tc5VarB.s;
        vf6 vf6Var = zh6Var.a;
        int i = zh6Var.b;
        sy7 sy7Var = zh6Var.c;
        mh6 mh6Var = zh6Var.d;
        mh6 mh6Var2 = zh6Var.e;
        int i2 = zh6Var.f;
        cg6 cg6Var = zh6Var.g;
        int i3 = zh6Var.h;
        boolean z2 = zh6Var.i;
        la9 la9Var = zh6Var.j;
        int i4 = zh6Var.k;
        it9 it9Var = zh6Var.l;
        wc5 wc5Var = zh6Var.m;
        float f = zh6Var.n;
        float f2 = zh6Var.o;
        int i5 = zh6Var.p;
        ty tyVar = zh6Var.q;
        lq1 lq1Var = zh6Var.r;
        q12 q12Var = zh6Var.s;
        int i6 = zh6Var.t;
        boolean z3 = zh6Var.u;
        boolean z4 = zh6Var.v;
        int i7 = zh6Var.w;
        boolean z5 = zh6Var.x;
        int i8 = zh6Var.z;
        int i9 = zh6Var.A;
        wc5 wc5Var2 = zh6Var.B;
        long j = zh6Var.C;
        long j2 = zh6Var.D;
        long j3 = zh6Var.E;
        id9 id9Var = zh6Var.F;
        bd9 bd9Var = zh6Var.G;
        w02.L(la9Var.p() || sy7Var.a.b < la9Var.o());
        tc5VarB.s = new zh6(vf6Var, i, sy7Var, mh6Var, mh6Var2, i2, cg6Var, i3, z2, it9Var, la9Var, i4, wc5Var, f, f2, tyVar, i5, lq1Var, q12Var, i6, z3, z4, i7, i8, i9, z5, z, wc5Var2, j, j2, j3, id9Var, bd9Var);
        tc5VarB.c.a(true, true);
        try {
            tc5VarB.h.i.getClass();
        } catch (RemoteException e) {
            r55.N("MediaSessionImpl", "Exception in using media1 API", e);
        }
        tc5VarB.D();
    }

    @Override // defpackage.lh6
    public final void n(int i, boolean z) {
        tc5 tc5VarB = b();
        if (tc5VarB == null) {
            return;
        }
        tc5VarB.G();
        if (((jj6) this.Y.get()) == null) {
            return;
        }
        zh6 zh6Var = tc5VarB.s;
        tc5VarB.s = zh6Var.d(i, zh6Var.z, z);
        tc5VarB.c.a(true, true);
        try {
            se5 se5Var = (se5) tc5VarB.h.i.i0;
            se5Var.P(se5Var.g.t);
        } catch (RemoteException e) {
            r55.N("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    @Override // defpackage.lh6
    public final void o(float f) {
        tc5 tc5VarB = b();
        if (tc5VarB == null) {
            return;
        }
        tc5VarB.G();
        tc5VarB.s = tc5VarB.s.p(f);
        tc5VarB.c.a(true, true);
        try {
            tc5VarB.h.i.getClass();
        } catch (RemoteException e) {
            r55.N("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    @Override // defpackage.lh6
    public final void p(int i, fc5 fc5Var) {
        tc5 tc5VarB = b();
        if (tc5VarB == null) {
            return;
        }
        tc5VarB.G();
        if (((jj6) this.Y.get()) == null) {
            return;
        }
        zh6 zh6Var = tc5VarB.s;
        vf6 vf6Var = zh6Var.a;
        sy7 sy7Var = zh6Var.c;
        mh6 mh6Var = zh6Var.d;
        mh6 mh6Var2 = zh6Var.e;
        int i2 = zh6Var.f;
        cg6 cg6Var = zh6Var.g;
        int i3 = zh6Var.h;
        boolean z = zh6Var.i;
        la9 la9Var = zh6Var.j;
        int i4 = zh6Var.k;
        it9 it9Var = zh6Var.l;
        wc5 wc5Var = zh6Var.m;
        float f = zh6Var.n;
        float f2 = zh6Var.o;
        int i5 = zh6Var.p;
        ty tyVar = zh6Var.q;
        lq1 lq1Var = zh6Var.r;
        q12 q12Var = zh6Var.s;
        int i6 = zh6Var.t;
        boolean z2 = zh6Var.u;
        boolean z3 = zh6Var.v;
        int i7 = zh6Var.w;
        boolean z4 = zh6Var.x;
        boolean z5 = zh6Var.y;
        int i8 = zh6Var.z;
        int i9 = zh6Var.A;
        wc5 wc5Var2 = zh6Var.B;
        long j = zh6Var.C;
        long j2 = zh6Var.D;
        long j3 = zh6Var.E;
        id9 id9Var = zh6Var.F;
        bd9 bd9Var = zh6Var.G;
        w02.L(la9Var.p() || sy7Var.a.b < la9Var.o());
        tc5VarB.s = new zh6(vf6Var, i, sy7Var, mh6Var, mh6Var2, i2, cg6Var, i3, z, it9Var, la9Var, i4, wc5Var, f, f2, tyVar, i5, lq1Var, q12Var, i6, z2, z3, i7, i8, i9, z4, z5, wc5Var2, j, j2, j3, id9Var, bd9Var);
        tc5VarB.c.a(true, true);
        try {
            tc5VarB.h.i.o(fc5Var);
        } catch (RemoteException e) {
            r55.N("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    @Override // defpackage.lh6
    public final void r(int i) {
        tc5 tc5VarB = b();
        if (tc5VarB == null) {
            return;
        }
        tc5VarB.G();
        if (((jj6) this.Y.get()) == null) {
            return;
        }
        zh6 zh6Var = tc5VarB.s;
        vf6 vf6Var = zh6Var.a;
        int i2 = zh6Var.b;
        sy7 sy7Var = zh6Var.c;
        mh6 mh6Var = zh6Var.d;
        mh6 mh6Var2 = zh6Var.e;
        int i3 = zh6Var.f;
        cg6 cg6Var = zh6Var.g;
        int i4 = zh6Var.h;
        boolean z = zh6Var.i;
        la9 la9Var = zh6Var.j;
        int i5 = zh6Var.k;
        it9 it9Var = zh6Var.l;
        wc5 wc5Var = zh6Var.m;
        float f = zh6Var.n;
        float f2 = zh6Var.o;
        ty tyVar = zh6Var.q;
        lq1 lq1Var = zh6Var.r;
        q12 q12Var = zh6Var.s;
        int i6 = zh6Var.t;
        boolean z2 = zh6Var.u;
        boolean z3 = zh6Var.v;
        int i7 = zh6Var.w;
        boolean z4 = zh6Var.x;
        boolean z5 = zh6Var.y;
        int i8 = zh6Var.z;
        int i9 = zh6Var.A;
        wc5 wc5Var2 = zh6Var.B;
        long j = zh6Var.C;
        long j2 = zh6Var.D;
        long j3 = zh6Var.E;
        id9 id9Var = zh6Var.F;
        bd9 bd9Var = zh6Var.G;
        w02.L(la9Var.p() || sy7Var.a.b < la9Var.o());
        tc5VarB.s = new zh6(vf6Var, i2, sy7Var, mh6Var, mh6Var2, i3, cg6Var, i4, z, it9Var, la9Var, i5, wc5Var, f, f2, tyVar, i, lq1Var, q12Var, i6, z2, z3, i7, i8, i9, z4, z5, wc5Var2, j, j2, j3, id9Var, bd9Var);
        tc5VarB.c.a(true, true);
        try {
            tc5VarB.h.i.getClass();
        } catch (RemoteException e) {
            r55.N("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    @Override // defpackage.lh6
    public final void s(int i) {
        tc5 tc5VarB = b();
        if (tc5VarB == null) {
            return;
        }
        tc5VarB.G();
        jj6 jj6Var = (jj6) this.Y.get();
        if (jj6Var == null) {
            return;
        }
        tc5VarB.s = tc5VarB.s.f(i, jj6Var.U());
        tc5VarB.c.a(true, true);
        try {
            qe5 qe5Var = tc5VarB.h.i;
            jj6Var.U();
            se5 se5Var = (se5) qe5Var.i0;
            se5Var.P(se5Var.g.t);
        } catch (RemoteException e) {
            r55.N("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    @Override // defpackage.lh6
    public final void u(boolean z) {
        tc5 tc5VarB = b();
        if (tc5VarB == null) {
            return;
        }
        tc5VarB.G();
        if (((jj6) this.Y.get()) == null) {
            return;
        }
        tc5VarB.s = tc5VarB.s.k(z);
        tc5VarB.c.a(true, true);
        try {
            tc5VarB.h.i.s(z);
        } catch (RemoteException e) {
            r55.N("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    @Override // defpackage.lh6
    public final void w(lq1 lq1Var) {
        tc5 tc5VarB = b();
        if (tc5VarB == null) {
            return;
        }
        tc5VarB.G();
        if (((jj6) this.Y.get()) == null) {
            return;
        }
        zh6 zh6Var = tc5VarB.s;
        vf6 vf6Var = zh6Var.a;
        int i = zh6Var.b;
        sy7 sy7Var = zh6Var.c;
        mh6 mh6Var = zh6Var.d;
        mh6 mh6Var2 = zh6Var.e;
        int i2 = zh6Var.f;
        cg6 cg6Var = zh6Var.g;
        int i3 = zh6Var.h;
        boolean z = zh6Var.i;
        la9 la9Var = zh6Var.j;
        int i4 = zh6Var.k;
        it9 it9Var = zh6Var.l;
        wc5 wc5Var = zh6Var.m;
        float f = zh6Var.n;
        float f2 = zh6Var.o;
        int i5 = zh6Var.p;
        ty tyVar = zh6Var.q;
        q12 q12Var = zh6Var.s;
        int i6 = zh6Var.t;
        boolean z2 = zh6Var.u;
        boolean z3 = zh6Var.v;
        int i7 = zh6Var.w;
        boolean z4 = zh6Var.x;
        boolean z5 = zh6Var.y;
        int i8 = zh6Var.z;
        int i9 = zh6Var.A;
        wc5 wc5Var2 = zh6Var.B;
        long j = zh6Var.C;
        long j2 = zh6Var.D;
        long j3 = zh6Var.E;
        id9 id9Var = zh6Var.F;
        bd9 bd9Var = zh6Var.G;
        w02.L(la9Var.p() || sy7Var.a.b < la9Var.o());
        tc5VarB.s = new zh6(vf6Var, i, sy7Var, mh6Var, mh6Var2, i2, cg6Var, i3, z, it9Var, la9Var, i4, wc5Var, f, f2, tyVar, i5, lq1Var, q12Var, i6, z2, z3, i7, i8, i9, z4, z5, wc5Var2, j, j2, j3, id9Var, bd9Var);
        tc5VarB.c.a(true, true);
    }

    @Override // defpackage.lh6
    public final void y(id9 id9Var) {
        tc5 tc5VarB = b();
        if (tc5VarB == null) {
            return;
        }
        tc5VarB.G();
        if (((jj6) this.Y.get()) == null) {
            return;
        }
        tc5VarB.s = tc5VarB.s.b(id9Var);
        tc5VarB.c.a(true, false);
        tc5VarB.d(new w65((byte) 9));
    }
}
