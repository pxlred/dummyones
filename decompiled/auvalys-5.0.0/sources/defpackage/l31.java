package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class l31 extends t1a {
    public final long l;
    public final long m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public final ArrayList r;
    public final ka9 s;
    public j31 t;
    public k31 u;
    public long v;
    public long w;

    public l31(i31 i31Var) {
        super(i31Var.a);
        this.l = i31Var.b;
        this.m = i31Var.c;
        this.n = i31Var.d;
        this.o = i31Var.e;
        this.p = i31Var.f;
        this.q = i31Var.g;
        this.r = new ArrayList();
        this.s = new ka9();
    }

    public final void C(la9 la9Var) {
        long j;
        long j2;
        long j3;
        ka9 ka9Var = this.s;
        la9Var.n(0, ka9Var);
        long j4 = ka9Var.n;
        j31 j31Var = this.t;
        long j5 = this.m;
        ArrayList arrayList = this.r;
        if (j31Var == null || arrayList.isEmpty() || this.o) {
            boolean z = this.p;
            j = this.l;
            if (z) {
                long j6 = ka9Var.j;
                j += j6;
                j2 = j6 + j5;
            } else {
                j2 = j5;
            }
            this.v = j4 + j;
            this.w = j5 != Long.MIN_VALUE ? j4 + j2 : Long.MIN_VALUE;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                h31 h31Var = (h31) arrayList.get(i);
                long j7 = this.v;
                long j8 = this.w;
                h31Var.j0 = j7;
                h31Var.k0 = j8;
            }
            j3 = j2;
        } else {
            j = this.v - j4;
            j3 = j5 != Long.MIN_VALUE ? this.w - j4 : Long.MIN_VALUE;
        }
        try {
            j31 j31Var2 = new j31(la9Var, j, j3, this.q);
            this.t = j31Var2;
            n(j31Var2);
        } catch (k31 e) {
            this.u = e;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((h31) arrayList.get(i2)).l0 = this.u;
            }
        }
    }

    @Override // defpackage.t1a, defpackage.ga0
    public final boolean a(fc5 fc5Var) {
        ga0 ga0Var = this.k;
        return ga0Var.h().e.equals(fc5Var.e) && ga0Var.a(fc5Var);
    }

    @Override // defpackage.ga0
    public final gd5 b(tf5 tf5Var, be beVar, long j) {
        h31 h31Var = new h31(this.k.b(tf5Var, beVar, j), this.n, this.v, this.w, 0);
        this.r.add(h31Var);
        return h31Var;
    }

    @Override // defpackage.vf1, defpackage.ga0
    public final void j() throws k31 {
        k31 k31Var = this.u;
        if (k31Var != null) {
            throw k31Var;
        }
        super.j();
    }

    @Override // defpackage.ga0
    public final void k(la9 la9Var) {
        if (this.u != null) {
            return;
        }
        C(la9Var);
    }

    @Override // defpackage.t1a, defpackage.ga0
    public final void o(gd5 gd5Var) {
        ArrayList arrayList = this.r;
        w02.L(arrayList.remove(gd5Var));
        this.k.o(((h31) gd5Var).X);
        if (!arrayList.isEmpty() || this.o) {
            return;
        }
        j31 j31Var = this.t;
        j31Var.getClass();
        C(j31Var.e);
    }

    @Override // defpackage.vf1, defpackage.ga0
    public final void q() {
        super.q();
        this.u = null;
        this.t = null;
    }
}
