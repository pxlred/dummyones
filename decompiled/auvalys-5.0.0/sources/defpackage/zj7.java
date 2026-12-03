package defpackage;

import android.os.HandlerThread;
import android.view.OrientationEventListener;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class zj7 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ OrientationEventListener Y;
    public final /* synthetic */ HandlerThread Z;

    public /* synthetic */ zj7(OrientationEventListener orientationEventListener, HandlerThread handlerThread, byte b) {
        this.X = b;
        this.Y = orientationEventListener;
        this.Z = handlerThread;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.X;
        HandlerThread handlerThread = this.Z;
        OrientationEventListener orientationEventListener = this.Y;
        switch (b) {
            case 0:
                if (orientationEventListener != null) {
                    orientationEventListener.disable();
                }
                if (handlerThread != null) {
                    handlerThread.quitSafely();
                    break;
                }
                break;
            default:
                if (orientationEventListener != null) {
                    orientationEventListener.disable();
                }
                if (handlerThread != null) {
                    handlerThread.quitSafely();
                    break;
                }
                break;
        }
    }
}
