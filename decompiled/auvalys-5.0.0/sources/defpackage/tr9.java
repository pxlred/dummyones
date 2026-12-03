package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class tr9 {
    public static final gd7 a = new gd7("^[A-Za-z0-9_-]{11}$");
    public static final List b = r55.Z(new gd7("[?&]v=([A-Za-z0-9_-]{11})"), new gd7("youtu\\.be/([A-Za-z0-9_-]{11})"), new gd7("/shorts/([A-Za-z0-9_-]{11})"), new gd7("/embed/([A-Za-z0-9_-]{11})"), new gd7("/live/([A-Za-z0-9_-]{11})"));

    public static String a(String str) {
        String string;
        String strE0;
        String string2;
        if (str == null || (string = rp8.D0(str).toString()) == null || (strE0 = rp8.E0(string, '\"')) == null || (string2 = rp8.D0(strE0).toString()) == null || string2.length() == 0) {
            return null;
        }
        return a.d(string2) ? string2 : b(string2);
    }

    public static String b(String str) {
        if (!rp8.R(str, "youtu", true)) {
            return null;
        }
        Iterator it = b.iterator();
        while (it.hasNext()) {
            e75 e75VarA = gd7.a((gd7) it.next(), str);
            if (e75VarA != null) {
                return (String) ((c75) e75VarA.a()).get(1);
            }
        }
        return null;
    }
}
