package defpackage;

import android.hardware.camera2.CameraConstrainedHighSpeedCaptureSession;
import android.os.Handler;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pf extends of {
    public final CameraConstrainedHighSpeedCaptureSession i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pf(qf qfVar, CameraConstrainedHighSpeedCaptureSession cameraConstrainedHighSpeedCaptureSession, fm0 fm0Var, Handler handler) {
        super(qfVar, cameraConstrainedHighSpeedCaptureSession, fm0Var, handler);
        fm0Var.getClass();
        handler.getClass();
        this.i0 = cameraConstrainedHighSpeedCaptureSession;
    }

    @Override // defpackage.of, defpackage.tj9
    public final Object e(Class cls) {
        return cls.equals(CameraConstrainedHighSpeedCaptureSession.class) ? this.i0 : super.e(cls);
    }
}
