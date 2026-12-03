package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ts extends jp8 {
    public static volatile ts b;
    public static final ss c = new ss((byte) 0);
    public final zx1 a = new zx1();

    public static ts p() {
        if (b != null) {
            return b;
        }
        synchronized (ts.class) {
            try {
                if (b == null) {
                    b = new ts();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return b;
    }
}
