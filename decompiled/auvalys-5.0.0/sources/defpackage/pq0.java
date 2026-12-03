package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pq0 {
    public final Object a = new Object();
    public final LinkedHashMap b = new LinkedHashMap();

    public static void b(Map map, h13 h13Var) {
        for (Map.Entry entry : map.entrySet()) {
            ((Executor) entry.getValue()).execute(new fb(h13Var, (us0) entry.getKey(), (byte) 15));
        }
    }

    public final void a(p63 p63Var) {
        Map mapN0;
        p63Var.getClass();
        synchronized (this.a) {
            mapN0 = this.b.isEmpty() ? null : q65.n0(this.b);
        }
        if (mapN0 == null) {
            return;
        }
        if (p63Var.equals(l63.b)) {
            b(mapN0, new qg0((byte) 14));
        } else if (p63Var.equals(m63.b)) {
            b(mapN0, new qg0((byte) 15));
        } else if (p63Var instanceof k63) {
            b(mapN0, new qg0((byte) 16));
        }
    }
}
