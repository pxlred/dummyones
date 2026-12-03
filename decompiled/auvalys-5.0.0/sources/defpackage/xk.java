package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class xk implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;

    public /* synthetic */ xk(long j, boolean z, Object obj, Object obj2, byte b) {
        this.X = b;
        this.Y = j;
        this.Z = z;
        this.h0 = obj;
        this.i0 = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        il5 il5Var = il5.b;
        Object obj3 = this.i0;
        Object obj4 = this.h0;
        boolean z = this.Z;
        long j = this.Y;
        Object[] objArr = 0;
        final byte b2 = 1;
        switch (b) {
            case 0:
                ll5 ll5Var = (ll5) obj4;
                final iy5 iy5Var = (iy5) obj3;
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    zh0 zh0Var = kf1.a;
                    if (j == 9205357640488583168L) {
                        b33Var.b0(4389176);
                        boolean zI = b33Var.i(iy5Var);
                        Object objP = b33Var.P();
                        if (zI || objP == zh0Var) {
                            objP = new f13() { // from class: yk
                                @Override // defpackage.f13
                                public final Object a() {
                                    byte b3 = b2;
                                    iy5 iy5Var2 = iy5Var;
                                    switch (b3) {
                                        case 0:
                                            return Boolean.valueOf((9223372034707292159L & iy5Var2.a()) != 9205357640488583168L);
                                        default:
                                            return Boolean.valueOf((9223372034707292159L & iy5Var2.a()) != 9205357640488583168L);
                                    }
                                }
                            };
                            b33Var.k0(objP);
                        }
                        rr5.o(ll5Var, (f13) objP, z, b33Var, 0);
                        b33Var.q(false);
                        break;
                    } else {
                        b33Var.b0(3458246);
                        us usVar = z ? ah.c : ah.b;
                        ll5 ll5VarL = l68.l(ll5Var, h72.b(j), h72.a(j), 0.0f, 0.0f, 12);
                        el7 el7VarA = cl7.a(usVar, t.s0, b33Var, 0);
                        int iHashCode = Long.hashCode(b33Var.U);
                        sb6 sb6VarM = b33Var.m();
                        ll5 ll5VarB = bi1.B(b33Var, ll5VarL);
                        ff1.l.getClass();
                        b33Var.e0();
                        if (b33Var.T) {
                            b33Var.l(p74.W0);
                        } else {
                            b33Var.n0();
                        }
                        nl8.B(b33Var, t.O0, el7VarA);
                        nl8.B(b33Var, t.N0, sb6VarM);
                        nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                        nl8.y(b33Var);
                        nl8.B(b33Var, t.M0, ll5VarB);
                        boolean zI2 = b33Var.i(iy5Var);
                        Object objP2 = b33Var.P();
                        if (zI2 || objP2 == zh0Var) {
                            final Object[] objArr2 = objArr == true ? 1 : 0;
                            objP2 = new f13() { // from class: yk
                                @Override // defpackage.f13
                                public final Object a() {
                                    byte b3 = objArr2;
                                    iy5 iy5Var2 = iy5Var;
                                    switch (b3) {
                                        case 0:
                                            return Boolean.valueOf((9223372034707292159L & iy5Var2.a()) != 9205357640488583168L);
                                        default:
                                            return Boolean.valueOf((9223372034707292159L & iy5Var2.a()) != 9205357640488583168L);
                                    }
                                }
                            };
                            b33Var.k0(objP2);
                        }
                        rr5.o(il5Var, (f13) objP2, z, b33Var, 6);
                        b33Var.q(true);
                        b33Var.q(false);
                        break;
                    }
                }
            default:
                hl3 hl3Var = (hl3) obj4;
                String str = (String) obj3;
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    b33Var2.V();
                    break;
                } else {
                    fi3.a(hl3Var, str, l68.m(il5Var, 24.0f), p81.c(j, z ? p81.d(j) : 0.38f), b33Var2, 384, 0);
                    break;
                }
        }
        return dj9Var;
    }
}
