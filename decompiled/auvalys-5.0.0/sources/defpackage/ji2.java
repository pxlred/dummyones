package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ji2 implements y13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ List Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ ji2(List list, Object obj, byte b) {
        this.X = b;
        this.Y = list;
        this.Z = obj;
    }

    @Override // defpackage.y13
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        byte b = this.X;
        do3 do3Var = p74.W0;
        il5 il5Var = il5.b;
        Object obj5 = kf1.a;
        dj9 dj9Var = dj9.a;
        List list = this.Y;
        Object obj6 = this.Z;
        byte b2 = 1;
        switch (b) {
            case 0:
                o94 o94Var = (o94) obj;
                int iIntValue = ((Number) obj2).intValue();
                lf1 lf1Var = (lf1) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                a30 a30Var = (a30) obj6;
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
                    s20 s20Var = (s20) list.get(iIntValue);
                    b33Var.b0(1029976165);
                    mi2.c(rw.Y(1636092789, new ii2(a30Var, s20Var, a30Var.j.contains(s20Var.a)), b33Var), b33Var, 6);
                    b33Var.q(false);
                    break;
                }
            case 1:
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
                    Object obj7 = list.get(iIntValue3);
                    b33Var2.b0(1567454421);
                    ((ce1) obj6).d(obj7, b33Var2, 0);
                    b33Var2.q(false);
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
                    vw6 vw6Var = (vw6) list.get(iIntValue5);
                    b33Var3.b0(-1290821434);
                    ll5 ll5VarO = l68.o(il5Var, k07.b + 8.0f + 0.0f);
                    ka1 ka1VarA = ia1.a(rw.e, t.w0, b33Var3, 48);
                    int iHashCode = Long.hashCode(b33Var3.U);
                    sb6 sb6VarM = b33Var3.m();
                    ll5 ll5VarB = bi1.B(b33Var3, ll5VarO);
                    ff1.l.getClass();
                    b33Var3.e0();
                    if (b33Var3.T) {
                        b33Var3.l(do3Var);
                    } else {
                        b33Var3.n0();
                    }
                    nl8.B(b33Var3, t.O0, ka1VarA);
                    nl8.B(b33Var3, t.N0, sb6VarM);
                    nl8.B(b33Var3, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var3);
                    nl8.B(b33Var3, t.M0, ll5VarB);
                    k07.b(vw6Var, b33Var3, 0);
                    d6.j(b33Var3, l68.h(il5Var, 8.0f));
                    z69.b(vw6Var.a, null, ((k76) obj6).e, 0L, null, 0L, new k39(3), 0L, 2, false, 2, 0, y32.V(b33Var3), b33Var3, 0, 24960, 109562);
                    b33Var3.q(true);
                    b33Var3.q(false);
                    break;
                }
            case 3:
                o94 o94Var4 = (o94) obj;
                int iIntValue7 = ((Number) obj2).intValue();
                lf1 lf1Var4 = (lf1) obj3;
                int iIntValue8 = ((Number) obj4).intValue();
                th6 th6Var = (th6) obj6;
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
                    fc5 fc5Var = (fc5) list.get(iIntValue7);
                    b33Var4.b0(-1206777978);
                    int i7 = (i4 & 112) ^ 48;
                    boolean zI = b33Var4.i(th6Var) | ((i7 > 32 && b33Var4.e(iIntValue7)) || (i4 & 48) == 32);
                    Object objP = b33Var4.P();
                    if (zI || objP == obj5) {
                        objP = new a47(th6Var, iIntValue7, (byte) 0);
                        b33Var4.k0(objP);
                    }
                    f13 f13Var = (f13) objP;
                    boolean zI2 = ((i7 > 32 && b33Var4.e(iIntValue7)) || (i4 & 48) == 32) | b33Var4.i(th6Var);
                    Object objP2 = b33Var4.P();
                    if (zI2 || objP2 == obj5) {
                        objP2 = new a47(th6Var, iIntValue7, b2);
                        b33Var4.k0(objP2);
                    }
                    f13 f13Var2 = (f13) objP2;
                    boolean zI3 = b33Var4.i(fc5Var);
                    Object objP3 = b33Var4.P();
                    if (zI3 || objP3 == obj5) {
                        objP3 = new lr(fc5Var, (byte) 6);
                        b33Var4.k0(objP3);
                    }
                    o47.q(fc5Var, f13Var, f13Var2, (f13) objP3, b33Var4, 0);
                    b33Var4.q(false);
                    break;
                }
            case 4:
                o94 o94Var5 = (o94) obj;
                int iIntValue9 = ((Number) obj2).intValue();
                lf1 lf1Var5 = (lf1) obj3;
                int iIntValue10 = ((Number) obj4).intValue();
                h13 h13Var = (h13) obj6;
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
                    xb8 xb8Var = (xb8) list.get(iIntValue9);
                    b33Var5.b0(1073254690);
                    ll5 ll5VarF = l68.f(il5Var, 1.0f);
                    boolean zG = b33Var5.g(h13Var) | b33Var5.i(xb8Var);
                    Object objP4 = b33Var5.P();
                    if (zG || objP4 == obj5) {
                        objP4 = new w8(h13Var, xb8Var, (byte) 19);
                        b33Var5.k0(objP4);
                    }
                    ll5 ll5VarH0 = rr5.h0(eh9.Z(ll5VarF, false, null, null, (f13) objP4, 15), 0.0f, 8.0f, 1);
                    ka1 ka1VarA2 = ia1.a(rw.e, t.v0, b33Var5, 0);
                    int iHashCode2 = Long.hashCode(b33Var5.U);
                    sb6 sb6VarM2 = b33Var5.m();
                    ll5 ll5VarB2 = bi1.B(b33Var5, ll5VarH0);
                    ff1.l.getClass();
                    b33Var5.e0();
                    if (b33Var5.T) {
                        b33Var5.l(do3Var);
                    } else {
                        b33Var5.n0();
                    }
                    nl8.B(b33Var5, t.O0, ka1VarA2);
                    nl8.B(b33Var5, t.N0, sb6VarM2);
                    nl8.B(b33Var5, t.P0, Integer.valueOf(iHashCode2));
                    nl8.y(b33Var5);
                    nl8.B(b33Var5, t.M0, ll5VarB2);
                    String str = xb8Var.b;
                    rb2 rb2Var = i89.b;
                    b89 b89Var = ((dh9) b33Var5.k(rb2Var)).c;
                    rb2 rb2Var2 = i89.a;
                    z69.b(str, null, ((k76) b33Var5.k(rb2Var2)).e, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89Var, b33Var5, 0, 24960, 110586);
                    String str2 = xb8Var.c;
                    long j = xb8Var.n / 1000;
                    if (j < 0) {
                        j = 0;
                    }
                    z69.b(um2.j(str2, " • ", String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j / 3600), Long.valueOf((j % 3600) / 60), Long.valueOf(j % 60)}, 3))), null, ((k76) b33Var5.k(rb2Var2)).f, 0L, null, 0L, null, 0L, 0, false, 1, 0, ((dh9) b33Var5.k(rb2Var)).e, b33Var5, 0, 24576, 114682);
                    b33Var5.q(true);
                    b33Var5.q(false);
                    break;
                }
            default:
                o94 o94Var6 = (o94) obj;
                int iIntValue11 = ((Number) obj2).intValue();
                lf1 lf1Var6 = (lf1) obj3;
                int iIntValue12 = ((Number) obj4).intValue();
                zq5 zq5Var = (zq5) obj6;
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
                    e67 e67Var = (e67) ((ArrayList) list).get(iIntValue11);
                    b33Var6.b0(1037015044);
                    boolean zContains = ((Set) zq5Var.getValue()).contains(e67Var.a);
                    boolean zH = b33Var6.h(zContains) | b33Var6.g(e67Var);
                    Object objP5 = b33Var6.P();
                    if (zH || objP5 == obj5) {
                        objP5 = new gr4(zContains, e67Var, zq5Var, b2);
                        b33Var6.k0(objP5);
                    }
                    f13 f13Var3 = (f13) objP5;
                    ll5 ll5VarJ0 = rr5.j0(l68.f(il5Var, 1.0f), 0.0f, 0.0f, 8.0f, 0.0f, 11);
                    el7 el7VarA = cl7.a(rw.c, t.t0, b33Var6, 48);
                    int iHashCode3 = Long.hashCode(b33Var6.U);
                    sb6 sb6VarM3 = b33Var6.m();
                    ll5 ll5VarB3 = bi1.B(b33Var6, ll5VarJ0);
                    ff1.l.getClass();
                    b33Var6.e0();
                    if (b33Var6.T) {
                        b33Var6.l(do3Var);
                    } else {
                        b33Var6.n0();
                    }
                    ne1 ne1Var = t.O0;
                    nl8.B(b33Var6, ne1Var, el7VarA);
                    ne1 ne1Var2 = t.N0;
                    nl8.B(b33Var6, ne1Var2, sb6VarM3);
                    Integer numValueOf = Integer.valueOf(iHashCode3);
                    ne1 ne1Var3 = t.P0;
                    nl8.B(b33Var6, ne1Var3, numValueOf);
                    nl8.y(b33Var6);
                    ne1 ne1Var4 = t.M0;
                    nl8.B(b33Var6, ne1Var4, ll5VarB3);
                    e84 e84Var = new e84(1.0f, true);
                    b85 b85VarC = de0.c(t.j0, false);
                    int iHashCode4 = Long.hashCode(b33Var6.U);
                    sb6 sb6VarM4 = b33Var6.m();
                    ll5 ll5VarB4 = bi1.B(b33Var6, e84Var);
                    b33Var6.e0();
                    if (b33Var6.T) {
                        b33Var6.l(do3Var);
                    } else {
                        b33Var6.n0();
                    }
                    nl8.B(b33Var6, ne1Var, b85VarC);
                    nl8.B(b33Var6, ne1Var2, sb6VarM4);
                    fo0.t(iHashCode4, b33Var6, ne1Var3, b33Var6);
                    nl8.B(b33Var6, ne1Var4, ll5VarB4);
                    gf8.H(e67Var.c, null, null, null, false, null, null, null, null, rw.Y(1383299659, new dy1(e67Var, (byte) 8), b33Var6), null, null, f13Var3, b33Var6, 805306416, 0, 3580);
                    b33Var6.q(true);
                    boolean zG2 = b33Var6.g(f13Var3);
                    Object objP6 = b33Var6.P();
                    if (zG2 || objP6 == obj5) {
                        objP6 = new kk(f13Var3, (byte) 10);
                        b33Var6.k0(objP6);
                    }
                    rb2 rb2Var3 = i89.a;
                    rw.e(zContains, (h13) objP6, null, false, ah.w(((k76) b33Var6.k(rb2Var3)).e, ((k76) b33Var6.k(rb2Var3)).f, ((k76) b33Var6.k(rb2Var3)).a, b33Var6, 56), b33Var6, 0);
                    b33Var6.q(true);
                    b33Var6.q(false);
                    break;
                }
        }
        return dj9Var;
    }
}
