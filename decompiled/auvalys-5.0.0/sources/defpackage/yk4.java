package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yk4 implements cf7, a63 {
    public final CopyOnWriteArrayList X = new CopyOnWriteArrayList();

    @Override // defpackage.cf7
    public final void B(km0 km0Var, long j, li liVar) {
        km0Var.getClass();
        Iterator it = this.X.iterator();
        it.getClass();
        while (it.hasNext()) {
            wg7 wg7Var = (wg7) it.next();
            wg7Var.getClass();
            if (!wg7Var.h0.V()) {
                wg7Var.d(km0Var.h(), liVar);
            }
        }
    }

    @Override // defpackage.cf7
    public final void E(km0 km0Var, long j, ki kiVar) {
        Iterator it = this.X.iterator();
        it.getClass();
        while (it.hasNext()) {
            wg7 wg7Var = (wg7) it.next();
            wg7Var.getClass();
            if (wg7Var.h0.V()) {
                ny2 ny2Var = wg7Var.j0;
                if (ny2Var != null && j >= ny2Var.a) {
                    wg7Var.i0.X(kiVar);
                } else if (ny2Var == null) {
                }
                this.X.remove(wg7Var);
            } else if (wg7Var.d(km0Var.h(), kiVar.Y)) {
                wg7Var.i0.X(kiVar);
                this.X.remove(wg7Var);
            }
        }
    }

    @Override // defpackage.a63
    public final void a() {
        Iterator it = this.X.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((wg7) it.next()).c();
        }
    }

    @Override // defpackage.a63
    public final void b() {
        Iterator it = this.X.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((wg7) it.next()).c();
        }
    }

    @Override // defpackage.a63
    public final void c() {
        Iterator it = this.X.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((wg7) it.next()).c();
        }
    }

    @Override // defpackage.cf7
    public final void s(km0 km0Var) {
        km0Var.getClass();
        Iterator it = this.X.iterator();
        it.getClass();
        while (it.hasNext()) {
            wg7 wg7Var = (wg7) it.next();
            long jH = km0Var.h();
            synchronized (wg7Var) {
                if (wg7Var.m0 == null) {
                    wg7Var.m0 = new rf7(jH);
                }
            }
        }
    }
}
