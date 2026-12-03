package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraExtensionSession;
import android.hardware.camera2.CaptureRequest;
import android.os.Build;
import android.util.Log;
import android.view.Surface;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sf implements hn0, tj9, AutoCloseable {
    public final qf X;
    public final CameraExtensionSession Y;
    public final fm0 Z;
    public final nu3 h0;
    public final oy i0;
    public final HashMap j0;

    public sf(qf qfVar, CameraExtensionSession cameraExtensionSession, fm0 fm0Var, nu3 nu3Var) {
        fm0Var.getClass();
        this.X = qfVar;
        this.Y = cameraExtensionSession;
        this.Z = fm0Var;
        this.h0 = nu3Var;
        my myVar = ip0.a;
        myVar.getClass();
        my.b.incrementAndGet(myVar);
        this.i0 = rw.v();
        this.j0 = new HashMap();
    }

    @Override // defpackage.hn0
    public final boolean L() {
        return false;
    }

    @Override // defpackage.hn0
    public final yn0 T() {
        return this.X;
    }

    @Override // defpackage.hn0
    public final boolean c0(List list) {
        Log.w("CXCP", "CameraExtensionSession does not support finalizeOutputConfigurations()");
        return false;
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws CameraAccessException {
        this.Y.close();
    }

    @Override // defpackage.tj9
    public final Object e(Class cls) {
        if (cls.equals(pk0.B())) {
            return this.Y;
        }
        return null;
    }

    @Override // defpackage.hn0
    public final boolean e0() throws Exception {
        dj9 dj9Var;
        String str = this.X.Z;
        try {
            this.Y.stopRepeating();
            dj9Var = dj9.a;
        } catch (Exception e) {
            boolean z = e instanceof CameraAccessException;
            fm0 fm0Var = this.Z;
            if (z) {
                Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                CameraAccessException cameraAccessException = (CameraAccessException) e;
                int reason = cameraAccessException.getReason();
                int i = 3;
                if (reason != 1) {
                    if (reason == 2) {
                        i = 6;
                    } else if (reason == 3) {
                        i = 0;
                    } else if (reason == 4) {
                        i = 1;
                    } else if (reason != 5) {
                        Log.w("CXCP", "Unexpected CameraAccessException: " + cameraAccessException);
                        i = 11;
                    } else {
                        i = 2;
                    }
                }
                fm0Var.a(i, str, true);
            } else if ((e instanceof IllegalArgumentException) || (e instanceof SecurityException) || (e instanceof UnsupportedOperationException) || (e instanceof NullPointerException)) {
                Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                fm0Var.a(9, str, false);
            } else {
                if (!(e instanceof IllegalStateException)) {
                    throw e;
                }
                Log.d("CXCP", "Failed to execute call: Camera may be closed");
            }
            dj9Var = null;
        }
        return dj9Var != null;
    }

    @Override // defpackage.hn0
    public final Surface getInputSurface() {
        return null;
    }

    @Override // defpackage.hn0
    public final Integer l0(ArrayList arrayList, CameraCaptureSession.CaptureCallback captureCallback) {
        if (arrayList.size() == 1) {
            return p0((CaptureRequest) i81.i1(arrayList), captureCallback);
        }
        qi0.p("CameraExtensionSession does not support setRepeatingBurst for more than oneCaptureRequest");
        return null;
    }

    @Override // defpackage.hn0
    public final Integer p0(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) throws Exception {
        captureRequest.getClass();
        String str = this.X.Z;
        try {
            int i = Build.VERSION.SDK_INT;
            CameraExtensionSession cameraExtensionSession = this.Y;
            nu3 nu3Var = this.h0;
            return Integer.valueOf(i >= 33 ? cameraExtensionSession.setRepeatingRequest(captureRequest, nu3Var, new rf(this, (zk0) captureCallback)) : cameraExtensionSession.setRepeatingRequest(captureRequest, nu3Var, new rf(this, (zk0) captureCallback, new LinkedHashMap())));
        } catch (Exception e) {
            boolean z = e instanceof CameraAccessException;
            int i2 = 0;
            fm0 fm0Var = this.Z;
            if (!z) {
                if (!(e instanceof IllegalArgumentException) && !(e instanceof SecurityException) && !(e instanceof UnsupportedOperationException) && !(e instanceof NullPointerException)) {
                    if (!(e instanceof IllegalStateException)) {
                        throw e;
                    }
                    Log.d("CXCP", "Failed to execute call: Camera may be closed");
                    return null;
                }
                Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                fm0Var.a(9, str, false);
                return null;
            }
            Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
            CameraAccessException cameraAccessException = (CameraAccessException) e;
            int reason = cameraAccessException.getReason();
            if (reason == 1) {
                i2 = 3;
            } else if (reason == 2) {
                i2 = 6;
            } else if (reason != 3) {
                if (reason == 4) {
                    i2 = 1;
                } else if (reason != 5) {
                    Log.w("CXCP", "Unexpected CameraAccessException: " + cameraAccessException);
                    i2 = 11;
                } else {
                    i2 = 2;
                }
            }
            fm0Var.a(i2, str, true);
            return null;
        }
    }

    @Override // defpackage.hn0
    public final Integer t0(ArrayList arrayList, CameraCaptureSession.CaptureCallback captureCallback) throws Exception {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            u((CaptureRequest) obj, captureCallback);
        }
        return null;
    }

    @Override // defpackage.hn0
    public final Integer u(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) throws Exception {
        captureRequest.getClass();
        String str = this.X.Z;
        try {
            int i = Build.VERSION.SDK_INT;
            CameraExtensionSession cameraExtensionSession = this.Y;
            nu3 nu3Var = this.h0;
            return Integer.valueOf(i >= 33 ? cameraExtensionSession.capture(captureRequest, nu3Var, new rf(this, (zk0) captureCallback)) : cameraExtensionSession.capture(captureRequest, nu3Var, new rf(this, (zk0) captureCallback, new LinkedHashMap())));
        } catch (Exception e) {
            boolean z = e instanceof CameraAccessException;
            int i2 = 0;
            fm0 fm0Var = this.Z;
            if (!z) {
                if (!(e instanceof IllegalArgumentException) && !(e instanceof SecurityException) && !(e instanceof UnsupportedOperationException) && !(e instanceof NullPointerException)) {
                    if (!(e instanceof IllegalStateException)) {
                        throw e;
                    }
                    Log.d("CXCP", "Failed to execute call: Camera may be closed");
                    return null;
                }
                Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                fm0Var.a(9, str, false);
                return null;
            }
            Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
            CameraAccessException cameraAccessException = (CameraAccessException) e;
            int reason = cameraAccessException.getReason();
            if (reason == 1) {
                i2 = 3;
            } else if (reason == 2) {
                i2 = 6;
            } else if (reason != 3) {
                if (reason == 4) {
                    i2 = 1;
                } else if (reason != 5) {
                    Log.w("CXCP", "Unexpected CameraAccessException: " + cameraAccessException);
                    i2 = 11;
                } else {
                    i2 = 2;
                }
            }
            fm0Var.a(i2, str, true);
            return null;
        }
    }
}
