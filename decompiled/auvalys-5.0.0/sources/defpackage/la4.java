package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.view.View;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class la4 implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;

    public /* synthetic */ la4(v13 v13Var, wj1 wj1Var, x13 x13Var, f13 f13Var) {
        this.X = (byte) 4;
        this.Y = v13Var;
        this.Z = wj1Var;
        this.h0 = x13Var;
        this.i0 = f13Var;
    }

    private final Object e(Object obj, Object obj2, Object obj3) {
        f13 f13Var = (f13) this.Y;
        Context context = (Context) this.Z;
        String str = (String) this.h0;
        String str2 = (String) this.i0;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((la1) obj).getClass();
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
            hl3 hl3Var = cd4.a;
            hl3 hl3VarK = cd4.k();
            String strI = un9.i(R.string.menus_share, b33Var);
            boolean zG = b33Var.g(f13Var) | b33Var.i(context) | b33Var.g(str) | b33Var.g(str2);
            Object objP = b33Var.P();
            if (zG || objP == kf1.a) {
                zy3 zy3Var = new zy3(f13Var, context, str, str2, (byte) 2);
                b33Var.k0(zy3Var);
                objP = zy3Var;
            }
            kz7.p(hl3VarK, strI, null, false, 0L, null, null, false, (f13) objP, b33Var, 0, 508);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object g(Object obj, Object obj2, Object obj3) {
        List list = (List) this.Y;
        x13 x13Var = (x13) this.Z;
        h13 h13Var = (h13) this.i0;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((fl7) obj).getClass();
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
            for (Object obj4 : list) {
                String str = (String) x13Var.d(obj4, b33Var, 0);
                boolean zO0 = tt3.o0(obj4, this.h0);
                boolean zG = b33Var.g(h13Var) | b33Var.i(obj4);
                Object objP = b33Var.P();
                if (zG || objP == kf1.a) {
                    objP = new p22((byte) 2, h13Var, obj4);
                    b33Var.k0(objP);
                }
                gf8.B(str, zO0, null, (f13) objP, b33Var, 0);
            }
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object h(Object obj, Object obj2, Object obj3) {
        v13 v13Var;
        boolean z;
        h69 h69Var = (h69) this.Y;
        b89 b89Var = (b89) this.Z;
        k76 k76Var = (k76) this.h0;
        String str = (String) this.i0;
        v13 v13Var2 = (v13) obj;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        v13Var2.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((b33) lf1Var).i(v13Var2) ? 4 : 2;
        }
        int i = iIntValue;
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(i & 1, (i & 19) != 18)) {
            b85 b85VarC = de0.c(t.m0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, il5.b);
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
            nl8.B(b33Var, t.M0, ll5VarB);
            if (h69Var.a.Y.length() == 0) {
                b33Var.b0(1699118269);
                long jC = p81.c(k76Var.f, 0.7f);
                v13Var = v13Var2;
                z = false;
                z69.b(str, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89.a(b89Var, jC, 0L, null, null, null, null, 0L, null, 0, 0L, null, 0, 16777214), b33Var, 0, 24960, 110590);
                b33Var = b33Var;
            } else {
                v13Var = v13Var2;
                z = false;
                b33Var.b0(1699227823);
            }
            b33Var.q(z);
            v13Var.l(b33Var, Integer.valueOf(i & 14));
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object i(Object obj, Object obj2, Object obj3) {
        wp7 wp7Var = (wp7) this.Y;
        zq5 zq5Var = (zq5) this.i0;
        zq5 zq5Var2 = (zq5) this.Z;
        pj8 pj8Var = (pj8) this.h0;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((la1) obj).getClass();
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
            String strI = un9.i(R.string.live_menu_rules, b33Var);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = new q71(zq5Var, zq5Var2, (byte) 14);
                b33Var.k0(objP);
            }
            e86 e86Var = di3.a;
            qv3.a(strI, (f13) objP, wl1.f(null, "info"), null, null, false, false, false, 0L, null, null, null, b33Var, 48, 0, 4088);
            hb8 hb8Var = (hb8) pj8Var.getValue();
            if (hb8Var == null || !hb8Var.a()) {
                b33Var.b0(-1305444464);
            } else {
                b33Var.b0(1897546733);
                String strI2 = un9.i(R.string.live_menu_reports, b33Var);
                boolean zI = b33Var.i(wp7Var);
                Object objP2 = b33Var.P();
                if (zI || objP2 == zh0Var) {
                    objP2 = new u8(wp7Var, zq5Var, (byte) 3);
                    b33Var.k0(objP2);
                }
                qv3.a(strI2, (f13) objP2, wl1.f(null, "security"), null, null, false, false, false, 0L, null, null, null, b33Var, 0, 0, 4088);
            }
            b33Var.q(false);
            hb8 hb8Var2 = (hb8) pj8Var.getValue();
            if (hb8Var2 == null || !hb8Var2.a()) {
                b33Var.b0(-1305217296);
            } else {
                b33Var.b0(1897553255);
                String strI3 = un9.i(R.string.crash_admin_title, b33Var);
                boolean zI2 = b33Var.i(wp7Var);
                Object objP3 = b33Var.P();
                if (zI2 || objP3 == zh0Var) {
                    objP3 = new u8(wp7Var, zq5Var, (byte) 4);
                    b33Var.k0(objP3);
                }
                qv3.a(strI3, (f13) objP3, wl1.f(null, "bug"), null, null, false, false, false, 0L, null, null, null, b33Var, 0, 0, 4088);
            }
            b33Var.q(false);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object o(Object obj, Object obj2, Object obj3) {
        js4 js4Var = (js4) this.Y;
        String str = (String) this.Z;
        Context context = (Context) this.h0;
        f13 f13Var = (f13) this.i0;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((la1) obj).getClass();
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
            il5 il5Var = il5.b;
            ll5 ll5VarJ0 = rr5.j0(l68.f(il5Var, 1.0f), 0.0f, 4.0f, 0.0f, 20.0f, 5);
            ka1 ka1VarA = ia1.a(rw.e, t.w0, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarJ0);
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
            String strI = un9.i(R.string.live_invite_title, b33Var);
            rb2 rb2Var = i89.b;
            b89 b89Var = ((dh9) b33Var.k(rb2Var)).b;
            rb2 rb2Var2 = i89.a;
            byte b = 2;
            z69.b(strI, rr5.h0(l68.f(il5Var, 1.0f), 20.0f, 0.0f, 2), ((k76) b33Var.k(rb2Var2)).e, 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, b89Var, b33Var, 48, 0, 130040);
            d6.j(b33Var, l68.h(il5Var, 18.0f));
            String strN = js4Var.b;
            strN.getClass();
            if (strN.length() == 8) {
                strN = u06.n(strN.substring(0, 4), " ", strN.substring(4));
            }
            z69.b(strN, null, ((k76) b33Var.k(rb2Var2)).e, 0L, null, 0L, null, 0L, 0, false, 1, 0, b89.a(((dh9) b33Var.k(rb2Var)).m, 0L, hk8.h(40), null, null, null, "tnum", hk8.h(2), null, 0, hk8.h(46), null, 0, 16645949), b33Var, 0, 24576, 114682);
            d6.j(b33Var, l68.h(il5Var, 18.0f));
            l80.k(str, l68.m(il5Var, 208.0f), b33Var, 48);
            String strK = wl1.k(22.0f, R.string.temu_invite_share, b33Var, b33Var, il5Var);
            ll5 ll5VarH0 = rr5.h0(il5Var, 20.0f, 0.0f, 2);
            boolean zI = b33Var.i(context) | b33Var.g(str);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (zI || objP == zh0Var) {
                objP = new ru(context, str, b);
                b33Var.k0(objP);
            }
            l80.o(strK, false, false, ll5VarH0, (f13) objP, b33Var, 3072, 6);
            String strK2 = wl1.k(10.0f, R.string.temu_invite_copy, b33Var, b33Var, il5Var);
            ll5 ll5VarH02 = rr5.h0(l68.f(il5Var, 1.0f), 20.0f, 0.0f, 2);
            e86 e86Var = di3.a;
            hl3 hl3VarF = wl1.f(null, "copy");
            boolean zI2 = b33Var.i(context) | b33Var.i(js4Var);
            Object objP2 = b33Var.P();
            if (zI2 || objP2 == zh0Var) {
                objP2 = new ra4(context, js4Var, (byte) 16);
                b33Var.k0(objP2);
            }
            n62.e(strK2, ll5VarH02, hl3VarF, 52.0f, (f13) objP2, b33Var, 24624, 8);
            String strK3 = wl1.k(10.0f, R.string.live_chat_invite_to_global, b33Var, b33Var, il5Var);
            ll5 ll5VarH03 = rr5.h0(l68.f(il5Var, 1.0f), 20.0f, 0.0f, 2);
            sw8 sw8Var = dp4.a;
            hl3 hl3VarA = dp4.a();
            boolean zI3 = b33Var.i(context) | b33Var.g(f13Var);
            Object objP3 = b33Var.P();
            if (zI3 || objP3 == zh0Var) {
                objP3 = new ra4(context, f13Var, (byte) 17);
                b33Var.k0(objP3);
            }
            n62.e(strK3, ll5VarH03, hl3VarA, 52.0f, (f13) objP3, b33Var, 24624, 8);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object p(Object obj, Object obj2, Object obj3) {
        String str = (String) this.Y;
        String str2 = (String) this.Z;
        List list = (List) this.h0;
        zq5 zq5Var = (zq5) this.i0;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((o94) obj).getClass();
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
            bu buVar = (bu) zq5Var.getValue();
            st3.h(buVar != null ? buVar.c : null, str, true, str2, r55.Y(un9.h(R.plurals.library_n_songs, list.size(), new Object[]{Integer.valueOf(list.size())}, b33Var)), b33Var, 384);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object q(Object obj, Object obj2, Object obj3) {
        int i;
        k76 k76Var = (k76) this.Y;
        aj0 aj0Var = (aj0) this.Z;
        f13 f13Var = (f13) this.h0;
        pj8 pj8Var = (pj8) this.i0;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((la1) obj).getClass();
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
            Iterator it = qi9.h0.iterator();
            while (it.hasNext()) {
                qi9 qi9Var = (qi9) it.next();
                zy4 zy4Var = zy4.a;
                qi9Var.getClass();
                switch (qi9Var.ordinal()) {
                    case 0:
                        i = R.string.look_density_large;
                        break;
                    case 1:
                        i = R.string.look_density_slightly_large;
                        break;
                    case 2:
                        i = R.string.look_density_native;
                        break;
                    case 3:
                        i = R.string.look_density_slightly_compact;
                        break;
                    case 4:
                        i = R.string.look_density_compact;
                        break;
                    case 5:
                        i = R.string.look_density_very_compact;
                        break;
                    case 6:
                        i = R.string.look_density_ultra_compact;
                        break;
                    default:
                        k91.d();
                        return null;
                }
                String strI = un9.i(i, b33Var);
                b89 b89VarA = b89.a(am7.q(b33Var), 0L, 0L, qi9Var == ((qi9) pj8Var.getValue()) ? ax2.l0 : ax2.i0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211);
                long j = qi9Var == ((qi9) pj8Var.getValue()) ? k76Var.h : k76Var.e;
                ll5 ll5VarB = rr5.B(l68.f(il5.b, 1.0f), hk7.b(8.0f));
                boolean zI = b33Var.i(aj0Var) | b33Var.e(qi9Var.ordinal()) | b33Var.g(f13Var);
                Object objP = b33Var.P();
                if (zI || objP == kf1.a) {
                    objP = new wz3(aj0Var, qi9Var, f13Var, (byte) 17);
                    b33Var.k0(objP);
                }
                z69.b(strI, rr5.h0(eh9.Z(ll5VarB, false, null, null, (f13) objP, 15), 0.0f, 12.0f, 1), j, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89VarA, b33Var, 0, 0, 131064);
            }
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object r(Object obj, Object obj2, Object obj3) {
        final b66 b66Var = (b66) this.Y;
        final f13 f13Var = (f13) this.Z;
        final f13 f13Var2 = (f13) this.h0;
        final zq5 zq5Var = (zq5) this.i0;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((la1) obj).getClass();
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
            String strI = un9.i(R.string.pages_play, b33Var);
            boolean zI = b33Var.i(b66Var) | b33Var.g(f13Var) | b33Var.g(f13Var2);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (zI || objP == zh0Var) {
                final byte b = 0;
                objP = new f13() { // from class: q56
                    @Override // defpackage.f13
                    public final Object a() throws Resources.NotFoundException {
                        byte b2 = b;
                        dj9 dj9Var = dj9.a;
                        zq5 zq5Var2 = zq5Var;
                        f13 f13Var3 = f13Var2;
                        f13 f13Var4 = f13Var;
                        b66 b66Var2 = b66Var;
                        switch (b2) {
                            case 0:
                                zq5Var2.setValue(Boolean.FALSE);
                                b66.b(b66Var2, (List) f13Var4.a(), 0, 6);
                                f13Var3.a();
                                break;
                            case 1:
                                zq5Var2.setValue(Boolean.FALSE);
                                b66.b(b66Var2, (List) f13Var4.a(), 0, 2);
                                f13Var3.a();
                                break;
                            case 2:
                                zq5Var2.setValue(Boolean.FALSE);
                                List list = (List) f13Var4.a();
                                b66Var2.getClass();
                                list.getClass();
                                if (!list.isEmpty()) {
                                    th6 th6Var = b66Var2.c;
                                    if (th6Var == null) {
                                        c75 c75Var = new c75(list);
                                        l0 l0Var = b66Var2.d.c;
                                        Iterator it = c75Var.iterator();
                                        while (true) {
                                            ListIterator listIterator = (ListIterator) ((xh7) it).Y;
                                            if (listIterator.hasPrevious()) {
                                                l0Var.b(listIterator.previous());
                                            }
                                        }
                                    } else {
                                        b66Var2.d(th6Var, new kc(list, (byte) 4));
                                    }
                                    Context context = b66Var2.a;
                                    String quantityString = context.getResources().getQuantityString(R.plurals.pages_msg_play_next, list.size(), Integer.valueOf(list.size()));
                                    quantityString.getClass();
                                    x32.Q(context, quantityString);
                                }
                                f13Var3.a();
                                break;
                            default:
                                zq5Var2.setValue(Boolean.FALSE);
                                List list2 = (List) f13Var4.a();
                                b66Var2.getClass();
                                list2.getClass();
                                if (!list2.isEmpty()) {
                                    th6 th6Var2 = b66Var2.c;
                                    if (th6Var2 == null) {
                                        l0 l0Var2 = b66Var2.d.d;
                                        Iterator it2 = list2.iterator();
                                        while (it2.hasNext()) {
                                            l0Var2.b(it2.next());
                                        }
                                    } else {
                                        b66Var2.d(th6Var2, new kc(list2, (byte) 3));
                                    }
                                    Context context2 = b66Var2.a;
                                    String quantityString2 = context2.getResources().getQuantityString(R.plurals.pages_msg_queue, list2.size(), Integer.valueOf(list2.size()));
                                    quantityString2.getClass();
                                    x32.Q(context2, quantityString2);
                                }
                                f13Var3.a();
                                break;
                        }
                        return dj9Var;
                    }
                };
                b33Var.k0(objP);
            }
            gf8.G(strI, (f13) objP, null, false, b33Var, 0, 28);
            String strI2 = un9.i(R.string.pages_shuffle, b33Var);
            boolean zI2 = b33Var.i(b66Var) | b33Var.g(f13Var) | b33Var.g(f13Var2);
            Object objP2 = b33Var.P();
            if (zI2 || objP2 == zh0Var) {
                final byte b2 = 1;
                objP2 = new f13() { // from class: q56
                    @Override // defpackage.f13
                    public final Object a() throws Resources.NotFoundException {
                        byte b22 = b2;
                        dj9 dj9Var = dj9.a;
                        zq5 zq5Var2 = zq5Var;
                        f13 f13Var3 = f13Var2;
                        f13 f13Var4 = f13Var;
                        b66 b66Var2 = b66Var;
                        switch (b22) {
                            case 0:
                                zq5Var2.setValue(Boolean.FALSE);
                                b66.b(b66Var2, (List) f13Var4.a(), 0, 6);
                                f13Var3.a();
                                break;
                            case 1:
                                zq5Var2.setValue(Boolean.FALSE);
                                b66.b(b66Var2, (List) f13Var4.a(), 0, 2);
                                f13Var3.a();
                                break;
                            case 2:
                                zq5Var2.setValue(Boolean.FALSE);
                                List list = (List) f13Var4.a();
                                b66Var2.getClass();
                                list.getClass();
                                if (!list.isEmpty()) {
                                    th6 th6Var = b66Var2.c;
                                    if (th6Var == null) {
                                        c75 c75Var = new c75(list);
                                        l0 l0Var = b66Var2.d.c;
                                        Iterator it = c75Var.iterator();
                                        while (true) {
                                            ListIterator listIterator = (ListIterator) ((xh7) it).Y;
                                            if (listIterator.hasPrevious()) {
                                                l0Var.b(listIterator.previous());
                                            }
                                        }
                                    } else {
                                        b66Var2.d(th6Var, new kc(list, (byte) 4));
                                    }
                                    Context context = b66Var2.a;
                                    String quantityString = context.getResources().getQuantityString(R.plurals.pages_msg_play_next, list.size(), Integer.valueOf(list.size()));
                                    quantityString.getClass();
                                    x32.Q(context, quantityString);
                                }
                                f13Var3.a();
                                break;
                            default:
                                zq5Var2.setValue(Boolean.FALSE);
                                List list2 = (List) f13Var4.a();
                                b66Var2.getClass();
                                list2.getClass();
                                if (!list2.isEmpty()) {
                                    th6 th6Var2 = b66Var2.c;
                                    if (th6Var2 == null) {
                                        l0 l0Var2 = b66Var2.d.d;
                                        Iterator it2 = list2.iterator();
                                        while (it2.hasNext()) {
                                            l0Var2.b(it2.next());
                                        }
                                    } else {
                                        b66Var2.d(th6Var2, new kc(list2, (byte) 3));
                                    }
                                    Context context2 = b66Var2.a;
                                    String quantityString2 = context2.getResources().getQuantityString(R.plurals.pages_msg_queue, list2.size(), Integer.valueOf(list2.size()));
                                    quantityString2.getClass();
                                    x32.Q(context2, quantityString2);
                                }
                                f13Var3.a();
                                break;
                        }
                        return dj9Var;
                    }
                };
                b33Var.k0(objP2);
            }
            gf8.G(strI2, (f13) objP2, null, false, b33Var, 0, 28);
            String strI3 = un9.i(R.string.pages_play_next, b33Var);
            boolean zI3 = b33Var.i(b66Var) | b33Var.g(f13Var) | b33Var.g(f13Var2);
            Object objP3 = b33Var.P();
            if (zI3 || objP3 == zh0Var) {
                final byte b3 = 2;
                objP3 = new f13() { // from class: q56
                    @Override // defpackage.f13
                    public final Object a() throws Resources.NotFoundException {
                        byte b22 = b3;
                        dj9 dj9Var = dj9.a;
                        zq5 zq5Var2 = zq5Var;
                        f13 f13Var3 = f13Var2;
                        f13 f13Var4 = f13Var;
                        b66 b66Var2 = b66Var;
                        switch (b22) {
                            case 0:
                                zq5Var2.setValue(Boolean.FALSE);
                                b66.b(b66Var2, (List) f13Var4.a(), 0, 6);
                                f13Var3.a();
                                break;
                            case 1:
                                zq5Var2.setValue(Boolean.FALSE);
                                b66.b(b66Var2, (List) f13Var4.a(), 0, 2);
                                f13Var3.a();
                                break;
                            case 2:
                                zq5Var2.setValue(Boolean.FALSE);
                                List list = (List) f13Var4.a();
                                b66Var2.getClass();
                                list.getClass();
                                if (!list.isEmpty()) {
                                    th6 th6Var = b66Var2.c;
                                    if (th6Var == null) {
                                        c75 c75Var = new c75(list);
                                        l0 l0Var = b66Var2.d.c;
                                        Iterator it = c75Var.iterator();
                                        while (true) {
                                            ListIterator listIterator = (ListIterator) ((xh7) it).Y;
                                            if (listIterator.hasPrevious()) {
                                                l0Var.b(listIterator.previous());
                                            }
                                        }
                                    } else {
                                        b66Var2.d(th6Var, new kc(list, (byte) 4));
                                    }
                                    Context context = b66Var2.a;
                                    String quantityString = context.getResources().getQuantityString(R.plurals.pages_msg_play_next, list.size(), Integer.valueOf(list.size()));
                                    quantityString.getClass();
                                    x32.Q(context, quantityString);
                                }
                                f13Var3.a();
                                break;
                            default:
                                zq5Var2.setValue(Boolean.FALSE);
                                List list2 = (List) f13Var4.a();
                                b66Var2.getClass();
                                list2.getClass();
                                if (!list2.isEmpty()) {
                                    th6 th6Var2 = b66Var2.c;
                                    if (th6Var2 == null) {
                                        l0 l0Var2 = b66Var2.d.d;
                                        Iterator it2 = list2.iterator();
                                        while (it2.hasNext()) {
                                            l0Var2.b(it2.next());
                                        }
                                    } else {
                                        b66Var2.d(th6Var2, new kc(list2, (byte) 3));
                                    }
                                    Context context2 = b66Var2.a;
                                    String quantityString2 = context2.getResources().getQuantityString(R.plurals.pages_msg_queue, list2.size(), Integer.valueOf(list2.size()));
                                    quantityString2.getClass();
                                    x32.Q(context2, quantityString2);
                                }
                                f13Var3.a();
                                break;
                        }
                        return dj9Var;
                    }
                };
                b33Var.k0(objP3);
            }
            gf8.G(strI3, (f13) objP3, null, false, b33Var, 0, 28);
            String strI4 = un9.i(R.string.pages_add_to_queue, b33Var);
            boolean zI4 = b33Var.i(b66Var) | b33Var.g(f13Var) | b33Var.g(f13Var2);
            Object objP4 = b33Var.P();
            if (zI4 || objP4 == zh0Var) {
                final byte b4 = 3;
                objP4 = new f13() { // from class: q56
                    @Override // defpackage.f13
                    public final Object a() throws Resources.NotFoundException {
                        byte b22 = b4;
                        dj9 dj9Var = dj9.a;
                        zq5 zq5Var2 = zq5Var;
                        f13 f13Var3 = f13Var2;
                        f13 f13Var4 = f13Var;
                        b66 b66Var2 = b66Var;
                        switch (b22) {
                            case 0:
                                zq5Var2.setValue(Boolean.FALSE);
                                b66.b(b66Var2, (List) f13Var4.a(), 0, 6);
                                f13Var3.a();
                                break;
                            case 1:
                                zq5Var2.setValue(Boolean.FALSE);
                                b66.b(b66Var2, (List) f13Var4.a(), 0, 2);
                                f13Var3.a();
                                break;
                            case 2:
                                zq5Var2.setValue(Boolean.FALSE);
                                List list = (List) f13Var4.a();
                                b66Var2.getClass();
                                list.getClass();
                                if (!list.isEmpty()) {
                                    th6 th6Var = b66Var2.c;
                                    if (th6Var == null) {
                                        c75 c75Var = new c75(list);
                                        l0 l0Var = b66Var2.d.c;
                                        Iterator it = c75Var.iterator();
                                        while (true) {
                                            ListIterator listIterator = (ListIterator) ((xh7) it).Y;
                                            if (listIterator.hasPrevious()) {
                                                l0Var.b(listIterator.previous());
                                            }
                                        }
                                    } else {
                                        b66Var2.d(th6Var, new kc(list, (byte) 4));
                                    }
                                    Context context = b66Var2.a;
                                    String quantityString = context.getResources().getQuantityString(R.plurals.pages_msg_play_next, list.size(), Integer.valueOf(list.size()));
                                    quantityString.getClass();
                                    x32.Q(context, quantityString);
                                }
                                f13Var3.a();
                                break;
                            default:
                                zq5Var2.setValue(Boolean.FALSE);
                                List list2 = (List) f13Var4.a();
                                b66Var2.getClass();
                                list2.getClass();
                                if (!list2.isEmpty()) {
                                    th6 th6Var2 = b66Var2.c;
                                    if (th6Var2 == null) {
                                        l0 l0Var2 = b66Var2.d.d;
                                        Iterator it2 = list2.iterator();
                                        while (it2.hasNext()) {
                                            l0Var2.b(it2.next());
                                        }
                                    } else {
                                        b66Var2.d(th6Var2, new kc(list2, (byte) 3));
                                    }
                                    Context context2 = b66Var2.a;
                                    String quantityString2 = context2.getResources().getQuantityString(R.plurals.pages_msg_queue, list2.size(), Integer.valueOf(list2.size()));
                                    quantityString2.getClass();
                                    x32.Q(context2, quantityString2);
                                }
                                f13Var3.a();
                                break;
                        }
                        return dj9Var;
                    }
                };
                b33Var.k0(objP4);
            }
            gf8.G(strI4, (f13) objP4, null, false, b33Var, 0, 28);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object s(Object obj, Object obj2, Object obj3) {
        List<p97> list = (List) this.Y;
        p97 p97Var = (p97) this.Z;
        zq5 zq5Var = (zq5) this.i0;
        zq5 zq5Var2 = (zq5) this.h0;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((o94) obj).getClass();
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
            ll5 ll5VarG0 = rr5.g0(st3.G(eh9.P(0, 54, b33Var, l68.f(il5.b, 1.0f)), st3.E(b33Var), true, false), 16.0f, 10.0f);
            el7 el7VarA = cl7.a(new ys(8.0f, true, new qi0((byte) 6)), t.s0, b33Var, 6);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarG0);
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
            b33Var.b0(-1548301627);
            for (p97 p97Var2 : list) {
                String str = p97Var2.b;
                boolean zO0 = tt3.o0(p97Var2.a, p97Var.a);
                boolean zG = b33Var.g(zq5Var) | b33Var.g(p97Var2);
                Object objP = b33Var.P();
                if (zG || objP == kf1.a) {
                    objP = new i56((Object) p97Var2, (Object) zq5Var, (Object) zq5Var2, (byte) 12);
                    b33Var.k0(objP);
                }
                eh9.w(str, zO0, (f13) objP, b33Var, 0);
            }
            b33Var.q(false);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object t(Object obj, Object obj2, Object obj3) {
        j32 j32Var = (j32) this.Y;
        wp7 wp7Var = (wp7) this.Z;
        ny3 ny3Var = (ny3) this.h0;
        h13 h13Var = (h13) this.i0;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((o94) obj).getClass();
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
            ps7.d(j32Var, wp7Var, ny3Var, h13Var, b33Var, 64);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object u(Object obj, Object obj2, Object obj3) {
        List list = (List) this.Y;
        xu2 xu2Var = (xu2) this.Z;
        wp7 wp7Var = (wp7) this.h0;
        zq5 zq5Var = (zq5) this.i0;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((o94) obj).getClass();
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
            ll5 ll5VarH0 = rr5.h0(il5.b, 16.0f, 0.0f, 2);
            b85 b85VarC = de0.c(t.j0, false);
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
            nl8.B(b33Var, t.O0, b85VarC);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            am7.g(null, rw.Y(2133164901, new kq6((Object) list, (Object) xu2Var, (Object) wp7Var, (Object) zq5Var, (byte) 15), b33Var), b33Var, 48);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object v(Object obj, Object obj2, Object obj3) {
        hl3 hl3VarJ;
        String str = (String) this.Y;
        ArrayList arrayList = (ArrayList) this.Z;
        m28 m28Var = (m28) this.h0;
        f13 f13Var = (f13) this.i0;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((fl7) obj).getClass();
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
            if (str != null) {
                e86 e86Var = di3.a;
                hl3VarJ = wl1.f(null, "check");
            } else {
                hl3 hl3Var = cd4.a;
                hl3VarJ = cd4.j();
            }
            gf8.j(hl3VarJ, un9.i(str != null ? R.string.share_pl_open_saved : R.string.share_pl_save, b33Var), null, 0.0f, 0.0f, (arrayList.isEmpty() || ((Boolean) m28Var.f.getValue()).booleanValue()) ? false : true, f13Var, b33Var, 0, 92);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object w(Object obj, Object obj2, Object obj3) {
        z46 z46Var = (z46) this.Y;
        qk7 qk7Var = (qk7) this.Z;
        ny3 ny3Var = (ny3) this.h0;
        h13 h13Var = (h13) this.i0;
        List list = (List) obj;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        list.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= (iIntValue & 8) == 0 ? ((b33) lf1Var).g(list) : ((b33) lf1Var).i(list) ? 4 : 2;
        }
        boolean z = false;
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 19) != 18)) {
            ll5 ll5VarJ0 = rr5.j0(bi1.O(il5.b, bi1.m), 0.0f, 44.0f, 0.0f, 0.0f, 13);
            boolean zI = b33Var.i(qk7Var);
            if ((iIntValue & 14) == 4 || ((iIntValue & 8) != 0 && b33Var.i(list))) {
                z = true;
            }
            boolean zI2 = zI | z | b33Var.i(ny3Var) | b33Var.g(h13Var);
            Object objP = b33Var.P();
            if (zI2 || objP == kf1.a) {
                kb kbVar = new kb((Object) qk7Var, (Object) list, (Object) ny3Var, (Object) h13Var, (byte) 27);
                b33Var.k0(kbVar);
                objP = kbVar;
            }
            e32.b(ll5VarJ0, null, z46Var, false, null, null, null, false, null, (h13) objP, b33Var, 0, 506);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object x(Object obj, Object obj2, Object obj3) {
        zq5 zq5Var = (zq5) this.i0;
        k76 k76Var = (k76) this.Y;
        Locale locale = (Locale) this.Z;
        zq5 zq5Var2 = (zq5) this.h0;
        la1 la1Var = (la1) obj;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        la1Var.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((b33) lf1Var).g(la1Var) ? 4 : 2;
        }
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 19) != 18)) {
            List listZ = r55.Z(un9.i(R.string.playback_sleep_schedule_daily, b33Var), un9.i(R.string.playback_sleep_schedule_week, b33Var), un9.i(R.string.playback_sleep_schedule_custom, b33Var));
            int iOrdinal = ((u68) zq5Var.getValue()).a.ordinal();
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = new xq7(zq5Var, (byte) 16);
                b33Var.k0(objP);
            }
            y12.t(listZ, iOrdinal, (h13) objP, b33Var, 384);
            il5 il5Var = il5.b;
            d6.j(b33Var, l68.h(il5Var, 14.0f));
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, il5Var);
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
            a78 a78Var = ((u68) zq5Var.getValue()).a;
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var) {
                objP2 = new fs7((byte) 24);
                b33Var.k0(objP2);
            }
            y76.b(a78Var, null, (h13) objP2, null, "mode", null, rw.Y(-2113242048, new e03(k76Var, locale, zq5Var, zq5Var2, (byte) 2), b33Var), b33Var, 1597824, 42);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object y(Object obj, Object obj2, Object obj3) {
        Object obj4 = (f88) this.Y;
        f88 f88Var = (f88) this.Z;
        Object obj5 = (mn2) this.h0;
        Object obj6 = (String) this.i0;
        v13 v13Var = (v13) obj;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((b33) lf1Var).i(v13Var) ? 4 : 2;
        }
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 19) != 18)) {
            boolean zO0 = tt3.o0(obj4, f88Var);
            hq2 hq2VarG0 = d6.g0(4, b33Var);
            boolean zG = b33Var.g(obj4) | b33Var.i(obj5);
            Object objP = b33Var.P();
            Object obj7 = kf1.a;
            if (zG || objP == obj7) {
                objP = new w78(obj4, obj5, (byte) 1);
                b33Var.k0(objP);
            }
            f13 f13Var = (f13) objP;
            Object objP2 = b33Var.P();
            if (objP2 == obj7) {
                objP2 = rr5.a(!zO0 ? 1.0f : 0.0f);
                b33Var.k0(objP2);
            }
            um umVar = (um) objP2;
            Boolean boolValueOf = Boolean.valueOf(zO0);
            boolean zI = b33Var.i(umVar) | b33Var.h(zO0) | b33Var.i(hq2VarG0) | b33Var.g(f13Var);
            Object objP3 = b33Var.P();
            if (zI || objP3 == obj7) {
                objP3 = new r04(umVar, zO0, hq2VarG0, f13Var, (ek1) null);
                b33Var.k0(objP3);
            }
            mj7.W(b33Var, (v13) objP3, boolValueOf);
            ro roVar = umVar.d;
            Object objG0 = d6.g0(1, b33Var);
            Object objP4 = b33Var.P();
            if (objP4 == obj7) {
                objP4 = rr5.a(zO0 ? 0.8f : 1.0f);
                b33Var.k0(objP4);
            }
            um umVar2 = (um) objP4;
            Boolean boolValueOf2 = Boolean.valueOf(zO0);
            boolean zI2 = b33Var.i(umVar2) | b33Var.h(zO0) | b33Var.i(objG0);
            Object objP5 = b33Var.P();
            if (zI2 || objP5 == obj7) {
                Object s6Var = new s6((Object) umVar2, zO0, objG0, (ek1) null, (byte) 17);
                b33Var.k0(s6Var);
                objP5 = s6Var;
            }
            mj7.W(b33Var, (v13) objP5, boolValueOf2);
            ro roVar2 = umVar2.d;
            ll5 ll5VarD = yd5.D(il5.b, ((Number) roVar2.Y.getValue()).floatValue(), ((Number) roVar2.Y.getValue()).floatValue(), ((Number) roVar.Y.getValue()).floatValue(), 0.0f, 0.0f, null, false, 1048568);
            boolean zH = b33Var.h(zO0) | b33Var.g(obj4) | b33Var.g(obj6);
            Object objP6 = b33Var.P();
            if (zH || objP6 == obj7) {
                objP6 = new yo1(zO0, obj6, obj4, (byte) 10);
                b33Var.k0(objP6);
            }
            ll5 ll5VarB = nw7.b(ll5VarD, false, (h13) objP6);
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
            v13Var.l(b33Var, Integer.valueOf(iIntValue & 14));
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:193:0x04e0  */
    @Override // defpackage.x13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(Object obj, Object obj2, Object obj3) {
        ll5 ll5VarC;
        Object obj4;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        zq5 zq5Var;
        Object kbVar;
        a86 a86Var;
        byte b = this.X;
        il5 il5Var = il5.b;
        byte b2 = 7;
        Object obj5 = kf1.a;
        dj9 dj9Var = dj9.a;
        Object obj6 = this.h0;
        Object obj7 = this.i0;
        Object obj8 = this.Z;
        Object obj9 = this.Y;
        z = false;
        boolean z5 = false;
        int i = 0;
        byte b3 = 1;
        switch (b) {
            case 0:
                xa4 xa4Var = (xa4) obj9;
                ll5 ll5Var = (ll5) obj8;
                ma4 ma4Var = (ma4) obj6;
                zq5 zq5Var2 = (zq5) obj7;
                nn7 nn7Var = (nn7) obj;
                ((Integer) obj3).getClass();
                b33 b33Var = (b33) ((lf1) obj2);
                Object objP = b33Var.P();
                Object obj10 = objP;
                if (objP == obj5) {
                    Object ia4Var = new ia4(nn7Var, new ay3(zq5Var2, b2));
                    b33Var.k0(ia4Var);
                    obj10 = ia4Var;
                }
                ia4 ia4Var2 = (ia4) obj10;
                Object objP2 = b33Var.P();
                Object obj11 = objP2;
                if (objP2 == obj5) {
                    Object uq8Var = new uq8(new ka4(ia4Var2));
                    b33Var.k0(uq8Var);
                    obj11 = uq8Var;
                }
                uq8 uq8Var2 = (uq8) obj11;
                if (xa4Var != null) {
                    b33Var.b0(1743490539);
                    b33Var.b0(887527095);
                    String str = Build.FINGERPRINT;
                    if (str == null || !str.equals("robolectric")) {
                        b33Var.b0(1345729441);
                        View view = (View) b33Var.k(ch.f);
                        boolean zG = b33Var.g(view);
                        Object objP3 = b33Var.P();
                        if (zG || objP3 == obj5) {
                            Object tag = view.getTag(R.id.compose_prefetch_scheduler);
                            Object okVar = tag instanceof tu6 ? (tu6) tag : null;
                            if (okVar == null) {
                                okVar = new ok(view);
                                view.setTag(R.id.compose_prefetch_scheduler, okVar);
                            }
                            objP3 = okVar;
                            b33Var.k0(objP3);
                        }
                        obj4 = (tu6) objP3;
                        z = false;
                        b33Var.q(false);
                    } else {
                        b33Var.b0(1345548711);
                        Object objP4 = b33Var.P();
                        if (objP4 == obj5) {
                            objP4 = new uu6();
                            b33Var.k0(objP4);
                        }
                        obj4 = (uu6) objP4;
                        z = false;
                        b33Var.q(false);
                    }
                    b33Var.q(z);
                    Object[] objArr = {xa4Var, ia4Var2, uq8Var2, obj4};
                    boolean zG2 = b33Var.g(xa4Var) | b33Var.i(ia4Var2) | b33Var.i(uq8Var2) | b33Var.i(obj4);
                    Object objP5 = b33Var.P();
                    if (zG2 || objP5 == obj5) {
                        objP5 = new kb((Object) xa4Var, (Object) ia4Var2, (Object) uq8Var2, obj4, (byte) 13);
                        b33Var.k0(objP5);
                    }
                    mj7.T(objArr, (h13) objP5, b33Var);
                    b33Var.q(false);
                } else {
                    b33Var.b0(1744076749);
                    b33Var.q(false);
                }
                if (xa4Var != null && (ll5VarC = ll5Var.c(new pf9(xa4Var))) != null) {
                    ll5Var = ll5VarC;
                }
                boolean zG3 = b33Var.g(ia4Var2) | b33Var.g(ma4Var);
                Object objP6 = b33Var.P();
                Object obj12 = objP6;
                if (zG3 || objP6 == obj5) {
                    Object cy1Var = new cy1(ia4Var2, ma4Var, (byte) 21);
                    b33Var.k0(cy1Var);
                    obj12 = cy1Var;
                }
                mj7.h0(uq8Var2, ll5Var, (v13) obj12, b33Var, 8);
                return dj9Var;
            case 1:
                r98 r98Var = (r98) obj8;
                pn pnVar = (pn) obj6;
                ce1 ce1Var = (ce1) obj7;
                jo joVar = (jo) obj;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= (iIntValue & 8) == 0 ? ((b33) lf1Var).g(joVar) : ((b33) lf1Var).i(joVar) ? 4 : 2;
                }
                b33 b33Var2 = (b33) lf1Var;
                if (b33Var2.S(iIntValue & 1, (iIntValue & 19) != 18)) {
                    boolean zG4 = b33Var2.g(r98Var) | b33Var2.i(obj9) | b33Var2.i(pnVar);
                    Object objP7 = b33Var2.P();
                    if (zG4 || objP7 == obj5) {
                        objP7 = new s4((Object) r98Var, obj9, (Object) pnVar, (byte) 4);
                        b33Var2.k0(objP7);
                    }
                    mj7.S(joVar, obj9, (h13) objP7, b33Var2);
                    tq5 tq5Var = pnVar.c;
                    joVar.getClass();
                    tq5Var.m(obj9, ((ko) joVar).a);
                    Object objP8 = b33Var2.P();
                    if (objP8 == obj5) {
                        objP8 = new in();
                        b33Var2.k0(objP8);
                    }
                    ce1Var.j((in) objP8, obj9, b33Var2, 0);
                } else {
                    b33Var2.V();
                }
                return dj9Var;
            case 2:
                uv uvVar = (uv) obj9;
                f13 f13Var = (f13) obj8;
                Context context = (Context) obj6;
                String str2 = (String) obj7;
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((fl7) obj).getClass();
                b33 b33Var3 = (b33) lf1Var2;
                if (b33Var3.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    if (uvVar.d) {
                        z2 = false;
                        b33Var3.b0(-454641270);
                    } else {
                        b33Var3.b0(-568859361);
                        hl3 hl3Var = y4a.a;
                        e86 e86Var = di3.a;
                        hl3 hl3VarA = di3.a("link", new rx9(b2));
                        String strI = un9.i(R.string.pages_copy_link, b33Var3);
                        boolean zI = b33Var3.i(context) | b33Var3.g(str2);
                        Object objP9 = b33Var3.P();
                        if (zI || objP9 == obj5) {
                            z2 = false;
                            objP9 = new ru(context, str2, false ? 1 : 0);
                            b33Var3.k0(objP9);
                        } else {
                            z2 = false;
                        }
                        a66.a(hl3VarA, strI, f13Var, (f13) objP9, b33Var3, 0);
                    }
                    b33Var3.q(z2);
                } else {
                    b33Var3.V();
                }
                return dj9Var;
            case 3:
                k94 k94Var = (k94) obj9;
                wp7 wp7Var = (wp7) obj8;
                Context context2 = (Context) obj6;
                pj8 pj8Var = (pj8) obj7;
                x46 x46Var = (x46) obj;
                lf1 lf1Var3 = (lf1) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                x46Var.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= ((b33) lf1Var3).g(x46Var) ? 4 : 2;
                }
                b33 b33Var4 = (b33) lf1Var3;
                if (b33Var4.S(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    List list = (List) pj8Var.getValue();
                    if (list != null) {
                        b33Var4.b0(-1869539420);
                        f73 f73Var = new f73(d72.b(t32.A(b33Var4), 128.0f) ? 152.0f : 104.0f);
                        boolean zI2 = b33Var4.i(list) | b33Var4.i(wp7Var) | b33Var4.i(context2);
                        Object objP10 = b33Var4.P();
                        if (zI2 || objP10 == obj5) {
                            objP10 = new s4((Object) list, (Object) wp7Var, (Object) context2, (byte) 5);
                            b33Var4.k0(objP10);
                        }
                        o32.f(f73Var, null, k94Var, x46Var, null, null, null, false, null, null, (h13) objP10, b33Var4, (iIntValue3 << 9) & 7168, 2034);
                        b33Var4.q(false);
                    } else {
                        b33Var4.b0(-1868554395);
                        b33Var4.q(false);
                    }
                } else {
                    b33Var4.V();
                }
                return dj9Var;
            case 4:
                v13 v13Var = (v13) obj9;
                wj1 wj1Var = (wj1) obj8;
                x13 x13Var = (x13) obj6;
                f13 f13Var2 = (f13) obj7;
                uj1 uj1Var = (uj1) obj;
                lf1 lf1Var4 = (lf1) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= ((b33) lf1Var4).g(uj1Var) ? 4 : 2;
                }
                b33 b33Var5 = (b33) lf1Var4;
                if (b33Var5.S(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                    String str3 = (String) v13Var.l(b33Var5, 0);
                    if (rp8.e0(str3)) {
                        jq3.c("Label must not be blank");
                    }
                    wj1Var.getClass();
                    eh9.a.k(str3, Boolean.TRUE, uj1Var, x13Var, f13Var2, b33Var5, Integer.valueOf((iIntValue4 << 9) & 7168));
                } else {
                    b33Var5.V();
                }
                return dj9Var;
            case 5:
                k76 k76Var = (k76) obj9;
                zq5 zq5Var3 = (zq5) obj7;
                zq5 zq5Var4 = (zq5) obj8;
                zq5 zq5Var5 = (zq5) obj6;
                lf1 lf1Var5 = (lf1) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((fl7) obj).getClass();
                b33 b33Var6 = (b33) lf1Var5;
                if (b33Var6.S(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    hb8 hb8Var = (hb8) zq5Var3.getValue();
                    if (hb8Var == null || !hb8Var.a()) {
                        z3 = false;
                        b33Var6.b0(1178587825);
                    } else {
                        b33Var6.b0(-1070363477);
                        e86 e86Var2 = di3.a;
                        hl3 hl3VarF = wl1.f(null, "share");
                        String strI2 = un9.i(R.string.crash_admin_export, b33Var6);
                        long j = k76Var.e;
                        Object objP11 = b33Var6.P();
                        if (objP11 == obj5) {
                            objP11 = new q71(zq5Var4, zq5Var5, (byte) 2);
                            b33Var6.k0(objP11);
                        }
                        gf8.c(24576, 4, j, b33Var6, (f13) objP11, hl3VarF, strI2, false);
                        z3 = false;
                    }
                    b33Var6.q(z3);
                } else {
                    b33Var6.V();
                }
                return dj9Var;
            case 6:
                im1 im1Var = (im1) obj9;
                bq bqVar = (bq) obj8;
                Long l = (Long) obj6;
                zq5 zq5Var6 = (zq5) obj7;
                lf1 lf1Var6 = (lf1) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var7 = (b33) lf1Var6;
                if (b33Var7.S(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    ll5 ll5VarH0 = rr5.h0(l68.f(il5Var, 1.0f), 0.0f, 12.0f, 1);
                    b85 b85VarC = de0.c(t.n0, false);
                    int iHashCode = Long.hashCode(b33Var7.U);
                    sb6 sb6VarM = b33Var7.m();
                    ll5 ll5VarB = bi1.B(b33Var7, ll5VarH0);
                    ff1.l.getClass();
                    b33Var7.e0();
                    if (b33Var7.T) {
                        b33Var7.l(p74.W0);
                    } else {
                        b33Var7.n0();
                    }
                    nl8.B(b33Var7, t.O0, b85VarC);
                    nl8.B(b33Var7, t.N0, sb6VarM);
                    nl8.B(b33Var7, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var7);
                    nl8.B(b33Var7, t.M0, ll5VarB);
                    if (((Boolean) zq5Var6.getValue()).booleanValue()) {
                        b33Var7.b0(1059743322);
                        r55.g(null, b33Var7, 0);
                        b33Var7.q(false);
                    } else {
                        b33Var7.b0(1059866702);
                        String strI3 = un9.i(R.string.crash_admin_more, b33Var7);
                        boolean zI3 = b33Var7.i(im1Var) | b33Var7.i(bqVar) | b33Var7.g(l);
                        Object objP12 = b33Var7.P();
                        if (zI3 || objP12 == obj5) {
                            Object y40Var = new y40(im1Var, zq5Var6, (Object) bqVar, (Object) l, (byte) 5);
                            b33Var7.k0(y40Var);
                            objP12 = y40Var;
                        }
                        n62.e(strI3, null, null, 0.0f, (f13) objP12, b33Var7, 0, 30);
                        b33Var7.q(false);
                    }
                    b33Var7.q(true);
                } else {
                    b33Var7.V();
                }
                return dj9Var;
            case 7:
                h13 h13Var = (h13) obj9;
                k76 k76Var2 = (k76) obj8;
                x31 x31Var = (x31) obj6;
                a86 a86Var2 = (a86) obj7;
                lf1 lf1Var7 = (lf1) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var8 = (b33) lf1Var7;
                if (b33Var8.S(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    z69.b((String) h13Var.b(Float.valueOf(a86Var2.h())), l68.f(il5Var, 1.0f), k76Var2.f, 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, b89.a(((dh9) b33Var8.k(i89.b)).e, 0L, 0L, ax2.j0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), b33Var8, 48, 0, 130040);
                    d6.j(b33Var8, l68.h(il5Var, 10.0f));
                    float fH = a86Var2.h();
                    Object objP13 = b33Var8.P();
                    if (objP13 == obj5) {
                        objP13 = new m22(a86Var2, (byte) 0);
                        b33Var8.k0(objP13);
                    }
                    rw.b(fH, (h13) objP13, null, x31Var, 0, false, null, 0L, 0L, 0L, b33Var8, 48, 4068);
                } else {
                    b33Var8.V();
                }
                return dj9Var;
            case 8:
                ne1 ne1Var = t.M0;
                ne1 ne1Var2 = t.P0;
                ne1 ne1Var3 = t.N0;
                ne1 ne1Var4 = t.O0;
                zq5 zq5Var7 = (zq5) obj7;
                gh2 gh2Var = (gh2) obj9;
                zq5 zq5Var8 = (zq5) obj8;
                zq5 zq5Var9 = (zq5) obj6;
                lf1 lf1Var8 = (lf1) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                boolean z6 = true;
                lb0 lb0Var = t.v0;
                vs vsVar = rw.e;
                ((o94) obj).getClass();
                b33 b33Var9 = (b33) lf1Var8;
                if (!b33Var9.S(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    b33Var9.V();
                    return dj9Var;
                }
                ll5 ll5VarH = bi1.h(rr5.B(l68.f(rr5.h0(il5Var, 16.0f, 0.0f, 2), 1.0f), hk7.b(24.0f)), ((k76) b33Var9.k(i89.a)).b, oz.z);
                ka1 ka1VarA = ia1.a(vsVar, lb0Var, b33Var9, 0);
                zq5 zq5Var10 = zq5Var9;
                int iHashCode2 = Long.hashCode(b33Var9.U);
                sb6 sb6VarM2 = b33Var9.m();
                ll5 ll5VarB2 = bi1.B(b33Var9, ll5VarH);
                ff1.l.getClass();
                b33Var9.e0();
                boolean z7 = b33Var9.T;
                f13 f13Var3 = p74.W0;
                if (z7) {
                    b33Var9.l(f13Var3);
                } else {
                    b33Var9.n0();
                }
                nl8.B(b33Var9, ne1Var4, ka1VarA);
                nl8.B(b33Var9, ne1Var3, sb6VarM2);
                fo0.t(iHashCode2, b33Var9, ne1Var2, b33Var9);
                nl8.B(b33Var9, ne1Var, ll5VarB2);
                b33Var9.b0(925904454);
                Iterator it = ((yg2) zq5Var7.getValue()).d.iterator();
                while (it.hasNext()) {
                    final gh2 gh2Var2 = (gh2) it.next();
                    if (!((Boolean) zq5Var8.getValue()).booleanValue()) {
                        z4 = false;
                    } else if (tt3.o0(gh2Var != null ? gh2Var.a : null, gh2Var2.a)) {
                        z4 = z6;
                    }
                    ll5 ll5VarF = l68.f(il5Var, 1.0f);
                    boolean zI4 = b33Var9.i(gh2Var2);
                    Object objP14 = b33Var9.P();
                    Object obj13 = objP14;
                    if (zI4 || objP14 == obj5) {
                        final byte b4 = 0;
                        Object obj14 = new f13() { // from class: ai2
                            @Override // defpackage.f13
                            public final Object a() {
                                byte b5 = b4;
                                dj9 dj9Var2 = dj9.a;
                                gh2 gh2Var3 = gh2Var2;
                                switch (b5) {
                                    case 0:
                                        p34 p34Var = kh2.a;
                                        kh2.a(gh2Var3.a);
                                        break;
                                    default:
                                        p34 p34Var2 = kh2.a;
                                        kh2.a(gh2Var3.a);
                                        break;
                                }
                                return dj9Var2;
                            }
                        };
                        b33Var9.k0(obj14);
                        obj13 = obj14;
                    }
                    ll5 ll5VarI0 = rr5.i0(eh9.Z(ll5VarF, false, null, null, (f13) obj13, 15), 4.0f, 2.0f, 4.0f, 2.0f);
                    gh2 gh2Var3 = gh2Var;
                    el7 el7VarA = cl7.a(rw.c, t.t0, b33Var9, 48);
                    int iHashCode3 = Long.hashCode(b33Var9.U);
                    sb6 sb6VarM3 = b33Var9.m();
                    ll5 ll5VarB3 = bi1.B(b33Var9, ll5VarI0);
                    ff1.l.getClass();
                    b33Var9.e0();
                    Iterator it2 = it;
                    if (b33Var9.T) {
                        b33Var9.l(f13Var3);
                    } else {
                        b33Var9.n0();
                    }
                    nl8.B(b33Var9, ne1Var4, el7VarA);
                    nl8.B(b33Var9, ne1Var3, sb6VarM3);
                    fo0.t(iHashCode3, b33Var9, ne1Var2, b33Var9);
                    nl8.B(b33Var9, ne1Var, ll5VarB3);
                    boolean zI5 = b33Var9.i(gh2Var2);
                    Object objP15 = b33Var9.P();
                    Object obj15 = objP15;
                    if (zI5 || objP15 == obj5) {
                        final byte b5 = z6 ? (byte) 1 : (byte) 0;
                        Object obj16 = new f13() { // from class: ai2
                            @Override // defpackage.f13
                            public final Object a() {
                                byte b52 = b5;
                                dj9 dj9Var2 = dj9.a;
                                gh2 gh2Var32 = gh2Var2;
                                switch (b52) {
                                    case 0:
                                        p34 p34Var = kh2.a;
                                        kh2.a(gh2Var32.a);
                                        break;
                                    default:
                                        p34 p34Var2 = kh2.a;
                                        kh2.a(gh2Var32.a);
                                        break;
                                }
                                return dj9Var2;
                            }
                        };
                        b33Var9.k0(obj16);
                        obj15 = obj16;
                    }
                    xz6 xz6Var = i89.a;
                    i52.f(z4, (f13) obj15, null, false, a52.q(((k76) b33Var9.k(xz6Var)).h, b33Var9), b33Var9, 0);
                    ll5 ll5VarH02 = rr5.h0(new e84(1.0f, true), 0.0f, 8.0f, 1);
                    ka1 ka1VarA2 = ia1.a(vsVar, lb0Var, b33Var9, 0);
                    Object obj17 = obj5;
                    int iHashCode4 = Long.hashCode(b33Var9.U);
                    sb6 sb6VarM4 = b33Var9.m();
                    ll5 ll5VarB4 = bi1.B(b33Var9, ll5VarH02);
                    b33Var9.e0();
                    if (b33Var9.T) {
                        b33Var9.l(f13Var3);
                    } else {
                        b33Var9.n0();
                    }
                    nl8.B(b33Var9, ne1Var4, ka1VarA2);
                    nl8.B(b33Var9, ne1Var3, sb6VarM4);
                    fo0.t(iHashCode4, b33Var9, ne1Var2, b33Var9);
                    nl8.B(b33Var9, ne1Var, ll5VarB4);
                    String str4 = gh2Var2.b;
                    List list2 = gh2Var2.d;
                    xz6 xz6Var2 = i89.b;
                    z69.b(str4, null, ((k76) b33Var9.k(xz6Var)).e, 0L, null, 0L, null, 0L, 2, false, 2, 0, b89.a(((dh9) b33Var9.k(xz6Var2)).d, 0L, 0L, z4 ? ax2.l0 : ax2.i0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), b33Var9, 0, 24960, 110586);
                    z69.b(un9.h(R.plurals.sound_eq_bands, list2.size(), new Object[]{Integer.valueOf(list2.size())}, b33Var9), null, ((k76) b33Var9.k(xz6Var)).f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var9.k(xz6Var2)).e, b33Var9, 0, 0, 131066);
                    byte b6 = 1;
                    b33Var9.q(true);
                    boolean zI6 = b33Var9.i(gh2Var2);
                    Object objP16 = b33Var9.P();
                    if (zI6 || objP16 == obj17) {
                        zq5Var = zq5Var10;
                        objP16 = new zh2(gh2Var2, zq5Var, b6);
                        b33Var9.k0(objP16);
                    } else {
                        zq5Var = zq5Var10;
                    }
                    ah.f((f13) objP16, null, false, null, null, null, oz.j, b33Var9, 1572864, 62);
                    b33Var9.q(true);
                    gh2Var = gh2Var3;
                    it = it2;
                    obj5 = obj17;
                    z6 = true;
                    zq5Var10 = zq5Var;
                }
                b33Var9.q(false);
                b33Var9.q(z6);
                return dj9Var;
            case 9:
                f5a f5aVar = (f5a) obj9;
                bj1 bj1Var = (bj1) obj8;
                wp7 wp7Var2 = (wp7) obj6;
                k94 k94Var2 = (k94) obj7;
                x46 x46Var2 = (x46) obj;
                lf1 lf1Var9 = (lf1) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                x46Var2.getClass();
                if ((iIntValue9 & 6) == 0) {
                    iIntValue9 |= ((b33) lf1Var9).g(x46Var2) ? 4 : 2;
                }
                b33 b33Var10 = (b33) lf1Var9;
                if (b33Var10.S(iIntValue9 & 1, (iIntValue9 & 19) != 18)) {
                    e5a e5aVarA = f5aVar.a();
                    boolean zI7 = b33Var10.i(f5aVar);
                    Object objP17 = b33Var10.P();
                    if (zI7 || objP17 == obj5) {
                        objP17 = new r8(f5aVar, (byte) 3);
                        b33Var10.k0(objP17);
                    }
                    r55.v(e5aVarA, (f13) objP17, rw.Y(-241478082, new wl2(x46Var2, b), b33Var10), rw.Y(991797531, new la4((Object) bj1Var, (Object) wp7Var2, (Object) k94Var2, (Object) x46Var2, (byte) 11), b33Var10), b33Var10, 3456, 0);
                } else {
                    b33Var10.V();
                }
                return dj9Var;
            case DictionaryEntry.BASE_FORM /* 10 */:
                bj1 bj1Var2 = (bj1) obj9;
                wb4 wb4Var = (wb4) obj8;
                x46 x46Var3 = (x46) obj6;
                wp7 wp7Var3 = (wp7) obj7;
                lf0 lf0Var = (lf0) obj;
                ((Integer) obj3).getClass();
                lf0Var.getClass();
                b33 b33Var11 = (b33) ((lf1) obj2);
                boolean zG5 = b33Var11.g(lf0Var) | b33Var11.g(bj1Var2);
                Object objP18 = b33Var11.P();
                Object obj18 = objP18;
                if (zG5 || objP18 == obj5) {
                    ArrayList arrayList = lf0Var.b;
                    ArrayList arrayList2 = new ArrayList(j81.r0(arrayList, 10));
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj19 = arrayList.get(i2);
                        i2++;
                        m38 m38Var = (m38) obj19;
                        arrayList2.add(m38.a(m38Var, bj1Var2.a(m38Var.b)));
                    }
                    ArrayList arrayList3 = new ArrayList();
                    int size2 = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj20 = arrayList2.get(i3);
                        i3++;
                        if (!((m38) obj20).b.isEmpty()) {
                            arrayList3.add(obj20);
                        }
                    }
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    int size3 = arrayList3.size();
                    while (i < size3) {
                        Object obj21 = arrayList3.get(i);
                        i++;
                        List<sp5> list3 = ((m38) obj21).b;
                        if (list3 == null || !list3.isEmpty()) {
                            for (sp5 sp5Var : list3) {
                                if (!(sp5Var instanceof oc9) || !((oc9) sp5Var).h) {
                                    arrayList5.add(obj21);
                                }
                            }
                        }
                        arrayList4.add(obj21);
                    }
                    Object objB1 = i81.b1(arrayList5, arrayList4);
                    b33Var11.k0(objB1);
                    obj18 = objB1;
                }
                List list4 = (List) obj18;
                boolean zI8 = b33Var11.i(list4) | b33Var11.i(wp7Var3);
                Object objP19 = b33Var11.P();
                Object obj22 = objP19;
                if (zI8 || objP19 == obj5) {
                    Object t8Var = new t8(b3, wp7Var3, list4);
                    b33Var11.k0(t8Var);
                    obj22 = t8Var;
                }
                e32.b(null, wb4Var, x46Var3, false, null, null, null, false, null, (h13) obj22, b33Var11, 0, 505);
                return dj9Var;
            case DictionaryEntry.READING /* 11 */:
                bj1 bj1Var3 = (bj1) obj9;
                wp7 wp7Var4 = (wp7) obj8;
                k94 k94Var3 = (k94) obj6;
                x46 x46Var4 = (x46) obj7;
                List list5 = (List) obj;
                lf1 lf1Var10 = (lf1) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                list5.getClass();
                if ((iIntValue10 & 6) == 0) {
                    iIntValue10 |= (iIntValue10 & 8) == 0 ? ((b33) lf1Var10).g(list5) : ((b33) lf1Var10).i(list5) ? (byte) 4 : (byte) 2;
                }
                b33 b33Var12 = (b33) lf1Var10;
                if (b33Var12.S(iIntValue10 & 1, (iIntValue10 & 19) != 18)) {
                    if ((iIntValue10 & 14) == 4 || ((iIntValue10 & 8) != 0 && b33Var12.g(list5))) {
                        z5 = true;
                    }
                    boolean zG6 = z5 | b33Var12.g(bj1Var3);
                    Object objP20 = b33Var12.P();
                    if (zG6 != 0 || objP20 == obj5) {
                        objP20 = bj1Var3.a(list5);
                        b33Var12.k0(objP20);
                    }
                    ah.h(wp7Var4, (List) objP20, ge2.X, k94Var3, x46Var4, false, b33Var12, 392, 32);
                } else {
                    b33Var12.V();
                }
                return dj9Var;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                f5a f5aVar2 = (f5a) obj9;
                bj1 bj1Var4 = (bj1) obj8;
                wb4 wb4Var2 = (wb4) obj6;
                wp7 wp7Var5 = (wp7) obj7;
                x46 x46Var5 = (x46) obj;
                lf1 lf1Var11 = (lf1) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                x46Var5.getClass();
                if ((iIntValue11 & 6) == 0) {
                    iIntValue11 |= ((b33) lf1Var11).g(x46Var5) ? 4 : 2;
                }
                b33 b33Var13 = (b33) lf1Var11;
                if (b33Var13.S(iIntValue11 & 1, (iIntValue11 & 19) != 18)) {
                    e5a e5aVarA2 = f5aVar2.a();
                    boolean zI9 = b33Var13.i(f5aVar2);
                    Object objP21 = b33Var13.P();
                    if (zI9 || objP21 == obj5) {
                        objP21 = new r8(f5aVar2, (byte) 2);
                        b33Var13.k0(objP21);
                    }
                    r55.v(e5aVarA2, (f13) objP21, rw.Y(-1256249017, new wl2(x46Var5, b3), b33Var13), rw.Y(-1249175281, new la4((Object) bj1Var4, (Object) wb4Var2, (Object) x46Var5, (Object) wp7Var5, (byte) 10), b33Var13), b33Var13, 3456, 0);
                } else {
                    b33Var13.V();
                }
                return dj9Var;
            case 13:
                float[] fArr = (float[]) obj9;
                a86 a86Var3 = (a86) obj8;
                a86 a86Var4 = (a86) obj6;
                a86 a86Var5 = (a86) obj7;
                lf1 lf1Var12 = (lf1) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                ((ut2) obj).getClass();
                b33 b33Var14 = (b33) lf1Var12;
                if (b33Var14.S(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                    ArrayList arrayList6 = ky3.a;
                    int size4 = arrayList6.size();
                    int i4 = 0;
                    while (i4 < size4) {
                        int i5 = i4 + 1;
                        int iIntValue13 = ((Number) arrayList6.get(i4)).intValue();
                        boolean zI10 = b33Var14.i(fArr);
                        Object objP22 = b33Var14.P();
                        if (zI10 || objP22 == obj5) {
                            a86Var = a86Var4;
                            kbVar = new kb((Object) fArr, (Object) a86Var3, (Object) a86Var, (Object) a86Var5, (byte) 12);
                            b33Var14.k0(kbVar);
                        } else {
                            kbVar = objP22;
                            a86Var = a86Var4;
                        }
                        ky3.n(iIntValue13, (h13) kbVar, b33Var14, 0);
                        a86Var4 = a86Var;
                        i4 = i5;
                    }
                } else {
                    b33Var14.V();
                }
                return dj9Var;
            case 14:
                return e(obj, obj2, obj3);
            case 15:
                return g(obj, obj2, obj3);
            case 16:
                return h(obj, obj2, obj3);
            case 17:
                return i(obj, obj2, obj3);
            case 18:
                return o(obj, obj2, obj3);
            case 19:
                return p(obj, obj2, obj3);
            case 20:
                return q(obj, obj2, obj3);
            case 21:
                return r(obj, obj2, obj3);
            case 22:
                return s(obj, obj2, obj3);
            case 23:
                return t(obj, obj2, obj3);
            case 24:
                return u(obj, obj2, obj3);
            case 25:
                return v(obj, obj2, obj3);
            case 26:
                return w(obj, obj2, obj3);
            case 27:
                return x(obj, obj2, obj3);
            case 28:
                return y(obj, obj2, obj3);
            default:
                List list6 = (List) obj9;
                mb6 mb6Var = (mb6) obj8;
                zq5 zq5Var11 = (zq5) obj7;
                zq5 zq5Var12 = (zq5) obj6;
                lf1 lf1Var13 = (lf1) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var15 = (b33) lf1Var13;
                if (b33Var15.S(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                    ob6 ob6Var = (ob6) zq5Var11.getValue();
                    ArrayList arrayList7 = new ArrayList(j81.r0(list6, 10));
                    Iterator it3 = list6.iterator();
                    while (it3.hasNext()) {
                        arrayList7.add(((mb6) it3.next()).a);
                    }
                    int iIndexOf = list6.indexOf(mb6Var);
                    Object objP23 = b33Var15.P();
                    if (objP23 == obj5) {
                        objP23 = new vb(zq5Var11, zq5Var12, (byte) 7);
                        b33Var15.k0(objP23);
                    }
                    h13 h13Var2 = (h13) objP23;
                    Object objP24 = b33Var15.P();
                    if (objP24 == obj5) {
                        objP24 = new xq7(zq5Var12, (byte) 22);
                        b33Var15.k0(objP24);
                    }
                    hl8.a(ob6Var, arrayList7, iIndexOf, h13Var2, (h13) objP24, b33Var15, 27648);
                } else {
                    b33Var15.V();
                }
                return dj9Var;
        }
    }

    public /* synthetic */ la4(zq5 zq5Var, Object obj, Object obj2, zq5 zq5Var2, byte b) {
        this.X = b;
        this.i0 = zq5Var;
        this.Y = obj;
        this.Z = obj2;
        this.h0 = zq5Var2;
    }

    public /* synthetic */ la4(Object obj, zq5 zq5Var, zq5 zq5Var2, pj8 pj8Var, byte b) {
        this.X = b;
        this.Y = obj;
        this.i0 = zq5Var;
        this.Z = zq5Var2;
        this.h0 = pj8Var;
    }

    public /* synthetic */ la4(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
        this.h0 = obj3;
        this.i0 = obj4;
    }

    public /* synthetic */ la4(List list, Object obj, zq5 zq5Var, zq5 zq5Var2, byte b) {
        this.X = b;
        this.Y = list;
        this.Z = obj;
        this.i0 = zq5Var;
        this.h0 = zq5Var2;
    }
}
