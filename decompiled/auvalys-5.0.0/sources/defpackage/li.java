package defpackage;

import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class li implements mi5, tj9 {
    public final CaptureResult X;
    public final String Y;

    public li(CaptureResult captureResult, String str) {
        captureResult.getClass();
        str.getClass();
        this.X = captureResult;
        this.Y = str;
    }

    @Override // defpackage.tj9
    public final Object e(Class cls) {
        boolean zEquals = cls.equals(CaptureResult.class);
        CaptureResult captureResult = this.X;
        if (zEquals) {
            captureResult.getClass();
            return captureResult;
        }
        if (!cls.equals(TotalCaptureResult.class) || captureResult == null) {
            return null;
        }
        return captureResult;
    }

    public final String toString() {
        StringBuilder sbQ = wl1.q("FrameMetadata(camera: ", vo0.b(this.Y), ", frameNumber: ", this.X.getFrameNumber());
        sbQ.append(")");
        return sbQ.toString();
    }
}
