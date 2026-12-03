package defpackage;

import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ok9 {
    public static final gd7 a = new gd7("^[0-9a-fA-F]{64}$");
    public static final gd7 b = new gd7("^[a-z][a-z0-9_.]{2,80}$");
    public static final p34 c = o32.e(new nk9(0));

    public static Long a(x34 x34Var, String str) {
        Object obj = x34Var.get(str);
        c44 c44Var = obj instanceof c44 ? (c44) obj : null;
        if (c44Var != null) {
            if (c44Var.b()) {
                c44Var = null;
            }
            if (c44Var != null) {
                try {
                    return Long.valueOf(i34.h(c44Var));
                } catch (f34 unused) {
                }
            }
        }
        return null;
    }

    public static mk9 b(String str, String str2, String str3) {
        Object tg7Var;
        Long lA;
        String strC;
        Long lA2;
        String strC2;
        if (b.d(str3)) {
            try {
                Object objD = c.d(str);
                tg7Var = objD instanceof x34 ? (x34) objD : null;
            } catch (Throwable th) {
                tg7Var = new tg7(th);
            }
            if (tg7Var instanceof tg7) {
                tg7Var = null;
            }
            x34 x34Var = (x34) tg7Var;
            if (x34Var != null && (lA = a(x34Var, "code")) != null) {
                long jLongValue = lA.longValue();
                if (1 <= jLongValue && jLongValue < 10000001 && (strC = c(x34Var, "name")) != null) {
                    StringBuilder sb = new StringBuilder();
                    int length = strC.length();
                    for (int i = 0; i < length; i++) {
                        char cCharAt = strC.charAt(i);
                        if (!Character.isISOControl(cCharAt)) {
                            sb.append(cCharAt);
                        }
                    }
                    String string = rp8.D0(sb.toString()).toString();
                    if (string.length() != 0 && string.length() <= 40 && (lA2 = a(x34Var, "size")) != null) {
                        long jLongValue2 = lA2.longValue();
                        if (1 <= jLongValue2 && jLongValue2 < 1073741825 && (strC2 = c(x34Var, "sha256")) != null) {
                            if (!a.d(strC2)) {
                                strC2 = null;
                            }
                            if (strC2 != null) {
                                String lowerCase = strC2.toLowerCase(Locale.ROOT);
                                lowerCase.getClass();
                                Long lA3 = a(x34Var, "min");
                                long jLongValue3 = lA3 != null ? lA3.longValue() : 0L;
                                if (jLongValue3 >= 0) {
                                    Long lA4 = a(x34Var, "at");
                                    if (lA4 == null || lA4.longValue() < 0) {
                                    }
                                    String strC3 = hr7.a.c("server.update.apk");
                                    String str4 = strC3 != null ? rp8.G0(str2, '/') + strC3 + str3 + "/" + jLongValue : null;
                                    if (str4 != null) {
                                        String strC4 = c(x34Var, "url");
                                        if (strC4 != null) {
                                            String str5 = strC4.equals(str4) ? strC4 : null;
                                            if (str5 != null) {
                                                str4 = str5;
                                            }
                                        }
                                        String strC5 = c(x34Var, "notes");
                                        if (strC5 == null) {
                                            strC5 = "";
                                        }
                                        String strReplace = zp8.L(strC5, "\r\n", "\n").replace('\r', '\n');
                                        strReplace.getClass();
                                        StringBuilder sb2 = new StringBuilder();
                                        int length2 = strReplace.length();
                                        for (int i2 = 0; i2 < length2; i2++) {
                                            char cCharAt2 = strReplace.charAt(i2);
                                            if (cCharAt2 == '\n' || !Character.isISOControl(cCharAt2)) {
                                                sb2.append(cCharAt2);
                                            }
                                        }
                                        String string2 = rp8.D0(sb2.toString()).toString();
                                        if (string2.length() > 600) {
                                            string2 = wl1.n(rp8.F0(string2.substring(0, Character.isHighSurrogate(string2.charAt(598)) ? 598 : 599)).toString(), "…");
                                        }
                                        return new mk9(jLongValue, string, jLongValue2, lowerCase, string2, jLongValue3, str4);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public static String c(x34 x34Var, String str) {
        Object obj = x34Var.get(str);
        c44 c44Var = obj instanceof c44 ? (c44) obj : null;
        if (c44Var != null) {
            if (!c44Var.b()) {
                c44Var = null;
            }
            if (c44Var != null) {
                cq3 cq3Var = i34.a;
                if (c44Var instanceof u34) {
                    return null;
                }
                return c44Var.a();
            }
        }
        return null;
    }
}
