package defpackage;

import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class f00 {
    public final ck1 a;
    public final n85 b;
    public final Object c;
    public final LinkedHashMap d;
    public final CopyOnWriteArrayList e;

    public f00(x89 x89Var, yp0 yp0Var, t14 t14Var) {
        x89Var.getClass();
        yp0Var.getClass();
        t14Var.getClass();
        this.a = r55.h(bi1.I(new tr8(t14Var), bi1.I(x89Var.e, new em1("CXCP-AudioRestrictionControllerImpl"))));
        this.b = new n85((byte) 28);
        this.c = new Object();
        this.d = new LinkedHashMap();
        this.e = new CopyOnWriteArrayList();
        yp0Var.a(wp0.Y, new x0((Object) this, (byte) 7));
    }

    public final g00 a() {
        LinkedHashMap linkedHashMap = this.d;
        if (linkedHashMap.containsValue(new g00(3))) {
            return new g00(3);
        }
        synchronized (this.c) {
        }
        if (linkedHashMap.containsValue(new g00(1))) {
            return new g00(1);
        }
        synchronized (this.c) {
        }
        if (linkedHashMap.containsValue(new g00(0))) {
            return new g00(0);
        }
        synchronized (this.c) {
        }
        return null;
    }
}
