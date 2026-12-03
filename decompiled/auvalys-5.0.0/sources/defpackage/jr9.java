package defpackage;

import android.view.Choreographer;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jr9 extends ir9 implements Choreographer.FrameCallback {
    @Override // defpackage.ir9
    public final void a() {
        long refreshRate;
        this.Y.registerDisplayListener(this, ao9.m(null));
        this.X.postFrameCallback(this);
        if (this.Y.getDisplay(0) != null) {
            refreshRate = (long) (1.0E9d / r0.getRefreshRate());
        } else {
            r55.p0("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            refreshRate = -9223372036854775807L;
        }
        this.h0 = refreshRate;
    }

    @Override // defpackage.ir9
    public final void b() {
        this.Y.unregisterDisplayListener(this);
        this.X.removeFrameCallback(this);
        this.Z = -9223372036854775807L;
        this.h0 = -9223372036854775807L;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.Z = j;
        this.X.postFrameCallbackDelayed(this, 500L);
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
        long refreshRate;
        if (i == 0) {
            this.X.postFrameCallback(this);
            if (this.Y.getDisplay(0) != null) {
                refreshRate = (long) (1.0E9d / r5.getRefreshRate());
            } else {
                r55.p0("VideoFrameReleaseHelper", "Unable to query display refresh rate");
                refreshRate = -9223372036854775807L;
            }
            this.h0 = refreshRate;
        }
    }
}
