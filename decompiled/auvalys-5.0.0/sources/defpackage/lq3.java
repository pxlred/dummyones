package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lq3 extends yv5 {
    public static final cd9 i1;
    public final wx8 g1;
    public kq3 h1;

    static {
        cd9 cd9VarJ = yd5.j();
        cd9VarJ.t(-281474976710656L);
        cd9VarJ.B(1.0f);
        cd9VarJ.C(1);
        i1 = cd9VarJ;
    }

    public lq3(p74 p74Var) {
        super(p74Var);
        wx8 wx8Var = new wx8();
        wx8Var.h0 = 0;
        this.g1 = wx8Var;
        wx8Var.l0 = this;
        this.h1 = p74Var.l0 != null ? new kq3(this) : null;
    }

    @Override // defpackage.yv5
    public final kl5 A1() {
        return this.g1;
    }

    @Override // defpackage.x75
    public final int E(int i) {
        xd5 xd5VarT = this.y0.t();
        b85 b85VarP = xd5VarT.p();
        p74 p74Var = (p74) xd5VarT.Y;
        return b85VarP.c((yv5) p74Var.J0.e, p74Var.m(), i);
    }

    @Override // defpackage.ud6
    public final void G0(long j, float f, h13 h13Var) {
        R1(j, f, h13Var, null);
        if (this.r0) {
            return;
        }
        this.y0.K0.p.Z0();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.yv5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H1(xv5 xv5Var, long j, rb3 rb3Var, int i, boolean z) {
        int i2;
        boolean z2;
        p74 p74Var = this.y0;
        boolean z3 = false;
        if (xv5Var.l(p74Var)) {
            if (c2(j)) {
                i2 = i;
                z2 = z;
            } else {
                i2 = i;
                if (i2 == 1 && (Float.floatToRawIntBits(s1(j, z1())) & Integer.MAX_VALUE) < 2139095040) {
                    z2 = false;
                }
            }
            z3 = true;
            if (z3) {
                return;
            }
            int i3 = rb3Var.Z;
            dr5 dr5VarY = p74Var.y();
            Object[] objArr = dr5VarY.X;
            int i4 = dr5VarY.Z - 1;
            while (i4 >= 0) {
                p74 p74Var2 = (p74) objArr[i4];
                if (p74Var2.I()) {
                    xv5Var.f(p74Var2, j, rb3Var, i2, z2);
                    long jA = rb3Var.a();
                    if (q42.x(jA) < 0.0f && q42.F(jA) && !q42.E(jA) && !xv5Var.j(rb3Var, p74Var2)) {
                        break;
                    }
                }
                i4--;
                i2 = i;
            }
            rb3Var.Z = i3;
            return;
        }
        i2 = i;
        z2 = z;
        if (z3) {
        }
    }

    @Override // defpackage.x75
    public final int P(int i) {
        xd5 xd5VarT = this.y0.t();
        b85 b85VarP = xd5VarT.p();
        p74 p74Var = (p74) xd5VarT.Y;
        return b85VarP.a((yv5) p74Var.J0.e, p74Var.m(), i);
    }

    @Override // defpackage.x75
    public final ud6 S(long j) {
        O0(j);
        p74 p74Var = this.y0;
        dr5 dr5VarZ = p74Var.z();
        Object[] objArr = dr5VarZ.X;
        int i = dr5VarZ.Z;
        for (int i2 = 0; i2 < i; i2++) {
            ((p74) objArr[i2]).K0.p.p0 = n74.Z;
        }
        U1(p74Var.A0.b(this, p74Var.m(), j));
        L1();
        return this;
    }

    @Override // defpackage.iz4
    public final int U0(rd rdVar) {
        kq3 kq3Var = this.h1;
        if (kq3Var != null) {
            return kq3Var.U0(rdVar);
        }
        a85 a85Var = this.y0.K0.p;
        q74 q74Var = a85Var.C0;
        if (!a85Var.q0) {
            if (a85Var.j0.d == l74.X) {
                q74Var.f = true;
                if (q74Var.b) {
                    a85Var.A0 = true;
                    a85Var.B0 = true;
                }
            } else {
                q74Var.g = true;
            }
        }
        lq3 lq3VarU = a85Var.u();
        boolean z = lq3VarU.s0;
        lq3VarU.s0 = true;
        a85Var.f0();
        lq3VarU.s0 = z;
        Integer num = (Integer) q74Var.i.get(rdVar);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    @Override // defpackage.x75
    public final int j(int i) {
        xd5 xd5VarT = this.y0.t();
        b85 b85VarP = xd5VarT.p();
        p74 p74Var = (p74) xd5VarT.Y;
        return b85VarP.d((yv5) p74Var.J0.e, p74Var.m(), i);
    }

    @Override // defpackage.x75
    public final int s0(int i) {
        xd5 xd5VarT = this.y0.t();
        b85 b85VarP = xd5VarT.p();
        p74 p74Var = (p74) xd5VarT.Y;
        return b85VarP.e((yv5) p74Var.J0.e, p74Var.m(), i);
    }

    @Override // defpackage.yv5
    public final void v1() {
        if (this.h1 == null) {
            this.h1 = new kq3(this);
        }
    }

    @Override // defpackage.yv5
    public final kz4 y1() {
        return this.h1;
    }
}
