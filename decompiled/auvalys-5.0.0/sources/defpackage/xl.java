package defpackage;

import android.view.Choreographer;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xl implements Choreographer.FrameCallback, Runnable {
    public final /* synthetic */ yl X;

    public xl(yl ylVar) {
        this.X = ylVar;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.X.h0.removeCallbacks(this);
        this.X.G0();
        yl ylVar = this.X;
        synchronized (ylVar.i0) {
            if (ylVar.n0) {
                ylVar.n0 = false;
                ArrayList arrayList = ylVar.k0;
                ylVar.k0 = ylVar.l0;
                ylVar.l0 = arrayList;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((Choreographer.FrameCallback) arrayList.get(i)).doFrame(j);
                }
                arrayList.clear();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.X.G0();
        yl ylVar = this.X;
        synchronized (ylVar.i0) {
            if (ylVar.k0.isEmpty()) {
                ylVar.Z.removeFrameCallback(this);
                ylVar.n0 = false;
            }
        }
    }
}
