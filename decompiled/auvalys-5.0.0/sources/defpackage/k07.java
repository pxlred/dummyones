package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import java.text.NumberFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class k07 {
    public static final fk7 a = hk7.b(8.0f);
    public static final float b = 72.0f;
    public static final float c = 106.0f;
    public static final c30 d = new c30(hk8.h(20), hk8.h(26), hk8.h(1));

    public static final void a(int i, lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1300476732);
        if (b33Var.S(i & 1, i != 0)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            fk7 fk7Var = sy.a;
            il5 il5Var = il5.b;
            ll5 ll5VarI0 = rr5.i0(bi1.h(rr5.B(il5Var, fk7Var), p81.c(k76Var.h, k76Var.n ? 0.16f : 0.1f), oz.z), 7.0f, 3.0f, 9.0f, 3.0f);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarI0);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, el7VarA);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            e86 e86Var = di3.a;
            fi3.a(wl1.f(null, "security"), null, l68.m(il5Var, 13.0f), k76Var.h, b33Var, 432, 0);
            z69.b(fo0.n(4.0f, R.string.profile_admin, b33Var, b33Var, il5Var), null, k76Var.h, 0L, null, 0L, null, 0L, 0, false, 1, 0, b89.a(((dh9) b33Var.k(i89.b)).l, 0L, hk8.h(12), null, null, null, null, 0L, null, 0, hk8.h(16), null, 0, 16646141), b33Var, 0, 24576, 114682);
            b33Var = b33Var;
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new i07(i, (byte) 0);
        }
    }

    public static final void b(vw6 vw6Var, lf1 lf1Var, int i) {
        String upperCase;
        boolean z;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(937613405);
        int i2 = i | (b33Var.g(vw6Var) ? 4 : 2);
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            String str = vw6Var.a;
            boolean zG = b33Var.g(str);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (zG || objP == zh0Var) {
                int size = a19.a.size();
                str.getClass();
                p81 p81Var = new p81(a19.a(size <= 0 ? 0 : (str.hashCode() & Integer.MAX_VALUE) % size));
                b33Var.k0(p81Var);
                objP = p81Var;
            }
            long j = ((p81) objP).a;
            boolean zG2 = b33Var.g(str);
            Object objP2 = b33Var.P();
            if (zG2 || objP2 == zh0Var) {
                str.getClass();
                String strM0 = rp8.m0(rp8.D0(str).toString(), "@");
                int iCharCount = 0;
                while (true) {
                    if (iCharCount >= strM0.length()) {
                        upperCase = "?";
                        break;
                    }
                    int iCodePointAt = strM0.codePointAt(iCharCount);
                    if (Character.isLetterOrDigit(iCodePointAt)) {
                        char[] chars = Character.toChars(iCodePointAt);
                        chars.getClass();
                        String str2 = new String(chars);
                        Locale locale = Locale.ROOT;
                        locale.getClass();
                        upperCase = str2.toUpperCase(locale);
                        upperCase.getClass();
                        break;
                    }
                    iCharCount += Character.charCount(iCodePointAt);
                }
                objP2 = upperCase;
                b33Var.k0(objP2);
            }
            String str3 = (String) objP2;
            float fW0 = ((r02) b33Var.k(jg1.i)).w0();
            il5 il5Var = il5.b;
            float f = b;
            ll5 ll5VarM = l68.m(il5Var, f);
            fk7 fk7Var = hk7.a;
            ll5 ll5VarU = y32.U(b33Var, bi1.h(rr5.B(ll5VarM, fk7Var), j, oz.z));
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarU);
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
            z69.b(str3, null, a19.c(j), 0L, null, 0L, null, 0L, 0, false, 1, 0, b89.a(((dh9) b33Var.k(i89.b)).b, 0L, hk8.m(4294967296L, (0.38f * f) / fW0), null, null, null, null, 0L, null, 0, hk8.m(4294967296L, (0.46f * f) / fW0), null, 0, 16646141), b33Var, 0, 24576, 114682);
            b33Var = b33Var;
            if (vw6Var.b != null) {
                b33Var.b0(1119514597);
                gf8.D(vw6Var.b, l68.m(il5Var, f), 0.0f, fk7Var, b33Var, 48, 4);
                z = false;
            } else {
                z = false;
                b33Var.b0(345277567);
            }
            b33Var.q(z);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new gk5(vw6Var, i, (byte) 8);
        }
    }

    public static final void c(gy6 gy6Var, ky6 ky6Var, NumberFormat numberFormat, lf1 lf1Var, int i) {
        ky6 ky6Var2;
        long j;
        String strH;
        Resources resources;
        int i2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1181296974);
        int i3 = i | (b33Var.g(gy6Var) ? 4 : 2) | (b33Var.e(ky6Var.ordinal()) ? 32 : 16) | (b33Var.i(numberFormat) ? 256 : 128);
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            gy6Var.getClass();
            ky6Var.getClass();
            int iOrdinal = ky6Var.ordinal();
            if (iOrdinal == 0) {
                j = gy6Var.d;
            } else if (iOrdinal == 1) {
                j = gy6Var.e;
            } else {
                if (iOrdinal != 2) {
                    k91.d();
                    return;
                }
                j = gy6Var.f;
            }
            long j2 = j;
            int iC = (int) v62.C(j2, 0L, 2147483647L);
            int iOrdinal2 = ky6Var.ordinal();
            if (iOrdinal2 == 0) {
                strH = um2.h(b33Var, 1355033656, R.string.profile_b57_month, b33Var, false);
            } else if (iOrdinal2 == 1) {
                strH = um2.h(b33Var, 1355036409, R.string.profile_stat_total, b33Var, false);
            } else {
                if (iOrdinal2 != 2) {
                    throw yf9.c(b33Var, 1355032166, false);
                }
                strH = um2.h(b33Var, 1355039193, R.string.profile_stat_plays, b33Var, false);
            }
            String str = strH;
            ky6Var2 = ky6Var;
            if (ky6Var2 == ky6.Z) {
                b33Var.b0(1355042627);
                resources = (Resources) b33Var.k(ch.c);
                i2 = R.plurals.profile_unit_times;
            } else {
                b33Var.b0(1355044517);
                resources = (Resources) b33Var.k(ch.c);
                i2 = R.plurals.profile_unit_minutes;
            }
            String quantityString = resources.getQuantityString(i2, iC);
            b33Var.q(false);
            boolean zF = b33Var.f(j2) | b33Var.g(numberFormat);
            Object objP = b33Var.P();
            if (zF || objP == kf1.a) {
                objP = numberFormat.format(j2);
                b33Var.k0(objP);
            }
            String str2 = (String) objP;
            y32.f(str, null, str + ", " + str2 + " " + quantityString, rw.Y(39892187, new wn1(str2, quantityString), b33Var), b33Var, 3120);
        } else {
            ky6Var2 = ky6Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new hx4((byte) 14, i, (Object) gy6Var, (Object) ky6Var2, (Object) numberFormat);
        }
    }

    public static final void d(py6 py6Var, String str, f13 f13Var, List list, lf1 lf1Var, int i) {
        List list2;
        int i2;
        il5 il5Var;
        k76 k76Var;
        do3 do3Var;
        int i3;
        String str2 = py6Var.e;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-649201918);
        int i4 = i | (b33Var.g(py6Var) ? 4 : 2) | (b33Var.g(str) ? 32 : 16) | (b33Var.i(f13Var) ? 256 : 128) | (b33Var.g(list) ? 2048 : 1024);
        if (b33Var.S(i4 & 1, (i4 & 1171) != 1170)) {
            k76 k76Var2 = (k76) b33Var.k(i89.a);
            il5 il5Var2 = il5.b;
            ll5 ll5VarF = l68.f(il5Var2, 1.0f);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarF);
            ff1.l.getClass();
            b33Var.e0();
            boolean z = b33Var.T;
            do3 do3Var2 = p74.W0;
            if (z) {
                b33Var.l(do3Var2);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, b85VarC);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            ll5 ll5VarI0 = rr5.i0(l68.f(il5Var2, 1.0f), 24.0f, 36.0f, 24.0f, 24.0f);
            ka1 ka1VarA = ia1.a(rw.e, t.w0, b33Var, 48);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarI0);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var2);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, ka1VarA);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            String str3 = py6Var.d;
            long j = py6Var.f;
            int i5 = (i4 >> 3) & 14;
            vm9.a(str, str3, 96.0f, y32.U(b33Var, il5Var2), py6Var.a, null, b33Var, i5 | 384, 32);
            d6.j(b33Var, l68.h(il5Var2, 14.0f));
            b89 b89VarA = b89.a(y32.X(b33Var), k76Var2.e, 0L, null, null, null, null, 0L, null, 3, 0L, null, 0, 16744446);
            ll5 ll5VarF2 = l68.f(il5Var2, 1.0f);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = new vq6((byte) 25);
                b33Var.k0(objP);
            }
            k75.b(str, nw7.b(ll5VarF2, false, (h13) objP), b89VarA, 2, false, 2, 0, d, b33Var, i5 | 1597440, 424);
            b33Var = b33Var;
            String str4 = py6Var.c;
            if (str4 == null) {
                b33Var.b0(1055280358);
                b33Var.q(false);
                k76Var = k76Var2;
                il5Var = il5Var2;
                i2 = i4;
                do3Var = do3Var2;
            } else {
                fo0.C(2.0f, 1055280359, b33Var, b33Var, il5Var2);
                i2 = i4;
                il5Var = il5Var2;
                k76Var = k76Var2;
                do3Var = do3Var2;
                z69.b("@".concat(str4), null, k76Var2.f, 0L, null, 0L, null, 0L, 2, false, 1, 0, y32.W(b33Var), b33Var, 0, 24960, 110586);
                b33Var = b33Var;
                b33Var.q(false);
            }
            boolean z2 = j > 0;
            if (tt3.o0(str2, "admin") || z2) {
                fo0.C(10.0f, 1055565838, b33Var, b33Var, il5Var);
                el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
                int iHashCode3 = Long.hashCode(b33Var.U);
                sb6 sb6VarM3 = b33Var.m();
                ll5 ll5VarB3 = bi1.B(b33Var, il5Var);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var, el7VarA);
                nl8.B(b33Var, ne1Var2, sb6VarM3);
                fo0.t(iHashCode3, b33Var, ne1Var3, b33Var);
                nl8.B(b33Var, ne1Var4, ll5VarB3);
                if (tt3.o0(str2, "admin")) {
                    b33Var.b0(-475035767);
                    a(0, b33Var);
                } else {
                    b33Var.b0(-1841195355);
                }
                b33Var.q(false);
                if (tt3.o0(str2, "admin") && z2) {
                    fo0.s(8.0f, -475033863, b33Var, b33Var, il5Var);
                } else {
                    b33Var.b0(-1841120955);
                }
                b33Var.q(false);
                if (z2) {
                    b33Var.b0(-1841051918);
                    Locale locale = ((Configuration) b33Var.k(ch.a)).getLocales().get(0);
                    boolean zF = b33Var.f(j) | b33Var.g(locale);
                    Object objP2 = b33Var.P();
                    if (zF || objP2 == zh0Var) {
                        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
                        zoneIdSystemDefault.getClass();
                        locale.getClass();
                        LocalDate localDate = Instant.ofEpochMilli(j).atZone(zoneIdSystemDefault).toLocalDate();
                        String displayName = localDate.getMonth().getDisplayName(TextStyle.FULL_STANDALONE, locale);
                        displayName.getClass();
                        int i6 = 0;
                        while (true) {
                            if (i6 >= displayName.length()) {
                                displayName = localDate.getMonth().getDisplayName(TextStyle.FULL, locale);
                                break;
                            } else if (!Character.isDigit(displayName.charAt(i6))) {
                                break;
                            } else {
                                i6++;
                            }
                        }
                        displayName.getClass();
                        if (displayName.length() > 0) {
                            displayName = ((Object) y76.V(displayName.charAt(0), locale)) + displayName.substring(1);
                        }
                        objP2 = displayName + " " + localDate.getYear();
                        b33Var.k0(objP2);
                    }
                    b33 b33Var2 = b33Var;
                    z69.b(un9.j(R.string.profile_joined, new Object[]{(String) objP2}, b33Var), null, k76Var.g, 0L, null, 0L, null, 0L, 2, false, 1, 0, y32.V(b33Var), b33Var2, 0, 24960, 110586);
                    b33Var = b33Var2;
                    b33Var.q(false);
                } else {
                    b33Var.b0(-1840704315);
                    b33Var.q(false);
                }
                b33Var.q(true);
                b33Var.q(false);
            } else {
                b33Var.b0(1056232772);
                b33Var.q(false);
            }
            if (f13Var != null) {
                fo0.C(16.0f, 1056270003, b33Var, b33Var, il5Var);
                i3 = i2;
                y32.h(un9.i(R.string.profile_edit, b33Var), false, f13Var, b33Var, i3 & 896, 2);
                b33Var.q(false);
            } else {
                i3 = i2;
                b33Var.b0(1056409348);
                b33Var.q(false);
            }
            b33Var.q(true);
            if (list.isEmpty()) {
                list2 = list;
                b33Var.b0(111662586);
            } else {
                b33Var.b0(1250525311);
                list2 = list;
                e(list2, rr5.j0(pe0.a.a(il5Var, t.l0), 0.0f, 14.0f, 14.0f, 0.0f, 9), b33Var, (i3 >> 9) & 14);
            }
            b33Var.q(false);
            b33Var.q(true);
        } else {
            list2 = list;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new kq6(py6Var, str, f13Var, list2, i);
        }
    }

    public static final void e(List list, ll5 ll5Var, lf1 lf1Var, int i) {
        int i2;
        byte b2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(2125492120);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? b33Var.g(list) : b33Var.i(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var.g(ll5Var) ? 32 : 16;
        }
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            Object objP = b33Var.P();
            Object obj = kf1.a;
            if (objP == obj) {
                objP = n62.N(Boolean.FALSE);
                b33Var.k0(objP);
            }
            zq5 zq5Var = (zq5) objP;
            Object objP2 = b33Var.P();
            if (objP2 == obj) {
                objP2 = fo0.h(b33Var);
            }
            aq5 aq5Var = (aq5) objP2;
            String strI = un9.i(R.string.library_more, b33Var);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5Var);
            ff1.l.getClass();
            b33Var.e0();
            boolean z = b33Var.T;
            do3 do3Var = p74.W0;
            if (z) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, b85VarC);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            il5 il5Var = il5.b;
            ll5 ll5VarN = k02.N(l68.m(il5Var, 34.0f), aq5Var, 0.9f, 0.84f, b33Var, 3510, 0);
            fk7 fk7Var = hk7.a;
            ll5 ll5VarB2 = rr5.B(t32.o(ll5VarN, fk7Var, b33Var, 0), fk7Var);
            zi7 zi7Var = new zi7(0);
            Object objP3 = b33Var.P();
            if (objP3 == obj) {
                objP3 = new o56(zq5Var, (byte) 24);
                b33Var.k0(objP3);
            }
            ll5 ll5VarY = eh9.Y(ll5VarB2, aq5Var, null, false, null, zi7Var, (f13) objP3, 12);
            boolean zG = b33Var.g(strI);
            Object objP4 = b33Var.P();
            if (zG || objP4 == obj) {
                objP4 = new sj6(strI, (byte) 18);
                b33Var.k0(objP4);
            }
            ll5 ll5VarB3 = nw7.b(ll5VarY, false, (h13) objP4);
            b85 b85VarC2 = de0.c(t.n0, false);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB4 = bi1.B(b33Var, ll5VarB3);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, b85VarC2);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB4);
            e86 e86Var = di3.a;
            fi3.a(wl1.f(null, "more_horiz"), null, l68.m(il5Var, 20.0f), k76Var.e, b33Var, 432, 0);
            b33Var = b33Var;
            b33Var.q(true);
            boolean zBooleanValue = ((Boolean) zq5Var.getValue()).booleanValue();
            Object objP5 = b33Var.P();
            if (objP5 == obj) {
                objP5 = new o56(zq5Var, (byte) 25);
                b33Var.k0(objP5);
            }
            qv3.e(zBooleanValue, (f13) objP5, 0.0f, rw.Y(1589256217, new vh2(list, zq5Var), b33Var), b33Var, 3120);
            b2 = 1;
            b33Var.q(true);
        } else {
            b2 = 1;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new gv3(list, ll5Var, i, b2);
        }
    }

    public static final void f(String str, String str2, f13 f13Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1714025716);
        int i2 = i | (b33Var.g(str) ? 4 : 2);
        if ((i & 48) == 0) {
            i2 |= b33Var.g(str2) ? 32 : 16;
        }
        int i3 = i2;
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            il5 il5Var = il5.b;
            ll5 ll5VarG0 = rr5.g0(l68.j(l68.f(il5Var, 1.0f), 240.0f, 0.0f, 2), 32.0f, 28.0f);
            ka1 ka1VarA = ia1.a(rw.g, t.w0, b33Var, 54);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarG0);
            ff1.l.getClass();
            b33Var.e0();
            boolean z = b33Var.T;
            do3 do3Var = p74.W0;
            if (z) {
                b33Var.l(do3Var);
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
            ll5 ll5VarH = bi1.h(rr5.B(l68.m(il5Var, 64.0f), hk7.a), k76Var.t, oz.z);
            b85 b85VarC = de0.c(t.n0, false);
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
            e86 e86Var = di3.a;
            fi3.a(wl1.f(null, "user"), null, l68.m(il5Var, 32.0f), k76Var.g, b33Var, 432, 0);
            wl1.v(b33Var, true, il5Var, 14.0f, b33Var);
            z69.b(str, null, k76Var.f, 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, ((dh9) b33Var.k(i89.b)).d, b33Var, i3 & 14, 0, 130042);
            b33Var = b33Var;
            if (str2 != null) {
                fo0.C(14.0f, -605413552, b33Var, b33Var, il5Var);
                y32.h(str2, false, f13Var, b33Var, ((i3 >> 3) & 14) | 384, 2);
                b33Var.q(false);
            } else {
                b33Var.b0(-605313608);
                b33Var.q(false);
            }
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new yb3(str, str2, f13Var, i, (byte) 1);
        }
    }

    public static final void g(h07 h07Var, f13 f13Var, f13 f13Var2, f13 f13Var3, lf1 lf1Var, int i) {
        f13 f13Var4;
        boolean z;
        f13 f13Var5;
        py6 py6Var;
        boolean z2;
        Object obj;
        zf2 zf2VarC;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1582943998);
        int i2 = i | (b33Var.g(h07Var) ? 4 : 2) | (b33Var.i(f13Var) ? 256 : 128) | (b33Var.i(f13Var2) ? 2048 : 1024) | (b33Var.i(f13Var3) ? 16384 : 8192);
        if (b33Var.S(i2 & 1, (i2 & 9363) != 9362)) {
            zq5 zq5VarN = m52.n(fb8.d, b33Var);
            hb8 hb8Var = (hb8) zq5VarN.getValue();
            String str = hb8Var != null ? hb8Var.a : null;
            hb8 hb8Var2 = (hb8) zq5VarN.getValue();
            boolean z3 = hb8Var2 != null && hb8Var2.a();
            zt5 zt5Var = (zt5) b33Var.k(cu5.a);
            py6 py6Var2 = h07Var.a;
            String str2 = py6Var2.a;
            String str3 = py6Var2.c;
            boolean zO0 = tt3.o0(str, str2);
            String str4 = py6Var2.b;
            if (rp8.e0(str4)) {
                str4 = str3 == null ? "" : str3;
            }
            String str5 = str3 == null ? str4 : str3;
            Object objP = b33Var.P();
            Object obj2 = kf1.a;
            if (objP == obj2) {
                objP = n62.N(Boolean.FALSE);
                b33Var.k0(objP);
            }
            zq5 zq5Var = (zq5) objP;
            Object objP2 = b33Var.P();
            if (objP2 == obj2) {
                objP2 = n62.N(Boolean.FALSE);
                b33Var.k0(objP2);
            }
            zq5 zq5Var2 = (zq5) objP2;
            tk7 tk7Var = (zt5Var == null || (zf2VarC = zt5Var.c()) == null) ? null : zf2VarC.a;
            pk7 pk7Var = tk7Var instanceof pk7 ? (pk7) tk7Var : null;
            boolean zO02 = tt3.o0(pk7Var != null ? pk7Var.a : null, "auvalys_profile");
            if (!zO0 || zt5Var == null || zO02) {
                b33Var.b0(1257418244);
                b33Var.q(false);
                f13Var4 = null;
            } else {
                b33Var.b0(1257273040);
                boolean zI = ((i2 & 896) == 256) | b33Var.i(zt5Var);
                Object objP3 = b33Var.P();
                if (zI || objP3 == obj2) {
                    objP3 = new iq(f13Var, zt5Var);
                    b33Var.k0(objP3);
                }
                b33Var.q(false);
                f13Var4 = (f13) objP3;
            }
            boolean z4 = (zO0 || f13Var3 == null || !z3 || py6Var2.d == null) ? false : true;
            String strJ = un9.j(R.string.profile_block, new Object[]{str5}, b33Var);
            String strI = un9.i(R.string.profile_remove_photo, b33Var);
            boolean zH = b33Var.h(zO0) | b33Var.h(z4) | b33Var.h(f13Var2 != null) | b33Var.g(strJ) | b33Var.g(strI);
            boolean z5 = z4;
            Object objP4 = b33Var.P();
            if (zH || objP4 == obj2) {
                jk4 jk4VarI = r55.I();
                if (zO0 || f13Var2 == null) {
                    z = zO0;
                    f13Var5 = f13Var4;
                    py6Var = py6Var2;
                } else {
                    e86 e86Var = di3.a;
                    z = zO0;
                    f13Var5 = f13Var4;
                    py6Var = py6Var2;
                    jk4VarI.add(new pg5(strJ, wl1.f(null, "hand"), new o56(zq5Var, (byte) 20)));
                }
                if (z5) {
                    e86 e86Var2 = di3.a;
                    jk4VarI.add(new pg5(strI, wl1.f(null, "hide_image"), new o56(zq5Var2, (byte) 21)));
                }
                objP4 = r55.A(jk4VarI);
                b33Var.k0(objP4);
            } else {
                z = zO0;
                f13Var5 = f13Var4;
                py6Var = py6Var2;
            }
            List list = (List) objP4;
            ll5 ll5VarJ0 = rr5.j0(l68.f(il5.b, 1.0f), 0.0f, 0.0f, 0.0f, 28.0f, 7);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarJ0);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, ka1VarA);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            d(py6Var, str4, f13Var5, list, b33Var, 0);
            l(h07Var.b, z, b33Var, 0);
            b33Var.q(true);
            if (!((Boolean) zq5Var.getValue()).booleanValue() || f13Var2 == null) {
                z2 = false;
                obj = obj2;
                b33Var.b0(1258625632);
                b33Var.q(false);
            } else {
                b33Var.b0(1258220865);
                String strJ2 = un9.j(R.string.profile_block_question, new Object[]{str5}, b33Var);
                String strI2 = un9.i(R.string.profile_block_message, b33Var);
                String strI3 = un9.i(R.string.profile_block_confirm, b33Var);
                boolean z6 = ((i2 & 896) == 256) | ((i2 & 7168) == 2048);
                Object objP5 = b33Var.P();
                if (z6 || objP5 == obj2) {
                    objP5 = new az3(f13Var2, f13Var, (byte) 8);
                    b33Var.k0(objP5);
                }
                f13 f13Var6 = (f13) objP5;
                Object objP6 = b33Var.P();
                if (objP6 == obj2) {
                    objP6 = new o56(zq5Var, (byte) 22);
                    b33Var.k0(objP6);
                }
                f13 f13Var7 = (f13) objP6;
                z2 = false;
                obj = obj2;
                s22.d(strJ2, strI2, f13Var6, f13Var7, strI3, null, true, b33Var, 1575936, 160);
                b33Var = b33Var;
                b33Var.q(false);
            }
            if (!((Boolean) zq5Var2.getValue()).booleanValue() || f13Var3 == null) {
                b33Var.b0(1259011520);
                b33Var.q(z2);
            } else {
                b33Var.b0(1258693243);
                String strJ3 = un9.j(R.string.profile_remove_photo_question, new Object[]{str5}, b33Var);
                String strI4 = un9.i(R.string.profile_remove_confirm, b33Var);
                Object objP7 = b33Var.P();
                if (objP7 == obj) {
                    objP7 = new o56(zq5Var2, (byte) 23);
                    b33Var.k0(objP7);
                }
                b33 b33Var2 = b33Var;
                s22.d(strJ3, null, f13Var3, (f13) objP7, strI4, null, true, b33Var2, ((i2 >> 6) & 896) | 1575984, 160);
                b33Var = b33Var2;
                b33Var.q(z2);
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new kq6((byte) 5, i, (Object) h07Var, (Object) f13Var, (Object) f13Var2, (Object) f13Var3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void h(bq bqVar, String str, f13 f13Var, f13 f13Var2, f13 f13Var3, lf1 lf1Var, int i, int i2) {
        int i3;
        f13 f13Var4;
        int i4;
        f13 f13Var5;
        int i5;
        b33 b33Var;
        f13 f13Var6;
        f13 f13Var7;
        zb7 zb7VarU;
        h07 h07Var;
        Object l04Var;
        zq5 zq5Var;
        bqVar.getClass();
        str.getClass();
        f13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(614220209);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? b33Var2.g(bqVar) : b33Var2.i(bqVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= b33Var2.g(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= b33Var2.i(f13Var) ? 256 : 128;
        }
        int i6 = i2 & 8;
        if (i6 != 0) {
            i3 |= 3072;
        } else {
            if ((i & 3072) == 0) {
                f13Var4 = f13Var2;
                i3 |= b33Var2.i(f13Var4) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    f13Var5 = f13Var3;
                    i3 |= b33Var2.i(f13Var5) ? 16384 : 8192;
                }
                i5 = i3;
                if (b33Var2.S(i5 & 1, (i5 & 9363) != 9362)) {
                    if (i6 != 0) {
                        f13Var4 = null;
                    }
                    if (i4 != 0) {
                        f13Var5 = null;
                    }
                    Object objP = b33Var2.P();
                    zh0 zh0Var = kf1.a;
                    if (objP == zh0Var) {
                        objP = fo0.i(0, b33Var2);
                    }
                    b86 b86Var = (b86) objP;
                    int i7 = i5 & 112;
                    boolean z = i7 == 32;
                    Object objP2 = b33Var2.P();
                    if (z || objP2 == zh0Var) {
                        vn vnVar = sw6.b;
                        synchronized (vnVar) {
                            mw6 mw6Var = (mw6) vnVar.get(str);
                            if (mw6Var == null) {
                                h07Var = null;
                            } else {
                                if (System.currentTimeMillis() - mw6Var.b >= 120000) {
                                    mw6Var = null;
                                }
                                if (mw6Var != null) {
                                    h07Var = mw6Var.a;
                                }
                            }
                        }
                        objP2 = n62.N(h07Var != null ? new fx6(h07Var) : ex6.a);
                        b33Var2.k0(objP2);
                    }
                    zq5 zq5Var2 = (zq5) objP2;
                    Integer numValueOf = Integer.valueOf(b86Var.h());
                    boolean zG = ((i5 & 14) == 4 || ((i5 & 8) != 0 && b33Var2.i(bqVar))) | b33Var2.g(zq5Var2) | (i7 == 32);
                    Object objP3 = b33Var2.P();
                    if (zG || objP3 == zh0Var) {
                        zq5Var = zq5Var2;
                        l04Var = new l04(bqVar, str, zq5Var, null, (byte) 1);
                        b33Var2.k0(l04Var);
                    } else {
                        l04Var = objP3;
                        zq5Var = zq5Var2;
                    }
                    mj7.X(str, numValueOf, (v13) l04Var, b33Var2);
                    zq5 zq5Var3 = zq5Var;
                    f13 f13Var8 = f13Var4;
                    f13 f13Var9 = f13Var5;
                    b33Var = b33Var2;
                    w02.d(f13Var, false, false, false, 0.0f, 0.0f, true, rw.Y(2034657211, new sz7(f13Var, f13Var8, f13Var9, zq5Var3, b86Var, str), b33Var2), b33Var, ((i5 >> 6) & 14) | 14155776, 62);
                    f13Var6 = f13Var8;
                    f13Var7 = f13Var9;
                } else {
                    b33Var = b33Var2;
                    b33Var.V();
                    f13Var6 = f13Var4;
                    f13Var7 = f13Var5;
                }
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    zb7VarU.d = new nm(bqVar, str, f13Var, f13Var6, f13Var7, i, i2);
                    return;
                }
                return;
            }
            i3 |= 24576;
            f13Var5 = f13Var3;
            i5 = i3;
            if (b33Var2.S(i5 & 1, (i5 & 9363) != 9362)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU != null) {
            }
        }
        f13Var4 = f13Var2;
        i4 = i2 & 16;
        if (i4 != 0) {
        }
        f13Var5 = f13Var3;
        i5 = i3;
        if (b33Var2.S(i5 & 1, (i5 & 9363) != 9362)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
        }
    }

    public static final void i(String str, hl3 hl3Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(771000535);
        int i2 = (b33Var.g(str) ? 4 : 2) | i | (b33Var.g(hl3Var) ? 32 : 16);
        byte b2 = 13;
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            y32.c(k76Var.t, null, 0.0f, rw.Y(1182034505, new hx4(k76Var, hl3Var, str, b2), b33Var), b33Var, 3072, 6);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new kl6(str, hl3Var, i, b2);
        }
    }

    public static final void j(String str, boolean z, lf1 lf1Var, int i) {
        b33 b33Var;
        byte b2;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(715883129);
        int i2 = i | (b33Var2.g(str) ? 4 : 2) | (b33Var2.h(z) ? 32 : 16);
        if (b33Var2.S(i2 & 1, (i2 & 19) != 18)) {
            k76 k76Var = (k76) b33Var2.k(i89.a);
            il5 il5Var = il5.b;
            ll5 ll5VarI0 = rr5.i0(l68.f(il5Var, 1.0f), 20.0f, z ? 0.0f : ix6.b, 20.0f, 8.0f);
            el7 el7VarA = cl7.a(rw.c, t.u0, b33Var2, 48);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5VarI0);
            ff1.l.getClass();
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(p74.W0);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, t.O0, el7VarA);
            nl8.B(b33Var2, t.N0, sb6VarM);
            nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var2);
            nl8.B(b33Var2, t.M0, ll5VarB);
            b89 b89VarA = b89.a(((dh9) b33Var2.k(i89.b)).b, 0L, hk8.h(19), null, null, null, null, hk8.g(-0.3d), null, 0, hk8.h(24), null, 0, 16646013);
            long j = k76Var.e;
            e84 e84Var = new e84(1.0f, true);
            Object objP = b33Var2.P();
            if (objP == kf1.a) {
                objP = new vq6((byte) 28);
                b33Var2.k0(objP);
            }
            z69.b(str, nw7.b(e84Var, false, (h13) objP), j, 0L, null, 0L, null, 0L, 0, false, 2, 0, b89VarA, b33Var2, i2 & 14, 24576, 114680);
            z69.b(fo0.n(12.0f, R.string.profile_period, b33Var2, b33Var2, il5Var), rr5.j0(il5Var, 0.0f, 0.0f, 0.0f, 2.0f, 7), k76Var.f, 0L, null, 0L, null, 0L, 0, false, 1, 0, y32.V(b33Var2), b33Var2, 48, 24576, 114680);
            b33Var = b33Var2;
            b2 = 1;
            b33Var.q(true);
        } else {
            b33Var = b33Var2;
            b2 = 1;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ub3(str, z, i, b2);
        }
    }

    public static final void k(int i, sx6 sx6Var, f13 f13Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(506189262);
        int i3 = i2 | (b33Var.e(i) ? 4 : 2) | (b33Var.g(sx6Var) ? 32 : 16) | (b33Var.i(f13Var) ? 256 : 128);
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = fo0.h(b33Var);
            }
            aq5 aq5Var = (aq5) objP;
            boolean zG = b33Var.g(sx6Var.c);
            Object objP2 = b33Var.P();
            if (zG || objP2 == zh0Var) {
                objP2 = i81.Q0(sx6Var.c, ", ", null, null, null, 62);
                b33Var.k0(objP2);
            }
            String str = (String) objP2;
            il5 il5Var = il5.b;
            ll5 ll5VarI0 = rr5.i0(l68.j(eh9.Y(cw3.e(l68.f(il5Var, 1.0f), aq5Var, b33Var, 54), aq5Var, null, false, null, new zi7(0), f13Var, 12), 64.0f, 0.0f, 2), 12.0f, 8.0f, 16.0f, 8.0f);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarI0);
            ff1.l.getClass();
            b33Var.e0();
            boolean z = b33Var.T;
            do3 do3Var = p74.W0;
            if (z) {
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
            String strValueOf = String.valueOf(i);
            rb2 rb2Var = i89.b;
            z69.b(strValueOf, l68.o(il5Var, 24.0f), k76Var.f, 0L, null, 0L, new k39(3), 0L, 0, false, 1, 0, b89.a(((dh9) b33Var.k(rb2Var)).i, 0L, hk8.h(15), null, null, null, "tnum", 0L, null, 0, 0L, null, 0, 16777149), b33Var, 48, 24576, 113656);
            d6.j(b33Var, l68.o(il5Var, 10.0f));
            ll5 ll5VarM = l68.m(il5Var, 48.0f);
            long j = k76Var.c;
            fk7 fk7Var = a;
            ll5 ll5VarH = bi1.h(ll5VarM, j, fk7Var);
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
            gf8.D(sx6Var.d, l68.m(il5Var, 48.0f), 0.0f, fk7Var, b33Var, 3120, 4);
            b33Var.q(true);
            d6.j(b33Var, l68.o(il5Var, 12.0f));
            e84 e84Var = new e84(1.0f, true);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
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
            z69.b(sx6Var.b, null, k76Var.e, 0L, null, 0L, null, 0L, 2, false, 2, 0, ((dh9) b33Var.k(rb2Var)).c, b33Var, 0, 24960, 110586);
            b33Var = b33Var;
            if (str.length() > 0) {
                b33Var.b0(-1276571427);
                z69.b(str, null, k76Var.f, 0L, null, 0L, null, 0L, 2, false, 1, 0, y32.V(b33Var), b33Var, 0, 24960, 110586);
                b33Var = b33Var;
                b33Var.q(false);
            } else {
                b33Var.b0(-1276448946);
                b33Var.q(false);
            }
            b33Var.q(true);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new r(i, (Object) sx6Var, f13Var, i2, (byte) 23);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void l(gy6 gy6Var, boolean z, lf1 lf1Var, int i) {
        my6 my6Var;
        my6 my6Var2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(667922871);
        int i2 = (b33Var.g(gy6Var) ? 4 : 2) | i | (b33Var.h(z) ? 32 : 16);
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            int i3 = i2 & 14;
            boolean z2 = i3 == 4;
            Object objP = b33Var.P();
            if (z2 || objP == kf1.a) {
                my6 my6Var3 = my6.Z;
                if (gy6Var == null) {
                    objP = new ly6(my6Var3, ge2.X, false, false, jy6.Y);
                } else {
                    long j = gy6Var.d;
                    if (gy6Var.a > 0) {
                        my6Var2 = my6.X;
                    } else if (gy6Var.b > 0) {
                        my6Var2 = my6.Y;
                    } else {
                        my6Var = my6Var3;
                        jk4 jk4Var = new jk4(3);
                        if (j > 0) {
                            jk4Var.add(ky6.X);
                        }
                        if (gy6Var.e > j) {
                            jk4Var.add(ky6.Y);
                        }
                        if (gy6Var.f > 0) {
                            jk4Var.add(ky6.Z);
                        }
                        jk4 jk4VarA = r55.A(jk4Var);
                        boolean zIsEmpty = gy6Var.g.isEmpty();
                        boolean z3 = !zIsEmpty;
                        boolean zIsEmpty2 = gy6Var.h.isEmpty();
                        objP = new ly6(my6Var, jk4VarA, z3, !zIsEmpty2, !(my6Var != my6Var3 && jk4VarA.isEmpty() && zIsEmpty && zIsEmpty2) ? jy6.Z : jy6.X);
                    }
                    my6Var = my6Var2;
                    jk4 jk4Var2 = new jk4(3);
                    if (j > 0) {
                    }
                    if (gy6Var.e > j) {
                    }
                    if (gy6Var.f > 0) {
                    }
                    jk4 jk4VarA2 = r55.A(jk4Var2);
                    boolean zIsEmpty3 = gy6Var.g.isEmpty();
                    boolean z32 = !zIsEmpty3;
                    boolean zIsEmpty22 = gy6Var.h.isEmpty();
                    if (my6Var != my6Var3) {
                        objP = new ly6(my6Var, jk4VarA2, z32, !zIsEmpty22, !(my6Var != my6Var3 && jk4VarA2.isEmpty() && zIsEmpty3 && zIsEmpty22) ? jy6.Z : jy6.X);
                    }
                }
                b33Var.k0(objP);
            }
            ly6 ly6Var = (ly6) objP;
            int iOrdinal = ly6Var.e.ordinal();
            if (iOrdinal == 0) {
                b33Var.b0(1923767416);
                if (gy6Var != null) {
                    b33Var.b0(1923767881);
                    m(gy6Var, ly6Var, b33Var, i3);
                } else {
                    b33Var.b0(-492720533);
                }
                b33Var.q(false);
                b33Var.q(false);
            } else if (iOrdinal == 1) {
                b33Var.b0(1923757325);
                String strI = un9.i(z ? R.string.profile_stats_hidden_own : R.string.profile_stats_hidden, b33Var);
                e86 e86Var = di3.a;
                i(strI, di3.a("lock", new qy(null, (byte) 0)), b33Var, 0);
                b33Var.q(false);
            } else {
                if (iOrdinal != 2) {
                    throw yf9.c(b33Var, 1923755735, false);
                }
                b33Var.b0(1923762540);
                String strI2 = un9.i(z ? R.string.profile_stats_empty_own : R.string.profile_stats_empty, b33Var);
                e86 e86Var2 = di3.a;
                i(strI2, di3.a("flame", new qy(null, (byte) 0)), b33Var, 0);
                b33Var.q(false);
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new lh(gy6Var, z, i, (byte) 9);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void m(gy6 gy6Var, ly6 ly6Var, lf1 lf1Var, int i) {
        byte b2;
        b33 b33Var;
        boolean z;
        int i2;
        boolean z2;
        Object obj;
        int i3;
        int i4;
        boolean z3;
        gy6 gy6Var2 = gy6Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(642530201);
        int i5 = i | (b33Var2.g(gy6Var2) ? 4 : 2) | (b33Var2.g(ly6Var) ? 32 : 16);
        byte b3 = 12;
        if (b33Var2.S(i5 & 1, (i5 & 19) != 18)) {
            k76 k76Var = (k76) b33Var2.k(i89.a);
            Locale locale = ((Configuration) b33Var2.k(ch.a)).getLocales().get(0);
            boolean zG = b33Var2.g(locale);
            Object objP = b33Var2.P();
            Object obj2 = kf1.a;
            Object obj3 = objP;
            if (zG || objP == obj2) {
                locale.getClass();
                NumberFormat integerInstance = NumberFormat.getIntegerInstance(locale);
                integerInstance.setGroupingUsed(true);
                b33Var2.k0(integerInstance);
                obj3 = integerInstance;
            }
            NumberFormat numberFormat = (NumberFormat) obj3;
            boolean zA = ly6Var.a();
            boolean z4 = ly6Var.c;
            if (zA) {
                b33Var2.b0(-1051783935);
                z2 = z4;
                z = true;
                i2 = 0;
                obj = obj2;
                y32.c(k76Var.t, null, 0.0f, rw.Y(-170830420, new hx4(ly6Var, gy6Var2, numberFormat, b3), b33Var2), b33Var2, 3072, 6);
                b33Var2.q(false);
            } else {
                z = true;
                i2 = 0;
                z2 = z4;
                obj = obj2;
                b33Var2.b0(-1051591735);
                b33Var2.q(false);
            }
            if (z2) {
                b33Var2.b0(-1051555403);
                j(un9.i(R.string.profile_top_songs, b33Var2), !ly6Var.a(), b33Var2, i2);
                Context context = (Context) b33Var2.k(ch.b);
                Object objP2 = b33Var2.P();
                if (objP2 == obj) {
                    objP2 = mj7.s0(b33Var2);
                    b33Var2.k0(objP2);
                }
                im1 im1Var = (im1) objP2;
                boolean zG2 = b33Var2.g(gy6Var2.g);
                Object objP3 = b33Var2.P();
                Object obj4 = objP3;
                if (zG2 || objP3 == obj) {
                    List<sx6> list = gy6Var2.g;
                    int i6 = 10;
                    ArrayList arrayList = new ArrayList(j81.r0(list, 10));
                    for (sx6 sx6Var : list) {
                        String str = sx6Var.a;
                        String str2 = sx6Var.b;
                        List list2 = sx6Var.c;
                        ArrayList arrayList2 = new ArrayList(j81.r0(list2, i6));
                        Iterator it = list2.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            } else {
                                arrayList2.add(new fv((String) it.next(), null));
                            }
                        }
                        Integer num = sx6Var.e;
                        String str3 = sx6Var.d;
                        List listY = str3 != null ? r55.Y(new e99(str3, 544, 544)) : null;
                        if (listY == null) {
                            listY = ge2.X;
                        }
                        arrayList.add(new oc9(str, str2, arrayList2, null, num, listY, false, false, null, null, false, null, null, 131016));
                        i6 = 10;
                    }
                    b33Var2.k0(arrayList);
                    obj4 = arrayList;
                }
                z3 = z;
                gy6Var2 = gy6Var;
                k76Var = k76Var;
                i3 = 4;
                obj = obj;
                i4 = 2;
                b2 = 12;
                y32.c(k76Var.t, null, c, rw.Y(-1049508907, new kq6((Object) gy6Var2, (Object) context, (Object) im1Var, obj4, (byte) 7), b33Var2), b33Var2, 3456, 2);
                b33Var2.q(false);
            } else {
                b2 = 12;
                boolean z5 = i2;
                i3 = 4;
                i4 = 2;
                z3 = z;
                b33Var2.b0(-1051074903);
                b33Var2.q(z5);
            }
            if (ly6Var.d) {
                b33Var2.b0(-1051022203);
                j(un9.i(R.string.profile_top_artists, b33Var2), (ly6Var.a() || z2) ? false : z3, b33Var2, 0);
                z46 z46VarI = rr5.i(16.0f, i4);
                ys ysVar = new ys(14.0f, z3, new qi0((byte) 6));
                if ((i5 & 14) != i3) {
                    z3 = false;
                }
                boolean zG3 = b33Var2.g(k76Var) | z3;
                Object objP4 = b33Var2.P();
                if (zG3 || objP4 == obj) {
                    objP4 = new z66(gy6Var2, k76Var, (byte) 25);
                    b33Var2.k0(objP4);
                }
                e32.c(null, null, z46VarI, ysVar, null, null, false, null, (h13) objP4, b33Var2, 24960, 491);
                b33 b33Var3 = b33Var2;
                b33Var3.q(false);
                b33Var = b33Var3;
            } else {
                b33Var2.b0(-1050095799);
                b33Var2.q(false);
                b33Var = b33Var2;
            }
        } else {
            b2 = 12;
            b33Var2.V();
            b33Var = b33Var2;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new kl6(gy6Var2, ly6Var, i, b2);
        }
    }
}
