package defpackage;

import android.view.Surface;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cd7 {
    public static final g76 c;
    public static final g76 d;
    public final h13 a;
    public final py b = rw.w(c);

    static {
        dj9 dj9Var = dj9.a;
        c = new g76(dj9Var, -1);
        d = new g76(dj9Var, 0);
    }

    public cd7(h13 h13Var) {
        this.a = h13Var;
    }

    public final Object a() {
        g76 g76Var;
        Object obj;
        if (tt3.o0(this.b.a, c)) {
            qi0.p("Ref-count managed object has not yet been initialized. Unable to acquire.");
            return null;
        }
        py pyVar = this.b;
        do {
            g76Var = (g76) pyVar.a;
            if (tt3.o0(g76Var, d)) {
                return null;
            }
            obj = g76Var.X;
        } while (!this.b.a(g76Var, new g76(obj, Integer.valueOf(((Number) g76Var.Y).intValue() + 1))));
        return obj;
    }

    public final void b(Surface surface) {
        surface.getClass();
        if (this.b.a(c, new g76(surface, 1))) {
            return;
        }
        qi0.p("Ref-count managed object has already been initialized.");
    }

    public final void c() {
        g76 g76Var;
        g76 g76Var2;
        Object obj;
        g76 g76Var3;
        if (tt3.o0(this.b.a, c)) {
            qi0.p("Ref-count managed object has not yet been initialized. Unable to release.");
            return;
        }
        py pyVar = this.b;
        do {
            g76Var = (g76) pyVar.a;
            g76Var2 = d;
            if (tt3.o0(g76Var, g76Var2)) {
                qi0.p("Release called more times than initialize + acquire.");
                return;
            } else {
                obj = g76Var.X;
                int iIntValue = ((Number) g76Var.Y).intValue();
                g76Var3 = iIntValue == 1 ? g76Var2 : new g76(obj, Integer.valueOf(iIntValue - 1));
            }
        } while (!this.b.a(g76Var, g76Var3));
        if (g76Var3.equals(g76Var2)) {
            this.a.b(obj);
        }
    }
}
