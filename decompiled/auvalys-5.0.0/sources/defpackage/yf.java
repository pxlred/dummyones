package defpackage;

import android.hardware.camera2.CaptureFailure;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yf implements nf7 {
    public final CaptureFailure X;
    public final int Y;
    public final boolean Z;

    public yf(km0 km0Var, CaptureFailure captureFailure) {
        km0Var.getClass();
        this.X = captureFailure;
        captureFailure.getFrameNumber();
        this.Y = captureFailure.getReason();
        this.Z = captureFailure.wasImageCaptured();
    }

    @Override // defpackage.nf7
    public final boolean B() {
        return this.Z;
    }

    @Override // defpackage.nf7
    public final int H() {
        return this.Y;
    }

    @Override // defpackage.tj9
    public final Object e(Class cls) {
        if (cls.equals(CaptureFailure.class)) {
            return this.X;
        }
        return null;
    }
}
