package defpackage;

import java.io.File;
import java.util.LinkedHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class wl5 {
    public static final ScheduledExecutorService a = Executors.newSingleThreadScheduledExecutor(new qz0((byte) 3));
    public static final LinkedHashMap b = new LinkedHashMap();
    public static File c;
    public static ScheduledFuture d;

    public static void a(String str, am5 am5Var) {
        if (str == null || str.length() == 0 || am5Var == null || am5Var.o < 2000) {
            return;
        }
        a.execute(new vl5((Object) str, (Object) am5Var, (byte) 0));
    }

    public static Float b(String str) {
        Integer num;
        str.getClass();
        LinkedHashMap linkedHashMap = b;
        synchronized (linkedHashMap) {
            num = (Integer) linkedHashMap.get(str);
        }
        if (num != null) {
            return Float.valueOf(num.intValue() / 1000.0f);
        }
        return null;
    }
}
