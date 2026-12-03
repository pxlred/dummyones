package defpackage;

import ai.onnxruntime.R;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class i implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ i(wp7 wp7Var, zq5 zq5Var) {
        this.X = (byte) 5;
        this.Y = wp7Var;
        this.Z = zq5Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        byte b2 = 15;
        zh0 zh0Var = kf1.a;
        ek1 ek1Var = null;
        byte b3 = 2;
        byte b4 = 1;
        dj9 dj9Var = dj9.a;
        Object obj3 = this.Y;
        Object obj4 = this.Z;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                ((j) obj4).a((wp7) obj3, (lf1) obj, o42.t0(9));
                break;
            case 1:
                ((Integer) obj2).getClass();
                ((j) obj4).a((wp7) obj3, (lf1) obj, o42.t0(9));
                break;
            case 2:
                ((Integer) obj2).getClass();
                ((j) obj4).a((wp7) obj3, (lf1) obj, o42.t0(9));
                break;
            case 3:
                ((Integer) obj2).getClass();
                ((j) obj4).a((wp7) obj3, (lf1) obj, o42.t0(9));
                break;
            case 4:
                ((Integer) obj2).getClass();
                ((j) obj4).a((wp7) obj3, (lf1) obj, o42.t0(9));
                break;
            case 5:
                wp7 wp7Var = (wp7) obj3;
                zq5 zq5Var = (zq5) obj4;
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    aj0 aj0Var = wp7Var.a.e;
                    du6 du6Var = l7.a;
                    e86 e86Var = di3.a;
                    am7.m(aj0Var, du6Var, R.string.account_auto_sync, null, wl1.f(null, "sync"), false, false, null, false, null, b33Var, 0, 8168);
                    hl3 hl3VarF = wl1.f(null, "logout");
                    Object objP = b33Var.P();
                    if (objP == zh0Var) {
                        objP = new p(zq5Var, (byte) 3);
                        b33Var.k0(objP);
                    }
                    am7.a(R.string.account_log_out, null, hl3VarF, false, null, null, (f13) objP, b33Var, 100663296, 250);
                    break;
                }
            case 6:
                ((Integer) obj2).getClass();
                r55.a((th6) obj4, (f13) obj3, (lf1) obj, o42.t0(9));
                break;
            case 7:
                gh ghVar = (gh) obj3;
                int iIntValue2 = ((Integer) obj).intValue();
                qw7 qw7Var = (qw7) obj2;
                if (!((rw7) obj4).b.c(qw7Var.f)) {
                    ghVar.h(iIntValue2, qw7Var);
                    ghVar.k0.b(dj9Var);
                    break;
                }
                break;
            case 8:
                ((Integer) obj2).getClass();
                bi1.b((ll5) obj4, (v13) obj3, (lf1) obj, o42.t0(1));
                break;
            case 9:
                ((Integer) obj2).getClass();
                eh9.J((pj8) obj4, (f13) obj3, (lf1) obj, o42.t0(7));
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                ((Integer) obj2).getClass();
                ((j) obj4).a((wp7) obj3, (lf1) obj, o42.t0(9));
                break;
            case DictionaryEntry.READING /* 11 */:
                ((Integer) obj2).getClass();
                ((j) obj4).a((wp7) obj3, (lf1) obj, o42.t0(9));
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                ((Integer) obj2).getClass();
                ((j) obj4).a((wp7) obj3, (lf1) obj, o42.t0(9));
                break;
            case 13:
                ad7 ad7Var = (ad7) obj4;
                xc7 xc7Var = (xc7) obj3;
                rj5 rj5Var = (rj5) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                if (rj5Var != ad7Var.X || fFloatValue - xc7Var.X >= 0.01f || fFloatValue >= 1.0f) {
                    xc7Var.X = fFloatValue;
                    ad7Var.X = rj5Var;
                    e86 e86Var2 = v10.a;
                    v10.e(new s10(rj5Var, fFloatValue));
                    break;
                }
                break;
            case 14:
                vq8 vq8Var = (vq8) obj;
                qi1 qi1Var = (qi1) obj2;
                break;
            case 15:
                ce1 ce1Var = (ce1) obj4;
                qe0 qe0Var = (qe0) obj3;
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    b33Var2.V();
                    break;
                } else {
                    ce1Var.d(qe0Var, b33Var2, 0);
                    break;
                }
            case 16:
                x46 x46Var = (x46) obj4;
                x13 x13Var = (x13) obj3;
                lf1 lf1Var3 = (lf1) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                b33 b33Var3 = (b33) lf1Var3;
                if (!b33Var3.S(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    b33Var3.V();
                    break;
                } else {
                    ll5 ll5VarE0 = rr5.e0(l68.a(il5.b, zg0.c, zg0.a()), x46Var);
                    el7 el7VarA = cl7.a(rw.g, t.t0, b33Var3, 54);
                    int iHashCode = Long.hashCode(b33Var3.U);
                    sb6 sb6VarM = b33Var3.m();
                    ll5 ll5VarB = bi1.B(b33Var3, ll5VarE0);
                    ff1.l.getClass();
                    b33Var3.e0();
                    if (b33Var3.T) {
                        b33Var3.l(p74.W0);
                    } else {
                        b33Var3.n0();
                    }
                    nl8.B(b33Var3, t.O0, el7VarA);
                    nl8.B(b33Var3, t.N0, sb6VarM);
                    nl8.B(b33Var3, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var3);
                    nl8.B(b33Var3, t.M0, ll5VarB);
                    x13Var.d(gl7.a, b33Var3, 6);
                    b33Var3.q(true);
                    break;
                }
            case 17:
                ((Integer) obj2).getClass();
                s55.r((c21) obj4, (ll5) obj3, (lf1) obj, o42.t0(49));
                break;
            case 18:
                yc7 yc7Var = (yc7) obj4;
                ad7 ad7Var2 = (ad7) obj3;
                rj5 rj5Var2 = (rj5) obj;
                float fFloatValue2 = ((Float) obj2).floatValue();
                int i = (int) (100.0f * fFloatValue2);
                if (i != yc7Var.X || rj5Var2 != ad7Var2.X) {
                    yc7Var.X = i;
                    ad7Var2.X = rj5Var2;
                    x51 x51Var = x51.a;
                    x51.i(new s51(rj5Var2, fFloatValue2));
                    break;
                }
                break;
            case 19:
                rn6 rn6Var = (rn6) obj;
                float fFloatValue3 = ((Float) obj2).floatValue();
                rn6Var.getClass();
                rn6Var.a();
                rr5.Y((im1) obj4, null, null, new da0((um) obj3, fFloatValue3, ek1Var, b4), 3);
                break;
            case 20:
                rg rgVar = (rg) obj4;
                ce1 ce1Var2 = (ce1) obj3;
                lf1 lf1Var4 = (lf1) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                b33 b33Var4 = (b33) lf1Var4;
                if (!b33Var4.S(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    b33Var4.V();
                    break;
                } else {
                    b33Var4.b0(1759209312);
                    jg1.a(rgVar, ce1Var2, b33Var4, 0);
                    b33Var4.q(false);
                    break;
                }
            case 21:
                ((Integer) obj2).getClass();
                jg1.a((p46) obj4, (ce1) obj3, (lf1) obj, o42.t0(1));
                break;
            case 22:
                aj0 aj0Var2 = (aj0) obj4;
                String str = (String) obj3;
                lf1 lf1Var5 = (lf1) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                b33 b33Var5 = (b33) lf1Var5;
                if (!b33Var5.S(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    b33Var5.V();
                    break;
                } else {
                    oj1.a(0, b33Var5);
                    du6 du6Var2 = ij1.a;
                    ArrayList arrayListB1 = i81.b1(r55.Y(""), z4a.b);
                    gc1 gc1Var = new gc1(str, b4);
                    e86 e86Var3 = di3.a;
                    am7.c(aj0Var2, du6Var2, R.string.explore_set_language, arrayListB1, gc1Var, wl1.f(null, "globe"), false, false, null, null, b33Var5, 0, 4032);
                    am7.c(aj0Var2, ij1.b, R.string.explore_set_country, i81.b1(r55.Y(""), z4a.c), new gc1(str, b3), wl1.f(null, "location"), false, false, null, null, b33Var5, 0, 4032);
                    break;
                }
            case 23:
                ((Integer) obj2).getClass();
                ((wj1) obj4).a((uj1) obj3, (lf1) obj, o42.t0(1));
                break;
            case 24:
                ((Integer) obj2).getClass();
                sd0.g((vo1) obj4, (f13) obj3, (lf1) obj, o42.t0(9));
                break;
            case 25:
                ((Integer) obj2).getClass();
                ((j) obj4).a((wp7) obj3, (lf1) obj, o42.t0(9));
                break;
            case 26:
                ((Integer) obj2).getClass();
                ((j) obj4).a((wp7) obj3, (lf1) obj, o42.t0(9));
                break;
            case 27:
                ((Integer) obj2).getClass();
                sg0.h((lo1) obj4, (f13) obj3, (lf1) obj, o42.t0(1));
                break;
            case 28:
                lo1 lo1Var = (lo1) obj4;
                String str2 = (String) obj3;
                lf1 lf1Var6 = (lf1) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                b33 b33Var6 = (b33) lf1Var6;
                if (!b33Var6.S(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    b33Var6.V();
                    break;
                } else {
                    z69.b(str2, null, lo1Var.b, 0L, null, 0L, null, 0L, 0, true, 0, 0, new b89(0L, hk8.h(11), null, aw2.Z, 0L, null, 0, hk8.h(15), null, 16646109), b33Var6, 0, 3072, 122874);
                    break;
                }
            default:
                w39 w39Var = (w39) obj4;
                h49 h49Var = (h49) obj3;
                lf1 lf1Var7 = (lf1) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                b33 b33Var7 = (b33) lf1Var7;
                if (!b33Var7.S(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    b33Var7.V();
                    break;
                } else {
                    boolean zG = b33Var7.g(w39Var);
                    Object objP2 = b33Var7.P();
                    if (zG || objP2 == zh0Var) {
                        objP2 = o98.b(new de(0, w39Var, w39.class, "data", "data()Landroidx/compose/foundation/text/contextmenu/data/TextContextMenuData;", 0, (byte) 9));
                        b33Var7.k0(objP2);
                    }
                    ey1.a(h49Var, (v39) ((pj8) objP2).getValue(), b33Var7, 0);
                    break;
                }
        }
        return dj9Var;
    }

    public /* synthetic */ i(Object obj, Object obj2, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = obj2;
    }

    public /* synthetic */ i(Object obj, Object obj2, int i, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = obj2;
    }
}
