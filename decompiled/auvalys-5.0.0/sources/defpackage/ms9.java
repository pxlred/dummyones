package defpackage;

import java.util.HashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ms9 {
    public static final t98 a = new t98();
    public static final et b = new et();
    public static final HashMap c = new HashMap();
    public static final e86 d = n62.N(Boolean.FALSE);

    public static boolean a(String str, boolean z) {
        Long l;
        str.getClass();
        Boolean bool = (Boolean) a.get(str);
        if (bool != null) {
            return bool.booleanValue();
        }
        HashMap map = c;
        synchronized (map) {
            l = (Long) map.get(str);
        }
        if (l == null || l.longValue() <= System.currentTimeMillis()) {
            return z;
        }
        return true;
    }

    public static void b(String str, boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        t98 t98Var = a;
        t98Var.put(str, boolValueOf);
        et etVar = b;
        etVar.remove(str);
        etVar.addLast(str);
        while (etVar.Z > 64) {
            t98Var.remove(etVar.removeFirst());
        }
    }

    public static void c(boolean z) {
        d.setValue(Boolean.valueOf(z));
    }
}
