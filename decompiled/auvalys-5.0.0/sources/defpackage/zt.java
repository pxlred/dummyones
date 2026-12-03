package defpackage;

import java.util.HashSet;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class zt {
    public static final du6 a;
    public static final p34 b;
    public static final dk4 c;

    static {
        gu6 gu6Var = new gu6("artist_aliases");
        a = new du6("artist_aliases", "{}", new z66(gu6Var, "{}", (byte) 24), new bu6(gu6Var, (byte) 2));
        b = o32.e(new gk((byte) 17));
        c = y76.j(np8.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0023, code lost:
    
        if (r5 == null) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String a(Map map, String str, String str2) {
        map.getClass();
        str2.getClass();
        if (!map.isEmpty()) {
            if (str != null) {
                if (!map.containsKey(str)) {
                    str = null;
                }
                if (str == null) {
                }
                HashSet hashSet = new HashSet();
                while (str != null && hashSet.add(str)) {
                    String str3 = (String) map.get(str);
                    if (str3 == null) {
                        break;
                    }
                    str2 = str3;
                    str = map.containsKey(str3) ? str3 : null;
                }
                return str2;
            }
            str = map.containsKey(str2) ? str2 : null;
        }
        return str2;
    }

    public static Map b(aj0 aj0Var) {
        Object tg7Var;
        aj0Var.getClass();
        try {
            tg7Var = (Map) b.b(c, (String) aj0Var.T0(a));
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (tg7Var instanceof tg7) {
            tg7Var = he2.X;
        }
        return (Map) tg7Var;
    }
}
