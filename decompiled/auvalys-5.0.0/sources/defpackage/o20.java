package defpackage;

import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.Base64;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class o20 {
    public static final Base64.Encoder a = Base64.getUrlEncoder().withoutPadding();
    public static final p34 b = o32.e(new w10((byte) 7));

    public static String a(String str) {
        String string;
        int length;
        if (str == null || (string = rp8.D0(str).toString()) == null || 3 > (length = string.length()) || length >= 255) {
            return null;
        }
        int i = 0;
        for (int i2 = 0; i2 < string.length(); i2++) {
            if (string.charAt(i2) == '@') {
                i++;
            }
        }
        if (i != 1 || zp8.N(string, "@", false) || zp8.F(string, "@", false)) {
            return null;
        }
        for (int i3 = 0; i3 < string.length(); i3++) {
            char cCharAt = string.charAt(i3);
            if (y76.L(cCharAt) || Character.isISOControl(cCharAt)) {
                return null;
            }
        }
        return string;
    }

    public static final String b(String str) {
        if (str == null) {
            str = "";
        }
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (!Character.isISOControl(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String string = rp8.D0(sb.toString()).toString();
        Pattern patternCompile = Pattern.compile("\\s+");
        patternCompile.getClass();
        string.getClass();
        String strReplaceAll = patternCompile.matcher(string).replaceAll(" ");
        strReplaceAll.getClass();
        return strReplaceAll;
    }

    public static n20 c(i20 i20Var, String str, Long l, long j) {
        String str2;
        boolean zIsEqual;
        h20 h20Var = h20.a;
        if (!i20Var.equals(h20Var) && str != null && l != null) {
            boolean z = i20Var instanceof f20;
            if (z) {
                str2 = ((f20) i20Var).b;
            } else if (i20Var instanceof g20) {
                str2 = ((g20) i20Var).b;
            } else {
                if (!i20Var.equals(h20Var)) {
                    k91.d();
                    return null;
                }
                str2 = null;
            }
            if (str.length() == 0 || str2 == null || str2.length() == 0) {
                zIsEqual = false;
            } else {
                Charset charset = cx0.a;
                byte[] bytes = str.getBytes(charset);
                bytes.getClass();
                byte[] bytes2 = str2.getBytes(charset);
                bytes2.getClass();
                zIsEqual = MessageDigest.isEqual(bytes, bytes2);
            }
            if (zIsEqual) {
                if (i20Var instanceof g20) {
                    return new m20(((g20) i20Var).a);
                }
                long jLongValue = l.longValue();
                long j2 = j - 900000;
                if (jLongValue > j + 60000 || j2 > jLongValue) {
                    return j20.a;
                }
                if (z) {
                    return new l20(((f20) i20Var).a);
                }
            }
        }
        return k20.a;
    }
}
