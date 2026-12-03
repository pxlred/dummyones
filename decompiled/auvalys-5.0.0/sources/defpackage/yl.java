package defpackage;

import android.os.Handler;
import android.view.Choreographer;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yl extends bm1 {
    public static final sw8 q0 = new sw8(new w6(14));
    public static final wl r0 = new wl((byte) 0);
    public final Choreographer Z;
    public final Handler h0;
    public boolean m0;
    public boolean n0;
    public final am p0;
    public final Object i0 = new Object();
    public final et j0 = new et();
    public ArrayList k0 = new ArrayList();
    public ArrayList l0 = new ArrayList();
    public final xl o0 = new xl(this);

    public yl(Choreographer choreographer, Handler handler) {
        this.Z = choreographer;
        this.h0 = handler;
        this.p0 = new am(choreographer, this);
    }

    @Override // defpackage.bm1
    public final void C0(zl1 zl1Var, Runnable runnable) {
        synchronized (this.i0) {
            this.j0.addLast(runnable);
            if (!this.m0) {
                this.m0 = true;
                this.h0.post(this.o0);
                if (!this.n0) {
                    this.n0 = true;
                    this.Z.postFrameCallback(this.o0);
                }
            }
        }
    }

    public final void G0() {
        Runnable runnable;
        boolean z;
        do {
            synchronized (this.i0) {
                et etVar = this.j0;
                runnable = (Runnable) (etVar.isEmpty() ? null : etVar.removeFirst());
            }
            while (runnable != null) {
                runnable.run();
                synchronized (this.i0) {
                    et etVar2 = this.j0;
                    runnable = (Runnable) (etVar2.isEmpty() ? null : etVar2.removeFirst());
                }
            }
            synchronized (this.i0) {
                if (this.j0.isEmpty()) {
                    z = false;
                    this.m0 = false;
                } else {
                    z = true;
                }
            }
        } while (z);
    }
}
