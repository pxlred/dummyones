package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class bc3 implements y13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ ce3 Y;
    public final /* synthetic */ float Z;
    public final /* synthetic */ List h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;

    public /* synthetic */ bc3(ce3 ce3Var, float f, List list, p08 p08Var, h13 h13Var) {
        this.Y = ce3Var;
        this.Z = f;
        this.h0 = list;
        this.i0 = p08Var;
        this.j0 = h13Var;
    }

    @Override // defpackage.y13
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        do3 do3Var = p74.W0;
        il5 il5Var = il5.b;
        Object obj5 = this.j0;
        Object obj6 = this.i0;
        List list = this.h0;
        ce3 ce3Var = this.Y;
        switch (b) {
            case 0:
                ne1 ne1Var = t.M0;
                ne1 ne1Var2 = t.P0;
                ne1 ne1Var3 = t.N0;
                ne1 ne1Var4 = t.O0;
                wp7 wp7Var = (wp7) obj6;
                ny3 ny3Var = (ny3) obj5;
                int iIntValue = ((Integer) obj2).intValue();
                lf1 lf1Var = (lf1) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                ((o66) obj).getClass();
                if ((iIntValue2 & 48) == 0) {
                    iIntValue2 |= ((b33) lf1Var).e(iIntValue) ? 32 : 16;
                }
                int i = iIntValue2;
                boolean z = (i & 145) != 144;
                int i2 = i & 1;
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(i2, z)) {
                    ka1 ka1VarA = ia1.a(new ys(14.0f, true, new qi0((byte) 6)), t.v0, b33Var, 6);
                    int iHashCode = Long.hashCode(b33Var.U);
                    sb6 sb6VarM = b33Var.m();
                    ll5 ll5VarB = bi1.B(b33Var, il5Var);
                    ff1.l.getClass();
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(do3Var);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, ne1Var4, ka1VarA);
                    nl8.B(b33Var, ne1Var3, sb6VarM);
                    nl8.B(b33Var, ne1Var2, Integer.valueOf(iHashCode));
                    nl8.y(b33Var);
                    nl8.B(b33Var, ne1Var, ll5VarB);
                    b33Var.b0(-1426202728);
                    ArrayList arrayListC0 = i81.C0((Iterable) list.get(iIntValue), ce3Var.i);
                    int size = arrayListC0.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj7 = arrayListC0.get(i3);
                        i3++;
                        List list2 = (List) obj7;
                        el7 el7VarA = cl7.a(new ys(12.0f, true, new qi0((byte) 6)), t.s0, b33Var, 6);
                        int iHashCode2 = Long.hashCode(b33Var.U);
                        sb6 sb6VarM2 = b33Var.m();
                        ll5 ll5VarB2 = bi1.B(b33Var, il5Var);
                        ff1.l.getClass();
                        b33Var.e0();
                        ArrayList arrayList = arrayListC0;
                        if (b33Var.T) {
                            b33Var.l(do3Var);
                        } else {
                            b33Var.n0();
                        }
                        nl8.B(b33Var, ne1Var4, el7VarA);
                        nl8.B(b33Var, ne1Var3, sb6VarM2);
                        nl8.B(b33Var, ne1Var2, Integer.valueOf(iHashCode2));
                        nl8.y(b33Var);
                        nl8.B(b33Var, ne1Var, ll5VarB2);
                        b33Var.b0(-1327437229);
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            s38.u((c22) it.next(), this.Z, wp7Var, ny3Var, b33Var, 512);
                        }
                        b33 b33Var2 = b33Var;
                        b33Var2.q(false);
                        b33Var2.q(true);
                        arrayListC0 = arrayList;
                        b33Var = b33Var2;
                    }
                    b33 b33Var3 = b33Var;
                    b33Var3.q(false);
                    b33Var3.q(true);
                    break;
                } else {
                    b33Var.V();
                    break;
                }
            default:
                p08 p08Var = (p08) obj6;
                h13 h13Var = (h13) obj5;
                int iIntValue3 = ((Integer) obj2).intValue();
                lf1 lf1Var2 = (lf1) obj3;
                int iIntValue4 = ((Integer) obj4).intValue();
                ((o94) obj).getClass();
                if ((iIntValue4 & 48) == 0) {
                    iIntValue4 |= ((b33) lf1Var2).e(iIntValue3) ? 32 : 16;
                }
                int i4 = iIntValue4;
                b33 b33Var4 = (b33) lf1Var2;
                if (b33Var4.S(i4 & 1, (i4 & 145) != 144)) {
                    ll5 ll5VarH = l68.h(l68.o(il5Var, ce3Var.h + 0.0f), this.Z);
                    ka1 ka1VarA2 = ia1.a(new ys(10.0f, true, new qi0((byte) 6)), t.v0, b33Var4, 6);
                    int iHashCode3 = Long.hashCode(b33Var4.U);
                    sb6 sb6VarM3 = b33Var4.m();
                    ll5 ll5VarB3 = bi1.B(b33Var4, ll5VarH);
                    ff1.l.getClass();
                    b33Var4.e0();
                    if (b33Var4.T) {
                        b33Var4.l(do3Var);
                    } else {
                        b33Var4.n0();
                    }
                    nl8.B(b33Var4, t.O0, ka1VarA2);
                    nl8.B(b33Var4, t.N0, sb6VarM3);
                    nl8.B(b33Var4, t.P0, Integer.valueOf(iHashCode3));
                    nl8.y(b33Var4);
                    nl8.B(b33Var4, t.M0, ll5VarB3);
                    b33Var4.b0(-1253339656);
                    for (ul5 ul5Var : (List) list.get(iIntValue3)) {
                        String str = ul5Var.a;
                        boolean zI = b33Var4.i(ul5Var) | b33Var4.g(h13Var);
                        Object objP = b33Var4.P();
                        if (zI || objP == kf1.a) {
                            objP = new by1(ul5Var, h13Var, (byte) 18);
                            b33Var4.k0(objP);
                        }
                        s38.L(str, p08Var, (f13) objP, b33Var4, 0);
                    }
                    b33Var4.q(false);
                    b33Var4.q(true);
                    break;
                } else {
                    b33Var4.V();
                    break;
                }
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ bc3(List list, ce3 ce3Var, float f, wp7 wp7Var, ny3 ny3Var) {
        this.h0 = list;
        this.Y = ce3Var;
        this.Z = f;
        this.i0 = wp7Var;
        this.j0 = ny3Var;
    }
}
