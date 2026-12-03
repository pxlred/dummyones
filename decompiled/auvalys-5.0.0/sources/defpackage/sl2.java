package defpackage;

import com.auvalys.music.AuvalysApp;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sl2 implements qn2 {
    public static final sl2 a = new sl2();
    public static final Map b = q65.i0(new g76("in", "id"), new g76("iw", "he"), new g76("ji", "yi"));
    public static final List c = r55.Z("content_proxy_enabled", "content_proxy_type", "content_proxy_address", "content_proxy_auth", "content_proxy_user", "content_proxy_password");

    public static g5a f(String str, String str2) {
        str.getClass();
        str2.getClass();
        Locale locale = Locale.getDefault();
        String languageTag = locale.toLanguageTag();
        languageTag.getClass();
        if (!zp8.N(languageTag, "zh", false)) {
            languageTag = rp8.w0(languageTag, '-');
        }
        if (str.length() == 0) {
            if (rp8.e0(languageTag) || languageTag.equals("und")) {
                languageTag = null;
            }
            str = languageTag == null ? "en" : languageTag;
        }
        String str3 = (String) b.get(str);
        if (str3 != null) {
            str = str3;
        }
        if (str2.length() == 0) {
            String country = locale.getCountry();
            String str4 = country.length() == 2 ? country : null;
            str2 = str4 == null ? "US" : str4;
        }
        String upperCase = str2.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        return new g5a(str, upperCase);
    }

    @Override // defpackage.qn2
    public final void b(AuvalysApp auvalysApp, bq bqVar) {
        aj0 aj0Var = bqVar.e;
        try {
            ((wq3) bqVar.f.X).b = f((String) aj0Var.T0(ij1.a), (String) aj0Var.T0(ij1.b));
        } catch (Throwable unused) {
        }
        ek1 ek1Var = null;
        rr5.Y(bqVar.b, null, null, new sr(aj0Var, bqVar, ek1Var, (byte) 1), 3);
        rr5.Y(bqVar.b, null, null, new gb((Object) aj0Var, ek1Var, (byte) 7), 3);
    }

    @Override // defpackage.qn2
    public final Map c() {
        Map map = ul2.a;
        return ul2.a;
    }

    @Override // defpackage.qn2
    public final List d() {
        return r55.Y(oj1.a);
    }

    @Override // defpackage.qn2
    public final String getId() {
        return "explore";
    }
}
