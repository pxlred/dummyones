package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ea2 {
    public final int a;
    public final tf5 b;
    public final CopyOnWriteArrayList c;

    public ea2(CopyOnWriteArrayList copyOnWriteArrayList, int i, tf5 tf5Var) {
        this.c = copyOnWriteArrayList;
        this.a = i;
        this.b = tf5Var;
    }

    public final void a(r24 r24Var) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            da2 da2Var = (da2) it.next();
            ao9.P(da2Var.a, new g0((Object) this, (Object) da2Var.b, (Object) r24Var, (byte) 9));
        }
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            da2 da2Var = (da2) it.next();
            ao9.P(da2Var.a, new ca2(this, da2Var.b, (byte) 1));
        }
    }

    public final void c(int i) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            da2 da2Var = (da2) it.next();
            ao9.P(da2Var.a, new s12(this, da2Var.b, i, (byte) 1));
        }
    }

    public final void d(Exception exc) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            da2 da2Var = (da2) it.next();
            ao9.P(da2Var.a, new g0((Object) this, (Object) da2Var.b, (Object) exc, (byte) 8));
        }
    }

    public final void e() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            da2 da2Var = (da2) it.next();
            ao9.P(da2Var.a, new ca2(this, da2Var.b, (byte) 0));
        }
    }
}
