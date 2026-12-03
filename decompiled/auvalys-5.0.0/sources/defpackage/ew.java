package defpackage;

import ai.onnxruntime.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ew implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ List Y;

    public /* synthetic */ ew(List list, byte b) {
        this.X = b;
        this.Y = list;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.X;
        do3 do3Var = p74.W0;
        il5 il5Var = il5.b;
        dj9 dj9Var = dj9.a;
        List<g76> list = this.Y;
        switch (b) {
            case 0:
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((s84) obj).getClass();
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                    ll5 ll5VarG0 = rr5.g0(l68.f(il5Var, 1.0f), 16.0f, 8.0f);
                    b85 b85VarC = de0.c(t.o0, false);
                    int iHashCode = Long.hashCode(b33Var.U);
                    sb6 sb6VarM = b33Var.m();
                    ll5 ll5VarB = bi1.B(b33Var, ll5VarG0);
                    ff1.l.getClass();
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(do3Var);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, t.O0, b85VarC);
                    nl8.B(b33Var, t.N0, sb6VarM);
                    nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var);
                    nl8.B(b33Var, t.M0, ll5VarB);
                    z69.b(un9.h(R.plurals.pages_albums, list.size(), new Object[]{Integer.valueOf(list.size())}, b33Var), null, ((k76) b33Var.k(i89.a)).f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(i89.b)).i, b33Var, 0, 0, 131066);
                    b33Var.q(true);
                } else {
                    b33Var.V();
                }
                return dj9Var;
            case 1:
                a21 a21Var = (a21) obj;
                ((Integer) obj3).getClass();
                a21Var.getClass();
                b33 b33Var2 = (b33) ((lf1) obj2);
                b33Var2.b0(-1644280806);
                for (g76 g76Var : list) {
                    if (g76Var.X == a21Var) {
                        String strI = un9.i(((Number) g76Var.Y).intValue(), b33Var2);
                        b33Var2.q(false);
                        return strI;
                    }
                }
                w57.n("Collection contains no element matching the predicate.");
                return null;
            case 2:
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var3 = (b33) lf1Var2;
                if (b33Var3.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    r55.j(un9.i(list != null ? R.string.pages_no_match : R.string.pages_empty_list, b33Var3), null, b33Var3, 0);
                } else {
                    b33Var3.V();
                }
                return dj9Var;
            case 3:
                o94 o94Var = (o94) obj;
                lf1 lf1Var3 = (lf1) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                o94Var.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= ((b33) lf1Var3).g(o94Var) ? 4 : 2;
                }
                b33 b33Var4 = (b33) lf1Var3;
                if (b33Var4.S(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    eh9.o(list, eh9.P(100, 48, b33Var4, o94.a(o94Var, il5Var)), b33Var4, 0);
                } else {
                    b33Var4.V();
                }
                return dj9Var;
            case 4:
                int iIntValue4 = ((Integer) obj).intValue();
                ((Integer) obj3).getClass();
                b33 b33Var5 = (b33) ((lf1) obj2);
                b33Var5.b0(-284149992);
                String str = (String) list.get(iIntValue4);
                b33Var5.q(false);
                return str;
            case 5:
                ll5 ll5Var = (ll5) obj;
                lf1 lf1Var4 = (lf1) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ll5Var.getClass();
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= ((b33) lf1Var4).g(ll5Var) ? 4 : 2;
                }
                b33 b33Var6 = (b33) lf1Var4;
                if (b33Var6.S(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                    b85 b85VarC2 = de0.c(t.j0, false);
                    int iHashCode2 = Long.hashCode(b33Var6.U);
                    sb6 sb6VarM2 = b33Var6.m();
                    ll5 ll5VarB2 = bi1.B(b33Var6, ll5Var);
                    ff1.l.getClass();
                    b33Var6.e0();
                    if (b33Var6.T) {
                        b33Var6.l(do3Var);
                    } else {
                        b33Var6.n0();
                    }
                    nl8.B(b33Var6, t.O0, b85VarC2);
                    nl8.B(b33Var6, t.N0, sb6VarM2);
                    nl8.B(b33Var6, t.P0, Integer.valueOf(iHashCode2));
                    nl8.y(b33Var6);
                    nl8.B(b33Var6, t.M0, ll5VarB2);
                    ArrayList arrayList = new ArrayList(j81.r0(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(o42.q0(new e99((String) it.next(), 544, 544), 544));
                    }
                    y76.h(arrayList, b33Var6, 6);
                    b33Var6.q(true);
                } else {
                    b33Var6.V();
                }
                return dj9Var;
            case 6:
                int iIntValue6 = ((Integer) obj).intValue();
                ((Integer) obj3).getClass();
                b33 b33Var7 = (b33) ((lf1) obj2);
                b33Var7.b0(710077279);
                String str2 = (String) list.get(iIntValue6);
                b33Var7.q(false);
                return str2;
            default:
                lf1 lf1Var5 = (lf1) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var8 = (b33) lf1Var5;
                if (b33Var8.S(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    z69.b(un9.j(R.string.spotify_only_first, new Object[]{Integer.valueOf(list.size())}, b33Var8), rr5.g0(il5Var, 16.0f, 12.0f), ((k76) b33Var8.k(i89.a)).g, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var8.k(i89.b)).e, b33Var8, 48, 0, 131064);
                } else {
                    b33Var8.V();
                }
                return dj9Var;
        }
    }
}
