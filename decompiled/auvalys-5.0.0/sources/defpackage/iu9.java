package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class iu9 {
    public final ju9 a = new ju9();

    public final void a(String str, AutoCloseable autoCloseable) {
        AutoCloseable autoCloseable2;
        ju9 ju9Var = this.a;
        if (ju9Var.d) {
            ju9.a(autoCloseable);
            return;
        }
        synchronized (ju9Var.a) {
            autoCloseable2 = (AutoCloseable) ju9Var.b.put(str, autoCloseable);
        }
        ju9.a(autoCloseable2);
    }

    public final void b() {
        ju9 ju9Var = this.a;
        if (!ju9Var.d) {
            ju9Var.d = true;
            synchronized (ju9Var.a) {
                try {
                    Iterator it = ju9Var.b.values().iterator();
                    while (it.hasNext()) {
                        ju9.a((AutoCloseable) it.next());
                    }
                    Iterator it2 = ju9Var.c.iterator();
                    while (it2.hasNext()) {
                        ju9.a((AutoCloseable) it2.next());
                    }
                    ju9Var.c.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        d();
    }

    public final AutoCloseable c(String str) {
        AutoCloseable autoCloseable;
        ju9 ju9Var = this.a;
        synchronized (ju9Var.a) {
            autoCloseable = (AutoCloseable) ju9Var.b.get(str);
        }
        return autoCloseable;
    }

    public void d() {
    }
}
