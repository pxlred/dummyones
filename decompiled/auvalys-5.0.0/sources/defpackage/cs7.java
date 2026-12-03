package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class cs7 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ List Y;
    public final /* synthetic */ wp7 Z;
    public final /* synthetic */ ny3 h0;

    public /* synthetic */ cs7(wp7 wp7Var, List list, ny3 ny3Var) {
        this.X = (byte) 0;
        this.Z = wp7Var;
        this.Y = list;
        this.h0 = ny3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x016e  */
    @Override // defpackage.v13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        ny3 ny3Var = this.h0;
        wp7 wp7Var = this.Z;
        List list = this.Y;
        Object obj3 = kf1.a;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                oc9 oc9Var = (oc9) obj;
                oc9Var.getClass();
                String str = oc9Var.a;
                ((List) obj2).getClass();
                th6 th6Var = wp7Var != null ? wp7Var.b : null;
                if (th6Var == null) {
                    Iterator it = list.iterator();
                    int i = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i = -1;
                        } else if (!tt3.o0(((oc9) it.next()).a, str)) {
                            i++;
                        }
                    }
                    int i2 = i >= 0 ? i : 0;
                    if (th6Var != null) {
                        th6.j(th6Var, list, i2, 4);
                    } else {
                        ny3Var.a.l(oc9Var, list);
                    }
                } else {
                    fc5 fc5VarC = th6Var.c();
                    if (tt3.o0(fc5VarC != null ? fc5VarC.a : null, str)) {
                        th6Var.u();
                    }
                }
                return dj9Var;
            case 1:
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z46 z46VarI = rr5.i(20.0f, 2);
                    ys ysVar = new ys(14.0f, true, new qi0((byte) 6));
                    boolean zI = b33Var.i(list) | b33Var.i(wp7Var) | b33Var.i(ny3Var);
                    Object objP = b33Var.P();
                    if (zI || objP == obj3) {
                        objP = new ox3(list, wp7Var, ny3Var, (byte) 27);
                        b33Var.k0(objP);
                    }
                    e32.c(null, null, z46VarI, ysVar, null, null, false, null, (h13) objP, b33Var, 24960, 491);
                } else {
                    b33Var.V();
                }
                return dj9Var;
            default:
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                b33 b33Var2 = (b33) lf1Var2;
                if (b33Var2.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var2, 0);
                    int iHashCode = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM = b33Var2.m();
                    ll5 ll5VarB = bi1.B(b33Var2, il5.b);
                    ff1.l.getClass();
                    b33Var2.e0();
                    if (b33Var2.T) {
                        b33Var2.l(p74.W0);
                    } else {
                        b33Var2.n0();
                    }
                    nl8.B(b33Var2, t.O0, ka1VarA);
                    nl8.B(b33Var2, t.N0, sb6VarM);
                    nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var2);
                    nl8.B(b33Var2, t.M0, ll5VarB);
                    b33Var2.b0(-289130647);
                    final List list2 = this.Y;
                    final int i3 = 0;
                    for (Object obj4 : list2) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            r55.l0();
                            throw null;
                        }
                        final oc9 oc9Var2 = (oc9) obj4;
                        final wp7 wp7Var2 = this.Z;
                        boolean zI2 = b33Var2.i(wp7Var2) | b33Var2.i(list2) | b33Var2.e(i3);
                        final ny3 ny3Var2 = this.h0;
                        boolean zI3 = zI2 | b33Var2.i(ny3Var2) | b33Var2.i(oc9Var2);
                        Object objP2 = b33Var2.P();
                        if (zI3 || objP2 == obj3) {
                            objP2 = new f13() { // from class: is7
                                @Override // defpackage.f13
                                public final Object a() {
                                    th6 th6Var2;
                                    wp7 wp7Var3 = wp7Var2;
                                    List list3 = list2;
                                    if (wp7Var3 == null || (th6Var2 = wp7Var3.b) == null) {
                                        ny3Var2.a.l(oc9Var2, list3);
                                    } else {
                                        th6.j(th6Var2, list3, i3, 4);
                                    }
                                    return dj9.a;
                                }
                            };
                            b33Var2.k0(objP2);
                        }
                        ps7.f(i4, oc9Var2, (f13) objP2, b33Var2, 0);
                        i3 = i4;
                    }
                    b33Var2.q(false);
                    b33Var2.q(true);
                } else {
                    b33Var2.V();
                }
                return dj9Var;
        }
    }

    public /* synthetic */ cs7(List list, wp7 wp7Var, ny3 ny3Var, byte b) {
        this.X = b;
        this.Y = list;
        this.Z = wp7Var;
        this.h0 = ny3Var;
    }
}
