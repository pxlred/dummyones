package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class je implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ je(boolean z, ll5 ll5Var, ce1 ce1Var, int i) {
        this.X = (byte) 6;
        this.Y = z;
        this.Z = ll5Var;
        this.h0 = ce1Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        zh0 zh0Var = kf1.a;
        byte b2 = 0;
        dj9 dj9Var = dj9.a;
        Object obj3 = this.h0;
        Object obj4 = this.Z;
        boolean z = this.Y;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                r55.u((th6) obj4, z, (f13) obj3, (lf1) obj, o42.t0(441));
                break;
            case 1:
                ((Integer) obj2).getClass();
                eh9.n((pt5) obj4, z, (pj8) obj3, (lf1) obj, o42.t0(391));
                break;
            case 2:
                ((Integer) obj2).getClass();
                tt3.i0((th6) obj4, (ai6) obj3, z, (lf1) obj, o42.t0(9));
                break;
            case 3:
                v13 v13Var = (v13) obj4;
                ce1 ce1Var = (ce1) obj3;
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    if (z || v13Var == null) {
                        b33Var.b0(1908007532);
                        b33Var.q(false);
                    } else {
                        b33Var.b0(1907866265);
                        v13Var.l(b33Var, 0);
                        qv3.g(0, b33Var);
                        b33Var.q(false);
                    }
                    ce1Var.d(ma1.d, b33Var, 6);
                    break;
                }
            case 4:
                ((Integer) obj2).getClass();
                kz7.z((wp7) obj4, (oc9) obj3, z, (lf1) obj, o42.t0(9));
                break;
            case 5:
                ((Integer) obj2).getClass();
                oz.u((wp7) obj4, (gk6) obj3, z, (lf1) obj, o42.t0(9));
                break;
            case 6:
                ((Integer) obj2).getClass();
                rr5.b(z, (ll5) obj4, (ce1) obj3, (lf1) obj, o42.t0(385));
                break;
            case 7:
                k76 k76Var = (k76) obj4;
                hl3 hl3Var = (hl3) obj3;
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    b33Var2.V();
                    break;
                } else {
                    ll5 ll5VarH = bi1.h(rr5.B(l68.m(il5.b, 38.0f), z ? hk7.a : hk7.b(12.0f)), k76Var.h, oz.z);
                    b85 b85VarC = de0.c(t.n0, false);
                    int iHashCode = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM = b33Var2.m();
                    ll5 ll5VarB = bi1.B(b33Var2, ll5VarH);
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
                    Object objP = b33Var2.P();
                    if (objP == zh0Var) {
                        objP = new lj5((byte) 5);
                        b33Var2.k0(objP);
                    }
                    y76.b(hl3Var, null, (h13) objP, null, "playIcon", null, rw.Y(2108198603, new ck5(k76Var, b2), b33Var2), b33Var2, 1597824, 42);
                    b33Var2.q(true);
                    break;
                }
            default:
                bq bqVar = (bq) obj4;
                fc5 fc5Var = (fc5) obj3;
                lf1 lf1Var3 = (lf1) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                b33 b33Var3 = (b33) lf1Var3;
                if (!b33Var3.S(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    b33Var3.V();
                    break;
                } else {
                    boolean zI = b33Var3.i(bqVar) | b33Var3.i(fc5Var) | b33Var3.h(z);
                    Object objP2 = b33Var3.P();
                    if (zI || objP2 == zh0Var) {
                        objP2 = new m03(bqVar, fc5Var, z, (byte) 3);
                        b33Var3.k0(objP2);
                    }
                    kz7.o(0, b33Var3, (f13) objP2, z);
                    break;
                }
        }
        return dj9Var;
    }

    public /* synthetic */ je(Object obj, boolean z, Object obj2, int i, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = z;
        this.h0 = obj2;
    }

    public /* synthetic */ je(Object obj, Object obj2, boolean z, int i, byte b) {
        this.X = b;
        this.Z = obj;
        this.h0 = obj2;
        this.Y = z;
    }

    public /* synthetic */ je(boolean z, Object obj, Object obj2, byte b) {
        this.X = b;
        this.Y = z;
        this.Z = obj;
        this.h0 = obj2;
    }
}
