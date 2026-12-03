package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class iu1 implements bl4, ab5, nf5, pf5, ui1 {
    public final /* synthetic */ int X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ iu1(int i, long j, Object obj) {
        this.Z = obj;
        this.X = i;
        this.Y = j;
    }

    @Override // defpackage.ui1
    public void accept(Object obj) {
        kr8 kr8Var = (kr8) this.Z;
        nq1 nq1Var = (nq1) obj;
        kr8Var.h.getClass();
        byte[] bArrF = zh0.f(nq1Var.a, nq1Var.c);
        i86 i86Var = kr8Var.c;
        i86Var.L(bArrF.length, bArrF);
        kr8Var.a.e(bArrF.length, i86Var);
        long j = nq1Var.b;
        jx2 jx2Var = kr8Var.h;
        long j2 = this.Y;
        if (j == -9223372036854775807L) {
            w02.L(jx2Var.t == Long.MAX_VALUE);
        } else {
            long j3 = jx2Var.t;
            j2 = j3 == Long.MAX_VALUE ? j2 + j : j + j3;
        }
        kr8Var.a.a(j2, this.X | 1, bArrF.length, 0, null);
    }

    @Override // defpackage.bl4
    public void b(Object obj) {
        ((ze) obj).g((ye) this.Z, this.X, this.Y);
    }

    @Override // defpackage.ab5
    public void d(ph3 ph3Var, int i) {
        db5 db5Var = (db5) this.Z;
        ph3Var.S(db5Var.c, i, this.X, this.Y);
    }

    @Override // defpackage.nf5
    public void e(jj6 jj6Var, md5 md5Var) {
        rf5 rf5Var = (rf5) this.Z;
        jj6Var.p(rf5Var.K0(md5Var, jj6Var, this.X), this.Y);
    }

    @Override // defpackage.pf5
    public Object i(tc5 tc5Var, md5 md5Var, int i) {
        List list = (List) this.Z;
        int i2 = this.X;
        return tc5Var.w(md5Var, list, i2 == -1 ? tc5Var.t.m0() : i2, i2 == -1 ? tc5Var.t.K0() : this.Y);
    }

    public /* synthetic */ iu1(ye yeVar, int i, long j, long j2) {
        this.Z = yeVar;
        this.X = i;
        this.Y = j;
    }

    public /* synthetic */ iu1(kr8 kr8Var, long j, int i) {
        this.Z = kr8Var;
        this.Y = j;
        this.X = i;
    }
}
