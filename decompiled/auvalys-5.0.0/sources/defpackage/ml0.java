package defpackage;

import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraDevice;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import android.view.Surface;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ml0 {
    public static final long d;
    public final x89 a;
    public final jm0 b;
    public final rh7 c;

    static {
        ww1 ww1Var = ta2.Y;
        d = o32.b0(7, xa2.SECONDS);
    }

    public ml0(x89 x89Var, jm0 jm0Var, rh7 rh7Var) {
        x89Var.getClass();
        jm0Var.getClass();
        rh7Var.getClass();
        this.a = x89Var;
        this.b = jm0Var;
        this.c = rh7Var;
    }

    public static void c(yn0 yn0Var) throws InterruptedException {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(640, 480);
        Surface surface = new Surface(surfaceTexture);
        ky kyVarT = rw.t(false);
        CountDownLatch countDownLatch = new CountDownLatch(1);
        if (yn0Var.f0(r55.Y(surface), new ll0(countDownLatch, kyVarT, surface, surfaceTexture))) {
            countDownLatch.await();
            return;
        }
        Log.e("CXCP", "Failed to create a blank capture session! Surfaces may not be disconnected properly.");
        if (kyVarT.a()) {
            surface.release();
            surfaceTexture.release();
        }
    }

    public final void a(yn0 yn0Var, CameraDevice cameraDevice, vf vfVar, f00 f00Var, boolean z, boolean z2) {
        t70 t70Var;
        f00Var.getClass();
        g76 g76Var = null;
        CameraDevice cameraDevice2 = yn0Var != null ? (CameraDevice) yn0Var.e(CameraDevice.class) : null;
        if (cameraDevice2 == null) {
            if (cameraDevice != null) {
                b(cameraDevice, vfVar);
                return;
            }
            return;
        }
        String id = cameraDevice2.getId();
        id.getClass();
        vo0.a(id);
        if (cameraDevice != null && !id.equals(cameraDevice.getId())) {
            w57.d(u06.o("Unwrapped camera device has camera ID ", id, ", but the wrapped camera device has camera ID ", cameraDevice.getId(), "!"));
            return;
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            yn0Var.getClass();
            if (i >= 30) {
                f00Var.e.remove(yn0Var);
            }
        }
        Log.d("CXCP", "handleQuirksBeforeClosing(" + cameraDevice2 + ")");
        String strS = yn0Var.s();
        if (z) {
            try {
                Trace.beginSection("Camera2DeviceCloserImpl#reopenCameraDevice");
                Log.d("CXCP", "Reopening camera device");
                b(cameraDevice2, vfVar);
                t70Var = this.c.a(strS, this);
            } finally {
            }
        } else {
            t70Var = new t70(yn0Var, vfVar);
        }
        yn0 yn0Var2 = t70Var.a;
        vf vfVar2 = t70Var.b;
        if (yn0Var2 == null || vfVar2 == null) {
            Log.e("CXCP", "Failed to retain an opened camera device!");
        } else {
            if (z2) {
                try {
                    Trace.beginSection("Camera2DeviceCloserImpl#createCaptureSession");
                    Log.d("CXCP", "Creating an empty capture session before closing ".concat(vo0.b(strS)));
                    c(yn0Var2);
                    Log.d("CXCP", "Created an empty capture session.");
                } finally {
                }
            }
            g76Var = new g76(yn0Var2, vfVar2);
        }
        if (g76Var == null) {
            Log.e("CXCP", "Failed to handle quirks before closing the camera device!");
            yn0Var.E();
            yn0Var.g0();
            vfVar.e(cameraDevice2);
            return;
        }
        yn0 yn0Var3 = (yn0) g76Var.X;
        vf vfVar3 = (vf) g76Var.Y;
        Object objE = yn0Var3.e(CameraDevice.class);
        if (objE == null) {
            qi0.p("Required value was null.");
            return;
        }
        yn0Var.E();
        b((CameraDevice) objE, vfVar3);
        yn0Var.g0();
        if (z) {
            vfVar.e(cameraDevice2);
        }
    }

    public final void b(CameraDevice cameraDevice, vf vfVar) {
        String id = cameraDevice.getId();
        id.getClass();
        vc7 vc7Var = new vc7();
        sm smVar = new sm(cameraDevice, vc7Var, null, (byte) 1);
        x89 x89Var = this.a;
        long j = d;
        if (((dj9) x89Var.b(j, smVar)) == null) {
            Log.e("CXCP", u06.o("Failed to close CameraDevice(", id, ") after ", ta2.k(j), ". The camera is likely in a bad state."));
        }
        String id2 = cameraDevice.getId();
        id2.getClass();
        vo0.a(id2);
        jm0 jm0Var = this.b;
        jm0Var.getClass();
        jm0Var.b.getClass();
        kp0 kp0Var = lp0.i;
        lp0 lp0VarA = jm0Var.a.a(id2);
        kp0Var.getClass();
        if (kp0.c(lp0VarA) && vc7Var.X) {
            Log.d("CXCP", "Waiting for OnClosed from ".concat(vo0.b(id2)));
            if (vfVar.s.await(2000L, TimeUnit.MILLISECONDS)) {
                Log.d("CXCP", "Received OnClosed for ".concat(vo0.b(id2)));
                return;
            }
            Log.w("CXCP", "Failed to close " + vo0.b(id2) + " after 2000ms!");
        }
    }
}
