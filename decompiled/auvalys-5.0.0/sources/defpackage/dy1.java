package defpackage;

import android.content.res.Resources;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dy1 implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ dy1(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) throws XmlPullParserException, Resources.NotFoundException, IOException {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj4 = this.Y;
        switch (b) {
            case 0:
                long j = ((p81) obj).a;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Number) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((b33) lf1Var).f(j) ? 4 : 2;
                }
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 19) != 18)) {
                    b33Var.V();
                    break;
                } else {
                    ey1.b(((c49) obj4).c, j, b33Var, (iIntValue << 3) & 112);
                    break;
                }
            case 1:
                lf1 lf1Var2 = ((r68) obj).a;
                ((Number) obj3).intValue();
                b33 b33Var2 = (b33) ((lf1) obj2);
                int iHashCode = Long.hashCode(b33Var2.U);
                ll5 ll5VarB = bi1.B(b33Var2, (ll5) obj4);
                b33 b33Var3 = (b33) lf1Var2;
                b33Var3.W(509942095, 0, null, null);
                ff1.l.getClass();
                nl8.B(b33Var3, t.M0, ll5VarB);
                nl8.B(b33Var3, t.P0, Integer.valueOf(iHashCode));
                b33Var3.q(false);
                break;
            case 2:
                oe0 oe0Var = (oe0) obj;
                lf1 lf1Var3 = (lf1) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                oe0Var.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((b33) lf1Var3).g(oe0Var) ? 4 : 2;
                }
                b33 b33Var4 = (b33) lf1Var3;
                if (!b33Var4.S(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    b33Var4.V();
                    break;
                } else {
                    gf8.r(oe0Var, ((mt4) obj4).d, false, false, false, 0.0f, b33Var4, iIntValue2 & 14, 62);
                    break;
                }
            case 3:
                lf1 lf1Var4 = (lf1) obj2;
                int iIntValue3 = ((Number) obj3).intValue();
                du4 du4Var = (du4) obj4;
                ((fl7) obj).getClass();
                b33 b33Var5 = (b33) lf1Var4;
                if (!b33Var5.S(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    b33Var5.V();
                    break;
                } else if (du4Var == null) {
                    b33Var5.b0(-1261194995);
                    b33Var5.q(false);
                    break;
                } else {
                    b33Var5.b0(-1261424674);
                    String str = du4Var.c;
                    if (rp8.e0(str) && (str = du4Var.b) == null) {
                        str = "";
                    }
                    String str2 = str;
                    String str3 = du4Var.d;
                    String str4 = du4Var.a;
                    vm9.a(str2, str3, 14.0f, null, rp8.e0(str4) ? null : str4, null, b33Var5, 384, 40);
                    d6.j(b33Var5, l68.o(il5.b, 5.0f));
                    b33Var5.q(false);
                    break;
                }
            case 4:
                oe0 oe0Var2 = (oe0) obj;
                lf1 lf1Var5 = (lf1) obj2;
                int iIntValue4 = ((Number) obj3).intValue();
                oe0Var2.getClass();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= ((b33) lf1Var5).g(oe0Var2) ? 4 : 2;
                }
                b33 b33Var6 = (b33) lf1Var5;
                if (!b33Var6.S(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                    b33Var6.V();
                    break;
                } else {
                    gf8.r(oe0Var2, ((o27) obj4).d, false, false, false, 0.0f, b33Var6, iIntValue4 & 14, 62);
                    break;
                }
            case 5:
                oe0 oe0Var3 = (oe0) obj;
                lf1 lf1Var6 = (lf1) obj2;
                int iIntValue5 = ((Number) obj3).intValue();
                oe0Var3.getClass();
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= ((b33) lf1Var6).g(oe0Var3) ? 4 : 2;
                }
                b33 b33Var7 = (b33) lf1Var6;
                if (!b33Var7.S(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                    b33Var7.V();
                    break;
                } else {
                    mt4 mt4Var = ((ms4) obj4).f;
                    gf8.r(oe0Var3, mt4Var != null ? mt4Var.d : null, false, false, false, 0.0f, b33Var7, iIntValue5 & 14, 62);
                    break;
                }
            case 6:
                oe0 oe0Var4 = (oe0) obj;
                lf1 lf1Var7 = (lf1) obj2;
                int iIntValue6 = ((Number) obj3).intValue();
                oe0Var4.getClass();
                if ((iIntValue6 & 6) == 0) {
                    iIntValue6 |= ((b33) lf1Var7).g(oe0Var4) ? 4 : 2;
                }
                b33 b33Var8 = (b33) lf1Var7;
                if (!b33Var8.S(iIntValue6 & 1, (iIntValue6 & 19) != 18)) {
                    b33Var8.V();
                    break;
                } else {
                    e99 e99VarJ0 = o42.j0(120, ((oc9) obj4).f);
                    gf8.r(oe0Var4, e99VarJ0 != null ? e99VarJ0.a : null, false, false, false, 0.0f, b33Var8, iIntValue6 & 14, 62);
                    break;
                }
            case 7:
                ll5 ll5Var = (ll5) obj;
                lf1 lf1Var8 = (lf1) obj2;
                int iIntValue7 = ((Number) obj3).intValue();
                od odVar = (od) obj4;
                ll5Var.getClass();
                if ((iIntValue7 & 6) == 0) {
                    iIntValue7 |= ((b33) lf1Var8).g(ll5Var) ? 4 : 2;
                }
                b33 b33Var9 = (b33) lf1Var8;
                if (!b33Var9.S(iIntValue7 & 1, (iIntValue7 & 19) != 18)) {
                    b33Var9.V();
                    break;
                } else {
                    o42.g(odVar.c, ll5Var, hk7.b(10.0f), odVar.a, false, b33Var9, (iIntValue7 << 3) & 112, 16);
                    break;
                }
            default:
                oe0 oe0Var5 = (oe0) obj;
                lf1 lf1Var9 = (lf1) obj2;
                int iIntValue8 = ((Number) obj3).intValue();
                oe0Var5.getClass();
                if ((iIntValue8 & 6) == 0) {
                    iIntValue8 |= ((b33) lf1Var9).g(oe0Var5) ? 4 : 2;
                }
                b33 b33Var10 = (b33) lf1Var9;
                if (!b33Var10.S(iIntValue8 & 1, (iIntValue8 & 19) != 18)) {
                    b33Var10.V();
                    break;
                } else {
                    gf8.D(((e67) obj4).d, oe0Var5.b(), 8.0f, null, b33Var10, 384, 8);
                    break;
                }
        }
        return dj9Var;
    }
}
