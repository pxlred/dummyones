package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class z4a {
    public static final Map a;
    public static final ArrayList b;
    public static final List c;

    static {
        List listZ = r55.Z(new g76("af", "Afrikaans"), new g76("az", "Azərbaycan"), new g76("id", "Bahasa Indonesia"), new g76("ms", "Bahasa Malaysia"), new g76("ca", "Català"), new g76("cs", "Čeština"), new g76("da", "Dansk"), new g76("de", "Deutsch"), new g76("et", "Eesti"), new g76("en-GB", "English (UK)"), new g76("en", "English (US)"), new g76("es", "Español (España)"), new g76("es-419", "Español (Latinoamérica)"), new g76("eu", "Euskara"), new g76("fil", "Filipino"), new g76("fr", "Français"), new g76("fr-CA", "Français (Canada)"), new g76("gl", "Galego"), new g76("hr", "Hrvatski"), new g76("zu", "IsiZulu"), new g76("is", "Íslenska"), new g76("it", "Italiano"), new g76("sw", "Kiswahili"), new g76("lv", "Latviešu valoda"), new g76("lt", "Lietuvių"), new g76("hu", "Magyar"), new g76("nl", "Nederlands"), new g76("no", "Norsk"), new g76("uz", "O‘zbek"), new g76("pl", "Polski"), new g76("pt-PT", "Português"), new g76("pt", "Português (Brasil)"), new g76("ro", "Română"), new g76("sq", "Shqip"), new g76("sk", "Slovenčina"), new g76("sl", "Slovenščina"), new g76("sr-Latn", "Srpski"), new g76("fi", "Suomi"), new g76("sv", "Svenska"), new g76("vi", "Tiếng Việt"), new g76("tr", "Türkçe"), new g76("be", "Беларуская"), new g76("bg", "Български"), new g76("ky", "Кыргызча"), new g76("kk", "Қазақ Тілі"), new g76("mk", "Македонски"), new g76("mn", "Монгол"), new g76("ru", "Русский"), new g76("sr", "Српски"), new g76("uk", "Українська"), new g76("el", "Ελληνικά"), new g76("hy", "Հայերեն"), new g76("iw", "עברית"), new g76("ur", "اردو"), new g76("ar", "العربية"), new g76("fa", "فارسی"), new g76("ne", "नेपाली"), new g76("mr", "मराठी"), new g76("hi", "हिन्दी"), new g76("as", "অসমীয়া"), new g76("bn", "বাংলা"), new g76("pa", "ਪੰਜਾਬੀ"), new g76("gu", "ગુજરાતી"), new g76("or", "ଓଡ଼ିଆ"), new g76("ta", "தமிழ்"), new g76("te", "తెలుగు"), new g76("kn", "ಕನ್ನಡ"), new g76("ml", "മലയാളം"), new g76("si", "සිංහල"), new g76("th", "ภาษาไทย"), new g76("lo", "ລາວ"), new g76("my", "ဗမာ"), new g76("ka", "ქართული"), new g76("am", "አማርኛ"), new g76("km", "ខ្មែរ"), new g76("zh-CN", "中文 (简体)"), new g76("zh-TW", "中文 (繁體)"), new g76("zh-HK", "中文 (香港)"), new g76("ja", "日本語"), new g76("ko", "한국어"));
        a = q65.m0(listZ);
        ArrayList arrayList = new ArrayList(j81.r0(listZ, 10));
        Iterator it = listZ.iterator();
        while (it.hasNext()) {
            arrayList.add((String) ((g76) it.next()).X);
        }
        b = arrayList;
        c = i81.k1(r55.Z("DZ", "AR", "AU", "AT", "AZ", "BH", "BD", "BY", "BE", "BO", "BA", "BR", "BG", "KH", "CA", "CL", "HK", "CO", "CR", "HR", "CY", "CZ", "DK", "DO", "EC", "EG", "SV", "EE", "FI", "FR", "GE", "DE", "GH", "GR", "GT", "HN", "HU", "IS", "IN", "ID", "IQ", "IE", "IL", "IT", "JM", "JP", "JO", "KZ", "KE", "KW", "KG", "LA", "LV", "LB", "LY", "LI", "LT", "LU", "MY", "MT", "MX", "ME", "MA", "NP", "NL", "NZ", "NI", "NG", "MK", "NO", "OM", "PK", "PA", "PG", "PY", "PE", "PH", "PL", "PT", "PR", "QA", "RO", "RU", "SA", "SN", "RS", "SG", "SK", "SI", "ZA", "KR", "ES", "LK", "SE", "CH", "TW", "TZ", "TH", "TN", "TR", "UG", "UA", "AE", "GB", "US", "UY", "UZ", "VE", "VN", "YE", "ZW"), new sp7((byte) 24));
    }

    public static String a(String str) {
        str.getClass();
        String displayCountry = new Locale("", str).getDisplayCountry(Locale.ENGLISH);
        displayCountry.getClass();
        return displayCountry;
    }

    public static String b(String str) {
        String displayName = (String) a.get(str);
        if (displayName == null) {
            if (str.equals("iw")) {
                str = "he";
            }
            Locale localeForLanguageTag = Locale.forLanguageTag(str);
            displayName = localeForLanguageTag.getDisplayName(localeForLanguageTag);
            displayName.getClass();
            if (displayName.length() > 0) {
                return ((Object) y76.V(displayName.charAt(0), localeForLanguageTag)) + displayName.substring(1);
            }
        }
        return displayName;
    }
}
