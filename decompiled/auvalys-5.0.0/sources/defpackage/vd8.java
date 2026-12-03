package defpackage;

import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class vd8 {
    public static volatile vg2 a;
    public static volatile long b;
    public static volatile boolean f;
    public static boolean h;
    public static volatile yd8 c = yd8.k0;
    public static volatile boolean d = true;
    public static volatile double e = -7.0d;
    public static final ConcurrentHashMap g = new ConcurrentHashMap();

    public static double a(String str) {
        Double d2;
        if (!d || ((f && k75.z == vk7.X) || str == null || (d2 = (Double) g.get(str)) == null)) {
            return 0.0d;
        }
        return v62.z(e - (d2.doubleValue() - 7.0d), -15.0d, 6.0d);
    }

    public static void b(bq bqVar) {
        ck1 ck1Var = bqVar.b;
        if (h) {
            return;
        }
        h = true;
        ek1 ek1Var = null;
        rr5.Y(ck1Var, null, null, new pf8(2, ek1Var, (byte) 1), 3);
        rr5.Y(ck1Var, null, null, new d48(bqVar, ek1Var, (byte) 4), 3);
        rr5.Y(ck1Var, null, null, new d48(bqVar, ek1Var, (byte) 5), 3);
        rr5.Y(ck1Var, null, null, new d48(bqVar, ek1Var, (byte) 6), 3);
    }
}
