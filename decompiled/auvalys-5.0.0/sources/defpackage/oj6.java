package defpackage;

import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class oj6 {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();

    public static String a(String str) {
        Iterable iterableZ;
        Object next;
        String strC;
        String string = rp8.D0(str).toString();
        if (string != null && string.length() <= 512) {
            hr7 hr7Var = hr7.a;
            String strF = hr7Var.f();
            String strConcat = (strF == null || (strC = hr7Var.c("link.playlist")) == null) ? null : strF.concat(strC);
            if (strConcat == null) {
                iterableZ = ge2.X;
            } else {
                String strU0 = rp8.u0(strConcat, "://", strConcat);
                iterableZ = r55.Z(strConcat, "http://".concat(strU0), strU0);
            }
            Iterator it = iterableZ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                String str2 = (String) next;
                if (string.regionMatches(true, 0, str2, 0, str2.length())) {
                    break;
                }
            }
            String str3 = (String) next;
            if (str3 != null) {
                String strSubstring = string.substring(str3.length());
                int length = strSubstring.length();
                int i = 0;
                while (true) {
                    if (i >= length) {
                        i = -1;
                        break;
                    }
                    char cCharAt = strSubstring.charAt(i);
                    if (cCharAt == '/' || cCharAt == '?' || cCharAt == '#' || y76.L(cCharAt)) {
                        break;
                    }
                    i++;
                }
                if (i >= 0) {
                    strSubstring = strSubstring.substring(0, i);
                }
                return op8.p(strSubstring);
            }
        }
        return null;
    }
}
