package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ts7 {
    public static final List a = r55.Z("cookie", "token", "sapisid", "secret", "password", "passwd", "sp_dc", "spdc", "visitor", "datasync", "data_sync", "apikey", "api_key", "credential", "session", "auth_user", "authuser", "login");
    public static final List b = r55.Z("account_", "youtube_account");

    public static boolean a(String str) {
        str.getClass();
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        List list = a;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (rp8.R(lowerCase, (String) it.next(), false)) {
                    return true;
                }
            }
        }
        List list2 = b;
        if (list2 == null || !list2.isEmpty()) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                if (zp8.N(lowerCase, (String) it2.next(), false)) {
                    return true;
                }
            }
        }
        return false;
    }
}
