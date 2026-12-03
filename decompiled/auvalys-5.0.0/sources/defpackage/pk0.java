package defpackage;

import android.app.ForegroundServiceStartNotAllowedException;
import android.hardware.camera2.CameraExtensionCharacteristics;
import android.hardware.camera2.CameraExtensionSession;
import android.media.MediaDrm;
import android.view.ScrollCaptureSession;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class pk0 {
    public static /* bridge */ /* synthetic */ Class B() {
        return CameraExtensionSession.class;
    }

    public static /* bridge */ /* synthetic */ ForegroundServiceStartNotAllowedException c(IllegalStateException illegalStateException) {
        return (ForegroundServiceStartNotAllowedException) illegalStateException;
    }

    public static /* bridge */ /* synthetic */ CameraExtensionCharacteristics f(Object obj) {
        return (CameraExtensionCharacteristics) obj;
    }

    public static /* bridge */ /* synthetic */ CameraExtensionSession g(Object obj) {
        return (CameraExtensionSession) obj;
    }

    public static /* bridge */ /* synthetic */ MediaDrm.PlaybackComponent i(Object obj) {
        return (MediaDrm.PlaybackComponent) obj;
    }

    public static /* bridge */ /* synthetic */ ScrollCaptureSession m(Object obj) {
        return (ScrollCaptureSession) obj;
    }

    public static /* bridge */ /* synthetic */ Class o() {
        return CameraExtensionCharacteristics.class;
    }

    public static /* bridge */ /* synthetic */ boolean z(IllegalStateException illegalStateException) {
        return illegalStateException instanceof ForegroundServiceStartNotAllowedException;
    }
}
