package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class le implements x13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ fc5 Y;
    public final /* synthetic */ zq5 Z;
    public final /* synthetic */ th6 h0;
    public final /* synthetic */ boolean i0;
    public final /* synthetic */ b86 j0;

    public /* synthetic */ le(fc5 fc5Var, zq5 zq5Var, th6 th6Var, boolean z, b86 b86Var) {
        this.Y = fc5Var;
        this.Z = zq5Var;
        this.h0 = th6Var;
        this.i0 = z;
        this.j0 = b86Var;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        d72 d72Var;
        d72 d72Var2;
        wc5 wc5Var;
        CharSequence charSequence;
        wc5 wc5Var2;
        CharSequence charSequence2;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        do3 do3Var = p74.W0;
        il5 il5Var = il5.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                ne1 ne1Var = t.M0;
                ne1 ne1Var2 = t.P0;
                ne1 ne1Var3 = t.N0;
                ne1 ne1Var4 = t.O0;
                qe0 qe0Var = (qe0) obj;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                qe0Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((b33) lf1Var).g(qe0Var) ? 4 : 2;
                }
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 19) != 18)) {
                    b33Var.V();
                    break;
                } else {
                    boolean z = d72.a(qe0Var.c(), qe0Var.d()) >= 0;
                    if (z) {
                        d72Var = new d72((qe0Var.d() * 0.8f) + 0.0f);
                        d72Var2 = new d72((qe0Var.c() * 0.48f) + 0.0f);
                    } else {
                        d72Var = new d72((qe0Var.c() * 0.72f) + 0.0f);
                        d72Var2 = new d72((qe0Var.d() * 0.42f) + 0.0f);
                    }
                    final float f = ((d72) bd1.L0(d72Var, d72Var2)).X;
                    final boolean z2 = this.i0;
                    final fk7 fk7VarB = hk7.b(z2 ? 28.0f : 10.0f);
                    final fc5 fc5Var = this.Y;
                    ce1 ce1VarY = rw.Y(-1646800077, new v13() { // from class: oe
                        @Override // defpackage.v13
                        public final Object l(Object obj4, Object obj5) {
                            lf1 lf1Var2 = (lf1) obj4;
                            int iIntValue2 = ((Integer) obj5).intValue();
                            b33 b33Var2 = (b33) lf1Var2;
                            if (b33Var2.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                ll5 ll5VarJ = il5.b;
                                ll5 ll5VarM = l68.m(ll5VarJ, f);
                                fk7 fk7Var = fk7VarB;
                                ll5 ll5VarN = t32.N(ll5VarM, 32.0f, fk7Var, 0L, 0L, 24);
                                if (z2) {
                                    ll5VarJ = bi1.j(ll5VarJ, 0.6f, p81.c(-4294967296L, 0.28f), fk7Var);
                                }
                                ll5 ll5VarC = ll5VarN.c(ll5VarJ);
                                b85 b85VarC = de0.c(t.j0, false);
                                int iHashCode = Long.hashCode(b33Var2.U);
                                sb6 sb6VarM = b33Var2.m();
                                ll5 ll5VarB = bi1.B(b33Var2, ll5VarC);
                                ff1.l.getClass();
                                b33Var2.e0();
                                if (b33Var2.T) {
                                    b33Var2.l(p74.W0);
                                } else {
                                    b33Var2.n0();
                                }
                                nl8.B(b33Var2, t.O0, b85VarC);
                                nl8.B(b33Var2, t.N0, sb6VarM);
                                nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode));
                                nl8.y(b33Var2);
                                nl8.B(b33Var2, t.M0, ll5VarB);
                                y06.c(fc5Var, l68.c, "ambient", fk7Var, b33Var2, 432, 0);
                                b33Var2.q(true);
                            } else {
                                b33Var2.V();
                            }
                            return dj9.a;
                        }
                    }, b33Var);
                    ce1 ce1VarY2 = rw.Y(1354160415, new le(fc5Var, this.Z, this.h0, z2, this.j0), b33Var);
                    if (!z) {
                        b33Var.b0(-398014978);
                        ll5 ll5VarH0 = rr5.h0(l68.c, 40.0f, 0.0f, 2);
                        el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
                        int iHashCode = Long.hashCode(b33Var.U);
                        sb6 sb6VarM = b33Var.m();
                        ll5 ll5VarB = bi1.B(b33Var, ll5VarH0);
                        ff1.l.getClass();
                        b33Var.e0();
                        if (b33Var.T) {
                            b33Var.l(do3Var);
                        } else {
                            b33Var.n0();
                        }
                        nl8.B(b33Var, ne1Var4, el7VarA);
                        nl8.B(b33Var, ne1Var3, sb6VarM);
                        fo0.t(iHashCode, b33Var, ne1Var2, b33Var);
                        nl8.B(b33Var, ne1Var, ll5VarB);
                        ce1VarY.l(b33Var, 6);
                        d6.j(b33Var, l68.o(il5Var, 36.0f));
                        e84 e84Var = new e84(1.0f, true);
                        b85 b85VarC = de0.c(t.j0, false);
                        int iHashCode2 = Long.hashCode(b33Var.U);
                        sb6 sb6VarM2 = b33Var.m();
                        ll5 ll5VarB2 = bi1.B(b33Var, e84Var);
                        b33Var.e0();
                        if (b33Var.T) {
                            b33Var.l(do3Var);
                        } else {
                            b33Var.n0();
                        }
                        nl8.B(b33Var, ne1Var4, b85VarC);
                        nl8.B(b33Var, ne1Var3, sb6VarM2);
                        fo0.t(iHashCode2, b33Var, ne1Var2, b33Var);
                        nl8.B(b33Var, ne1Var, ll5VarB2);
                        ce1VarY2.d(t.v0, b33Var, 54);
                        u06.w(b33Var, true, true, false);
                        break;
                    } else {
                        b33Var.b0(-398338308);
                        ll5 ll5VarH02 = rr5.h0(l68.c, 28.0f, 0.0f, 2);
                        lb0 lb0Var = t.w0;
                        ka1 ka1VarA = ia1.a(rw.g, lb0Var, b33Var, 54);
                        int iHashCode3 = Long.hashCode(b33Var.U);
                        sb6 sb6VarM3 = b33Var.m();
                        ll5 ll5VarB3 = bi1.B(b33Var, ll5VarH02);
                        ff1.l.getClass();
                        b33Var.e0();
                        if (b33Var.T) {
                            b33Var.l(do3Var);
                        } else {
                            b33Var.n0();
                        }
                        nl8.B(b33Var, ne1Var4, ka1VarA);
                        nl8.B(b33Var, ne1Var3, sb6VarM3);
                        fo0.t(iHashCode3, b33Var, ne1Var2, b33Var);
                        nl8.B(b33Var, ne1Var, ll5VarB3);
                        ce1VarY.l(b33Var, 6);
                        d6.j(b33Var, l68.h(il5Var, 28.0f));
                        ce1VarY2.d(lb0Var, b33Var, 54);
                        b33Var.q(true);
                        b33Var.q(false);
                        break;
                    }
                }
            default:
                lb0 lb0Var2 = (lb0) obj;
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                lb0Var2.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((b33) lf1Var2).g(lb0Var2) ? 4 : 2;
                }
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    b33Var2.V();
                    break;
                } else {
                    ka1 ka1VarA2 = ia1.a(rw.e, lb0Var2, b33Var2, (((iIntValue2 << 6) & 896) >> 3) & 112);
                    int iHashCode4 = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM4 = b33Var2.m();
                    ll5 ll5VarB4 = bi1.B(b33Var2, il5Var);
                    ff1.l.getClass();
                    b33Var2.e0();
                    if (b33Var2.T) {
                        b33Var2.l(do3Var);
                    } else {
                        b33Var2.n0();
                    }
                    nl8.B(b33Var2, t.O0, ka1VarA2);
                    nl8.B(b33Var2, t.N0, sb6VarM4);
                    nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode4));
                    nl8.y(b33Var2);
                    nl8.B(b33Var2, t.M0, ll5VarB4);
                    fc5 fc5Var2 = this.Y;
                    String string = (fc5Var2 == null || (wc5Var2 = fc5Var2.d) == null || (charSequence2 = wc5Var2.a) == null) ? null : charSequence2.toString();
                    z69.b(string == null ? "" : string, null, -4294967296L, hk8.h(22), ax2.k0, 0L, new k39(lb0Var2.equals(t.w0) ? 3 : 5), 0L, 2, false, 2, 0, null, b33Var2, 1597824, 24960, 240554);
                    d6.j(b33Var2, l68.h(il5Var, 4.0f));
                    String string2 = (fc5Var2 == null || (wc5Var = fc5Var2.d) == null || (charSequence = wc5Var.b) == null) ? null : charSequence.toString();
                    z69.b(string2 == null ? "" : string2, null, p81.c(-4294967296L, 0.72f), hk8.h(16), null, 0L, null, 0L, 2, false, 1, 0, null, b33Var2, 24960, 24960, 241642);
                    d6.j(b33Var2, l68.h(il5Var, 18.0f));
                    mj7.I(((Boolean) this.Z.getValue()).booleanValue(), null, qf2.c(rw.h0(250, 0, null, 6), 0.0f, 2), qf2.d(rw.h0(400, 0, null, 6), 0.0f, 2), null, rw.Y(-9859311, new ge(this.h0, this.i0, this.j0, b2), b33Var2), b33Var2, 1600518);
                    b33Var2.q(true);
                    break;
                }
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ le(boolean z, fc5 fc5Var, zq5 zq5Var, th6 th6Var, b86 b86Var) {
        this.i0 = z;
        this.Y = fc5Var;
        this.Z = zq5Var;
        this.h0 = th6Var;
        this.j0 = b86Var;
    }
}
