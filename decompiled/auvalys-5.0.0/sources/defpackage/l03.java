package defpackage;

import java.util.WeakHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class l03 implements x13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ th6 Z;
    public final /* synthetic */ ai6 h0;
    public final /* synthetic */ ej6 i0;
    public final /* synthetic */ fc5 j0;
    public final /* synthetic */ boolean k0;
    public final /* synthetic */ Object l0;

    public /* synthetic */ l03(boolean z, y13 y13Var, th6 th6Var, ai6 ai6Var, ej6 ej6Var, fc5 fc5Var, boolean z2) {
        this.Y = z;
        this.l0 = y13Var;
        this.Z = th6Var;
        this.h0 = ai6Var;
        this.i0 = ej6Var;
        this.j0 = fc5Var;
        this.k0 = z2;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        zh0 zh0Var = kf1.a;
        Object obj4 = this.l0;
        boolean z = this.Y;
        switch (b) {
            case 0:
                u15 u15Var = (u15) obj4;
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
                    float fD = qe0Var.c() > 0.0f ? qe0Var.d() / qe0Var.c() : 1.0f;
                    th6 th6Var = this.Z;
                    ej6 ej6Var = this.i0;
                    fc5 fc5Var = this.j0;
                    boolean z2 = this.k0;
                    if (!z) {
                        b33Var.b0(-2094484226);
                        mp2 mp2Var = l68.c;
                        ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
                        int iHashCode = Long.hashCode(b33Var.U);
                        sb6 sb6VarM = b33Var.m();
                        ll5 ll5VarB = bi1.B(b33Var, mp2Var);
                        ff1.l.getClass();
                        b33Var.e0();
                        if (b33Var.T) {
                            b33Var.l(p74.W0);
                        } else {
                            b33Var.n0();
                        }
                        nl8.B(b33Var, t.O0, ka1VarA);
                        nl8.B(b33Var, t.N0, sb6VarM);
                        nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                        nl8.y(b33Var);
                        nl8.B(b33Var, t.M0, ll5VarB);
                        WeakHashMap weakHashMap = f0a.v;
                        d6.j(b33Var, dt1.t0(lp8.c(b33Var).f));
                        tt3.v(th6Var, this.h0.a, false, b33Var, 392);
                        st3.c(l68.f(new e84(1.0f, true), 1.0f), null, rw.Y(1474687138, new s8(th6Var, ej6Var, fc5Var, z2, u15Var), b33Var), b33Var, 3072, 6);
                        b33Var.q(true);
                        b33Var.q(false);
                        break;
                    } else {
                        b33Var.b0(-2094897828);
                        tt3.p(th6Var, ej6Var, fc5Var, z2, true, null, u15Var, b33Var, 221192, 0);
                        boolean zG = b33Var.g(u15Var) | b33Var.d(fD);
                        Object objP = b33Var.P();
                        if (zG || objP == zh0Var) {
                            objP = new qz2(u15Var, fD, (byte) 0);
                            b33Var.k0(objP);
                        }
                        mj7.e0((f13) objP, b33Var);
                        s38.l0(th6Var, false, qe0Var.a(il5.b, t.q0), b33Var, 56);
                        b33Var.q(false);
                        break;
                    }
                }
            default:
                y13 y13Var = (y13) obj4;
                qe0 qe0Var2 = (qe0) obj;
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                qe0Var2.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((b33) lf1Var2).g(qe0Var2) ? 4 : 2;
                }
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    b33Var2.V();
                    break;
                } else {
                    Boolean boolValueOf = Boolean.valueOf(z && y13Var != null);
                    Object objP2 = b33Var2.P();
                    if (objP2 == zh0Var) {
                        objP2 = new ah2((byte) 21);
                        b33Var2.k0(objP2);
                    }
                    y76.b(boolValueOf, null, (h13) objP2, null, "landLyrics", null, rw.Y(2123000123, new g03(y13Var, this.Z, this.h0, qe0Var2, this.i0, this.j0, this.k0), b33Var2), b33Var2, 1597824, 42);
                    break;
                }
        }
        return dj9Var;
    }

    public /* synthetic */ l03(boolean z, th6 th6Var, ej6 ej6Var, fc5 fc5Var, boolean z2, u15 u15Var, ai6 ai6Var) {
        this.Y = z;
        this.Z = th6Var;
        this.i0 = ej6Var;
        this.j0 = fc5Var;
        this.k0 = z2;
        this.l0 = u15Var;
        this.h0 = ai6Var;
    }
}
