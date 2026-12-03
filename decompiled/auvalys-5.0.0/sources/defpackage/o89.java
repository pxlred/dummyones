package defpackage;

import android.os.HandlerThread;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class o89 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ HandlerThread Y;

    public /* synthetic */ o89(HandlerThread handlerThread, byte b) {
        this.X = b;
        this.Y = handlerThread;
    }

    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        byte b = this.X;
        HandlerThread handlerThread = this.Y;
        switch (b) {
            case 0:
                handlerThread.quit();
                handlerThread.join(1000L);
                break;
            default:
                handlerThread.quitSafely();
                break;
        }
    }
}
