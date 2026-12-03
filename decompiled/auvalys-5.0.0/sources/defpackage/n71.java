package defpackage;

import ai.onnxruntime.R;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class n71 implements y13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ n71(Object obj, Object obj2, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
    }

    @Override // defpackage.y13
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj5 = this.Z;
        Object obj6 = this.Y;
        switch (b) {
            case 0:
                String str = (String) obj6;
                wp7 wp7Var = (wp7) obj5;
                oe0 oe0Var = (oe0) obj;
                wb4 wb4Var = (wb4) obj2;
                lf1 lf1Var = (lf1) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                oe0Var.getClass();
                wb4Var.getClass();
                if ((iIntValue & 6) == 0) {
                    i = (((b33) lf1Var).g(oe0Var) ? 4 : 2) | iIntValue;
                } else {
                    i = iIntValue;
                }
                if ((iIntValue & 48) == 0) {
                    i |= ((b33) lf1Var).g(wb4Var) ? 32 : 16;
                }
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(i & 1, (i & 147) != 146)) {
                    b33Var.V();
                } else if (str.equals("uploaded")) {
                    b33Var.b0(2073476857);
                    tt3.l0(oe0Var, wp7Var, ((Boolean) gf8.K(wb4Var, b33Var, (i >> 3) & 14).getValue()).booleanValue(), b33Var, (i & 14) | 64);
                    b33Var.q(false);
                } else {
                    b33Var.b0(2073633500);
                    b33Var.q(false);
                }
                return dj9Var;
            case 1:
                ne1 ne1Var = t.M0;
                ne1 ne1Var2 = t.P0;
                ne1 ne1Var3 = t.N0;
                ne1 ne1Var4 = t.O0;
                f13 f13Var = (f13) obj6;
                lo1 lo1Var = (lo1) obj5;
                mp1 mp1Var = (mp1) obj2;
                lf1 lf1Var2 = (lf1) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                us usVar = rw.c;
                mb0 mb0Var = t.t0;
                ((in) obj).getClass();
                mp1Var.getClass();
                if ((iIntValue2 & 48) == 0) {
                    iIntValue2 |= ((b33) lf1Var2).e(mp1Var.ordinal()) ? 32 : 16;
                }
                int i2 = iIntValue2;
                b33 b33Var2 = (b33) lf1Var2;
                if (b33Var2.S(i2 & 1, (i2 & 145) != 144)) {
                    b89 b89Var = new b89(0L, hk8.h(13), null, null, 0L, null, 3, hk8.h(18), null, 16613373);
                    int iOrdinal = mp1Var.ordinal();
                    il5 il5Var = il5.b;
                    if (iOrdinal != 0) {
                        do3 do3Var = p74.W0;
                        if (iOrdinal == 1) {
                            b33Var2.b0(-56052979);
                            el7 el7VarA = cl7.a(usVar, mb0Var, b33Var2, 48);
                            int iHashCode = Long.hashCode(b33Var2.U);
                            sb6 sb6VarM = b33Var2.m();
                            ll5 ll5VarB = bi1.B(b33Var2, il5Var);
                            ff1.l.getClass();
                            b33Var2.e0();
                            if (b33Var2.T) {
                                b33Var2.l(do3Var);
                            } else {
                                b33Var2.n0();
                            }
                            nl8.B(b33Var2, ne1Var4, el7VarA);
                            nl8.B(b33Var2, ne1Var3, sb6VarM);
                            fo0.t(iHashCode, b33Var2, ne1Var2, b33Var2);
                            nl8.B(b33Var2, ne1Var, ll5VarB);
                            dz6.a(l68.m(il5Var, 14.0f), lo1Var.c, 2.0f, 1, 0.0f, b33Var2, 3462, 32);
                            d6.j(b33Var2, l68.m(il5Var, 8.0f));
                            z69.b(un9.i(R.string.crash_status_sending, b33Var2), null, lo1Var.c, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89Var, b33Var2, 0, 0, 131066);
                            b33Var2.q(true);
                            b33Var2.q(false);
                        } else if (iOrdinal == 2) {
                            b33Var2.b0(-56038295);
                            el7 el7VarA2 = cl7.a(usVar, mb0Var, b33Var2, 48);
                            int iHashCode2 = Long.hashCode(b33Var2.U);
                            sb6 sb6VarM2 = b33Var2.m();
                            ll5 ll5VarB2 = bi1.B(b33Var2, il5Var);
                            ff1.l.getClass();
                            b33Var2.e0();
                            if (b33Var2.T) {
                                b33Var2.l(do3Var);
                            } else {
                                b33Var2.n0();
                            }
                            nl8.B(b33Var2, ne1Var4, el7VarA2);
                            nl8.B(b33Var2, ne1Var3, sb6VarM2);
                            fo0.t(iHashCode2, b33Var2, ne1Var2, b33Var2);
                            nl8.B(b33Var2, ne1Var, ll5VarB2);
                            fi3.a(eh9.i0(), null, l68.m(il5Var, 16.0f), lo1Var.f, b33Var2, 432, 0);
                            d6.j(b33Var2, l68.m(il5Var, 6.0f));
                            z69.b(un9.i(R.string.crash_status_sent, b33Var2), null, lo1Var.c, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89Var, b33Var2, 0, 0, 131066);
                            b33Var2.q(true);
                            b33Var2.q(false);
                        } else {
                            if (iOrdinal != 3) {
                                throw yf9.c(b33Var2, -56055971, false);
                            }
                            b33Var2.b0(-1736801441);
                            Object objP = b33Var2.P();
                            if (objP == kf1.a) {
                                objP = fo0.h(b33Var2);
                            }
                            aq5 aq5Var = (aq5) objP;
                            ll5 ll5VarY = eh9.Y(sg0.E(l68.j(il5Var, 44.0f, 0.0f, 2), aq5Var, b33Var2, 54, 2), aq5Var, null, false, null, new zi7(0), f13Var, 12);
                            el7 el7VarA3 = cl7.a(usVar, mb0Var, b33Var2, 48);
                            int iHashCode3 = Long.hashCode(b33Var2.U);
                            sb6 sb6VarM3 = b33Var2.m();
                            ll5 ll5VarB3 = bi1.B(b33Var2, ll5VarY);
                            ff1.l.getClass();
                            b33Var2.e0();
                            if (b33Var2.T) {
                                b33Var2.l(do3Var);
                            } else {
                                b33Var2.n0();
                            }
                            nl8.B(b33Var2, ne1Var4, el7VarA3);
                            nl8.B(b33Var2, ne1Var3, sb6VarM3);
                            fo0.t(iHashCode3, b33Var2, ne1Var2, b33Var2);
                            nl8.B(b33Var2, ne1Var, ll5VarB3);
                            hl3 hl3VarD = v62.f;
                            if (hl3VarD == null) {
                                gl3 gl3Var = new gl3("Rounded.Refresh", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                nb8 nb8Var = new nb8(-72057594037927936L);
                                w86 w86VarD = yf9.d(17.65f, 6.35f);
                                w86VarD.e(-1.63f, -1.63f, -3.94f, -2.57f, -6.48f, -2.31f);
                                w86VarD.e(-3.67f, 0.37f, -6.69f, 3.35f, -7.1f, 7.02f);
                                w86VarD.d(3.52f, 15.91f, 7.27f, 20.0f, 12.0f, 20.0f);
                                w86VarD.e(3.19f, 0.0f, 5.93f, -1.87f, 7.21f, -4.56f);
                                w86VarD.e(0.32f, -0.67f, -0.16f, -1.44f, -0.9f, -1.44f);
                                w86VarD.e(-0.37f, 0.0f, -0.72f, 0.2f, -0.88f, 0.53f);
                                w86VarD.e(-1.13f, 2.43f, -3.84f, 3.97f, -6.8f, 3.31f);
                                w86VarD.e(-2.22f, -0.49f, -4.01f, -2.3f, -4.48f, -4.52f);
                                w86VarD.d(5.31f, 9.44f, 8.26f, 6.0f, 12.0f, 6.0f);
                                w86VarD.e(1.66f, 0.0f, 3.14f, 0.69f, 4.22f, 1.78f);
                                w86VarD.i(-1.51f, 1.51f);
                                w86VarD.e(-0.63f, 0.63f, -0.19f, 1.71f, 0.7f, 1.71f);
                                w86VarD.f(19.0f);
                                w86VarD.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                                w86VarD.m(6.41f);
                                w86VarD.e(0.0f, -0.89f, -1.08f, -1.34f, -1.71f, -0.71f);
                                w86VarD.i(-0.64f, 0.65f);
                                w86VarD.c();
                                gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
                                hl3VarD = gl3Var.d();
                                v62.f = hl3VarD;
                            }
                            fi3.a(hl3VarD, null, l68.m(il5Var, 16.0f), lo1Var.b, b33Var2, 432, 0);
                            d6.j(b33Var2, l68.m(il5Var, 6.0f));
                            z69.b(un9.i(R.string.crash_status_failed, b33Var2), null, lo1Var.b, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(b89Var, 0L, 0L, ax2.j0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), b33Var2, 0, 0, 131066);
                            b33Var2.q(true);
                            b33Var2.q(false);
                        }
                    } else {
                        b33Var2.b0(-56056171);
                        d6.j(b33Var2, l68.m(il5Var, 0.0f));
                        b33Var2.q(false);
                    }
                } else {
                    b33Var2.V();
                }
                return dj9Var;
            default:
                List list = (List) obj6;
                ny3 ny3Var = (ny3) obj5;
                int iIntValue3 = ((Integer) obj2).intValue();
                lf1 lf1Var3 = (lf1) obj3;
                int iIntValue4 = ((Integer) obj4).intValue();
                ((o94) obj).getClass();
                if ((iIntValue4 & 48) == 0) {
                    iIntValue4 |= ((b33) lf1Var3).e(iIntValue3) ? 32 : 16;
                }
                b33 b33Var3 = (b33) lf1Var3;
                if (b33Var3.S(iIntValue4 & 1, (iIntValue4 & 145) != 144)) {
                    nc1.i((oc9) list.get(iIntValue3), ny3Var, list, null, null, false, false, false, b33Var3, 0, 504);
                } else {
                    b33Var3.V();
                }
                return dj9Var;
        }
    }
}
