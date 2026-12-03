package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class md8 {
    public static final List a = r55.Z("zaneva", "auralys");

    public static boolean a(String str) {
        if (zp8.G(str, "auvalys")) {
            return true;
        }
        List list = a;
        if (list != null && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (zp8.G(str, (String) it.next())) {
                return true;
            }
        }
        return false;
    }
}
