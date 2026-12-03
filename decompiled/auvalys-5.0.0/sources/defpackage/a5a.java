package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class a5a {
    public static final gd7 a = new gd7("^[A-Za-z0-9_-]{11}$");
    public static final gd7 b = new gd7("(?:https?://|vnd\\.youtube(?:\\.launch)?:)\\S+|(?:www\\.|m\\.|music\\.)?(?:youtube\\.com|youtu\\.be)/\\S+", 0);
    public static final Set c = rt.i1(new String[]{"youtube.com", "www.youtube.com", "m.youtube.com", "music.youtube.com", "youtu.be"});

    public static void a(bk4 bk4Var, wp7 wp7Var) {
        wp7Var.getClass();
        l0 l0Var = wp7Var.e;
        bq bqVar = wp7Var.a;
        Context context = bqVar.a;
        ck1 ck1Var = bqVar.b;
        aj0 aj0Var = bqVar.f;
        ek1 ek1Var = null;
        if (bk4Var instanceof ak4) {
            px1 px1Var = w32.a;
            rr5.Y(ck1Var, q55.a, null, new qo8(aj0Var, bk4Var, wp7Var, ek1Var, (byte) 14), 2);
            return;
        }
        if (bk4Var instanceof wj4) {
            px1 px1Var2 = w32.a;
            rr5.Y(ck1Var, q55.a, null, new ji6(aj0Var, bk4Var, wp7Var, context, null, (byte) 17), 2);
            return;
        }
        if (bk4Var instanceof vj4) {
            String strM0 = rp8.m0(((vj4) bk4Var).a, "VL");
            if (!zp8.N(strM0, "OLAK5uy_", false)) {
                l0Var.b(new nk7(strM0));
                return;
            } else {
                px1 px1Var3 = w32.a;
                rr5.Y(ck1Var, q55.a, null, new qo8((Object) wp7Var, (Object) strM0, ek1Var, (byte) 15), 2);
                return;
            }
        }
        if (bk4Var instanceof tj4) {
            l0Var.b(c(((tj4) bk4Var).a));
            return;
        }
        if (bk4Var instanceof uj4) {
            l0Var.b(new jk7(((uj4) bk4Var).a));
            return;
        }
        if (bk4Var instanceof yj4) {
            Map mapSingletonMap = Collections.singletonMap("q", ((yj4) bk4Var).a);
            mapSingletonMap.getClass();
            l0Var.b(new kk7("search.results", mapSingletonMap));
        } else if (bk4Var instanceof xj4) {
            px1 px1Var4 = w32.a;
            rr5.Y(ck1Var, q55.a, null, new re((Object) aj0Var, (Object) bk4Var, (Object) wp7Var, (Object) context, (ek1) null, (byte) 23), 2);
        } else if (bk4Var.equals(zj4.a)) {
            x32.P(context, R.string.start_list_unavailable, new Object[0]);
        } else {
            k91.d();
        }
    }

    public static bk4 b(String str, boolean z) {
        Object tg7Var;
        String host;
        str.getClass();
        String string = rp8.D0(str).toString();
        if (string.length() == 0 || rp8.S(string, ' ')) {
            return null;
        }
        gd7 gd7Var = a;
        if (z && gd7Var.d(string)) {
            return new ak4(string, null);
        }
        String lowerCase = string.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (zp8.N(lowerCase, "vnd.youtube", false)) {
            String strW0 = rp8.w0(rp8.w0(rp8.m0(rp8.t0(':', string, string), "//"), '?'), '&');
            if (gd7Var.d(strW0)) {
                return new ak4(strW0, null);
            }
            return null;
        }
        try {
            if (!zp8.N(lowerCase, "http", false)) {
                string = "https://".concat(string);
            }
            tg7Var = Uri.parse(string);
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (tg7Var instanceof tg7) {
            tg7Var = null;
        }
        Uri uri = (Uri) tg7Var;
        if (uri == null || (host = uri.getHost()) == null) {
            return null;
        }
        String lowerCase2 = host.toLowerCase(Locale.ROOT);
        lowerCase2.getClass();
        if (!c.contains(lowerCase2)) {
            return null;
        }
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments == null) {
            pathSegments = ge2.X;
        }
        String queryParameter = uri.getQueryParameter("list");
        if (queryParameter == null || rp8.e0(queryParameter) || queryParameter.equals("null")) {
            queryParameter = null;
        }
        if (lowerCase2.equals("youtu.be")) {
            String str2 = (String) i81.L0(pathSegments);
            if (str2 != null && gd7Var.d(str2)) {
                return new ak4(str2, queryParameter);
            }
            return null;
        }
        String str3 = (String) i81.L0(pathSegments);
        if (str3 == null) {
            str3 = "";
        }
        if (str3.equals("watch")) {
            String queryParameter2 = uri.getQueryParameter("v");
            if (queryParameter2 != null && gd7Var.d(queryParameter2)) {
                return new ak4(queryParameter2, queryParameter);
            }
            if (queryParameter != null) {
                return new wj4(queryParameter);
            }
            return null;
        }
        if (rt.i1(new String[]{"shorts", "embed", "v", "live"}).contains(str3)) {
            String str4 = (String) i81.M0(1, pathSegments);
            if (str4 == null) {
                return null;
            }
            if (!gd7Var.d(str4)) {
                str4 = null;
            }
            if (str4 != null) {
                return new ak4(str4, queryParameter);
            }
            return null;
        }
        if (str3.equals("playlist")) {
            return queryParameter != null ? new vj4(queryParameter) : zj4.a;
        }
        if (str3.equals("browse")) {
            String str5 = (String) i81.M0(1, pathSegments);
            if (str5 != null) {
                return new tj4(str5);
            }
            return null;
        }
        if (str3.equals("channel")) {
            String str6 = (String) i81.M0(1, pathSegments);
            if (str6 != null) {
                return new uj4(str6);
            }
            return null;
        }
        if (!str3.equals("search") && !str3.equals("results")) {
            if (str3.equals("c") || str3.equals("user") || zp8.N(str3, "@", false)) {
                return new xj4(u06.m("https://www.youtube.com", uri.getPath()));
            }
            return null;
        }
        String queryParameter3 = uri.getQueryParameter("q");
        if (queryParameter3 == null) {
            queryParameter3 = uri.getQueryParameter("search_query");
        }
        if (queryParameter3 == null) {
            return null;
        }
        if (rp8.e0(queryParameter3)) {
            queryParameter3 = null;
        }
        if (queryParameter3 != null) {
            return new yj4(queryParameter3);
        }
        return null;
    }

    public static tk7 c(String str) {
        if (zp8.N(str, "MPREb_", false) || zp8.N(str, "FEmusic_library_privately_owned_release", false)) {
            return new ik7(str);
        }
        if (zp8.N(str, "MPSP", false)) {
            Map mapSingletonMap = Collections.singletonMap("id", str);
            mapSingletonMap.getClass();
            return new kk7("podcasts.show", mapSingletonMap);
        }
        if (zp8.N(str, "VL", false)) {
            return new nk7(rp8.m0(str, "VL"));
        }
        if (zp8.N(str, "UC", false) || zp8.N(str, "FEmusic_library_privately_owned_artist", false)) {
            return new jk7(str);
        }
        a65 a65Var = new a65();
        a65Var.put("id", str);
        return new kk7("explore.plain", a65Var.b());
    }
}
