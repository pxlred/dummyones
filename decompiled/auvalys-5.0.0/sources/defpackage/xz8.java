package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xz8 {
    public static double a(g93 g93Var) {
        g93Var.getClass();
        double[] dArrM = rw.M(g93Var.a);
        double dAtan2 = (Math.atan2(dArrM[2], dArrM[1]) * 57.29577951308232d) % 360.0d;
        if (dAtan2 < 0.0d) {
            dAtan2 += 360.0d;
        }
        double dPow = Math.pow(Math.hypot(dArrM[1], dArrM[2]), 1.07d) * 0.02d;
        double d = (dAtan2 - 50.0d) % 360.0d;
        if (d < 0.0d) {
            d += 360.0d;
        }
        return (Math.cos(d * 0.017453292519943295d) * dPow) - 0.5d;
    }
}
