package defpackage;

import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.view.Choreographer;
import android.view.Choreographer$VsyncCallback;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kr9 extends ir9 implements Choreographer$VsyncCallback {
    public final Handler i0;

    public kr9(Choreographer choreographer, DisplayManager displayManager) {
        super(choreographer, displayManager);
        this.i0 = ao9.m(null);
    }

    @Override // defpackage.ir9
    public final void a() {
        this.Y.registerDisplayListener(this, ao9.m(null));
        this.X.postVsyncCallback(this);
    }

    @Override // defpackage.ir9
    public final void b() {
        this.Y.unregisterDisplayListener(this);
        this.i0.removeCallbacksAndMessages(null);
        this.X.removeVsyncCallback(this);
        this.Z = -9223372036854775807L;
        this.h0 = -9223372036854775807L;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
        if (i == 0) {
            this.X.postVsyncCallback(this);
        }
    }

    public final void onVsync(Choreographer.FrameData frameData) {
        this.Z = frameData.getFrameTimeNanos();
        Choreographer.FrameTimeline[] frameTimelines = frameData.getFrameTimelines();
        if (frameTimelines.length >= 2) {
            long expectedPresentationTimeNanos = frameTimelines[1].getExpectedPresentationTimeNanos() - frameTimelines[0].getExpectedPresentationTimeNanos();
            this.h0 = expectedPresentationTimeNanos != 0 ? expectedPresentationTimeNanos : -9223372036854775807L;
        } else {
            this.h0 = -9223372036854775807L;
        }
        this.i0.postDelayed(new xx8((Object) this, (byte) 6), 500L);
    }
}
