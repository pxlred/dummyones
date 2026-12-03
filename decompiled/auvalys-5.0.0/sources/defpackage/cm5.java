package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class cm5 {
    public static final List a = r55.Z("slowed", "reverb", "lofi", "lo-fi", "lo fi", "lullaby", "nina bobo");
    public static final List b = r55.Z("dj", "funkot", "breakbeat", "break beat", "jedag jedug", "jedag-jedug", "jedagjedug", "jungle dutch", "dugem", "full bass", "bass boosted", "nightcore", "phonk", "hardstyle", "edm", "house music");
    public static final List c = r55.Z("remix", "rmx", "mashup", "sped up", "speed up", "koplo", "goyang", "party", "jaipong");
    public static final List d = r55.Z("acoustic", "akustik", "unplugged", "piano version", "piano cover", "versi piano", "instrumental", "string version", "orchestra");
    public static final List e = r55.Z("sholawat", "shalawat", "solawat", "salawat", "qasidah", "qosidah", "kasidah", "nasyid", "hadroh", "hadrah", "religi", "rohani", "ya habibi", "ya nabi", "ya rasulullah", "rasulullah", "allahumma", "astaghfirullah", "subhanallah", "alhamdulillah", "bismillah", "maulid", "worship", "lagu rohani", "pujian");

    public static boolean a(String str, String str2) {
        return rp8.R(str, " " + str2 + " ", false);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static bm5 b(String str, String str2) {
        if (str == null) {
            str = "";
        }
        String strC = c(str);
        if (strC.length() == 0) {
            return null;
        }
        List list = a;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (a(strC, (String) it.next())) {
                    return bm5.Y;
                }
            }
        }
        if (str2 == null) {
            str2 = "";
        }
        String strC2 = c(str2);
        List list2 = b;
        if (list2 == null || !list2.isEmpty()) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                if (a(strC, (String) it2.next())) {
                    break;
                }
            }
            if (!a(strC2, "dj")) {
                List list3 = c;
                if (list3 == null || !list3.isEmpty()) {
                    Iterator it3 = list3.iterator();
                    while (it3.hasNext()) {
                        if (a(strC, (String) it3.next())) {
                            return bm5.h0;
                        }
                    }
                }
                List list4 = d;
                if (list4 != null && list4.isEmpty()) {
                    return null;
                }
                Iterator it4 = list4.iterator();
                while (it4.hasNext()) {
                    if (a(strC, (String) it4.next())) {
                        return bm5.i0;
                    }
                }
                return null;
            }
        } else if (!a(strC2, "dj")) {
        }
        return bm5.Z;
    }

    public static String c(String str) {
        if (rp8.e0(str)) {
            return "";
        }
        StringBuilder sb = new StringBuilder(str.length() + 2);
        sb.append(' ');
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        int length = lowerCase.length();
        boolean z = true;
        for (int i = 0; i < length; i++) {
            char cCharAt = lowerCase.charAt(i);
            if (Character.isLetterOrDigit(cCharAt) || cCharAt == '-') {
                sb.append(cCharAt);
                z = false;
            } else if (!z) {
                sb.append(' ');
                z = true;
            }
        }
        if (!z) {
            sb.append(' ');
        }
        return sb.toString();
    }
}
