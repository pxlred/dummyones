package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tb7 implements y13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ List Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;

    public tb7(List list, fx0 fx0Var, mx0 mx0Var, xk7 xk7Var, v13 v13Var) {
        this.X = (byte) 2;
        this.Y = list;
        this.Z = fx0Var;
        this.i0 = mx0Var;
        this.j0 = xk7Var;
        this.h0 = v13Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:168:0x059f  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x05cc  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x05d5  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x05d9  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x05f0  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x06a7  */
    @Override // defpackage.y13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        u20 u20Var;
        boolean z;
        int i3;
        int i4;
        boolean z2;
        int i5;
        int i6;
        yp4 yp4Var;
        String strH;
        Object obj5;
        boolean zI;
        Object objP;
        pr4 pr4Var;
        boolean z3;
        boolean z4;
        zq5 zq5Var;
        int i7;
        int i8;
        byte b = this.X;
        f13 f13Var = p74.W0;
        il5 il5Var = il5.b;
        Object obj6 = kf1.a;
        dj9 dj9Var = dj9.a;
        List list = this.Y;
        Object obj7 = this.j0;
        Object obj8 = this.h0;
        Object obj9 = this.i0;
        Object obj10 = this.Z;
        boolean z5 = true;
        switch (b) {
            case 0:
                o94 o94Var = (o94) obj;
                int iIntValue = ((Number) obj2).intValue();
                lf1 lf1Var = (lf1) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                Object obj11 = (v13) obj8;
                Object obj12 = (im1) obj10;
                if ((iIntValue2 & 6) == 0) {
                    i = iIntValue2 | (((b33) lf1Var).g(o94Var) ? 4 : 2);
                } else {
                    i = iIntValue2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i |= ((b33) lf1Var).e(iIntValue) ? 32 : 16;
                }
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(i & 1, (i & 147) != 146)) {
                    b33Var.V();
                    break;
                } else {
                    za7 za7Var = (za7) list.get(iIntValue);
                    b33Var.b0(992840702);
                    ll5 ll5VarF = l68.f(il5Var, 1.0f);
                    boolean zI2 = b33Var.i(obj12) | b33Var.i(obj11) | b33Var.i(za7Var);
                    Object objP2 = b33Var.P();
                    if (zI2 || objP2 == obj6) {
                        objP2 = new em2(obj12, obj11, za7Var, (byte) 2);
                        b33Var.k0(objP2);
                    }
                    ll5 ll5VarI0 = rr5.i0(eh9.Z(ll5VarF, false, null, null, (f13) objP2, 15), 16.0f, 8.0f, 4.0f, 8.0f);
                    el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
                    int iHashCode = Long.hashCode(b33Var.U);
                    sb6 sb6VarM = b33Var.m();
                    ll5 ll5VarB = bi1.B(b33Var, ll5VarI0);
                    ff1.l.getClass();
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(f13Var);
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
                    ll5 ll5VarB2 = rr5.B(l68.m(il5Var, 60.0f), hk7.b(10.0f));
                    xz6 xz6Var = i89.a;
                    ll5 ll5VarH = bi1.h(ll5VarB2, ((k76) b33Var.k(xz6Var)).c, oz.z);
                    b85 b85VarC = de0.c(t.n0, false);
                    int iHashCode2 = Long.hashCode(b33Var.U);
                    sb6 sb6VarM2 = b33Var.m();
                    ll5 ll5VarB3 = bi1.B(b33Var, ll5VarH);
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(f13Var);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, ne1Var, b85VarC);
                    nl8.B(b33Var, ne1Var2, sb6VarM2);
                    fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
                    nl8.B(b33Var, ne1Var4, ll5VarB3);
                    fi3.a(gb7.d, null, l68.m(il5Var, 24.0f), ((k76) b33Var.k(xz6Var)).g, b33Var, 432, 0);
                    String str = za7Var.g;
                    if (str == null) {
                        str = za7Var.h;
                    }
                    k02.a(str, l68.c, kj1.a, b33Var, 1573296);
                    b33Var.q(true);
                    d6.j(b33Var, l68.o(il5Var, 14.0f));
                    e84 e84Var = new e84(1.0f, true);
                    ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
                    int iHashCode3 = Long.hashCode(b33Var.U);
                    sb6 sb6VarM3 = b33Var.m();
                    ll5 ll5VarB4 = bi1.B(b33Var, e84Var);
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(f13Var);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, ne1Var, ka1VarA);
                    nl8.B(b33Var, ne1Var2, sb6VarM3);
                    fo0.t(iHashCode3, b33Var, ne1Var3, b33Var);
                    nl8.B(b33Var, ne1Var4, ll5VarB4);
                    String str2 = za7Var.c;
                    xz6 xz6Var2 = i89.b;
                    z69.b(str2, null, ((k76) b33Var.k(xz6Var)).e, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var.k(xz6Var2)).c, b33Var, 0, 24960, 110586);
                    z69.b(za7Var.d, null, ((k76) b33Var.k(xz6Var)).f, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var.k(xz6Var2)).e, b33Var, 0, 24960, 110586);
                    String str3 = ((DateFormat) obj9).format(new Date(za7Var.b));
                    str3.getClass();
                    z69.b(str3, null, ((k76) b33Var.k(xz6Var)).g, 0L, null, 0L, null, 0L, 0, false, 1, 0, ((dh9) b33Var.k(xz6Var2)).e, b33Var, 0, 24576, 114682);
                    b33Var.q(true);
                    boolean zI3 = b33Var.i(za7Var);
                    Object objP3 = b33Var.P();
                    if (zI3 || objP3 == obj6) {
                        objP3 = new w8(za7Var, (zq5) obj7, (byte) 14);
                        b33Var.k0(objP3);
                    }
                    ah.f((f13) objP3, null, false, null, null, null, y06.j, b33Var, 1572864, 62);
                    b33Var.q(true);
                    b33Var.q(false);
                    break;
                }
            case 1:
                a30 a30Var = (a30) obj9;
                Context context = (Context) obj8;
                o94 o94Var2 = (o94) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                lf1 lf1Var2 = (lf1) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                if ((iIntValue4 & 6) == 0) {
                    i2 = iIntValue4 | (((b33) lf1Var2).g(o94Var2) ? 4 : 2);
                } else {
                    i2 = iIntValue4;
                }
                if ((iIntValue4 & 48) == 0) {
                    i2 |= ((b33) lf1Var2).e(iIntValue3) ? 32 : 16;
                }
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(i2 & 1, (i2 & 147) != 146)) {
                    b33Var2.V();
                    break;
                } else {
                    u20 u20Var2 = (u20) list.get(iIntValue3);
                    b33Var2.b0(1183286708);
                    ll5 ll5VarF2 = l68.f(il5Var, 1.0f);
                    boolean zI4 = b33Var2.i(u20Var2) | b33Var2.i((im1) obj10) | b33Var2.i(context) | b33Var2.i(a30Var);
                    Object objP4 = b33Var2.P();
                    if (zI4 || objP4 == obj6) {
                        u20Var = u20Var2;
                        objP4 = new hi2(u20Var, (im1) obj10, a30Var, (i88) obj7, context, (byte) 0);
                        b33Var2.k0(objP4);
                    } else {
                        u20Var = u20Var2;
                    }
                    ll5 ll5VarG0 = rr5.g0(eh9.Z(ll5VarF2, false, null, null, (f13) objP4, 15), 20.0f, 11.0f);
                    el7 el7VarA2 = cl7.a(rw.c, t.t0, b33Var2, 48);
                    int iHashCode4 = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM4 = b33Var2.m();
                    ll5 ll5VarB5 = bi1.B(b33Var2, ll5VarG0);
                    ff1.l.getClass();
                    b33Var2.e0();
                    if (b33Var2.T) {
                        b33Var2.l(f13Var);
                    } else {
                        b33Var2.n0();
                    }
                    ne1 ne1Var5 = t.O0;
                    nl8.B(b33Var2, ne1Var5, el7VarA2);
                    ne1 ne1Var6 = t.N0;
                    nl8.B(b33Var2, ne1Var6, sb6VarM4);
                    Integer numValueOf2 = Integer.valueOf(iHashCode4);
                    ne1 ne1Var7 = t.P0;
                    nl8.B(b33Var2, ne1Var7, numValueOf2);
                    nl8.y(b33Var2);
                    ne1 ne1Var8 = t.M0;
                    nl8.B(b33Var2, ne1Var8, ll5VarB5);
                    hl3 hl3Var = bh2.c;
                    rb2 rb2Var = i89.a;
                    fi3.a(hl3Var, null, l68.m(il5Var, 20.0f), ((k76) b33Var2.k(rb2Var)).f, b33Var2, 432, 0);
                    d6.j(b33Var2, l68.o(il5Var, 14.0f));
                    e84 e84Var2 = new e84(1.0f, true);
                    ka1 ka1VarA2 = ia1.a(rw.e, t.v0, b33Var2, 0);
                    int iHashCode5 = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM5 = b33Var2.m();
                    ll5 ll5VarB6 = bi1.B(b33Var2, e84Var2);
                    b33Var2.e0();
                    if (b33Var2.T) {
                        b33Var2.l(f13Var);
                    } else {
                        b33Var2.n0();
                    }
                    nl8.B(b33Var2, ne1Var5, ka1VarA2);
                    nl8.B(b33Var2, ne1Var6, sb6VarM5);
                    fo0.t(iHashCode5, b33Var2, ne1Var7, b33Var2);
                    nl8.B(b33Var2, ne1Var8, ll5VarB6);
                    String str4 = u20Var.a;
                    List list2 = u20Var.b;
                    z69.b(str4, null, ((k76) b33Var2.k(rb2Var)).e, 0L, null, 0L, null, 0L, 2, false, 2, 0, ((dh9) b33Var2.k(i89.b)).c, b33Var2, 0, 24960, 110586);
                    String strH2 = un9.h(R.plurals.sound_eq_autoeq_measurements, list2.size(), new Object[]{Integer.valueOf(list2.size())}, b33Var2);
                    ArrayList arrayList = new ArrayList(j81.r0(list2, 10));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((s20) it.next()).b);
                    }
                    if (i81.s1(i81.w1(arrayList)).size() > 1) {
                        b33Var2.b0(531946058);
                        strH2 = strH2 + ", " + un9.i(R.string.sound_eq_autoeq_variants, b33Var2);
                        z = false;
                    } else {
                        z = false;
                        b33Var2.b0(531948239);
                    }
                    b33Var2.q(z);
                    z69.b(strH2, null, ((k76) b33Var2.k(i89.a)).f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var2.k(i89.b)).e, b33Var2, 0, 0, 131066);
                    u06.w(b33Var2, true, true, false);
                    break;
                }
            case 2:
                o94 o94Var3 = (o94) obj;
                int iIntValue5 = ((Number) obj2).intValue();
                lf1 lf1Var3 = (lf1) obj3;
                int iIntValue6 = ((Number) obj4).intValue();
                if ((iIntValue6 & 6) == 0) {
                    i3 = iIntValue6 | (((b33) lf1Var3).g(o94Var3) ? 4 : 2);
                } else {
                    i3 = iIntValue6;
                }
                if ((iIntValue6 & 48) == 0) {
                    i3 |= ((b33) lf1Var3).e(iIntValue5) ? 32 : 16;
                }
                b33 b33Var3 = (b33) lf1Var3;
                if (!b33Var3.S(i3 & 1, (i3 & 147) != 146)) {
                    b33Var3.V();
                    break;
                } else {
                    ix0 ix0Var = (ix0) list.get(iIntValue5);
                    b33Var3.b0(-734996754);
                    ym4.n(ix0Var, (fx0) obj10, (mx0) obj9, (xk7) obj7, (v13) obj8, b33Var3, 28032);
                    b33Var3.q(false);
                    break;
                }
            case 3:
                o94 o94Var4 = (o94) obj;
                int iIntValue7 = ((Number) obj2).intValue();
                lf1 lf1Var4 = (lf1) obj3;
                int iIntValue8 = ((Number) obj4).intValue();
                zq5 zq5Var2 = (zq5) obj7;
                Context context2 = (Context) obj9;
                im1 im1Var = (im1) obj10;
                k76 k76Var = (k76) obj8;
                if ((iIntValue8 & 6) == 0) {
                    i4 = iIntValue8 | (((b33) lf1Var4).g(o94Var4) ? 4 : 2);
                } else {
                    i4 = iIntValue8;
                }
                if ((iIntValue8 & 48) == 0) {
                    i4 |= ((b33) lf1Var4).e(iIntValue7) ? 32 : 16;
                }
                b33 b33Var4 = (b33) lf1Var4;
                if (!b33Var4.S(i4 & 1, (i4 & 147) != 146)) {
                    b33Var4.V();
                    break;
                } else {
                    pr4 pr4Var2 = (pr4) list.get(iIntValue7);
                    b33Var4.b0(1498201104);
                    Object objP5 = b33Var4.P();
                    if (objP5 == obj6) {
                        objP5 = n62.N(Boolean.FALSE);
                        b33Var4.k0(objP5);
                    }
                    zq5 zq5Var3 = (zq5) objP5;
                    ll5 ll5VarF0 = rr5.f0(bi1.h(rr5.B(l68.f(rr5.g0(il5Var, 20.0f, 6.0f), 1.0f), hk7.b(16.0f)), k76Var.b, oz.z), 16.0f);
                    ka1 ka1VarA3 = ia1.a(rw.e, t.v0, b33Var4, 0);
                    int iHashCode6 = Long.hashCode(b33Var4.U);
                    sb6 sb6VarM6 = b33Var4.m();
                    ll5 ll5VarB7 = bi1.B(b33Var4, ll5VarF0);
                    ff1.l.getClass();
                    b33Var4.e0();
                    if (b33Var4.T) {
                        b33Var4.l(f13Var);
                    } else {
                        b33Var4.n0();
                    }
                    ne1 ne1Var9 = t.O0;
                    nl8.B(b33Var4, ne1Var9, ka1VarA3);
                    ne1 ne1Var10 = t.N0;
                    nl8.B(b33Var4, ne1Var10, sb6VarM6);
                    Integer numValueOf3 = Integer.valueOf(iHashCode6);
                    ne1 ne1Var11 = t.P0;
                    nl8.B(b33Var4, ne1Var11, numValueOf3);
                    nl8.y(b33Var4);
                    ne1 ne1Var12 = t.M0;
                    nl8.B(b33Var4, ne1Var12, ll5VarB7);
                    mb0 mb0Var = t.t0;
                    us usVar = rw.c;
                    el7 el7VarA3 = cl7.a(usVar, mb0Var, b33Var4, 48);
                    int iHashCode7 = Long.hashCode(b33Var4.U);
                    sb6 sb6VarM7 = b33Var4.m();
                    ll5 ll5VarB8 = bi1.B(b33Var4, il5Var);
                    b33Var4.e0();
                    if (b33Var4.T) {
                        b33Var4.l(f13Var);
                    } else {
                        b33Var4.n0();
                    }
                    nl8.B(b33Var4, ne1Var9, el7VarA3);
                    nl8.B(b33Var4, ne1Var10, sb6VarM7);
                    fo0.t(iHashCode7, b33Var4, ne1Var11, b33Var4);
                    nl8.B(b33Var4, ne1Var12, ll5VarB8);
                    yp4 yp4Var2 = pr4Var2.a;
                    String str5 = yp4Var2.c.b;
                    if (str5 == null) {
                        str5 = "";
                    }
                    String strConcat = "@".concat(str5);
                    rb2 rb2Var2 = i89.b;
                    b89 b89Var = ((dh9) b33Var4.k(rb2Var2)).i;
                    long j = k76Var.h;
                    if (1.0f <= 0.0d) {
                        eq3.a("invalid weight; must be greater than zero");
                    }
                    z69.b(strConcat, new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), j, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89Var, b33Var4, 0, 24960, 110584);
                    int i9 = pr4Var2.b;
                    z69.b(un9.h(R.plurals.live_report_count, i9, new Object[]{Integer.valueOf(i9)}, b33Var4), null, k76Var.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var4.k(rb2Var2)).j, b33Var4, 0, 0, 131066);
                    wl1.v(b33Var4, true, il5Var, 4.0f, b33Var4);
                    z69.b(yp4Var2.d, null, k76Var.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var4.k(rb2Var2)).d, b33Var4, 0, 0, 131066);
                    String str6 = pr4Var2.e;
                    if (str6 == null || str6.equals("global")) {
                        z2 = false;
                        i5 = -1220802369;
                        i6 = R.string.live_tab_chat;
                    } else {
                        i5 = -1220800960;
                        i6 = R.string.live_room_chat;
                        z2 = false;
                    }
                    String strH3 = um2.h(b33Var4, i5, i6, b33Var4, z2);
                    String strQ0 = i81.Q0(pr4Var2.c, ", ", null, null, null, 62);
                    if (strQ0.length() <= 0) {
                        strQ0 = null;
                    }
                    if (pr4Var2.f) {
                        yp4Var = yp4Var2;
                        strH = um2.h(b33Var4, -1220795356, R.string.live_report_hidden, b33Var4, false);
                    } else {
                        yp4Var = yp4Var2;
                        b33Var4.b0(810097028);
                        b33Var4.q(false);
                        strH = null;
                    }
                    ArrayList arrayListJ0 = rt.J0(new String[]{strH3, strQ0, strH});
                    d6.j(b33Var4, l68.h(il5Var, 4.0f));
                    z69.b(i81.Q0(arrayListJ0, " · ", null, null, null, 62), null, k76Var.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var4.k(rb2Var2)).j, b33Var4, 0, 0, 131066);
                    d6.j(b33Var4, l68.h(il5Var, 10.0f));
                    el7 el7VarA4 = cl7.a(usVar, mb0Var, b33Var4, 48);
                    int iHashCode8 = Long.hashCode(b33Var4.U);
                    sb6 sb6VarM8 = b33Var4.m();
                    ll5 ll5VarB9 = bi1.B(b33Var4, il5Var);
                    b33Var4.e0();
                    if (b33Var4.T) {
                        b33Var4.l(f13Var);
                    } else {
                        b33Var4.n0();
                    }
                    nl8.B(b33Var4, ne1Var9, el7VarA4);
                    nl8.B(b33Var4, ne1Var10, sb6VarM8);
                    fo0.t(iHashCode8, b33Var4, ne1Var11, b33Var4);
                    nl8.B(b33Var4, ne1Var12, ll5VarB9);
                    String strI = un9.i(R.string.live_msg_delete, b33Var4);
                    boolean zI5 = b33Var4.i(im1Var) | b33Var4.i(context2) | b33Var4.i(pr4Var2);
                    Object objP6 = b33Var4.P();
                    if (!zI5) {
                        obj5 = obj6;
                        if (objP6 == obj5) {
                        }
                        n62.e(strI, null, null, 36.0f, (f13) objP6, b33Var4, 24576, 14);
                        String strN = fo0.n(8.0f, R.string.live_report_clear, b33Var4, b33Var4, il5Var);
                        zI = b33Var4.i(im1Var) | b33Var4.i(context2) | b33Var4.i(pr4Var2);
                        objP = b33Var4.P();
                        if (!zI || objP == obj5) {
                            pr4Var = pr4Var2;
                            objP = new un4(pr4Var, im1Var, context2, zq5Var2, (byte) 1);
                            b33Var4.k0(objP);
                        } else {
                            pr4Var = pr4Var2;
                        }
                        n62.e(strN, null, null, 36.0f, (f13) objP, b33Var4, 24576, 14);
                        if (1.0f <= 0.0d) {
                            eq3.a("invalid weight; must be greater than zero");
                        }
                        d6.j(b33Var4, new e84(1.0f <= Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
                        if (tt3.o0(yp4Var.c.d, "admin")) {
                            b33Var4.b0(-534008657);
                            b85 b85VarC2 = de0.c(t.j0, false);
                            int iHashCode9 = Long.hashCode(b33Var4.U);
                            sb6 sb6VarM9 = b33Var4.m();
                            ll5 ll5VarB10 = bi1.B(b33Var4, il5Var);
                            b33Var4.e0();
                            if (b33Var4.T) {
                                b33Var4.l(f13Var);
                            } else {
                                b33Var4.n0();
                            }
                            nl8.B(b33Var4, ne1Var9, b85VarC2);
                            nl8.B(b33Var4, ne1Var10, sb6VarM9);
                            fo0.t(iHashCode9, b33Var4, ne1Var11, b33Var4);
                            nl8.B(b33Var4, ne1Var12, ll5VarB10);
                            e86 e86Var = di3.a;
                            hl3 hl3VarF = wl1.f(null, "more_horiz");
                            String strI2 = un9.i(R.string.library_more, b33Var4);
                            long j2 = k76Var.e;
                            Object objP7 = b33Var4.P();
                            if (objP7 == obj5) {
                                zq5Var = zq5Var3;
                                objP7 = new vn4(zq5Var, (byte) 0);
                                b33Var4.k0(objP7);
                            } else {
                                zq5Var = zq5Var3;
                            }
                            gf8.c(24576, 4, j2, b33Var4, (f13) objP7, hl3VarF, strI2, false);
                            boolean zBooleanValue = ((Boolean) zq5Var.getValue()).booleanValue();
                            Object objP8 = b33Var4.P();
                            if (objP8 == obj5) {
                                objP8 = new vn4(zq5Var, (byte) 1);
                                b33Var4.k0(objP8);
                            }
                            qv3.e(zBooleanValue, (f13) objP8, 0.0f, rw.Y(-1069345776, new yn4(pr4Var, (im1) obj10, (Context) obj9, zq5Var, zq5Var2), b33Var4), b33Var4, 3120);
                            z4 = true;
                            b33Var4.q(true);
                            z3 = false;
                            b33Var4.q(false);
                        } else {
                            z3 = false;
                            z4 = true;
                            b33Var4.b0(626856846);
                            b33Var4.q(false);
                        }
                        u06.w(b33Var4, z4, z4, z3);
                        break;
                    } else {
                        obj5 = obj6;
                    }
                    objP6 = new un4(pr4Var2, im1Var, context2, zq5Var2, (byte) 0);
                    b33Var4.k0(objP6);
                    n62.e(strI, null, null, 36.0f, (f13) objP6, b33Var4, 24576, 14);
                    String strN2 = fo0.n(8.0f, R.string.live_report_clear, b33Var4, b33Var4, il5Var);
                    zI = b33Var4.i(im1Var) | b33Var4.i(context2) | b33Var4.i(pr4Var2);
                    objP = b33Var4.P();
                    if (zI) {
                        pr4Var = pr4Var2;
                        objP = new un4(pr4Var, im1Var, context2, zq5Var2, (byte) 1);
                        b33Var4.k0(objP);
                    }
                    n62.e(strN2, null, null, 36.0f, (f13) objP, b33Var4, 24576, 14);
                    if (1.0f <= 0.0d) {
                    }
                    d6.j(b33Var4, new e84(1.0f <= Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
                    if (tt3.o0(yp4Var.c.d, "admin")) {
                    }
                    u06.w(b33Var4, z4, z4, z3);
                }
                break;
            case 4:
                o94 o94Var5 = (o94) obj;
                int iIntValue9 = ((Number) obj2).intValue();
                lf1 lf1Var5 = (lf1) obj3;
                int iIntValue10 = ((Number) obj4).intValue();
                h13 h13Var = (h13) obj8;
                if ((iIntValue10 & 6) == 0) {
                    i7 = iIntValue10 | (((b33) lf1Var5).g(o94Var5) ? 4 : 2);
                } else {
                    i7 = iIntValue10;
                }
                if ((iIntValue10 & 48) == 0) {
                    i7 |= ((b33) lf1Var5).e(iIntValue9) ? 32 : 16;
                }
                b33 b33Var5 = (b33) lf1Var5;
                if (!b33Var5.S(i7 & 1, (i7 & 147) != 146)) {
                    b33Var5.V();
                    break;
                } else {
                    fk6 fk6Var = (fk6) list.get(iIntValue9);
                    b33Var5.b0(884218791);
                    String str7 = fk6Var.a;
                    Integer num = (Integer) ((Map) obj10).get(str7);
                    int iIntValue11 = num != null ? num.intValue() : 0;
                    boolean zG = b33Var5.g(str7);
                    Object objP9 = b33Var5.P();
                    if (zG || objP9 == obj6) {
                        objP9 = ((bq) obj9).a().w().c(str7);
                        b33Var5.k0(objP9);
                    }
                    zq5 zq5VarM = m52.m((js2) objP9, ge2.X, b33Var5, 48, 6);
                    String str8 = fk6Var.b;
                    String strH4 = un9.h(R.plurals.library_n_songs, iIntValue11, new Object[]{Integer.valueOf(iIntValue11)}, b33Var5);
                    byte b2 = 0;
                    ce1 ce1VarY = rw.Y(-841411943, new qq4(fk6Var, zq5VarM, b2), b33Var5);
                    ce1 ce1VarY2 = rw.Y(-1133310398, new rq4((k76) obj7, b2), b33Var5);
                    boolean zG2 = b33Var5.g(h13Var) | b33Var5.i(fk6Var);
                    Object objP10 = b33Var5.P();
                    if (zG2 || objP10 == obj6) {
                        objP10 = new w8(h13Var, fk6Var, (byte) 8);
                        b33Var5.k0(objP10);
                    }
                    gf8.H(str8, strH4, null, null, false, null, null, null, null, ce1VarY, ce1VarY2, null, (f13) objP10, b33Var5, 805306368, 6, 2556);
                    b33Var5.q(false);
                    break;
                }
            default:
                List list3 = (List) obj7;
                o94 o94Var6 = (o94) obj;
                int iIntValue12 = ((Number) obj2).intValue();
                lf1 lf1Var6 = (lf1) obj3;
                int iIntValue13 = ((Number) obj4).intValue();
                String str9 = (String) obj8;
                if ((iIntValue13 & 6) == 0) {
                    i8 = iIntValue13 | (((b33) lf1Var6).g(o94Var6) ? 4 : 2);
                } else {
                    i8 = iIntValue13;
                }
                if ((iIntValue13 & 48) == 0) {
                    i8 |= ((b33) lf1Var6).e(iIntValue12) ? 32 : 16;
                }
                b33 b33Var6 = (b33) lf1Var6;
                if (!b33Var6.S(i8 & 1, (i8 & 147) != 146)) {
                    b33Var6.V();
                    break;
                } else {
                    oc9 oc9Var = (oc9) list.get(iIntValue12);
                    b33Var6.b0(877018042);
                    ny3 ny3Var = (ny3) obj10;
                    boolean zI6 = b33Var6.i(oc9Var) | b33Var6.g(str9) | b33Var6.i((b66) obj9) | b33Var6.i(list3);
                    if ((((i8 & 112) ^ 48) <= 32 || !b33Var6.e(iIntValue12)) && (i8 & 48) != 32) {
                        z5 = false;
                    }
                    boolean z6 = zI6 | z5;
                    Object objP11 = b33Var6.P();
                    if (z6 || objP11 == obj6) {
                        objP11 = new cn6(oc9Var, (String) obj8, (b66) obj9, list3, iIntValue12, (byte) 0);
                        b33Var6.k0(objP11);
                    }
                    f13 f13Var2 = (f13) objP11;
                    boolean zI7 = b33Var6.i(oc9Var);
                    Object objP12 = b33Var6.P();
                    if (zI7 || objP12 == obj6) {
                        objP12 = new ow(oc9Var, (byte) 2);
                        b33Var6.k0(objP12);
                    }
                    f13 f13Var3 = (f13) objP12;
                    boolean zO0 = tt3.o0(oc9Var.a, str9);
                    ad adVar = oc9Var.d;
                    String str10 = adVar != null ? adVar.a : null;
                    String str11 = oc9Var.l;
                    String strL = nc1.l(oc9Var.e);
                    if (strL.length() <= 0) {
                        strL = null;
                    }
                    String strQ02 = i81.Q0(rt.J0(new String[]{str11, strL}), " • ", null, null, null, 62);
                    a66.l(oc9Var, ny3Var, f13Var2, f13Var3, null, zO0, false, false, false, null, false, i81.Q0(rt.J0(new String[]{str10, strQ02.length() > 0 ? strQ02 : null}), " • ", null, null, null, 62), false, false, null, b33Var6, 0, 0, 63440);
                    b33Var6.q(false);
                    break;
                }
                break;
        }
        return dj9Var;
    }

    public tb7(List list, k76 k76Var, im1 im1Var, Context context, zq5 zq5Var) {
        this.X = (byte) 3;
        this.Y = list;
        this.h0 = k76Var;
        this.Z = im1Var;
        this.i0 = context;
        this.j0 = zq5Var;
    }

    public /* synthetic */ tb7(List list, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.X = b;
        this.Y = list;
        this.Z = obj;
        this.h0 = obj2;
        this.i0 = obj3;
        this.j0 = obj4;
    }
}
