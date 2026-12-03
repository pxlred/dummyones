package defpackage;

import java.text.Collator;
import java.text.Normalizer;
import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class j39 {
    public static final Collator a;
    public static final gd7 b;
    public static final vj6 c;

    static {
        Collator collator = Collator.getInstance(Locale.getDefault());
        collator.setStrength(0);
        a = collator;
        b = new gd7("\\p{Mn}+");
        c = new vj6((byte) 8);
    }

    public static String a(String str) {
        str.getClass();
        String strNormalize = Normalizer.normalize(str, Normalizer.Form.NFD);
        strNormalize.getClass();
        String strF = b.f(strNormalize, "");
        Locale locale = Locale.ROOT;
        return fo0.r(locale, strF, locale);
    }

    public static boolean b(String str, String str2) {
        return str != null && rp8.R(a(str), str2, false);
    }
}
