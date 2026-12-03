package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kq3 extends kz4 {
    @Override // defpackage.x75
    public final int E(int i) {
        xd5 xd5VarT = this.y0.y0.t();
        b85 b85VarP = xd5VarT.p();
        p74 p74Var = (p74) xd5VarT.Y;
        return b85VarP.c((yv5) p74Var.J0.e, p74Var.l(), i);
    }

    @Override // defpackage.x75
    public final int P(int i) {
        xd5 xd5VarT = this.y0.y0.t();
        b85 b85VarP = xd5VarT.p();
        p74 p74Var = (p74) xd5VarT.Y;
        return b85VarP.a((yv5) p74Var.J0.e, p74Var.l(), i);
    }

    @Override // defpackage.x75
    public final ud6 S(long j) {
        O0(j);
        yv5 yv5Var = this.y0;
        dr5 dr5VarZ = yv5Var.y0.z();
        Object[] objArr = dr5VarZ.X;
        int i = dr5VarZ.Z;
        for (int i2 = 0; i2 < i; i2++) {
            oz4 oz4Var = ((p74) objArr[i2]).K0.q;
            oz4Var.getClass();
            oz4Var.n0 = n74.Z;
        }
        p74 p74Var = yv5Var.y0;
        s1(p74Var.A0.b(this, p74Var.l(), j));
        return this;
    }

    @Override // defpackage.iz4
    public final int U0(rd rdVar) {
        oz4 oz4Var = this.y0.y0.K0.q;
        oz4Var.getClass();
        q74 q74Var = oz4Var.w0;
        if (!oz4Var.o0) {
            t74 t74Var = oz4Var.j0;
            if (t74Var.d == l74.Y) {
                q74Var.f = true;
                if (q74Var.b) {
                    t74Var.f = true;
                    t74Var.g = true;
                }
            } else {
                q74Var.g = true;
            }
        }
        kq3 kq3Var = oz4Var.u().h1;
        Boolean boolValueOf = kq3Var != null ? Boolean.valueOf(kq3Var.s0) : null;
        kq3 kq3Var2 = oz4Var.u().h1;
        if (kq3Var2 != null) {
            kq3Var2.s0 = true;
        }
        oz4Var.f0();
        kq3 kq3Var3 = oz4Var.u().h1;
        if (kq3Var3 != null) {
            kq3Var3.s0 = boolValueOf != null ? boolValueOf.booleanValue() : false;
        }
        Integer num = (Integer) q74Var.i.get(rdVar);
        int iIntValue = num != null ? num.intValue() : Integer.MIN_VALUE;
        this.D0.g(iIntValue, rdVar);
        return iIntValue;
    }

    @Override // defpackage.x75
    public final int j(int i) {
        xd5 xd5VarT = this.y0.y0.t();
        b85 b85VarP = xd5VarT.p();
        p74 p74Var = (p74) xd5VarT.Y;
        return b85VarP.d((yv5) p74Var.J0.e, p74Var.l(), i);
    }

    @Override // defpackage.kz4
    public final void p1() {
        oz4 oz4Var = this.y0.y0.K0.q;
        oz4Var.getClass();
        oz4Var.a1();
    }

    @Override // defpackage.x75
    public final int s0(int i) {
        xd5 xd5VarT = this.y0.y0.t();
        b85 b85VarP = xd5VarT.p();
        p74 p74Var = (p74) xd5VarT.Y;
        return b85VarP.e((yv5) p74Var.J0.e, p74Var.l(), i);
    }
}
