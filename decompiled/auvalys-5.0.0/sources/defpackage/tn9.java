package defpackage;

import java.text.Normalizer;
import java.util.Locale;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class tn9 {
    public static final Set a = rt.i1(new String[]{"admin", "administrator", "auvalys", "auralys", "zaneva", "dapz", "dapzdev", "support", "help", "moderator", "mod", "official", "system", "server", "root", "null", "undefined", "everyone", "here", "staff", "team"});
    public static final gd7 b = new gd7("\\p{M}+");

    public static String a(String str) {
        if (str == null) {
            str = "";
        }
        String strNormalize = Normalizer.normalize(str, Normalizer.Form.NFD);
        strNormalize.getClass();
        String strF = b.f(strNormalize, "");
        Locale locale = Locale.ROOT;
        String strR = fo0.r(locale, strF, locale);
        StringBuilder sb = new StringBuilder();
        int length = strR.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = strR.charAt(i);
            if ((('a' <= cCharAt && cCharAt < '{') || (('0' <= cCharAt && cCharAt < ':') || cCharAt == '_' || cCharAt == '.')) && (cCharAt != '.' || sb.length() <= 0 || rp8.f0(sb) != '.')) {
                sb.append(cCharAt);
            }
        }
        return rp8.G0(rp8.I0(rp8.A0(20, rp8.G0(rp8.I0(sb.toString(), '.', '_'), '.')), '.', '_'), '.');
    }

    public static String b(String str) {
        if (str == null) {
            str = "";
        }
        String string = rp8.D0(rp8.m0(rp8.D0(str).toString(), "@")).toString();
        Locale locale = Locale.ROOT;
        return fo0.r(locale, string, locale);
    }

    public static sn9 c(String str) {
        char cCharAt;
        str.getClass();
        if (str.length() < 3) {
            return sn9.X;
        }
        if (str.length() > 20) {
            return sn9.Y;
        }
        for (int i = 0; i < str.length(); i++) {
            char cCharAt2 = str.charAt(i);
            if (('a' > cCharAt2 || cCharAt2 >= '{') && !(('0' <= cCharAt2 && cCharAt2 < ':') || cCharAt2 == '_' || cCharAt2 == '.')) {
                return sn9.Z;
            }
        }
        char cCharAt3 = str.charAt(0);
        if (('a' > cCharAt3 || cCharAt3 >= '{') && ('0' > (cCharAt = str.charAt(0)) || cCharAt >= ':')) {
            return sn9.h0;
        }
        if (rp8.R(str, "..", false)) {
            return sn9.i0;
        }
        if (rp8.W(str, '.')) {
            return sn9.j0;
        }
        if (a.contains(str) || zp8.N(str, "auvalys", false)) {
            return sn9.k0;
        }
        return null;
    }
}
