package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ke3 implements v13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ wp7 Y;
    public final /* synthetic */ List Z;

    public /* synthetic */ ke3(wp7 wp7Var, List list) {
        this.Y = wp7Var;
        this.Z = list;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        List list = this.Z;
        wp7 wp7Var = this.Y;
        lf1 lf1Var = (lf1) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.getClass();
                a52.j(list, wp7Var, lf1Var, o42.t0(65));
                break;
            default:
                int iIntValue = num.intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    y06.d(wp7Var, b33Var, 8);
                    if (list == null || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (((xz7) it.next()).a.equals("pc_sync")) {
                                b33Var.b0(1432860197);
                                il5 il5Var = il5.b;
                                ll5 ll5VarH0 = rr5.h0(il5Var, 16.0f, 0.0f, 2);
                                ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
                                int iHashCode = Long.hashCode(b33Var.U);
                                sb6 sb6VarM = b33Var.m();
                                ll5 ll5VarB = bi1.B(b33Var, ll5VarH0);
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
                                d6.j(b33Var, l68.h(il5Var, 16.0f));
                                am7.g(null, rw.Y(1458442224, new wv4(wp7Var, (byte) 14), b33Var), b33Var, 48);
                                b33Var.q(true);
                                b33Var.q(false);
                                break;
                            }
                        }
                        b33Var.b0(1433224416);
                        b33Var.q(false);
                        break;
                    } else {
                        b33Var.b0(1433224416);
                        b33Var.q(false);
                    }
                }
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ ke3(List list, wp7 wp7Var, int i) {
        this.Z = list;
        this.Y = wp7Var;
    }
}
