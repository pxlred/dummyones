package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class re9 {
    public static final List a = i81.k1(r55.Z(new g76("af", "Afrikaans"), new g76("sq", "Shqip"), new g76("am", "አማርኛ"), new g76("ar", "العربية"), new g76("hy", "Հայերեն"), new g76("az", "Azərbaycan"), new g76("eu", "Euskara"), new g76("be", "Беларуская"), new g76("bn", "বাংলা"), new g76("bs", "Bosanski"), new g76("bg", "Български"), new g76("my", "မြန်မာ"), new g76("ca", "Català"), new g76("zh-CN", "简体中文"), new g76("zh-TW", "繁體中文"), new g76("hr", "Hrvatski"), new g76("cs", "Čeština"), new g76("da", "Dansk"), new g76("nl", "Nederlands"), new g76("en", "English"), new g76("et", "Eesti"), new g76("fil", "Filipino"), new g76("fi", "Suomi"), new g76("fr", "Français"), new g76("gl", "Galego"), new g76("ka", "ქართული"), new g76("de", "Deutsch"), new g76("el", "Ελληνικά"), new g76("gu", "ગુજરાતી"), new g76("he", "עברית"), new g76("hi", "हिन्दी"), new g76("hu", "Magyar"), new g76("is", "Íslenska"), new g76("id", "Bahasa Indonesia"), new g76("ga", "Gaeilge"), new g76("it", "Italiano"), new g76("ja", "日本語"), new g76("jv", "Basa Jawa"), new g76("kn", "ಕನ್ನಡ"), new g76("kk", "Қазақ"), new g76("km", "ខ្មែរ"), new g76("ko", "한국어"), new g76("ky", "Кыргызча"), new g76("lo", "ລາວ"), new g76("lv", "Latviešu"), new g76("lt", "Lietuvių"), new g76("mk", "Македонски"), new g76("ms", "Bahasa Melayu"), new g76("ml", "മലയാളം"), new g76("mr", "मराठी"), new g76("mn", "Монгол"), new g76("ne", "नेपाली"), new g76("no", "Norsk"), new g76("fa", "فارسی"), new g76("pl", "Polski"), new g76("pt", "Português"), new g76("pa", "ਪੰਜਾਬੀ"), new g76("ro", "Română"), new g76("ru", "Русский"), new g76("sr", "Српски"), new g76("si", "සිංහල"), new g76("sk", "Slovenčina"), new g76("sl", "Slovenščina"), new g76("es", "Español"), new g76("su", "Basa Sunda"), new g76("sw", "Kiswahili"), new g76("sv", "Svenska"), new g76("ta", "தமிழ்"), new g76("te", "తెలుగు"), new g76("th", "ไทย"), new g76("tr", "Türkçe"), new g76("uk", "Українська"), new g76("ur", "اردو"), new g76("uz", "Oʻzbek"), new g76("vi", "Tiếng Việt"), new g76("cy", "Cymraeg")), new sp7((byte) 20));

    public static String a(String str, String str2) {
        Object next;
        String str3;
        if (str.equals("in")) {
            str = "id";
        } else if (str.equals("iw")) {
            str = "he";
        }
        if (str.equals("zh")) {
            int iHashCode = str2.hashCode();
            return iHashCode != 2307 ? iHashCode != 2466 ? (iHashCode == 2691 && str2.equals("TW")) ? "zh-TW" : "zh-CN" : !str2.equals("MO") ? "zh-CN" : "zh-TW" : str2.equals("HK") ? "zh-TW" : "zh-CN";
        }
        Iterator it = a.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (tt3.o0(((g76) next).X, str)) {
                break;
            }
        }
        g76 g76Var = (g76) next;
        return (g76Var == null || (str3 = (String) g76Var.X) == null) ? "en" : str3;
    }

    public static String b(String str) {
        Object next;
        String str2;
        Iterator it = a.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (zp8.G((String) ((g76) next).X, str)) {
                break;
            }
        }
        g76 g76Var = (g76) next;
        return (g76Var == null || (str2 = (String) g76Var.Y) == null) ? str : str2;
    }
}
