package defpackage;

import java.util.Iterator;
import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class cq0 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ hq0 Y;

    public /* synthetic */ cq0(hq0 hq0Var, lu1 lu1Var) {
        this.X = (byte) 0;
        this.Y = hq0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.X;
        hq0 hq0Var = this.Y;
        switch (b) {
            case 0:
                i81.x1(hq0Var.k).isEmpty();
                return;
            case 1:
                Iterator it = hq0Var.k.iterator();
                while (it.hasNext()) {
                    hq0Var.a(((xo0) it.next()).a());
                }
                return;
            default:
                synchronized (hq0Var.d) {
                    try {
                        ScheduledFuture scheduledFuture = hq0Var.e;
                        if (scheduledFuture != null) {
                            scheduledFuture.cancel(false);
                        }
                        o32.z("CameraPresencePrvdr", "Starting new refresh-with-retries sequence.");
                        hq0Var.d(3, hq0Var.k);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }

    public /* synthetic */ cq0(hq0 hq0Var, byte b) {
        this.X = b;
        this.Y = hq0Var;
    }
}
