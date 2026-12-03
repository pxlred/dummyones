package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.graphics.Bitmap;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class gh4 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;

    public /* synthetic */ gh4(byte b, int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
        this.h0 = obj3;
        this.i0 = obj4;
    }

    private final Object e(Object obj, Object obj2) {
        im1 im1Var = (im1) this.Y;
        zq5 zq5Var = (zq5) this.Z;
        a86 a86Var = (a86) this.h0;
        v13 v13Var = (v13) this.i0;
        rn6 rn6Var = (rn6) obj;
        ((Float) obj2).getClass();
        rn6Var.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - ((Number) zq5Var.getValue()).longValue() >= 40) {
            zq5Var.setValue(Long.valueOf(jCurrentTimeMillis));
            rr5.Y(im1Var, null, null, new wd4(v13Var, v62.A(Float.intBitsToFloat((int) (rn6Var.c & 4294967295L)) / a86Var.h(), 0.0f, 1.0f), null, (byte) 0), 3);
        }
        return dj9.a;
    }

    private final Object g(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        sg0.y((ce1) this.Y, (ce1) this.Z, (ce1) this.h0, (ll5) this.i0, (lf1) obj, o42.t0(439));
        return dj9.a;
    }

    private final Object h(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        uq4.c((bq) this.Y, (List) this.Z, (Map) this.h0, (h13) this.i0, (lf1) obj, o42.t0(9));
        return dj9.a;
    }

    private final Object i(Object obj, Object obj2) {
        a86 a86Var = (a86) this.Y;
        Bitmap bitmap = (Bitmap) this.Z;
        a86 a86Var2 = (a86) this.h0;
        zq5 zq5Var = (zq5) this.i0;
        lf1 lf1Var = (lf1) obj;
        int iIntValue = ((Integer) obj2).intValue();
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
            ll5 ll5VarH = bi1.h(rr5.B(oz.X(l68.f(il5.b, 1.0f), 1.0f, false), hk7.b(8.0f)), -72057594037927936L, oz.z);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = new m22(a86Var, (byte) 6);
                b33Var.k0(objP);
            }
            ll5 ll5VarF0 = tt3.F0(ll5VarH, (h13) objP);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarF0);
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
            b33Var.b0(-1658513823);
            if (bitmap != null) {
                boolean zG = b33Var.g(bitmap);
                Object objP2 = b33Var.P();
                if (zG || objP2 == zh0Var) {
                    objP2 = new ti(bitmap);
                    b33Var.k0(objP2);
                }
                lj3 lj3Var = (lj3) objP2;
                ll5 ll5VarB2 = pe0.a.b();
                boolean zI = b33Var.i(bitmap);
                Object objP3 = b33Var.P();
                if (zI || objP3 == zh0Var) {
                    objP3 = new tk1(bitmap, a86Var2, zq5Var, a86Var);
                    b33Var.k0(objP3);
                }
                ll5 ll5VarB3 = xt8.b(ll5VarB2, bitmap, (PointerInputEventHandler) objP3);
                boolean zI2 = b33Var.i(bitmap) | b33Var.i(lj3Var);
                Object objP4 = b33Var.P();
                if (zI2 || objP4 == zh0Var) {
                    objP4 = new aa((Object) bitmap, (Object) lj3Var, (Object) a86Var, (Object) a86Var2, (Object) zq5Var, (byte) 10);
                    b33Var.k0(objP4);
                }
                l80.a(ll5VarB3, (h13) objP4, b33Var, 0);
            }
            b33Var.q(false);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object o(Object obj, Object obj2) {
        hl3 hl3Var = (hl3) this.Y;
        String str = (String) this.Z;
        String str2 = (String) this.h0;
        f13 f13Var = (f13) this.i0;
        ((Integer) obj2).getClass();
        y12.h(o42.t0(1), (lf1) obj, f13Var, hl3Var, str, str2);
        return dj9.a;
    }

    private final Object p(Object obj, Object obj2) {
        xb8 xb8Var = (xb8) this.Y;
        String str = (String) this.Z;
        String str2 = (String) this.h0;
        Context context = (Context) this.i0;
        lf1 lf1Var = (lf1) obj;
        int iIntValue = ((Integer) obj2).intValue();
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
            w02.i(str2, context, l80.K(tq1.r, "music"), un9.i(R.string.menus_d_title, b33Var), xb8Var.b, b33Var, 0);
            hl3 hl3VarK = l80.K(null, "user");
            String strI = un9.i(R.string.menus_d_artists, b33Var);
            String str3 = xb8Var.c;
            w02.i(str2, context, hl3VarK, strI, rp8.e0(str3) ? null : str3, b33Var, 0);
            w02.i(str2, context, l80.S("bookmark"), un9.i(R.string.menus_d_id, b33Var), xb8Var.a, b33Var, 0);
            w02.i(str2, context, l80.U(), un9.i(R.string.menus_d_video_mode, b33Var), str, b33Var, 0);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object q(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        ((js5) this.Y).m((fj6) this.Z, (boolean[]) this.h0, (b86) this.i0, (lf1) obj, o42.t0(3073));
        return dj9.a;
    }

    private final Object r(Object obj, Object obj2) {
        String strJ;
        ib6 ib6Var = (ib6) this.Y;
        aj0 aj0Var = (aj0) this.Z;
        zq5 zq5Var = (zq5) this.h0;
        b86 b86Var = (b86) this.i0;
        lf1 lf1Var = (lf1) obj;
        int iIntValue = ((Integer) obj2).intValue();
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
            bb6 bb6Var = ib6Var.a;
            bb6 bb6Var2 = ib6Var.b;
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = new r46((byte) 14);
                b33Var.k0(objP);
            }
            n72.b(bb6Var, bb6Var2, (h13) objP, b33Var, 384);
            pj8 pj8VarV1 = aj0Var.v1(lb6.d, b33Var, 0);
            pj8 pj8VarV12 = aj0Var.v1(lb6.e, b33Var, 0);
            if (((bb6) pj8VarV1.getValue()) == bb6.X) {
                strJ = um2.h(b33Var, 1221654557, R.string.perf_test_sub, b33Var, false);
            } else {
                b33Var.b0(1221656776);
                strJ = un9.j(R.string.perf_test_last, new Object[]{gb6.i((bb6) pj8VarV1.getValue(), b33Var), Integer.valueOf(Math.round(((Number) pj8VarV12.getValue()).floatValue()))}, b33Var);
                b33Var.q(false);
            }
            String str = strJ;
            e86 e86Var = di3.a;
            hl3 hl3VarF = wl1.f(null, "speed");
            boolean z = !(((g39) zq5Var.getValue()) instanceof f39);
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var) {
                objP2 = new ke(b86Var, zq5Var, (byte) 2);
                b33Var.k0(objP2);
            }
            am7.a(R.string.perf_test, str, hl3VarF, z, null, null, (f13) objP2, b33Var, 100663296, 232);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object s(Object obj, Object obj2) {
        hl3 hl3Var;
        String string;
        String strQ0;
        aj0 aj0Var = (aj0) this.Y;
        pj8 pj8Var = (pj8) this.Z;
        Context context = (Context) this.h0;
        zq5 zq5Var = (zq5) this.i0;
        lf1 lf1Var = (lf1) obj;
        int iIntValue = ((Integer) obj2).intValue();
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
            du6 du6Var = dg6.j;
            e86 e86Var = di3.a;
            am7.m(aj0Var, du6Var, R.string.playback_sleep_auto, null, wl1.f(null, "time_auto"), false, false, null, false, null, b33Var, 0, 8168);
            boolean zG = b33Var.g((String) pj8Var.getValue());
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (zG || objP == zh0Var) {
                u68 u68VarA = u68.Companion.a((String) pj8Var.getValue());
                Set set = u68VarA.e;
                context.getClass();
                Locale locale = context.getResources().getConfiguration().getLocales().get(0);
                if (locale == null) {
                    locale = Locale.getDefault();
                }
                int iOrdinal = u68VarA.a.ordinal();
                if (iOrdinal == 0) {
                    hl3Var = null;
                    string = context.getString(R.string.playback_sleep_schedule_summary, context.getString(R.string.playback_sleep_schedule_daily), u68VarA.b.a());
                    string.getClass();
                } else if (iOrdinal == 1) {
                    hl3Var = null;
                    string = context.getString(R.string.playback_sleep_schedule_summary_week, u68VarA.c.a(), u68VarA.d.a());
                    string.getClass();
                } else {
                    if (iOrdinal != 2) {
                        k91.d();
                        return null;
                    }
                    if (set.isEmpty()) {
                        strQ0 = context.getString(R.string.playback_sleep_schedule_no_days);
                        strQ0.getClass();
                    } else {
                        strQ0 = i81.Q0(i81.j1(set), ", ", null, null, new y97(locale, u68VarA, (byte) 24), 30);
                    }
                    objP = strQ0;
                    hl3Var = null;
                    b33Var.k0(objP);
                }
                objP = string;
                b33Var.k0(objP);
            } else {
                hl3Var = null;
            }
            String str = (String) objP;
            hl3 hl3VarF = wl1.f(hl3Var, "event_repeat");
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var) {
                objP2 = new o56(zq5Var, (byte) 9);
                b33Var.k0(objP2);
            }
            am7.a(R.string.playback_sleep_repeat, str, hl3VarF, false, null, null, (f13) objP2, b33Var, 100663296, 248);
            am7.m(aj0Var, dg6.l, R.string.playback_sleep_stop_at_end, null, wl1.f(hl3Var, "more_time"), false, false, null, false, null, b33Var, 0, 8168);
            am7.m(aj0Var, dg6.m, R.string.playback_sleep_fade, null, wl1.f(hl3Var, "timer_down"), false, false, null, false, null, b33Var, 0, 8168);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object t(Object obj, Object obj2) {
        th6 th6Var = (th6) this.Y;
        bq bqVar = (bq) this.Z;
        ej6 ej6Var = (ej6) this.h0;
        h13 h13Var = (h13) this.i0;
        lf1 lf1Var = (lf1) obj;
        int iIntValue = ((Integer) obj2).intValue();
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
            boolean zG = b33Var.g(ej6Var) | b33Var.g(h13Var);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (zG || objP == zh0Var) {
                objP = new ri6(ej6Var, h13Var, (byte) 0);
                b33Var.k0(objP);
            }
            h13 h13Var2 = (h13) objP;
            boolean zG2 = b33Var.g(ej6Var);
            Object objP2 = b33Var.P();
            if (zG2 || objP2 == zh0Var) {
                objP2 = new gq(ej6Var, (byte) 8);
                b33Var.k0(objP2);
            }
            tt3.t(th6Var, bqVar, ej6Var, h13Var2, (f13) objP2, b33Var, 72);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0508  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x052b  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x05d2  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x05f8  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0621  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0665  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0d34  */
    @Override // defpackage.v13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(Object obj, Object obj2) {
        boolean z;
        Object objM;
        boolean z2;
        boolean z3;
        Object obj3;
        int i;
        boolean z4;
        String strJ;
        int i2;
        int i3;
        boolean zI;
        Object obj4;
        boolean zI2;
        boolean z5;
        Object obj5;
        boolean zI3;
        Object obj6;
        boolean zI4;
        Object obj7;
        boolean z6;
        byte b = this.X;
        il5 il5Var = il5.b;
        do3 do3Var = p74.W0;
        byte b2 = 6;
        byte b3 = 10;
        zh0 zh0Var = kf1.a;
        byte b4 = 0;
        Object obj8 = this.Z;
        dj9 dj9Var = dj9.a;
        Object obj9 = this.i0;
        Object obj10 = this.h0;
        Object obj11 = this.Y;
        switch (b) {
            case 0:
                jh4 jh4Var = (jh4) obj11;
                ih4 ih4Var = (ih4) obj8;
                wp7 wp7Var = (wp7) obj10;
                k76 k76Var = (k76) obj9;
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                } else if (jh4Var != null) {
                    String str = jh4Var.a;
                    if (ih4Var != null) {
                        b33Var.b0(169588291);
                        boolean zG = b33Var.g(jh4Var) | b33Var.g(ih4Var);
                        Object objP = b33Var.P();
                        Object obj12 = objP;
                        if (zG || objP == zh0Var) {
                            List listY = r55.Y(str.substring(ih4Var.f, ih4Var.g));
                            ArrayList arrayList = ih4Var.h;
                            ArrayList arrayList2 = new ArrayList();
                            int size = arrayList.size();
                            int i4 = 0;
                            while (i4 < size) {
                                Object obj13 = arrayList.get(i4);
                                i4++;
                                ps3 ps3Var = (ps3) jh4Var.c.get((String) obj13);
                                if (ps3Var != null) {
                                    arrayList2.add(ps3Var);
                                }
                            }
                            ArrayList arrayList3 = new ArrayList(j81.r0(arrayList2, 10));
                            int size2 = arrayList2.size();
                            int i5 = 0;
                            while (i5 < size2) {
                                Object obj14 = arrayList2.get(i5);
                                i5++;
                                ps3 ps3Var2 = (ps3) obj14;
                                arrayList3.add(str.substring(ps3Var2.X, ps3Var2.Y + 1));
                            }
                            ArrayList arrayListB1 = i81.b1(listY, arrayList3);
                            ArrayList arrayList4 = new ArrayList();
                            int size3 = arrayListB1.size();
                            int i6 = 0;
                            while (i6 < size3) {
                                Object obj15 = arrayListB1.get(i6);
                                i6++;
                                n81.v0(arrayList4, rp8.s0((String) obj15, new String[]{"\n\n"}, 6));
                            }
                            ArrayList arrayList5 = new ArrayList(j81.r0(arrayList4, 10));
                            int size4 = arrayList4.size();
                            int i7 = 0;
                            while (i7 < size4) {
                                Object obj16 = arrayList4.get(i7);
                                i7++;
                                arrayList5.add(rp8.F0((String) obj16).toString());
                            }
                            ArrayList arrayList6 = new ArrayList();
                            int size5 = arrayList5.size();
                            int i8 = 0;
                            while (i8 < size5) {
                                Object obj17 = arrayList5.get(i8);
                                i8++;
                                if (!rp8.e0((String) obj17)) {
                                    arrayList6.add(obj17);
                                }
                            }
                            b33Var.k0(arrayList6);
                            obj12 = arrayList6;
                        }
                        List list = (List) obj12;
                        b89 b89Var = new b89(0L, hk8.h(11), null, aw2.Z, 0L, null, 0, hk8.h(15), null, 16646109);
                        mp2 mp2Var = l68.c;
                        z46 z46Var = new z46(20.0f, 8.0f, 20.0f, wp7Var.h.a() + 32.0f + 0.0f);
                        boolean zI5 = b33Var.i(list) | b33Var.g(k76Var) | b33Var.g(b89Var);
                        Object objP2 = b33Var.P();
                        Object obj18 = objP2;
                        if (zI5 || objP2 == zh0Var) {
                            ox3 ox3Var = new ox3(list, k76Var, b89Var, (byte) 3);
                            b33Var.k0(ox3Var);
                            obj18 = ox3Var;
                        }
                        e32.b(mp2Var, null, z46Var, false, null, null, null, false, null, (h13) obj18, b33Var, 6, 506);
                        b33Var.q(false);
                    } else {
                        b33Var.b0(170628093);
                        b33Var.q(false);
                    }
                }
                return dj9Var;
            case 1:
                ((Integer) obj2).getClass();
                dt1.w((r10) obj11, (v13) obj8, (f13) obj10, (f13) obj9, (lf1) obj, o42.t0(3121));
                return dj9Var;
            case 2:
                bq bqVar = (bq) obj11;
                q7 q7Var = (q7) obj8;
                pj8 pj8Var = (pj8) obj10;
                zq5 zq5Var = (zq5) obj9;
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                b33 b33Var2 = (b33) lf1Var2;
                if (b33Var2.S(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                    String strI = un9.i(R.string.profile_share_stats, b33Var2);
                    boolean zBooleanValue = ((Boolean) pj8Var.getValue()).booleanValue();
                    boolean zI6 = b33Var2.i(bqVar) | b33Var2.i(q7Var);
                    Object objP3 = b33Var2.P();
                    if (zI6 || objP3 == zh0Var) {
                        objP3 = new y(bqVar, q7Var, (byte) 29);
                        b33Var2.k0(objP3);
                    }
                    y32.a(strI, zBooleanValue, (h13) objP3, b33Var2, 0);
                    String strI2 = un9.i(R.string.profile_view_public, b33Var2);
                    Object objP4 = b33Var2.P();
                    if (objP4 == zh0Var) {
                        objP4 = new p(zq5Var, (byte) 23);
                        b33Var2.k0(objP4);
                    }
                    y32.b(strI2, (f13) objP4, false, false, false, null, b33Var2, 48, 60);
                } else {
                    b33Var2.V();
                }
                return dj9Var;
            case 3:
                ll5 ll5Var = (ll5) obj11;
                zq5 zq5Var2 = (zq5) obj8;
                ce1 ce1Var = (ce1) obj10;
                qa0 qa0Var = (qa0) obj9;
                lf1 lf1Var3 = (lf1) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                b33 b33Var3 = (b33) lf1Var3;
                if (b33Var3.S(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    Object objP5 = b33Var3.P();
                    if (objP5 == zh0Var) {
                        objP5 = new q8(zq5Var2, (byte) 8);
                        b33Var3.k0(objP5);
                    }
                    ll5 ll5VarF0 = dt1.f0(ll5Var, (h13) objP5);
                    b85 b85VarC = de0.c(t.j0, true);
                    int iHashCode = Long.hashCode(b33Var3.U);
                    sb6 sb6VarM = b33Var3.m();
                    ll5 ll5VarB = bi1.B(b33Var3, ll5VarF0);
                    ff1.l.getClass();
                    b33Var3.e0();
                    if (b33Var3.T) {
                        b33Var3.l(do3Var);
                    } else {
                        b33Var3.n0();
                    }
                    nl8.B(b33Var3, t.O0, b85VarC);
                    nl8.B(b33Var3, t.N0, sb6VarM);
                    nl8.B(b33Var3, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var3);
                    nl8.B(b33Var3, t.M0, ll5VarB);
                    ce1Var.l(b33Var3, 0);
                    Object objP6 = b33Var3.P();
                    if (objP6 == zh0Var) {
                        objP6 = new p(zq5Var2, (byte) 29);
                        b33Var3.k0(objP6);
                    }
                    qa0Var.b((f13) objP6, b33Var3, 6);
                    b33Var3.q(true);
                } else {
                    b33Var3.V();
                }
                return dj9Var;
            case 4:
                ((Integer) obj2).getClass();
                r55.e((rb8) obj11, (c21) obj8, (z01) obj10, (f13) obj9, (lf1) obj, o42.t0(73));
                return dj9Var;
            case 5:
                ((Integer) obj2).getClass();
                s55.f((rb8) obj11, (c21) obj8, (z11) obj10, (f13) obj9, (lf1) obj, o42.t0(3593));
                return dj9Var;
            case 6:
                f13 f13Var = (f13) obj11;
                oc9 oc9Var = (oc9) obj8;
                ny3 ny3Var = (ny3) obj10;
                zq5 zq5Var3 = (zq5) obj9;
                lf1 lf1Var4 = (lf1) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                b33 b33Var4 = (b33) lf1Var4;
                if (b33Var4.S(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    b85 b85VarC2 = de0.c(t.j0, false);
                    int iHashCode2 = Long.hashCode(b33Var4.U);
                    sb6 sb6VarM2 = b33Var4.m();
                    ll5 ll5VarB2 = bi1.B(b33Var4, il5Var);
                    ff1.l.getClass();
                    b33Var4.e0();
                    if (b33Var4.T) {
                        b33Var4.l(do3Var);
                    } else {
                        b33Var4.n0();
                    }
                    nl8.B(b33Var4, t.O0, b85VarC2);
                    nl8.B(b33Var4, t.N0, sb6VarM2);
                    nl8.B(b33Var4, t.P0, Integer.valueOf(iHashCode2));
                    nl8.y(b33Var4);
                    nl8.B(b33Var4, t.M0, ll5VarB2);
                    gf8.s(0, b33Var4, f13Var, false);
                    boolean zBooleanValue2 = ((Boolean) zq5Var3.getValue()).booleanValue();
                    Object objP7 = b33Var4.P();
                    if (objP7 == zh0Var) {
                        objP7 = new za0(zq5Var3, (byte) 15);
                        b33Var4.k0(objP7);
                    }
                    nc1.k(zBooleanValue2, (f13) objP7, oc9Var, ny3Var, b33Var4, 48);
                    b33Var4.q(true);
                } else {
                    b33Var4.V();
                }
                return dj9Var;
            case 7:
                ((Integer) obj2).getClass();
                nc1.g((m38) obj11, (ny3) obj8, (f13) obj10, (String) obj9, (lf1) obj, o42.t0(1));
                return dj9Var;
            case 8:
                oe9 oe9Var = (oe9) obj11;
                hq2 hq2Var = (hq2) obj8;
                ce1 ce1Var2 = (ce1) obj9;
                lf1 lf1Var5 = (lf1) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                b33 b33Var5 = (b33) lf1Var5;
                if (b33Var5.S(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    bh9 bh9Var = mj7.n;
                    if (oe9Var.h()) {
                        z = false;
                        objM = fo0.m(b33Var5, 1666827533, false, oe9Var);
                    } else {
                        b33Var5.b0(1666573488);
                        boolean zG2 = b33Var5.g(oe9Var);
                        objM = b33Var5.P();
                        if (zG2 || objM == zh0Var) {
                            z88 z88VarC = ww6.c();
                            h13 h13VarE = z88VarC != null ? z88VarC.e() : null;
                            z88 z88VarG = ww6.g(z88VarC);
                            try {
                                Object objC = oe9Var.c();
                                ww6.v(z88VarC, z88VarG, h13VarE);
                                b33Var5.k0(objC);
                                objM = objC;
                            } catch (Throwable th) {
                                ww6.v(z88VarC, z88VarG, h13VarE);
                                throw th;
                            }
                        }
                        z = false;
                        b33Var5.q(false);
                    }
                    b33Var5.b0(1378811975);
                    float f = tt3.o0(objM, obj10) ? 1.0f : 0.0f;
                    b33Var5.q(z);
                    Float fValueOf = Float.valueOf(f);
                    boolean zG3 = b33Var5.g(oe9Var);
                    Object objP8 = b33Var5.P();
                    Object obj19 = objP8;
                    if (zG3 || objP8 == zh0Var) {
                        j12 j12VarB = o98.b(new e91(oe9Var, (byte) 10));
                        b33Var5.k0(j12VarB);
                        obj19 = j12VarB;
                    }
                    Object value = ((pj8) obj19).getValue();
                    b33Var5.b0(1378811975);
                    float f2 = tt3.o0(value, obj10) ? 1.0f : 0.0f;
                    b33Var5.q(false);
                    Float fValueOf2 = Float.valueOf(f2);
                    boolean zG4 = b33Var5.g(oe9Var);
                    Object objP9 = b33Var5.P();
                    Object obj20 = objP9;
                    if (zG4 || objP9 == zh0Var) {
                        j12 j12VarB2 = o98.b(new e91(oe9Var, (byte) 11));
                        b33Var5.k0(j12VarB2);
                        obj20 = j12VarB2;
                    }
                    b33Var5.b0(955869654);
                    b33Var5.q(false);
                    le9 le9VarL = kl8.l(oe9Var, fValueOf, fValueOf2, hq2Var, bh9Var, b33Var5, 0);
                    boolean zG5 = b33Var5.g(le9VarL);
                    Object objP10 = b33Var5.P();
                    Object obj21 = objP10;
                    if (zG5 || objP10 == zh0Var) {
                        lq lqVar = new lq(le9VarL, (byte) 5);
                        b33Var5.k0(lqVar);
                        obj21 = lqVar;
                    }
                    ll5 ll5VarC = yd5.C(il5Var, (h13) obj21);
                    b85 b85VarC3 = de0.c(t.j0, false);
                    int iHashCode3 = Long.hashCode(b33Var5.U);
                    sb6 sb6VarM3 = b33Var5.m();
                    ll5 ll5VarB3 = bi1.B(b33Var5, ll5VarC);
                    ff1.l.getClass();
                    b33Var5.e0();
                    if (b33Var5.T) {
                        b33Var5.l(do3Var);
                    } else {
                        b33Var5.n0();
                    }
                    nl8.B(b33Var5, t.O0, b85VarC3);
                    nl8.B(b33Var5, t.N0, sb6VarM3);
                    nl8.s(b33Var5, Integer.valueOf(iHashCode3));
                    nl8.y(b33Var5);
                    nl8.B(b33Var5, t.M0, ll5VarB3);
                    ce1Var2.d(obj10, b33Var5, 0);
                    b33Var5.q(true);
                } else {
                    b33Var5.V();
                }
                return dj9Var;
            case 9:
                b91 b91Var = (b91) obj11;
                u08 u08Var = (u08) obj8;
                rh9 rh9Var = (rh9) obj10;
                v13 v13Var = (v13) obj9;
                lf1 lf1Var6 = (lf1) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                b33 b33Var6 = (b33) lf1Var6;
                if (b33Var6.S(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    j75.c(b91Var, u08Var, rh9Var, v13Var, b33Var6, 0);
                } else {
                    b33Var6.V();
                }
                return dj9Var;
            case DictionaryEntry.BASE_FORM /* 10 */:
                ((Integer) obj2).getClass();
                s38.t((rs7) obj11, (ce3) obj8, (wp7) obj10, (ny3) obj9, (lf1) obj, o42.t0(513));
                return dj9Var;
            case DictionaryEntry.READING /* 11 */:
                ((Integer) obj2).getClass();
                s38.l((List) obj11, (ce3) obj8, (wp7) obj10, (ny3) obj9, (lf1) obj, o42.t0(513));
                return dj9Var;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                ((Integer) obj2).getClass();
                i52.b((hq1) obj11, (gq1) obj8, (f13) obj10, (h13) obj9, (lf1) obj, o42.t0(393));
                return dj9Var;
            case 13:
                rr5.Y((im1) obj11, null, null, new dy3((aj0) obj8, ((Float) obj).floatValue(), (ew3) obj10, ((Float) obj2).floatValue(), null), 3);
                ((zq5) obj9).setValue(Boolean.FALSE);
                return dj9Var;
            case 14:
                ew3 ew3Var = (ew3) obj11;
                aj0 aj0Var = (aj0) obj8;
                Context context = (Context) obj10;
                zq5 zq5Var4 = (zq5) obj9;
                lf1 lf1Var7 = (lf1) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                b33 b33Var7 = (b33) lf1Var7;
                if (b33Var7.S(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    String strI3 = un9.i(R.string.island_show_sub, b33Var7);
                    boolean z7 = ew3Var.a;
                    e86 e86Var = di3.a;
                    hl3 hl3VarF = wl1.f(null, "island");
                    boolean zI7 = b33Var7.i(aj0Var) | b33Var7.i(context);
                    Object objP11 = b33Var7.P();
                    if (zI7 || objP11 == zh0Var) {
                        objP11 = new mj1(context, aj0Var);
                        b33Var7.k0(objP11);
                    }
                    ky3.o(R.string.island_show, strI3, z7, null, false, hl3VarF, (h13) objP11, b33Var7, 0, 16);
                    String strI4 = un9.i(((Boolean) zq5Var4.getValue()).booleanValue() ? R.string.island_permission_ok : R.string.island_permission_missing, b33Var7);
                    hl3 hl3VarF2 = ((Boolean) zq5Var4.getValue()).booleanValue() ? wl1.f(null, "check") : wl1.f(tq1.e, "close");
                    boolean zI8 = b33Var7.i(context);
                    Object objP12 = b33Var7.P();
                    if (zI8 || objP12 == zh0Var) {
                        objP12 = new l(context, (byte) 10);
                        b33Var7.k0(objP12);
                    }
                    am7.a(R.string.island_permission, strI4, hl3VarF2, false, null, null, (f13) objP12, b33Var7, 0, 248);
                } else {
                    b33Var7.V();
                }
                return dj9Var;
            case 15:
                ew3 ew3Var2 = (ew3) obj11;
                aj0 aj0Var2 = (aj0) obj8;
                zq5 zq5Var5 = (zq5) obj10;
                zq5 zq5Var6 = (zq5) obj9;
                lf1 lf1Var8 = (lf1) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                b33 b33Var8 = (b33) lf1Var8;
                if (b33Var8.S(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    ly3 ly3Var = ew3Var2.b;
                    float f3 = ew3Var2.k;
                    hl3 hl3VarK = l80.K(null, "palette");
                    oe1 oe1Var = new oe1((byte) 9);
                    oe1 oe1Var2 = new oe1(b3);
                    boolean zI9 = b33Var8.i(aj0Var2);
                    Object objP13 = b33Var8.P();
                    Object obj22 = objP13;
                    if (zI9 || objP13 == zh0Var) {
                        fw fwVar = new fw(aj0Var2, b2);
                        b33Var8.k0(fwVar);
                        obj22 = fwVar;
                    }
                    ky3.a(R.string.island_style, ly3.l0, ly3Var, null, hl3VarK, false, oe1Var, oe1Var2, (h13) obj22, b33Var8, 0, 32);
                    float f4 = ew3Var2.c;
                    x31 x31Var = new x31(0.0f, 100.0f);
                    String strO = fo0.o(k75.m0(f4), "%");
                    hl3 hl3VarK2 = l80.K(null, "crop");
                    boolean zI10 = b33Var8.i(ew3Var2);
                    Object objP14 = b33Var8.P();
                    Object obj23 = objP14;
                    if (zI10 || objP14 == zh0Var) {
                        zx3 zx3Var = new zx3(ew3Var2, zq5Var5, (byte) 1);
                        b33Var8.k0(zx3Var);
                        obj23 = zx3Var;
                    }
                    h13 h13Var = (h13) obj23;
                    boolean zI11 = b33Var8.i(aj0Var2);
                    Object objP15 = b33Var8.P();
                    Object obj24 = objP15;
                    if (zI11 || objP15 == zh0Var) {
                        wx3 wx3Var = new wx3(aj0Var2, zq5Var5, (byte) 2);
                        b33Var8.k0(wx3Var);
                        obj24 = wx3Var;
                    }
                    ky3.m(R.string.island_roundness, f4, x31Var, 0, strO, null, hl3VarK2, h13Var, (h13) obj24, b33Var8, 3072);
                    float f5 = ew3Var2.d;
                    x31 x31Var2 = new x31(60.0f, 100.0f);
                    String strO2 = fo0.o(k75.m0(f5), "%");
                    hl3 hl3VarK3 = l80.K(null, "contrast");
                    boolean zI12 = b33Var8.i(ew3Var2);
                    Object objP16 = b33Var8.P();
                    Object obj25 = objP16;
                    if (zI12 || objP16 == zh0Var) {
                        zx3 zx3Var2 = new zx3(ew3Var2, zq5Var5, (byte) 2);
                        b33Var8.k0(zx3Var2);
                        obj25 = zx3Var2;
                    }
                    h13 h13Var2 = (h13) obj25;
                    boolean zI13 = b33Var8.i(aj0Var2);
                    Object objP17 = b33Var8.P();
                    Object obj26 = objP17;
                    if (zI13 || objP17 == zh0Var) {
                        wx3 wx3Var2 = new wx3(aj0Var2, zq5Var5, (byte) 3);
                        b33Var8.k0(wx3Var2);
                        obj26 = wx3Var2;
                    }
                    ky3.m(R.string.island_opacity, f5, x31Var2, 0, strO2, null, hl3VarK3, h13Var2, (h13) obj26, b33Var8, 3072);
                    Integer num = null;
                    ly3 ly3Var2 = ly3.i0;
                    if (ly3Var == ly3Var2) {
                        b33Var8.b0(2061570313);
                        float f6 = ew3Var2.e;
                        x31 x31Var3 = new x31(0.0f, 100.0f);
                        String strO3 = fo0.o(k75.m0(f6), "%");
                        hl3 hl3VarK4 = l80.K(null, "contrast");
                        boolean zI14 = b33Var8.i(ew3Var2);
                        Object objP18 = b33Var8.P();
                        Object obj27 = objP18;
                        if (zI14 || objP18 == zh0Var) {
                            zx3 zx3Var3 = new zx3(ew3Var2, zq5Var5, (byte) 3);
                            b33Var8.k0(zx3Var3);
                            obj27 = zx3Var3;
                        }
                        h13 h13Var3 = (h13) obj27;
                        boolean zI15 = b33Var8.i(aj0Var2);
                        Object objP19 = b33Var8.P();
                        Object obj28 = objP19;
                        if (zI15 || objP19 == zh0Var) {
                            wx3 wx3Var3 = new wx3(aj0Var2, zq5Var5, (byte) 4);
                            b33Var8.k0(wx3Var3);
                            obj28 = wx3Var3;
                        }
                        ky3.m(R.string.island_cover_blur, f6, x31Var3, 0, strO3, null, hl3VarK4, h13Var3, (h13) obj28, b33Var8, 3072);
                        num = null;
                        z2 = false;
                        b33Var8.q(false);
                    } else {
                        z2 = false;
                        b33Var8.b0(2061796148);
                        b33Var8.q(false);
                    }
                    if (ly3Var == ly3Var2 || ly3Var == ly3.Y) {
                        b33Var8.b0(2061886110);
                        float f7 = ew3Var2.f;
                        x31 x31Var4 = new x31(0.0f, 100.0f);
                        String strO4 = fo0.o(k75.m0(f7), "%");
                        hl3 hl3VarK5 = l80.K(null, "gradient");
                        boolean zI16 = b33Var8.i(ew3Var2);
                        Object objP20 = b33Var8.P();
                        Object obj29 = objP20;
                        if (zI16 || objP20 == zh0Var) {
                            zx3 zx3Var4 = new zx3(ew3Var2, zq5Var5, (byte) 4);
                            b33Var8.k0(zx3Var4);
                            obj29 = zx3Var4;
                        }
                        h13 h13Var4 = (h13) obj29;
                        boolean zI17 = b33Var8.i(aj0Var2);
                        Object objP21 = b33Var8.P();
                        if (zI17 || objP21 == zh0Var) {
                            z3 = false;
                            wx3 wx3Var4 = new wx3(aj0Var2, zq5Var5, false ? 1 : 0);
                            b33Var8.k0(wx3Var4);
                            obj3 = wx3Var4;
                        } else {
                            z3 = false;
                            obj3 = objP21;
                        }
                        ky3.m(R.string.island_shine, f7, x31Var4, 0, strO4, num, hl3VarK5, h13Var4, (h13) obj3, b33Var8, 3072);
                        b33Var8.q(z3);
                    } else {
                        b33Var8.b0(2062091764);
                        b33Var8.q(z2);
                    }
                    if (ly3Var == ly3.j0) {
                        b33Var8.b0(2062149176);
                        int i9 = ew3Var2.g;
                        Object objP22 = b33Var8.P();
                        Object obj30 = objP22;
                        if (objP22 == zh0Var) {
                            yh2 yh2Var = new yh2(zq5Var6, (byte) 25);
                            b33Var8.k0(yh2Var);
                            obj30 = yh2Var;
                        }
                        ky3.c(R.string.island_top_color, i9, null, (f13) obj30, b33Var8, 24576, 8);
                        int i10 = ew3Var2.h;
                        Object objP23 = b33Var8.P();
                        Object obj31 = objP23;
                        if (objP23 == zh0Var) {
                            yh2 yh2Var2 = new yh2(zq5Var6, (byte) 26);
                            b33Var8.k0(yh2Var2);
                            obj31 = yh2Var2;
                        }
                        ky3.c(R.string.island_bottom_color, i10, null, (f13) obj31, b33Var8, 24576, 8);
                        b33Var8.q(false);
                    } else {
                        b33Var8.b0(2062391348);
                        b33Var8.q(false);
                    }
                    int i11 = ew3Var2.i;
                    Object objP24 = b33Var8.P();
                    Object obj32 = objP24;
                    if (objP24 == zh0Var) {
                        yh2 yh2Var3 = new yh2(zq5Var6, (byte) 27);
                        b33Var8.k0(yh2Var3);
                        obj32 = yh2Var3;
                    }
                    ky3.c(R.string.island_text_color, i11, null, (f13) obj32, b33Var8, 24576, 8);
                    int i12 = ew3Var2.j;
                    String strI5 = un9.i(R.string.island_accent_suffix, b33Var8);
                    Object objP25 = b33Var8.P();
                    Object obj33 = objP25;
                    if (objP25 == zh0Var) {
                        yh2 yh2Var4 = new yh2(zq5Var6, (byte) 28);
                        b33Var8.k0(yh2Var4);
                        obj33 = yh2Var4;
                    }
                    ky3.c(R.string.island_accent_color, i12, strI5, (f13) obj33, b33Var8, 24576, 0);
                    List listZ = r55.Z(Float.valueOf(-1.0f), Float.valueOf(0.0f), Float.valueOf(1.0f), Float.valueOf(2.0f), Float.valueOf(3.0f), Float.valueOf(4.0f));
                    Iterator it = listZ.iterator();
                    int i13 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i = -1;
                        } else if (((Number) it.next()).floatValue() == f3) {
                            i = i13;
                        } else {
                            i13++;
                        }
                    }
                    if (i < 0) {
                        i = 0;
                    }
                    if (f3 < 0.0f) {
                        i2 = 1036377369;
                        i3 = R.string.island_border_auto;
                        z4 = false;
                    } else {
                        z4 = false;
                        if (f3 == 0.0f) {
                            i2 = 1036380217;
                            i3 = R.string.island_border_none;
                        } else {
                            b33Var8.b0(1036382537);
                            strJ = un9.j(R.string.island_dp, new Object[]{Integer.valueOf((int) f3)}, b33Var8);
                            b33Var8.q(false);
                            String str2 = strJ;
                            float f8 = i;
                            x31 x31Var5 = new x31(0.0f, 5.0f);
                            hl3 hl3VarK6 = l80.K(null, "crop");
                            zI = b33Var8.i(ew3Var2) | b33Var8.g(listZ);
                            Object objP26 = b33Var8.P();
                            obj4 = objP26;
                            if (!zI || objP26 == zh0Var) {
                                xx3 xx3Var = new xx3(ew3Var2, listZ, zq5Var5, (byte) 0);
                                b33Var8.k0(xx3Var);
                                obj4 = xx3Var;
                            }
                            h13 h13Var5 = (h13) obj4;
                            zI2 = b33Var8.i(aj0Var2) | b33Var8.g(listZ);
                            Object objP27 = b33Var8.P();
                            if (!zI2 || objP27 == zh0Var) {
                                z5 = false;
                                yx3 yx3Var = new yx3(listZ, aj0Var2, zq5Var5, false ? 1 : 0);
                                b33Var8.k0(yx3Var);
                                obj5 = yx3Var;
                            } else {
                                z5 = false;
                                obj5 = objP27;
                            }
                            ky3.m(R.string.island_border_width, f8, x31Var5, 4, str2, null, hl3VarK6, h13Var5, (h13) obj5, b33Var8, 3072);
                            if (f3 != 0.0f) {
                                b33Var8.b0(2063628372);
                            } else {
                                b33Var8.b0(1036396789);
                                int i14 = ew3Var2.l;
                                Object objP28 = b33Var8.P();
                                Object obj34 = objP28;
                                if (objP28 == zh0Var) {
                                    yh2 yh2Var5 = new yh2(zq5Var6, (byte) 29);
                                    b33Var8.k0(yh2Var5);
                                    obj34 = yh2Var5;
                                }
                                ky3.c(R.string.island_border_color, i14, null, (f13) obj34, b33Var8, 24576, 8);
                                z5 = false;
                            }
                            b33Var8.q(z5);
                            String strI6 = un9.i(R.string.island_glow_sub, b33Var8);
                            boolean z8 = ew3Var2.m;
                            hl3 hl3VarK7 = l80.K(null, "gradient");
                            zI3 = b33Var8.i(aj0Var2);
                            Object objP29 = b33Var8.P();
                            obj6 = objP29;
                            if (!zI3 || objP29 == zh0Var) {
                                fw fwVar2 = new fw(aj0Var2, (byte) 2);
                                b33Var8.k0(fwVar2);
                                obj6 = fwVar2;
                            }
                            Integer num2 = null;
                            ky3.o(R.string.island_glow, strI6, z8, null, false, hl3VarK7, (h13) obj6, b33Var8, 0, 16);
                            if (ew3Var2.m) {
                                b33Var8.b0(2064563828);
                                b33Var8.q(false);
                            } else {
                                b33Var8.b0(2063828663);
                                float f9 = ew3Var2.n;
                                x31 x31Var6 = new x31(0.0f, 100.0f);
                                String strO5 = fo0.o(k75.m0(f9), "%");
                                hl3 hl3VarK8 = l80.K(null, "tune");
                                boolean zI18 = b33Var8.i(ew3Var2);
                                Object objP30 = b33Var8.P();
                                Object obj35 = objP30;
                                if (zI18 || objP30 == zh0Var) {
                                    zx3 zx3Var5 = new zx3(ew3Var2, zq5Var5, (byte) 0);
                                    b33Var8.k0(zx3Var5);
                                    obj35 = zx3Var5;
                                }
                                h13 h13Var6 = (h13) obj35;
                                boolean zI19 = b33Var8.i(aj0Var2);
                                Object objP31 = b33Var8.P();
                                Object obj36 = objP31;
                                if (zI19 || objP31 == zh0Var) {
                                    wx3 wx3Var5 = new wx3(aj0Var2, zq5Var5, (byte) 1);
                                    b33Var8.k0(wx3Var5);
                                    obj36 = wx3Var5;
                                }
                                ky3.m(R.string.island_glow_intensity, f9, x31Var6, 0, strO5, null, hl3VarK8, h13Var6, (h13) obj36, b33Var8, 3072);
                                num2 = null;
                                k53 k53Var = ew3Var2.o;
                                hl3 hl3VarK9 = l80.K(null, "palette");
                                oe1 oe1Var3 = new oe1((byte) 11);
                                boolean zI20 = b33Var8.i(aj0Var2);
                                Object objP32 = b33Var8.P();
                                Object obj37 = objP32;
                                if (zI20 || objP32 == zh0Var) {
                                    fw fwVar3 = new fw(aj0Var2, (byte) 3);
                                    b33Var8.k0(fwVar3);
                                    obj37 = fwVar3;
                                }
                                ky3.a(R.string.island_glow_color, k53.i0, k53Var, null, hl3VarK9, false, oe1Var3, null, (h13) obj37, b33Var8, 0, 160);
                                b33Var8.q(false);
                            }
                            in1 in1Var = ew3Var2.p;
                            hl3 hl3VarK10 = l80.K(null, "album");
                            oe1 oe1Var4 = new oe1((byte) 12);
                            zI4 = b33Var8.i(aj0Var2);
                            Object objP33 = b33Var8.P();
                            obj7 = objP33;
                            if (!zI4 || objP33 == zh0Var) {
                                fw fwVar4 = new fw(aj0Var2, (byte) 4);
                                b33Var8.k0(fwVar4);
                                obj7 = fwVar4;
                            }
                            ky3.a(R.string.island_cover_shape, in1.h0, in1Var, num2, hl3VarK10, false, oe1Var4, null, (h13) obj7, b33Var8, 0, 160);
                            if (ew3Var2.p != in1.Y) {
                                b33Var8.b0(1036440084);
                                String strI7 = un9.i(R.string.island_spin_sub, b33Var8);
                                boolean z9 = ew3Var2.q;
                                hl3 hl3VarK11 = l80.K(null, "sync");
                                boolean zI21 = b33Var8.i(aj0Var2);
                                Object objP34 = b33Var8.P();
                                Object obj38 = objP34;
                                if (zI21 || objP34 == zh0Var) {
                                    fw fwVar5 = new fw(aj0Var2, (byte) 5);
                                    b33Var8.k0(fwVar5);
                                    obj38 = fwVar5;
                                }
                                ky3.o(R.string.island_spin, strI7, z9, num2, false, hl3VarK11, (h13) obj38, b33Var8, 0, 16);
                                z6 = false;
                            } else {
                                z6 = false;
                                b33Var8.b0(2065000308);
                            }
                            b33Var8.q(z6);
                        }
                    }
                    strJ = um2.h(b33Var8, i2, i3, b33Var8, z4);
                    String str22 = strJ;
                    float f82 = i;
                    x31 x31Var52 = new x31(0.0f, 5.0f);
                    hl3 hl3VarK62 = l80.K(null, "crop");
                    zI = b33Var8.i(ew3Var2) | b33Var8.g(listZ);
                    Object objP262 = b33Var8.P();
                    obj4 = objP262;
                    if (!zI) {
                        xx3 xx3Var2 = new xx3(ew3Var2, listZ, zq5Var5, (byte) 0);
                        b33Var8.k0(xx3Var2);
                        obj4 = xx3Var2;
                        h13 h13Var52 = (h13) obj4;
                        zI2 = b33Var8.i(aj0Var2) | b33Var8.g(listZ);
                        Object objP272 = b33Var8.P();
                        if (zI2) {
                            z5 = false;
                            yx3 yx3Var2 = new yx3(listZ, aj0Var2, zq5Var5, false ? 1 : 0);
                            b33Var8.k0(yx3Var2);
                            obj5 = yx3Var2;
                            ky3.m(R.string.island_border_width, f82, x31Var52, 4, str22, null, hl3VarK62, h13Var52, (h13) obj5, b33Var8, 3072);
                            if (f3 != 0.0f) {
                            }
                            b33Var8.q(z5);
                            String strI62 = un9.i(R.string.island_glow_sub, b33Var8);
                            boolean z82 = ew3Var2.m;
                            hl3 hl3VarK72 = l80.K(null, "gradient");
                            zI3 = b33Var8.i(aj0Var2);
                            Object objP292 = b33Var8.P();
                            obj6 = objP292;
                            if (!zI3) {
                                fw fwVar22 = new fw(aj0Var2, (byte) 2);
                                b33Var8.k0(fwVar22);
                                obj6 = fwVar22;
                                Integer num22 = null;
                                ky3.o(R.string.island_glow, strI62, z82, null, false, hl3VarK72, (h13) obj6, b33Var8, 0, 16);
                                if (ew3Var2.m) {
                                }
                                in1 in1Var2 = ew3Var2.p;
                                hl3 hl3VarK102 = l80.K(null, "album");
                                oe1 oe1Var42 = new oe1((byte) 12);
                                zI4 = b33Var8.i(aj0Var2);
                                Object objP332 = b33Var8.P();
                                obj7 = objP332;
                                if (!zI4) {
                                    fw fwVar42 = new fw(aj0Var2, (byte) 4);
                                    b33Var8.k0(fwVar42);
                                    obj7 = fwVar42;
                                    ky3.a(R.string.island_cover_shape, in1.h0, in1Var2, num22, hl3VarK102, false, oe1Var42, null, (h13) obj7, b33Var8, 0, 160);
                                    if (ew3Var2.p != in1.Y) {
                                    }
                                    b33Var8.q(z6);
                                }
                            }
                        }
                    }
                } else {
                    b33Var8.V();
                }
                return dj9Var;
            case 16:
                String str3 = (String) obj11;
                yt ytVar = (yt) obj8;
                String str4 = (String) obj10;
                String str5 = (String) obj9;
                lf1 lf1Var9 = (lf1) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                b33 b33Var9 = (b33) lf1Var9;
                if (b33Var9.S(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    kz7.n(rw.Y(1658558012, new iz3(str4, str5, b4), b33Var9), str3, ytVar.d, 0.0f, null, b33Var9, 6, 24);
                } else {
                    b33Var9.V();
                }
                return dj9Var;
            case 17:
                ((Integer) obj2).getClass();
                f72.c((f13) obj11, (ll5) obj8, (xa4) obj10, (ma4) obj9, (lf1) obj, o42.t0(1));
                return dj9Var;
            case 18:
                return e(obj, obj2);
            case 19:
                ((Integer) obj2).getClass();
                oz.i((List) obj11, this.Z, (x13) obj10, (h13) obj9, (lf1) obj, o42.t0(1));
                return dj9Var;
            case 20:
                return g(obj, obj2);
            case 21:
                return h(obj, obj2);
            case 22:
                return i(obj, obj2);
            case 23:
                return o(obj, obj2);
            case 24:
                return p(obj, obj2);
            case 25:
                return q(obj, obj2);
            case 26:
                return r(obj, obj2);
            case 27:
                return s(obj, obj2);
            case 28:
                return t(obj, obj2);
            default:
                ((Integer) obj2).getClass();
                v62.m((String) obj11, (h13) obj8, (String) obj10, (f13) obj9, (lf1) obj, o42.t0(49));
                return dj9Var;
        }
    }

    public /* synthetic */ gh4(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
        this.h0 = obj3;
        this.i0 = obj4;
    }
}
