package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hm0 extends n85 {
    public static final i30 A0;
    public static final i30 l0;
    public static final i30 m0;
    public static final i30 n0;
    public static final i30 o0;
    public static final i30 p0;
    public static final i30 q0;
    public static final i30 r0;
    public static final i30 s0;
    public static final i30 t0;
    public static final i30 u0;
    public static final i30 v0;
    public static final i30 w0;
    public static final i30 x0;
    public static final i30 y0;
    public static final i30 z0;

    static {
        Class cls = Integer.TYPE;
        cls.getClass();
        l0 = new i30("camera2.captureRequest.templateType", cls, null);
        m0 = new i30("camera2.cameraDevice.stateCallback", CameraDevice.StateCallback.class, null);
        n0 = new i30("camera2.cameraCaptureSession.stateCallback", CameraCaptureSession.StateCallback.class, null);
        o0 = new i30("camera2.cameraCaptureSession.captureCallback", CameraCaptureSession.CaptureCallback.class, null);
        p0 = new i30("camera2.cameraCaptureSession.repeatingCaptureCallback", CameraCaptureSession.CaptureCallback.class, null);
        Class cls2 = Long.TYPE;
        cls2.getClass();
        q0 = new i30("camera2.cameraCaptureSession.streamUseCase", cls2, null);
        r0 = new i30("camera2.cameraCaptureSession.streamUseHint", cls2, null);
        s0 = new i30("camera2.cameraCaptureSession.physicalCameraId", String.class, null);
        t0 = new i30("camera2.cameraCaptureSession.timestampBase", cls, null);
        u0 = new i30("camera2.cameraCaptureSession.dynamicRangeProfile", cls2, null);
        v0 = new i30("camera2.cameraCaptureSession.surfaceGroupId", cls, null);
        w0 = new i30("camera2.cameraCaptureSession.stillCaptureCallback", CameraCaptureSession.CaptureCallback.class, null);
        x0 = new i30("camera2.cameraCaptureSession.colorSpace", cls, null);
        y0 = new i30("camera2.cameraCaptureSession.mirrorMode", cls, null);
        z0 = new i30("camera2.cameraCaptureSession.sessionType", cls, null);
        A0 = new i30("camera2.cameraCaptureSession.sensorPixelModesUsed", Set.class, null);
    }

    public static CameraCaptureSession.CaptureCallback M(hm0 hm0Var) {
        return (CameraCaptureSession.CaptureCallback) ((wg1) hm0Var.Y).a(o0, null);
    }

    public static CameraCaptureSession.CaptureCallback N(hm0 hm0Var) {
        return (CameraCaptureSession.CaptureCallback) ((wg1) hm0Var.Y).a(p0, null);
    }

    public final int L(int i) {
        Object objA = ((wg1) this.Y).a(l0, Integer.valueOf(i));
        objA.getClass();
        return ((Number) objA).intValue();
    }
}
