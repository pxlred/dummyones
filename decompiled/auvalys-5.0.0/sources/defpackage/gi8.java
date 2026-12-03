package defpackage;

import android.webkit.CookieManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class gi8 {
    public static final List a = r55.Z("https://open.spotify.com", "https://accounts.spotify.com", "https://www.spotify.com", "https://spotify.com");

    public static String a(String str) {
        Object tg7Var;
        Object obj;
        try {
            tg7Var = CookieManager.getInstance().getCookie("https://open.spotify.com");
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (tg7Var instanceof tg7) {
            tg7Var = null;
        }
        String str2 = (String) tg7Var;
        if (str2 == null) {
            return null;
        }
        List listR0 = rp8.r0(str2, new char[]{';'});
        ArrayList arrayList = new ArrayList(j81.r0(listR0, 10));
        Iterator it = listR0.iterator();
        while (it.hasNext()) {
            um2.u((String) it.next(), arrayList);
        }
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            i++;
            if (zp8.N((String) obj, str.concat("="), false)) {
                break;
            }
        }
        String str3 = (String) obj;
        if (str3 == null) {
            return null;
        }
        String strT0 = rp8.t0('=', str3, str3);
        if (rp8.e0(strT0)) {
            return null;
        }
        return strT0;
    }
}
