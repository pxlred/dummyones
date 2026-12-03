package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.view.Surface;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public interface hn0 extends tj9, AutoCloseable {
    boolean L();

    yn0 T();

    boolean c0(List list);

    boolean e0();

    Surface getInputSurface();

    Integer l0(ArrayList arrayList, CameraCaptureSession.CaptureCallback captureCallback);

    Integer p0(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback);

    Integer t0(ArrayList arrayList, CameraCaptureSession.CaptureCallback captureCallback);

    Integer u(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback);
}
