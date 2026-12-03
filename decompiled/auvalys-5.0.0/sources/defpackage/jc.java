package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.os.Build;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class jc implements x13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;
    public final /* synthetic */ Object n0;
    public final /* synthetic */ Object o0;
    public final /* synthetic */ Object p0;

    public /* synthetic */ jc(bc bcVar, String str, h13 h13Var, List list, Context context, String str2, List list2, boolean z, b66 b66Var, dc dcVar, md mdVar) {
        this.Z = bcVar;
        this.h0 = str;
        this.j0 = h13Var;
        this.k0 = list;
        this.m0 = context;
        this.i0 = str2;
        this.l0 = list2;
        this.Y = z;
        this.n0 = b66Var;
        this.o0 = dcVar;
        this.p0 = mdVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj4 = this.p0;
        Object obj5 = this.o0;
        Object obj6 = this.n0;
        Object obj7 = this.m0;
        Object obj8 = this.l0;
        Object obj9 = this.k0;
        Object obj10 = this.j0;
        Object obj11 = this.i0;
        Object obj12 = this.h0;
        Object obj13 = this.Z;
        Object[] objArr = 0;
        final byte b2 = 1;
        switch (b) {
            case 0:
                bc bcVar = (bc) obj13;
                String str = (String) obj12;
                h13 h13Var = (h13) obj10;
                List list = (List) obj9;
                Context context = (Context) obj7;
                String str2 = (String) obj11;
                List list2 = (List) obj8;
                b66 b66Var = (b66) obj6;
                dc dcVar = (dc) obj5;
                md mdVar = (md) obj4;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                    b33Var.V();
                    break;
                } else {
                    List list3 = bcVar != null ? bcVar.e : null;
                    if (list3 == null) {
                        list3 = ge2.X;
                    }
                    a66.h(list3, str, 0, rw.Y(1036768047, new qc(bcVar, h13Var, list, context, str2, list2, this.Y, b66Var, dcVar, mdVar), b33Var), b33Var, 3072, 4);
                    break;
                }
            default:
                yz7 yz7Var = (yz7) obj13;
                final aj0 aj0Var = (aj0) obj12;
                pj8 pj8Var = (pj8) obj11;
                zq5 zq5Var = (zq5) obj10;
                zq5 zq5Var2 = (zq5) obj9;
                pj8 pj8Var2 = (pj8) obj8;
                final zq5 zq5Var3 = (zq5) obj7;
                final pj8 pj8Var3 = (pj8) obj6;
                final zq5 zq5Var4 = (zq5) obj5;
                final pj8 pj8Var4 = (pj8) obj4;
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    b33Var2.V();
                    break;
                } else {
                    am7.j(Integer.valueOf(R.string.look_group_theme), 0.0f, rw.Y(-520646897, new kx3(yz7Var, aj0Var, pj8Var, zq5Var, zq5Var2, pj8Var2), b33Var2), b33Var2, 384);
                    Integer numValueOf = Integer.valueOf(R.string.settings_sec_app_icon);
                    final Object[] objArr2 = objArr == true ? 1 : 0;
                    am7.j(numValueOf, 0.0f, rw.Y(-1002913466, new v13() { // from class: xy4
                        @Override // defpackage.v13
                        public final Object l(Object obj14, Object obj15) {
                            Object next;
                            byte b3 = objArr2;
                            dj9 dj9Var2 = dj9.a;
                            zh0 zh0Var = kf1.a;
                            pj8 pj8Var5 = pj8Var3;
                            zq5 zq5Var5 = zq5Var3;
                            switch (b3) {
                                case 0:
                                    lf1 lf1Var3 = (lf1) obj14;
                                    int iIntValue3 = ((Integer) obj15).intValue();
                                    b33 b33Var3 = (b33) lf1Var3;
                                    if (!b33Var3.S(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                        b33Var3.V();
                                        break;
                                    } else {
                                        String strI = un9.i(R.string.look_app_icon, b33Var3);
                                        e86 e86Var = di3.a;
                                        hl3 hl3VarF = wl1.f(null, "apps");
                                        Object objP = b33Var3.P();
                                        if (objP == zh0Var) {
                                            objP = new yv4(zq5Var5, (byte) 4);
                                            b33Var3.k0(objP);
                                        }
                                        f13 f13Var = (f13) objP;
                                        List list4 = p64.a;
                                        String str3 = (String) pj8Var5.getValue();
                                        str3.getClass();
                                        List list5 = p64.a;
                                        Iterator it = list5.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                next = it.next();
                                                if (((o64) next).a.equals(str3)) {
                                                }
                                            } else {
                                                next = null;
                                            }
                                        }
                                        o64 o64Var = (o64) next;
                                        if (o64Var == null) {
                                            o64Var = (o64) i81.J0(list5);
                                        }
                                        am7.i(strI, null, hl3VarF, false, f13Var, un9.i(o64Var.c, b33Var3), null, null, 0, 0, 0L, false, null, b33Var3, 24576, 0, 65450);
                                        du6 du6Var = cz4.i;
                                        Integer numValueOf2 = Integer.valueOf(R.string.look_dynamic_icon_colors_desc);
                                        e86 e86Var2 = di3.a;
                                        am7.m(aj0Var, du6Var, R.string.look_dynamic_icon_colors, numValueOf2, wl1.f(null, "palette"), false, false, null, false, null, b33Var3, 0, 8160);
                                        break;
                                    }
                                default:
                                    lf1 lf1Var4 = (lf1) obj14;
                                    int iIntValue4 = ((Integer) obj15).intValue();
                                    b33 b33Var4 = (b33) lf1Var4;
                                    if (!b33Var4.S(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                                        b33Var4.V();
                                        break;
                                    } else {
                                        du6 du6Var2 = cz4.p;
                                        ArrayList arrayList = new ArrayList();
                                        Iterator it2 = ph6.h0.iterator();
                                        while (it2.hasNext()) {
                                            Object next2 = it2.next();
                                            if (((ph6) next2) != ph6.Y || Build.VERSION.SDK_INT >= 31) {
                                                arrayList.add(next2);
                                            }
                                        }
                                        rf4 rf4Var = new rf4((byte) 11);
                                        hl3 hl3VarK = l80.K(null, "gradient");
                                        aj0 aj0Var2 = aj0Var;
                                        am7.c(aj0Var2, du6Var2, R.string.look_player_background, arrayList, rf4Var, hl3VarK, false, false, null, null, b33Var4, 0, 4032);
                                        am7.m(aj0Var2, cz4.q, R.string.look_hide_thumbnail, Integer.valueOf(R.string.look_hide_thumbnail_desc), l80.K(null, "hide_image"), false, false, null, false, null, b33Var4, 0, 8160);
                                        am7.m(aj0Var2, cz4.r, R.string.look_full_cover, null, l80.K(null, "fullscreen"), false, false, null, false, null, b33Var4, 0, 8168);
                                        am7.m(aj0Var2, cz4.s, R.string.look_crop_art, Integer.valueOf(R.string.look_crop_art_desc), l80.K(null, "crop"), false, false, null, false, null, b33Var4, 0, 8160);
                                        am7.c(aj0Var2, cz4.t, R.string.look_button_colors, qh6.Z, new rf4((byte) 12), l80.K(null, "palette"), false, false, null, null, b33Var4, 0, 4032);
                                        String strI2 = un9.i(R.string.look_slider_style, b33Var4);
                                        hl3 hl3VarK2 = l80.K(null, "equalizer");
                                        Object objP2 = b33Var4.P();
                                        if (objP2 == zh0Var) {
                                            objP2 = new yv4(zq5Var5, (byte) 6);
                                            b33Var4.k0(objP2);
                                        }
                                        zy4 zy4Var = zy4.a;
                                        am7.i(strI2, null, hl3VarK2, false, (f13) objP2, un9.i(zy4.b((j78) pj8Var5.getValue()), b33Var4), null, null, 0, 0, 0L, false, null, b33Var4, 24576, 0, 65450);
                                        am7.m(aj0Var2, cz4.v, R.string.look_swipe_song, null, l80.K(null, "swipe"), false, false, null, false, null, b33Var4, 0, 8168);
                                        oz.d(aj0Var2, b33Var4, 48);
                                        break;
                                    }
                                    break;
                            }
                            return dj9Var2;
                        }
                    }, b33Var2), b33Var2, 384);
                    am7.j(Integer.valueOf(R.string.settings_sec_navigation), 0.0f, rw.Y(-300978873, new lh(this.Y, aj0Var, (byte) 7), b33Var2), b33Var2, 384);
                    am7.j(Integer.valueOf(R.string.look_group_player), 0.0f, rw.Y(400955720, new v13() { // from class: xy4
                        @Override // defpackage.v13
                        public final Object l(Object obj14, Object obj15) {
                            Object next;
                            byte b3 = b2;
                            dj9 dj9Var2 = dj9.a;
                            zh0 zh0Var = kf1.a;
                            pj8 pj8Var5 = pj8Var4;
                            zq5 zq5Var5 = zq5Var4;
                            switch (b3) {
                                case 0:
                                    lf1 lf1Var3 = (lf1) obj14;
                                    int iIntValue3 = ((Integer) obj15).intValue();
                                    b33 b33Var3 = (b33) lf1Var3;
                                    if (!b33Var3.S(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                        b33Var3.V();
                                        break;
                                    } else {
                                        String strI = un9.i(R.string.look_app_icon, b33Var3);
                                        e86 e86Var = di3.a;
                                        hl3 hl3VarF = wl1.f(null, "apps");
                                        Object objP = b33Var3.P();
                                        if (objP == zh0Var) {
                                            objP = new yv4(zq5Var5, (byte) 4);
                                            b33Var3.k0(objP);
                                        }
                                        f13 f13Var = (f13) objP;
                                        List list4 = p64.a;
                                        String str3 = (String) pj8Var5.getValue();
                                        str3.getClass();
                                        List list5 = p64.a;
                                        Iterator it = list5.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                next = it.next();
                                                if (((o64) next).a.equals(str3)) {
                                                }
                                            } else {
                                                next = null;
                                            }
                                        }
                                        o64 o64Var = (o64) next;
                                        if (o64Var == null) {
                                            o64Var = (o64) i81.J0(list5);
                                        }
                                        am7.i(strI, null, hl3VarF, false, f13Var, un9.i(o64Var.c, b33Var3), null, null, 0, 0, 0L, false, null, b33Var3, 24576, 0, 65450);
                                        du6 du6Var = cz4.i;
                                        Integer numValueOf2 = Integer.valueOf(R.string.look_dynamic_icon_colors_desc);
                                        e86 e86Var2 = di3.a;
                                        am7.m(aj0Var, du6Var, R.string.look_dynamic_icon_colors, numValueOf2, wl1.f(null, "palette"), false, false, null, false, null, b33Var3, 0, 8160);
                                        break;
                                    }
                                default:
                                    lf1 lf1Var4 = (lf1) obj14;
                                    int iIntValue4 = ((Integer) obj15).intValue();
                                    b33 b33Var4 = (b33) lf1Var4;
                                    if (!b33Var4.S(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                                        b33Var4.V();
                                        break;
                                    } else {
                                        du6 du6Var2 = cz4.p;
                                        ArrayList arrayList = new ArrayList();
                                        Iterator it2 = ph6.h0.iterator();
                                        while (it2.hasNext()) {
                                            Object next2 = it2.next();
                                            if (((ph6) next2) != ph6.Y || Build.VERSION.SDK_INT >= 31) {
                                                arrayList.add(next2);
                                            }
                                        }
                                        rf4 rf4Var = new rf4((byte) 11);
                                        hl3 hl3VarK = l80.K(null, "gradient");
                                        aj0 aj0Var2 = aj0Var;
                                        am7.c(aj0Var2, du6Var2, R.string.look_player_background, arrayList, rf4Var, hl3VarK, false, false, null, null, b33Var4, 0, 4032);
                                        am7.m(aj0Var2, cz4.q, R.string.look_hide_thumbnail, Integer.valueOf(R.string.look_hide_thumbnail_desc), l80.K(null, "hide_image"), false, false, null, false, null, b33Var4, 0, 8160);
                                        am7.m(aj0Var2, cz4.r, R.string.look_full_cover, null, l80.K(null, "fullscreen"), false, false, null, false, null, b33Var4, 0, 8168);
                                        am7.m(aj0Var2, cz4.s, R.string.look_crop_art, Integer.valueOf(R.string.look_crop_art_desc), l80.K(null, "crop"), false, false, null, false, null, b33Var4, 0, 8160);
                                        am7.c(aj0Var2, cz4.t, R.string.look_button_colors, qh6.Z, new rf4((byte) 12), l80.K(null, "palette"), false, false, null, null, b33Var4, 0, 4032);
                                        String strI2 = un9.i(R.string.look_slider_style, b33Var4);
                                        hl3 hl3VarK2 = l80.K(null, "equalizer");
                                        Object objP2 = b33Var4.P();
                                        if (objP2 == zh0Var) {
                                            objP2 = new yv4(zq5Var5, (byte) 6);
                                            b33Var4.k0(objP2);
                                        }
                                        zy4 zy4Var = zy4.a;
                                        am7.i(strI2, null, hl3VarK2, false, (f13) objP2, un9.i(zy4.b((j78) pj8Var5.getValue()), b33Var4), null, null, 0, 0, 0L, false, null, b33Var4, 24576, 0, 65450);
                                        am7.m(aj0Var2, cz4.v, R.string.look_swipe_song, null, l80.K(null, "swipe"), false, false, null, false, null, b33Var4, 0, 8168);
                                        oz.d(aj0Var2, b33Var4, 48);
                                        break;
                                    }
                                    break;
                            }
                            return dj9Var2;
                        }
                    }, b33Var2), b33Var2, 384);
                    am7.j(Integer.valueOf(R.string.look_group_mini), 0.0f, rw.Y(1102890313, new pt0(aj0Var, (byte) 5), b33Var2), b33Var2, 384);
                    d6.j(b33Var2, l68.h(il5.b, 12.0f));
                    break;
                }
        }
        return dj9Var;
    }

    public /* synthetic */ jc(yz7 yz7Var, aj0 aj0Var, pj8 pj8Var, zq5 zq5Var, zq5 zq5Var2, pj8 pj8Var2, zq5 zq5Var3, pj8 pj8Var3, boolean z, zq5 zq5Var4, pj8 pj8Var4) {
        this.Z = yz7Var;
        this.h0 = aj0Var;
        this.i0 = pj8Var;
        this.j0 = zq5Var;
        this.k0 = zq5Var2;
        this.l0 = pj8Var2;
        this.m0 = zq5Var3;
        this.n0 = pj8Var3;
        this.Y = z;
        this.o0 = zq5Var4;
        this.p0 = pj8Var4;
    }
}
