package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.File;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class z6 implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ z6(Context context, zq5 zq5Var, k76 k76Var) {
        this.X = (byte) 19;
        this.Y = context;
        this.h0 = zq5Var;
        this.Z = k76Var;
    }

    private final Object e(Object obj, Object obj2, Object obj3) {
        f13 f13Var = (f13) this.Y;
        String str = (String) this.Z;
        zq5 zq5Var = (zq5) this.h0;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((la1) obj).getClass();
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
            String strI = un9.i(R.string.live_chat_invite_send, b33Var);
            boolean zG = b33Var.g(f13Var);
            Object objP = b33Var.P();
            if (zG || objP == kf1.a) {
                objP = new w40(f13Var, zq5Var, (byte) 4);
                b33Var.k0(objP);
            }
            sw8 sw8Var = dp4.a;
            qv3.a(strI, (f13) objP, dp4.a(), str, null, false, false, false, 0L, null, null, null, b33Var, 0, 0, 4080);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object g(Object obj, Object obj2, Object obj3) {
        k76 k76Var = (k76) this.Z;
        f13 f13Var = (f13) this.Y;
        js4 js4Var = (js4) this.h0;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((o94) obj).getClass();
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = fo0.h(b33Var);
            }
            il5 il5Var = il5.b;
            ll5 ll5VarG0 = rr5.g0(t32.P(bi1.h(rr5.B(l68.f(rr5.g0(il5Var, 20.0f, 4.0f), 1.0f), hk7.b(16.0f)), k76Var.b, oz.z), (aq5) objP, Float.valueOf(0.985f), false, null, f13Var, b33Var, 432, 28), 16.0f, 14.0f);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarG0);
            ff1.l.getClass();
            b33Var.e0();
            boolean z = b33Var.T;
            do3 do3Var = p74.W0;
            if (z) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, el7VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            sw8 sw8Var = dp4.a;
            fi3.a(dp4.a(), null, l68.m(il5Var, 24.0f), k76Var.h, b33Var, 432, 0);
            d6.j(b33Var, l68.o(il5Var, 14.0f));
            e84 e84Var = new e84(1.0f, true);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, e84Var);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, ka1VarA);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            String strI = un9.i(R.string.live_your_room, b33Var);
            rb2 rb2Var = i89.b;
            z69.b(strI, null, k76Var.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(rb2Var)).e, b33Var, 0, 0, 131066);
            String str = js4Var.c;
            List list = js4Var.i;
            z69.b(str, null, k76Var.e, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var.k(rb2Var)).c, b33Var, 0, 24960, 110586);
            b33Var.q(true);
            z69.b(un9.h(R.plurals.live_listeners, list.size(), new Object[]{Integer.valueOf(list.size())}, b33Var), null, k76Var.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(rb2Var)).e, b33Var, 0, 0, 131066);
            d6.j(b33Var, l68.o(il5Var, 6.0f));
            e86 e86Var = di3.a;
            fi3.a(wl1.f(null, "chevron_right"), null, l68.m(il5Var, 20.0f), k76Var.g, b33Var, 432, 0);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object h(Object obj, Object obj2, Object obj3) {
        ne1 ne1Var;
        ne1 ne1Var2;
        js4 js4Var;
        il5 il5Var;
        int i;
        String str;
        String str2;
        String strConcat;
        ne1 ne1Var3 = t.M0;
        ne1 ne1Var4 = t.P0;
        ne1 ne1Var5 = t.N0;
        ne1 ne1Var6 = t.O0;
        List list = (List) this.Z;
        js4 js4Var2 = (js4) this.Y;
        h13 h13Var = (h13) this.h0;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        lb0 lb0Var = t.v0;
        vs vsVar = rw.e;
        ((la1) obj).getClass();
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
            il5 il5Var2 = il5.b;
            ll5 ll5VarJ0 = rr5.j0(l68.f(il5Var2, 1.0f), 0.0f, 4.0f, 0.0f, 16.0f, 5);
            ka1 ka1VarA = ia1.a(vsVar, lb0Var, b33Var, 0);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarJ0);
            ff1.l.getClass();
            b33Var.e0();
            boolean z = b33Var.T;
            f13 f13Var = p74.W0;
            if (z) {
                b33Var.l(f13Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var6, ka1VarA);
            nl8.B(b33Var, ne1Var5, sb6VarM);
            fo0.t(iHashCode, b33Var, ne1Var4, b33Var);
            nl8.B(b33Var, ne1Var3, ll5VarB);
            k02.k(un9.i(R.string.live_host_menu_kick, b33Var), b33Var, 0);
            d6.j(b33Var, l68.h(il5Var2, 8.0f));
            b33Var.b0(1803265500);
            Iterator it = list.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    r55.l0();
                    throw null;
                }
                np4 np4Var = (np4) next;
                String str3 = np4Var.a;
                String str4 = np4Var.c;
                Iterator it2 = it;
                String str5 = np4Var.b;
                int i4 = i2;
                if (tt3.o0(str3, js4Var2.d)) {
                    ne1Var = ne1Var3;
                    ne1Var2 = ne1Var4;
                    js4Var = js4Var2;
                    il5Var = il5Var2;
                    i = i3;
                } else {
                    js4Var = js4Var2;
                    i = i3;
                    ll5 ll5VarH0 = rr5.h0(l68.h(l68.f(il5Var2, 1.0f), 64.0f), 20.0f, 0.0f, 2);
                    el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
                    int iHashCode2 = Long.hashCode(b33Var.U);
                    sb6 sb6VarM2 = b33Var.m();
                    ll5 ll5VarB2 = bi1.B(b33Var, ll5VarH0);
                    ff1.l.getClass();
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(f13Var);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, ne1Var6, el7VarA);
                    nl8.B(b33Var, ne1Var5, sb6VarM2);
                    fo0.t(iHashCode2, b33Var, ne1Var4, b33Var);
                    nl8.B(b33Var, ne1Var3, ll5VarB2);
                    if (rp8.e0(str4)) {
                        str = str5 == null ? "" : str5;
                    } else {
                        str = str4;
                    }
                    if (np4Var.e != null) {
                        b33Var.b0(820040742);
                        str2 = str4;
                        vm9.a(str, np4Var.e, 40.0f, null, null, null, b33Var, 384, 56);
                    } else {
                        str2 = str4;
                        b33Var.b0(820042001);
                        sp8.b(str, a19.a(i4), 40.0f, null, null, null, b33Var, 384, 56);
                    }
                    b33Var.q(false);
                    d6.j(b33Var, l68.o(il5Var2, 14.0f));
                    il5Var = il5Var2;
                    e84 e84Var = new e84(1.0f, true);
                    ka1 ka1VarA2 = ia1.a(vsVar, lb0Var, b33Var, 0);
                    int iHashCode3 = Long.hashCode(b33Var.U);
                    sb6 sb6VarM3 = b33Var.m();
                    ll5 ll5VarB3 = bi1.B(b33Var, e84Var);
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(f13Var);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, ne1Var6, ka1VarA2);
                    nl8.B(b33Var, ne1Var5, sb6VarM3);
                    fo0.t(iHashCode3, b33Var, ne1Var4, b33Var);
                    nl8.B(b33Var, ne1Var3, ll5VarB3);
                    if (rp8.e0(str2)) {
                        strConcat = "@".concat(str5 == null ? "" : str5);
                    } else {
                        strConcat = str2;
                    }
                    xz6 xz6Var = i89.b;
                    b89 b89Var = ((dh9) b33Var.k(xz6Var)).c;
                    xz6 xz6Var2 = i89.a;
                    ne1Var = ne1Var3;
                    ne1Var2 = ne1Var4;
                    z69.b(strConcat, null, ((k76) b33Var.k(xz6Var2)).e, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89Var, b33Var, 0, 24960, 110586);
                    if (str5 == null) {
                        b33Var.b0(-1415791775);
                    } else {
                        b33Var.b0(-1415791774);
                        z69.b("@".concat(str5), null, ((k76) b33Var.k(xz6Var2)).f, 0L, null, 0L, null, 0L, 0, false, 1, 0, ((dh9) b33Var.k(xz6Var)).e, b33Var, 0, 24576, 114682);
                    }
                    b33Var.q(false);
                    b33Var.q(true);
                    String strI = un9.i(R.string.live_kick, b33Var);
                    boolean zG = b33Var.g(h13Var) | b33Var.i(np4Var);
                    Object objP = b33Var.P();
                    if (zG || objP == kf1.a) {
                        objP = new rp4(h13Var, np4Var, (byte) 2);
                        b33Var.k0(objP);
                    }
                    n62.e(strI, null, null, 36.0f, (f13) objP, b33Var, 24576, 14);
                    b33Var.q(true);
                }
                il5Var2 = il5Var;
                it = it2;
                js4Var2 = js4Var;
                i2 = i;
                ne1Var3 = ne1Var;
                ne1Var4 = ne1Var2;
            }
            b33Var.q(false);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object i(Object obj, Object obj2, Object obj3) {
        fk6 fk6Var = (fk6) this.Z;
        pj8 pj8Var = (pj8) this.Y;
        zq5 zq5Var = (zq5) this.h0;
        oe0 oe0Var = (oe0) obj;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        oe0Var.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((b33) lf1Var).g(oe0Var) ? 4 : 2;
        }
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 19) != 18)) {
            if (!fk6Var.f || (fk6Var.d == null && ((List) pj8Var.getValue()).isEmpty())) {
                b33Var.b0(-797084463);
            } else {
                b33Var.b0(-995544843);
                Object objP = b33Var.P();
                if (objP == kf1.a) {
                    objP = new yv4(zq5Var, (byte) 2);
                    b33Var.k0(objP);
                }
                dt1.i(oe0Var, (f13) objP, b33Var, (iIntValue & 14) | 48);
            }
            b33Var.q(false);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object o(Object obj, Object obj2, Object obj3) {
        Context context = (Context) this.Y;
        zq5 zq5Var = (zq5) this.h0;
        k76 k76Var = (k76) this.Z;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((la1) obj).getClass();
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
            g73 g73Var = new g73(4);
            il5 il5Var = il5.b;
            ll5 ll5VarJ = l68.j(il5Var, 0.0f, 380.0f, 1);
            ys ysVar = new ys(14.0f, true, new qi0((byte) 6));
            ys ysVar2 = new ys(8.0f, true, new qi0((byte) 6));
            boolean zI = b33Var.i(context) | b33Var.g(zq5Var) | b33Var.g(k76Var);
            Object objP = b33Var.P();
            if (zI || objP == kf1.a) {
                ox3 ox3Var = new ox3(zq5Var, context, false, k76Var, (byte) 8);
                b33Var.k0(ox3Var);
                objP = ox3Var;
            }
            o32.f(g73Var, ll5VarJ, null, null, ysVar, ysVar2, null, false, null, null, (h13) objP, b33Var, 1769520, 1948);
            z69.b(wl1.k(10.0f, R.string.look_app_icon_note, b33Var, b33Var, il5Var), l68.f(il5Var, 1.0f), k76Var.f, 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, b89.a(((dh9) b33Var.k(i89.b)).e, 0L, 0L, ax2.i0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), b33Var, 48, 0, 130040);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object p(Object obj, Object obj2, Object obj3) {
        bq bqVar = (bq) this.Z;
        pj8 pj8Var = (pj8) this.Y;
        pj8 pj8Var2 = (pj8) this.h0;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((o94) obj).getClass();
        byte b = 16;
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
            ll5 ll5VarJ0 = rr5.j0(l68.f(il5.b, 1.0f), 16.0f, 0.0f, 0.0f, 0.0f, 14);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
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
            nl8.B(b33Var, t.O0, el7VarA);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            tw4 tw4Var = (tw4) pj8Var2.getValue();
            rf4 rf4Var = new rf4(b);
            boolean zBooleanValue = ((Boolean) pj8Var.getValue()).booleanValue();
            boolean zI = b33Var.i(bqVar);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (zI || objP == zh0Var) {
                objP = new t40(bqVar, (byte) 6);
                b33Var.k0(objP);
            }
            h13 h13Var = (h13) objP;
            boolean zI2 = b33Var.i(bqVar) | b33Var.g(pj8Var);
            Object objP2 = b33Var.P();
            if (zI2 || objP2 == zh0Var) {
                objP2 = new ra4(bqVar, pj8Var, (byte) 25);
                b33Var.k0(objP2);
            }
            o42.F(tw4Var, tw4.Z, rf4Var, zBooleanValue, true, h13Var, (f13) objP2, false, null, b33Var, 24576, 384);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object q(Object obj, Object obj2, Object obj3) {
        String str = (String) this.Z;
        sp5 sp5Var = (sp5) this.h0;
        f13 f13Var = (f13) this.Y;
        oe0 oe0Var = (oe0) obj;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        oe0Var.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((b33) lf1Var).g(oe0Var) ? 4 : 2;
        }
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 19) != 18)) {
            gf8.D(str, oe0Var.b(), 12.0f, null, b33Var, 384, 8);
            if (!(sp5Var instanceof bc) || f13Var == null) {
                b33Var.b0(691560418);
            } else {
                b33Var.b0(-531881734);
                gf8.b(oe0Var, f13Var, b33Var, iIntValue & 14);
            }
            b33Var.q(false);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object r(Object obj, Object obj2, Object obj3) {
        List list = (List) this.Z;
        Context context = (Context) this.Y;
        fk6 fk6Var = (fk6) this.h0;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((la1) obj).getClass();
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
            e86 e86Var = di3.a;
            hl3 hl3VarG = wl1.g("queue_music", "queue_music");
            String strI = un9.i(R.string.share_pl_text_list, b33Var);
            boolean z = list != null;
            boolean zI = b33Var.i(context) | b33Var.i(fk6Var) | b33Var.i(list);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (zI || objP == zh0Var) {
                objP = new i56((Object) context, (Object) fk6Var, (Object) list, (byte) 5);
                b33Var.k0(objP);
            }
            kz7.p(hl3VarG, strI, null, z, 0L, null, null, false, (f13) objP, b33Var, 0, 500);
            String str = fk6Var.e;
            if (str == null) {
                b33Var.b0(1895353814);
                b33Var.q(false);
            } else {
                b33Var.b0(1895353815);
                hl3 hl3VarA = di3.a("link", new qy(null, (byte) 0));
                String strI2 = un9.i(R.string.share_pl_youtube, b33Var);
                boolean zI2 = b33Var.i(context) | b33Var.g(str) | b33Var.i(fk6Var);
                Object objP2 = b33Var.P();
                if (zI2 || objP2 == zh0Var) {
                    objP2 = new i56((Object) context, (Object) str, (Object) fk6Var, (byte) 6);
                    b33Var.k0(objP2);
                }
                kz7.p(hl3VarA, strI2, null, false, 0L, null, null, false, (f13) objP2, b33Var, 0, 508);
                b33Var.q(false);
            }
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object s(Object obj, Object obj2, Object obj3) {
        hl3 hl3VarD;
        fn6 fn6Var = (fn6) this.Z;
        h13 h13Var = (h13) this.Y;
        pj8 pj8Var = (pj8) this.h0;
        fl7 fl7Var = (fl7) obj;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        fl7Var.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((b33) lf1Var).g(fl7Var) ? 4 : 2;
        }
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 19) != 18)) {
            String strI = un9.i(((Boolean) pj8Var.getValue()).booleanValue() ? R.string.podcasts_remove_library : R.string.podcasts_add_library, b33Var);
            if (((Boolean) pj8Var.getValue()).booleanValue()) {
                hl3VarD = o32.M();
            } else {
                hl3 hl3VarD2 = a52.d;
                if (hl3VarD2 == null) {
                    gl3 gl3Var = new gl3("Rounded.LibraryAdd", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    nb8 nb8Var = new nb8(-72057594037927936L);
                    w86 w86VarD = yf9.d(3.0f, 6.0f);
                    w86VarD.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                    w86VarD.n(13.0f);
                    w86VarD.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                    w86VarD.g(13.0f);
                    w86VarD.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                    w86VarD.l(-0.45f, -1.0f, -1.0f, -1.0f);
                    w86VarD.h(5.0f, 20.0f);
                    w86VarD.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
                    w86VarD.h(4.0f, 7.0f);
                    w86VarD.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                    u06.y(w86VarD, 20.0f, 2.0f, 8.0f, 2.0f);
                    w86VarD.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                    w86VarD.n(12.0f);
                    w86VarD.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                    w86VarD.g(12.0f);
                    w86VarD.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                    w86VarD.h(22.0f, 4.0f);
                    w86VarD.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                    w86VarD.c();
                    w86VarD.j(18.0f, 11.0f);
                    w86VarD.g(-3.0f);
                    w86VarD.n(3.0f);
                    w86VarD.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
                    w86VarD.l(-1.0f, -0.45f, -1.0f, -1.0f);
                    w86VarD.n(-3.0f);
                    w86VarD.g(-3.0f);
                    w86VarD.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
                    w86VarD.l(0.45f, -1.0f, 1.0f, -1.0f);
                    w86VarD.g(3.0f);
                    w86VarD.h(13.0f, 6.0f);
                    w86VarD.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
                    w86VarD.l(1.0f, 0.45f, 1.0f, 1.0f);
                    w86VarD.n(3.0f);
                    w86VarD.g(3.0f);
                    w86VarD.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                    w86VarD.l(-0.45f, 1.0f, -1.0f, 1.0f);
                    w86VarD.c();
                    gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
                    hl3VarD2 = gl3Var.d();
                    a52.d = hl3VarD2;
                }
                e86 e86Var = di3.a;
                hl3VarD = um2.d(hl3VarD2, "library_add");
            }
            boolean z = !((Boolean) pj8Var.getValue()).booleanValue();
            boolean zI = b33Var.i(fn6Var);
            Object objP = b33Var.P();
            byte b = 8;
            zh0 zh0Var = kf1.a;
            if (zI || objP == zh0Var) {
                objP = new vy5(fn6Var, (byte) 8);
                b33Var.k0(objP);
            }
            a66.i(fl7Var, strI, hl3VarD, z, (f13) objP, b33Var, iIntValue & 14, 0);
            hl3 hl3Var = y4a.a;
            e86 e86Var2 = di3.a;
            hl3 hl3VarA = di3.a("user", new rx9(b));
            String strI2 = un9.i(R.string.podcasts_view_channel, b33Var);
            boolean zI2 = b33Var.i(fn6Var) | b33Var.g(h13Var);
            Object objP2 = b33Var.P();
            if (zI2 || objP2 == zh0Var) {
                objP2 = new sf6(fn6Var, h13Var, (byte) 9);
                b33Var.k0(objP2);
            }
            a66.d(hl3VarA, strI2, 0L, (f13) objP2, b33Var, 0);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object t(Object obj, Object obj2, Object obj3) {
        um umVar = (um) this.Z;
        f67 f67Var = (f67) this.Y;
        r02 r02Var = (r02) this.h0;
        qe0 qe0Var = (qe0) obj;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        qe0Var.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((b33) lf1Var).g(qe0Var) ? 4 : 2;
        }
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 19) != 18)) {
            float f = ((d72) bd1.L0(new d72(qe0Var.d()), new d72(qe0Var.c()))).X;
            fk7 fk7VarB = hk7.b(8.0f);
            ll5 ll5VarM = l68.m(il5.b, f);
            boolean zI = b33Var.i(umVar);
            Object objP = b33Var.P();
            if (zI || objP == kf1.a) {
                objP = new l60(umVar, (byte) 12);
                b33Var.k0(objP);
            }
            ll5 ll5VarH = bi1.h(rr5.B(yd5.C(ll5VarM, new o82(objP, 0.92f, (byte) 3)), fk7VarB), -61319583092441088L, oz.z);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarH);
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
            List listD = xk1.d(f67Var.a.h);
            int iM0 = r02Var.M0(f);
            nc1.a(listD, f, null, fk7VarB, iM0 > 720 ? 720 : iM0, b33Var, 0);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object u(Object obj, Object obj2, Object obj3) {
        String str = ((p97) this.Z).a;
        zq5 zq5Var = (zq5) this.Y;
        zq5 zq5Var2 = (zq5) this.h0;
        o94 o94Var = (o94) obj;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        o94Var.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((b33) lf1Var).g(o94Var) ? 4 : 2;
        }
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 19) != 18)) {
            ll5 ll5VarP = eh9.P(0, 48, b33Var, o94.a(o94Var, l68.f(il5.b, 1.0f)));
            ka1 ka1VarA = ia1.a(rw.e, t.w0, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarP);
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
            r55.j(un9.i(R.string.you_recap_empty, b33Var), null, b33Var, 0);
            if (tt3.o0(str, "all") || !tt3.o0((String) zq5Var2.getValue(), str)) {
                b33Var.b0(-1354491364);
            } else {
                b33Var.b0(-182242896);
                String strI = un9.i(R.string.you_recap_see_all, b33Var);
                boolean zG = b33Var.g(zq5Var);
                Object objP = b33Var.P();
                if (zG || objP == kf1.a) {
                    objP = new f37(zq5Var, (byte) 7);
                    b33Var.k0(objP);
                }
                gf8.m(strI, (f13) objP, null, 0L, b33Var, 0, 12);
            }
            b33Var.q(false);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object v(Object obj, Object obj2, Object obj3) {
        List list = (List) this.Z;
        p12 p12Var = (p12) this.Y;
        tr7 tr7Var = (tr7) this.h0;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((fl7) obj).getClass();
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
            Iterator it = p12.k0.iterator();
            while (it.hasNext()) {
                p12 p12Var2 = (p12) it.next();
                String strI = un9.i(((Number) list.get(p12Var2.ordinal())).intValue(), b33Var);
                boolean z = p12Var2 == p12Var;
                boolean zI = b33Var.i(tr7Var) | b33Var.e(p12Var2.ordinal());
                Object objP = b33Var.P();
                if (zI || objP == kf1.a) {
                    objP = new sf6(tr7Var, p12Var2, (byte) 25);
                    b33Var.k0(objP);
                }
                gf8.B(strI, z, null, (f13) objP, b33Var, 0);
            }
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object w(Object obj, Object obj2, Object obj3) {
        sp5 sp5Var = (sp5) this.Z;
        ny3 ny3Var = (ny3) this.Y;
        ArrayList arrayList = (ArrayList) this.h0;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((o94) obj).getClass();
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
            ps7.j(sp5Var, ny3Var, i81.b1(r55.a0(sp5Var instanceof oc9 ? (oc9) sp5Var : null), arrayList), b33Var, 0);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object x(Object obj, Object obj2, Object obj3) {
        do3 do3Var;
        ne1 ne1Var;
        ne1 ne1Var2;
        do3 do3Var2;
        boolean z;
        k76 k76Var = (k76) this.Z;
        zq5 zq5Var = (zq5) this.Y;
        xu2 xu2Var = (xu2) this.h0;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((o94) obj).getClass();
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
            il5 il5Var = il5.b;
            ll5 ll5VarJ0 = rr5.j0(bi1.h(rr5.B(l68.h(l68.f(rr5.h0(il5Var, 16.0f, 0.0f, 2), 1.0f), 48.0f), sy.a), k76Var.c, oz.z), 16.0f, 0.0f, 6.0f, 0.0f, 10);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarJ0);
            ff1.l.getClass();
            b33Var.e0();
            boolean z2 = b33Var.T;
            do3 do3Var3 = p74.W0;
            if (z2) {
                b33Var.l(do3Var3);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var3 = t.O0;
            nl8.B(b33Var, ne1Var3, el7VarA);
            ne1 ne1Var4 = t.N0;
            nl8.B(b33Var, ne1Var4, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var5 = t.P0;
            nl8.B(b33Var, ne1Var5, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var6 = t.M0;
            nl8.B(b33Var, ne1Var6, ll5VarB);
            hl3 hl3Var = tq1.a;
            e86 e86Var = di3.a;
            fi3.a(wl1.f(hl3Var, "search"), null, l68.m(il5Var, 22.0f), k76Var.f, b33Var, 432, 0);
            d6.j(b33Var, l68.o(il5Var, 12.0f));
            e84 e84Var = new e84(1.0f, true);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, e84Var);
            b33Var.e0();
            if (b33Var.T) {
                do3Var = do3Var3;
                b33Var.l(do3Var);
            } else {
                do3Var = do3Var3;
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var3, b85VarC);
            nl8.B(b33Var, ne1Var4, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var5, b33Var);
            nl8.B(b33Var, ne1Var6, ll5VarB2);
            if (((String) zq5Var.getValue()).length() == 0) {
                b33Var.b0(1979063094);
                ne1Var = ne1Var5;
                ne1Var2 = ne1Var6;
                do3Var2 = do3Var;
                z69.b(un9.i(R.string.parity_search_hint, b33Var), null, k76Var.f, 0L, null, 0L, null, 0L, 0, false, 1, 0, b89.a(((dh9) b33Var.k(i89.b)).d, 0L, 0L, ax2.i0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), b33Var, 0, 24576, 114682);
                b33Var = b33Var;
            } else {
                ne1Var = ne1Var5;
                ne1Var2 = ne1Var6;
                do3Var2 = do3Var;
                b33Var.b0(1979196673);
            }
            b33Var.q(false);
            String str = (String) zq5Var.getValue();
            b89 b89VarA = b89.a(((dh9) b33Var.k(i89.b)).d, k76Var.e, 0L, ax2.i0, null, null, null, 0L, null, 0, 0L, null, 0, 16777210);
            nb8 nb8Var = new nb8(k76Var.h);
            k54 k54Var = new k54(0, 0, 3, 119);
            boolean zI = b33Var.i(xu2Var);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (zI || objP == zh0Var) {
                objP = new w56(xu2Var, (byte) 1);
                b33Var.k0(objP);
            }
            i54 i54Var = new i54(null, (h13) objP, 47);
            ll5 ll5VarF = l68.f(il5Var, 1.0f);
            boolean zG = b33Var.g(zq5Var);
            Object objP2 = b33Var.P();
            if (zG || objP2 == zh0Var) {
                objP2 = new xq7(zq5Var, (byte) 3);
                b33Var.k0(objP2);
            }
            b33 b33Var2 = b33Var;
            s55.c(str, (h13) objP2, ll5VarF, false, false, b89VarA, k54Var, i54Var, true, 0, 0, null, null, null, nb8Var, null, b33Var2, 102236544, 0, 48664);
            b33Var2.q(true);
            if (((String) zq5Var.getValue()).length() > 0) {
                b33Var2.b0(-2082549257);
                ll5 ll5VarB3 = rr5.B(l68.m(il5Var, 40.0f), hk7.a);
                boolean zG2 = b33Var2.g(zq5Var);
                Object objP3 = b33Var2.P();
                if (zG2 || objP3 == zh0Var) {
                    objP3 = new f37(zq5Var, (byte) 21);
                    b33Var2.k0(objP3);
                }
                ll5 ll5VarZ = eh9.Z(ll5VarB3, false, null, null, (f13) objP3, 15);
                b85 b85VarC2 = de0.c(t.n0, false);
                int iHashCode3 = Long.hashCode(b33Var2.U);
                sb6 sb6VarM3 = b33Var2.m();
                ll5 ll5VarB4 = bi1.B(b33Var2, ll5VarZ);
                b33Var2.e0();
                if (b33Var2.T) {
                    b33Var2.l(do3Var2);
                } else {
                    b33Var2.n0();
                }
                nl8.B(b33Var2, ne1Var3, b85VarC2);
                nl8.B(b33Var2, ne1Var4, sb6VarM3);
                fo0.t(iHashCode3, b33Var2, ne1Var, b33Var2);
                nl8.B(b33Var2, ne1Var2, ll5VarB4);
                fi3.a(wl1.f(tq1.e, "close"), un9.i(R.string.parity_search_clear, b33Var2), l68.m(il5Var, 20.0f), k76Var.f, b33Var2, 384, 0);
                z = true;
                b33Var2.q(true);
                b33Var2.q(false);
            } else {
                z = true;
                b33Var2.b0(-2082237893);
                b33Var2.q(false);
            }
            wl1.v(b33Var2, z, il5Var, 16.0f, b33Var2);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v107, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v114 */
    /* JADX WARN: Type inference failed for: r9v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Double] */
    /* JADX WARN: Type inference failed for: r9v7 */
    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        Object next;
        ArrayList arrayList;
        byte b = this.X;
        do3 do3Var = p74.W0;
        zh0 zh0Var = kf1.a;
        il5 il5Var = il5.b;
        dj9 dj9Var = dj9.a;
        byte b2 = 14;
        Object obj4 = this.h0;
        Object obj5 = this.Y;
        Object obj6 = this.Z;
        int i = 0;
        switch (b) {
            case 0:
                k76 k76Var = (k76) obj6;
                f13 f13Var = (f13) obj5;
                f13 f13Var2 = (f13) obj4;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                    ll5 ll5VarJ0 = rr5.j0(l68.f(il5Var, 1.0f), 0.0f, 8.0f, 0.0f, 20.0f, 5);
                    ka1 ka1VarA = ia1.a(rw.e, t.w0, b33Var, 48);
                    int iHashCode = Long.hashCode(b33Var.U);
                    sb6 sb6VarM = b33Var.m();
                    ll5 ll5VarB = bi1.B(b33Var, ll5VarJ0);
                    ff1.l.getClass();
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(do3Var);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, t.O0, ka1VarA);
                    nl8.B(b33Var, t.N0, sb6VarM);
                    nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var);
                    nl8.B(b33Var, t.M0, ll5VarB);
                    y06.j(56.0f, null, b33Var, 6, 2);
                    String strK = wl1.k(16.0f, R.string.account_gate_title, b33Var, b33Var, il5Var);
                    rb2 rb2Var = i89.b;
                    z69.b(strK, rr5.h0(il5Var, 24.0f, 0.0f, 2), k76Var.e, 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, ((dh9) b33Var.k(rb2Var)).b, b33Var, 48, 0, 130040);
                    z69.b(wl1.k(6.0f, R.string.account_gate_line, b33Var, b33Var, il5Var), rr5.h0(il5Var, 28.0f, 0.0f, 2), k76Var.f, 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, ((dh9) b33Var.k(rb2Var)).e, b33Var, 48, 0, 130040);
                    d6.j(b33Var, l68.h(il5Var, 22.0f));
                    y06.h(rr5.h0(il5Var, 20.0f, 0.0f, 2), 0.0f, f50.Y, false, f13Var, b33Var, 390, 10);
                    n62.e(wl1.k(10.0f, R.string.look_cancel, b33Var, b33Var, il5Var), rr5.h0(l68.f(il5Var, 1.0f), 20.0f, 0.0f, 2), null, 52.0f, f13Var2, b33Var, 24624, 12);
                    b33Var.q(true);
                } else {
                    b33Var.V();
                }
                return dj9Var;
            case 1:
                m38 m38Var = (m38) obj6;
                ny3 ny3Var = (ny3) obj4;
                f13 f13Var3 = (f13) obj5;
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var2 = (b33) lf1Var2;
                if (b33Var2.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    a66.b(m38Var, ny3Var, f13Var3, b33Var2, 0);
                } else {
                    b33Var2.V();
                }
                return dj9Var;
            case 2:
                h13 h13Var = (h13) obj6;
                String str = (String) obj5;
                String str2 = (String) obj4;
                lf1 lf1Var3 = (lf1) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var3 = (b33) lf1Var3;
                if (b33Var3.S(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    String strI = un9.i(R.string.pages_library_songs, b33Var3);
                    boolean zG = b33Var3.g(h13Var) | b33Var3.g(str) | b33Var3.g(str2);
                    Object objP = b33Var3.P();
                    if (zG || objP == zh0Var) {
                        objP = new tu(h13Var, str, str2, (byte) 0);
                        b33Var3.k0(objP);
                    }
                    gf8.w(strI, null, null, null, (f13) objP, b33Var3, 0, 30);
                } else {
                    b33Var3.V();
                }
                return dj9Var;
            case 3:
                String str3 = (String) obj6;
                String str4 = (String) obj5;
                String str5 = (String) obj4;
                lf1 lf1Var4 = (lf1) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var4 = (b33) lf1Var4;
                if (b33Var4.S(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    ll5 ll5VarJ02 = rr5.j0(l68.f(il5Var, 1.0f), 20.0f, 0.0f, 20.0f, 16.0f, 2);
                    ka1 ka1VarA2 = ia1.a(rw.e, t.v0, b33Var4, 0);
                    int iHashCode2 = Long.hashCode(b33Var4.U);
                    sb6 sb6VarM2 = b33Var4.m();
                    ll5 ll5VarB2 = bi1.B(b33Var4, ll5VarJ02);
                    ff1.l.getClass();
                    b33Var4.e0();
                    if (b33Var4.T) {
                        b33Var4.l(do3Var);
                    } else {
                        b33Var4.n0();
                    }
                    nl8.B(b33Var4, t.O0, ka1VarA2);
                    nl8.B(b33Var4, t.N0, sb6VarM2);
                    nl8.B(b33Var4, t.P0, Integer.valueOf(iHashCode2));
                    nl8.y(b33Var4);
                    nl8.B(b33Var4, t.M0, ll5VarB2);
                    if (str3 != null) {
                        b33Var4.b0(396032719);
                        z69.b(un9.i(R.string.pages_about, b33Var4), null, ((k76) b33Var4.k(i89.a)).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(((dh9) b33Var4.k(i89.b)).c, 0L, 0L, ax2.l0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), b33Var4, 0, 0, 131066);
                        u06.x(il5Var, 8.0f, b33Var4, false);
                    } else {
                        b33Var4.b0(396342161);
                        b33Var4.q(false);
                    }
                    if (str4 == null) {
                        b33Var4.b0(396387947);
                        b33Var4.q(false);
                    } else {
                        b33Var4.b0(396387948);
                        z69.b(str4, null, ((k76) b33Var4.k(i89.a)).f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var4.k(i89.b)).e, b33Var4, 0, 0, 131066);
                        u06.x(il5Var, 4.0f, b33Var4, false);
                    }
                    if (str5 == null) {
                        b33Var4.b0(396659538);
                        b33Var4.q(false);
                    } else {
                        b33Var4.b0(396659539);
                        z69.b(str5, null, ((k76) b33Var4.k(i89.a)).f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var4.k(i89.b)).e, b33Var4, 0, 0, 131066);
                        if (str3 != null) {
                            fo0.C(8.0f, 858261351, b33Var4, b33Var4, il5Var);
                        } else {
                            b33Var4.b0(836325976);
                        }
                        b33Var4.q(false);
                        b33Var4.q(false);
                    }
                    if (str3 == null) {
                        b33Var4.b0(396949884);
                    } else {
                        b33Var4.b0(396949885);
                        a66.c(str3, null, 0, b33Var4, 0, 6);
                    }
                    b33Var4.q(false);
                    b33Var4.q(true);
                } else {
                    b33Var4.V();
                }
                return dj9Var;
            case 4:
                hg0 hg0Var = (hg0) obj5;
                xt7 xt7Var = (xt7) obj4;
                if (obj6 != jg0.l) {
                    s22.n(hg0Var.Y, obj6, xt7Var.X);
                }
                return dj9Var;
            case 5:
                aj0 aj0Var = (aj0) obj6;
                pj8 pj8Var = (pj8) obj5;
                pj8 pj8Var2 = (pj8) obj4;
                fl7 fl7Var = (fl7) obj;
                lf1 lf1Var5 = (lf1) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                fl7Var.getClass();
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= ((b33) lf1Var5).g(fl7Var) ? 4 : 2;
                }
                b33 b33Var5 = (b33) lf1Var5;
                if (b33Var5.S(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                    jd8 jd8Var = (jd8) pj8Var2.getValue();
                    je1 je1Var = new je1((byte) 5);
                    boolean zBooleanValue = ((Boolean) pj8Var.getValue()).booleanValue();
                    boolean zI = b33Var5.i(aj0Var);
                    Object objP2 = b33Var5.P();
                    if (zI || objP2 == zh0Var) {
                        objP2 = new fw(aj0Var, b);
                        b33Var5.k0(objP2);
                    }
                    h13 h13Var2 = (h13) objP2;
                    boolean zI2 = b33Var5.i(aj0Var) | b33Var5.g(pj8Var);
                    Object objP3 = b33Var5.P();
                    if (zI2 || objP3 == zh0Var) {
                        objP3 = new gw(aj0Var, pj8Var, b);
                        b33Var5.k0(objP3);
                    }
                    o42.F(jd8Var, jd8.Z, je1Var, zBooleanValue, true, h13Var2, (f13) objP3, true, rr5.j0(fl7Var.a(il5Var, 1.0f, true), 0.0f, 0.0f, 16.0f, 0.0f, 11), b33Var5, 12607488, 0);
                } else {
                    b33Var5.V();
                }
                return dj9Var;
            case 6:
                final f13 f13Var4 = (f13) obj5;
                final ny3 ny3Var2 = (ny3) obj6;
                final oc9 oc9Var = (oc9) obj4;
                lf1 lf1Var6 = (lf1) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var6 = (b33) lf1Var6;
                if (b33Var6.S(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    String strI2 = un9.i(R.string.play_next, b33Var6);
                    boolean zG2 = b33Var6.g(f13Var4) | b33Var6.g(ny3Var2) | b33Var6.i(oc9Var);
                    Object objP4 = b33Var6.P();
                    if (zG2 || objP4 == zh0Var) {
                        final byte b3 = z ? (byte) 1 : (byte) 0;
                        objP4 = new f13() { // from class: yb1
                            @Override // defpackage.f13
                            public final Object a() {
                                byte b4 = b3;
                                dj9 dj9Var2 = dj9.a;
                                oc9 oc9Var2 = oc9Var;
                                ny3 ny3Var3 = ny3Var2;
                                f13 f13Var5 = f13Var4;
                                switch (b4) {
                                    case 0:
                                        f13Var5.a();
                                        ny3Var3.c.b(oc9Var2);
                                        break;
                                    default:
                                        f13Var5.a();
                                        ny3Var3.d.b(oc9Var2);
                                        break;
                                }
                                return dj9Var2;
                            }
                        };
                        b33Var6.k0(objP4);
                    }
                    e86 e86Var = di3.a;
                    qv3.a(strI2, (f13) objP4, wl1.g("playlist_play", "playlist_play"), null, null, false, false, false, 0L, null, null, null, b33Var6, 0, 0, 4088);
                    String strI3 = un9.i(R.string.add_to_queue, b33Var6);
                    boolean zG3 = b33Var6.g(f13Var4) | b33Var6.g(ny3Var2) | b33Var6.i(oc9Var);
                    Object objP5 = b33Var6.P();
                    if (zG3 || objP5 == zh0Var) {
                        objP5 = new f13() { // from class: yb1
                            @Override // defpackage.f13
                            public final Object a() {
                                byte b4 = b;
                                dj9 dj9Var2 = dj9.a;
                                oc9 oc9Var2 = oc9Var;
                                ny3 ny3Var3 = ny3Var2;
                                f13 f13Var5 = f13Var4;
                                switch (b4) {
                                    case 0:
                                        f13Var5.a();
                                        ny3Var3.c.b(oc9Var2);
                                        break;
                                    default:
                                        f13Var5.a();
                                        ny3Var3.d.b(oc9Var2);
                                        break;
                                }
                                return dj9Var2;
                            }
                        };
                        b33Var6.k0(objP5);
                    }
                    qv3.a(strI3, (f13) objP5, wl1.f(tq1.n, "queue"), null, null, false, false, false, 0L, null, null, null, b33Var6, 0, 0, 4088);
                    ad adVar = oc9Var.d;
                    String str6 = adVar != null ? adVar.b : null;
                    if (str6 == null) {
                        b33Var6.b0(887306517);
                        b33Var6.q(false);
                    } else {
                        b33Var6.b0(887306518);
                        String strI4 = un9.i(R.string.go_to_album, b33Var6);
                        boolean zG4 = b33Var6.g(f13Var4) | b33Var6.g(ny3Var2) | b33Var6.g(str6) | b33Var6.i(oc9Var);
                        Object objP6 = b33Var6.P();
                        if (zG4 || objP6 == zh0Var) {
                            objP6 = new y40((Object) f13Var4, (Object) ny3Var2, (Object) str6, (Object) oc9Var, (byte) 4);
                            b33Var6.k0(objP6);
                        }
                        qv3.a(strI4, (f13) objP6, wl1.f(null, "album"), null, null, false, false, false, 0L, null, null, null, b33Var6, 0, 0, 4088);
                        b33Var6.q(false);
                    }
                    Iterator it = oc9Var.c.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((fv) next).b != null) {
                            }
                        } else {
                            next = null;
                        }
                    }
                    fv fvVar = (fv) next;
                    if (fvVar == null) {
                        b33Var6.b0(887599653);
                        b33Var6.q(false);
                    } else {
                        b33Var6.b0(887599654);
                        String strI5 = un9.i(R.string.go_to_artist, b33Var6);
                        boolean zG5 = b33Var6.g(f13Var4) | b33Var6.g(ny3Var2) | b33Var6.i(fvVar);
                        Object objP7 = b33Var6.P();
                        if (zG5 || objP7 == zh0Var) {
                            objP7 = new eb(f13Var4, ny3Var2, fvVar, (byte) 13);
                            b33Var6.k0(objP7);
                        }
                        e86 e86Var2 = di3.a;
                        qv3.a(strI5, (f13) objP7, wl1.f(null, "artist"), null, null, false, false, false, 0L, null, null, null, b33Var6, 0, 0, 4088);
                        b33Var6.q(false);
                    }
                } else {
                    b33Var6.V();
                }
                return dj9Var;
            case 7:
                gh2 gh2Var = (gh2) obj6;
                List list = (List) obj5;
                zq5 zq5Var = (zq5) obj4;
                lf1 lf1Var7 = (lf1) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var7 = (b33) lf1Var7;
                if (b33Var7.S(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    d6.j(b33Var7, l68.h(il5Var, 16.4f));
                    ll5 ll5VarH = bi1.h(rr5.B(l68.h(l68.f(rr5.h0(il5Var, 16.0f, 0.0f, 2), 1.0f), 200.0f), hk7.b(12.0f)), ((k76) b33Var7.k(i89.a)).b, oz.z);
                    b85 b85VarC = de0.c(t.j0, false);
                    int iHashCode3 = Long.hashCode(b33Var7.U);
                    sb6 sb6VarM3 = b33Var7.m();
                    ll5 ll5VarB3 = bi1.B(b33Var7, ll5VarH);
                    ff1.l.getClass();
                    b33Var7.e0();
                    if (b33Var7.T) {
                        b33Var7.l(do3Var);
                    } else {
                        b33Var7.n0();
                    }
                    nl8.B(b33Var7, t.O0, b85VarC);
                    nl8.B(b33Var7, t.N0, sb6VarM3);
                    nl8.B(b33Var7, t.P0, Integer.valueOf(iHashCode3));
                    nl8.y(b33Var7);
                    nl8.B(b33Var7, t.M0, ll5VarB3);
                    boolean z = ((Boolean) zq5Var.getValue()).booleanValue() && gh2Var != null;
                    if (z) {
                        gh2Var.getClass();
                        arrayList = gh2Var.d;
                    } else {
                        rp2 rp2Var = rp2.Y;
                        list.getClass();
                        double[] dArr = ch2.a;
                        ArrayList arrayList2 = new ArrayList(10);
                        int i2 = 0;
                        while (i < 10) {
                            double d = dArr[i];
                            int i3 = i2 + 1;
                            qp2 qp2Var = rp2.Companion;
                            arrayList2.add(new rg2(rp2Var, d, ((Number) ((i2 < 0 || i2 >= list.size()) ? Double.valueOf(0.0d) : list.get(i2))).doubleValue(), 1.3d));
                            i++;
                            i2 = i3;
                        }
                        arrayList = arrayList2;
                    }
                    eh9.j(arrayList, !z, ((Boolean) zq5Var.getValue()).booleanValue(), rr5.f0(il5Var, 4.0f), b33Var7, 3072);
                    b33Var7.q(true);
                } else {
                    b33Var7.V();
                }
                return dj9Var;
            case 8:
                wp7 wp7Var = (wp7) obj6;
                u55 u55Var = (u55) obj5;
                zq5 zq5Var2 = (zq5) obj4;
                la1 la1Var = (la1) obj;
                lf1 lf1Var8 = (lf1) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                la1Var.getClass();
                if ((iIntValue8 & 6) == 0) {
                    iIntValue8 |= ((b33) lf1Var8).g(la1Var) ? (byte) 4 : (byte) 2;
                }
                b33 b33Var8 = (b33) lf1Var8;
                if (b33Var8.S(iIntValue8 & 1, (iIntValue8 & 19) != 18)) {
                    String strI6 = un9.i(R.string.sound_eq_autoeq, b33Var8);
                    boolean zI3 = b33Var8.i(wp7Var);
                    Object objP8 = b33Var8.P();
                    if (zI3 || objP8 == zh0Var) {
                        objP8 = new u8(wp7Var, zq5Var2, b);
                        b33Var8.k0(objP8);
                    }
                    e86 e86Var3 = di3.a;
                    qv3.a(strI6, (f13) objP8, wl1.g("auto_fix", "auto_fix"), null, null, false, false, false, 0L, null, null, null, b33Var8, 0, 0, 4088);
                    String strI7 = un9.i(R.string.sound_eq_import, b33Var8);
                    ?? r2 = (b33Var8.i(u55Var) ? 1 : 0) | ((iIntValue8 & 14) != 4 ? (byte) 0 : (byte) 1);
                    Object objP9 = b33Var8.P();
                    if (r2 != 0 || objP9 == zh0Var) {
                        objP9 = new wh2(la1Var, zq5Var2, u55Var);
                        b33Var8.k0(objP9);
                    }
                    qv3.a(strI7, (f13) objP9, wl1.f(null, "upload"), null, null, false, false, false, 0L, null, null, null, b33Var8, 0, 0, 4088);
                } else {
                    b33Var8.V();
                }
                return dj9Var;
            case 9:
                Set set = (Set) obj6;
                zq5 zq5Var3 = (zq5) obj5;
                zq5 zq5Var4 = (zq5) obj4;
                lf1 lf1Var9 = (lf1) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((fl7) obj).getClass();
                b33 b33Var9 = (b33) lf1Var9;
                if (b33Var9.S(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    boolean zContainsAll = ((Set) zq5Var3.getValue()).containsAll(set);
                    boolean zI4 = b33Var9.i(set);
                    Object objP10 = b33Var9.P();
                    if (zI4 || objP10 == zh0Var) {
                        objP10 = new jr2(set, zq5Var3, b2);
                        b33Var9.k0(objP10);
                    }
                    rb2 rb2Var2 = i89.a;
                    rw.e(zContainsAll, (h13) objP10, null, false, ah.w(((k76) b33Var9.k(rb2Var2)).e, ((k76) b33Var9.k(rb2Var2)).f, ((k76) b33Var9.k(rb2Var2)).a, b33Var9, 56), b33Var9, 0);
                    hl3 hl3Var = tq1.f;
                    e86 e86Var4 = di3.a;
                    hl3 hl3VarF = wl1.f(hl3Var, "more");
                    String strI8 = un9.i(R.string.you_more, b33Var9);
                    boolean z2 = !((Set) zq5Var3.getValue()).isEmpty();
                    long j = ((k76) b33Var9.k(rb2Var2)).e;
                    Object objP11 = b33Var9.P();
                    if (objP11 == zh0Var) {
                        objP11 = new yh2(zq5Var4, (byte) 6);
                        b33Var9.k0(objP11);
                    }
                    gf8.c(24576, 0, j, b33Var9, (f13) objP11, hl3VarF, strI8, z2);
                } else {
                    b33Var9.V();
                }
                return dj9Var;
            case DictionaryEntry.BASE_FORM /* 10 */:
                ce3 ce3Var = (ce3) obj6;
                wp7 wp7Var2 = (wp7) obj5;
                ny3 ny3Var3 = (ny3) obj4;
                pc1 pc1Var = (pc1) obj;
                lf1 lf1Var10 = (lf1) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                pc1Var.getClass();
                if ((iIntValue10 & 6) == 0) {
                    iIntValue10 |= ((b33) lf1Var10).g(pc1Var) ? (byte) 4 : (byte) 2;
                }
                b33 b33Var10 = (b33) lf1Var10;
                if (b33Var10.S(iIntValue10 & 1, (iIntValue10 & 19) != 18)) {
                    s38.m(pc1Var, ce3Var, wp7Var2, ny3Var3, b33Var10, (iIntValue10 & 14) | 512);
                } else {
                    b33Var10.V();
                }
                return dj9Var;
            case DictionaryEntry.READING /* 11 */:
                f13 f13Var5 = (f13) obj5;
                wp7 wp7Var3 = (wp7) obj6;
                pj8 pj8Var3 = (pj8) obj4;
                lf1 lf1Var11 = (lf1) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var11 = (b33) lf1Var11;
                if (b33Var11.S(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                    ll5 ll5VarJ03 = rr5.j0(l68.f(il5Var, 1.0f), 0.0f, 6.0f, 0.0f, 4.0f, 5);
                    ka1 ka1VarA3 = ia1.a(new ys(14.0f, true, new qi0((byte) 6)), t.v0, b33Var11, 6);
                    int iHashCode4 = Long.hashCode(b33Var11.U);
                    sb6 sb6VarM4 = b33Var11.m();
                    ll5 ll5VarB4 = bi1.B(b33Var11, ll5VarJ03);
                    ff1.l.getClass();
                    b33Var11.e0();
                    if (b33Var11.T) {
                        b33Var11.l(do3Var);
                    } else {
                        b33Var11.n0();
                    }
                    nl8.B(b33Var11, t.O0, ka1VarA3);
                    nl8.B(b33Var11, t.N0, sb6VarM4);
                    nl8.B(b33Var11, t.P0, Integer.valueOf(iHashCode4));
                    nl8.y(b33Var11);
                    nl8.B(b33Var11, t.M0, ll5VarB4);
                    int hour = LocalTime.now().getHour();
                    sp8.a(0, b33Var11, f13Var5, null, un9.i((4 > hour || hour >= 11) ? (11 > hour || hour >= 15) ? (15 > hour || hour >= 18) ? R.string.home_evening : R.string.home_afternoon : R.string.home_midday : R.string.home_morning, b33Var11));
                    if (((List) pj8Var3.getValue()).isEmpty()) {
                        b33Var11.b0(1282352888);
                    } else {
                        b33Var11.b0(-97181978);
                        a52.j((List) pj8Var3.getValue(), wp7Var3, b33Var11, 64);
                    }
                    b33Var11.q(false);
                    b33Var11.q(true);
                } else {
                    b33Var11.V();
                }
                return dj9Var;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                h13 h13Var3 = (h13) obj6;
                String str7 = (String) obj5;
                zq5 zq5Var5 = (zq5) obj4;
                lf1 lf1Var12 = (lf1) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var12 = (b33) lf1Var12;
                if (b33Var12.S(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                    hl3 hl3Var2 = cd4.a;
                    hl3 hl3VarE = cd4.e();
                    String strI9 = un9.i(R.string.menus_export, b33Var12);
                    boolean zG6 = b33Var12.g(h13Var3) | b33Var12.g(str7) | b33Var12.g(zq5Var5);
                    Object objP12 = b33Var12.P();
                    if (zG6 || objP12 == zh0Var) {
                        objP12 = new wz3(h13Var3, str7, zq5Var5, z ? (byte) 1 : (byte) 0);
                        b33Var12.k0(objP12);
                    }
                    kz7.p(hl3VarE, strI9, null, false, 0L, null, null, false, (f13) objP12, b33Var12, 0, 508);
                } else {
                    b33Var12.V();
                }
                return dj9Var;
            case 13:
                File file = (File) obj6;
                fk6 fk6Var = (fk6) obj5;
                pj8 pj8Var4 = (pj8) obj4;
                ll5 ll5Var = (ll5) obj;
                lf1 lf1Var13 = (lf1) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                ll5Var.getClass();
                if ((iIntValue13 & 6) == 0) {
                    iIntValue13 |= ((b33) lf1Var13).g(ll5Var) ? (byte) 4 : (byte) 2;
                }
                b33 b33Var13 = (b33) lf1Var13;
                if (b33Var13.S(iIntValue13 & 1, (iIntValue13 & 19) != 18)) {
                    if (file == null && fk6Var.d == null) {
                        b33Var13.b0(-1204157776);
                        o42.v((List) pj8Var4.getValue(), ll5Var, hk7.b(10.0f), fk6Var.a, null, 0.0f, b33Var13, (iIntValue13 << 3) & 112, 48);
                    } else {
                        b33Var13.b0(-1204160162);
                        o42.g(fk6Var.d, ll5Var, hk7.b(10.0f), fk6Var.a, false, b33Var13, (iIntValue13 << 3) & 112, 16);
                    }
                    b33Var13.q(false);
                } else {
                    b33Var13.V();
                }
                return dj9Var;
            case 14:
                hl3 hl3Var3 = (hl3) obj6;
                String str8 = (String) obj4;
                f13 f13Var6 = (f13) obj5;
                lf1 lf1Var14 = (lf1) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                boolean z3 = (iIntValue14 & 17) != 16;
                int i4 = iIntValue14 & 1;
                b33 b33Var14 = (b33) lf1Var14;
                if (b33Var14.S(i4, z3)) {
                    gf8.g(hl3Var3, str8, true, f13Var6, b33Var14, 384);
                } else {
                    b33Var14.V();
                }
                return dj9Var;
            case 15:
                return e(obj, obj2, obj3);
            case 16:
                return g(obj, obj2, obj3);
            case 17:
                return h(obj, obj2, obj3);
            case 18:
                return i(obj, obj2, obj3);
            case 19:
                return o(obj, obj2, obj3);
            case 20:
                return p(obj, obj2, obj3);
            case 21:
                return q(obj, obj2, obj3);
            case 22:
                return r(obj, obj2, obj3);
            case 23:
                return s(obj, obj2, obj3);
            case 24:
                return t(obj, obj2, obj3);
            case 25:
                return u(obj, obj2, obj3);
            case 26:
                return v(obj, obj2, obj3);
            case 27:
                return w(obj, obj2, obj3);
            case 28:
                return x(obj, obj2, obj3);
            default:
                ArrayList arrayList3 = (ArrayList) obj6;
                List list2 = (List) obj5;
                wp7 wp7Var4 = (wp7) obj4;
                lf1 lf1Var15 = (lf1) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var15 = (b33) lf1Var15;
                if (b33Var15.S(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                    ll5 ll5VarH0 = rr5.h0(il5Var, 16.0f, 0.0f, 2);
                    ka1 ka1VarA4 = ia1.a(rw.e, t.v0, b33Var15, 0);
                    int iHashCode5 = Long.hashCode(b33Var15.U);
                    sb6 sb6VarM5 = b33Var15.m();
                    ll5 ll5VarB5 = bi1.B(b33Var15, ll5VarH0);
                    ff1.l.getClass();
                    b33Var15.e0();
                    if (b33Var15.T) {
                        b33Var15.l(do3Var);
                    } else {
                        b33Var15.n0();
                    }
                    nl8.B(b33Var15, t.O0, ka1VarA4);
                    nl8.B(b33Var15, t.N0, sb6VarM5);
                    nl8.B(b33Var15, t.P0, Integer.valueOf(iHashCode5));
                    nl8.y(b33Var15);
                    nl8.B(b33Var15, t.M0, ll5VarB5);
                    d6.j(b33Var15, l68.h(il5Var, 24.0f));
                    am7.g(null, rw.Y(-1401005353, new hx4((Object) arrayList3, (Object) list2, (Object) wp7Var4, (byte) 23), b33Var15), b33Var15, 48);
                    b33Var15.q(true);
                } else {
                    b33Var15.V();
                }
                return dj9Var;
        }
    }

    public /* synthetic */ z6(f13 f13Var, Object obj, Object obj2, byte b) {
        this.X = b;
        this.Y = f13Var;
        this.Z = obj;
        this.h0 = obj2;
    }

    public /* synthetic */ z6(Object obj, Object obj2, f13 f13Var, byte b) {
        this.X = b;
        this.Z = obj;
        this.h0 = obj2;
        this.Y = f13Var;
    }

    public /* synthetic */ z6(Object obj, Object obj2, Object obj3, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = obj2;
        this.h0 = obj3;
    }
}
