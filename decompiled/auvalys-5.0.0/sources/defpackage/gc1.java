package defpackage;

import ai.onnxruntime.R;
import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class gc1 implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ String Y;

    public /* synthetic */ gc1(String str, byte b) {
        this.X = b;
        this.Y = str;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.X;
        il5 il5Var = il5.b;
        dj9 dj9Var = dj9.a;
        String strB = this.Y;
        switch (b) {
            case 0:
                oe0 oe0Var = (oe0) obj;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                oe0Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((b33) lf1Var).g(oe0Var) ? 4 : 2;
                }
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(iIntValue & 1, (iIntValue & 19) != 18)) {
                    gf8.D(this.Y, oe0Var.b(), 8.0f, null, b33Var, 384, 8);
                } else {
                    b33Var.V();
                }
                return dj9Var;
            case 1:
                String str = (String) obj;
                ((Integer) obj3).getClass();
                str.getClass();
                b33 b33Var2 = (b33) ((lf1) obj2);
                b33Var2.b0(-2036892139);
                if (str.length() != 0) {
                    strB = z4a.b(str);
                }
                b33Var2.q(false);
                return strB;
            case 2:
                String str2 = (String) obj;
                ((Integer) obj3).getClass();
                str2.getClass();
                b33 b33Var3 = (b33) ((lf1) obj2);
                b33Var3.b0(937668940);
                if (str2.length() != 0) {
                    strB = z4a.a(str2);
                }
                b33Var3.q(false);
                return strB;
            case 3:
                String str3 = (String) obj;
                ((Integer) obj3).getClass();
                str3.getClass();
                b33 b33Var4 = (b33) ((lf1) obj2);
                b33Var4.b0(1892536367);
                if (!rp8.e0(str3)) {
                    strB = z4a.b(str3);
                }
                b33Var4.q(false);
                return strB;
            case 4:
                fl7 fl7Var = (fl7) obj;
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                fl7Var.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((b33) lf1Var2).g(fl7Var) ? 4 : 2;
                }
                b33 b33Var5 = (b33) lf1Var2;
                if (b33Var5.S(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    o42.u(fl7Var, strB, b33Var5, iIntValue2 & 14);
                } else {
                    b33Var5.V();
                }
                return dj9Var;
            case 5:
                fl7 fl7Var2 = (fl7) obj;
                lf1 lf1Var3 = (lf1) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                fl7Var2.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= ((b33) lf1Var3).g(fl7Var2) ? 4 : 2;
                }
                b33 b33Var6 = (b33) lf1Var3;
                if (b33Var6.S(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    o42.u(fl7Var2, strB, b33Var6, iIntValue3 & 14);
                } else {
                    b33Var6.V();
                }
                return dj9Var;
            case 6:
                lf1 lf1Var4 = (lf1) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var7 = (b33) lf1Var4;
                if (b33Var7.S(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    r55.j(un9.i(strB.equals("SE") ? R.string.podcasts_no_saved : R.string.podcasts_no_new, b33Var7), null, b33Var7, 0);
                } else {
                    b33Var7.V();
                }
                return dj9Var;
            case 7:
                lf1 lf1Var5 = (lf1) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var8 = (b33) lf1Var5;
                if (b33Var8.S(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    z69.b(this.Y, rr5.h0(il5Var, 16.0f, 0.0f, 2), ((k76) b33Var8.k(i89.a)).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var8.k(i89.b)).a, b33Var8, 48, 0, 131064);
                } else {
                    b33Var8.V();
                }
                return dj9Var;
            case 8:
                String str4 = (String) obj;
                String str5 = (String) obj2;
                Integer num = (Integer) obj3;
                num.intValue();
                str4.getClass();
                str5.getClass();
                return String.format(strB, Arrays.copyOf(new Object[]{str4, str5, num}, 3));
            case 9:
                String str6 = (String) obj;
                String str7 = (String) obj2;
                Integer num2 = (Integer) obj3;
                num2.intValue();
                str6.getClass();
                str7.getClass();
                return String.format(strB, Arrays.copyOf(new Object[]{str6, str7, num2}, 3));
            default:
                lf1 lf1Var6 = (lf1) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var9 = (b33) lf1Var6;
                if (b33Var9.S(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    ll5 ll5VarN = st3.N(l68.j(l68.f(il5Var, 1.0f), 0.0f, 220.0f, 1), st3.E(b33Var9), false, 14);
                    ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var9, 0);
                    int iHashCode = Long.hashCode(b33Var9.U);
                    sb6 sb6VarM = b33Var9.m();
                    ll5 ll5VarB = bi1.B(b33Var9, ll5VarN);
                    ff1.l.getClass();
                    b33Var9.e0();
                    if (b33Var9.T) {
                        b33Var9.l(p74.W0);
                    } else {
                        b33Var9.n0();
                    }
                    nl8.B(b33Var9, t.O0, ka1VarA);
                    nl8.B(b33Var9, t.N0, sb6VarM);
                    nl8.B(b33Var9, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var9);
                    nl8.B(b33Var9, t.M0, ll5VarB);
                    z69.b(this.Y, l68.f(il5Var, 1.0f), ((k76) b33Var9.k(i89.a)).f, 0L, null, 0L, new k39(5), 0L, 0, false, 0, 0, ((dh9) b33Var9.k(i89.b)).e, b33Var9, 48, 0, 130040);
                    b33Var9.q(true);
                } else {
                    b33Var9.V();
                }
                return dj9Var;
        }
    }
}
