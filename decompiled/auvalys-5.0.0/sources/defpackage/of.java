package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.OutputConfiguration;
import android.os.Handler;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class of implements hn0 {
    public final qf X;
    public final CameraCaptureSession Y;
    public final fm0 Z;
    public final Handler h0;

    public of(qf qfVar, CameraCaptureSession cameraCaptureSession, fm0 fm0Var, Handler handler) {
        fm0Var.getClass();
        handler.getClass();
        this.X = qfVar;
        this.Y = cameraCaptureSession;
        this.Z = fm0Var;
        this.h0 = handler;
        my myVar = ip0.a;
        myVar.getClass();
        my.b.incrementAndGet(myVar);
    }

    @Override // defpackage.hn0
    public final boolean L() {
        dj9 dj9Var;
        xa2 xa2Var = xa2.NANOSECONDS;
        String str = this.X.Z;
        String strM = u06.m("CXCP#abortCaptures-", str);
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            Trace.beginSection(strM);
            fm0 fm0Var = this.Z;
            try {
                this.Y.abortCaptures();
                dj9Var = dj9.a;
            } catch (Exception e) {
                if (e instanceof CameraAccessException) {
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
        } finally {
            Trace.endSection();
            long jElapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos();
            ww1 ww1Var = ta2.Y;
            fo0.A(strM, " - ", String.format(null, "%.3f ms", Arrays.copyOf(new Object[]{wl1.j(jElapsedRealtimeNanos2, jElapsedRealtimeNanos, xa2Var)}, 1)), "CXCP");
        }
    }

    @Override // defpackage.hn0
    public final yn0 T() {
        return this.X;
    }

    @Override // defpackage.hn0
    public final boolean c0(List list) {
        dj9 dj9Var;
        xa2 xa2Var = xa2.NANOSECONDS;
        String str = this.X.Z;
        String strM = u06.m("CXCP#finalizeOutputConfigurations-", str);
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            Trace.beginSection(strM);
            fm0 fm0Var = this.Z;
            try {
                CameraCaptureSession cameraCaptureSession = this.Y;
                ArrayList arrayList = new ArrayList(j81.r0(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add((OutputConfiguration) ((jj) it.next()).e(OutputConfiguration.class));
                }
                cameraCaptureSession.finalizeOutputConfigurations(arrayList);
                dj9Var = dj9.a;
            } catch (Exception e) {
                if (e instanceof CameraAccessException) {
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
            Trace.endSection();
            long jElapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos();
            ww1 ww1Var = ta2.Y;
            fo0.A(strM, " - ", String.format(null, "%.3f ms", Arrays.copyOf(new Object[]{wl1.j(jElapsedRealtimeNanos2, jElapsedRealtimeNanos, xa2Var)}, 1)), "CXCP");
            return dj9Var != null;
        } catch (Throwable th) {
            Trace.endSection();
            long jElapsedRealtimeNanos3 = SystemClock.elapsedRealtimeNanos();
            ww1 ww1Var2 = ta2.Y;
            fo0.A(strM, " - ", String.format(null, "%.3f ms", Arrays.copyOf(new Object[]{wl1.j(jElapsedRealtimeNanos3, jElapsedRealtimeNanos, xa2Var)}, 1)), "CXCP");
            throw th;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.Y.close();
    }

    @Override // defpackage.tj9
    public Object e(Class cls) {
        if (cls.equals(CameraCaptureSession.class)) {
            return this.Y;
        }
        return null;
    }

    @Override // defpackage.hn0
    public final boolean e0() {
        dj9 dj9Var;
        xa2 xa2Var = xa2.NANOSECONDS;
        String str = this.X.Z;
        String strM = u06.m("CXCP#stopRepeating-", str);
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            Trace.beginSection(strM);
            fm0 fm0Var = this.Z;
            try {
                this.Y.stopRepeating();
                dj9Var = dj9.a;
            } catch (Exception e) {
                if (e instanceof CameraAccessException) {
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
        } finally {
            Trace.endSection();
            long jElapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos();
            ww1 ww1Var = ta2.Y;
            fo0.A(strM, " - ", String.format(null, "%.3f ms", Arrays.copyOf(new Object[]{wl1.j(jElapsedRealtimeNanos2, jElapsedRealtimeNanos, xa2Var)}, 1)), "CXCP");
        }
    }

    @Override // defpackage.hn0
    public final Surface getInputSurface() {
        return this.Y.getInputSurface();
    }

    @Override // defpackage.hn0
    public final Integer l0(ArrayList arrayList, CameraCaptureSession.CaptureCallback captureCallback) {
        Integer numValueOf;
        xa2 xa2Var = xa2.NANOSECONDS;
        String str = this.X.Z;
        String strM = u06.m("CXCP#setRepeatingBurst-", str);
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            Trace.beginSection(strM);
            fm0 fm0Var = this.Z;
            try {
                numValueOf = Integer.valueOf(this.Y.setRepeatingBurst(arrayList, captureCallback, this.h0));
            } catch (Exception e) {
                int i = 0;
                if (e instanceof CameraAccessException) {
                    Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                    CameraAccessException cameraAccessException = (CameraAccessException) e;
                    int reason = cameraAccessException.getReason();
                    if (reason == 1) {
                        i = 3;
                    } else if (reason == 2) {
                        i = 6;
                    } else if (reason != 3) {
                        if (reason == 4) {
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
                numValueOf = null;
            }
            return numValueOf;
        } finally {
            Trace.endSection();
            long jElapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos();
            ww1 ww1Var = ta2.Y;
            fo0.A(strM, " - ", String.format(null, "%.3f ms", Arrays.copyOf(new Object[]{wl1.j(jElapsedRealtimeNanos2, jElapsedRealtimeNanos, xa2Var)}, 1)), "CXCP");
        }
    }

    @Override // defpackage.hn0
    public final Integer p0(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) {
        Integer numValueOf;
        xa2 xa2Var = xa2.NANOSECONDS;
        captureRequest.getClass();
        String str = this.X.Z;
        String strM = u06.m("CXCP#setRepeatingRequest-", str);
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            Trace.beginSection(strM);
            fm0 fm0Var = this.Z;
            try {
                numValueOf = Integer.valueOf(this.Y.setRepeatingRequest(captureRequest, captureCallback, this.h0));
            } catch (Exception e) {
                int i = 0;
                if (e instanceof CameraAccessException) {
                    Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                    CameraAccessException cameraAccessException = (CameraAccessException) e;
                    int reason = cameraAccessException.getReason();
                    if (reason == 1) {
                        i = 3;
                    } else if (reason == 2) {
                        i = 6;
                    } else if (reason != 3) {
                        if (reason == 4) {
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
                numValueOf = null;
            }
            return numValueOf;
        } finally {
            Trace.endSection();
            long jElapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos();
            ww1 ww1Var = ta2.Y;
            fo0.A(strM, " - ", String.format(null, "%.3f ms", Arrays.copyOf(new Object[]{wl1.j(jElapsedRealtimeNanos2, jElapsedRealtimeNanos, xa2Var)}, 1)), "CXCP");
        }
    }

    @Override // defpackage.hn0
    public final Integer t0(ArrayList arrayList, CameraCaptureSession.CaptureCallback captureCallback) {
        Integer numValueOf;
        xa2 xa2Var = xa2.NANOSECONDS;
        String str = this.X.Z;
        String strM = u06.m("CXCP#captureBurst-", str);
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            Trace.beginSection(strM);
            fm0 fm0Var = this.Z;
            try {
                numValueOf = Integer.valueOf(this.Y.captureBurst(arrayList, captureCallback, this.h0));
            } catch (Exception e) {
                int i = 0;
                if (e instanceof CameraAccessException) {
                    Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                    CameraAccessException cameraAccessException = (CameraAccessException) e;
                    int reason = cameraAccessException.getReason();
                    if (reason == 1) {
                        i = 3;
                    } else if (reason == 2) {
                        i = 6;
                    } else if (reason != 3) {
                        if (reason == 4) {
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
                numValueOf = null;
            }
            return numValueOf;
        } finally {
            Trace.endSection();
            long jElapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos();
            ww1 ww1Var = ta2.Y;
            fo0.A(strM, " - ", String.format(null, "%.3f ms", Arrays.copyOf(new Object[]{wl1.j(jElapsedRealtimeNanos2, jElapsedRealtimeNanos, xa2Var)}, 1)), "CXCP");
        }
    }

    @Override // defpackage.hn0
    public final Integer u(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) {
        Integer numValueOf;
        xa2 xa2Var = xa2.NANOSECONDS;
        captureRequest.getClass();
        String str = this.X.Z;
        String strM = u06.m("CXCP#capture-", str);
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            Trace.beginSection(strM);
            fm0 fm0Var = this.Z;
            try {
                numValueOf = Integer.valueOf(this.Y.capture(captureRequest, captureCallback, this.h0));
            } catch (Exception e) {
                int i = 0;
                if (e instanceof CameraAccessException) {
                    Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                    CameraAccessException cameraAccessException = (CameraAccessException) e;
                    int reason = cameraAccessException.getReason();
                    if (reason == 1) {
                        i = 3;
                    } else if (reason == 2) {
                        i = 6;
                    } else if (reason != 3) {
                        if (reason == 4) {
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
                numValueOf = null;
            }
            return numValueOf;
        } finally {
            Trace.endSection();
            long jElapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos();
            ww1 ww1Var = ta2.Y;
            fo0.A(strM, " - ", String.format(null, "%.3f ms", Arrays.copyOf(new Object[]{wl1.j(jElapsedRealtimeNanos2, jElapsedRealtimeNanos, xa2Var)}, 1)), "CXCP");
        }
    }
}
