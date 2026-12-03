package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.net.Uri;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class yf0 implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ yf0(or5 or5Var, nr5 nr5Var) {
        this.X = (byte) 15;
        this.Y = or5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x0bb9  */
    @Override // defpackage.x13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(Object obj, Object obj2, Object obj3) {
        g76 g76Var;
        long j;
        int i;
        Object next;
        String strI;
        byte b = this.X;
        do3 do3Var = p74.W0;
        zh0 zh0Var = kf1.a;
        il5 il5Var = il5.b;
        byte b2 = 2;
        byte b3 = 16;
        boolean z = true;
        dj9 dj9Var = dj9.a;
        Object obj4 = this.Y;
        switch (b) {
            case 0:
                return new z6(obj3, obj4, obj, (byte) 4);
            case 1:
                ((g94) obj4).b((Throwable) obj);
                return dj9Var;
            case 2:
                tl1 tl1Var = (tl1) obj4;
                int iIntValue = ((Integer) obj).intValue();
                int iIntValue2 = ((Integer) obj2).intValue();
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                if (!zBooleanValue) {
                    iIntValue = tl1Var.z0.i(iIntValue);
                }
                if (!zBooleanValue) {
                    iIntValue2 = tl1Var.z0.i(iIntValue2);
                }
                if (tl1Var.y0) {
                    long j2 = tl1Var.v0.b;
                    int i2 = q79.c;
                    if (iIntValue != ((int) (j2 >> 32)) || iIntValue2 != ((int) (j2 & 4294967295L))) {
                        int iMin = Math.min(iIntValue, iIntValue2);
                        o83 o83Var = o83.X;
                        if (iMin < 0 || Math.max(iIntValue, iIntValue2) > tl1Var.v0.a.Y.length()) {
                            b69 b69Var = tl1Var.A0;
                            b69Var.u(false);
                            b69Var.r(o83Var);
                            z = false;
                        } else {
                            if (zBooleanValue || iIntValue == iIntValue2) {
                                b69 b69Var2 = tl1Var.A0;
                                b69Var2.u(false);
                                b69Var2.r(o83Var);
                            } else {
                                tl1Var.A0.e(true);
                            }
                            tl1Var.w0.v.b(new h69(tl1Var.v0.a, or8.a(iIntValue, iIntValue2), (q79) null));
                        }
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 3:
                ((h13) obj4).b(new dy5(((rn6) obj2).c));
                return dj9Var;
            case 4:
                u20 u20Var = (u20) obj4;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    z69.b(u20Var.a, rr5.g0(il5Var, 16.0f, 4.0f), ((k76) b33Var.k(i89.a)).f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(i89.b)).d, b33Var, 48, 0, 131064);
                } else {
                    b33Var.V();
                }
                return dj9Var;
            case 5:
                zl5 zl5Var = (zl5) obj4;
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var2 = (b33) lf1Var2;
                if (b33Var2.S(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    gf8.w(zl5Var.a, null, null, null, null, b33Var2, 0, 62);
                } else {
                    b33Var2.V();
                }
                return dj9Var;
            case 6:
                lv4 lv4Var = (lv4) obj4;
                lf1 lf1Var3 = (lf1) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var3 = (b33) lf1Var3;
                if (b33Var3.S(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    mj7.Q(lv4Var.a, b33Var3, 0);
                } else {
                    b33Var3.V();
                }
                return dj9Var;
            case 7:
                nb3 nb3Var = (nb3) obj4;
                lf1 lf1Var4 = (lf1) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var4 = (b33) lf1Var4;
                if (b33Var4.S(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    mj7.Q(nb3Var.a, b33Var4, 0);
                } else {
                    b33Var4.V();
                }
                return dj9Var;
            case 8:
                ce3 ce3Var = (ce3) obj4;
                lf1 lf1Var5 = (lf1) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var5 = (b33) lf1Var5;
                if (b33Var5.S(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    a52.e(ce3Var, b33Var5, 0);
                } else {
                    b33Var5.V();
                }
                return dj9Var;
            case 9:
                e85 e85Var = (e85) obj;
                x75 x75Var = (x75) obj2;
                e85Var.getClass();
                x75Var.getClass();
                ud6 ud6VarS = x75Var.S(((qi1) obj3).a);
                return e85Var.c0(ud6VarS.X, ud6VarS.Y, he2.X, new jr2(ud6VarS, (um) obj4, (byte) 21));
            case DictionaryEntry.BASE_FORM /* 10 */:
                wm6 wm6Var = (wm6) obj4;
                ll5 ll5Var = (ll5) obj;
                lf1 lf1Var6 = (lf1) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ll5Var.getClass();
                if ((iIntValue8 & 6) == 0) {
                    iIntValue8 |= ((b33) lf1Var6).g(ll5Var) ? 4 : 2;
                }
                b33 b33Var6 = (b33) lf1Var6;
                if (b33Var6.S(iIntValue8 & 1, (iIntValue8 & 19) != 18)) {
                    o42.g(wm6Var.d, ll5Var, hk7.b(10.0f), wm6Var.a, false, b33Var6, (iIntValue8 << 3) & 112, 16);
                } else {
                    b33Var6.V();
                }
                return dj9Var;
            case DictionaryEntry.READING /* 11 */:
                gg4 gg4Var = (gg4) obj4;
                lf1 lf1Var7 = (lf1) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var7 = (b33) lf1Var7;
                if (b33Var7.S(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    z69.b(un9.h(R.plurals.library_n_channels, gg4Var.b.size(), new Object[]{Integer.valueOf(gg4Var.b.size())}, b33Var7), rr5.g0(il5Var, 16.0f, 4.0f), ((k76) b33Var7.k(i89.a)).f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var7.k(i89.b)).i, b33Var7, 48, 0, 131064);
                } else {
                    b33Var7.V();
                }
                return dj9Var;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                a86 a86Var = (a86) obj4;
                lf1 lf1Var8 = (lf1) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var8 = (b33) lf1Var8;
                if (b33Var8.S(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                    ll5 ll5VarF = l68.f(il5Var, 1.0f);
                    el7 el7VarA = cl7.a(rw.c, t.t0, b33Var8, 48);
                    int iHashCode = Long.hashCode(b33Var8.U);
                    sb6 sb6VarM = b33Var8.m();
                    ll5 ll5VarB = bi1.B(b33Var8, ll5VarF);
                    ff1.l.getClass();
                    b33Var8.e0();
                    if (b33Var8.T) {
                        b33Var8.l(do3Var);
                    } else {
                        b33Var8.n0();
                    }
                    nl8.B(b33Var8, t.O0, el7VarA);
                    nl8.B(b33Var8, t.N0, sb6VarM);
                    nl8.B(b33Var8, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var8);
                    nl8.B(b33Var8, t.M0, ll5VarB);
                    z69.b(String.valueOf(k75.m0(a86Var.h())), l68.q(il5Var, 36.0f, 0.0f, 2), ((k76) b33Var8.k(i89.a)).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, am7.q(b33Var8), b33Var8, 48, 0, 131064);
                    d6.j(b33Var8, l68.o(il5Var, 8.0f));
                    float fH = a86Var.h();
                    x31 x31Var = new x31(1.0f, 100.0f);
                    e84 e84Var = new e84(1.0f, true);
                    Object objP = b33Var8.P();
                    if (objP == zh0Var) {
                        objP = new m22(a86Var, (byte) 5);
                        b33Var8.k0(objP);
                    }
                    rw.b(fH, (h13) objP, e84Var, x31Var, 98, false, null, 0L, 0L, 0L, b33Var8, 24624, 4064);
                    b33Var8.q(true);
                } else {
                    b33Var8.V();
                }
                return dj9Var;
            case 13:
                if9 if9Var = (if9) obj4;
                lf1 lf1Var9 = (lf1) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                ((jo) obj).getClass();
                b33 b33Var9 = (b33) lf1Var9;
                if (!b33Var9.S(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                    b33Var9.V();
                } else if (if9Var != null) {
                    hf9 hf9Var = if9Var.b;
                    b91 b91Var = ((h75) b33Var9.k(j75.b)).a;
                    int iOrdinal = hf9Var.ordinal();
                    if (iOrdinal == 0) {
                        g76Var = new g76(new p81(b91Var.c), new p81(b91Var.d));
                    } else if (iOrdinal == 1) {
                        g76Var = new g76(new p81(b91Var.l), new p81(b91Var.m));
                    } else {
                        if (iOrdinal != 2) {
                            k91.d();
                            return null;
                        }
                        g76Var = new g76(new p81(b91Var.y), new p81(b91Var.z));
                    }
                    long j3 = ((p81) g76Var.X).a;
                    long j4 = ((p81) g76Var.Y).a;
                    ll5 ll5VarG0 = rr5.g0(bi1.h(rr5.B(il5Var, hk7.b(12.0f)), j3, oz.z), 16.0f, 8.0f);
                    el7 el7VarA2 = cl7.a(new ys(8.0f, true, new qi0((byte) 6)), t.t0, b33Var9, 54);
                    int iHashCode2 = Long.hashCode(b33Var9.U);
                    sb6 sb6VarM2 = b33Var9.m();
                    ll5 ll5VarB2 = bi1.B(b33Var9, ll5VarG0);
                    ff1.l.getClass();
                    b33Var9.e0();
                    if (b33Var9.T) {
                        b33Var9.l(do3Var);
                    } else {
                        b33Var9.n0();
                    }
                    nl8.B(b33Var9, t.O0, el7VarA2);
                    nl8.B(b33Var9, t.N0, sb6VarM2);
                    nl8.B(b33Var9, t.P0, Integer.valueOf(iHashCode2));
                    nl8.y(b33Var9);
                    nl8.B(b33Var9, t.M0, ll5VarB2);
                    int iOrdinal2 = hf9Var.ordinal();
                    if (iOrdinal2 == 0) {
                        b33Var9.b0(-1164734414);
                        dz6.a(l68.m(il5Var, 16.0f), j4, 2.0f, 0, 0.0f, b33Var9, 390, 56);
                        j = j4;
                        b33Var9.q(false);
                    } else if (iOrdinal2 == 1) {
                        j = j4;
                        b33Var9.b0(-1164473983);
                        fi3.a(eh9.i0(), null, l68.m(il5Var, 16.0f), j, b33Var9, 432, 0);
                        b33Var9.q(false);
                    } else {
                        if (iOrdinal2 != 2) {
                            throw yf9.c(b33Var9, 2040636120, false);
                        }
                        b33Var9.b0(-1164595999);
                        j = j4;
                        fi3.a(e32.p(), null, l68.m(il5Var, 16.0f), j, b33Var9, 432, 0);
                        b33Var9.q(false);
                    }
                    int iOrdinal3 = hf9Var.ordinal();
                    if (iOrdinal3 == 0) {
                        i = R.string.lyrics_translating;
                    } else if (iOrdinal3 == 1) {
                        i = R.string.lyrics_translated;
                    } else {
                        if (iOrdinal3 != 2) {
                            k91.d();
                            return null;
                        }
                        i = R.string.lyrics_translate_failed;
                    }
                    z69.b(un9.i(i, b33Var9), null, j, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var9.k(i89.b)).l, b33Var9, 0, 0, 131066);
                    b33Var9.q(true);
                    if (hf9Var != hf9.X) {
                        b33Var9.b0(1388016644);
                        boolean zI = b33Var9.i(if9Var);
                        Object objP2 = b33Var9.P();
                        if (zI || objP2 == zh0Var) {
                            objP2 = new j9(if9Var, null, (byte) 24);
                            b33Var9.k0(objP2);
                        }
                        mj7.W(b33Var9, (v13) objP2, if9Var);
                        b33Var9.q(false);
                    } else {
                        b33Var9.b0(1388181936);
                        b33Var9.q(false);
                    }
                }
                return dj9Var;
            case 14:
                o18 o18Var = (o18) obj4;
                lf1 lf1Var10 = (lf1) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                ((fl7) obj).getClass();
                b33 b33Var10 = (b33) lf1Var10;
                if (b33Var10.S(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                    z69.b(un9.i(o18Var.a.X, b33Var10), null, ((k76) b33Var10.k(i89.a)).e, 0L, null, 0L, null, 0L, 0, false, 1, 0, null, b33Var10, 0, 27648, 237562);
                } else {
                    b33Var10.V();
                }
                return dj9Var;
            case 15:
                or5 or5Var = (or5) obj4;
                or5.m0.set(or5Var, null);
                or5Var.j(null);
                return dj9Var;
            case 16:
                sp5 sp5Var = (sp5) obj4;
                lf1 lf1Var11 = (lf1) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                ((fl7) obj).getClass();
                b33 b33Var11 = (b33) lf1Var11;
                if (b33Var11.S(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                    if ((sp5Var instanceof bc) && ((bc) sp5Var).f) {
                        b33Var11.b0(-808395343);
                        hl3 hl3VarF = f72.F();
                        e86 e86Var = di3.a;
                        gf8.I(di3.a("explicit", new qy(hl3VarF, z ? (byte) 1 : (byte) 0)), b33Var11, 0);
                    } else {
                        b33Var11.b0(709610610);
                    }
                    b33Var11.q(false);
                } else {
                    b33Var11.V();
                }
                return dj9Var;
            case 17:
                fc5 fc5Var = (fc5) obj4;
                ll5 ll5Var2 = (ll5) obj;
                lf1 lf1Var12 = (lf1) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                ll5Var2.getClass();
                if ((iIntValue14 & 6) == 0) {
                    iIntValue14 |= ((b33) lf1Var12).g(ll5Var2) ? 4 : 2;
                }
                b33 b33Var12 = (b33) lf1Var12;
                if (b33Var12.S(iIntValue14 & 1, (iIntValue14 & 19) != 18)) {
                    Uri uri = fc5Var.d.n;
                    o42.g(uri != null ? uri.toString() : null, ll5Var2, hk7.b(10.0f), fc5Var.a, false, b33Var12, (iIntValue14 << 3) & 112, 16);
                } else {
                    b33Var12.V();
                }
                return dj9Var;
            case 18:
                int iIntValue15 = ((Integer) obj).intValue();
                ((Integer) obj3).getClass();
                b33 b33Var13 = (b33) ((lf1) obj2);
                b33Var13.b0(-1170902645);
                String str = ((tr6) ((fp6) obj4).b.get(iIntValue15)).b;
                b33Var13.q(false);
                return str;
            case 19:
                yg7 yg7Var = (yg7) obj4;
                lf1 lf1Var13 = (lf1) obj2;
                int iIntValue16 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var14 = (b33) lf1Var13;
                if (b33Var14.S(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                    ps7.m(un9.i(((Number) q65.h0(yg7Var, ps7.a)).intValue(), b33Var14), b33Var14, 0);
                } else {
                    b33Var14.V();
                }
                return dj9Var;
            case 20:
                pv7 pv7Var = (pv7) obj4;
                ll5 ll5Var3 = (ll5) obj;
                ((Integer) obj3).getClass();
                b33 b33Var15 = (b33) ((lf1) obj2);
                b33Var15.b0(-1914520728);
                r02 r02Var = (r02) b33Var15.k(jg1.i);
                Object objP3 = b33Var15.P();
                Object obj5 = objP3;
                if (objP3 == zh0Var) {
                    e86 e86VarN = n62.N(new us3(0L));
                    b33Var15.k0(e86VarN);
                    obj5 = e86VarN;
                }
                zq5 zq5Var = (zq5) obj5;
                boolean zI2 = b33Var15.i(pv7Var);
                Object objP4 = b33Var15.P();
                Object obj6 = objP4;
                if (zI2 || objP4 == zh0Var) {
                    sf6 sf6Var = new sf6(pv7Var, zq5Var, (byte) 27);
                    b33Var15.k0(sf6Var);
                    obj6 = sf6Var;
                }
                f13 f13Var = (f13) obj6;
                boolean zG = b33Var15.g(r02Var);
                Object objP5 = b33Var15.P();
                Object obj7 = objP5;
                if (zG || objP5 == zh0Var) {
                    sv7 sv7Var = new sv7(r02Var, zq5Var, z ? (byte) 1 : (byte) 0);
                    b33Var15.k0(sv7Var);
                    obj7 = sv7Var;
                }
                to toVar = mv7.a;
                ll5 ll5VarN = bi1.n(ll5Var3, new ds7(f13Var, (h13) obj7, b2));
                b33Var15.q(false);
                return ll5VarN;
            case 21:
                ((ax7) obj4).c();
                return dj9Var;
            case 22:
                Context context = (Context) obj4;
                String str2 = (String) obj;
                ((Integer) obj3).getClass();
                b33 b33Var16 = (b33) ((lf1) obj2);
                b33Var16.b0(2143213759);
                Iterator it = j18.a.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (tt3.o0(((g76) next).Y, str2)) {
                        }
                    } else {
                        next = null;
                    }
                }
                g76 g76Var2 = (g76) next;
                if (g76Var2 == null) {
                    b33Var16.b0(-502676382);
                    b33Var16.q(false);
                    strI = null;
                } else {
                    b33Var16.b0(-502676381);
                    strI = un9.i(((Number) g76Var2.X).intValue(), b33Var16);
                    b33Var16.q(false);
                }
                if (strI == null) {
                    HashMap map = a18.a;
                    context.getClass();
                    aq aqVarB = a18.b(context, str2);
                    if (aqVarB != null) {
                        String str3 = aqVarB.Y;
                        String str4 = str3.length() > 0 ? str3 : null;
                        if (str4 != null) {
                            str2 = str4;
                        } else if (str2 == null) {
                            str2 = "";
                        }
                        strI = str2;
                    }
                }
                b33Var16.q(false);
                return strI;
            case 23:
                a28 a28Var = (a28) obj4;
                qe0 qe0Var = (qe0) obj;
                lf1 lf1Var14 = (lf1) obj2;
                int iIntValue17 = ((Integer) obj3).intValue();
                qe0Var.getClass();
                if ((iIntValue17 & 6) == 0) {
                    iIntValue17 |= ((b33) lf1Var14).g(qe0Var) ? 4 : 2;
                }
                b33 b33Var17 = (b33) lf1Var14;
                if (!b33Var17.S(iIntValue17 & 1, (iIntValue17 & 19) != 18)) {
                    b33Var17.V();
                } else if (a28Var.f()) {
                    b33Var17.b0(1227756489);
                    float fD = qe0Var.d();
                    float fC = qe0Var.c();
                    n18 n18Var = a28Var.g().b;
                    float f = n18Var.Y / n18Var.Z;
                    Float fValueOf = Float.valueOf(0.0f);
                    g76 g76Var3 = (fD <= 0.0f || fC <= 0.0f || f <= 0.0f) ? new g76(fValueOf, fValueOf) : fD / fC > f ? new g76(Float.valueOf(f * fC), Float.valueOf(fC)) : new g76(Float.valueOf(fD), Float.valueOf(fD / f));
                    s38.m0(a28Var, rr5.B(l68.n(il5Var, ((Number) g76Var3.X).floatValue() + 0.0f, ((Number) g76Var3.Y).floatValue() + 0.0f), hk7.b(14.0f)), b33Var17, 0);
                    b33Var17.q(false);
                } else {
                    b33Var17.b0(1227975721);
                    dz6.a(null, ((k76) b33Var17.k(i89.a)).h, 0.0f, 0, 0.0f, b33Var17, 0, 61);
                    b33Var17.q(false);
                }
                return dj9Var;
            case 24:
                hl3 hl3Var = (hl3) obj4;
                qe0 qe0Var2 = (qe0) obj;
                lf1 lf1Var15 = (lf1) obj2;
                int iIntValue18 = ((Integer) obj3).intValue();
                qe0Var2.getClass();
                if ((iIntValue18 & 6) == 0) {
                    iIntValue18 |= ((b33) lf1Var15).g(qe0Var2) ? 4 : 2;
                }
                b33 b33Var18 = (b33) lf1Var15;
                if (b33Var18.S(iIntValue18 & 1, (iIntValue18 & 19) != 18)) {
                    fi3.a(hl3Var, null, l68.m(il5Var, (((d72) bd1.L0(new d72(qe0Var2.d()), new d72(qe0Var2.c()))).X / 2.0f) + 0.0f), p81.c(((k76) b33Var18.k(i89.a)).e, 0.8f), b33Var18, 48, 0);
                } else {
                    b33Var18.V();
                }
                return dj9Var;
            case 25:
                kh8 kh8Var = (kh8) obj4;
                oe0 oe0Var = (oe0) obj;
                lf1 lf1Var16 = (lf1) obj2;
                int iIntValue19 = ((Integer) obj3).intValue();
                oe0Var.getClass();
                if ((iIntValue19 & 6) == 0) {
                    iIntValue19 |= ((b33) lf1Var16).g(oe0Var) ? 4 : 2;
                }
                b33 b33Var19 = (b33) lf1Var16;
                if (b33Var19.S(iIntValue19 & 1, (iIntValue19 & 19) != 18)) {
                    gf8.D(kh8Var.d, oe0Var.b(), 8.0f, null, b33Var19, 384, 8);
                } else {
                    b33Var19.V();
                }
                return dj9Var;
            case 26:
                ArrayList arrayList = (ArrayList) obj4;
                lf1 lf1Var17 = (lf1) obj2;
                int iIntValue20 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var20 = (b33) lf1Var17;
                if (b33Var20.S(iIntValue20 & 1, (iIntValue20 & 17) != 16)) {
                    gf8.w(yr8.g(R.plurals.you_n_playlists, arrayList.size(), new Object[]{Integer.valueOf(arrayList.size())}, b33Var20), null, null, null, null, b33Var20, 0, 62);
                } else {
                    b33Var20.V();
                }
                return dj9Var;
            case 27:
                v19 v19Var = (v19) obj4;
                lf1 lf1Var18 = (lf1) obj2;
                int iIntValue21 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var21 = (b33) lf1Var18;
                if (b33Var21.S(iIntValue21 & 1, (iIntValue21 & 17) != 16)) {
                    gb8 gb8Var = (gb8) v19Var.f.getValue();
                    if (gb8Var == null) {
                        gb8Var = gb8.s0;
                    }
                    rw.j(un9.i((gb8Var == gb8.j0 || gb8Var == gb8.i0) ? R.string.temu_err_gone : gb8Var == gb8.k0 ? R.string.temu_err_full : gb8Var == gb8.l0 ? R.string.temu_err_too_many : ua8.b(gb8Var), b33Var21), b33Var21, 0);
                } else {
                    b33Var21.V();
                }
                return dj9Var;
            case 28:
                o09 o09Var = (o09) obj4;
                lf1 lf1Var19 = (lf1) obj2;
                int iIntValue22 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var22 = (b33) lf1Var19;
                if (b33Var22.S(iIntValue22 & 1, (iIntValue22 & 17) != 16)) {
                    ll5 ll5VarH0 = rr5.h0(l68.f(il5Var, 1.0f), 20.0f, 0.0f, 2);
                    ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var22, 0);
                    int iHashCode3 = Long.hashCode(b33Var22.U);
                    sb6 sb6VarM3 = b33Var22.m();
                    ll5 ll5VarB3 = bi1.B(b33Var22, ll5VarH0);
                    ff1.l.getClass();
                    b33Var22.e0();
                    if (b33Var22.T) {
                        b33Var22.l(do3Var);
                    } else {
                        b33Var22.n0();
                    }
                    nl8.B(b33Var22, t.O0, ka1VarA);
                    nl8.B(b33Var22, t.N0, sb6VarM3);
                    nl8.B(b33Var22, t.P0, Integer.valueOf(iHashCode3));
                    nl8.y(b33Var22);
                    nl8.B(b33Var22, t.M0, ll5VarB3);
                    String strI2 = un9.i(R.string.temu_create, b33Var22);
                    ll5 ll5VarF2 = l68.f(il5Var, 1.0f);
                    e86 e86Var2 = di3.a;
                    hl3 hl3VarF2 = wl1.f(null, "add");
                    boolean zI3 = b33Var22.i(o09Var);
                    Object objP6 = b33Var22.P();
                    if (zI3 || objP6 == zh0Var) {
                        objP6 = new p29(o09Var, z ? (byte) 1 : (byte) 0);
                        b33Var22.k0(objP6);
                    }
                    n62.h(strI2, ll5VarF2, hl3VarF2, false, 52.0f, (f13) objP6, b33Var22, 24624, 8);
                    String strK = wl1.k(10.0f, R.string.temu_join_code, b33Var22, b33Var22, il5Var);
                    ll5 ll5VarF3 = l68.f(il5Var, 1.0f);
                    hl3 hl3VarF3 = wl1.f(null, "qr");
                    boolean zI4 = b33Var22.i(o09Var);
                    Object objP7 = b33Var22.P();
                    if (zI4 || objP7 == zh0Var) {
                        objP7 = new p29(o09Var, b2);
                        b33Var22.k0(objP7);
                    }
                    n62.e(strK, ll5VarF3, hl3VarF3, 52.0f, (f13) objP7, b33Var22, 24624, 8);
                    b33Var22.q(true);
                } else {
                    b33Var22.V();
                }
                return dj9Var;
            default:
                b69 b69Var3 = (b69) obj4;
                ll5 ll5Var4 = (ll5) obj;
                ((Integer) obj3).getClass();
                b33 b33Var23 = (b33) ((lf1) obj2);
                b33Var23.b0(1980580247);
                r02 r02Var2 = (r02) b33Var23.k(jg1.i);
                Object objP8 = b33Var23.P();
                Object obj8 = objP8;
                if (objP8 == zh0Var) {
                    e86 e86VarN2 = n62.N(new us3(0L));
                    b33Var23.k0(e86VarN2);
                    obj8 = e86VarN2;
                }
                zq5 zq5Var2 = (zq5) obj8;
                boolean zI5 = b33Var23.i(b69Var3);
                Object objP9 = b33Var23.P();
                Object obj9 = objP9;
                if (zI5 || objP9 == zh0Var) {
                    w78 w78Var = new w78(b69Var3, zq5Var2, b3);
                    b33Var23.k0(w78Var);
                    obj9 = w78Var;
                }
                f13 f13Var2 = (f13) obj9;
                boolean zG2 = b33Var23.g(r02Var2);
                Object objP10 = b33Var23.P();
                Object obj10 = objP10;
                if (zG2 || objP10 == zh0Var) {
                    sv7 sv7Var2 = new sv7(r02Var2, zq5Var2, b2);
                    b33Var23.k0(sv7Var2);
                    obj10 = sv7Var2;
                }
                to toVar2 = mv7.a;
                ll5 ll5VarN2 = bi1.n(ll5Var4, new ds7(f13Var2, (h13) obj10, b2));
                b33Var23.q(false);
                return ll5VarN2;
        }
    }

    public /* synthetic */ yf0(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }
}
