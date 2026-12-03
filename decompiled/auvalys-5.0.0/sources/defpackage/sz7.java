package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.content.res.Resources;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class sz7 implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;

    public /* synthetic */ sz7(g9 g9Var, la1 la1Var, f13 f13Var, th6 th6Var, Context context, List list) {
        this.X = (byte) 6;
        this.h0 = g9Var;
        this.Z = context;
        this.i0 = f13Var;
        this.Y = list;
        this.j0 = la1Var;
        this.k0 = th6Var;
    }

    private final Object e(Object obj, Object obj2, Object obj3) {
        Object next;
        String strA0;
        g9 g9Var = (g9) this.h0;
        bq bqVar = g9Var.b;
        Context context = (Context) this.Z;
        f13 f13Var = (f13) this.i0;
        List list = (List) this.Y;
        la1 la1Var = (la1) this.j0;
        th6 th6Var = (th6) this.k0;
        bi6 bi6Var = (bi6) obj;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        bi6Var.getClass();
        byte b = 4;
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((b33) lf1Var).e(bi6Var.ordinal()) ? 4 : 2;
        }
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 19) != 18)) {
            int iOrdinal = bi6Var.ordinal();
            zh0 zh0Var = kf1.a;
            switch (iOrdinal) {
                case 9:
                    b33Var.b0(-414303428);
                    oh6 oh6VarX = o42.x("equalizer", list);
                    if (oh6VarX == null) {
                        b33Var.b0(-414303429);
                        b33Var.q(false);
                    } else {
                        b33Var.b0(-414303428);
                        zq5 zq5VarN = m52.n(kh2.j, b33Var);
                        zq5 zq5VarN2 = m52.n(kh2.h, b33Var);
                        String str = null;
                        if (((Boolean) zq5VarN.getValue()).booleanValue()) {
                            og2 og2Var = ((yg2) zq5VarN2.getValue()).b;
                            mg2 mg2Var = og2Var instanceof mg2 ? (mg2) og2Var : null;
                            if (mg2Var != null) {
                                Iterator it = ((yg2) zq5VarN2.getValue()).d.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        next = it.next();
                                        if (tt3.o0(((gh2) next).a, mg2Var.a)) {
                                        }
                                    } else {
                                        next = null;
                                    }
                                }
                                gh2 gh2Var = (gh2) next;
                                if (gh2Var != null) {
                                    str = gh2Var.b;
                                }
                            }
                        }
                        o42.e(oh6VarX, o42.f0(bi6.n0, b33Var), g9Var, f13Var, str, b33Var, 512, 0);
                        b33Var.q(false);
                    }
                    b33Var.q(false);
                    break;
                case DictionaryEntry.BASE_FORM /* 10 */:
                    b33Var.b0(-413807149);
                    oh6 oh6VarX2 = o42.x("sound_style", list);
                    if (oh6VarX2 == null) {
                        b33Var.b0(-413807150);
                        b33Var.q(false);
                    } else {
                        b33Var.b0(-413807149);
                        o42.e(oh6VarX2, o42.f0(bi6.o0, b33Var), g9Var, f13Var, un9.i(((yd8) bqVar.e.v1(xd8.a, b33Var, 0).getValue()).i0, b33Var), b33Var, 512, 0);
                        b33Var.q(false);
                    }
                    b33Var.q(false);
                    break;
                case DictionaryEntry.READING /* 11 */:
                    b33Var.b0(-413514540);
                    pj8 pj8VarV1 = bqVar.e.v1(xd8.b, b33Var, 0);
                    pj8 pj8VarV12 = bqVar.e.v1(xd8.c, b33Var, 0);
                    float fFloatValue = ((Number) pj8VarV1.getValue()).floatValue();
                    int iIntValue2 = ((Number) pj8VarV12.getValue()).intValue();
                    Locale locale = Locale.getDefault();
                    locale.getClass();
                    boolean zI = b33Var.i(context);
                    Object objP = b33Var.P();
                    if (zI || objP == zh0Var) {
                        objP = new o40(context, (byte) 3);
                        b33Var.k0(objP);
                    }
                    h13 h13Var = (h13) objP;
                    h13Var.getClass();
                    if (Math.abs(fFloatValue - 1.0f) > 0.001f) {
                        strA0 = q42.a0(fFloatValue, locale);
                    } else if (iIntValue2 != 0) {
                        strA0 = (String) h13Var.b(iIntValue2 > 0 ? u06.k(iIntValue2, "+") : String.valueOf(iIntValue2));
                    } else {
                        strA0 = q42.a0(1.0f, locale);
                    }
                    String strI = un9.i(R.string.playback_tempo_title, b33Var);
                    boolean zG = b33Var.g(f13Var) | b33Var.i(list) | b33Var.g(la1Var) | b33Var.i(g9Var);
                    Object objP2 = b33Var.P();
                    if (zG || objP2 == zh0Var) {
                        objP2 = new i56(f13Var, la1Var, list, g9Var);
                        b33Var.k0(objP2);
                    }
                    qv3.a(strI, (f13) objP2, o42.f0(bi6.p0, b33Var), null, null, false, false, false, 0L, null, null, rw.Y(-857301628, new gc1(strA0, b), b33Var), b33Var, 0, 48, 2040);
                    b33Var.q(false);
                    break;
                case DictionaryEntry.PRONUNCIATION /* 12 */:
                    b33Var.b0(-412740811);
                    oh6 oh6VarX3 = o42.x("ambient", list);
                    if (oh6VarX3 == null) {
                        b33Var.b0(-412740812);
                    } else {
                        b33Var.b0(-412740811);
                        o42.e(oh6VarX3, o42.f0(bi6.q0, b33Var), g9Var, f13Var, null, b33Var, 512, 16);
                    }
                    b33Var.q(false);
                    b33Var.q(false);
                    break;
                default:
                    b33Var.b0(817973919);
                    String strI2 = un9.i(R.string.sound_action_system_eq, b33Var);
                    boolean zG2 = b33Var.g(f13Var) | b33Var.i(list) | b33Var.g(la1Var) | b33Var.i(g9Var) | b33Var.i(context) | b33Var.i(th6Var);
                    Object objP3 = b33Var.P();
                    if (zG2 || objP3 == zh0Var) {
                        qh qhVar = new qh(g9Var, la1Var, f13Var, th6Var, context, list);
                        b33Var.k0(qhVar);
                        objP3 = qhVar;
                    }
                    qv3.a(strI2, (f13) objP3, o42.f0(bi6.r0, b33Var), null, null, false, false, false, 0L, null, null, null, b33Var, 0, 0, 4088);
                    b33Var.q(false);
                    break;
            }
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x029c A[LOOP:0: B:102:0x029a->B:103:0x029c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0522  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0529  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0561  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x064f  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x06ae  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x06e0  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x06e5  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0713  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x071d A[LOOP:8: B:294:0x071b->B:295:0x071d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0768  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0771  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0777  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0780  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x078a A[LOOP:9: B:305:0x0788->B:306:0x078a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:426:0x0b76  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x0b7a  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x0bad  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x0bb1  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x0c04  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x0c10  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x0c64  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x0c8e  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x0412 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:477:0x0555 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0241  */
    @Override // defpackage.x13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(Object obj, Object obj2, Object obj3) throws Resources.NotFoundException {
        Object obj4;
        Integer num;
        boolean z;
        String str;
        List list;
        List list2;
        String str2;
        String str3;
        String str4;
        String str5;
        int length;
        pj8 pj8Var;
        int i;
        int iM0;
        pj8 pj8Var2;
        pj8 pj8Var3;
        v05 v05Var;
        long j;
        int i2;
        ka4 ka4Var;
        c79 c79VarA;
        int i3;
        boolean z2;
        int i4;
        boolean z3;
        boolean z4;
        ArrayList arrayList;
        vc4 vc4Var;
        int i5;
        int i6;
        int i7;
        boolean z5;
        String str6;
        String str7;
        b79 b79Var;
        cp cpVar;
        b79 b79Var2;
        cp cpVar2;
        int i8;
        byte b = this.X;
        f13 f13Var = p74.W0;
        byte b2 = 26;
        ll5 ll5VarA = il5.b;
        dj9 dj9Var = dj9.a;
        Object obj5 = kf1.a;
        Object obj6 = this.Y;
        Object obj7 = this.k0;
        Object obj8 = this.j0;
        Object obj9 = this.Z;
        Object obj10 = this.h0;
        Object obj11 = this.i0;
        switch (b) {
            case 0:
                wp7 wp7Var = (wp7) obj10;
                k76 k76Var = (k76) obj9;
                zq5 zq5Var = (zq5) obj11;
                xu2 xu2Var = (xu2) obj8;
                vz7 vz7Var = (vz7) obj7;
                List list3 = (List) obj6;
                d72 d72Var = (d72) obj;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((b33) lf1Var).d(d72Var.X) ? 4 : 2;
                }
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(iIntValue & 1, (iIntValue & 19) != 18)) {
                    mp2 mp2Var = l68.c;
                    z46 z46VarJ = rr5.j(0.0f, d72Var.X, 0.0f, wp7Var.h.a() + 24.0f + 0.0f, 5);
                    boolean zG = b33Var.g(k76Var) | b33Var.g(zq5Var) | b33Var.i(xu2Var) | b33Var.i(vz7Var) | b33Var.i(wp7Var) | b33Var.i(list3);
                    Object objP = b33Var.P();
                    if (zG || objP == obj5) {
                        objP = new ck((Object) vz7Var, (Object) k76Var, (Object) zq5Var, (Object) xu2Var, (Object) wp7Var, (Object) list3, (byte) 8);
                        b33Var.k0(objP);
                    }
                    e32.b(mp2Var, null, z46VarJ, false, null, null, null, false, null, (h13) objP, b33Var, 6, 506);
                } else {
                    b33Var.V();
                }
                return dj9Var;
            case 1:
                ne1 ne1Var = t.M0;
                ne1 ne1Var2 = t.P0;
                ne1 ne1Var3 = t.N0;
                ne1 ne1Var4 = t.O0;
                List list4 = (List) obj6;
                k76 k76Var2 = (k76) obj9;
                String str8 = (String) obj10;
                h13 h13Var = (h13) obj11;
                pj8 pj8Var4 = (pj8) obj8;
                Context context = (Context) obj7;
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                lb0 lb0Var = t.v0;
                ((la1) obj).getClass();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    b33Var2.V();
                } else if (list4.isEmpty()) {
                    b33Var2.b0(378827096);
                    z69.b(un9.i(R.string.playback_alarm_no_playlists, b33Var2), null, k76Var2.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var2.k(i89.b)).d, b33Var2, 0, 0, 131066);
                    b33Var2.q(false);
                } else {
                    b33Var2.b0(378970812);
                    ll5 ll5VarN = st3.N(l68.j(ll5VarA, 0.0f, 380.0f, 1), st3.E(b33Var2), false, 14);
                    Object obj12 = obj5;
                    h13 h13Var2 = h13Var;
                    ka1 ka1VarA = ia1.a(new ys(6.0f, true, new qi0((byte) 6)), lb0Var, b33Var2, 6);
                    int iHashCode = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM = b33Var2.m();
                    ll5 ll5VarB = bi1.B(b33Var2, ll5VarN);
                    ff1.l.getClass();
                    b33Var2.e0();
                    if (b33Var2.T) {
                        b33Var2.l(f13Var);
                    } else {
                        b33Var2.n0();
                    }
                    nl8.B(b33Var2, ne1Var4, ka1VarA);
                    nl8.B(b33Var2, ne1Var3, sb6VarM);
                    fo0.t(iHashCode, b33Var2, ne1Var2, b33Var2);
                    nl8.B(b33Var2, ne1Var, ll5VarB);
                    b33Var2.b0(511686174);
                    Iterator it = list4.iterator();
                    while (it.hasNext()) {
                        fk6 fk6Var = (fk6) it.next();
                        boolean zO0 = tt3.o0(fk6Var.a, str8);
                        String str9 = str8;
                        ll5 ll5VarH = bi1.h(rr5.B(l68.f(ll5VarA, 1.0f), hk7.b(12.0f)), zO0 ? k76Var2.i : k76Var2.b, oz.z);
                        h13 h13Var3 = h13Var2;
                        boolean zG2 = b33Var2.g(h13Var3) | b33Var2.i(fk6Var);
                        Object objP2 = b33Var2.P();
                        if (zG2) {
                            obj4 = obj12;
                        } else {
                            obj4 = obj12;
                            if (objP2 == obj4) {
                            }
                            h13Var2 = h13Var3;
                            ll5 ll5VarG0 = rr5.g0(eh9.Z(ll5VarH, false, null, null, (f13) objP2, 15), 14.0f, 10.0f);
                            Iterator it2 = it;
                            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var2, 48);
                            int iHashCode2 = Long.hashCode(b33Var2.U);
                            sb6 sb6VarM2 = b33Var2.m();
                            ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarG0);
                            ff1.l.getClass();
                            b33Var2.e0();
                            if (b33Var2.T) {
                                b33Var2.n0();
                            } else {
                                b33Var2.l(f13Var);
                            }
                            nl8.B(b33Var2, ne1Var4, el7VarA);
                            nl8.B(b33Var2, ne1Var3, sb6VarM2);
                            fo0.t(iHashCode2, b33Var2, ne1Var2, b33Var2);
                            nl8.B(b33Var2, ne1Var, ll5VarB2);
                            e84 e84Var = new e84(1.0f, true);
                            ka1 ka1VarA2 = ia1.a(rw.e, lb0Var, b33Var2, 0);
                            int iHashCode3 = Long.hashCode(b33Var2.U);
                            sb6 sb6VarM3 = b33Var2.m();
                            ll5 ll5VarB3 = bi1.B(b33Var2, e84Var);
                            b33Var2.e0();
                            if (b33Var2.T) {
                                b33Var2.n0();
                            } else {
                                b33Var2.l(f13Var);
                            }
                            nl8.B(b33Var2, ne1Var4, ka1VarA2);
                            nl8.B(b33Var2, ne1Var3, sb6VarM3);
                            fo0.t(iHashCode3, b33Var2, ne1Var2, b33Var2);
                            nl8.B(b33Var2, ne1Var, ll5VarB3);
                            String str10 = fk6Var.b;
                            xz6 xz6Var = i89.b;
                            z69.b(str10, null, k76Var2.e, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var2.k(xz6Var)).d, b33Var2, 0, 24960, 110586);
                            num = (Integer) ((Map) pj8Var4.getValue()).get(fk6Var.a);
                            if (num != null) {
                                b33Var2.b0(1039805088);
                            } else {
                                b33Var2.b0(1039805089);
                                int iIntValue3 = num.intValue();
                                String quantityString = context.getResources().getQuantityString(R.plurals.playback_alarm_songs, iIntValue3, Integer.valueOf(iIntValue3));
                                quantityString.getClass();
                                z69.b(quantityString, null, k76Var2.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var2.k(xz6Var)).e, b33Var2, 0, 0, 131066);
                            }
                            b33Var2.q(false);
                            b33Var2.q(true);
                            if (zO0) {
                                z = false;
                                b33Var2.b0(110169519);
                            } else {
                                b33Var2.b0(110097444);
                                e86 e86Var = di3.a;
                                fi3.a(wl1.f(null, "check"), null, l68.m(ll5VarA, 22.0f), k76Var2.h, b33Var2, 432, 0);
                                z = false;
                            }
                            b33Var2.q(z);
                            b33Var2.q(true);
                            str8 = str9;
                            it = it2;
                            obj12 = obj4;
                        }
                        objP2 = new tb(h13Var3, fk6Var, (byte) 0);
                        b33Var2.k0(objP2);
                        h13Var2 = h13Var3;
                        ll5 ll5VarG02 = rr5.g0(eh9.Z(ll5VarH, false, null, null, (f13) objP2, 15), 14.0f, 10.0f);
                        Iterator it22 = it;
                        el7 el7VarA2 = cl7.a(rw.c, t.t0, b33Var2, 48);
                        int iHashCode22 = Long.hashCode(b33Var2.U);
                        sb6 sb6VarM22 = b33Var2.m();
                        ll5 ll5VarB22 = bi1.B(b33Var2, ll5VarG02);
                        ff1.l.getClass();
                        b33Var2.e0();
                        if (b33Var2.T) {
                        }
                        nl8.B(b33Var2, ne1Var4, el7VarA2);
                        nl8.B(b33Var2, ne1Var3, sb6VarM22);
                        fo0.t(iHashCode22, b33Var2, ne1Var2, b33Var2);
                        nl8.B(b33Var2, ne1Var, ll5VarB22);
                        e84 e84Var2 = new e84(1.0f, true);
                        ka1 ka1VarA22 = ia1.a(rw.e, lb0Var, b33Var2, 0);
                        int iHashCode32 = Long.hashCode(b33Var2.U);
                        sb6 sb6VarM32 = b33Var2.m();
                        ll5 ll5VarB32 = bi1.B(b33Var2, e84Var2);
                        b33Var2.e0();
                        if (b33Var2.T) {
                        }
                        nl8.B(b33Var2, ne1Var4, ka1VarA22);
                        nl8.B(b33Var2, ne1Var3, sb6VarM32);
                        fo0.t(iHashCode32, b33Var2, ne1Var2, b33Var2);
                        nl8.B(b33Var2, ne1Var, ll5VarB32);
                        String str102 = fk6Var.b;
                        xz6 xz6Var2 = i89.b;
                        z69.b(str102, null, k76Var2.e, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var2.k(xz6Var2)).d, b33Var2, 0, 24960, 110586);
                        num = (Integer) ((Map) pj8Var4.getValue()).get(fk6Var.a);
                        if (num != null) {
                        }
                        b33Var2.q(false);
                        b33Var2.q(true);
                        if (zO0) {
                        }
                        b33Var2.q(z);
                        b33Var2.q(true);
                        str8 = str9;
                        it = it22;
                        obj12 = obj4;
                    }
                    u06.w(b33Var2, false, true, false);
                }
                return dj9Var;
            case 2:
                zq5 zq5Var2 = (zq5) obj11;
                List list5 = (List) obj6;
                bq bqVar = (bq) obj10;
                Map map = (Map) obj9;
                th6 th6Var = (th6) obj8;
                f13 f13Var2 = (f13) obj7;
                la1 la1Var = (la1) obj;
                lf1 lf1Var3 = (lf1) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                la1Var.getClass();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= ((b33) lf1Var3).g(la1Var) ? 4 : 2;
                }
                b33 b33Var3 = (b33) lf1Var3;
                if (b33Var3.S(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                    boolean z6 = ((String) zq5Var2.getValue()) != null;
                    boolean zG3 = b33Var3.g(zq5Var2);
                    Object objP3 = b33Var3.P();
                    if (zG3 || objP3 == obj5) {
                        objP3 = new aq4(zq5Var2, (byte) 2);
                        b33Var3.k0(objP3);
                    }
                    sd0.a(z6, (f13) objP3, b33Var3, 0, 0);
                    String str11 = (String) zq5Var2.getValue();
                    ll5 ll5VarF = l68.f(ll5VarA, 1.0f);
                    if (list5 != null && !list5.isEmpty()) {
                        ll5VarA = la1Var.a(ll5VarA, 1.0f, true);
                    }
                    ll5 ll5VarC = ll5VarF.c(ll5VarA);
                    Object objP4 = b33Var3.P();
                    if (objP4 == obj5) {
                        objP4 = new ff4((byte) 27);
                        b33Var3.k0(objP4);
                    }
                    y76.b(str11, ll5VarC, (h13) objP4, null, "roomPlaylist", null, rw.Y(-1478878002, new pq4(bqVar, f13Var2, zq5Var2, th6Var, list5, map), b33Var3), b33Var3, 1597824, 40);
                } else {
                    b33Var3.V();
                }
                return dj9Var;
            case 3:
                zq5 zq5Var3 = (zq5) obj11;
                k76 k76Var3 = (k76) obj9;
                zq5 zq5Var4 = (zq5) obj8;
                wp7 wp7Var2 = (wp7) obj10;
                zq5 zq5Var5 = (zq5) obj7;
                pj8 pj8Var5 = (pj8) obj6;
                lf1 lf1Var4 = (lf1) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((fl7) obj).getClass();
                b33 b33Var4 = (b33) lf1Var4;
                if (!b33Var4.S(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    b33Var4.V();
                } else if (((zo4) zq5Var3.getValue()) == zo4.i0) {
                    b33Var4.b0(-1333224293);
                    b85 b85VarC = de0.c(t.j0, false);
                    int iHashCode4 = Long.hashCode(b33Var4.U);
                    sb6 sb6VarM4 = b33Var4.m();
                    ll5 ll5VarB4 = bi1.B(b33Var4, ll5VarA);
                    ff1.l.getClass();
                    b33Var4.e0();
                    if (b33Var4.T) {
                        b33Var4.l(f13Var);
                    } else {
                        b33Var4.n0();
                    }
                    nl8.B(b33Var4, t.O0, b85VarC);
                    nl8.B(b33Var4, t.N0, sb6VarM4);
                    nl8.B(b33Var4, t.P0, Integer.valueOf(iHashCode4));
                    nl8.y(b33Var4);
                    nl8.B(b33Var4, t.M0, ll5VarB4);
                    e86 e86Var2 = di3.a;
                    hl3 hl3VarF = wl1.f(null, "more_horiz");
                    String strI = un9.i(R.string.library_more, b33Var4);
                    long j2 = k76Var3.e;
                    Object objP5 = b33Var4.P();
                    if (objP5 == obj5) {
                        objP5 = new aq4(zq5Var4, (byte) 26);
                        b33Var4.k0(objP5);
                    }
                    gf8.c(24576, 4, j2, b33Var4, (f13) objP5, hl3VarF, strI, false);
                    boolean zBooleanValue = ((Boolean) zq5Var4.getValue()).booleanValue();
                    Object objP6 = b33Var4.P();
                    if (objP6 == obj5) {
                        objP6 = new aq4(zq5Var4, (byte) 27);
                        b33Var4.k0(objP6);
                    }
                    qv3.e(zBooleanValue, (f13) objP6, 0.0f, rw.Y(-927633358, new la4((Object) wp7Var2, zq5Var4, zq5Var5, pj8Var5, (byte) 17), b33Var4), b33Var4, 3120);
                    b33Var4.q(true);
                    b33Var4.q(false);
                } else {
                    b33Var4.b0(-1332431468);
                    b33Var4.q(false);
                }
                return dj9Var;
            case 4:
                v05 v05Var2 = (v05) obj10;
                wk7 wk7Var = (wk7) obj9;
                yk7 yk7Var = (yk7) obj11;
                pj8 pj8Var6 = (pj8) obj8;
                pj8 pj8Var7 = (pj8) obj7;
                pj8 pj8Var8 = (pj8) obj6;
                e85 e85Var = (e85) obj;
                x75 x75Var = (x75) obj2;
                e85Var.getClass();
                x75Var.getClass();
                long j3 = ((qi1) obj3).a;
                int iH = qi1.h(j3);
                float f = v05Var2.q;
                e86 e86Var3 = v05Var2.I;
                int i9 = v05Var2.r;
                byte b3 = 2;
                List list6 = v05Var2.g;
                q15 q15Var = v05Var2.b;
                int[] iArr = wk7Var.d;
                boolean z7 = wk7Var.h;
                int i10 = wk7Var.c;
                yk7Var.getClass();
                boolean z8 = wk7Var.b;
                if (z8 && q15Var.o) {
                    f01 f01Var = (f01) v05Var2.E.getValue();
                    if (f01Var != null) {
                        d01 d01VarC = f01Var.c(iH - (2.0f * f), wk7Var.j, wk7Var.e, wk7Var.f);
                        int i11 = d01VarC != null ? d01VarC.g : 0;
                        int i12 = i11 > 0 ? i11 + (i9 * 2) : 0;
                        yk7Var.h = i12;
                        yk7Var.a = -1;
                        pj8Var = pj8Var8;
                        pj8Var2 = pj8Var7;
                        pj8Var3 = pj8Var6;
                    }
                } else {
                    String str12 = "";
                    if (z8) {
                        str = "";
                    } else if (z7) {
                        Map map2 = rg9.a;
                        str = "";
                        str12 = (String) rg9.e(((k05) list6.get(i10)).a).X;
                    } else {
                        str = "";
                        String str13 = ((k05) list6.get(i10)).a;
                        if (!q15Var.k || (list = (List) e86Var3.getValue()) == null || (str12 = (String) i81.M0(i10, list)) == null) {
                            str12 = str13;
                        } else {
                            if (rp8.e0(str12)) {
                                str12 = null;
                            }
                            if (str12 == null) {
                            }
                        }
                    }
                    if (!z8 && (list2 = (List) e86Var3.getValue()) != null && (str2 = (String) i81.M0(i10, list2)) != null) {
                        if (rp8.e0(str2)) {
                            str2 = null;
                        }
                        String str14 = str2 == null ? null : q15Var.k ? ((k05) list6.get(i10)).a : str2;
                        if (z8) {
                            str3 = str14;
                        } else {
                            str3 = str14;
                            List list7 = (List) v05Var2.J.getValue();
                            if (list7 != null && (str4 = (String) i81.M0(i10, list7)) != null && !rp8.e0(str4)) {
                                str5 = str4;
                            }
                            length = iArr.length;
                            String[] strArr = new String[length];
                            pj8Var = pj8Var8;
                            i = 0;
                            while (i < length) {
                                Map map3 = rg9.a;
                                int i13 = i;
                                strArr[i13] = rg9.e(((k05) list6.get(iArr[i13])).a).X;
                                i = i13 + 1;
                            }
                            iM0 = k75.m0(iH - (2.0f * f));
                            pj8Var2 = pj8Var7;
                            if (iM0 < 1) {
                                iM0 = 1;
                            }
                            if (yk7Var.a == iH || !tt3.o0(yk7Var.g, str12)) {
                                pj8Var3 = pj8Var6;
                            } else {
                                c79 c79Var = yk7Var.c;
                                if (c79Var == null || (b79Var2 = c79Var.a) == null || (cpVar2 = b79Var2.a) == null || (str6 = cpVar2.Y) == null) {
                                    str6 = str;
                                }
                                pj8Var3 = pj8Var6;
                                if (str6.equals(str3 == null ? str : str3)) {
                                    c79 c79Var2 = yk7Var.d;
                                    if (c79Var2 == null || (b79Var = c79Var2.a) == null || (cpVar = b79Var.a) == null || (str7 = cpVar.Y) == null) {
                                        str7 = str;
                                    }
                                    if (!str7.equals(str5 == null ? str : str5) || !Arrays.equals(yk7Var.f, strArr)) {
                                    }
                                }
                            }
                            long jB = ri1.b(0, iM0, 0, 0, 13);
                            int i14 = wk7Var.g;
                            yk7Var.a = iH;
                            str12.getClass();
                            yk7Var.g = str12;
                            yk7Var.i = i9;
                            if (!z8) {
                                yk7Var.b = null;
                                yk7Var.c = null;
                                yk7Var.d = null;
                                yk7Var.e = new c79[0];
                                yk7Var.f = new String[0];
                                yk7Var.j = null;
                                yk7Var.h = v05Var2.v;
                                if (q15Var.o) {
                                    yk7Var.a = -1;
                                }
                            } else if (z7) {
                                c79 c79VarA2 = l79.a(v05Var2.d, str12, b89.a(v05Var2.F, 0L, 0L, null, null, null, null, 0L, null, i14, 0L, null, 0, 16744447), jB, 988);
                                yk7Var.b = c79VarA2;
                                yk7Var.c = null;
                                yk7Var.d = null;
                                yk7Var.e = new c79[0];
                                yk7Var.f = new String[0];
                                yk7Var.j = null;
                                yk7Var.i = 0;
                                yk7Var.h = ((int) (c79VarA2.c & 4294967295L)) + v05Var2.n;
                            } else {
                                k05 k05Var = (k05) list6.get(i10);
                                v45 v45Var = v05Var2.f;
                                cd9 cd9Var = p15.a;
                                k05Var.getClass();
                                long j4 = k05Var.b;
                                v45Var.getClass();
                                if (!str12.equals(k05Var.a) || j4 < 0 || rp8.e0(str12)) {
                                    v05Var = v05Var2;
                                    j = 4294967295L;
                                    i2 = i9;
                                } else {
                                    j = 4294967295L;
                                    int i15 = 0;
                                    while (i15 < str12.length()) {
                                        byte directionality = Character.getDirectionality(str12.charAt(i15));
                                        if (directionality == 1 || directionality == b3) {
                                            z2 = true;
                                            i4 = 0;
                                            while (true) {
                                                if (i4 >= str12.length()) {
                                                    char cCharAt = str12.charAt(i4);
                                                    z3 = z2;
                                                    if (2304 > cCharAt || cCharAt >= 3584) {
                                                        i4++;
                                                        z2 = z3;
                                                    } else {
                                                        z4 = true;
                                                    }
                                                } else {
                                                    z3 = z2;
                                                    z4 = false;
                                                }
                                            }
                                            arrayList = new ArrayList();
                                            boolean z9 = z4;
                                            if (k05Var.b()) {
                                                i2 = i9;
                                                long[] jArr = v45Var.f;
                                                long j5 = (i10 < 0 || i10 >= jArr.length) ? j4 + 4000 : jArr[i10];
                                                Long lValueOf = Long.valueOf(j5);
                                                if (j5 <= j4) {
                                                    lValueOf = null;
                                                }
                                                long jLongValue = (lValueOf != null ? lValueOf.longValue() : j4 + 4000) - j4;
                                                List listI0 = nx7.i0(gd7.b(new gd7("\\S+"), str12));
                                                Iterator it3 = listI0.iterator();
                                                int length2 = 0;
                                                while (it3.hasNext()) {
                                                    length2 += ((e75) it3.next()).c().length() + 1;
                                                    listI0 = listI0;
                                                }
                                                List list8 = listI0;
                                                if (length2 < 1) {
                                                    length2 = 1;
                                                }
                                                Iterator it4 = list8.iterator();
                                                int length3 = 0;
                                                while (it4.hasNext()) {
                                                    e75 e75Var = (e75) it4.next();
                                                    long j6 = jLongValue;
                                                    long j7 = length2;
                                                    long j8 = ((length3 * j6) / j7) + j4;
                                                    Iterator it5 = it4;
                                                    length3 = e75Var.c().length() + 1 + length3;
                                                    v05 v05Var3 = v05Var2;
                                                    long j9 = ((length3 * j6) / j7) + j4;
                                                    boolean zS = rp8.S(rp8.G0(e75Var.c(), '-'), '-');
                                                    arrayList.add(new yc4(e75Var.b().X, e75Var.b().Y + 1, j8, j9, zS, zS ? p15.a(e75Var.b().X, e75Var.c()) : new int[]{e75Var.b().Y + 1}));
                                                    it4 = it5;
                                                    jLongValue = j6;
                                                    v05Var2 = v05Var3;
                                                }
                                            } else {
                                                List list9 = k05Var.d;
                                                int i16 = 0;
                                                while (i16 < list9.size()) {
                                                    int i17 = i16;
                                                    while (true) {
                                                        i5 = i17 + 1;
                                                        if (i5 < list9.size()) {
                                                            int iB = v62.B(((kd6) list9.get(i17)).b, 0, str12.length());
                                                            i6 = i9;
                                                            int iB2 = v62.B(((kd6) list9.get(i5)).a, 0, str12.length());
                                                            String strSubstring = iB2 > iB ? str12.substring(iB, iB2) : str;
                                                            Character chY = rp8.Y(((kd6) list9.get(i17)).b - 1, str12);
                                                            int i18 = 0;
                                                            while (true) {
                                                                if (i18 < strSubstring.length()) {
                                                                    if (!y76.L(strSubstring.charAt(i18))) {
                                                                        i18++;
                                                                    }
                                                                } else if (chY == null || !y76.L(chY.charValue())) {
                                                                    i17 = i5;
                                                                    i9 = i6;
                                                                }
                                                            }
                                                        } else {
                                                            i6 = i9;
                                                        }
                                                    }
                                                    int iB3 = v62.B(((kd6) list9.get(i17)).b, 0, str12.length());
                                                    while (iB3 > ((kd6) list9.get(i16)).a && y76.L(str12.charAt(iB3 - 1))) {
                                                        iB3--;
                                                    }
                                                    int iB4 = v62.B(((kd6) list9.get(i16)).a, 0, iB3);
                                                    String strSubstring2 = str12.substring(iB4, iB3);
                                                    if (i17 > i16) {
                                                        Iterable iterableN0 = v62.n0(i16, i17);
                                                        i7 = i5;
                                                        if (!(iterableN0 instanceof Collection) || !((Collection) iterableN0).isEmpty()) {
                                                            Iterator it6 = iterableN0.iterator();
                                                            while (true) {
                                                                Iterator it7 = it6;
                                                                if (((os3) it6).Z) {
                                                                    Character chY2 = rp8.Y(((kd6) list9.get(r15.nextInt())).b - 1, str12);
                                                                    if (chY2 != null && chY2.charValue() == '-') {
                                                                        z5 = true;
                                                                    } else {
                                                                        it6 = it7;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        int[] iArrA = !z5 ? p15.a(iB4, strSubstring2) : new int[]{iB3};
                                                        if (iB3 <= iB4) {
                                                            arrayList.add(new yc4(iB4, iB3, ((kd6) list9.get(i16)).c, ((kd6) list9.get(i17)).d, z5, iArrA));
                                                        }
                                                        i16 = i7;
                                                        i9 = i6;
                                                    } else {
                                                        i7 = i5;
                                                    }
                                                    z5 = false;
                                                    int[] iArrA2 = !z5 ? p15.a(iB4, strSubstring2) : new int[]{iB3};
                                                    if (iB3 <= iB4) {
                                                    }
                                                    i16 = i7;
                                                    i9 = i6;
                                                }
                                                i2 = i9;
                                            }
                                            v05Var = v05Var2;
                                            if (!arrayList.isEmpty()) {
                                                if (z3 || z9) {
                                                    vc4Var = vc4.X;
                                                } else if (!arrayList.isEmpty()) {
                                                    int size = arrayList.size();
                                                    int i19 = 0;
                                                    while (i19 < size) {
                                                        Object obj13 = arrayList.get(i19);
                                                        i19++;
                                                        if (((yc4) obj13).e) {
                                                            vc4Var = vc4.Y;
                                                        }
                                                    }
                                                }
                                                ka4Var = new ka4(vc4Var, arrayList, (byte) 1);
                                                yk7Var.j = ka4Var;
                                                v05 v05Var4 = v05Var;
                                                yk7Var.b = l79.a(v05Var4.d, str12, b89.a(v05Var4.D, 0L, 0L, null, null, null, null, 0L, null, i14, 0L, null, 0, 16744447), jB, 988);
                                                if (str3 == null) {
                                                    c79VarA = l79.a(v05Var4.d, str3, b89.a(v05Var4.G, 0L, 0L, null, null, null, null, 0L, null, i14, 0L, null, 0, 16744447), jB, 988);
                                                    jB = jB;
                                                } else {
                                                    c79VarA = null;
                                                }
                                                yk7Var.c = c79VarA;
                                                yk7Var.d = str5 == null ? l79.a(v05Var4.d, str5, b89.a(v05Var4.H, 0L, 0L, null, null, null, null, 0L, null, i14, 0L, null, 0, 16744447), jB, 988) : null;
                                                yk7Var.f = strArr;
                                                c79[] c79VarArr = new c79[length];
                                                for (i3 = 0; i3 < length; i3++) {
                                                    long j10 = jB;
                                                    jB = j10;
                                                    c79VarArr[i3] = l79.a(v05Var4.d, strArr[i3], b89.a(v05Var4.F, 0L, 0L, null, null, null, null, 0L, null, i14, 0L, null, 0, 16744447), j10, 988);
                                                }
                                                yk7Var.e = c79VarArr;
                                                c79 c79Var3 = yk7Var.b;
                                                c79Var3.getClass();
                                                int i20 = (i2 * 2) + ((int) (c79Var3.c & j));
                                                c79 c79Var4 = yk7Var.c;
                                                int i21 = i20 + (c79Var4 == null ? ((int) (c79Var4.c & j)) + v05Var4.w : 0);
                                                c79 c79Var5 = yk7Var.d;
                                                yk7Var.h = i21 + (c79Var5 == null ? ((int) (c79Var5.c & j)) + v05Var4.x : 0);
                                                for (c79 c79Var6 : yk7Var.e) {
                                                }
                                            }
                                        } else {
                                            i15++;
                                            b3 = 2;
                                        }
                                    }
                                    z2 = false;
                                    i4 = 0;
                                    while (true) {
                                        if (i4 >= str12.length()) {
                                        }
                                        i4++;
                                        z2 = z3;
                                    }
                                    arrayList = new ArrayList();
                                    boolean z92 = z4;
                                    if (k05Var.b()) {
                                    }
                                    v05Var = v05Var2;
                                    if (!arrayList.isEmpty()) {
                                    }
                                }
                                ka4Var = null;
                                yk7Var.j = ka4Var;
                                v05 v05Var42 = v05Var;
                                yk7Var.b = l79.a(v05Var42.d, str12, b89.a(v05Var42.D, 0L, 0L, null, null, null, null, 0L, null, i14, 0L, null, 0, 16744447), jB, 988);
                                if (str3 == null) {
                                }
                                yk7Var.c = c79VarA;
                                yk7Var.d = str5 == null ? l79.a(v05Var42.d, str5, b89.a(v05Var42.H, 0L, 0L, null, null, null, null, 0L, null, i14, 0L, null, 0, 16744447), jB, 988) : null;
                                yk7Var.f = strArr;
                                c79[] c79VarArr2 = new c79[length];
                                while (i3 < length) {
                                }
                                yk7Var.e = c79VarArr2;
                                c79 c79Var32 = yk7Var.b;
                                c79Var32.getClass();
                                int i202 = (i2 * 2) + ((int) (c79Var32.c & j));
                                c79 c79Var42 = yk7Var.c;
                                int i212 = i202 + (c79Var42 == null ? ((int) (c79Var42.c & j)) + v05Var42.w : 0);
                                c79 c79Var52 = yk7Var.d;
                                yk7Var.h = i212 + (c79Var52 == null ? ((int) (c79Var52.c & j)) + v05Var42.x : 0);
                                while (i < r3) {
                                }
                            }
                        }
                        str5 = null;
                        length = iArr.length;
                        String[] strArr2 = new String[length];
                        pj8Var = pj8Var8;
                        i = 0;
                        while (i < length) {
                        }
                        iM0 = k75.m0(iH - (2.0f * f));
                        pj8Var2 = pj8Var7;
                        if (iM0 < 1) {
                        }
                        if (yk7Var.a == iH) {
                            pj8Var3 = pj8Var6;
                            long jB2 = ri1.b(0, iM0, 0, 0, 13);
                            int i142 = wk7Var.g;
                            yk7Var.a = iH;
                            str12.getClass();
                            yk7Var.g = str12;
                            yk7Var.i = i9;
                            if (!z8) {
                            }
                        }
                    }
                }
                int iM02 = pj8Var3 != null ? k75.m0(((Number) pj8Var3.getValue()).floatValue() * yk7Var.h) : (pj8Var2 == null || pj8Var == null || ((Boolean) pj8Var2.getValue()).booleanValue() || ((Number) pj8Var.getValue()).floatValue() > 0.001f) ? yk7Var.h : 0;
                int iH2 = qi1.h(j3);
                int i22 = iM02 < 0 ? 0 : iM02;
                if (!((iH2 >= 0) & (i22 >= 0))) {
                    iq3.a("width and height must be >= 0");
                }
                return e85Var.c0(qi1.h(j3), iM02 < 0 ? 0 : iM02, he2.X, new z0(x75Var.S(ri1.h(iH2, iH2, i22, i22)), (byte) 13));
            case 5:
                q25 q25Var = (q25) obj10;
                im1 im1Var = (im1) obj9;
                k35 k35Var = (k35) obj11;
                fc5 fc5Var = (fc5) obj8;
                f13 f13Var3 = (f13) obj7;
                pj8 pj8Var9 = (pj8) obj6;
                lf1 lf1Var5 = (lf1) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var5 = (b33) lf1Var5;
                if (b33Var5.S(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    List list10 = zz4.a;
                    su8 su8Var = zz4.d(q25Var.b).b;
                    String strI2 = un9.i(R.string.lyrics_previous, b33Var5);
                    int iOrdinal = su8Var.ordinal();
                    if (iOrdinal == 0) {
                        i8 = R.string.lyrics_state_word;
                    } else if (iOrdinal == 1) {
                        i8 = R.string.lyrics_state_line;
                    } else {
                        if (iOrdinal != 2) {
                            k91.d();
                            return null;
                        }
                        i8 = R.string.lyrics_state_plain;
                    }
                    String strI3 = un9.i(i8, b33Var5);
                    boolean zO02 = tt3.o0((String) pj8Var9.getValue(), "previous");
                    boolean zI = b33Var5.i(im1Var) | b33Var5.i(k35Var) | b33Var5.i(fc5Var) | b33Var5.g(f13Var3);
                    Object objP7 = b33Var5.P();
                    if (zI || objP7 == obj5) {
                        objP7 = new y40((Object) im1Var, (Object) k35Var, (Object) fc5Var, (Object) f13Var3, (byte) 26);
                        b33Var5.k0(objP7);
                    }
                    y12.l(strI2, strI3, zO02, false, false, null, (f13) objP7, b33Var5, 27648, 32);
                } else {
                    b33Var5.V();
                }
                return dj9Var;
            case 6:
                return e(obj, obj2, obj3);
            default:
                zq5 zq5Var6 = (zq5) obj11;
                f13 f13Var4 = (f13) obj10;
                f13 f13Var5 = (f13) obj9;
                f13 f13Var6 = (f13) obj8;
                b86 b86Var = (b86) obj7;
                String str15 = (String) obj6;
                lf1 lf1Var6 = (lf1) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var6 = (b33) lf1Var6;
                if (b33Var6.S(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    hx6 hx6Var = (hx6) zq5Var6.getValue();
                    Object objP8 = b33Var6.P();
                    if (objP8 == obj5) {
                        objP8 = new vq6(b2);
                        b33Var6.k0(objP8);
                    }
                    h13 h13Var4 = (h13) objP8;
                    Object objP9 = b33Var6.P();
                    if (objP9 == obj5) {
                        objP9 = new vq6((byte) 29);
                        b33Var6.k0(objP9);
                    }
                    y76.b(hx6Var, null, h13Var4, null, "profile", (h13) objP9, rw.Y(-1749743119, new pq4(f13Var4, f13Var5, f13Var6, zq5Var6, b86Var, str15), b33Var6), b33Var6, 1794432, 10);
                } else {
                    b33Var6.V();
                }
                return dj9Var;
        }
    }

    public /* synthetic */ sz7(bq bqVar, f13 f13Var, zq5 zq5Var, th6 th6Var, List list, Map map) {
        this.X = (byte) 2;
        this.i0 = zq5Var;
        this.Y = list;
        this.h0 = bqVar;
        this.Z = map;
        this.j0 = th6Var;
        this.k0 = f13Var;
    }

    public /* synthetic */ sz7(f13 f13Var, f13 f13Var2, f13 f13Var3, zq5 zq5Var, b86 b86Var, String str) {
        this.X = (byte) 7;
        this.i0 = zq5Var;
        this.h0 = f13Var;
        this.Z = f13Var2;
        this.j0 = f13Var3;
        this.k0 = b86Var;
        this.Y = str;
    }

    public /* synthetic */ sz7(zq5 zq5Var, k76 k76Var, zq5 zq5Var2, wp7 wp7Var, zq5 zq5Var3, zq5 zq5Var4) {
        this.X = (byte) 3;
        this.i0 = zq5Var;
        this.Z = k76Var;
        this.j0 = zq5Var2;
        this.h0 = wp7Var;
        this.k0 = zq5Var3;
        this.Y = zq5Var4;
    }

    public /* synthetic */ sz7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.X = b;
        this.h0 = obj;
        this.Z = obj2;
        this.i0 = obj3;
        this.j0 = obj4;
        this.k0 = obj5;
        this.Y = obj6;
    }

    public /* synthetic */ sz7(List list, k76 k76Var, String str, h13 h13Var, zq5 zq5Var, Context context) {
        this.X = (byte) 1;
        this.Y = list;
        this.Z = k76Var;
        this.h0 = str;
        this.i0 = h13Var;
        this.j0 = zq5Var;
        this.k0 = context;
    }
}
