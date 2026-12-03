package defpackage;

import ai.onnxruntime.R;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class oc8 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ oc8(float f, ca9 ca9Var, k99 k99Var, f13 f13Var) {
        this.X = (byte) 10;
        this.Y = ca9Var;
        this.Z = k99Var;
        this.h0 = f13Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        ek1 ek1Var = null;
        zh0 zh0Var = kf1.a;
        Object[] objArr = 0;
        byte b2 = 1;
        dj9 dj9Var = dj9.a;
        Object obj3 = this.h0;
        Object obj4 = this.Z;
        Object obj5 = this.Y;
        switch (b) {
            case 0:
                rn6 rn6Var = (rn6) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                rn6Var.getClass();
                rn6Var.a();
                rr5.Y((im1) obj5, null, null, new vd4(obj4, fFloatValue, obj3, (ek1) null, (byte) 4), 3);
                break;
            case 1:
                ((Integer) obj2).getClass();
                s55.k((qh8) obj5, (wp7) obj4, (String) obj3, (lf1) obj, o42.t0(65));
                break;
            case 2:
                ((Integer) obj2).getClass();
                m52.h((sh8) obj5, (f13) obj4, (ll5) obj3, (lf1) obj, o42.t0(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                hl8.e((wp7) obj5, (f13) obj4, (h13) obj3, (lf1) obj, o42.t0(441));
                break;
            case 4:
                ((Integer) obj2).getClass();
                hl8.b((String) obj5, (xb8) obj4, (f13) obj3, (lf1) obj, o42.t0(385));
                break;
            case 5:
                ((Integer) obj2).getClass();
                kn8.e((ll5) obj5, (String) obj4, (String) obj3, (lf1) obj, o42.t0(1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                eh9.i((fu8) obj5, (f13) obj4, (f13) obj3, (lf1) obj, o42.t0(9));
                break;
            case 7:
                ((Integer) obj2).getClass();
                eh9.E((h13) obj5, (f13) obj4, (f13) obj3, (lf1) obj, o42.t0(439));
                break;
            case 8:
                ((Integer) obj2).getClass();
                eh9.p((Integer) obj5, (f13) obj4, (f13) obj3, (lf1) obj, o42.t0(385));
                break;
            case 9:
                ((Integer) obj2).getClass();
                oz.K((s09) obj5, (Integer) obj4, (f13) obj3, (lf1) obj, o42.t0(9));
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                ca9 ca9Var = (ca9) obj5;
                k99 k99Var = (k99) obj4;
                f13 f13Var = (f13) obj3;
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    el7 el7VarA = cl7.a(rw.c, t.s0, b33Var, 0);
                    int iHashCode = Long.hashCode(b33Var.U);
                    sb6 sb6VarM = b33Var.m();
                    ll5 ll5VarO = il5.b;
                    ll5 ll5VarB = bi1.B(b33Var, ll5VarO);
                    ff1.l.getClass();
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(p74.W0);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, t.O0, el7VarA);
                    nl8.B(b33Var, t.N0, sb6VarM);
                    nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var);
                    nl8.B(b33Var, t.M0, ll5VarB);
                    ll5 ll5VarN = l68.n(ll5VarO, 96.0f, 80.0f);
                    boolean zI = b33Var.i(ca9Var);
                    Object objP = b33Var.P();
                    if (zI || objP == zh0Var) {
                        objP = new s99(ca9Var, (byte) 0);
                        b33Var.k0(objP);
                    }
                    aa9.l(sd0.U(ll5VarN, (h13) objP).c(ca9Var instanceof xe ? bi1.o(ll5VarO, ((xe) ca9Var).j0) : ll5VarO), aa9.q(ca9Var), ca9Var, 0, aa9.x(k99Var, b33Var), f13Var, b33Var, 196608);
                    aa9.e(l68.n(ll5VarO, 24.0f, 80.0f), b33Var, 0);
                    ll5 ll5VarN2 = l68.n(ll5VarO, 96.0f, 80.0f);
                    boolean zI2 = b33Var.i(ca9Var);
                    Object objP2 = b33Var.P();
                    if (zI2 || objP2 == zh0Var) {
                        objP2 = new s99(ca9Var, (byte) 1);
                        b33Var.k0(objP2);
                    }
                    ll5 ll5VarU = sd0.U(ll5VarN2, (h13) objP2);
                    boolean zI3 = b33Var.i(ca9Var);
                    Object objP3 = b33Var.P();
                    if (zI3 || objP3 == zh0Var) {
                        objP3 = new s99(ca9Var, (byte) 2);
                        b33Var.k0(objP3);
                    }
                    ll5 ll5VarJ = sg0.J(ll5VarU, (h13) objP3);
                    if (ca9Var instanceof xe) {
                        ll5VarO = bi1.o(ll5VarO, ((xe) ca9Var).k0);
                    }
                    aa9.l(ll5VarJ.c(ll5VarO), ca9Var.e(), ca9Var, 1, aa9.x(k99Var, b33Var), f13Var, b33Var, 196608);
                    b33Var.q(true);
                    break;
                }
            case DictionaryEntry.READING /* 11 */:
                ((Integer) obj2).getClass();
                c0a.b((bq) obj5, (String) obj4, (f13) obj3, (lf1) obj, o42.t0(393));
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                ((Integer) obj2).getClass();
                oz.T((f13) obj5, (f13) obj4, (f13) obj3, (lf1) obj, o42.t0(1));
                break;
            case 13:
                ((Integer) obj2).getClass();
                oz.O((wp7) obj5, (f13) obj4, (f13) obj3, (lf1) obj, o42.t0(9));
                break;
            case 14:
                p1a p1aVar = (p1a) obj5;
                if1 if1Var = (if1) obj4;
                ce1 ce1Var = (ce1) obj3;
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    b33Var2.V();
                    break;
                } else {
                    rg rgVar = p1aVar.X;
                    boolean zI4 = b33Var2.i(p1aVar);
                    Object objP4 = b33Var2.P();
                    if (zI4 || objP4 == zh0Var) {
                        objP4 = new o1a(p1aVar, ek1Var, objArr == true ? 1 : 0);
                        b33Var2.k0(objP4);
                    }
                    mj7.W(b33Var2, (v13) objP4, rgVar);
                    boolean zI5 = b33Var2.i(p1aVar);
                    Object objP5 = b33Var2.P();
                    if (zI5 || objP5 == zh0Var) {
                        objP5 = new o1a(p1aVar, ek1Var, b2);
                        b33Var2.k0(objP5);
                    }
                    mj7.W(b33Var2, (v13) objP5, rgVar);
                    if1Var.a(rgVar, ce1Var, b33Var2, 0);
                    break;
                }
            default:
                aj0 aj0Var = (aj0) obj5;
                bq bqVar = (bq) obj4;
                zq5 zq5Var = (zq5) obj3;
                lf1 lf1Var3 = (lf1) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                b33 b33Var3 = (b33) lf1Var3;
                if (!b33Var3.S(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    b33Var3.V();
                    break;
                } else {
                    du6 du6Var = i2a.a;
                    e86 e86Var = di3.a;
                    am7.m(aj0Var, du6Var, R.string.you_pause_listen, null, wl1.f(null, "history"), false, false, null, false, null, b33Var3, 0, 8168);
                    hl3 hl3VarF = wl1.f(null, "delete_history");
                    Object objP6 = b33Var3.P();
                    if (objP6 == zh0Var) {
                        objP6 = new gf9(zq5Var, (byte) 6);
                        b33Var3.k0(objP6);
                    }
                    am7.a(R.string.you_clear_listen, null, hl3VarF, false, null, null, (f13) objP6, b33Var3, 100663296, 250);
                    dt1.m(bqVar, b33Var3, 8);
                    break;
                }
        }
        return dj9Var;
    }

    public /* synthetic */ oc8(byte b, int i, Object obj, Object obj2, Object obj3) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
        this.h0 = obj3;
    }

    public /* synthetic */ oc8(Object obj, Object obj2, Object obj3, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
        this.h0 = obj3;
    }
}
