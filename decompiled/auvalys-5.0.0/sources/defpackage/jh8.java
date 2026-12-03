package defpackage;

import java.util.HashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jh8 {
    public static final jh8 a = new jh8();
    public static final vn b = new vn(256, 0.75f, true, 9);
    public static final HashMap c = new HashMap();
    public static final Object d = new Object();

    public static String b(di8 di8Var) {
        String str = di8Var.e;
        if (str != null) {
            return str;
        }
        String str2 = di8Var.a;
        String strQ0 = i81.Q0(di8Var.b, ", ", null, null, null, 62);
        Long l = di8Var.d;
        return str2 + "|" + strQ0 + "|" + (l != null ? l.longValue() : 0L);
    }

    public final synchronized Object a(String str) {
        oc9 oc9Var = (oc9) b.get(str);
        if (oc9Var != null) {
            return oc9Var;
        }
        HashMap map = c;
        Long l = (Long) map.get(str);
        if (l == null) {
            return null;
        }
        if (System.currentTimeMillis() - l.longValue() < 600000) {
            return d;
        }
        map.remove(str);
        return null;
    }
}
