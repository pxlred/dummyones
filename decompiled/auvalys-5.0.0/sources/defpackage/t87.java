package defpackage;

import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class t87 {
    public static final t87 c = new t87(null, null);
    public final String a;
    public final String b;

    public t87(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final String a() {
        String str = this.a;
        if (str == null) {
            return null;
        }
        String strM0 = rp8.m0(rp8.D0(str).toString(), "@");
        int iCharCount = 0;
        while (iCharCount < strM0.length()) {
            int iCodePointAt = strM0.codePointAt(iCharCount);
            if (Character.isLetterOrDigit(iCodePointAt)) {
                char[] chars = Character.toChars(iCodePointAt);
                chars.getClass();
                String str2 = new String(chars);
                Locale locale = Locale.ROOT;
                locale.getClass();
                String upperCase = str2.toUpperCase(locale);
                upperCase.getClass();
                return upperCase;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return "?";
    }
}
