package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.net.Uri;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class nq implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;

    public /* synthetic */ nq(wp7 wp7Var, tr7 tr7Var, bq bqVar, ny3 ny3Var, pj8 pj8Var) {
        this.X = (byte) 18;
        this.Y = wp7Var;
        this.h0 = tr7Var;
        this.Z = bqVar;
        this.i0 = ny3Var;
        this.j0 = pj8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:201:0x0703  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0253 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x029a  */
    @Override // defpackage.v13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(Object obj, Object obj2) {
        wc5 wc5Var;
        Uri uri;
        String str;
        String str2;
        String str3;
        hl3 hl3Var;
        oc9 oc9VarE;
        HashMap map;
        String strK;
        byte b = 10;
        byte b2 = 8;
        switch (this.X) {
            case 0:
                th6 th6Var = (th6) this.Y;
                bq bqVar = (bq) this.Z;
                ej6 ej6Var = (ej6) this.h0;
                j38 j38Var = (j38) this.i0;
                zt5 zt5Var = (zt5) this.j0;
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    boolean zI = b33Var.i(zt5Var);
                    Object objP = b33Var.P();
                    if (zI || objP == kf1.a) {
                        objP = new jq(zt5Var, (byte) 1);
                        b33Var.k0(objP);
                    }
                    sg0.z(th6Var, bqVar, ej6Var, j38Var, (h13) objP, b33Var, 456);
                } else {
                    b33Var.V();
                }
                return dj9.a;
            case 1:
                ((Integer) obj2).getClass();
                y06.g((q7) this.Y, (String) this.Z, (String) this.h0, (String) this.i0, (f13) this.j0, (lf1) obj, o42.t0(1));
                return dj9.a;
            case 2:
                pj8 pj8Var = (pj8) this.Z;
                u15 u15Var = (u15) this.h0;
                fc5 fc5Var = (fc5) this.i0;
                th6 th6Var2 = (th6) this.Y;
                ai6 ai6Var = (ai6) this.j0;
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                b33 b33Var2 = (b33) lf1Var2;
                if (b33Var2.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    il5 il5Var = il5.b;
                    ll5 ll5VarF = l68.f(il5Var, 1.0f);
                    WeakHashMap weakHashMap = f0a.v;
                    ll5 ll5VarR0 = sg0.r0(ll5VarF, new si4(lp8.c(b33Var2).e, 15));
                    ll5VarR0.getClass();
                    pj8Var.getClass();
                    ll5 ll5VarO = y76.O(ll5VarR0, new zv4(pj8Var, (byte) 1));
                    boolean zG = b33Var2.g(u15Var);
                    Object objP2 = b33Var2.P();
                    if (zG || objP2 == kf1.a) {
                        objP2 = new oz2(u15Var, (byte) 8);
                        b33Var2.k0(objP2);
                    }
                    ll5 ll5VarC = yd5.C(ll5VarO, (h13) objP2);
                    b85 b85VarC = de0.c(t.j0, false);
                    int iHashCode = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM = b33Var2.m();
                    ll5 ll5VarB = bi1.B(b33Var2, ll5VarC);
                    ff1.l.getClass();
                    do3 do3Var = p74.W0;
                    b33Var2.e0();
                    if (b33Var2.T) {
                        b33Var2.l(do3Var);
                    } else {
                        b33Var2.n0();
                    }
                    ne1 ne1Var = t.O0;
                    nl8.B(b33Var2, ne1Var, b85VarC);
                    ne1 ne1Var2 = t.N0;
                    nl8.B(b33Var2, ne1Var2, sb6VarM);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    ne1 ne1Var3 = t.P0;
                    nl8.B(b33Var2, ne1Var3, numValueOf);
                    nl8.y(b33Var2);
                    ne1 ne1Var4 = t.M0;
                    nl8.B(b33Var2, ne1Var4, ll5VarB);
                    float fH = u15Var.o.h();
                    if (fH > 0.0f) {
                        b33Var2.b0(685169803);
                        tt3.a0((fc5Var == null || (wc5Var = fc5Var.d) == null || (uri = wc5Var.n) == null) ? null : uri.toString(), fH, b33Var2, 0);
                    } else {
                        b33Var2.b0(-234511081);
                    }
                    b33Var2.q(false);
                    ll5 ll5VarF2 = l68.f(il5Var, 1.0f);
                    ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var2, 0);
                    int iHashCode2 = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM2 = b33Var2.m();
                    ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarF2);
                    b33Var2.e0();
                    if (b33Var2.T) {
                        b33Var2.l(do3Var);
                    } else {
                        b33Var2.n0();
                    }
                    nl8.B(b33Var2, ne1Var, ka1VarA);
                    nl8.B(b33Var2, ne1Var2, sb6VarM2);
                    fo0.t(iHashCode2, b33Var2, ne1Var3, b33Var2);
                    nl8.B(b33Var2, ne1Var4, ll5VarB2);
                    d6.j(b33Var2, dt1.t0(lp8.c(b33Var2).f));
                    tt3.v(th6Var2, ai6Var.a, true, b33Var2, 392);
                    b33Var2.q(true);
                    b33Var2.q(true);
                } else {
                    b33Var2.V();
                }
                return dj9.a;
            case 3:
                ((Integer) obj2).getClass();
                tt3.t((th6) this.Y, (bq) this.Z, (ej6) this.h0, (h13) this.i0, (f13) this.j0, (lf1) obj, o42.t0(73));
                return dj9.a;
            case 4:
                ((Integer) obj2).getClass();
                o42.s((String) this.Y, (h13) this.Z, (String) this.h0, (f13) this.i0, (ll5) this.j0, (lf1) obj, o42.t0(1));
                return dj9.a;
            case 5:
                fh4 fh4Var = (fh4) this.Y;
                aj0 aj0Var = (aj0) this.Z;
                pj8 pj8Var2 = (pj8) this.h0;
                pj8 pj8Var3 = (pj8) this.i0;
                pj8 pj8Var4 = (pj8) this.j0;
                lf1 lf1Var3 = (lf1) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                zh0 zh0Var = kf1.a;
                b33 b33Var3 = (b33) lf1Var3;
                if (b33Var3.S(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    zd zdVar = (zd) pj8Var4.getValue();
                    dg2 dg2Var = zd.Z;
                    oe1 oe1Var = new oe1((byte) 28);
                    boolean zBooleanValue = ((Boolean) pj8Var2.getValue()).booleanValue();
                    boolean zI2 = b33Var3.i(aj0Var);
                    Object objP3 = b33Var3.P();
                    if (zI2 || objP3 == zh0Var) {
                        objP3 = new fw(aj0Var, (byte) 27);
                        b33Var3.k0(objP3);
                    }
                    h13 h13Var = (h13) objP3;
                    boolean zI3 = b33Var3.i(aj0Var) | b33Var3.g(pj8Var2);
                    Object objP4 = b33Var3.P();
                    if (zI3 || objP4 == zh0Var) {
                        objP4 = new gw(aj0Var, pj8Var2, (byte) 9);
                        b33Var3.k0(objP4);
                    }
                    f13 f13Var = (f13) objP4;
                    Boolean bool = (Boolean) pj8Var3.getValue();
                    bool.booleanValue();
                    boolean zI4 = b33Var3.i(aj0Var) | b33Var3.g(pj8Var3);
                    Object objP5 = b33Var3.P();
                    if (zI4 || objP5 == zh0Var) {
                        objP5 = new gw(aj0Var, pj8Var3, b);
                        b33Var3.k0(objP5);
                    }
                    oz.H(fh4Var, null, zdVar, dg2Var, oe1Var, zBooleanValue, h13Var, f13Var, bool, (f13) objP5, b33Var3, 56, 0);
                } else {
                    b33Var3.V();
                }
                return dj9.a;
            case 6:
                ((Integer) obj2).getClass();
                ym4.n((ix0) this.Y, (fx0) this.Z, (mx0) this.h0, (xk7) this.i0, (v13) this.j0, (lf1) obj, o42.t0(28033));
                return dj9.a;
            case 7:
                ((Integer) obj2).getClass();
                uq4.d((bq) this.Z, (th6) this.Y, (fk6) this.h0, (f13) this.i0, (f13) this.j0, (lf1) obj, o42.t0(73));
                return dj9.a;
            case 8:
                String str4 = (String) this.Y;
                zq5 zq5Var = (zq5) this.Z;
                zq5 zq5Var2 = (zq5) this.h0;
                String str5 = (String) this.i0;
                Context context = (Context) this.j0;
                lf1 lf1Var4 = (lf1) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                b33 b33Var4 = (b33) lf1Var4;
                if (b33Var4.S(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    String strI = un9.i(R.string.menus_d_description, b33Var4);
                    wb8 wb8Var = (wb8) zq5Var.getValue();
                    if (wb8Var == null || (str2 = wb8Var.g) == null) {
                        str = ((Boolean) zq5Var2.getValue()).booleanValue() ? null : str4;
                        w02.i(str5, context, null, strI, str, b33Var4, 6);
                    } else {
                        if (rp8.e0(str2)) {
                            str2 = null;
                        }
                        if (str2 != null) {
                            str = str2;
                        }
                        w02.i(str5, context, null, strI, str, b33Var4, 6);
                    }
                } else {
                    b33Var4.V();
                }
                return dj9.a;
            case 9:
                ((Integer) obj2).getClass();
                d6.e((wp7) this.Y, (fk6) this.Z, (ArrayList) this.h0, (f13) this.i0, (f13) this.j0, (lf1) obj, o42.t0(3081));
                return dj9.a;
            case DictionaryEntry.BASE_FORM /* 10 */:
                ((Integer) obj2).getClass();
                d6.d((wp7) this.Y, (e56) this.Z, (String) this.h0, (ArrayList) this.i0, (f13) this.j0, (lf1) obj, o42.t0(24633));
                return dj9.a;
            case DictionaryEntry.READING /* 11 */:
                ll5 ll5Var = (ll5) this.Y;
                zq5 zq5Var3 = (zq5) this.Z;
                ce1 ce1Var = (ce1) this.h0;
                qa0 qa0Var = (qa0) this.i0;
                f13 f13Var2 = (f13) this.j0;
                lf1 lf1Var5 = (lf1) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                b33 b33Var5 = (b33) lf1Var5;
                if (b33Var5.S(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    Object objP6 = b33Var5.P();
                    if (objP6 == kf1.a) {
                        objP6 = new mq4(zq5Var3, (byte) 20);
                        b33Var5.k0(objP6);
                    }
                    ll5 ll5VarF0 = dt1.f0(ll5Var, (h13) objP6);
                    b85 b85VarC2 = de0.c(t.j0, true);
                    int iHashCode3 = Long.hashCode(b33Var5.U);
                    sb6 sb6VarM3 = b33Var5.m();
                    ll5 ll5VarB3 = bi1.B(b33Var5, ll5VarF0);
                    ff1.l.getClass();
                    do3 do3Var2 = p74.W0;
                    b33Var5.e0();
                    if (b33Var5.T) {
                        b33Var5.l(do3Var2);
                    } else {
                        b33Var5.n0();
                    }
                    nl8.B(b33Var5, t.O0, b85VarC2);
                    nl8.B(b33Var5, t.N0, sb6VarM3);
                    nl8.B(b33Var5, t.P0, Integer.valueOf(iHashCode3));
                    nl8.y(b33Var5);
                    nl8.B(b33Var5, t.M0, ll5VarB3);
                    ce1Var.l(b33Var5, 0);
                    qa0Var.b(f13Var2, b33Var5, 6);
                    b33Var5.q(true);
                } else {
                    b33Var5.V();
                }
                return dj9.a;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                th6 th6Var3 = (th6) this.Y;
                bq bqVar2 = (bq) this.Z;
                s27 s27Var = (s27) this.h0;
                h13 h13Var2 = (h13) this.i0;
                zq5 zq5Var4 = (zq5) this.j0;
                lf1 lf1Var6 = (lf1) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                b33 b33Var6 = (b33) lf1Var6;
                if (b33Var6.S(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    Object objP7 = b33Var6.P();
                    if (objP7 == kf1.a) {
                        objP7 = new f37(zq5Var4, (byte) 2);
                        b33Var6.k0(objP7);
                    }
                    o47.i(th6Var3, bqVar2, s27Var, (f13) objP7, h13Var2, b33Var6, 3144);
                } else {
                    b33Var6.V();
                }
                return dj9.a;
            case 13:
                ((Integer) obj2).getClass();
                o47.i((th6) this.Y, (bq) this.Z, (s27) this.h0, (f13) this.i0, (h13) this.j0, (lf1) obj, o42.t0(3145));
                return dj9.a;
            case 14:
                ((Integer) obj2).getClass();
                o47.o((th6) this.Y, (bq) this.Z, (List) this.h0, (Set) this.i0, (h13) this.j0, (lf1) obj, o42.t0(73));
                return dj9.a;
            case 15:
                j67 j67Var = (j67) this.Y;
                zq5 zq5Var5 = (zq5) this.Z;
                Object obj3 = (wp7) this.h0;
                Object obj4 = (ArrayList) this.i0;
                k76 k76Var = (k76) this.j0;
                lf1 lf1Var7 = (lf1) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                Object obj5 = kf1.a;
                b33 b33Var7 = (b33) lf1Var7;
                if (b33Var7.S(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    b33Var7.b0(-899062470);
                    int i = 0;
                    for (Object obj6 : i81.m1(j67Var.a, ((Boolean) zq5Var5.getValue()).booleanValue() ? 25 : 10)) {
                        int i2 = i + 1;
                        if (i < 0) {
                            r55.l0();
                            throw null;
                        }
                        f67 f67Var = (f67) obj6;
                        Integer numValueOf2 = Integer.valueOf(i2);
                        xb8 xb8Var = f67Var.a;
                        String str6 = xb8Var.h;
                        String str7 = xb8Var.b;
                        String str8 = xb8Var.c;
                        String strQ0 = eh9.q0(f67Var.c, b33Var7);
                        boolean zG2 = b33Var7.g(f67Var);
                        Object objP8 = b33Var7.P();
                        if (zG2 || objP8 == obj5) {
                            objP8 = new vy5(f67Var, (byte) 13);
                            b33Var7.k0(objP8);
                        }
                        f13 f13Var3 = (f13) objP8;
                        boolean zI5 = b33Var7.i(obj3) | b33Var7.i(obj4) | b33Var7.e(i);
                        Object objP9 = b33Var7.P();
                        if (zI5 || objP9 == obj5) {
                            objP9 = new nc(obj3, obj4, i, (byte) 5);
                            b33Var7.k0(objP9);
                        }
                        eh9.x(numValueOf2, str6, false, str7, str8, strQ0, f13Var3, (f13) objP9, b33Var7, 384, 0);
                        i = i2;
                    }
                    b33Var7.q(false);
                    if (j67Var.a.size() > 10) {
                        b33Var7.b0(-2100815507);
                        il5 il5Var2 = il5.b;
                        ll5 ll5VarF3 = l68.f(il5Var2, 1.0f);
                        Object objP10 = b33Var7.P();
                        if (objP10 == obj5) {
                            objP10 = new f37(zq5Var5, (byte) 8);
                            b33Var7.k0(objP10);
                        }
                        ll5 ll5VarH0 = rr5.h0(eh9.Z(ll5VarF3, false, null, null, (f13) objP10, 15), 0.0f, 12.0f, 1);
                        el7 el7VarA = cl7.a(rw.g, t.t0, b33Var7, 54);
                        int iHashCode4 = Long.hashCode(b33Var7.U);
                        sb6 sb6VarM4 = b33Var7.m();
                        ll5 ll5VarB4 = bi1.B(b33Var7, ll5VarH0);
                        ff1.l.getClass();
                        f13 f13Var4 = p74.W0;
                        b33Var7.e0();
                        if (b33Var7.T) {
                            b33Var7.l(f13Var4);
                        } else {
                            b33Var7.n0();
                        }
                        nl8.B(b33Var7, t.O0, el7VarA);
                        nl8.B(b33Var7, t.N0, sb6VarM4);
                        nl8.B(b33Var7, t.P0, Integer.valueOf(iHashCode4));
                        nl8.y(b33Var7);
                        nl8.B(b33Var7, t.M0, ll5VarB4);
                        z69.b(un9.i(((Boolean) zq5Var5.getValue()).booleanValue() ? R.string.spec_show_less : R.string.spec_show_more, b33Var7), null, k76Var.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, eh9.r0(((dh9) b33Var7.k(i89.b)).k), b33Var7, 0, 0, 131066);
                        if (((Boolean) zq5Var5.getValue()).booleanValue()) {
                            str3 = "chevron_up";
                            e86 e86Var = di3.a;
                            hl3Var = null;
                        } else {
                            str3 = "chevron_down";
                            hl3Var = tq1.d;
                            e86 e86Var2 = di3.a;
                        }
                        fi3.a(wl1.f(hl3Var, str3), null, l68.m(il5Var2, 20.0f), k76Var.e, b33Var7, 432, 0);
                        b33Var7.q(true);
                        b33Var7.q(false);
                    } else {
                        b33Var7.b0(-2100235063);
                        b33Var7.q(false);
                    }
                } else {
                    b33Var7.V();
                }
                return dj9.a;
            case 16:
                ((Integer) obj2).getClass();
                ps7.r((zf2) this.Y, (aj0) this.Z, (ny3) this.h0, (z46) this.i0, (wp7) this.j0, (lf1) obj, o42.t0(32777));
                return dj9.a;
            case 17:
                ((Integer) obj2).getClass();
                ps7.c((tr7) this.Y, (x46) this.Z, (wp7) this.h0, (ny3) this.i0, (f13) this.j0, (lf1) obj, o42.t0(521));
                return dj9.a;
            case 18:
                wp7 wp7Var = (wp7) this.Y;
                tr7 tr7Var = (tr7) this.h0;
                bq bqVar3 = (bq) this.Z;
                ny3 ny3Var = (ny3) this.i0;
                pj8 pj8Var5 = (pj8) this.j0;
                oc9 oc9Var = (oc9) obj;
                List listY = (List) obj2;
                oc9Var.getClass();
                listY.getClass();
                th6 th6Var4 = wp7Var != null ? wp7Var.b : null;
                if (th6Var4 != null) {
                    fc5 fc5VarC = th6Var4.c();
                    if (tt3.o0(fc5VarC != null ? fc5VarC.a : null, oc9Var.a)) {
                        th6Var4.u();
                    }
                } else if (((Boolean) pj8Var5.getValue()).booleanValue() && oc9Var.h && tr7Var.c() != xg7.h0) {
                    pr7 pr7Var = tr7.p;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj7 : listY) {
                        if (!((oc9) obj7).h) {
                            arrayList.add(obj7);
                        }
                    }
                    oc9VarE = pr7.e(oc9Var, arrayList);
                    if (oc9VarE == null) {
                    }
                    if (tr7Var.c() == xg7.h0) {
                        t98 t98Var = ms9.a;
                        String str9 = oc9VarE.a;
                        str9.getClass();
                        map = ms9.c;
                        synchronized (map) {
                        }
                    }
                    v13 v13Var = ny3Var.a;
                    if (oc9VarE != oc9Var) {
                    }
                    v13Var.l(oc9VarE, listY);
                } else {
                    oc9VarE = oc9Var;
                    if (tr7Var.c() == xg7.h0 && oc9VarE.h && ((Boolean) bqVar3.e.T0(dg6.G)).booleanValue()) {
                        t98 t98Var2 = ms9.a;
                        String str92 = oc9VarE.a;
                        str92.getClass();
                        map = ms9.c;
                        synchronized (map) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            Set setEntrySet = map.entrySet();
                            setEntrySet.getClass();
                            Iterator it = setEntrySet.iterator();
                            while (it.hasNext()) {
                                Map.Entry entry = (Map.Entry) it.next();
                                entry.getClass();
                                if (((Number) entry.getValue()).longValue() < jCurrentTimeMillis) {
                                    it.remove();
                                }
                            }
                            map.put(str92, Long.valueOf(jCurrentTimeMillis + 300000));
                        }
                    }
                    v13 v13Var2 = ny3Var.a;
                    if (oc9VarE != oc9Var) {
                        listY = r55.Y(oc9VarE);
                    }
                    v13Var2.l(oc9VarE, listY);
                }
                return dj9.a;
            default:
                ye9 ye9Var = (ye9) this.Y;
                pj8 pj8Var6 = (pj8) this.Z;
                zq5 zq5Var6 = (zq5) this.h0;
                pj8 pj8Var7 = (pj8) this.i0;
                pj8 pj8Var8 = (pj8) this.j0;
                lf1 lf1Var8 = (lf1) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                zh0 zh0Var2 = kf1.a;
                b33 b33Var8 = (b33) lf1Var8;
                if (b33Var8.S(1 & iIntValue8, (iIntValue8 & 3) != 2)) {
                    if (ye9Var != ye9.m0) {
                        b33Var8.b0(1475577423);
                        String strI2 = un9.i(R.string.lyrics_tr_mode, b33Var8);
                        String strI3 = un9.i(((se9) pj8Var6.getValue()) == se9.Y ? R.string.lyrics_tr_mode_transcription : R.string.lyrics_tr_mode_translation, b33Var8);
                        e86 e86Var3 = di3.a;
                        hl3 hl3VarF = wl1.f(null, "language");
                        Object objP11 = b33Var8.P();
                        if (objP11 == zh0Var2) {
                            objP11 = new xm8(zq5Var6, (byte) 22);
                            b33Var8.k0(objP11);
                        }
                        am7.i(strI2, strI3, hl3VarF, false, (f13) objP11, null, rw.Y(-1542486525, new oh(zq5Var6, b2), b33Var8), null, 0, 0, 0L, false, null, b33Var8, 12607488, 0, 65384);
                        String strI4 = un9.i(R.string.lyrics_tr_prompt, b33Var8);
                        if (rp8.e0((String) pj8Var7.getValue())) {
                            strK = um2.h(b33Var8, -645120172, R.string.lyrics_tr_prompt_default, b33Var8, false);
                        } else {
                            b33Var8.b0(-645117576);
                            b33Var8.q(false);
                            strK = zp8.K((String) pj8Var7.getValue(), '\n', ' ');
                            if (strK.length() > 60) {
                                strK = rp8.A0(60, strK).concat("…");
                            }
                        }
                        String str10 = strK;
                        hl3 hl3VarF2 = wl1.f(null, "edit");
                        Object objP12 = b33Var8.P();
                        if (objP12 == zh0Var2) {
                            objP12 = new xm8(zq5Var6, (byte) 23);
                            b33Var8.k0(objP12);
                        }
                        am7.i(strI4, str10, hl3VarF2, false, (f13) objP12, null, null, null, 0, 0, 0L, false, null, b33Var8, 24576, 0, 65512);
                        b33Var8.q(false);
                    } else {
                        b33Var8.b0(1476361599);
                        b33Var8.q(false);
                    }
                    String strA = (String) pj8Var8.getValue();
                    if (rp8.e0(strA)) {
                        List list = re9.a;
                        String language = Locale.getDefault().getLanguage();
                        language.getClass();
                        String country = Locale.getDefault().getCountry();
                        country.getClass();
                        strA = re9.a(language, country);
                    }
                    String strI5 = un9.i(R.string.lyrics_tr_language, b33Var8);
                    e86 e86Var4 = di3.a;
                    hl3 hl3VarF3 = wl1.f(null, "globe");
                    Object objP13 = b33Var8.P();
                    if (objP13 == zh0Var2) {
                        objP13 = new xm8(zq5Var6, (byte) 24);
                        b33Var8.k0(objP13);
                    }
                    am7.i(strI5, null, hl3VarF3, false, (f13) objP13, re9.b(strA), null, null, 0, 0, 0L, false, null, b33Var8, 24576, 0, 65450);
                } else {
                    b33Var8.V();
                }
                return dj9.a;
        }
    }

    public /* synthetic */ nq(bq bqVar, th6 th6Var, fk6 fk6Var, f13 f13Var, f13 f13Var2, int i) {
        this.X = (byte) 7;
        this.Z = bqVar;
        this.Y = th6Var;
        this.h0 = fk6Var;
        this.i0 = f13Var;
        this.j0 = f13Var2;
    }

    public /* synthetic */ nq(pj8 pj8Var, u15 u15Var, fc5 fc5Var, th6 th6Var, ai6 ai6Var) {
        this.X = (byte) 2;
        this.Z = pj8Var;
        this.h0 = u15Var;
        this.i0 = fc5Var;
        this.Y = th6Var;
        this.j0 = ai6Var;
    }

    public /* synthetic */ nq(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
        this.h0 = obj3;
        this.i0 = obj4;
        this.j0 = obj5;
    }

    public /* synthetic */ nq(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
        this.h0 = obj3;
        this.i0 = obj4;
        this.j0 = obj5;
    }
}
