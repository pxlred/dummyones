package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class rm0 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ rr0 Y;
    public final /* synthetic */ CameraCaptureSession Z;
    public final /* synthetic */ CaptureRequest h0;
    public final /* synthetic */ CaptureResult i0;

    public /* synthetic */ rm0(rr0 rr0Var, CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureResult captureResult, byte b) {
        this.X = b;
        this.Y = rr0Var;
        this.Z = cameraCaptureSession;
        this.h0 = captureRequest;
        this.i0 = captureResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.X;
        CaptureResult captureResult = this.i0;
        CaptureRequest captureRequest = this.h0;
        CameraCaptureSession cameraCaptureSession = this.Z;
        rr0 rr0Var = this.Y;
        switch (b) {
            case 0:
                rr0Var.a.onCaptureProgressed(cameraCaptureSession, captureRequest, captureResult);
                break;
            default:
                rr0Var.a.onCaptureProgressed(cameraCaptureSession, captureRequest, captureResult);
                break;
        }
    }
}
