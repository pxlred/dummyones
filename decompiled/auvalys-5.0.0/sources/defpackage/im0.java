package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraExtensionCharacteristics;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.os.SystemClock;
import android.os.Trace;
import android.util.ArrayMap;
import android.util.Log;
import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class im0 {
    public final Context a;
    public final x89 b;
    public final qb6 c;
    public final hx8 d;
    public final ArrayMap e;
    public final ArrayMap f;
    public final ArrayMap g;

    public im0(Context context, x89 x89Var, qb6 qb6Var, hx8 hx8Var) {
        x89Var.getClass();
        qb6Var.getClass();
        hx8Var.getClass();
        this.a = context;
        this.b = x89Var;
        this.c = qb6Var;
        this.d = hx8Var;
        this.e = new ArrayMap();
        this.f = new ArrayMap();
        this.g = new ArrayMap();
    }

    public final lp0 a(String str) {
        lp0 lp0VarC;
        str.getClass();
        try {
            Trace.beginSection(vo0.b(str).concat("#awaitMetadata"));
            synchronized (this.e) {
                lp0VarC = (lp0) this.e.get(str);
                if (lp0VarC == null) {
                    if (f()) {
                        lp0VarC = c(str, true);
                    } else {
                        lp0VarC = c(str, false);
                        this.e.put(str, lp0VarC);
                    }
                }
            }
            return lp0VarC;
        } finally {
            Trace.endSection();
        }
    }

    public final rk0 b(int i, String str, boolean z) {
        String str2;
        this.d.getClass();
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            Trace.beginSection(vo0.b(str).concat("#readCameraExtensionMetadata"));
            try {
                Log.d("CXCP", "Loading extension metadata for ".concat(vo0.b(str)));
                rk0 rk0Var = new rk0(str, i, d(str));
                long jElapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos();
                ww1 ww1Var = ta2.Y;
                long jC0 = o32.c0(jElapsedRealtimeNanos2 - jElapsedRealtimeNanos, xa2.NANOSECONDS);
                if (!z) {
                    str2 = "";
                } else {
                    if (!z) {
                        throw new id1();
                    }
                    str2 = " (redacted)";
                }
                Log.i("CXCP", "Loaded extension metadata for " + vo0.b(str) + " in " + String.format(null, "%.3f ms", Arrays.copyOf(new Object[]{Double.valueOf(ta2.i(jC0))}, 1)) + str2);
                return rk0Var;
            } catch (Throwable th) {
                throw new IllegalStateException("Failed to load extension metadata for " + vo0.b(str) + "!", th);
            }
        } finally {
            Trace.endSection();
        }
    }

    public final uk0 c(String str, boolean z) {
        String str2;
        this.d.getClass();
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            Trace.beginSection(vo0.b(str).concat("#readCameraMetadata"));
            String methodName = null;
            try {
                Log.d("CXCP", "Loading metadata for ".concat(vo0.b(str)));
                Object systemService = this.a.getSystemService("camera");
                systemService.getClass();
                CameraCharacteristics cameraCharacteristics = ((CameraManager) systemService).getCameraCharacteristics(str);
                cameraCharacteristics.getClass();
                uk0 uk0Var = new uk0(str, cameraCharacteristics, this, (Build.VERSION.SDK_INT < 32 || cameraCharacteristics.get(CameraCharacteristics.INFO_DEVICE_STATE_SENSOR_ORIENTATION_MAP) == null) ? le2.X : kz7.z0(CameraCharacteristics.SENSOR_ORIENTATION));
                long jElapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos();
                ww1 ww1Var = ta2.Y;
                long jC0 = o32.c0(jElapsedRealtimeNanos2 - jElapsedRealtimeNanos, xa2.NANOSECONDS);
                if (!z) {
                    str2 = "";
                } else {
                    if (!z) {
                        throw new id1();
                    }
                    str2 = " (redacted)";
                }
                Log.i("CXCP", "Loaded metadata for " + vo0.b(str) + " in " + String.format(null, "%.3f ms", Arrays.copyOf(new Object[]{Double.valueOf(ta2.i(jC0))}, 1)) + str2);
                return uk0Var;
            } catch (Throwable th) {
                if (Build.VERSION.SDK_INT == 28) {
                    boolean zO0 = false;
                    if (th instanceof RuntimeException) {
                        StackTraceElement[] stackTrace = th.getStackTrace();
                        stackTrace.getClass();
                        if (stackTrace.length != 0) {
                            methodName = stackTrace[0].getMethodName();
                        }
                        zO0 = tt3.o0(methodName, "_enableShutterSound");
                    }
                    if (zO0) {
                        throw new y42("Failed to load metadata: Do Not Disturb mode is on!");
                    }
                }
                throw new IllegalStateException("Failed to load metadata for " + vo0.b(str) + "!", th);
            }
        } finally {
            Trace.endSection();
        }
    }

    public final CameraExtensionCharacteristics d(String str) {
        synchronized (this.g) {
            CameraExtensionCharacteristics cameraExtensionCharacteristicsF = pk0.f(this.g.get(str));
            if (cameraExtensionCharacteristicsF != null) {
                return cameraExtensionCharacteristicsF;
            }
            Log.d("CXCP", "Retrieving CameraExtensionCharacteristics for ".concat(vo0.b(str)));
            Object systemService = this.a.getSystemService("camera");
            systemService.getClass();
            str.getClass();
            CameraExtensionCharacteristics cameraExtensionCharacteristics = ((CameraManager) systemService).getCameraExtensionCharacteristics(str);
            cameraExtensionCharacteristics.getClass();
            this.g.put(str, cameraExtensionCharacteristics);
            return cameraExtensionCharacteristics;
        }
    }

    public final Object e(String str, fk1 fk1Var) {
        synchronized (this.e) {
            lp0 lp0Var = (lp0) this.e.get(str);
            return lp0Var != null ? lp0Var : rr5.x0(this.b.d, new c7((Object) this, (Object) str, (ek1) null, (byte) 7), fk1Var);
        }
    }

    public final boolean f() {
        boolean z;
        qb6 qb6Var = this.c;
        qb6Var.getClass();
        if (tt3.o0(Build.FINGERPRINT, "robolectric")) {
            z = true;
        } else {
            if (!qb6Var.b) {
                Trace.beginSection("CXCP#checkCameraPermission");
                if (qb6Var.a.checkSelfPermission("android.permission.CAMERA") == 0) {
                    qb6Var.b = true;
                }
                Trace.endSection();
            }
            z = qb6Var.b;
        }
        return !z;
    }
}
