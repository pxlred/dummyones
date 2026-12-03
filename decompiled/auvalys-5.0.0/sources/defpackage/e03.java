package defpackage;

import ai.onnxruntime.R;
import android.graphics.Bitmap;
import java.time.DayOfWeek;
import java.time.format.TextStyle;
import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class e03 implements y13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ pj8 h0;
    public final /* synthetic */ pj8 i0;

    public /* synthetic */ e03(Object obj, Object obj2, pj8 pj8Var, pj8 pj8Var2, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
        this.h0 = pj8Var;
        this.i0 = pj8Var2;
    }

    @Override // defpackage.y13
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        dj9 dj9Var;
        b33 b33Var;
        byte b = this.X;
        do3 do3Var = p74.W0;
        il5 il5Var = il5.b;
        dj9 dj9Var2 = dj9.a;
        pj8 pj8Var = this.i0;
        pj8 pj8Var2 = this.h0;
        Object obj5 = this.Z;
        Object obj6 = this.Y;
        switch (b) {
            case 0:
                wc5 wc5Var = (wc5) obj6;
                ai6 ai6Var = (ai6) obj5;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                lf1 lf1Var = (lf1) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                ((in) obj).getClass();
                if ((iIntValue & 48) == 0) {
                    iIntValue |= ((b33) lf1Var).h(zBooleanValue) ? 32 : 16;
                }
                b33 b33Var2 = (b33) lf1Var;
                if (!b33Var2.S(iIntValue & 1, (iIntValue & 145) != 144)) {
                    b33Var2.V();
                } else if (zBooleanValue) {
                    b33Var2.b0(-895376979);
                    el7 el7VarA = cl7.a(rw.c, t.s0, b33Var2, 0);
                    int iHashCode = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM = b33Var2.m();
                    ll5 ll5VarB = bi1.B(b33Var2, il5Var);
                    ff1.l.getClass();
                    b33Var2.e0();
                    if (b33Var2.T) {
                        b33Var2.l(do3Var);
                    } else {
                        b33Var2.n0();
                    }
                    ne1 ne1Var = t.O0;
                    nl8.B(b33Var2, ne1Var, el7VarA);
                    ne1 ne1Var2 = t.N0;
                    nl8.B(b33Var2, ne1Var2, sb6VarM);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    ne1 ne1Var3 = t.P0;
                    nl8.B(b33Var2, ne1Var3, numValueOf);
                    nl8.y(b33Var2);
                    ne1 ne1Var4 = t.M0;
                    nl8.B(b33Var2, ne1Var4, ll5VarB);
                    ll5 ll5VarH = bi1.h(rr5.B(l68.m(il5Var, 56.0f), hk7.b(12.0f)), ((k76) b33Var2.k(i89.a)).c, oz.z);
                    b85 b85VarC = de0.c(t.n0, false);
                    int iHashCode2 = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM2 = b33Var2.m();
                    ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarH);
                    b33Var2.e0();
                    if (b33Var2.T) {
                        b33Var2.l(do3Var);
                    } else {
                        b33Var2.n0();
                    }
                    nl8.B(b33Var2, ne1Var, b85VarC);
                    nl8.B(b33Var2, ne1Var2, sb6VarM2);
                    fo0.t(iHashCode2, b33Var2, ne1Var3, b33Var2);
                    nl8.B(b33Var2, ne1Var4, ll5VarB2);
                    tt3.S(wc5Var, ((Boolean) pj8Var2.getValue()).booleanValue(), ((Boolean) pj8Var.getValue()).booleanValue(), ai6Var, b33Var2, 0);
                    fo0.w(b33Var2, true, il5Var, 12.0f, b33Var2);
                    b33Var2.q(true);
                    b33Var2.q(false);
                } else {
                    fo0.s(0.0f, -894987154, b33Var2, b33Var2, il5Var);
                    b33Var2.q(false);
                }
                return dj9Var2;
            case 1:
                Bitmap bitmap = (Bitmap) obj6;
                a86 a86Var = (a86) obj5;
                zq5 zq5Var = (zq5) pj8Var2;
                float fFloatValue = ((Float) obj3).floatValue();
                ((Float) obj4).getClass();
                a86Var.i(v62.A(a86Var.h() * fFloatValue, 1.0f, 6.0f));
                long jF = dy5.f(((dy5) zq5Var.getValue()).a, ((dy5) obj2).a);
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                float fH = ((a86) pj8Var).h();
                float f = width;
                float f2 = height;
                float fMax = Math.max(fH / f, fH / f2) * a86Var.h();
                float f3 = ((f * fMax) - fH) / 2.0f;
                if (f3 < 0.0f) {
                    f3 = 0.0f;
                }
                float f4 = ((f2 * fMax) - fH) / 2.0f;
                float f5 = f4 < 0.0f ? 0.0f : f4;
                float fA = v62.A(Float.intBitsToFloat((int) (jF >> 32)), -f3, f3);
                zq5Var.setValue(new dy5((Float.floatToRawIntBits(v62.A(Float.intBitsToFloat((int) (jF & 4294967295L)), -f5, f5)) & 4294967295L) | (Float.floatToRawIntBits(fA) << 32)));
                return dj9Var2;
            default:
                bf3 bf3Var = oz.z;
                k76 k76Var = (k76) obj6;
                Locale locale = (Locale) obj5;
                zq5 zq5Var2 = (zq5) pj8Var2;
                zq5 zq5Var3 = (zq5) pj8Var;
                a78 a78Var = (a78) obj2;
                lf1 lf1Var2 = (lf1) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                ((in) obj).getClass();
                a78Var.getClass();
                if ((iIntValue2 & 48) == 0) {
                    iIntValue2 |= ((b33) lf1Var2).e(a78Var.ordinal()) ? 32 : 16;
                }
                int i = iIntValue2;
                b33 b33Var3 = (b33) lf1Var2;
                if (!b33Var3.S(i & 1, (i & 145) != 144)) {
                    b33Var3.V();
                    return dj9Var2;
                }
                ll5 ll5VarB3 = rr5.B(l68.f(il5Var, 1.0f), hk7.b(12.0f));
                long j = k76Var.d;
                long j2 = k76Var.d;
                ll5 ll5VarF0 = rr5.f0(bi1.j(ll5VarB3, 1.0f, j, hk7.b(12.0f)), 12.0f);
                ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var3, 0);
                int iHashCode3 = Long.hashCode(b33Var3.U);
                sb6 sb6VarM3 = b33Var3.m();
                ll5 ll5VarB4 = bi1.B(b33Var3, ll5VarF0);
                ff1.l.getClass();
                b33Var3.e0();
                if (b33Var3.T) {
                    b33Var3.l(do3Var);
                } else {
                    b33Var3.n0();
                }
                nl8.B(b33Var3, t.O0, ka1VarA);
                nl8.B(b33Var3, t.N0, sb6VarM3);
                nl8.B(b33Var3, t.P0, Integer.valueOf(iHashCode3));
                nl8.y(b33Var3);
                nl8.B(b33Var3, t.M0, ll5VarB4);
                int iOrdinal = a78Var.ordinal();
                zh0 zh0Var = kf1.a;
                if (iOrdinal != 0) {
                    int i2 = 1;
                    if (iOrdinal == 1) {
                        b33Var = b33Var3;
                        b33Var.b0(1863602333);
                        String strI = un9.i(R.string.playback_sleep_schedule_weekdays, b33Var);
                        boolean z = ((u68) zq5Var2.getValue()).g;
                        Object objP = b33Var.P();
                        if (objP == zh0Var) {
                            objP = new xq7(zq5Var2, (byte) 14);
                            b33Var.k0(objP);
                        }
                        y12.j(strI, z, (h13) objP, rw.Y(1396316208, new t50(zq5Var2, zq5Var3, (byte) 4), b33Var), b33Var, 3456);
                        dj9Var = dj9Var2;
                        de0.a(bi1.h(l68.h(l68.f(rr5.h0(il5Var, 0.0f, 8.0f, 1), 1.0f), 1.0f), j2, bf3Var), b33Var, 0);
                        String strI2 = un9.i(R.string.playback_sleep_schedule_weekends, b33Var);
                        boolean z2 = ((u68) zq5Var2.getValue()).h;
                        Object objP2 = b33Var.P();
                        if (objP2 == zh0Var) {
                            objP2 = new xq7(zq5Var2, (byte) 15);
                            b33Var.k0(objP2);
                        }
                        y12.j(strI2, z2, (h13) objP2, rw.Y(1689750311, new t50(zq5Var2, zq5Var3, (byte) 5), b33Var), b33Var, 3456);
                        b33Var.q(false);
                    } else {
                        if (iOrdinal != 2) {
                            throw yf9.c(b33Var3, 891393403, false);
                        }
                        b33Var3.b0(1852645229);
                        int i3 = 1;
                        while (i3 < 8) {
                            if (i3 > i2) {
                                b33Var3.b0(891431467);
                                de0.a(bi1.h(l68.h(l68.f(rr5.h0(il5Var, 0.0f, 4.0f, i2), 1.0f), 1.0f), j2, bf3Var), b33Var3, 0);
                            } else {
                                b33Var3.b0(1864653388);
                            }
                            b33Var3.q(false);
                            v0a v0aVar = new v0a(i3);
                            String displayName = DayOfWeek.of(i3).getDisplayName(TextStyle.FULL, locale);
                            displayName.getClass();
                            if (displayName.length() > 0) {
                                StringBuilder sb = new StringBuilder();
                                char cCharAt = displayName.charAt(0);
                                locale.getClass();
                                sb.append((Object) y76.V(cCharAt, locale));
                                sb.append(displayName.substring(1));
                                displayName = sb.toString();
                            }
                            String str = displayName;
                            boolean zContains = ((u68) zq5Var2.getValue()).e.contains(Integer.valueOf(i3));
                            boolean zE = b33Var3.e(i3);
                            Object objP3 = b33Var3.P();
                            if (zE || objP3 == zh0Var) {
                                objP3 = new oc(i3, (Object) zq5Var2, (byte) 10);
                                b33Var3.k0(objP3);
                            }
                            b33 b33Var4 = b33Var3;
                            y12.j(str, zContains, (h13) objP3, rw.Y(1736786161, new hx4((Object) v0aVar, (Object) zq5Var2, (Object) zq5Var3, (byte) 26), b33Var3), b33Var4, 3072);
                            i3++;
                            b33Var3 = b33Var4;
                            i2 = 1;
                        }
                        b33Var = b33Var3;
                        b33Var.q(false);
                        dj9Var = dj9Var2;
                    }
                } else {
                    dj9Var = dj9Var2;
                    b33Var = b33Var3;
                    b33Var.b0(891393795);
                    h78 h78Var = ((u68) zq5Var2.getValue()).b;
                    Object objP4 = b33Var.P();
                    if (objP4 == zh0Var) {
                        objP4 = new y68(zq5Var3, (byte) 3);
                        b33Var.k0(objP4);
                    }
                    f13 f13Var = (f13) objP4;
                    Object objP5 = b33Var.P();
                    if (objP5 == zh0Var) {
                        objP5 = new f37(zq5Var3, (byte) 27);
                        b33Var.k0(objP5);
                    }
                    y12.z(h78Var, f13Var, (f13) objP5, b33Var, 432);
                    b33Var.q(false);
                }
                b33Var.q(true);
                return dj9Var;
        }
    }
}
