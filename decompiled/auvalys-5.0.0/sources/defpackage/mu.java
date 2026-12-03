package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.content.res.Resources;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class mu implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;

    public /* synthetic */ mu(aj0 aj0Var, k76 k76Var, pj8 pj8Var, pj8 pj8Var2, pj8 pj8Var3) {
        this.X = (byte) 12;
        this.Z = aj0Var;
        this.h0 = k76Var;
        this.Y = pj8Var;
        this.i0 = pj8Var2;
        this.j0 = pj8Var3;
    }

    private final Object e(Object obj, Object obj2, Object obj3) {
        aj0 aj0Var = (aj0) this.Z;
        pj8 pj8Var = (pj8) this.Y;
        fk6 fk6Var = (fk6) this.h0;
        pj8 pj8Var2 = (pj8) this.i0;
        pj8 pj8Var3 = (pj8) this.j0;
        fl7 fl7Var = (fl7) obj;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        fl7Var.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((b33) lf1Var).g(fl7Var) ? 4 : 2;
        }
        byte b = 1;
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 19) != 18)) {
            ag2 ag2Var = (ag2) pj8Var3.getValue();
            rf4 rf4Var = new rf4((byte) 6);
            boolean zBooleanValue = ((Boolean) pj8Var.getValue()).booleanValue();
            boolean z = ((ag2) pj8Var3.getValue()) != ag2.X;
            boolean zI = b33Var.i(aj0Var);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (zI || objP == zh0Var) {
                objP = new sf4(aj0Var, b);
                b33Var.k0(objP);
            }
            h13 h13Var = (h13) objP;
            boolean zI2 = b33Var.i(aj0Var) | b33Var.g(pj8Var);
            Object objP2 = b33Var.P();
            if (zI2 || objP2 == zh0Var) {
                objP2 = new gw(aj0Var, pj8Var, (byte) 13);
                b33Var.k0(objP2);
            }
            il5 il5Var = il5.b;
            o42.F(ag2Var, ag2.Z, rf4Var, zBooleanValue, z, h13Var, (f13) objP2, true, fl7Var.a(il5Var, 1.0f, true), b33Var, 12582912, 0);
            if (fk6Var.f) {
                b33Var.b0(-75743349);
                boolean zI3 = b33Var.i(aj0Var) | b33Var.g(pj8Var2);
                Object objP3 = b33Var.P();
                if (zI3 || objP3 == zh0Var) {
                    objP3 = new gw(aj0Var, pj8Var2, (byte) 14);
                    b33Var.k0(objP3);
                }
                ah.f((f13) objP3, rr5.h0(il5Var, 6.0f, 0.0f, 2), false, null, null, null, rw.Y(-460775497, new fs0(pj8Var2), b33Var), b33Var, 1572912, 60);
                b33Var.q(false);
            } else {
                b33Var.b0(-75350300);
                b33Var.q(false);
            }
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object g(Object obj, Object obj2, Object obj3) {
        ib6 ib6Var = (ib6) this.Y;
        c39 c39Var = (c39) this.Z;
        zq5 zq5Var = (zq5) this.h0;
        b86 b86Var = (b86) this.i0;
        aj0 aj0Var = (aj0) this.j0;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((la1) obj).getClass();
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
            am7.h(0, b33Var);
            il5 il5Var = il5.b;
            ll5 ll5VarH0 = rr5.h0(il5Var, 16.0f, 0.0f, 2);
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
            g39 g39Var = (g39) zq5Var.getValue();
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = new mq4(zq5Var, (byte) 19);
                b33Var.k0(objP);
            }
            h13 h13Var = (h13) objP;
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var) {
                objP2 = new ke(b86Var, zq5Var, (byte) 1);
                b33Var.k0(objP2);
            }
            f13 f13Var = (f13) objP2;
            Object objP3 = b33Var.P();
            if (objP3 == zh0Var) {
                objP3 = new o56(zq5Var, (byte) 4);
                b33Var.k0(objP3);
            }
            gb6.d(ib6Var, g39Var, c39Var, h13Var, f13Var, (f13) objP3, b33Var, 224640);
            b33Var.q(true);
            am7.j(Integer.valueOf(R.string.perf_group_mode), 0.0f, rw.Y(-1478056745, new gh4(ib6Var, aj0Var, zq5Var, b86Var, (byte) 26), b33Var), b33Var, 384);
            kb6.a.c(ib6Var, b33Var, 48);
            d6.j(b33Var, l68.h(il5Var, 12.0f));
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object h(Object obj, Object obj2, Object obj3) {
        x46 x46Var = (x46) this.Y;
        String str = (String) this.h0;
        ny3 ny3Var = (ny3) this.j0;
        String str2 = (String) this.i0;
        b66 b66Var = (b66) this.Z;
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
            if ((iIntValue & 14) == 4 || ((iIntValue & 8) != 0 && b33Var.i(list))) {
                z = true;
            }
            boolean zG = b33Var.g(str) | z | b33Var.i(ny3Var) | b33Var.g(str2) | b33Var.i(b66Var);
            Object objP = b33Var.P();
            if (zG || objP == kf1.a) {
                aa aaVar = new aa(list, str, ny3Var, str2, b66Var);
                b33Var.k0(aaVar);
                objP = aaVar;
            }
            e32.b(null, null, x46Var, false, null, null, null, false, null, (h13) objP, b33Var, 0, 507);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object i(Object obj, Object obj2, Object obj3) {
        List list = (List) this.Y;
        zq5 zq5Var = (zq5) this.h0;
        f13 f13Var = (f13) this.i0;
        th6 th6Var = (th6) this.j0;
        h13 h13Var = (h13) this.Z;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((la1) obj).getClass();
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
            e86 e86Var = di3.a;
            hl3 hl3VarF = wl1.f(null, "check");
            boolean z = list.size() > 1;
            boolean zG = b33Var.g(zq5Var) | b33Var.g(f13Var);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (zG || objP == zh0Var) {
                objP = new w40(f13Var, zq5Var, (byte) 10);
                b33Var.k0(objP);
            }
            o47.c(hl3VarF, R.string.look_queue_select, z, false, (f13) objP, b33Var, 0, 24);
            qv3.g(0, b33Var);
            hl3 hl3VarA = di3.a("delete_history", new qy(null, (byte) 0));
            s27 s27Var = (s27) i81.L0(list);
            boolean z2 = !(s27Var != null && th6Var.l.h() == s27Var.a);
            boolean zG2 = b33Var.g(zq5Var) | b33Var.g(h13Var);
            Object objP2 = b33Var.P();
            if (zG2 || objP2 == zh0Var) {
                objP2 = new ub(h13Var, zq5Var, (byte) 5);
                b33Var.k0(objP2);
            }
            o47.c(hl3VarA, R.string.look_queue_remove_played, z2, false, (f13) objP2, b33Var, 0, 24);
            hl3 hl3VarG = wl1.g("clear_all", "clear_all");
            boolean z3 = list.size() > 1;
            boolean zG3 = b33Var.g(zq5Var) | b33Var.g(h13Var);
            Object objP3 = b33Var.P();
            if (zG3 || objP3 == zh0Var) {
                objP3 = new ub(h13Var, zq5Var, (byte) 6);
                b33Var.k0(objP3);
            }
            o47.c(hl3VarG, R.string.look_queue_clear, z3, true, (f13) objP3, b33Var, 24576, 8);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object o(Object obj, Object obj2, Object obj3) {
        j67 j67Var = (j67) this.Y;
        zq5 zq5Var = (zq5) this.Z;
        wp7 wp7Var = (wp7) this.h0;
        ArrayList arrayList = (ArrayList) this.i0;
        k76 k76Var = (k76) this.j0;
        o94 o94Var = (o94) obj;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        o94Var.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((b33) lf1Var).g(o94Var) ? 4 : 2;
        }
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 19) != 18)) {
            eh9.y(un9.i(R.string.you_top_songs, b33Var), eh9.P(120, 48, b33Var, o94.a(o94Var, il5.b)), rw.Y(-1743950375, new nq((Object) j67Var, (Object) zq5Var, (Object) wp7Var, (Object) arrayList, (Object) k76Var, (byte) 15), b33Var), b33Var, 384);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object p(Object obj, Object obj2, Object obj3) {
        hl3 hl3VarI;
        String str = (String) this.h0;
        ArrayList arrayList = (ArrayList) this.Y;
        m28 m28Var = (m28) this.Z;
        f13 f13Var = (f13) this.i0;
        f13 f13Var2 = (f13) this.j0;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((la1) obj).getClass();
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
            if (str != null) {
                e86 e86Var = di3.a;
                hl3VarI = wl1.f(null, "check");
            } else {
                hl3 hl3Var = cd4.a;
                hl3VarI = cd4.i();
            }
            hl3 hl3Var2 = hl3VarI;
            String strI = un9.i(str != null ? R.string.share_pl_open_saved : R.string.share_pl_save, b33Var);
            boolean z = (arrayList.isEmpty() || ((Boolean) m28Var.f.getValue()).booleanValue()) ? false : true;
            boolean zG = b33Var.g(f13Var);
            Object objP = b33Var.P();
            if (zG || objP == kf1.a) {
                objP = new az3(f13Var2, f13Var, (byte) 11);
                b33Var.k0(objP);
            }
            kz7.p(hl3Var2, strI, null, z, 0L, null, null, false, (f13) objP, b33Var, 0, 500);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) throws Resources.NotFoundException {
        il5 il5Var;
        int i;
        il5 il5Var2;
        boolean z;
        int i2;
        a21 a21Var;
        zh0 zh0Var;
        ne1 ne1Var;
        Context context;
        int i3;
        ne1 ne1Var2;
        ne1 ne1Var3;
        float f;
        int i4;
        final rb8 rb8Var;
        final Context context2;
        zh0 zh0Var2;
        boolean z2;
        boolean z3;
        boolean z4;
        byte b = this.X;
        il5 il5Var3 = il5.b;
        do3 do3Var = p74.W0;
        zh0 zh0Var3 = kf1.a;
        dj9 dj9Var = dj9.a;
        Object obj4 = this.j0;
        Object obj5 = this.i0;
        Object obj6 = this.Y;
        Object obj7 = this.h0;
        Object obj8 = this.Z;
        switch (b) {
            case 0:
                pj8 pj8Var = (pj8) obj6;
                h13 h13Var = (h13) obj8;
                String str = (String) obj7;
                String str2 = (String) obj5;
                ny3 ny3Var = (ny3) obj4;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                    boolean zG = b33Var.g((List) pj8Var.getValue());
                    Object objP = b33Var.P();
                    Object obj9 = objP;
                    if (zG || objP == zh0Var3) {
                        List list = (List) pj8Var.getValue();
                        ArrayList arrayList = new ArrayList(j81.r0(list, 10));
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(xk1.e((dc) it.next()));
                        }
                        b33Var.k0(arrayList);
                        obj9 = arrayList;
                    }
                    List list2 = (List) obj9;
                    ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
                    int iHashCode = Long.hashCode(b33Var.U);
                    sb6 sb6VarM = b33Var.m();
                    ll5 ll5VarB = bi1.B(b33Var, il5Var3);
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
                    String strI = un9.i(R.string.pages_library_albums, b33Var);
                    boolean zG2 = b33Var.g(h13Var) | b33Var.g(str) | b33Var.g(str2);
                    Object objP2 = b33Var.P();
                    Object obj10 = objP2;
                    if (zG2 || objP2 == zh0Var3) {
                        tu tuVar = new tu(h13Var, str, str2, (byte) 1);
                        b33Var.k0(tuVar);
                        obj10 = tuVar;
                    }
                    gf8.w(strI, null, null, null, (f13) obj10, b33Var, 0, 30);
                    z46 z46VarI = rr5.i(8.0f, 2);
                    boolean zI = b33Var.i(list2) | b33Var.i(ny3Var);
                    Object objP3 = b33Var.P();
                    Object obj11 = objP3;
                    if (zI || objP3 == zh0Var3) {
                        pc pcVar = new pc(list2, ny3Var, (byte) 1);
                        b33Var.k0(pcVar);
                        obj11 = pcVar;
                    }
                    e32.c(null, null, z46VarI, null, null, null, false, null, (h13) obj11, b33Var, 384, 507);
                    b33Var.q(true);
                } else {
                    b33Var.V();
                }
                return dj9Var;
            case 1:
                bf3 bf3Var = oz.z;
                k76 k76Var = (k76) obj6;
                r10 r10Var = (r10) obj8;
                Set set = r10Var.b;
                f13 f13Var = (f13) obj7;
                ArrayList arrayList2 = (ArrayList) obj5;
                v13 v13Var = (v13) obj4;
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var2 = (b33) lf1Var2;
                if (b33Var2.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    il5 il5Var4 = il5.b;
                    ll5 ll5VarJ0 = rr5.j0(l68.f(il5Var4, 1.0f), 0.0f, 4.0f, 0.0f, 20.0f, 5);
                    vs vsVar = rw.e;
                    lb0 lb0Var = t.v0;
                    ka1 ka1VarA2 = ia1.a(vsVar, lb0Var, b33Var2, 0);
                    int iHashCode2 = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM2 = b33Var2.m();
                    ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarJ0);
                    ff1.l.getClass();
                    b33Var2.e0();
                    if (b33Var2.T) {
                        b33Var2.l(do3Var);
                    } else {
                        b33Var2.n0();
                    }
                    ne1 ne1Var4 = t.O0;
                    nl8.B(b33Var2, ne1Var4, ka1VarA2);
                    ne1 ne1Var5 = t.N0;
                    nl8.B(b33Var2, ne1Var5, sb6VarM2);
                    Integer numValueOf = Integer.valueOf(iHashCode2);
                    r10 r10Var2 = r10Var;
                    ne1 ne1Var6 = t.P0;
                    nl8.B(b33Var2, ne1Var6, numValueOf);
                    nl8.y(b33Var2);
                    ne1 ne1Var7 = t.M0;
                    nl8.B(b33Var2, ne1Var7, ll5VarB2);
                    String strI2 = un9.i(R.string.migrate_row, b33Var2);
                    rb2 rb2Var = i89.b;
                    ArrayList arrayList3 = arrayList2;
                    z69.b(strI2, rr5.h0(il5Var4, 20.0f, 0.0f, 2), k76Var.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var2.k(rb2Var)).b, b33Var2, 48, 0, 131064);
                    z69.b(wl1.k(16.0f, R.string.migrate_found, b33Var2, b33Var2, il5Var4), rr5.j0(il5Var4, 32.0f, 0.0f, 32.0f, 6.0f, 2), k76Var.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var2.k(rb2Var)).j, b33Var2, 48, 0, 131064);
                    ll5 ll5VarH = bi1.h(rr5.B(l68.f(rr5.h0(il5Var4, 16.0f, 0.0f, 2), 1.0f), hk7.b(12.0f)), k76Var.t, bf3Var);
                    ka1 ka1VarA3 = ia1.a(vsVar, lb0Var, b33Var2, 0);
                    int iHashCode3 = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM3 = b33Var2.m();
                    ll5 ll5VarB3 = bi1.B(b33Var2, ll5VarH);
                    b33Var2.e0();
                    if (b33Var2.T) {
                        b33Var2.l(do3Var);
                    } else {
                        b33Var2.n0();
                    }
                    nl8.B(b33Var2, ne1Var4, ka1VarA3);
                    nl8.B(b33Var2, ne1Var5, sb6VarM3);
                    fo0.t(iHashCode3, b33Var2, ne1Var6, b33Var2);
                    nl8.B(b33Var2, ne1Var7, ll5VarB3);
                    long j = k76Var.n ? -9199635401877225472L : 5565389497983565824L;
                    float fI = n62.I(b33Var2);
                    b33Var2.b0(-1114674399);
                    int size = arrayList3.size();
                    int i5 = 0;
                    int i6 = 0;
                    while (i6 < size) {
                        ArrayList arrayList4 = arrayList3;
                        Object obj12 = arrayList4.get(i6);
                        i6++;
                        int i7 = i5 + 1;
                        if (i5 < 0) {
                            r55.l0();
                            throw null;
                        }
                        gj5 gj5Var = (gj5) obj12;
                        if (i5 > 0) {
                            b33Var2.b0(1875072185);
                            il5Var2 = il5Var4;
                            z = false;
                            de0.a(bi1.h(l68.h(l68.f(rr5.j0(il5Var2, 16.0f, 0.0f, 0.0f, 0.0f, 14), 1.0f), fI), j, bf3Var), b33Var2, 0);
                        } else {
                            il5Var2 = il5Var4;
                            z = false;
                            b33Var2.b0(-2002228488);
                        }
                        b33Var2.q(z);
                        r10 r10Var3 = r10Var2;
                        iz5 iz5Var = r10Var3.a;
                        bf3 bf3Var2 = bf3Var;
                        int iA = iz5Var.a(gj5Var);
                        switch (gj5Var.ordinal()) {
                            case 0:
                                i2 = R.plurals.migrate_n_playlists;
                                break;
                            case 1:
                                i2 = R.plurals.migrate_n_liked;
                                break;
                            case 2:
                                i2 = R.plurals.migrate_n_library;
                                break;
                            case 3:
                                i2 = R.plurals.migrate_n_history;
                                break;
                            case 4:
                                if (iz5Var.g > 0) {
                                    i2 = R.plurals.migrate_n_saved_podcasts;
                                    break;
                                } else {
                                    i2 = R.plurals.migrate_n_saved;
                                    break;
                                }
                            case 5:
                                i2 = R.plurals.migrate_n_lyrics;
                                break;
                            case 6:
                                i2 = R.plurals.migrate_n_searches;
                                break;
                            case 7:
                                i2 = R.plurals.migrate_n_recognized;
                                break;
                            default:
                                k91.d();
                                return null;
                        }
                        long j2 = j;
                        String strH = un9.h(i2, iA, new Object[]{Integer.valueOf(iA)}, b33Var2);
                        boolean zContains = set.contains(gj5Var);
                        boolean zG3 = b33Var2.g(v13Var) | b33Var2.e(gj5Var.ordinal());
                        Object objP4 = b33Var2.P();
                        if (zG3 || objP4 == zh0Var3) {
                            objP4 = new y(v13Var, gj5Var, (byte) 27);
                            b33Var2.k0(objP4);
                        }
                        dt1.l(strH, zContains, (h13) objP4, b33Var2, 0);
                        bf3Var = bf3Var2;
                        r10Var2 = r10Var3;
                        arrayList3 = arrayList4;
                        i5 = i7;
                        il5Var4 = il5Var2;
                        j = j2;
                    }
                    il5 il5Var5 = il5Var4;
                    b33Var2.q(false);
                    b33Var2.q(true);
                    if (r10Var2.c.isEmpty()) {
                        il5Var = il5Var5;
                        i = 0;
                        b33Var2.b0(-1127596513);
                        b33Var2.q(false);
                    } else {
                        b33Var2.b0(-1127764161);
                        il5Var = il5Var5;
                        z69.b(un9.i(R.string.migrate_moved_before, b33Var2), rr5.j0(il5Var5, 32.0f, 8.0f, 32.0f, 0.0f, 8), k76Var.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var2.k(i89.b)).e, b33Var2, 0, 0, 131064);
                        i = 0;
                        b33Var2.q(false);
                    }
                    dt1.u(wl1.k(20.0f, R.string.migrate_start, b33Var2, b33Var2, il5Var), !set.isEmpty(), f13Var, b33Var2, i);
                    b33Var2.q(true);
                } else {
                    b33Var2.V();
                }
                return dj9Var;
            case 2:
                c21 c21Var = (c21) obj6;
                k76 k76Var2 = (k76) obj8;
                final Context context3 = (Context) obj7;
                final rb8 rb8Var2 = (rb8) obj5;
                final z11 z11Var = (z11) obj4;
                lf1 lf1Var3 = (lf1) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var3 = (b33) lf1Var3;
                if (!b33Var3.S(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    b33Var3.V();
                    return dj9Var;
                }
                ll5 ll5VarJ02 = rr5.j0(l68.f(il5Var3, 1.0f), 0.0f, 0.0f, 0.0f, 20.0f, 7);
                vs vsVar2 = rw.e;
                lb0 lb0Var2 = t.v0;
                ka1 ka1VarA4 = ia1.a(vsVar2, lb0Var2, b33Var3, 0);
                int iHashCode4 = Long.hashCode(b33Var3.U);
                sb6 sb6VarM4 = b33Var3.m();
                ll5 ll5VarB4 = bi1.B(b33Var3, ll5VarJ02);
                ff1.l.getClass();
                b33Var3.e0();
                if (b33Var3.T) {
                    b33Var3.l(do3Var);
                } else {
                    b33Var3.n0();
                }
                ne1 ne1Var8 = t.O0;
                nl8.B(b33Var3, ne1Var8, ka1VarA4);
                ne1 ne1Var9 = t.N0;
                nl8.B(b33Var3, ne1Var9, sb6VarM4);
                Integer numValueOf2 = Integer.valueOf(iHashCode4);
                ne1 ne1Var10 = t.P0;
                nl8.B(b33Var3, ne1Var10, numValueOf2);
                nl8.y(b33Var3);
                ne1 ne1Var11 = t.M0;
                nl8.B(b33Var3, ne1Var11, ll5VarB4);
                ll5 ll5VarH0 = rr5.h0(l68.f(il5Var3, 1.0f), 20.0f, 0.0f, 2);
                ka1 ka1VarA5 = ia1.a(vsVar2, lb0Var2, b33Var3, 0);
                int iHashCode5 = Long.hashCode(b33Var3.U);
                sb6 sb6VarM5 = b33Var3.m();
                ll5 ll5VarB5 = bi1.B(b33Var3, ll5VarH0);
                b33Var3.e0();
                if (b33Var3.T) {
                    b33Var3.l(do3Var);
                } else {
                    b33Var3.n0();
                }
                nl8.B(b33Var3, ne1Var8, ka1VarA5);
                nl8.B(b33Var3, ne1Var9, sb6VarM5);
                fo0.t(iHashCode5, b33Var3, ne1Var10, b33Var3);
                nl8.B(b33Var3, ne1Var11, ll5VarB5);
                String strI3 = un9.i(R.string.chord_title, b33Var3);
                rb2 rb2Var2 = i89.b;
                z69.b(strI3, null, k76Var2.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var3.k(rb2Var2)).b, b33Var3, 0, 0, 131066);
                d6.j(b33Var3, l68.h(il5Var3, 10.0f));
                if (c21Var == null || (a21Var = c21Var.f) == null) {
                    a21Var = a21.X;
                }
                boolean zI2 = b33Var3.i(context3) | b33Var3.i(rb8Var2) | b33Var3.i(z11Var);
                Object objP5 = b33Var3.P();
                if (zI2 || objP5 == zh0Var3) {
                    zh0Var = zh0Var3;
                    final byte b2 = 0;
                    objP5 = new h13() { // from class: s11
                        @Override // defpackage.h13
                        public final Object b(Object obj13) {
                            byte b3 = b2;
                            dj9 dj9Var2 = dj9.a;
                            rb8 rb8Var3 = rb8Var2;
                            Context context4 = context3;
                            switch (b3) {
                                case 0:
                                    a21 a21Var2 = (a21) obj13;
                                    a21Var2.getClass();
                                    s55.g(context4, rb8Var3, z11.a(z11Var, 0, 0, false, null, a21Var2, false, 13));
                                    break;
                                default:
                                    s55.g(context4, rb8Var3, z11.a(z11Var, 0, 0, ((Boolean) obj13).booleanValue(), null, null, false, 59));
                                    break;
                            }
                            return dj9Var2;
                        }
                    };
                    b33Var3.k0(objP5);
                } else {
                    zh0Var = zh0Var3;
                }
                s55.i(a21Var, (h13) objP5, l68.f(il5Var3, 1.0f), b33Var3, 384);
                a21 a21Var2 = a21.Y;
                if (a21Var == a21Var2) {
                    i3 = R.string.chord_keyc_note;
                    ne1Var = ne1Var8;
                    context = context3;
                } else {
                    if (c21Var != null) {
                        fc2 fc2Var = c21Var.e;
                        ne1Var = ne1Var8;
                        context = context3;
                        if (fc2Var.d < 0.75d || fc2Var.e < 0.75d) {
                            i3 = R.string.chord_easy_missing;
                        }
                    } else {
                        ne1Var = ne1Var8;
                        context = context3;
                    }
                    i3 = 0;
                }
                if (i3 != 0) {
                    fo0.C(6.0f, -16583708, b33Var3, b33Var3, il5Var3);
                    z69.b(un9.i(i3, b33Var3), null, k76Var2.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var3.k(rb2Var2)).e, b33Var3, 0, 0, 131066);
                    b33Var3.q(false);
                } else {
                    b33Var3.b0(-16433792);
                    b33Var3.q(false);
                }
                y44 y44Var = c21Var != null ? c21Var.j : null;
                if (y44Var != null) {
                    fo0.C(10.0f, -16349906, b33Var3, b33Var3, il5Var3);
                    z69.b(un9.j(R.string.chord_key, new Object[]{np5.e(y44Var)}, b33Var3), null, k76Var2.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var3.k(rb2Var2)).c, b33Var3, 0, 0, 131066);
                    if (z11Var.a != 0 || c21Var.f == a21Var2) {
                        z4 = false;
                        b33Var3.b0(415123995);
                        y44 y44Var2 = c21Var.a.c;
                        if (y44Var2 == null) {
                            b33Var3.b0(-16058042);
                        } else {
                            b33Var3.b0(-16058041);
                            z69.b(un9.j(R.string.chord_original_key, new Object[]{np5.e(y44Var2)}, b33Var3), null, k76Var2.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var3.k(rb2Var2)).e, b33Var3, 0, 0, 131066);
                            z4 = false;
                        }
                        b33Var3.q(z4);
                        b33Var3.q(z4);
                    } else {
                        b33Var3.b0(-15919936);
                        z4 = false;
                        b33Var3.q(false);
                    }
                    b33Var3.q(z4);
                } else {
                    b33Var3.b0(-15902080);
                    b33Var3.q(false);
                }
                b33Var3.q(true);
                if (c21Var == null || ((List) c21Var.k.getValue()).isEmpty()) {
                    ne1Var2 = ne1Var9;
                    ne1Var3 = ne1Var;
                    f = 1.0f;
                    i4 = 0;
                    b33Var3.b0(639166762);
                    b33Var3.q(false);
                } else {
                    fo0.C(12.0f, 638864047, b33Var3, b33Var3, il5Var3);
                    ne1Var2 = ne1Var9;
                    ne1Var3 = ne1Var;
                    z69.b(un9.i(R.string.chord_used, b33Var3), rr5.h0(il5Var3, 20.0f, 0.0f, 2), k76Var2.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var3.k(rb2Var2)).j, b33Var3, 48, 0, 131064);
                    b33Var3 = b33Var3;
                    f = 1.0f;
                    s55.r(c21Var, wl1.h(il5Var3, 6.0f, b33Var3, il5Var3, 1.0f), b33Var3, 48);
                    i4 = 0;
                    b33Var3.q(false);
                }
                ll5 ll5VarH02 = rr5.h0(l68.f(il5Var3, f), 20.0f, 0.0f, 2);
                ka1 ka1VarA6 = ia1.a(vsVar2, lb0Var2, b33Var3, i4);
                int iHashCode6 = Long.hashCode(b33Var3.U);
                sb6 sb6VarM6 = b33Var3.m();
                ll5 ll5VarB6 = bi1.B(b33Var3, ll5VarH02);
                b33Var3.e0();
                if (b33Var3.T) {
                    b33Var3.l(do3Var);
                } else {
                    b33Var3.n0();
                }
                ne1 ne1Var12 = ne1Var3;
                nl8.B(b33Var3, ne1Var12, ka1VarA6);
                nl8.B(b33Var3, ne1Var2, sb6VarM6);
                fo0.t(iHashCode6, b33Var3, ne1Var10, b33Var3);
                nl8.B(b33Var3, ne1Var11, ll5VarB6);
                d6.j(b33Var3, l68.h(il5Var3, 8.0f));
                if ((c21Var != null ? c21Var.f : null) != a21Var2) {
                    b33Var3.b0(415461361);
                    String strI4 = un9.i(R.string.chord_transpose, b33Var3);
                    String strO = s55.O(z11Var.a);
                    int i8 = z11Var.a;
                    boolean z5 = i8 > -11;
                    boolean z6 = i8 < 11;
                    context2 = context;
                    rb8Var = rb8Var2;
                    boolean zI3 = b33Var3.i(context2) | b33Var3.i(rb8Var) | b33Var3.i(z11Var);
                    Object objP6 = b33Var3.P();
                    zh0Var2 = zh0Var;
                    if (zI3 || objP6 == zh0Var2) {
                        final byte b3 = 0;
                        objP6 = new f13() { // from class: t11
                            @Override // defpackage.f13
                            public final Object a() {
                                byte b4 = b3;
                                dj9 dj9Var2 = dj9.a;
                                rb8 rb8Var3 = rb8Var;
                                Context context4 = context2;
                                switch (b4) {
                                    case 0:
                                        s55.g(context4, rb8Var3, z11.a(z11Var, r4.a - 1, 0, false, null, null, false, 62));
                                        break;
                                    case 1:
                                        z11 z11Var2 = z11Var;
                                        s55.g(context4, rb8Var3, z11.a(z11Var2, z11Var2.a + 1, 0, false, null, null, false, 62));
                                        break;
                                    default:
                                        s55.g(context4, rb8Var3, z11.a(z11Var, 0, 0, !r4.c, null, null, false, 59));
                                        break;
                                }
                                return dj9Var2;
                            }
                        };
                        b33Var3.k0(objP6);
                    }
                    f13 f13Var2 = (f13) objP6;
                    boolean zI4 = b33Var3.i(context2) | b33Var3.i(rb8Var) | b33Var3.i(z11Var);
                    Object objP7 = b33Var3.P();
                    if (zI4 || objP7 == zh0Var2) {
                        final byte b4 = 1;
                        objP7 = new f13() { // from class: t11
                            @Override // defpackage.f13
                            public final Object a() {
                                byte b42 = b4;
                                dj9 dj9Var2 = dj9.a;
                                rb8 rb8Var3 = rb8Var;
                                Context context4 = context2;
                                switch (b42) {
                                    case 0:
                                        s55.g(context4, rb8Var3, z11.a(z11Var, r4.a - 1, 0, false, null, null, false, 62));
                                        break;
                                    case 1:
                                        z11 z11Var2 = z11Var;
                                        s55.g(context4, rb8Var3, z11.a(z11Var2, z11Var2.a + 1, 0, false, null, null, false, 62));
                                        break;
                                    default:
                                        s55.g(context4, rb8Var3, z11.a(z11Var, 0, 0, !r4.c, null, null, false, 59));
                                        break;
                                }
                                return dj9Var2;
                            }
                        };
                        b33Var3.k0(objP7);
                    }
                    s55.p(strI4, strO, z5, z6, f13Var2, (f13) objP7, b33Var3, 0);
                    z2 = false;
                } else {
                    rb8Var = rb8Var2;
                    context2 = context;
                    zh0Var2 = zh0Var;
                    z2 = false;
                    b33Var3.b0(-5347913);
                }
                b33Var3.q(z2);
                int i9 = c21Var != null ? c21Var.g : z11Var.b;
                if ((c21Var != null ? c21Var.f : null) != a21Var2) {
                    b33Var3.b0(415473345);
                    String strI5 = un9.i(R.string.chord_capo, b33Var3);
                    String strValueOf = String.valueOf(i9);
                    boolean z7 = i9 > 0;
                    boolean z8 = i9 < 7;
                    boolean zI5 = b33Var3.i(context2) | b33Var3.i(rb8Var) | b33Var3.i(z11Var) | b33Var3.e(i9);
                    Object objP8 = b33Var3.P();
                    if (zI5 || objP8 == zh0Var2) {
                        final byte b5 = 0;
                        final int i10 = i9;
                        final rb8 rb8Var3 = rb8Var;
                        final Context context4 = context2;
                        objP8 = new f13() { // from class: u11
                            @Override // defpackage.f13
                            public final Object a() {
                                byte b6 = b5;
                                dj9 dj9Var2 = dj9.a;
                                rb8 rb8Var4 = rb8Var3;
                                Context context5 = context4;
                                int i11 = i10;
                                switch (b6) {
                                    case 0:
                                        s55.g(context5, rb8Var4, z11.a(z11Var, 0, i11 - 1, false, null, null, true, 29));
                                        break;
                                    default:
                                        s55.g(context5, rb8Var4, z11.a(z11Var, 0, i11 + 1, false, null, null, true, 29));
                                        break;
                                }
                                return dj9Var2;
                            }
                        };
                        b33Var3.k0(objP8);
                    }
                    f13 f13Var3 = (f13) objP8;
                    boolean zI6 = b33Var3.i(context2) | b33Var3.i(rb8Var) | b33Var3.i(z11Var) | b33Var3.e(i9);
                    Object objP9 = b33Var3.P();
                    if (zI6 || objP9 == zh0Var2) {
                        final byte b6 = 1;
                        final int i11 = i9;
                        final rb8 rb8Var4 = rb8Var;
                        final Context context5 = context2;
                        objP9 = new f13() { // from class: u11
                            @Override // defpackage.f13
                            public final Object a() {
                                byte b62 = b6;
                                dj9 dj9Var2 = dj9.a;
                                rb8 rb8Var42 = rb8Var4;
                                Context context52 = context5;
                                int i112 = i11;
                                switch (b62) {
                                    case 0:
                                        s55.g(context52, rb8Var42, z11.a(z11Var, 0, i112 - 1, false, null, null, true, 29));
                                        break;
                                    default:
                                        s55.g(context52, rb8Var42, z11.a(z11Var, 0, i112 + 1, false, null, null, true, 29));
                                        break;
                                }
                                return dj9Var2;
                            }
                        };
                        b33Var3.k0(objP9);
                    }
                    s55.p(strI5, strValueOf, z7, z8, f13Var3, (f13) objP9, b33Var3, 0);
                    b33Var3.q(false);
                } else {
                    b33Var3.b0(-4868777);
                    b33Var3.q(false);
                }
                if ((c21Var != null ? c21Var.f : null) == a21.Z) {
                    b33Var3.b0(-4790409);
                    ll5 ll5VarB7 = rr5.B(l68.f(il5Var3, 1.0f), hk7.b(12.0f));
                    boolean zI7 = b33Var3.i(context2) | b33Var3.i(rb8Var) | b33Var3.i(z11Var);
                    Object objP10 = b33Var3.P();
                    if (zI7 || objP10 == zh0Var2) {
                        final byte b7 = 2;
                        objP10 = new f13() { // from class: t11
                            @Override // defpackage.f13
                            public final Object a() {
                                byte b42 = b7;
                                dj9 dj9Var2 = dj9.a;
                                rb8 rb8Var32 = rb8Var;
                                Context context42 = context2;
                                switch (b42) {
                                    case 0:
                                        s55.g(context42, rb8Var32, z11.a(z11Var, r4.a - 1, 0, false, null, null, false, 62));
                                        break;
                                    case 1:
                                        z11 z11Var2 = z11Var;
                                        s55.g(context42, rb8Var32, z11.a(z11Var2, z11Var2.a + 1, 0, false, null, null, false, 62));
                                        break;
                                    default:
                                        s55.g(context42, rb8Var32, z11.a(z11Var, 0, 0, !r4.c, null, null, false, 59));
                                        break;
                                }
                                return dj9Var2;
                            }
                        };
                        b33Var3.k0(objP10);
                    }
                    ll5 ll5VarH03 = rr5.h0(eh9.Z(ll5VarB7, false, null, null, (f13) objP10, 15), 0.0f, 12.0f, 1);
                    el7 el7VarA = cl7.a(rw.c, t.t0, b33Var3, 48);
                    zh0 zh0Var4 = zh0Var2;
                    int iHashCode7 = Long.hashCode(b33Var3.U);
                    sb6 sb6VarM7 = b33Var3.m();
                    ll5 ll5VarB8 = bi1.B(b33Var3, ll5VarH03);
                    b33Var3.e0();
                    if (b33Var3.T) {
                        b33Var3.l(do3Var);
                    } else {
                        b33Var3.n0();
                    }
                    nl8.B(b33Var3, ne1Var12, el7VarA);
                    nl8.B(b33Var3, ne1Var2, sb6VarM7);
                    fo0.t(iHashCode7, b33Var3, ne1Var10, b33Var3);
                    nl8.B(b33Var3, ne1Var11, ll5VarB8);
                    z69.b(un9.i(R.string.chord_simplify, b33Var3), new e84(1.0f, true), k76Var2.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var3.k(rb2Var2)).c, b33Var3, 0, 0, 131064);
                    boolean z9 = z11Var.c;
                    boolean zI8 = b33Var3.i(context2) | b33Var3.i(rb8Var) | b33Var3.i(z11Var);
                    Object objP11 = b33Var3.P();
                    if (zI8 || objP11 == zh0Var4) {
                        z3 = true;
                        final boolean z10 = true ? 1 : 0;
                        objP11 = new h13() { // from class: s11
                            @Override // defpackage.h13
                            public final Object b(Object obj13) {
                                byte b32 = z10;
                                dj9 dj9Var2 = dj9.a;
                                rb8 rb8Var32 = rb8Var;
                                Context context42 = context2;
                                switch (b32) {
                                    case 0:
                                        a21 a21Var22 = (a21) obj13;
                                        a21Var22.getClass();
                                        s55.g(context42, rb8Var32, z11.a(z11Var, 0, 0, false, null, a21Var22, false, 13));
                                        break;
                                    default:
                                        s55.g(context42, rb8Var32, z11.a(z11Var, 0, 0, ((Boolean) obj13).booleanValue(), null, null, false, 59));
                                        break;
                                }
                                return dj9Var2;
                            }
                        };
                        b33Var3.k0(objP11);
                    } else {
                        z3 = true;
                    }
                    rw.c(z9, (h13) objP11, false, null, b33Var3, 0, 12);
                    b33Var3.q(z3);
                    b33Var3.q(false);
                } else {
                    z3 = true;
                    b33Var3.b0(-4236873);
                    b33Var3.q(false);
                }
                b33Var3.q(z3);
                b33Var3.q(z3);
                return dj9Var;
            case 3:
                x42 x42Var = (x42) obj8;
                final Context context6 = (Context) obj7;
                final bq bqVar = (bq) obj5;
                final ArrayList arrayList5 = (ArrayList) obj4;
                pj8 pj8Var2 = (pj8) obj6;
                lf1 lf1Var4 = (lf1) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var4 = (b33) lf1Var4;
                if (b33Var4.S(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    boolean zI9 = b33Var4.i(context6) | b33Var4.i(bqVar) | b33Var4.i(arrayList5);
                    Object objP12 = b33Var4.P();
                    if (zI9 || objP12 == zh0Var3) {
                        final byte b8 = 0;
                        objP12 = new f13() { // from class: a04
                            @Override // defpackage.f13
                            public final Object a() {
                                byte b9 = b8;
                                dj9 dj9Var2 = dj9.a;
                                Context context7 = context6;
                                switch (b9) {
                                    case 0:
                                        context7.getClass();
                                        bq bqVar2 = bqVar;
                                        bqVar2.getClass();
                                        l62 l62Var = l62.a;
                                        l62.g(context7, bqVar2, arrayList5);
                                        break;
                                    default:
                                        context7.getClass();
                                        bq bqVar3 = bqVar;
                                        bqVar3.getClass();
                                        l62 l62Var2 = l62.a;
                                        ArrayList arrayList6 = arrayList5;
                                        if (!arrayList6.isEmpty()) {
                                            Context applicationContext = context7.getApplicationContext();
                                            l62.i.addAll(arrayList6);
                                            ck1 ck1Var = bqVar3.b;
                                            px1 px1Var = w32.a;
                                            rr5.Y(ck1Var, mw1.Z, null, new pv(arrayList6, applicationContext, bqVar3, (ek1) null, (byte) 1), 2);
                                            break;
                                        }
                                        break;
                                }
                                return dj9Var2;
                            }
                        };
                        b33Var4.k0(objP12);
                    }
                    f13 f13Var4 = (f13) objP12;
                    boolean zI10 = b33Var4.i(context6) | b33Var4.i(bqVar) | b33Var4.i(arrayList5) | b33Var4.g(pj8Var2);
                    Object objP13 = b33Var4.P();
                    if (zI10 || objP13 == zh0Var3) {
                        objP13 = new y40((Object) context6, (Object) bqVar, (Object) arrayList5, (Object) pj8Var2, (byte) 19);
                        b33Var4.k0(objP13);
                    }
                    f13 f13Var5 = (f13) objP13;
                    boolean zI11 = b33Var4.i(context6) | b33Var4.i(bqVar) | b33Var4.i(arrayList5);
                    Object objP14 = b33Var4.P();
                    if (zI11 || objP14 == zh0Var3) {
                        final byte b9 = 1;
                        objP14 = new f13() { // from class: a04
                            @Override // defpackage.f13
                            public final Object a() {
                                byte b92 = b9;
                                dj9 dj9Var2 = dj9.a;
                                Context context7 = context6;
                                switch (b92) {
                                    case 0:
                                        context7.getClass();
                                        bq bqVar2 = bqVar;
                                        bqVar2.getClass();
                                        l62 l62Var = l62.a;
                                        l62.g(context7, bqVar2, arrayList5);
                                        break;
                                    default:
                                        context7.getClass();
                                        bq bqVar3 = bqVar;
                                        bqVar3.getClass();
                                        l62 l62Var2 = l62.a;
                                        ArrayList arrayList6 = arrayList5;
                                        if (!arrayList6.isEmpty()) {
                                            Context applicationContext = context7.getApplicationContext();
                                            l62.i.addAll(arrayList6);
                                            ck1 ck1Var = bqVar3.b;
                                            px1 px1Var = w32.a;
                                            rr5.Y(ck1Var, mw1.Z, null, new pv(arrayList6, applicationContext, bqVar3, (ek1) null, (byte) 1), 2);
                                            break;
                                        }
                                        break;
                                }
                                return dj9Var2;
                            }
                        };
                        b33Var4.k0(objP14);
                    }
                    kz7.f(x42Var, null, null, f13Var4, f13Var5, (f13) objP14, null, null, b33Var4, 0, 454);
                } else {
                    b33Var4.V();
                }
                return dj9Var;
            case 4:
                fh4 fh4Var = (fh4) obj8;
                List list3 = (List) obj7;
                aj0 aj0Var = (aj0) obj5;
                pj8 pj8Var3 = (pj8) obj6;
                pj8 pj8Var4 = (pj8) obj4;
                lf1 lf1Var5 = (lf1) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var5 = (b33) lf1Var5;
                if (b33Var5.S(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    String strH2 = un9.h(R.plurals.library_n_songs, list3.size(), new Object[]{Integer.valueOf(list3.size())}, b33Var5);
                    jd8 jd8Var = (jd8) pj8Var4.getValue();
                    oe1 oe1Var = new oe1((byte) 27);
                    boolean zBooleanValue = ((Boolean) pj8Var3.getValue()).booleanValue();
                    boolean zI12 = b33Var5.i(aj0Var);
                    Object objP15 = b33Var5.P();
                    if (zI12 || objP15 == zh0Var3) {
                        objP15 = new fw(aj0Var, (byte) 26);
                        b33Var5.k0(objP15);
                    }
                    h13 h13Var2 = (h13) objP15;
                    boolean zI13 = b33Var5.i(aj0Var) | b33Var5.g(pj8Var3);
                    Object objP16 = b33Var5.P();
                    if (zI13 || objP16 == zh0Var3) {
                        objP16 = new gw(aj0Var, pj8Var3, (byte) 8);
                        b33Var5.k0(objP16);
                    }
                    oz.H(fh4Var, strH2, jd8Var, jd8.Z, oe1Var, zBooleanValue, h13Var2, (f13) objP16, null, null, b33Var5, 8, 768);
                } else {
                    b33Var5.V();
                }
                return dj9Var;
            case 5:
                return e(obj, obj2, obj3);
            case 6:
                return g(obj, obj2, obj3);
            case 7:
                return h(obj, obj2, obj3);
            case 8:
                th6 th6Var = (th6) obj6;
                bq bqVar2 = (bq) obj7;
                List list4 = (List) obj5;
                Set set2 = (Set) obj4;
                h13 h13Var3 = (h13) obj8;
                lf1 lf1Var6 = (lf1) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((jo) obj).getClass();
                boolean z11 = (iIntValue6 & 17) != 16;
                int i12 = iIntValue6 & 1;
                b33 b33Var6 = (b33) lf1Var6;
                if (b33Var6.S(i12, z11)) {
                    o47.o(th6Var, bqVar2, list4, set2, h13Var3, b33Var6, 72);
                } else {
                    b33Var6.V();
                }
                return dj9Var;
            case 9:
                return i(obj, obj2, obj3);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return o(obj, obj2, obj3);
            case DictionaryEntry.READING /* 11 */:
                return p(obj, obj2, obj3);
            default:
                aj0 aj0Var2 = (aj0) obj8;
                k76 k76Var3 = (k76) obj7;
                pj8 pj8Var5 = (pj8) obj6;
                pj8 pj8Var6 = (pj8) obj5;
                pj8 pj8Var7 = (pj8) obj4;
                lf1 lf1Var7 = (lf1) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var7 = (b33) lf1Var7;
                if (b33Var7.S(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    l89 l89Var = l89.a;
                    l89Var.a(un9.i(R.string.look_theme_mode, b33Var7), b33Var7, 48);
                    ll5 ll5VarH2 = wl1.h(il5Var3, 12.0f, b33Var7, il5Var3, 1.0f);
                    el7 el7VarA2 = cl7.a(rw.g, t.t0, b33Var7, 54);
                    int iHashCode8 = Long.hashCode(b33Var7.U);
                    sb6 sb6VarM8 = b33Var7.m();
                    ll5 ll5VarB9 = bi1.B(b33Var7, ll5VarH2);
                    ff1.l.getClass();
                    b33Var7.e0();
                    if (b33Var7.T) {
                        b33Var7.l(do3Var);
                    } else {
                        b33Var7.n0();
                    }
                    ne1 ne1Var13 = t.O0;
                    nl8.B(b33Var7, ne1Var13, el7VarA2);
                    ne1 ne1Var14 = t.N0;
                    nl8.B(b33Var7, ne1Var14, sb6VarM8);
                    Integer numValueOf3 = Integer.valueOf(iHashCode8);
                    ne1 ne1Var15 = t.P0;
                    nl8.B(b33Var7, ne1Var15, numValueOf3);
                    nl8.y(b33Var7);
                    ne1 ne1Var16 = t.M0;
                    nl8.B(b33Var7, ne1Var16, ll5VarB9);
                    j89 j89Var = (j89) pj8Var5.getValue();
                    boolean zI14 = b33Var7.i(aj0Var2);
                    Object objP17 = b33Var7.P();
                    if (zI14 || objP17 == zh0Var3) {
                        objP17 = new k89(aj0Var2, (byte) 0);
                        b33Var7.k0(objP17);
                    }
                    tt3.c0(j89.X, R.string.look_mode_system_a11y, j89Var, (h13) ((h23) objP17), b33Var7, 6);
                    d6.j(b33Var7, l68.o(il5Var3, 12.0f));
                    de0.a(bi1.h(l68.n(il5Var3, 1.0f, 32.0f), k76Var3.d, oz.z), b33Var7, 0);
                    d6.j(b33Var7, l68.o(il5Var3, 12.0f));
                    j89 j89Var2 = (j89) pj8Var5.getValue();
                    boolean zI15 = b33Var7.i(aj0Var2);
                    Object objP18 = b33Var7.P();
                    if (zI15 || objP18 == zh0Var3) {
                        objP18 = new k89(aj0Var2, (byte) 1);
                        b33Var7.k0(objP18);
                    }
                    tt3.c0(j89.Y, R.string.look_mode_light_a11y, j89Var2, (h13) ((h23) objP18), b33Var7, 6);
                    d6.j(b33Var7, l68.o(il5Var3, 12.0f));
                    j89 j89Var3 = (j89) pj8Var5.getValue();
                    boolean zI16 = b33Var7.i(aj0Var2);
                    Object objP19 = b33Var7.P();
                    if (zI16 || objP19 == zh0Var3) {
                        objP19 = new k89(aj0Var2, (byte) 2);
                        b33Var7.k0(objP19);
                    }
                    tt3.c0(j89.Z, R.string.look_mode_dark_a11y, j89Var3, (h13) ((h23) objP19), b33Var7, 6);
                    d6.j(b33Var7, l68.o(il5Var3, 12.0f));
                    j89 j89Var4 = (j89) pj8Var5.getValue();
                    boolean zI17 = b33Var7.i(aj0Var2);
                    Object objP20 = b33Var7.P();
                    if (zI17 || objP20 == zh0Var3) {
                        objP20 = new k89(aj0Var2, (byte) 3);
                        b33Var7.k0(objP20);
                    }
                    tt3.c0(j89.h0, R.string.look_mode_black_a11y, j89Var4, (h13) ((h23) objP20), b33Var7, 6);
                    wl1.v(b33Var7, true, il5Var3, 24.0f, b33Var7);
                    l89Var.a(un9.i(R.string.look_palette, b33Var7), b33Var7, 48);
                    d6.j(b33Var7, l68.h(il5Var3, 12.0f));
                    boolean zW = sg0.W(b33Var7);
                    ll5 ll5VarG = st3.G(l68.f(il5Var3, 1.0f), st3.E(b33Var7), true, false);
                    el7 el7VarA3 = cl7.a(new ys(12.0f, true, new qi0((byte) 6)), t.s0, b33Var7, 6);
                    int iHashCode9 = Long.hashCode(b33Var7.U);
                    sb6 sb6VarM9 = b33Var7.m();
                    ll5 ll5VarB10 = bi1.B(b33Var7, ll5VarG);
                    b33Var7.e0();
                    if (b33Var7.T) {
                        b33Var7.l(do3Var);
                    } else {
                        b33Var7.n0();
                    }
                    nl8.B(b33Var7, ne1Var13, el7VarA3);
                    nl8.B(b33Var7, ne1Var14, sb6VarM9);
                    fo0.t(iHashCode9, b33Var7, ne1Var15, b33Var7);
                    nl8.B(b33Var7, ne1Var16, ll5VarB10);
                    String strI6 = un9.i(R.string.look_palette_dynamic, b33Var7);
                    boolean z12 = ((x81) pj8Var6.getValue()) == x81.Y;
                    boolean zI18 = b33Var7.i(aj0Var2);
                    Object objP21 = b33Var7.P();
                    if (zI18 || objP21 == zh0Var3) {
                        objP21 = new mr(aj0Var2, (byte) 2);
                        b33Var7.k0(objP21);
                    }
                    tt3.F(strI6, z12, null, (f13) objP21, b33Var7, 384);
                    b33Var7.b0(-1813551231);
                    int i13 = 0;
                    for (Object obj13 : fa1.a) {
                        int i14 = i13 + 1;
                        if (i13 < 0) {
                            r55.l0();
                            throw null;
                        }
                        long j3 = ((p81) obj13).a;
                        boolean zF = b33Var7.f(j3) | b33Var7.h(zW);
                        Object objP22 = b33Var7.P();
                        if (zF || objP22 == zh0Var3) {
                            objP22 = i89.e(j3, zW);
                            b33Var7.k0(objP22);
                        }
                        b91 b91Var = (b91) objP22;
                        String strI7 = un9.i(((Number) l89.c.get(i13)).intValue(), b33Var7);
                        boolean z13 = ((x81) pj8Var6.getValue()) == x81.Z && ((Number) pj8Var7.getValue()).intValue() == k75.v0(j3);
                        List listZ = r55.Z(new p81(b91Var.b), new p81(b91Var.f), new p81(b91Var.j));
                        boolean zI19 = b33Var7.i(aj0Var2) | b33Var7.f(j3);
                        Object objP23 = b33Var7.P();
                        if (zI19 || objP23 == zh0Var3) {
                            objP23 = new ol((byte) 2, j3, aj0Var2);
                            b33Var7.k0(objP23);
                        }
                        tt3.F(strI7, z13, listZ, (f13) objP23, b33Var7, 0);
                        i13 = i14;
                    }
                    b33Var7.q(false);
                    b33Var7.q(true);
                } else {
                    b33Var7.V();
                }
                return dj9Var;
        }
    }

    public /* synthetic */ mu(aj0 aj0Var, pj8 pj8Var, fk6 fk6Var, pj8 pj8Var2, pj8 pj8Var3) {
        this.X = (byte) 5;
        this.Z = aj0Var;
        this.Y = pj8Var;
        this.h0 = fk6Var;
        this.i0 = pj8Var2;
        this.j0 = pj8Var3;
    }

    public /* synthetic */ mu(x42 x42Var, Context context, bq bqVar, ArrayList arrayList, pj8 pj8Var) {
        this.X = (byte) 3;
        this.Z = x42Var;
        this.h0 = context;
        this.i0 = bqVar;
        this.j0 = arrayList;
        this.Y = pj8Var;
    }

    public /* synthetic */ mu(fh4 fh4Var, List list, aj0 aj0Var, pj8 pj8Var, pj8 pj8Var2) {
        this.X = (byte) 4;
        this.Z = fh4Var;
        this.h0 = list;
        this.i0 = aj0Var;
        this.Y = pj8Var;
        this.j0 = pj8Var2;
    }

    public /* synthetic */ mu(x46 x46Var, String str, ny3 ny3Var, String str2, b66 b66Var) {
        this.X = (byte) 7;
        this.Y = x46Var;
        this.h0 = str;
        this.j0 = ny3Var;
        this.i0 = str2;
        this.Z = b66Var;
    }

    public /* synthetic */ mu(Object obj, Object obj2, Object obj3, Object obj4, h13 h13Var, byte b) {
        this.X = b;
        this.Y = obj;
        this.h0 = obj2;
        this.i0 = obj3;
        this.j0 = obj4;
        this.Z = h13Var;
    }

    public /* synthetic */ mu(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
        this.h0 = obj3;
        this.i0 = obj4;
        this.j0 = obj5;
    }

    public /* synthetic */ mu(String str, ArrayList arrayList, m28 m28Var, f13 f13Var, f13 f13Var2) {
        this.X = (byte) 11;
        this.h0 = str;
        this.Y = arrayList;
        this.Z = m28Var;
        this.i0 = f13Var;
        this.j0 = f13Var2;
    }
}
