package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class zu implements h13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ List Z;
    public final /* synthetic */ String h0;
    public final /* synthetic */ List i0;
    public final /* synthetic */ String j0;
    public final /* synthetic */ boolean k0;
    public final /* synthetic */ boolean l0;
    public final /* synthetic */ Context m0;
    public final /* synthetic */ String n0;
    public final /* synthetic */ Object o0;
    public final /* synthetic */ Object p0;
    public final /* synthetic */ Object q0;
    public final /* synthetic */ Object r0;
    public final /* synthetic */ Object s0;
    public final /* synthetic */ pj8 t0;
    public final /* synthetic */ Object u0;
    public final /* synthetic */ Object v0;
    public final /* synthetic */ Object w0;
    public final /* synthetic */ Object x0;
    public final /* synthetic */ Object y0;

    public /* synthetic */ zu(iv ivVar, uv uvVar, boolean z, List list, List list2, pj8 pj8Var, List list3, String str, boolean z2, Context context, b66 b66Var, h13 h13Var, String str2, String str3, ny3 ny3Var, bj1 bj1Var, boolean z3, pj8 pj8Var2, pj8 pj8Var3, pj8 pj8Var4) {
        this.o0 = ivVar;
        this.p0 = uvVar;
        this.Y = z;
        this.Z = list;
        this.i0 = list2;
        this.r0 = pj8Var;
        this.q0 = list3;
        this.h0 = str;
        this.k0 = z2;
        this.m0 = context;
        this.v0 = b66Var;
        this.w0 = h13Var;
        this.j0 = str2;
        this.n0 = str3;
        this.x0 = ny3Var;
        this.y0 = bj1Var;
        this.l0 = z3;
        this.s0 = pj8Var2;
        this.t0 = pj8Var3;
        this.u0 = pj8Var4;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        boolean z;
        iv ivVar;
        dj9 dj9Var;
        bj1 bj1Var;
        byte b;
        ny3 ny3Var;
        String str;
        byte b2 = this.X;
        dj9 dj9Var2 = dj9.a;
        Object obj2 = this.y0;
        Object obj3 = this.x0;
        Object obj4 = this.w0;
        Object obj5 = this.v0;
        Object obj6 = this.u0;
        Object obj7 = this.s0;
        Object obj8 = this.r0;
        Object obj9 = this.q0;
        Object obj10 = this.p0;
        Object obj11 = this.o0;
        switch (b2) {
            case 0:
                iv ivVar2 = (iv) obj11;
                uv uvVar = (uv) obj10;
                e86 e86Var = uvVar.f;
                pj8 pj8Var = (pj8) obj8;
                List list = (List) obj9;
                b66 b66Var = (b66) obj5;
                h13 h13Var = (h13) obj4;
                ny3 ny3Var2 = (ny3) obj3;
                bj1 bj1Var2 = (bj1) obj2;
                pj8 pj8Var2 = (pj8) obj7;
                pj8 pj8Var3 = (pj8) obj6;
                lb4 lb4Var = (lb4) obj;
                lb4Var.getClass();
                boolean z2 = this.Y;
                String str2 = this.h0;
                if (ivVar2 == null && ((bu) pj8Var.getValue()) == null && !uvVar.d && ((Throwable) e86Var.getValue()) == null) {
                    lb4.b0(lb4Var, "skeleton", tt3.c, 2);
                    dj9Var = dj9Var2;
                    bj1Var = bj1Var2;
                    z = z2;
                    b = 2;
                    ivVar = ivVar2;
                } else {
                    z = z2;
                    bv bvVar = new bv(list, str2, this.k0, uvVar, z, ivVar2, this.m0, b66Var);
                    ivVar = ivVar2;
                    dj9Var = dj9Var2;
                    bj1Var = bj1Var2;
                    b = 2;
                    lb4.b0(lb4Var, "header", new ce1(-192014450, true, bvVar), 2);
                }
                String str3 = this.n0;
                boolean z3 = this.l0;
                if (z) {
                    List list2 = this.Z;
                    boolean zIsEmpty = list2.isEmpty();
                    String str4 = this.j0;
                    if (!zIsEmpty) {
                        lb4.b0(lb4Var, "lib-songs", new ce1(1642969367, true, new z6(h13Var, str4, str2, b)), b);
                        lb4Var.c0(list2.size(), new gk((byte) 24), new gk((byte) 25), new ce1(209161760, true, new g03(list2, str3, ny3Var2, b66Var, bj1Var, z3, pj8Var2)));
                    }
                    pj8 pj8Var4 = this.t0;
                    if (!((List) pj8Var4.getValue()).isEmpty()) {
                        lb4.b0(lb4Var, "lib-albums", new ce1(691425678, true, new mu(pj8Var4, h13Var, str4, str2, ny3Var2, (byte) 0)), 2);
                    }
                } else {
                    String str5 = str3;
                    if (ivVar != null) {
                        String str6 = ivVar.h;
                        if (str6 == null || rp8.e0(str6)) {
                            str6 = null;
                        }
                        String str7 = ivVar.i;
                        if (str7 == null || rp8.e0(str7)) {
                            str7 = null;
                        }
                        String str8 = ivVar.b;
                        if (str8 == null || !((Boolean) pj8Var3.getValue()).booleanValue() || rp8.e0(str8)) {
                            str8 = null;
                        }
                        if (str6 != null || str7 != null || str8 != null) {
                            lb4.b0(lb4Var, "about", new ce1(1218578107, true, new z6(str8, str6, str7, (byte) 3)), 2);
                        }
                    } else {
                        Throwable th = (Throwable) e86Var.getValue();
                        if (th != null && !((Boolean) uvVar.g.getValue()).booleanValue()) {
                            lb4.b0(lb4Var, "problem", new ce1(1418230020, true, new w(th, uvVar, (byte) 6)), 2);
                        } else if (((bu) pj8Var.getValue()) != null) {
                            lb4.b0(lb4Var, "loading", tt3.d, 2);
                        }
                    }
                    int i = 0;
                    for (Object obj12 : this.i0) {
                        int i2 = i + 1;
                        if (i < 0) {
                            r55.l0();
                            throw null;
                        }
                        m38 m38Var = (m38) obj12;
                        kj4 kj4Var = m38Var.c;
                        nu nuVar = (kj4Var == null || (str = kj4Var.a) == null) ? null : new nu(h13Var, str, kj4Var, m38Var);
                        if (y76.K(m38Var)) {
                            List list3 = m38Var.b;
                            ArrayList arrayList = new ArrayList();
                            for (Object obj13 : list3) {
                                if (obj13 instanceof oc9) {
                                    arrayList.add(obj13);
                                }
                            }
                            lb4Var.a0(u06.k(i, "sh"), "title", new ce1(-1674033979, true, new w(m38Var, nuVar, (byte) 7)));
                            int size = arrayList.size();
                            hg hgVar = new hg(i, (byte) 2);
                            gk gkVar = new gk((byte) 26);
                            String str9 = str5;
                            ny3 ny3Var3 = ny3Var2;
                            cv cvVar = new cv((byte) 0, arrayList, str9, ny3Var3, b66Var, pj8Var2, z3);
                            str5 = str9;
                            ny3Var = ny3Var3;
                            lb4Var.c0(size, hgVar, gkVar, new ce1(1231796636, true, cvVar));
                        } else {
                            ny3Var = ny3Var2;
                            lb4Var.a0(u06.k(i, "sc"), "carousel", new ce1(572124508, true, new z6((Object) m38Var, (Object) ny3Var, (f13) nuVar, (byte) 1)));
                        }
                        i = i2;
                        ny3Var2 = ny3Var;
                    }
                }
                return dj9Var;
            default:
                final v19 v19Var = (v19) obj11;
                final s09 s09Var = (s09) obj10;
                final o29 o29Var = (o29) obj9;
                final k76 k76Var = (k76) obj8;
                final wp7 wp7Var = (wp7) obj7;
                final zq5 zq5Var = (zq5) this.t0;
                final bq bqVar = (bq) obj6;
                final zq5 zq5Var2 = (zq5) obj5;
                final zq5 zq5Var3 = (zq5) obj4;
                final zq5 zq5Var4 = (zq5) obj3;
                Map map = (Map) obj2;
                lb4 lb4Var2 = (lb4) obj;
                lb4Var2.getClass();
                final String str10 = this.h0;
                final boolean z4 = this.Y;
                final List list4 = this.i0;
                final String str11 = this.j0;
                final boolean z5 = this.k0;
                final boolean z6 = this.l0;
                final Context context = this.m0;
                lb4.b0(lb4Var2, "header", new ce1(1227885420, true, new x13() { // from class: n19
                    /* JADX WARN: Removed duplicated region for block: B:100:0x044c  */
                    /* JADX WARN: Removed duplicated region for block: B:102:0x0454  */
                    /* JADX WARN: Removed duplicated region for block: B:103:0x049e  */
                    /* JADX WARN: Removed duplicated region for block: B:107:0x04bf  */
                    /* JADX WARN: Removed duplicated region for block: B:168:0x06d9  */
                    /* JADX WARN: Removed duplicated region for block: B:82:0x0360  */
                    /* JADX WARN: Removed duplicated region for block: B:85:0x036b  */
                    /* JADX WARN: Removed duplicated region for block: B:92:0x0418  */
                    @Override // defpackage.x13
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object d(Object obj14, Object obj15, Object obj16) {
                        e86 e86Var2;
                        e86 e86Var3;
                        ArrayList arrayList2;
                        p09 p09Var;
                        boolean z7;
                        e86 e86Var4;
                        v19 v19Var2;
                        qz8 qz8Var;
                        ne1 ne1Var;
                        float f;
                        wp7 wp7Var2;
                        o29 o29Var2;
                        String str12;
                        boolean z8;
                        il5 il5Var;
                        boolean z9;
                        Object ii6Var;
                        ne1 ne1Var2 = t.M0;
                        ne1 ne1Var3 = t.P0;
                        ne1 ne1Var4 = t.N0;
                        ne1 ne1Var5 = t.O0;
                        v19 v19Var3 = v19Var;
                        e86 e86Var5 = v19Var3.f;
                        e86 e86Var6 = v19Var3.g;
                        lf1 lf1Var = (lf1) obj15;
                        int iIntValue = ((Integer) obj16).intValue();
                        ((o94) obj14).getClass();
                        b33 b33Var = (b33) lf1Var;
                        if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                            il5 il5Var2 = il5.b;
                            ll5 ll5VarH0 = rr5.h0(l68.f(il5Var2, 1.0f), 20.0f, 0.0f, 2);
                            ka1 ka1VarA = ia1.a(rw.e, t.w0, b33Var, 48);
                            int iHashCode = Long.hashCode(b33Var.U);
                            sb6 sb6VarM = b33Var.m();
                            ll5 ll5VarB = bi1.B(b33Var, ll5VarH0);
                            ff1.l.getClass();
                            b33Var.e0();
                            boolean z10 = b33Var.T;
                            do3 do3Var = p74.W0;
                            if (z10) {
                                b33Var.l(do3Var);
                            } else {
                                b33Var.n0();
                            }
                            nl8.B(b33Var, ne1Var5, ka1VarA);
                            nl8.B(b33Var, ne1Var4, sb6VarM);
                            fo0.t(iHashCode, b33Var, ne1Var3, b33Var);
                            nl8.B(b33Var, ne1Var2, ll5VarB);
                            s09 s09Var2 = s09Var;
                            k76 k76Var2 = k76Var;
                            if (s09Var2 != null) {
                                b33Var.b0(-455287416);
                                ll5 ll5VarM = l68.m(il5Var2, 208.0f);
                                r09 r09Var = s09.Companion;
                                sp8.g(s09Var2, ll5VarM, 0.0f, b33Var, 56);
                                b33Var.q(false);
                                e86Var2 = e86Var5;
                            } else {
                                b33Var.b0(-455285962);
                                e86Var2 = e86Var5;
                                de0.a(bi1.h(rr5.B(l68.m(il5Var2, 208.0f), hk7.b(24.0f)), k76Var2.c, oz.z), b33Var, 0);
                                b33Var.q(false);
                            }
                            String strK = wl1.k(18.0f, R.string.temu_title, b33Var, b33Var, il5Var2);
                            rb2 rb2Var = i89.b;
                            z69.b(strK, null, k76Var2.e, 0L, null, 0L, new k39(3), 0L, 0, false, 1, 0, ((dh9) b33Var.k(rb2Var)).n, b33Var, 0, 24576, 113658);
                            String str13 = str10;
                            if (str13.length() > 0) {
                                fo0.C(4.0f, -1228624753, b33Var, b33Var, il5Var2);
                                e86Var3 = e86Var6;
                                z69.b(str13, null, k76Var2.f, 0L, null, 0L, new k39(3), 0L, 2, false, 2, 0, ((dh9) b33Var.k(rb2Var)).c, b33Var, 0, 24960, 109562);
                                b33Var = b33Var;
                                b33Var.q(false);
                            } else {
                                e86Var3 = e86Var6;
                                b33Var.b0(-1228393152);
                                b33Var.q(false);
                            }
                            p09 p09Var2 = (p09) v19Var3.c.getValue();
                            if (p09Var2 != null) {
                                List listA = p09Var2.a.a();
                                arrayList2 = new ArrayList();
                                Iterator it = listA.iterator();
                                while (it.hasNext()) {
                                    Object next = it.next();
                                    Iterator it2 = it;
                                    String str14 = str13;
                                    if (p09Var2.b.get(((h19) next).a) == null) {
                                        arrayList2.add(next);
                                    }
                                    it = it2;
                                    str13 = str14;
                                }
                            } else {
                                arrayList2 = null;
                            }
                            String str15 = str13;
                            List list5 = arrayList2;
                            if (arrayList2 == null) {
                                list5 = ge2.X;
                            }
                            boolean z11 = z4;
                            e86 e86Var7 = e86Var3;
                            o29 o29Var3 = o29Var;
                            Object obj17 = kf1.a;
                            if (!z11 || ((Boolean) e86Var7.getValue()).booleanValue()) {
                                p09Var = p09Var2;
                                z7 = z11;
                                e86Var4 = e86Var7;
                                v19Var2 = v19Var3;
                                b33Var.b0(-1228149058);
                                b33Var.q(false);
                            } else {
                                p09Var = p09Var2;
                                if ((o29Var3 != null ? o29Var3.b : null) != null) {
                                    fo0.C(12.0f, -1228085384, b33Var, b33Var, il5Var2);
                                    Integer num = o29Var3.b;
                                    num.getClass();
                                    z7 = z11;
                                    z69.b(un9.j(R.string.temu_match, new Object[]{num}, b33Var), null, k76Var2.e, 0L, null, 0L, new k39(3), 0L, 0, false, 1, 0, ((dh9) b33Var.k(i89.b)).m, b33Var, 0, 24576, 113658);
                                    b33Var.q(false);
                                    e86Var4 = e86Var7;
                                    v19Var2 = v19Var3;
                                } else {
                                    z7 = z11;
                                    if (list5.isEmpty()) {
                                        e86Var4 = e86Var7;
                                        v19Var2 = v19Var3;
                                        b33Var.b0(-1227488448);
                                        b33Var.q(false);
                                    } else {
                                        fo0.C(10.0f, -1227770827, b33Var, b33Var, il5Var2);
                                        String strI = un9.i(R.string.temu_names_two, b33Var);
                                        String strI2 = un9.i(R.string.temu_names_more, b33Var);
                                        e86Var4 = e86Var7;
                                        v19Var2 = v19Var3;
                                        ArrayList arrayList3 = new ArrayList(j81.r0(list5, 10));
                                        Iterator it3 = list5.iterator();
                                        while (it3.hasNext()) {
                                            String str16 = ((h19) it3.next()).b;
                                            if (rp8.e0(str16)) {
                                                str16 = "?";
                                            }
                                            arrayList3.add(str16);
                                        }
                                        boolean zG = b33Var.g(strI);
                                        Object objP = b33Var.P();
                                        if (zG || objP == obj17) {
                                            objP = new s01(strI, (byte) 24);
                                            b33Var.k0(objP);
                                        }
                                        v13 v13Var = (v13) objP;
                                        boolean zG2 = b33Var.g(strI2);
                                        Object objP2 = b33Var.P();
                                        if (zG2 || objP2 == obj17) {
                                            objP2 = new gc1(strI2, (byte) 8);
                                            b33Var.k0(objP2);
                                        }
                                        x13 x13Var = (x13) objP2;
                                        v13Var.getClass();
                                        x13Var.getClass();
                                        int size2 = arrayList3.size();
                                        z69.b(un9.j(R.string.temu_waiting_data, new Object[]{size2 != 0 ? size2 != 1 ? size2 != 2 ? (String) x13Var.d(arrayList3.get(0), arrayList3.get(1), Integer.valueOf(arrayList3.size() - 2)) : (String) v13Var.l(arrayList3.get(0), arrayList3.get(1)) : (String) arrayList3.get(0) : ""}, b33Var), null, k76Var2.f, 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, ((dh9) b33Var.k(i89.b)).e, b33Var, 0, 0, 130042);
                                        b33Var.q(false);
                                    }
                                }
                            }
                            if (o29Var3 == null) {
                                qz8Var = null;
                                List list6 = list4;
                                wp7 wp7Var3 = wp7Var;
                                String str17 = str11;
                                if (qz8Var == null) {
                                    o29Var2 = o29Var3;
                                    fo0.C(8.0f, -1227339555, b33Var, b33Var, il5Var2);
                                    f = 8.0f;
                                    String strJ = un9.j(R.string.temu_bridge, new Object[]{qz8Var.b}, b33Var);
                                    b89 b89Var = ((dh9) b33Var.k(i89.b)).e;
                                    ne1Var = ne1Var2;
                                    long j = k76Var2.f;
                                    ll5 ll5VarB2 = rr5.B(il5Var2, hk7.b(8.0f));
                                    boolean zI = b33Var.i(list6) | b33Var.i(qz8Var) | b33Var.i(wp7Var3) | b33Var.g(str17);
                                    Object objP3 = b33Var.P();
                                    if (zI || objP3 == obj17) {
                                        ii6Var = new ii6(list6, (Object) qz8Var, (Object) wp7Var3, (Object) str17, (byte) 14);
                                        wp7Var2 = wp7Var3;
                                        str12 = str17;
                                        b33Var.k0(ii6Var);
                                    } else {
                                        ii6Var = objP3;
                                        str12 = str17;
                                        wp7Var2 = wp7Var3;
                                    }
                                    z69.b(strJ, rr5.g0(eh9.Z(ll5VarB2, false, null, null, (f13) ii6Var, 15), 6.0f, 2.0f), j, 0L, null, 0L, new k39(3), 0L, 2, false, 2, 0, b89Var, b33Var, 0, 24960, 109560);
                                    b33Var.q(false);
                                } else {
                                    ne1Var = ne1Var2;
                                    f = 8.0f;
                                    wp7Var2 = wp7Var3;
                                    o29Var2 = o29Var3;
                                    str12 = str17;
                                    b33Var.b0(-1226629376);
                                    b33Var.q(false);
                                }
                                if (((gb8) e86Var2.getValue()) != gb8.X || ((gb8) e86Var2.getValue()) == gb8.Y) {
                                    b33Var.b0(-1226505469);
                                    if (p09Var == null) {
                                        fo0.C(f, -1226460147, b33Var, b33Var, il5Var2);
                                        z69.b(un9.i(R.string.temu_offline_note, b33Var), null, k76Var2.g, 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, ((dh9) b33Var.k(i89.b)).e, b33Var, 0, 0, 130042);
                                        z8 = false;
                                        b33Var.q(false);
                                    } else {
                                        z8 = false;
                                        b33Var.b0(-1226226624);
                                        b33Var.q(false);
                                    }
                                    b33Var.q(z8);
                                } else {
                                    b33Var.b0(-1226200832);
                                    b33Var.q(false);
                                }
                                d6.j(b33Var, l68.h(il5Var2, 20.0f));
                                if (((Boolean) e86Var4.getValue()).booleanValue()) {
                                    b33Var.b0(-1225980887);
                                    ll5 ll5VarF = l68.f(il5Var2, 1.0f);
                                    el7 el7VarA = cl7.a(new ys(12.0f, true, new qi0((byte) 6)), t.t0, b33Var, 54);
                                    int iHashCode2 = Long.hashCode(b33Var.U);
                                    sb6 sb6VarM2 = b33Var.m();
                                    ll5 ll5VarB3 = bi1.B(b33Var, ll5VarF);
                                    ff1.l.getClass();
                                    b33Var.e0();
                                    if (b33Var.T) {
                                        b33Var.l(do3Var);
                                    } else {
                                        b33Var.n0();
                                    }
                                    nl8.B(b33Var, ne1Var5, el7VarA);
                                    nl8.B(b33Var, ne1Var4, sb6VarM2);
                                    fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
                                    ne1 ne1Var6 = ne1Var;
                                    nl8.B(b33Var, ne1Var6, ll5VarB3);
                                    boolean z12 = z5;
                                    boolean z13 = z12 && wp7Var2.b.e();
                                    String strI3 = un9.i(z13 ? R.string.library_pause : R.string.library_play, b33Var);
                                    if (1.0f <= 0.0d) {
                                        eq3.a("invalid weight; must be greater than zero");
                                    }
                                    e84 e84Var = new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                                    hl3 hl3VarK = z13 ? l80.K(tq1.h, "pause") : l80.U();
                                    boolean zH = b33Var.h(z12) | b33Var.i(wp7Var2) | b33Var.i(list6) | b33Var.g(str12);
                                    Object objP4 = b33Var.P();
                                    if (zH || objP4 == obj17) {
                                        objP4 = new p19(z12, wp7Var2, list6, str12);
                                        b33Var.k0(objP4);
                                    }
                                    boolean z14 = z6;
                                    n62.h(strI3, e84Var, hl3VarK, z14, 48.0f, (f13) objP4, b33Var, 24576, 0);
                                    String strI4 = un9.i(R.string.library_shuffle, b33Var);
                                    if (1.0f <= 0.0d) {
                                        eq3.a("invalid weight; must be greater than zero");
                                    }
                                    ll5 ll5VarK0 = mj7.k0(new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), z14 ? 1.0f : 0.4f);
                                    hl3 hl3VarX = l80.X();
                                    boolean zH2 = b33Var.h(z14) | b33Var.i(list6) | b33Var.i(wp7Var2) | b33Var.g(str12);
                                    Object objP5 = b33Var.P();
                                    if (zH2 || objP5 == obj17) {
                                        objP5 = new p19(z14, list6, wp7Var2, str12);
                                        b33Var.k0(objP5);
                                    }
                                    n62.e(strI4, ll5VarK0, hl3VarX, 48.0f, (f13) objP5, b33Var, 24576, 8);
                                    b85 b85VarC = de0.c(t.j0, false);
                                    int iHashCode3 = Long.hashCode(b33Var.U);
                                    sb6 sb6VarM3 = b33Var.m();
                                    ll5 ll5VarB4 = bi1.B(b33Var, il5Var2);
                                    b33Var.e0();
                                    if (b33Var.T) {
                                        b33Var.l(do3Var);
                                    } else {
                                        b33Var.n0();
                                    }
                                    nl8.B(b33Var, ne1Var5, b85VarC);
                                    nl8.B(b33Var, ne1Var4, sb6VarM3);
                                    fo0.t(iHashCode3, b33Var, ne1Var3, b33Var);
                                    nl8.B(b33Var, ne1Var6, ll5VarB4);
                                    hl3 hl3VarK2 = l80.K(null, "more_horiz");
                                    String strI5 = un9.i(R.string.library_more, b33Var);
                                    Object objP6 = b33Var.P();
                                    zq5 zq5Var5 = zq5Var;
                                    if (objP6 == obj17) {
                                        objP6 = new xm8(zq5Var5, (byte) 11);
                                        b33Var.k0(objP6);
                                    }
                                    b33 b33Var2 = b33Var;
                                    gf8.j(hl3VarK2, strI5, null, 0.0f, 0.0f, false, (f13) objP6, b33Var2, 12582912, 124);
                                    boolean zBooleanValue = ((Boolean) zq5Var5.getValue()).booleanValue();
                                    Object objP7 = b33Var2.P();
                                    if (objP7 == obj17) {
                                        objP7 = new xm8(zq5Var5, (byte) 12);
                                        b33Var2.k0(objP7);
                                    }
                                    String str18 = str12;
                                    il5Var = il5Var2;
                                    z9 = true;
                                    qv3.e(zBooleanValue, (f13) objP7, 0.0f, rw.Y(2135435036, new ps5(s09Var2, bqVar, str18, list6, context, z14, str15, o29Var2, z7, v19Var2, zq5Var5, zq5Var2, zq5Var3, zq5Var4), b33Var2), b33Var2, 3120);
                                    b33Var = b33Var2;
                                    u06.w(b33Var, true, true, false);
                                } else {
                                    il5Var = il5Var2;
                                    z9 = true;
                                    b33Var.b0(-1222145536);
                                    b33Var.q(false);
                                }
                                u06.x(il5Var, 12.0f, b33Var, z9);
                            } else {
                                o29 o29Var4 = (z7 && o29Var3.d) ? o29Var3 : null;
                                if (o29Var4 != null) {
                                    qz8Var = o29Var4.c;
                                }
                                List list62 = list4;
                                wp7 wp7Var32 = wp7Var;
                                String str172 = str11;
                                if (qz8Var == null) {
                                }
                                if (((gb8) e86Var2.getValue()) != gb8.X) {
                                    b33Var.b0(-1226505469);
                                    if (p09Var == null) {
                                    }
                                    b33Var.q(z8);
                                    d6.j(b33Var, l68.h(il5Var2, 20.0f));
                                    if (((Boolean) e86Var4.getValue()).booleanValue()) {
                                    }
                                    u06.x(il5Var, 12.0f, b33Var, z9);
                                }
                            }
                        } else {
                            b33Var.V();
                        }
                        return dj9.a;
                    }
                }), 2);
                if (((Boolean) v19Var.g.getValue()).booleanValue()) {
                    lb4.b0(lb4Var2, "gone", yd5.o, 2);
                } else if (s09Var == null && ((Boolean) v19Var.e.getValue()).booleanValue()) {
                    lb4.b0(lb4Var2, "loading", yd5.p, 2);
                } else if (s09Var == null) {
                    lb4.b0(lb4Var2, "problem", new ce1(-172199060, true, new yf0(v19Var, (byte) 27)), 2);
                } else if (!z4) {
                    lb4.b0(lb4Var2, "waiting", new ce1(486183819, true, new ds7(k76Var, zq5Var2, (byte) 8)), 2);
                } else if (o29Var == null && ((p09) v19Var.c.getValue()) == null) {
                    lb4.b0(lb4Var2, "loading", yd5.q, 2);
                } else if (o29Var == null || !o29Var.d) {
                    lb4.b0(lb4Var2, "few", yd5.r, 2);
                } else {
                    mh8 mh8Var = new mh8((byte) 4);
                    List list5 = this.Z;
                    lb4Var2.c0(list5.size(), new ls7(mh8Var, list5, (byte) 27), new vv4(list5, (byte) 29), new ce1(2039820996, true, new se3(list5, list4, this.n0, wp7Var, str11, map)));
                }
                return dj9Var2;
        }
    }

    public /* synthetic */ zu(v19 v19Var, s09 s09Var, boolean z, o29 o29Var, List list, k76 k76Var, String str, List list2, wp7 wp7Var, String str2, boolean z2, boolean z3, zq5 zq5Var, bq bqVar, Context context, zq5 zq5Var2, zq5 zq5Var3, zq5 zq5Var4, String str3, Map map) {
        this.o0 = v19Var;
        this.p0 = s09Var;
        this.Y = z;
        this.q0 = o29Var;
        this.Z = list;
        this.r0 = k76Var;
        this.h0 = str;
        this.i0 = list2;
        this.s0 = wp7Var;
        this.j0 = str2;
        this.k0 = z2;
        this.l0 = z3;
        this.t0 = zq5Var;
        this.u0 = bqVar;
        this.m0 = context;
        this.v0 = zq5Var2;
        this.w0 = zq5Var3;
        this.x0 = zq5Var4;
        this.n0 = str3;
        this.y0 = map;
    }
}
