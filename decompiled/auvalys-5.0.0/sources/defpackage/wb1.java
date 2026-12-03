package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class wb1 implements h13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ float Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ int h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;

    public /* synthetic */ wb1(float f, int i, ny3 ny3Var, ArrayList arrayList, ArrayList arrayList2, boolean z) {
        this.i0 = arrayList;
        this.Y = f;
        this.k0 = ny3Var;
        this.j0 = arrayList2;
        this.Z = z;
        this.h0 = i;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.k0;
        Object obj3 = this.j0;
        Object obj4 = this.i0;
        switch (b) {
            case 0:
                final ArrayList arrayList = (ArrayList) obj4;
                final ny3 ny3Var = (ny3) obj2;
                final ArrayList arrayList2 = (ArrayList) obj3;
                lb4 lb4Var = (lb4) obj;
                lb4Var.getClass();
                int size = arrayList.size();
                final float f = this.Y;
                final int i = this.h0;
                final boolean z = this.Z;
                lb4.d0(lb4Var, size, null, new ce1(1496825024, true, new y13() { // from class: dc1
                    @Override // defpackage.y13
                    public final Object j(Object obj5, Object obj6, Object obj7, Object obj8) {
                        int iIntValue = ((Integer) obj6).intValue();
                        lf1 lf1Var = (lf1) obj7;
                        int iIntValue2 = ((Integer) obj8).intValue();
                        ((o94) obj5).getClass();
                        if ((iIntValue2 & 48) == 0) {
                            iIntValue2 |= ((b33) lf1Var).e(iIntValue) ? 32 : 16;
                        }
                        b33 b33Var = (b33) lf1Var;
                        if (b33Var.S(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                            ll5 ll5VarO = l68.o(il5.b, f);
                            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
                            int iHashCode = Long.hashCode(b33Var.U);
                            sb6 sb6VarM = b33Var.m();
                            ll5 ll5VarB = bi1.B(b33Var, ll5VarO);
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
                            b33Var.b0(-204231584);
                            int i2 = 0;
                            for (Object obj9 : (Iterable) arrayList.get(iIntValue)) {
                                int i3 = i2 + 1;
                                Integer numValueOf = null;
                                if (i2 < 0) {
                                    r55.l0();
                                    throw null;
                                }
                                oc9 oc9Var = (oc9) obj9;
                                if (z) {
                                    numValueOf = Integer.valueOf((i * iIntValue) + i2 + 1);
                                }
                                nc1.i(oc9Var, ny3Var, arrayList2, null, numValueOf, false, false, false, b33Var, 100663296, 168);
                                i2 = i3;
                            }
                            b33Var.q(false);
                            b33Var.q(true);
                        } else {
                            b33Var.V();
                        }
                        return dj9.a;
                    }
                }), 6);
                break;
            default:
                qe0 qe0Var = (qe0) obj3;
                ud6 ud6Var = (ud6) obj2;
                td6 td6Var = (td6) obj;
                td6Var.getClass();
                float fFloatValue = (((Number) ((um) obj4).e()).floatValue() + 0.5f) * this.Y;
                boolean z2 = this.Z;
                int i2 = this.h0;
                td6Var.x(ud6Var, k75.m0(z2 ? (qi1.h(qe0Var.b) - fFloatValue) - (i2 / 2.0f) : fFloatValue - (i2 / 2.0f)), 0, 0.0f);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ wb1(um umVar, float f, boolean z, qe0 qe0Var, int i, ud6 ud6Var) {
        this.i0 = umVar;
        this.Y = f;
        this.Z = z;
        this.j0 = qe0Var;
        this.h0 = i;
        this.k0 = ud6Var;
    }
}
