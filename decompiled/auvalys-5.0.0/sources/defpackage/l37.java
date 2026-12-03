package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class l37 implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;

    public /* synthetic */ l37(x42 x42Var, bq bqVar, zq5 zq5Var, oc9 oc9Var, Context context, String str, f13 f13Var, zq5 zq5Var2) {
        this.X = (byte) 2;
        this.Z = x42Var;
        this.m0 = bqVar;
        this.h0 = zq5Var;
        this.i0 = oc9Var;
        this.j0 = context;
        this.k0 = str;
        this.Y = f13Var;
        this.l0 = zq5Var2;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        boolean z;
        wc5 wc5Var;
        Uri uri;
        final bq bqVar;
        final String str;
        boolean z2;
        String strQ0;
        String strH;
        f13 f13Var;
        byte b = this.X;
        byte b2 = 22;
        dj9 dj9Var = dj9.a;
        Object obj4 = kf1.a;
        Object obj5 = this.m0;
        Object obj6 = this.l0;
        Object obj7 = this.Y;
        Object obj8 = this.k0;
        Object obj9 = this.j0;
        Object obj10 = this.i0;
        Object obj11 = this.h0;
        Object obj12 = this.Z;
        final byte b3 = 1;
        switch (b) {
            case 0:
                r02 r02Var = (r02) obj12;
                s47 s47Var = (s47) obj11;
                im1 im1Var = (im1) obj10;
                Object obj13 = (ej6) obj9;
                h13 h13Var = (h13) obj8;
                pj8 pj8Var = (pj8) obj7;
                th6 th6Var = (th6) obj6;
                bq bqVar2 = (bq) obj5;
                qe0 qe0Var = (qe0) obj;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                qe0Var.getClass();
                long j = qe0Var.b;
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((b33) lf1Var).g(qe0Var) ? 4 : 2;
                }
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 19) != 18)) {
                    b33Var.V();
                    break;
                } else {
                    boolean z3 = ((ez4) b33Var.k(i89.c)).a;
                    float fG = qi1.g(j);
                    WeakHashMap weakHashMap = f0a.v;
                    float fD0 = r02Var.D0(10.0f) + lp8.c(b33Var).f.e().b;
                    float f = fG - fD0;
                    if (f < 1.0f) {
                        f = 1.0f;
                    }
                    float fMin = Math.min(qi1.h(j), r02Var.M0(640.0f));
                    float f2 = fMin < 1.0f ? 1.0f : fMin;
                    s47Var.b = f;
                    s47Var.c = r02Var.D0(520.0f);
                    s47Var.d = r02Var.D0(20.0f);
                    boolean zI = b33Var.i(im1Var) | b33Var.g(s47Var);
                    Object objP = b33Var.P();
                    if (zI || objP == obj4) {
                        objP = new j37(im1Var, s47Var);
                        b33Var.k0(objP);
                    }
                    f13 f13Var2 = (f13) objP;
                    boolean zG = b33Var.g(obj13) | b33Var.g(f13Var2) | b33Var.g(h13Var);
                    Object objP2 = b33Var.P();
                    if (zG || objP2 == obj4) {
                        objP2 = new ox3(obj13, (Object) f13Var2, h13Var, (byte) 22);
                        b33Var.k0(objP2);
                    }
                    h13 h13Var2 = (h13) objP2;
                    if (((Boolean) pj8Var.getValue()).booleanValue()) {
                        b33Var.b0(-209682168);
                        boolean zI2 = b33Var.i(im1Var) | b33Var.g(s47Var);
                        Object objP3 = b33Var.P();
                        if (zI2 || objP3 == obj4) {
                            objP3 = new a37(im1Var, s47Var, (byte) 0);
                            b33Var.k0(objP3);
                        }
                        gv1 gv1VarB = b92.b((h13) objP3, b33Var);
                        mp2 mp2Var = l68.c;
                        boolean zI3 = b33Var.i(im1Var) | b33Var.g(s47Var);
                        Object objP4 = b33Var.P();
                        if (zI3 || objP4 == obj4) {
                            objP4 = new e47(im1Var, s47Var, null, (byte) 1);
                            b33Var.k0(objP4);
                        }
                        ll5 ll5VarA = b92.a(mp2Var, gv1VarB, false, null, (x13) objP4, 188);
                        boolean zG2 = b33Var.g(f13Var2);
                        Object objP5 = b33Var.P();
                        if (zG2 || objP5 == obj4) {
                            objP5 = new wv3(f13Var2, (byte) 4);
                            b33Var.k0(objP5);
                        }
                        de0.a(xt8.b(ll5VarA, s47Var, (PointerInputEventHandler) objP5), b33Var, 0);
                        b33Var.q(false);
                    } else {
                        b33Var.b0(-209310261);
                        b33Var.q(false);
                    }
                    boolean zH = b33Var.h(z3);
                    Object objP6 = b33Var.P();
                    if (zH || objP6 == obj4) {
                        objP6 = hk7.c(z3 ? 28.0f : 24.0f, z3 ? 28.0f : 24.0f, 0.0f, 0.0f);
                        b33Var.k0(objP6);
                    }
                    fk7 fk7Var = (fk7) objP6;
                    nb0 nb0Var = t.k0;
                    ll5 ll5VarH = il5.b;
                    ll5 ll5VarA2 = qe0Var.a(ll5VarH, nb0Var);
                    boolean zD = b33Var.d(fD0);
                    Object objP7 = b33Var.P();
                    if (zD || objP7 == obj4) {
                        objP7 = new mq6(fD0, (byte) 6);
                        b33Var.k0(objP7);
                    }
                    ll5 ll5VarH2 = l68.h(l68.f(l68.q(sg0.a0(ll5VarA2, (h13) objP7), 0.0f, 640.0f, 1), 1.0f), r02Var.n0(f) + 28.0f + 0.0f);
                    boolean zG3 = b33Var.g(s47Var) | b33Var.d(f) | b33Var.g(fk7Var);
                    Object objP8 = b33Var.P();
                    if (zG3 || objP8 == obj4) {
                        objP8 = new mh((Object) s47Var, f, (Object) fk7Var, (byte) 5);
                        b33Var.k0(objP8);
                    }
                    ll5 ll5VarC = yd5.C(ll5VarH2, (h13) objP8);
                    if (z3) {
                        b33Var.b0(-1115102938);
                        ll5VarH = cw3.h(ll5VarH, fk7Var, b33Var, 6);
                        z = false;
                    } else {
                        z = false;
                        b33Var.b0(-1115102273);
                    }
                    b33Var.q(z);
                    ll5 ll5VarC2 = ll5VarC.c(ll5VarH);
                    Object objP9 = b33Var.P();
                    if (objP9 == obj4) {
                        objP9 = io1.e;
                        b33Var.k0(objP9);
                    }
                    ll5 ll5VarB = xt8.b(ll5VarC2, dj9Var, (PointerInputEventHandler) objP9);
                    b85 b85VarC = de0.c(t.j0, false);
                    int iHashCode = Long.hashCode(b33Var.U);
                    sb6 sb6VarM = b33Var.m();
                    ll5 ll5VarB2 = bi1.B(b33Var, ll5VarB);
                    ff1.l.getClass();
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(p74.W0);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, t.O0, b85VarC);
                    nl8.B(b33Var, t.N0, sb6VarM);
                    nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var);
                    nl8.B(b33Var, t.M0, ll5VarB2);
                    fc5 fc5VarC = th6Var.c();
                    o47.d((fc5VarC == null || (wc5Var = fc5VarC.d) == null || (uri = wc5Var.n) == null) ? null : uri.toString(), l68.c, b33Var, 48);
                    o47.e(s47Var, th6Var, bqVar2, h13Var2, f2, f13Var2, b33Var, 197184);
                    b33Var.q(true);
                    break;
                }
                break;
            case 1:
                wb4 wb4Var = (wb4) obj12;
                pj8 pj8Var2 = (pj8) obj7;
                pj8 pj8Var3 = (pj8) obj11;
                aj0 aj0Var = (aj0) obj10;
                List list = (List) obj9;
                wp7 wp7Var = (wp7) obj8;
                String str2 = (String) obj6;
                zq5 zq5Var = (zq5) obj5;
                x46 x46Var = (x46) obj;
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                x46Var.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((b33) lf1Var2).g(x46Var) ? 4 : 2;
                }
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    b33Var2.V();
                    break;
                } else if (((List) zq5Var.getValue()) == null) {
                    b33Var2.b0(-935349295);
                    b33Var2.q(false);
                    break;
                } else {
                    b33Var2.b0(-936884973);
                    boolean zG4 = b33Var2.g(pj8Var2) | b33Var2.g(pj8Var3) | b33Var2.i(aj0Var) | b33Var2.i(list) | b33Var2.i(wp7Var) | b33Var2.g(str2);
                    Object objP10 = b33Var2.P();
                    if (zG4 || objP10 == obj4) {
                        objP10 = new ck((Object) list, (Object) aj0Var, (Object) pj8Var3, (Object) pj8Var2, (Object) wp7Var, str2, (byte) 2);
                        b33Var2.k0(objP10);
                    }
                    e32.b(null, wb4Var, x46Var, false, null, null, null, false, null, (h13) objP10, b33Var2, (iIntValue2 << 6) & 896, 505);
                    b33Var2.q(false);
                    break;
                }
            case 2:
                x42 x42Var = (x42) obj12;
                bq bqVar3 = (bq) obj5;
                zq5 zq5Var2 = (zq5) obj11;
                oc9 oc9Var = (oc9) obj10;
                final Context context = (Context) obj9;
                String str3 = (String) obj8;
                f13 f13Var3 = (f13) obj7;
                zq5 zq5Var3 = (zq5) obj6;
                lf1 lf1Var3 = (lf1) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var3 = (b33) lf1Var3;
                if (!b33Var3.S(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    b33Var3.V();
                    break;
                } else {
                    m62 m62Var = (m62) zq5Var3.getValue();
                    String str4 = m62Var != null ? m62Var.g : null;
                    boolean zI4 = b33Var3.i(bqVar3) | b33Var3.g(zq5Var2) | b33Var3.i(oc9Var) | b33Var3.i(context) | b33Var3.g(str3);
                    Object objP11 = b33Var3.P();
                    if (zI4 || objP11 == obj4) {
                        objP11 = new qh((Object) bqVar3, (Object) context, (Object) str3, (Object) oc9Var, (Object) zq5Var2, (byte) 13);
                        bqVar = bqVar3;
                        str = str3;
                        b33Var3.k0(objP11);
                    } else {
                        bqVar = bqVar3;
                        str = str3;
                    }
                    f13 f13Var4 = (f13) objP11;
                    boolean zI5 = b33Var3.i(context) | b33Var3.i(bqVar) | b33Var3.g(str);
                    Object objP12 = b33Var3.P();
                    if (zI5 || objP12 == obj4) {
                        final byte b4 = 0;
                        objP12 = new f13() { // from class: c04
                            @Override // defpackage.f13
                            public final Object a() {
                                byte b5 = b4;
                                dj9 dj9Var2 = dj9.a;
                                String str5 = str;
                                Context context2 = context;
                                switch (b5) {
                                    case 0:
                                        List listY = r55.Y(str5);
                                        context2.getClass();
                                        bq bqVar4 = bqVar;
                                        bqVar4.getClass();
                                        l62 l62Var = l62.a;
                                        l62.b(context2, bqVar4, listY);
                                        break;
                                    default:
                                        List listY2 = r55.Y(str5);
                                        context2.getClass();
                                        bq bqVar5 = bqVar;
                                        bqVar5.getClass();
                                        l62 l62Var2 = l62.a;
                                        if (!listY2.isEmpty()) {
                                            Context applicationContext = context2.getApplicationContext();
                                            l62.i.addAll(listY2);
                                            ck1 ck1Var = bqVar5.b;
                                            px1 px1Var = w32.a;
                                            rr5.Y(ck1Var, mw1.Z, null, new pv(listY2, applicationContext, bqVar5, (ek1) null, (byte) 1), 2);
                                            break;
                                        }
                                        break;
                                }
                                return dj9Var2;
                            }
                        };
                        b33Var3.k0(objP12);
                    }
                    f13 f13Var5 = (f13) objP12;
                    boolean zI6 = b33Var3.i(context) | b33Var3.i(bqVar) | b33Var3.g(str);
                    Object objP13 = b33Var3.P();
                    if (zI6 || objP13 == obj4) {
                        objP13 = new f13() { // from class: c04
                            @Override // defpackage.f13
                            public final Object a() {
                                byte b5 = b3;
                                dj9 dj9Var2 = dj9.a;
                                String str5 = str;
                                Context context2 = context;
                                switch (b5) {
                                    case 0:
                                        List listY = r55.Y(str5);
                                        context2.getClass();
                                        bq bqVar4 = bqVar;
                                        bqVar4.getClass();
                                        l62 l62Var = l62.a;
                                        l62.b(context2, bqVar4, listY);
                                        break;
                                    default:
                                        List listY2 = r55.Y(str5);
                                        context2.getClass();
                                        bq bqVar5 = bqVar;
                                        bqVar5.getClass();
                                        l62 l62Var2 = l62.a;
                                        if (!listY2.isEmpty()) {
                                            Context applicationContext = context2.getApplicationContext();
                                            l62.i.addAll(listY2);
                                            ck1 ck1Var = bqVar5.b;
                                            px1 px1Var = w32.a;
                                            rr5.Y(ck1Var, mw1.Z, null, new pv(listY2, applicationContext, bqVar5, (ek1) null, (byte) 1), 2);
                                            break;
                                        }
                                        break;
                                }
                                return dj9Var2;
                            }
                        };
                        b33Var3.k0(objP13);
                    }
                    kz7.f(x42Var, null, str4, f13Var4, f13Var5, (f13) objP13, null, null, b33Var3, 0, 450);
                    if (x42Var == x42.h0 && Build.VERSION.SDK_INT >= 29) {
                        b33Var3.b0(12556262);
                        hl3 hl3Var = cd4.y;
                        String strI = un9.i(R.string.menus_save_device, b33Var3);
                        String strI2 = un9.i(R.string.menus_save_device_desc, b33Var3);
                        boolean zG5 = b33Var3.g(f13Var3) | b33Var3.i(context) | b33Var3.i(bqVar) | b33Var3.g(str);
                        Object objP14 = b33Var3.P();
                        if (zG5 || objP14 == obj4) {
                            objP14 = new sz3(f13Var3, context, bqVar, str);
                            b33Var3.k0(objP14);
                        }
                        kz7.p(hl3Var, strI, strI2, false, 0L, null, null, false, (f13) objP14, b33Var3, 0, 504);
                        b33Var3.q(false);
                        break;
                    } else {
                        b33Var3.b0(12827264);
                        b33Var3.q(false);
                        break;
                    }
                }
                break;
            case 3:
                rc8 rc8Var = (rc8) obj12;
                im1 im1Var2 = (im1) obj10;
                k35 k35Var = (k35) obj11;
                fc5 fc5Var = (fc5) obj9;
                f13 f13Var6 = (f13) obj8;
                Context context2 = (Context) obj6;
                pj8 pj8Var4 = (pj8) obj7;
                zq5 zq5Var4 = (zq5) obj5;
                lf1 lf1Var4 = (lf1) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var4 = (b33) lf1Var4;
                if (!b33Var4.S(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    b33Var4.V();
                    break;
                } else {
                    if (rc8Var == null) {
                        b33Var4.b0(-225995661);
                        z2 = false;
                        b33Var4.q(false);
                        strQ0 = null;
                    } else {
                        z2 = false;
                        b33Var4.b0(-225995660);
                        strQ0 = rr5.q0(rc8Var.d, b33Var4);
                        b33Var4.q(false);
                    }
                    String strI3 = un9.i(R.string.lyrics_auto, b33Var4);
                    if (strQ0 != null) {
                        b33Var4.b0(685451966);
                        strH = un9.j(R.string.lyrics_auto_now, new Object[]{strQ0}, b33Var4);
                        b33Var4.q(z2);
                    } else {
                        strH = um2.h(b33Var4, 685453594, R.string.lyrics_auto_best, b33Var4, z2);
                    }
                    String str5 = strH;
                    boolean z4 = ((String) pj8Var4.getValue()) == null;
                    boolean zBooleanValue = ((Boolean) zq5Var4.getValue()).booleanValue();
                    boolean zI7 = b33Var4.i(im1Var2) | b33Var4.i(k35Var) | b33Var4.i(fc5Var) | b33Var4.g(f13Var6) | b33Var4.i(context2);
                    Object objP15 = b33Var4.P();
                    if (zI7 || objP15 == obj4) {
                        objP15 = new dk((Object) im1Var2, (Object) zq5Var4, (Object) k35Var, (Object) fc5Var, f13Var6, (Object) context2, (byte) 11);
                        b33Var4.k0(objP15);
                    }
                    y12.l(strI3, str5, z4, false, zBooleanValue, null, (f13) objP15, b33Var4, 3072, 32);
                    break;
                }
            case 4:
                Set set = (Set) obj12;
                List list2 = (List) obj11;
                final h13 h13Var3 = (h13) obj8;
                final ArrayList arrayList = (ArrayList) obj10;
                final th6 th6Var2 = (th6) obj6;
                final Context context3 = (Context) obj9;
                final bq bqVar4 = (bq) obj5;
                final zq5 zq5Var5 = (zq5) obj7;
                lf1 lf1Var5 = (lf1) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var5 = (b33) lf1Var5;
                if (!b33Var5.S(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    b33Var5.V();
                    break;
                } else {
                    boolean z5 = set.size() == list2.size();
                    String strI4 = un9.i(R.string.look_select_all, b33Var5);
                    boolean zG6 = b33Var5.g(h13Var3) | b33Var5.h(z5) | b33Var5.i(list2);
                    Object objP16 = b33Var5.P();
                    if (zG6 || objP16 == obj4) {
                        objP16 = new xu(h13Var3, z5, list2, (byte) 6);
                        b33Var5.k0(objP16);
                    }
                    qv3.a(strI4, (f13) objP16, null, null, Boolean.valueOf(z5), false, false, false, 0L, null, null, null, b33Var5, 196608, 0, 4044);
                    qv3.g(0, b33Var5);
                    hl3 hl3VarU = l80.U();
                    boolean z6 = !arrayList.isEmpty();
                    boolean zI8 = b33Var5.i(th6Var2) | b33Var5.i(arrayList) | b33Var5.i(context3) | b33Var5.g(h13Var3);
                    Object objP17 = b33Var5.P();
                    if (zI8 || objP17 == obj4) {
                        final byte b5 = 0;
                        objP17 = new f13() { // from class: y27
                            @Override // defpackage.f13
                            public final Object a() {
                                byte b6 = b5;
                                dj9 dj9Var2 = dj9.a;
                                le2 le2Var = le2.X;
                                zq5 zq5Var6 = zq5Var5;
                                h13 h13Var4 = h13Var3;
                                Context context4 = context3;
                                ArrayList arrayList2 = arrayList;
                                th6 th6Var3 = th6Var2;
                                switch (b6) {
                                    case 0:
                                        Boolean bool = Boolean.FALSE;
                                        zq5Var6.setValue(bool);
                                        th6.h(th6Var3, arrayList2, 0, context4.getString(R.string.look_selection_title), bool);
                                        h13Var4.b(le2Var);
                                        break;
                                    default:
                                        zq5Var6.setValue(Boolean.FALSE);
                                        th6.h(th6Var3, arrayList2, 0, context4.getString(R.string.look_selection_title), Boolean.TRUE);
                                        h13Var4.b(le2Var);
                                        break;
                                }
                                return dj9Var2;
                            }
                        };
                        zq5Var5 = zq5Var5;
                        b33Var5.k0(objP17);
                    }
                    o47.c(hl3VarU, R.string.look_play_selection, z6, false, (f13) objP17, b33Var5, 0, 24);
                    hl3 hl3VarX = l80.X();
                    boolean z7 = !arrayList.isEmpty();
                    boolean zI9 = b33Var5.i(th6Var2) | b33Var5.i(arrayList) | b33Var5.i(context3) | b33Var5.g(h13Var3);
                    Object objP18 = b33Var5.P();
                    if (zI9 || objP18 == obj4) {
                        final byte b6 = 1;
                        final zq5 zq5Var6 = zq5Var5;
                        objP18 = new f13() { // from class: y27
                            @Override // defpackage.f13
                            public final Object a() {
                                byte b62 = b6;
                                dj9 dj9Var2 = dj9.a;
                                le2 le2Var = le2.X;
                                zq5 zq5Var62 = zq5Var6;
                                h13 h13Var4 = h13Var3;
                                Context context4 = context3;
                                ArrayList arrayList2 = arrayList;
                                th6 th6Var3 = th6Var2;
                                switch (b62) {
                                    case 0:
                                        Boolean bool = Boolean.FALSE;
                                        zq5Var62.setValue(bool);
                                        th6.h(th6Var3, arrayList2, 0, context4.getString(R.string.look_selection_title), bool);
                                        h13Var4.b(le2Var);
                                        break;
                                    default:
                                        zq5Var62.setValue(Boolean.FALSE);
                                        th6.h(th6Var3, arrayList2, 0, context4.getString(R.string.look_selection_title), Boolean.TRUE);
                                        h13Var4.b(le2Var);
                                        break;
                                }
                                return dj9Var2;
                            }
                        };
                        zq5Var5 = zq5Var6;
                        b33Var5.k0(objP18);
                    }
                    o47.c(hl3VarX, R.string.shuffle, z7, false, (f13) objP18, b33Var5, 0, 24);
                    hl3 hl3VarK = l80.K(tq1.n, "queue");
                    boolean z8 = !arrayList.isEmpty();
                    boolean zI10 = b33Var5.i(th6Var2) | b33Var5.i(arrayList) | b33Var5.g(h13Var3);
                    Object objP19 = b33Var5.P();
                    if (zI10 || objP19 == obj4) {
                        zq5 zq5Var7 = zq5Var5;
                        objP19 = new ii6((Object) th6Var2, (Object) arrayList, (Object) h13Var3, (Object) zq5Var7, (byte) 6);
                        zq5Var5 = zq5Var7;
                        b33Var5.k0(objP19);
                    }
                    o47.c(hl3VarK, R.string.add_to_queue, z8, false, (f13) objP19, b33Var5, 0, 24);
                    hl3 hl3VarK2 = l80.K(null, "heart");
                    boolean z9 = !arrayList.isEmpty();
                    boolean zI11 = b33Var5.i(arrayList) | b33Var5.i(bqVar4) | b33Var5.g(h13Var3);
                    Object objP20 = b33Var5.P();
                    if (zI11 || objP20 == obj4) {
                        final byte b7 = 0;
                        objP20 = new f13() { // from class: z27
                            @Override // defpackage.f13
                            public final Object a() {
                                byte b8 = b7;
                                dj9 dj9Var2 = dj9.a;
                                le2 le2Var = le2.X;
                                int i = 0;
                                bq bqVar5 = bqVar4;
                                zq5 zq5Var8 = zq5Var5;
                                h13 h13Var4 = h13Var3;
                                ArrayList arrayList2 = arrayList;
                                switch (b8) {
                                    case 0:
                                        zq5Var8.setValue(Boolean.FALSE);
                                        int size = arrayList2.size();
                                        while (i < size) {
                                            Object obj14 = arrayList2.get(i);
                                            i++;
                                            m52.U(bqVar5, (fc5) obj14, true);
                                        }
                                        h13Var4.b(le2Var);
                                        break;
                                    default:
                                        zq5Var8.setValue(Boolean.FALSE);
                                        int size2 = arrayList2.size();
                                        int i2 = 0;
                                        while (i2 < size2) {
                                            Object obj15 = arrayList2.get(i2);
                                            i2++;
                                            m52.U(bqVar5, (fc5) obj15, false);
                                        }
                                        h13Var4.b(le2Var);
                                        break;
                                }
                                return dj9Var2;
                            }
                        };
                        b33Var5.k0(objP20);
                    }
                    o47.c(hl3VarK2, R.string.look_like_all, z9, false, (f13) objP20, b33Var5, 0, 24);
                    hl3 hl3VarK3 = l80.K(null, "heart_filled");
                    boolean z10 = !arrayList.isEmpty();
                    boolean zI12 = b33Var5.i(arrayList) | b33Var5.i(bqVar4) | b33Var5.g(h13Var3);
                    Object objP21 = b33Var5.P();
                    if (zI12 || objP21 == obj4) {
                        final byte b8 = 1;
                        objP21 = new f13() { // from class: z27
                            @Override // defpackage.f13
                            public final Object a() {
                                byte b82 = b8;
                                dj9 dj9Var2 = dj9.a;
                                le2 le2Var = le2.X;
                                int i = 0;
                                bq bqVar5 = bqVar4;
                                zq5 zq5Var8 = zq5Var5;
                                h13 h13Var4 = h13Var3;
                                ArrayList arrayList2 = arrayList;
                                switch (b82) {
                                    case 0:
                                        zq5Var8.setValue(Boolean.FALSE);
                                        int size = arrayList2.size();
                                        while (i < size) {
                                            Object obj14 = arrayList2.get(i);
                                            i++;
                                            m52.U(bqVar5, (fc5) obj14, true);
                                        }
                                        h13Var4.b(le2Var);
                                        break;
                                    default:
                                        zq5Var8.setValue(Boolean.FALSE);
                                        int size2 = arrayList2.size();
                                        int i2 = 0;
                                        while (i2 < size2) {
                                            Object obj15 = arrayList2.get(i2);
                                            i2++;
                                            m52.U(bqVar5, (fc5) obj15, false);
                                        }
                                        h13Var4.b(le2Var);
                                        break;
                                }
                                return dj9Var2;
                            }
                        };
                        b33Var5.k0(objP21);
                    }
                    o47.c(hl3VarK3, R.string.look_unlike_all, z10, false, (f13) objP21, b33Var5, 0, 24);
                    break;
                }
            default:
                ArrayList arrayList2 = (ArrayList) obj12;
                Context context4 = (Context) obj11;
                wp7 wp7Var2 = (wp7) obj10;
                s28 s28Var = (s28) obj9;
                f13 f13Var7 = (f13) obj8;
                String str6 = (String) obj7;
                m28 m28Var = (m28) obj6;
                f13 f13Var8 = (f13) obj5;
                lf1 lf1Var6 = (lf1) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var6 = (b33) lf1Var6;
                if (!b33Var6.S(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    b33Var6.V();
                    break;
                } else {
                    hl3 hl3VarD = n72.D();
                    e86 e86Var = di3.a;
                    hl3 hl3VarD2 = um2.d(hl3VarD, "playlist_play");
                    String strI5 = un9.i(R.string.menus_play_next, b33Var6);
                    boolean z11 = !arrayList2.isEmpty();
                    boolean zI13 = b33Var6.i(context4) | b33Var6.i(wp7Var2) | b33Var6.i(arrayList2);
                    Object objP22 = b33Var6.P();
                    if (zI13 || objP22 == obj4) {
                        objP22 = new f56(f13Var7, context4, wp7Var2, arrayList2, (byte) 2);
                        b33Var6.k0(objP22);
                    }
                    b57 b57Var = new b57(hl3VarD2, strI5, z11, (f13) objP22, 8);
                    hl3 hl3VarF = wl1.f(tq1.n, "queue");
                    String strI6 = un9.i(R.string.menus_add_to_queue, b33Var6);
                    boolean z12 = !arrayList2.isEmpty();
                    boolean zI14 = b33Var6.i(context4) | b33Var6.i(wp7Var2) | b33Var6.i(arrayList2);
                    Object objP23 = b33Var6.P();
                    if (zI14 || objP23 == obj4) {
                        objP23 = new f56(f13Var7, context4, wp7Var2, arrayList2, (byte) 3);
                        f13Var = f13Var7;
                        b33Var6.k0(objP23);
                    } else {
                        f13Var = f13Var7;
                    }
                    b57 b57Var2 = new b57(hl3VarF, strI6, z12, (f13) objP23, 8);
                    hl3 hl3Var2 = cd4.a;
                    hl3 hl3VarK4 = cd4.k();
                    String strI7 = un9.i(R.string.menus_share, b33Var6);
                    boolean zI15 = b33Var6.i(s28Var) | b33Var6.i(context4);
                    Object objP24 = b33Var6.P();
                    if (zI15 || objP24 == obj4) {
                        objP24 = new i56(f13Var, s28Var, context4, b2);
                        b33Var6.k0(objP24);
                    }
                    kz7.y(r55.Z(b57Var, b57Var2, new b57(hl3VarK4, strI7, false, (f13) objP24, 12)), 0, b33Var6, 0);
                    kz7.m(rw.Y(-959498333, new mu(str6, arrayList2, m28Var, f13Var8, f13Var), b33Var6), b33Var6, 6);
                    break;
                }
        }
        return dj9Var;
    }

    public /* synthetic */ l37(wb4 wb4Var, pj8 pj8Var, pj8 pj8Var2, aj0 aj0Var, List list, wp7 wp7Var, String str, zq5 zq5Var) {
        this.X = (byte) 1;
        this.Z = wb4Var;
        this.Y = pj8Var;
        this.h0 = pj8Var2;
        this.i0 = aj0Var;
        this.j0 = list;
        this.k0 = wp7Var;
        this.l0 = str;
        this.m0 = zq5Var;
    }

    public /* synthetic */ l37(rc8 rc8Var, im1 im1Var, k35 k35Var, fc5 fc5Var, f13 f13Var, Context context, pj8 pj8Var, zq5 zq5Var) {
        this.X = (byte) 3;
        this.Z = rc8Var;
        this.i0 = im1Var;
        this.h0 = k35Var;
        this.j0 = fc5Var;
        this.k0 = f13Var;
        this.l0 = context;
        this.Y = pj8Var;
        this.m0 = zq5Var;
    }

    public /* synthetic */ l37(Object obj, Object obj2, Object obj3, Object obj4, w13 w13Var, Object obj5, Object obj6, Object obj7, byte b) {
        this.X = b;
        this.Z = obj;
        this.h0 = obj2;
        this.i0 = obj3;
        this.j0 = obj4;
        this.k0 = w13Var;
        this.Y = obj5;
        this.l0 = obj6;
        this.m0 = obj7;
    }

    public /* synthetic */ l37(Set set, List list, h13 h13Var, ArrayList arrayList, th6 th6Var, Context context, bq bqVar, zq5 zq5Var) {
        this.X = (byte) 4;
        this.Z = set;
        this.h0 = list;
        this.k0 = h13Var;
        this.i0 = arrayList;
        this.l0 = th6Var;
        this.j0 = context;
        this.m0 = bqVar;
        this.Y = zq5Var;
    }
}
