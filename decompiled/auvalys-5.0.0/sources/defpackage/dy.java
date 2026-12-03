package defpackage;

import android.os.HandlerThread;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class dy implements vr8 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ int Y;

    public /* synthetic */ dy(int i, byte b) {
        this.X = b;
        this.Y = i;
    }

    @Override // defpackage.vr8
    public final Object get() {
        byte b = this.X;
        int i = this.Y;
        switch (b) {
            case 0:
                return new HandlerThread(ey.c(i, "ExoPlayer:MediaCodecAsyncAdapter:"));
            default:
                return new HandlerThread(ey.c(i, "ExoPlayer:MediaCodecQueueingThread:"));
        }
    }
}
