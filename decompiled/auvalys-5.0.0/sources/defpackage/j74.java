package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class j74 extends yv5 {
    public static final cd9 i1;
    public h74 g1;
    public i74 h1;

    static {
        cd9 cd9VarJ = yd5.j();
        cd9VarJ.t(-72056498821267456L);
        cd9VarJ.B(1.0f);
        cd9VarJ.C(1);
        i1 = cd9VarJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public j74(p74 p74Var, h74 h74Var) {
        super(p74Var);
        this.g1 = h74Var;
        this.h1 = p74Var.l0 != null ? new i74(this) : null;
        if ((((kl5) h74Var).X.Z & 512) == 0) {
            return;
        }
        df5.b();
        throw null;
    }

    @Override // defpackage.yv5
    public final kl5 A1() {
        return ((kl5) this.g1).X;
    }

    @Override // defpackage.x75
    public final int E(int i) {
        h74 h74Var = this.g1;
        yv5 yv5Var = this.z0;
        yv5Var.getClass();
        return h74Var.O0(this, yv5Var, i);
    }

    @Override // defpackage.ud6
    public final void G0(long j, float f, h13 h13Var) {
        R1(j, f, h13Var, null);
        d2();
    }

    @Override // defpackage.yv5, defpackage.ud6
    public final void J0(long j, float f, v63 v63Var) {
        R1(j, f, null, v63Var);
        d2();
    }

    @Override // defpackage.x75
    public final int P(int i) {
        h74 h74Var = this.g1;
        yv5 yv5Var = this.z0;
        yv5Var.getClass();
        return h74Var.u(this, yv5Var, i);
    }

    @Override // defpackage.yv5
    public final void Q1(it0 it0Var, v63 v63Var) throws Throwable {
        yv5 yv5Var;
        yv5 yv5Var2 = this.z0;
        yv5Var2.getClass();
        yv5Var2.t1(it0Var, v63Var);
        if (!((rg) s74.a(this.y0)).getShowLayoutBounds() || (yv5Var = this.z0) == null) {
            return;
        }
        if (us3.a(this.Z, yv5Var.Z) && ms3.b(yv5Var.J0, 0L)) {
            return;
        }
        long j = this.Z;
        it0Var.g(0.5f, 0.5f, ((int) (j >> 32)) - 0.5f, ((int) (j & 4294967295L)) - 0.5f, i1);
    }

    @Override // defpackage.x75
    public final ud6 S(long j) {
        O0(j);
        h74 h74Var = this.g1;
        yv5 yv5Var = this.z0;
        yv5Var.getClass();
        U1(h74Var.j(this, yv5Var, j));
        L1();
        return this;
    }

    @Override // defpackage.iz4
    public final int U0(rd rdVar) {
        i74 i74Var = this.h1;
        if (i74Var == null) {
            return kz7.N(this, rdVar);
        }
        hq5 hq5Var = i74Var.D0;
        int iD = hq5Var.d(rdVar);
        if (iD >= 0) {
            return hq5Var.c[iD];
        }
        return Integer.MIN_VALUE;
    }

    public final void d2() {
        if (this.r0) {
            return;
        }
        M1();
        yv5 yv5Var = this.z0;
        yv5Var.getClass();
        boolean z = yv5Var.s0;
        yv5Var.s0 = this.s0;
        g1().c();
        yv5Var.s0 = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e2(h74 h74Var) {
        if (h74Var.equals(this.g1) || (((kl5) h74Var).X.Z & 512) == 0) {
            this.g1 = h74Var;
        } else {
            df5.b();
        }
    }

    @Override // defpackage.x75
    public final int j(int i) {
        h74 h74Var = this.g1;
        yv5 yv5Var = this.z0;
        yv5Var.getClass();
        return h74Var.x0(this, yv5Var, i);
    }

    @Override // defpackage.x75
    public final int s0(int i) {
        h74 h74Var = this.g1;
        yv5 yv5Var = this.z0;
        yv5Var.getClass();
        return h74Var.G0(this, yv5Var, i);
    }

    @Override // defpackage.yv5
    public final void v1() {
        if (this.h1 == null) {
            this.h1 = new i74(this);
        }
    }

    @Override // defpackage.yv5
    public final kz4 y1() {
        return this.h1;
    }
}
