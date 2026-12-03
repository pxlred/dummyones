package defpackage;

import android.content.Context;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class vm9 {
    public static final rb2 a = new rb2(new f79((byte) 23), (byte) 1);

    /* JADX WARN: Removed duplicated region for block: B:152:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:159:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(String str, String str2, float f, ll5 ll5Var, String str3, p81 p81Var, lf1 lf1Var, int i, int i2) {
        String str4;
        int i3;
        String str5;
        int i4;
        String str6;
        int i5;
        p81 p81Var2;
        b33 b33Var;
        ll5 ll5Var2;
        String str7;
        p81 p81Var3;
        zb7 zb7VarU;
        Object upperCase;
        Object objB;
        str.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(652126867);
        if ((i & 6) == 0) {
            str4 = str;
            i3 = (b33Var2.g(str4) ? 4 : 2) | i;
        } else {
            str4 = str;
            i3 = i;
        }
        if ((i & 48) == 0) {
            str5 = str2;
            i3 |= b33Var2.g(str5) ? 32 : 16;
        } else {
            str5 = str2;
        }
        if ((i & 384) == 0) {
            i3 |= b33Var2.d(f) ? 256 : 128;
        }
        int i6 = i2 & 8;
        if (i6 != 0) {
            i3 |= 3072;
        } else {
            if ((i & 3072) == 0) {
                i3 |= b33Var2.g(ll5Var) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 == 0) {
                i3 |= 24576;
            } else {
                if ((i & 24576) == 0) {
                    str6 = str3;
                    i3 |= b33Var2.g(str6) ? 16384 : 8192;
                }
                i5 = i2 & 32;
                if (i5 == 0) {
                    if ((196608 & i) == 0) {
                        p81Var2 = p81Var;
                        i3 |= b33Var2.g(p81Var2) ? 131072 : 65536;
                    }
                    if (b33Var2.S(i3 & 1, (74899 & i3) == 74898)) {
                        b33Var = b33Var2;
                        b33Var.V();
                        ll5Var2 = ll5Var;
                        str7 = str6;
                        p81Var3 = p81Var2;
                    } else {
                        ll5 ll5Var3 = i6 != 0 ? il5.b : ll5Var;
                        String str8 = i4 != 0 ? null : str6;
                        p81 p81Var4 = i5 == 0 ? p81Var2 : null;
                        boolean z = (i3 & 112) == 32;
                        Object objP = b33Var2.P();
                        Object obj = kf1.a;
                        if (z || objP == obj) {
                            objP = rw.C(str5);
                            b33Var2.k0(objP);
                        }
                        Object obj2 = (String) objP;
                        boolean z2 = (57344 & i3) == 16384;
                        int i7 = i3 & 14;
                        boolean z3 = z2 | (i7 == 4);
                        Object objP2 = b33Var2.P();
                        if (z3 || objP2 == obj) {
                            List list = a19.a;
                            String str9 = str8 == null ? str4 : str8;
                            int size = a19.a.size();
                            Object p81Var5 = new p81(a19.a(size <= 0 ? 0 : (str9.hashCode() & Integer.MAX_VALUE) % size));
                            b33Var2.k0(p81Var5);
                            objP2 = p81Var5;
                        }
                        long j = ((p81) objP2).a;
                        if (p81Var4 != null) {
                            j = p81Var4.a;
                        }
                        boolean z4 = i7 == 4;
                        Object objP3 = b33Var2.P();
                        if (z4 || objP3 == obj) {
                            String strM0 = rp8.m0(rp8.D0(str4).toString(), "@");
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
                                    String str10 = new String(chars);
                                    Locale locale = Locale.ROOT;
                                    locale.getClass();
                                    upperCase = str10.toUpperCase(locale);
                                    upperCase.getClass();
                                    break;
                                }
                                iCharCount += Character.charCount(iCodePointAt);
                            }
                            objP3 = upperCase;
                            b33Var2.k0(objP3);
                        }
                        String str11 = (String) objP3;
                        r02 r02Var = (r02) b33Var2.k(jg1.i);
                        ll5 ll5VarH = bi1.h(rr5.B(l68.m(ll5Var3, f), hk7.a), j, oz.z);
                        b85 b85VarC = de0.c(t.n0, false);
                        long j2 = j;
                        int iHashCode = Long.hashCode(b33Var2.U);
                        sb6 sb6VarM = b33Var2.m();
                        ll5 ll5VarB = bi1.B(b33Var2, ll5VarH);
                        ff1.l.getClass();
                        b33Var2.e0();
                        if (b33Var2.T) {
                            b33Var2.l(p74.W0);
                        } else {
                            b33Var2.n0();
                        }
                        nl8.B(b33Var2, t.O0, b85VarC);
                        nl8.B(b33Var2, t.N0, sb6VarM);
                        nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode));
                        nl8.y(b33Var2);
                        nl8.B(b33Var2, t.M0, ll5VarB);
                        float fW0 = r02Var.w0();
                        p81 p81Var6 = p81Var4;
                        z69.b(str11, null, a19.c(j2), 0L, null, 0L, null, 0L, 0, false, 1, 0, new b89(0L, hk8.m(4294967296L, (0.42f * f) / fW0), ax2.l0, null, 0L, null, 3, hk8.m(4294967296L, (0.5f * f) / fW0), null, 16613369), b33Var2, 0, 24576, 114682);
                        b33Var = b33Var2;
                        if (obj2 != null) {
                            b33Var.b0(405623363);
                            Context context = (Context) b33Var.k(ch.b);
                            int iM0 = r02Var.M0(f);
                            int i8 = 96;
                            if (iM0 > 96) {
                                i8 = 192;
                                if (iM0 > 192) {
                                    i8 = 320;
                                    if (iM0 > 320) {
                                        i8 = 512;
                                    }
                                }
                            }
                            h13 h13Var = (h13) b33Var.k(a);
                            boolean zG = b33Var.g(obj2) | b33Var.e(i8) | b33Var.g(h13Var);
                            Object objP4 = b33Var.P();
                            if (zG || objP4 == obj) {
                                vk3 vk3Var = new vk3(context);
                                if (h13Var != null && (objB = h13Var.b(obj2)) != null) {
                                    obj2 = objB;
                                }
                                vk3Var.c = obj2;
                                vk3Var.c(i8);
                                o4 o4Var = bl3.a;
                                vk3Var.b().a.put(bl3.a, new zp1(180));
                                objP4 = vk3Var.a();
                                b33Var.k0(objP4);
                            }
                            k02.a((yk3) objP4, l68.c, kj1.a, b33Var, 1573296);
                            b33Var.q(false);
                        } else {
                            b33Var.b0(406059657);
                            b33Var.q(false);
                        }
                        b33Var.q(true);
                        ll5Var2 = ll5Var3;
                        str7 = str8;
                        p81Var3 = p81Var6;
                    }
                    zb7VarU = b33Var.u();
                    if (zb7VarU == null) {
                        zb7VarU.d = new ck3(str, str2, f, ll5Var2, str7, p81Var3, i, i2);
                        return;
                    }
                    return;
                }
                i3 |= 196608;
                p81Var2 = p81Var;
                if (b33Var2.S(i3 & 1, (74899 & i3) == 74898)) {
                }
                zb7VarU = b33Var.u();
                if (zb7VarU == null) {
                }
            }
            str6 = str3;
            i5 = i2 & 32;
            if (i5 == 0) {
            }
            p81Var2 = p81Var;
            if (b33Var2.S(i3 & 1, (74899 & i3) == 74898)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
            }
        }
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        str6 = str3;
        i5 = i2 & 32;
        if (i5 == 0) {
        }
        p81Var2 = p81Var;
        if (b33Var2.S(i3 & 1, (74899 & i3) == 74898)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }
}
