package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bz4 implements y13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ List Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;

    public /* synthetic */ bz4(ArrayList arrayList, Object obj, Object obj2, zq5 zq5Var, byte b) {
        this.X = b;
        this.Y = arrayList;
        this.h0 = obj;
        this.i0 = obj2;
        this.Z = zq5Var;
    }

    @Override // defpackage.y13
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        Object tg7Var;
        Bitmap bitmapT0;
        float f;
        long j;
        boolean z;
        int i2;
        String strConcat;
        int i3;
        int i4;
        int i5;
        boolean z2;
        int i6;
        byte b = this.X;
        f13 f13Var = p74.W0;
        il5 il5Var = il5.b;
        Object obj5 = kf1.a;
        dj9 dj9Var = dj9.a;
        List list = this.Y;
        Object obj6 = this.Z;
        Object obj7 = this.i0;
        Object obj8 = this.h0;
        boolean z3 = true;
        byte b2 = 6;
        switch (b) {
            case 0:
                s84 s84Var = (s84) obj;
                int iIntValue = ((Number) obj2).intValue();
                lf1 lf1Var = (lf1) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                k76 k76Var = (k76) obj7;
                Context context = (Context) obj8;
                zq5 zq5Var = (zq5) obj6;
                if ((iIntValue2 & 6) == 0) {
                    i = iIntValue2 | (((b33) lf1Var).g(s84Var) ? 4 : 2);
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
                    o64 o64Var = (o64) list.get(iIntValue);
                    b33Var.b0(1269902773);
                    boolean zG = b33Var.g(o64Var.a);
                    Object objP = b33Var.P();
                    if (zG || objP == obj5) {
                        try {
                            Resources resources = context.getResources();
                            int i7 = o64Var.d;
                            Resources.Theme theme = context.getTheme();
                            int i8 = ig7.a;
                            Drawable drawable = resources.getDrawable(i7, theme);
                            tg7Var = (drawable == null || (bitmapT0 = s22.t0(drawable)) == null) ? null : new ti(bitmapT0);
                        } catch (Throwable th) {
                            tg7Var = new tg7(th);
                        }
                        objP = (lj3) (tg7Var instanceof tg7 ? null : tg7Var);
                        b33Var.k0(objP);
                    }
                    lj3 lj3Var = (lj3) objP;
                    boolean zO0 = tt3.o0((String) zq5Var.getValue(), o64Var.a);
                    boolean zG2 = b33Var.g(zq5Var) | b33Var.i(o64Var);
                    Object objP2 = b33Var.P();
                    if (zG2 || objP2 == obj5) {
                        objP2 = new w8(o64Var, zq5Var, (byte) 10);
                        b33Var.k0(objP2);
                    }
                    il5 il5Var2 = il5.b;
                    ll5 ll5VarZ = eh9.Z(il5Var2, false, null, null, (f13) objP2, 15);
                    ka1 ka1VarA = ia1.a(rw.e, t.w0, b33Var, 48);
                    int iHashCode = Long.hashCode(b33Var.U);
                    sb6 sb6VarM = b33Var.m();
                    ll5 ll5VarB = bi1.B(b33Var, ll5VarZ);
                    ff1.l.getClass();
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(f13Var);
                    } else {
                        b33Var.n0();
                    }
                    ne1 ne1Var = t.O0;
                    nl8.B(b33Var, ne1Var, ka1VarA);
                    ne1 ne1Var2 = t.N0;
                    nl8.B(b33Var, ne1Var2, sb6VarM);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    ne1 ne1Var3 = t.P0;
                    nl8.B(b33Var, ne1Var3, numValueOf);
                    nl8.y(b33Var);
                    ne1 ne1Var4 = t.M0;
                    nl8.B(b33Var, ne1Var4, ll5VarB);
                    ll5 ll5VarB2 = rr5.B(oz.X(l68.f(il5Var2, 1.0f), 1.0f, false), hk7.b(16.0f));
                    float f2 = zO0 ? 3.0f : 1.0f;
                    if (zO0) {
                        f = 16.0f;
                        j = k76Var.e;
                    } else {
                        f = 16.0f;
                        j = k76Var.d;
                    }
                    ll5 ll5VarJ = bi1.j(ll5VarB2, f2, j, hk7.b(f));
                    b85 b85VarC = de0.c(t.n0, false);
                    int iHashCode2 = Long.hashCode(b33Var.U);
                    sb6 sb6VarM2 = b33Var.m();
                    ll5 ll5VarB3 = bi1.B(b33Var, ll5VarJ);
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
                    if (lj3Var != null) {
                        b33Var.b0(-915765245);
                        o32.d(lj3Var, rr5.B(rr5.f0(l68.c, 4.0f), hk7.b(13.0f)), null, b33Var, 48, 248);
                        z = false;
                    } else {
                        z = false;
                        b33Var.b0(1676144579);
                    }
                    b33Var.q(z);
                    wl1.v(b33Var, true, il5Var2, 4.0f, b33Var);
                    z69.b(un9.i(o64Var.c, b33Var), null, k76Var.e, 0L, null, 0L, new k39(3), 0L, 2, false, 1, 0, b89.a(((dh9) b33Var.k(i89.b)).j, 0L, hk8.h(11), zO0 ? ax2.l0 : ax2.i0, null, null, null, 0L, null, 0, 0L, null, 0, 16777209), b33Var, 0, 24960, 109562);
                    b33Var.q(true);
                    b33Var.q(false);
                    break;
                }
            case 1:
                o94 o94Var = (o94) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                lf1 lf1Var2 = (lf1) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                h13 h13Var = (h13) obj7;
                f13 f13Var2 = (f13) obj8;
                js4 js4Var = (js4) obj6;
                if ((iIntValue4 & 6) == 0) {
                    i2 = iIntValue4 | (((b33) lf1Var2).g(o94Var) ? 4 : 2);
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
                    ms4 ms4Var = (ms4) list.get(iIntValue3);
                    b33Var2.b0(-16412441);
                    String str = ms4Var.c;
                    cp4 cp4Var = ms4Var.d;
                    String str2 = cp4Var.a;
                    if (str2 != null) {
                        strConcat = "@".concat(str2);
                    } else {
                        strConcat = cp4Var.b;
                        if (rp8.e0(strConcat)) {
                            strConcat = null;
                        }
                    }
                    int i9 = ms4Var.e;
                    String strQ0 = i81.Q0(rt.J0(new String[]{strConcat, un9.h(R.plurals.live_listeners, i9, new Object[]{Integer.valueOf(i9)}, b33Var2)}), " · ", null, null, null, 62);
                    ce1 ce1VarY = rw.Y(1835883847, new dy1(ms4Var, (byte) 5), b33Var2);
                    boolean zI = b33Var2.i(js4Var) | b33Var2.i(ms4Var) | b33Var2.g(f13Var2) | b33Var2.g(h13Var);
                    Object objP3 = b33Var2.P();
                    if (zI || objP3 == obj5) {
                        objP3 = new nw(js4Var, ms4Var, f13Var2, h13Var, (byte) 1);
                        b33Var2.k0(objP3);
                    }
                    gf8.H(str, strQ0, null, null, false, null, null, null, null, ce1VarY, null, null, (f13) objP3, b33Var2, 805306368, 0, 3580);
                    b33Var2.q(false);
                    break;
                }
            case 2:
                o94 o94Var2 = (o94) obj;
                int iIntValue5 = ((Number) obj2).intValue();
                lf1 lf1Var3 = (lf1) obj3;
                int iIntValue6 = ((Number) obj4).intValue();
                if ((iIntValue6 & 6) == 0) {
                    i3 = iIntValue6 | (((b33) lf1Var3).g(o94Var2) ? 4 : 2);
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
                    oc9 oc9Var = (oc9) list.get(iIntValue5);
                    b33Var3.b0(1785678189);
                    boolean zI2 = b33Var3.i((wp7) obj6) | b33Var3.i((List) obj8);
                    if ((((i3 & 112) ^ 48) <= 32 || !b33Var3.e(iIntValue5)) && (i3 & 48) != 32) {
                        z3 = false;
                    }
                    boolean zI3 = zI2 | z3 | b33Var3.i((ny3) obj7) | b33Var3.i(oc9Var);
                    Object objP4 = b33Var3.P();
                    if (zI3 || objP4 == obj5) {
                        objP4 = new qw((wp7) obj6, (List) obj8, iIntValue5, (ny3) obj7, oc9Var);
                        b33Var3.k0(objP4);
                    }
                    f13 f13Var3 = (f13) objP4;
                    boolean zI4 = b33Var3.i(oc9Var);
                    Object objP5 = b33Var3.P();
                    if (zI4 || objP5 == obj5) {
                        objP5 = new ow(oc9Var, (byte) 4);
                        b33Var3.k0(objP5);
                    }
                    ps7.i(oc9Var, f13Var3, (f13) objP5, b33Var3, 0);
                    b33Var3.q(false);
                    break;
                }
                break;
            case 3:
                o94 o94Var3 = (o94) obj;
                int iIntValue7 = ((Number) obj2).intValue();
                lf1 lf1Var4 = (lf1) obj3;
                int iIntValue8 = ((Number) obj4).intValue();
                tr7 tr7Var = (tr7) obj7;
                h13 h13Var2 = (h13) obj8;
                h13 h13Var3 = (h13) obj6;
                if ((iIntValue8 & 6) == 0) {
                    i4 = iIntValue8 | (((b33) lf1Var4).g(o94Var3) ? 4 : 2);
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
                    String str3 = (String) list.get(iIntValue7);
                    b33Var4.b0(2070146543);
                    hl3 hl3Var = y4a.a;
                    e86 e86Var = di3.a;
                    hl3 hl3VarA = di3.a("history", new rx9(b2));
                    ll5 ll5VarG = k02.G(iIntValue7, (i4 & 112) | 6, b33Var4, il5Var);
                    boolean zG3 = b33Var4.g(h13Var3) | b33Var4.g(str3);
                    Object objP6 = b33Var4.P();
                    if (zG3 || objP6 == obj5) {
                        objP6 = new ns7((byte) 0, h13Var3, str3);
                        b33Var4.k0(objP6);
                    }
                    f13 f13Var4 = (f13) objP6;
                    boolean zG4 = b33Var4.g(h13Var2) | b33Var4.g(str3);
                    Object objP7 = b33Var4.P();
                    if (zG4 || objP7 == obj5) {
                        objP7 = new ns7((byte) 1, h13Var2, str3);
                        b33Var4.k0(objP7);
                    }
                    f13 f13Var5 = (f13) objP7;
                    boolean zI5 = b33Var4.i(tr7Var) | b33Var4.g(str3);
                    Object objP8 = b33Var4.P();
                    if (zI5 || objP8 == obj5) {
                        objP8 = new w8(tr7Var, str3, (byte) 15);
                        b33Var4.k0(objP8);
                    }
                    ps7.h(str3, hl3VarA, ll5VarG, f13Var4, f13Var5, (f13) objP8, b33Var4, 0);
                    b33Var4.q(false);
                    break;
                }
            case 4:
                o94 o94Var4 = (o94) obj;
                int iIntValue9 = ((Number) obj2).intValue();
                lf1 lf1Var5 = (lf1) obj3;
                int iIntValue10 = ((Number) obj4).intValue();
                if ((iIntValue10 & 6) == 0) {
                    i5 = iIntValue10 | (((b33) lf1Var5).g(o94Var4) ? 4 : 2);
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
                    List list2 = (List) ((ArrayList) list).get(iIntValue9);
                    b33Var5.b0(1253113542);
                    ll5 ll5VarG0 = rr5.g0(il5Var, 16.0f, 6.0f);
                    el7 el7VarA = cl7.a(new ys(12.0f, true, new qi0((byte) 6)), t.s0, b33Var5, 6);
                    int iHashCode3 = Long.hashCode(b33Var5.U);
                    sb6 sb6VarM3 = b33Var5.m();
                    ll5 ll5VarB4 = bi1.B(b33Var5, ll5VarG0);
                    ff1.l.getClass();
                    b33Var5.e0();
                    if (b33Var5.T) {
                        b33Var5.l(f13Var);
                    } else {
                        b33Var5.n0();
                    }
                    nl8.B(b33Var5, t.O0, el7VarA);
                    nl8.B(b33Var5, t.N0, sb6VarM3);
                    nl8.B(b33Var5, t.P0, Integer.valueOf(iHashCode3));
                    nl8.y(b33Var5);
                    nl8.B(b33Var5, t.M0, ll5VarB4);
                    b33Var5.b0(-1235418496);
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        int iIntValue11 = ((Number) it.next()).intValue();
                        in8 in8Var = (in8) ((pj8) obj7).getValue();
                        xq2 xq2Var = (xq2) obj8;
                        boolean zBooleanValue = ((Boolean) ((zq5) obj6).getValue()).booleanValue();
                        if (1.0f <= 0.0d) {
                            eq3.a("invalid weight; must be greater than zero");
                        }
                        kn8.d(iIntValue11, in8Var, xq2Var, zBooleanValue, new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), b33Var5, 0);
                    }
                    b33Var5.q(false);
                    if (list2.size() == 1) {
                        b33Var5.b0(-1235414739);
                        if (1.0f <= 0.0d) {
                            eq3.a("invalid weight; must be greater than zero");
                        }
                        d6.j(b33Var5, new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
                        z2 = false;
                    } else {
                        z2 = false;
                        b33Var5.b0(356874704);
                    }
                    b33Var5.q(z2);
                    b33Var5.q(true);
                    b33Var5.q(z2);
                    break;
                }
            default:
                o94 o94Var5 = (o94) obj;
                int iIntValue12 = ((Number) obj2).intValue();
                lf1 lf1Var6 = (lf1) obj3;
                int iIntValue13 = ((Number) obj4).intValue();
                if ((iIntValue13 & 6) == 0) {
                    i6 = iIntValue13 | (((b33) lf1Var6).g(o94Var5) ? 4 : 2);
                } else {
                    i6 = iIntValue13;
                }
                if ((iIntValue13 & 48) == 0) {
                    i6 |= ((b33) lf1Var6).e(iIntValue12) ? 32 : 16;
                }
                b33 b33Var6 = (b33) lf1Var6;
                if (!b33Var6.S(i6 & 1, (i6 & 147) != 146)) {
                    b33Var6.V();
                    break;
                } else {
                    List list3 = (List) ((ArrayList) list).get(iIntValue12);
                    b33Var6.b0(1290696165);
                    el7 el7VarA2 = cl7.a(new ys(12.0f, true, new qi0((byte) 6)), t.s0, b33Var6, 6);
                    int iHashCode4 = Long.hashCode(b33Var6.U);
                    sb6 sb6VarM4 = b33Var6.m();
                    ll5 ll5VarB5 = bi1.B(b33Var6, il5Var);
                    ff1.l.getClass();
                    b33Var6.e0();
                    if (b33Var6.T) {
                        b33Var6.l(f13Var);
                    } else {
                        b33Var6.n0();
                    }
                    nl8.B(b33Var6, t.O0, el7VarA2);
                    nl8.B(b33Var6, t.N0, sb6VarM4);
                    nl8.B(b33Var6, t.P0, Integer.valueOf(iHashCode4));
                    nl8.y(b33Var6);
                    nl8.B(b33Var6, t.M0, ll5VarB5);
                    b33Var6.b0(-2019192392);
                    Iterator it2 = list3.iterator();
                    while (it2.hasNext()) {
                        int iIntValue14 = ((Number) it2.next()).intValue();
                        in8 in8Var2 = (in8) obj8;
                        xq2 xq2Var2 = (xq2) obj7;
                        boolean zBooleanValue2 = ((Boolean) ((zq5) obj6).getValue()).booleanValue();
                        if (1.0f <= 0.0d) {
                            eq3.a("invalid weight; must be greater than zero");
                        }
                        kn8.d(iIntValue14, in8Var2, xq2Var2, zBooleanValue2, new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), b33Var6, 0);
                    }
                    b33Var6.q(false);
                    if (list3.size() == 1) {
                        b33Var6.b0(-2019188759);
                        if (1.0f <= 0.0d) {
                            eq3.a("invalid weight; must be greater than zero");
                        }
                        d6.j(b33Var6, new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
                    } else {
                        b33Var6.b0(1829683860);
                    }
                    b33Var6.q(false);
                    b33Var6.q(true);
                    b33Var6.q(false);
                    break;
                }
        }
        return dj9Var;
    }

    public /* synthetic */ bz4(List list, Object obj, Object obj2, Object obj3, byte b) {
        this.X = b;
        this.Y = list;
        this.Z = obj;
        this.h0 = obj2;
        this.i0 = obj3;
    }
}
