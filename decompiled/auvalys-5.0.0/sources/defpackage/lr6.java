package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lr6 implements y13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ List Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;

    public lr6(dg2 dg2Var, List list, zq5 zq5Var) {
        this.X = (byte) 1;
        this.Z = dg2Var;
        this.Y = list;
        this.h0 = zq5Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v9 */
    @Override // defpackage.y13
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        ?? r15;
        int i2;
        ?? r152;
        Object obj5;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z;
        f13 f13Var;
        int i9;
        boolean z2;
        boolean z3;
        Object obj6;
        int i10;
        byte b = this.X;
        byte b2 = 3;
        do3 do3Var = p74.W0;
        il5 il5Var = il5.b;
        zh0 zh0Var = kf1.a;
        dj9 dj9Var = dj9.a;
        Object obj7 = this.h0;
        List list = this.Y;
        Object obj8 = this.Z;
        byte b3 = 6;
        switch (b) {
            case 0:
                o94 o94Var = (o94) obj;
                int iIntValue = ((Number) obj2).intValue();
                lf1 lf1Var = (lf1) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                h13 h13Var = (h13) obj7;
                Set set = (Set) obj8;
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
                    tr6 tr6Var = (tr6) list.get(iIntValue);
                    b33Var.b0(-2124369035);
                    String str = tr6Var.a;
                    String str2 = tr6Var.d;
                    boolean zContains = set.contains(str);
                    boolean z4 = set.size() >= 5 && !zContains;
                    ll5 ll5VarK0 = mj7.k0(l68.f(il5Var, 1.0f), z4 ? 0.45f : 1.0f);
                    boolean z5 = !z4;
                    boolean zG = b33Var.g(h13Var) | b33Var.i(tr6Var);
                    Object objP = b33Var.P();
                    Object obj9 = objP;
                    if (zG || objP == zh0Var) {
                        w8 w8Var = new w8(h13Var, tr6Var, (byte) 11);
                        b33Var.k0(w8Var);
                        obj9 = w8Var;
                    }
                    ll5 ll5VarG0 = rr5.g0(eh9.Z(ll5VarK0, z5, null, null, (f13) obj9, 14), 20.0f, 10.0f);
                    el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
                    int iHashCode = Long.hashCode(b33Var.U);
                    sb6 sb6VarM = b33Var.m();
                    ll5 ll5VarB = bi1.B(b33Var, ll5VarG0);
                    ff1.l.getClass();
                    b33Var.e0();
                    if (b33Var.T) {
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
                    ll5 ll5VarH = bi1.h(rr5.B(l68.m(il5Var, 44.0f), hk7.b(7.0f)), -62446578215944192L, oz.z);
                    b85 b85VarC = de0.c(t.j0, false);
                    int iHashCode2 = Long.hashCode(b33Var.U);
                    sb6 sb6VarM2 = b33Var.m();
                    ll5 ll5VarB2 = bi1.B(b33Var, ll5VarH);
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(do3Var);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, ne1Var, b85VarC);
                    nl8.B(b33Var, ne1Var2, sb6VarM2);
                    fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
                    nl8.B(b33Var, ne1Var4, ll5VarB2);
                    if (str2 != null) {
                        b33Var.b0(1439762622);
                        x33 x33Var = x33.a;
                        k02.a(x33.o(144, str2), l68.c, kj1.a, b33Var, 1573296);
                        r15 = 0;
                    } else {
                        r15 = 0;
                        b33Var.b0(1439932719);
                    }
                    b33Var.q(r15);
                    b33Var.q(true);
                    d6.j(b33Var, l68.o(il5Var, 14.0f));
                    e84 e84Var = new e84(1.0f, true);
                    ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, r15);
                    int iHashCode3 = Long.hashCode(b33Var.U);
                    sb6 sb6VarM3 = b33Var.m();
                    ll5 ll5VarB3 = bi1.B(b33Var, e84Var);
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(do3Var);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, ne1Var, ka1VarA);
                    nl8.B(b33Var, ne1Var2, sb6VarM3);
                    fo0.t(iHashCode3, b33Var, ne1Var3, b33Var);
                    nl8.B(b33Var, ne1Var4, ll5VarB3);
                    String str3 = tr6Var.b;
                    rb2 rb2Var = i89.b;
                    b89 b89Var = ((dh9) b33Var.k(rb2Var)).c;
                    ax2 ax2Var = ax2.l0;
                    z69.b(str3, null, -3671307979849728L, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89.a(b89Var, 0L, hk8.h(17), ax2Var, null, null, null, 0L, null, 0, 0L, null, 0, 16777209), b33Var, 0, 24960, 110586);
                    z69.b(tr6Var.c, null, -26272052956626944L, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89.a(((dh9) b33Var.k(rb2Var)).e, 0L, hk8.h(13), ax2Var, null, null, null, 0L, null, 0, 0L, null, 0, 16777209), b33Var, 0, 24960, 110586);
                    fo0.w(b33Var, true, il5Var, 12.0f, b33Var);
                    f72.t(zContains, l68.m(il5Var, 26.0f), b33Var, 48, 0);
                    b33Var.q(true);
                    b33Var.q(false);
                    break;
                }
            case 1:
                o94 o94Var2 = (o94) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                lf1 lf1Var2 = (lf1) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                zq5 zq5Var = (zq5) obj7;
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
                    u5 u5Var = (u5) ((dg2) obj8).get(iIntValue3);
                    b33Var2.b0(1419104005);
                    String strI = un9.i(((Number) list.get(u5Var.ordinal())).intValue(), b33Var2);
                    boolean z6 = u5Var == ((u5) zq5Var.getValue());
                    boolean zE = b33Var2.e(u5Var.ordinal());
                    Object objP2 = b33Var2.P();
                    if (zE || objP2 == zh0Var) {
                        r152 = 0;
                        w8 w8Var2 = new w8(u5Var, zq5Var, false ? 1 : 0);
                        b33Var2.k0(w8Var2);
                        obj5 = w8Var2;
                    } else {
                        r152 = 0;
                        obj5 = objP2;
                    }
                    nc1.b(strI, z6, (f13) obj5, b33Var2, r152);
                    b33Var2.q(r152);
                    break;
                }
            case 2:
                o94 o94Var3 = (o94) obj;
                int iIntValue5 = ((Number) obj2).intValue();
                lf1 lf1Var3 = (lf1) obj3;
                int iIntValue6 = ((Number) obj4).intValue();
                wp7 wp7Var = (wp7) obj8;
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
                    wm6 wm6Var = (wm6) list.get(iIntValue5);
                    b33Var3.b0(-221493572);
                    String str4 = wm6Var.b;
                    String str5 = wm6Var.c;
                    String str6 = wm6Var.d;
                    boolean zI = b33Var3.i(wp7Var) | b33Var3.i(wm6Var);
                    Object objP3 = b33Var3.P();
                    Object obj10 = objP3;
                    if (zI || objP3 == zh0Var) {
                        w8 w8Var3 = new w8(wp7Var, wm6Var, (byte) 5);
                        b33Var3.k0(w8Var3);
                        obj10 = w8Var3;
                    }
                    f13 f13Var2 = (f13) obj10;
                    boolean zI2 = b33Var3.i(wm6Var);
                    Object objP4 = b33Var3.P();
                    Object obj11 = objP4;
                    if (zI2 || objP4 == zh0Var) {
                        w8 w8Var4 = new w8(wm6Var, (zq5) obj7, b3);
                        b33Var3.k0(w8Var4);
                        obj11 = w8Var4;
                    }
                    oz.x(str4, str5, str6, 8.0f, f13Var2, (f13) obj11, b33Var3, 3072, 0);
                    b33Var3.q(false);
                    break;
                }
            case 3:
                o94 o94Var4 = (o94) obj;
                int iIntValue7 = ((Number) obj2).intValue();
                lf1 lf1Var4 = (lf1) obj3;
                int iIntValue8 = ((Number) obj4).intValue();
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
                    String str7 = (String) list.get(iIntValue7);
                    b33Var4.b0(-1532714422);
                    z69.b(str7, rr5.j0(l68.f(il5Var, 1.0f), 0.0f, 0.0f, 0.0f, 10.0f, 7), ((k76) obj8).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, (b89) obj7, b33Var4, 48, 0, 131064);
                    b33Var4.q(false);
                    break;
                }
            case 4:
                o94 o94Var5 = (o94) obj;
                int iIntValue9 = ((Number) obj2).intValue();
                lf1 lf1Var5 = (lf1) obj3;
                int iIntValue10 = ((Number) obj4).intValue();
                it6 it6Var = (it6) obj7;
                if ((iIntValue10 & 6) == 0) {
                    i5 = iIntValue10 | (((b33) lf1Var5).g(o94Var5) ? 4 : 2);
                } else {
                    i5 = iIntValue10;
                }
                if ((iIntValue10 & 48) == 0) {
                    i5 |= ((b33) lf1Var5).e(iIntValue9) ? 32 : 16;
                }
                b33 b33Var5 = (b33) lf1Var5;
                if (!b33Var5.S(i5 & 1, (i5 & 147) != 146)) {
                    b33Var5.V();
                    break;
                } else {
                    xr6 xr6Var = (xr6) ((dg2) list).get(iIntValue9);
                    b33Var5.b0(1311968840);
                    String strI2 = un9.i(((Number) q65.h0(xr6Var, (Map) obj8)).intValue(), b33Var5);
                    boolean z7 = it6Var.B() == xr6Var;
                    boolean zI3 = b33Var5.i(it6Var) | b33Var5.e(xr6Var.ordinal());
                    Object objP5 = b33Var5.P();
                    if (zI3 || objP5 == zh0Var) {
                        objP5 = new w8(it6Var, xr6Var, (byte) 12);
                        b33Var5.k0(objP5);
                    }
                    f72.n(strI2, null, z7, false, null, (f13) objP5, b33Var5, 0, 26);
                    b33Var5.q(false);
                    break;
                }
            case 5:
                o94 o94Var6 = (o94) obj;
                int iIntValue11 = ((Number) obj2).intValue();
                lf1 lf1Var6 = (lf1) obj3;
                int iIntValue12 = ((Number) obj4).intValue();
                wp7 wp7Var2 = (wp7) obj7;
                ny3 ny3Var = (ny3) obj8;
                if ((iIntValue12 & 6) == 0) {
                    i6 = iIntValue12 | (((b33) lf1Var6).g(o94Var6) ? 4 : 2);
                } else {
                    i6 = iIntValue12;
                }
                if ((iIntValue12 & 48) == 0) {
                    i6 |= ((b33) lf1Var6).e(iIntValue11) ? 32 : 16;
                }
                b33 b33Var6 = (b33) lf1Var6;
                if (!b33Var6.S(i6 & 1, (i6 & 147) != 146)) {
                    b33Var6.V();
                    break;
                } else {
                    fk6 fk6Var = (fk6) list.get(iIntValue11);
                    b33Var6.b0(-49499763);
                    p34 p34Var = xk1.a;
                    fk6Var.getClass();
                    String str8 = fk6Var.e;
                    if (str8 == null) {
                        str8 = fk6Var.a;
                    }
                    String str9 = str8;
                    String str10 = fk6Var.b;
                    String str11 = fk6Var.c;
                    nj6 nj6Var = new nj6(str9, str10, str11 != null ? new fv(str11, null) : null, xk1.d(fk6Var.d), (String) null, false, (Integer) null, 112);
                    v13 v13Var = ny3Var.a;
                    boolean zI4 = b33Var6.i(wp7Var2) | b33Var6.i(fk6Var) | b33Var6.i(ny3Var) | b33Var6.i(nj6Var);
                    Object objP6 = b33Var6.P();
                    Object obj12 = objP6;
                    if (zI4 || objP6 == zh0Var) {
                        ks7 ks7Var = new ks7(wp7Var2, fk6Var, ny3Var, nj6Var);
                        b33Var6.k0(ks7Var);
                        obj12 = ks7Var;
                    }
                    nc1.d(nj6Var, new ny3(v13Var, (h13) obj12, ny3Var.c, ny3Var.d), null, false, b33Var6, 3072, 4);
                    b33Var6.q(false);
                    break;
                }
            case 6:
                o94 o94Var7 = (o94) obj;
                int iIntValue13 = ((Number) obj2).intValue();
                lf1 lf1Var7 = (lf1) obj3;
                int iIntValue14 = ((Number) obj4).intValue();
                h13 h13Var2 = (h13) obj8;
                h13 h13Var3 = (h13) obj7;
                if ((iIntValue14 & 6) == 0) {
                    i7 = iIntValue14 | (((b33) lf1Var7).g(o94Var7) ? 4 : 2);
                } else {
                    i7 = iIntValue14;
                }
                if ((iIntValue14 & 48) == 0) {
                    i7 |= ((b33) lf1Var7).e(iIntValue13) ? 32 : 16;
                }
                b33 b33Var7 = (b33) lf1Var7;
                if (!b33Var7.S(i7 & 1, (i7 & 147) != 146)) {
                    b33Var7.V();
                    break;
                } else {
                    String str12 = (String) ((ArrayList) list).get(iIntValue13);
                    b33Var7.b0(1255537617);
                    hl3 hl3Var = tq1.a;
                    e86 e86Var = di3.a;
                    hl3 hl3VarF = wl1.f(hl3Var, "search");
                    ll5 ll5VarG = k02.G(iIntValue13, (i7 & 112) | 6, b33Var7, il5Var);
                    boolean zG2 = b33Var7.g(h13Var3) | b33Var7.g(str12);
                    Object objP7 = b33Var7.P();
                    Object obj13 = objP7;
                    if (zG2 || objP7 == zh0Var) {
                        ns7 ns7Var = new ns7((byte) 2, h13Var3, str12);
                        b33Var7.k0(ns7Var);
                        obj13 = ns7Var;
                    }
                    f13 f13Var3 = (f13) obj13;
                    boolean zG3 = b33Var7.g(h13Var2) | b33Var7.g(str12);
                    Object objP8 = b33Var7.P();
                    Object obj14 = objP8;
                    if (zG3 || objP8 == zh0Var) {
                        ns7 ns7Var2 = new ns7((byte) 3, h13Var2, str12);
                        b33Var7.k0(ns7Var2);
                        obj14 = ns7Var2;
                    }
                    ps7.h(str12, hl3VarF, ll5VarG, f13Var3, (f13) obj14, null, b33Var7, 196608);
                    b33Var7.q(false);
                    break;
                }
            case 7:
                o94 o94Var8 = (o94) obj;
                int iIntValue15 = ((Number) obj2).intValue();
                lf1 lf1Var8 = (lf1) obj3;
                int iIntValue16 = ((Number) obj4).intValue();
                h13 h13Var4 = (h13) obj7;
                if ((iIntValue16 & 6) == 0) {
                    i8 = iIntValue16 | (((b33) lf1Var8).g(o94Var8) ? 4 : 2);
                } else {
                    i8 = iIntValue16;
                }
                if ((iIntValue16 & 48) == 0) {
                    i8 |= ((b33) lf1Var8).e(iIntValue15) ? 32 : 16;
                }
                b33 b33Var8 = (b33) lf1Var8;
                if (!b33Var8.S(i8 & 1, (i8 & 147) != 146)) {
                    b33Var8.V();
                    break;
                } else {
                    m38 m38Var = (m38) list.get(iIntValue15);
                    b33Var8.b0(2044030411);
                    ny3 ny3Var2 = (ny3) obj8;
                    kj4 kj4Var = m38Var.c;
                    String str13 = kj4Var != null ? kj4Var.a : null;
                    if (str13 == null) {
                        b33Var8.b0(2044068818);
                        b33Var8.q(false);
                        z = false;
                        f13Var = null;
                    } else {
                        b33Var8.b0(2044068819);
                        boolean zG4 = b33Var8.g(h13Var4) | b33Var8.i(m38Var) | b33Var8.g(str13);
                        Object objP9 = b33Var8.P();
                        Object obj15 = objP9;
                        if (zG4 || objP9 == zh0Var) {
                            em2 em2Var = new em2(h13Var4, m38Var, str13, b2);
                            b33Var8.k0(em2Var);
                            obj15 = em2Var;
                        }
                        z = false;
                        b33Var8.q(false);
                        f13Var = (f13) obj15;
                    }
                    nc1.g(m38Var, ny3Var2, f13Var, null, b33Var8, 0);
                    b33Var8.q(z);
                    break;
                }
            case 8:
                o94 o94Var9 = (o94) obj;
                int iIntValue17 = ((Number) obj2).intValue();
                lf1 lf1Var9 = (lf1) obj3;
                int iIntValue18 = ((Number) obj4).intValue();
                zq5 zq5Var2 = (zq5) obj7;
                k76 k76Var = (k76) obj8;
                if ((iIntValue18 & 6) == 0) {
                    i9 = iIntValue18 | (((b33) lf1Var9).g(o94Var9) ? 4 : 2);
                } else {
                    i9 = iIntValue18;
                }
                if ((iIntValue18 & 48) == 0) {
                    i9 |= ((b33) lf1Var9).e(iIntValue17) ? 32 : 16;
                }
                b33 b33Var9 = (b33) lf1Var9;
                if (!b33Var9.S(i9 & 1, (i9 & 147) != 146)) {
                    b33Var9.V();
                    break;
                } else {
                    t5 t5Var = (t5) list.get(iIntValue17);
                    b33Var9.b0(427231603);
                    ll5 ll5VarH2 = bi1.h(rr5.B(l68.f(il5Var, 1.0f), hk7.b(12.0f)), tt3.o0((t5) zq5Var2.getValue(), t5Var) ? k76Var.i : k76Var.b, oz.z);
                    boolean zI5 = b33Var9.i(t5Var);
                    Object objP10 = b33Var9.P();
                    Object obj16 = objP10;
                    if (zI5 || objP10 == zh0Var) {
                        b48 b48Var = new b48(t5Var, zq5Var2, (byte) 0);
                        b33Var9.k0(b48Var);
                        obj16 = b48Var;
                    }
                    ll5 ll5VarF0 = rr5.f0(eh9.Z(ll5VarH2, false, null, null, (f13) obj16, 15), 12.0f);
                    el7 el7VarA2 = cl7.a(rw.c, t.t0, b33Var9, 48);
                    int iHashCode4 = Long.hashCode(b33Var9.U);
                    sb6 sb6VarM4 = b33Var9.m();
                    ll5 ll5VarB4 = bi1.B(b33Var9, ll5VarF0);
                    ff1.l.getClass();
                    b33Var9.e0();
                    if (b33Var9.T) {
                        b33Var9.l(do3Var);
                    } else {
                        b33Var9.n0();
                    }
                    ne1 ne1Var5 = t.O0;
                    nl8.B(b33Var9, ne1Var5, el7VarA2);
                    ne1 ne1Var6 = t.N0;
                    nl8.B(b33Var9, ne1Var6, sb6VarM4);
                    Integer numValueOf2 = Integer.valueOf(iHashCode4);
                    ne1 ne1Var7 = t.P0;
                    nl8.B(b33Var9, ne1Var7, numValueOf2);
                    nl8.y(b33Var9);
                    ne1 ne1Var8 = t.M0;
                    nl8.B(b33Var9, ne1Var8, ll5VarB4);
                    nc1.a(t5Var.d, 40.0f, null, hk7.a, 120, b33Var9, 24624);
                    d6.j(b33Var9, l68.o(il5Var, 12.0f));
                    e84 e84Var2 = new e84(1.0f, true);
                    ka1 ka1VarA2 = ia1.a(rw.e, t.v0, b33Var9, 0);
                    int iHashCode5 = Long.hashCode(b33Var9.U);
                    sb6 sb6VarM5 = b33Var9.m();
                    ll5 ll5VarB5 = bi1.B(b33Var9, e84Var2);
                    b33Var9.e0();
                    if (b33Var9.T) {
                        b33Var9.l(do3Var);
                    } else {
                        b33Var9.n0();
                    }
                    nl8.B(b33Var9, ne1Var5, ka1VarA2);
                    nl8.B(b33Var9, ne1Var6, sb6VarM5);
                    fo0.t(iHashCode5, b33Var9, ne1Var7, b33Var9);
                    nl8.B(b33Var9, ne1Var8, ll5VarB5);
                    String str14 = t5Var.a;
                    rb2 rb2Var2 = i89.b;
                    z69.b(str14, null, k76Var.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var9.k(rb2Var2)).c, b33Var9, 0, 0, 131066);
                    String str15 = t5Var.b;
                    if (str15 == null) {
                        b33Var9.b0(300810227);
                        b33Var9.q(false);
                        z2 = false;
                    } else {
                        b33Var9.b0(300810228);
                        z69.b(str15, null, k76Var.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var9.k(rb2Var2)).e, b33Var9, 0, 0, 131066);
                        z2 = false;
                        b33Var9.q(false);
                    }
                    String str16 = t5Var.c;
                    if (str16 == null) {
                        b33Var9.b0(300901491);
                    } else {
                        b33Var9.b0(300901492);
                        z69.b(str16, null, k76Var.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var9.k(rb2Var2)).e, b33Var9, 0, 0, 131066);
                        z2 = false;
                    }
                    b33Var9.q(z2);
                    b33Var9.q(true);
                    boolean zO0 = tt3.o0((t5) zq5Var2.getValue(), t5Var);
                    boolean zI6 = b33Var9.i(t5Var);
                    Object objP11 = b33Var9.P();
                    if (zI6 || objP11 == zh0Var) {
                        z3 = true;
                        b48 b48Var2 = new b48(t5Var, zq5Var2, (byte) 1);
                        b33Var9.k0(b48Var2);
                        obj6 = b48Var2;
                    } else {
                        z3 = true;
                        obj6 = objP11;
                    }
                    i52.f(zO0, (f13) obj6, null, false, a52.q(k76Var.h, b33Var9), b33Var9, 0);
                    b33Var9.q(z3);
                    b33Var9.q(false);
                    break;
                }
            default:
                o94 o94Var10 = (o94) obj;
                int iIntValue19 = ((Number) obj2).intValue();
                lf1 lf1Var10 = (lf1) obj3;
                int iIntValue20 = ((Number) obj4).intValue();
                l0 l0Var = (l0) obj8;
                if ((iIntValue20 & 6) == 0) {
                    i10 = iIntValue20 | (((b33) lf1Var10).g(o94Var10) ? 4 : 2);
                } else {
                    i10 = iIntValue20;
                }
                if ((iIntValue20 & 48) == 0) {
                    i10 |= ((b33) lf1Var10).e(iIntValue19) ? 32 : 16;
                }
                b33 b33Var10 = (b33) lf1Var10;
                if (!b33Var10.S(i10 & 1, (i10 & 147) != 146)) {
                    b33Var10.V();
                    break;
                } else {
                    s09 s09Var = (s09) list.get(iIntValue19);
                    b33Var10.b0(-706834172);
                    b39 b39Var = (b39) ((Map) ((pj8) obj7).getValue()).get(s09Var.a);
                    Integer num = b39Var != null ? b39Var.b : null;
                    boolean zG5 = b33Var10.g(l0Var) | b33Var10.i(s09Var);
                    Object objP12 = b33Var10.P();
                    Object obj17 = objP12;
                    if (zG5 || objP12 == zh0Var) {
                        w8 w8Var5 = new w8(l0Var, s09Var, (byte) 23);
                        b33Var10.k0(w8Var5);
                        obj17 = w8Var5;
                    }
                    r09 r09Var = s09.Companion;
                    oz.K(s09Var, num, (f13) obj17, b33Var10, 8);
                    b33Var10.q(false);
                    break;
                }
        }
        return dj9Var;
    }

    public lr6(ArrayList arrayList, h13 h13Var, h13 h13Var2) {
        this.X = (byte) 6;
        this.Y = arrayList;
        this.h0 = h13Var;
        this.Z = h13Var2;
    }

    public /* synthetic */ lr6(List list, Object obj, Object obj2, byte b) {
        this.X = b;
        this.Y = list;
        this.Z = obj;
        this.h0 = obj2;
    }
}
