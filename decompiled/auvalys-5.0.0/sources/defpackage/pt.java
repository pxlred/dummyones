package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class pt {
    public static final int a;

    static {
        Object tg7Var;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            tg7Var = property != null ? zp8.O(10, property) : null;
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        Integer num = (Integer) (tg7Var instanceof tg7 ? null : tg7Var);
        a = num != null ? num.intValue() : 2097152;
    }
}
