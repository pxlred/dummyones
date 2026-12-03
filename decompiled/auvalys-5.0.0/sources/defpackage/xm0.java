package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.view.Surface;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xm0 implements cf7 {
    public final LinkedHashMap X = new LinkedHashMap();
    public final sw8 Y = new sw8(new v40(29));
    public volatile Map Z = he2.X;

    public static int c(km0 km0Var) {
        rx8 rx8Var = (rx8) km0Var.f(vx8.a);
        Object obj = rx8Var != null ? rx8Var.a.get("CAPTURE_CONFIG_ID_KEY") : null;
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    @Override // defpackage.cf7
    public final void B(km0 km0Var, long j, li liVar) {
        km0Var.getClass();
        for (Map.Entry entry : this.Z.entrySet()) {
            ym0 ym0Var = (ym0) entry.getKey();
            Executor executor = (Executor) entry.getValue();
            if (ym0Var instanceof rr0) {
                CameraCaptureSession cameraCaptureSession = (CameraCaptureSession) km0Var.e(CameraCaptureSession.class);
                CaptureRequest captureRequest = (CaptureRequest) km0Var.e(CaptureRequest.class);
                CaptureResult captureResult = (CaptureResult) liVar.e(CaptureResult.class);
                if (cameraCaptureSession != null && captureRequest != null && captureResult != null) {
                    executor.execute(new rm0((rr0) ym0Var, cameraCaptureSession, captureRequest, captureResult, (byte) 1));
                }
            }
        }
    }

    @Override // defpackage.cf7
    public final void H(km0 km0Var, int i) {
        km0Var.getClass();
        for (Map.Entry entry : this.Z.entrySet()) {
            ym0 ym0Var = (ym0) entry.getKey();
            Executor executor = (Executor) entry.getValue();
            if (ym0Var instanceof rr0) {
                CameraCaptureSession cameraCaptureSession = (CameraCaptureSession) km0Var.e(CameraCaptureSession.class);
                CaptureRequest captureRequest = (CaptureRequest) km0Var.e(CaptureRequest.class);
                CaptureResult captureResult = (CaptureResult) km0Var.e(CaptureResult.class);
                if (cameraCaptureSession != null && captureRequest != null && captureResult != null) {
                    executor.execute(new rm0((rr0) ym0Var, cameraCaptureSession, captureRequest, captureResult, (byte) 0));
                }
            } else {
                executor.execute(new sm0(ym0Var, this, km0Var, i));
            }
        }
    }

    @Override // defpackage.cf7
    public final void N(km0 km0Var, final long j, int i, int i2) {
        for (Map.Entry entry : this.Z.entrySet()) {
            ym0 ym0Var = (ym0) entry.getKey();
            Executor executor = (Executor) entry.getValue();
            if (ym0Var instanceof rr0) {
                final CameraCaptureSession cameraCaptureSession = (CameraCaptureSession) km0Var.e(CameraCaptureSession.class);
                final CaptureRequest captureRequest = (CaptureRequest) km0Var.e(CaptureRequest.class);
                final Surface surface = (Surface) km0Var.i().get(new tn8(i));
                if (cameraCaptureSession != null && captureRequest != null && surface != null) {
                    final rr0 rr0Var = (rr0) ym0Var;
                    executor.execute(new Runnable() { // from class: tm0
                        @Override // java.lang.Runnable
                        public final void run() {
                            rr0Var.a.onCaptureBufferLost(cameraCaptureSession, captureRequest, surface, j);
                        }
                    });
                }
            }
        }
    }

    public final void a(ym0 ym0Var, Executor executor) {
        ym0Var.getClass();
        executor.getClass();
        if (this.Z.containsKey(ym0Var)) {
            throw new IllegalStateException((ym0Var + " was already registered!").toString());
        }
        synchronized (this.X) {
            this.X.put(ym0Var, executor);
            this.Z = q65.n0(this.X);
        }
    }

    public final CameraCaptureSession b(km0 km0Var) {
        CameraCaptureSession cameraCaptureSession = (CameraCaptureSession) km0Var.e(CameraCaptureSession.class);
        if (cameraCaptureSession != null) {
            return cameraCaptureSession;
        }
        if (Build.VERSION.SDK_INT < 31 || pk0.g(km0Var.e(pk0.B())) == null) {
            return null;
        }
        return (CameraCaptureSession) this.Y.getValue();
    }

    @Override // defpackage.cf7
    public final void b0(ef7 ef7Var) {
        ef7Var.getClass();
        for (Map.Entry entry : this.Z.entrySet()) {
            ym0 ym0Var = (ym0) entry.getKey();
            Executor executor = (Executor) entry.getValue();
            ki5 ki5Var = vx8.a;
            ki5Var.getClass();
            rx8 rx8Var = (rx8) ef7Var.c.get(ki5Var);
            Object obj = rx8Var != null ? rx8Var.a.get("CAPTURE_CONFIG_ID_KEY") : null;
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            executor.execute(new tl((Object) ym0Var, num != null ? num.intValue() : -1, (byte) 3));
        }
    }

    @Override // defpackage.cf7
    public final void d(km0 km0Var) {
        km0Var.getClass();
        for (Map.Entry entry : this.Z.entrySet()) {
            ym0 ym0Var = (ym0) entry.getKey();
            Executor executor = (Executor) entry.getValue();
            if (ym0Var instanceof rr0) {
                CameraCaptureSession cameraCaptureSession = (CameraCaptureSession) km0Var.e(CameraCaptureSession.class);
                CaptureRequest captureRequest = (CaptureRequest) km0Var.e(CaptureRequest.class);
                if (cameraCaptureSession != null && captureRequest != null) {
                    executor.execute(new fb(ym0Var, (Object) cameraCaptureSession, (byte) 12));
                }
            } else {
                executor.execute(new vm0(ym0Var, this, km0Var, (byte) 0));
            }
        }
    }

    @Override // defpackage.cf7
    public final void j(km0 km0Var, long j) {
        km0Var.getClass();
        for (Map.Entry entry : this.Z.entrySet()) {
            ym0 ym0Var = (ym0) entry.getKey();
            Executor executor = (Executor) entry.getValue();
            if (ym0Var instanceof rr0) {
                CameraCaptureSession cameraCaptureSessionB = b(km0Var);
                CaptureRequest captureRequest = (CaptureRequest) km0Var.e(CaptureRequest.class);
                if (cameraCaptureSessionB != null && captureRequest != null) {
                    executor.execute(new um0((rr0) ym0Var, cameraCaptureSessionB, j, (byte) 0));
                }
            }
        }
    }

    @Override // defpackage.cf7
    public final void l(km0 km0Var, long j, ki kiVar) {
        for (Map.Entry entry : this.Z.entrySet()) {
            ym0 ym0Var = (ym0) entry.getKey();
            Executor executor = (Executor) entry.getValue();
            if (ym0Var instanceof rr0) {
                CameraCaptureSession cameraCaptureSessionB = b(km0Var);
                CaptureRequest captureRequest = (CaptureRequest) km0Var.e(CaptureRequest.class);
                TotalCaptureResult totalCaptureResult = (TotalCaptureResult) kiVar.e(TotalCaptureResult.class);
                if (cameraCaptureSessionB != null && captureRequest != null && totalCaptureResult != null) {
                    executor.execute(new qm0(ym0Var, (Object) cameraCaptureSessionB, (Object) captureRequest, (Object) totalCaptureResult, (byte) 0));
                }
            } else {
                executor.execute(new g0(ym0Var, this, km0Var, new eu0(km0Var, kiVar), (byte) 3));
            }
        }
    }

    @Override // defpackage.cf7
    public final void p(km0 km0Var, long j, nf7 nf7Var) {
        for (Map.Entry entry : this.Z.entrySet()) {
            ym0 ym0Var = (ym0) entry.getKey();
            Executor executor = (Executor) entry.getValue();
            if (ym0Var instanceof rr0) {
                CameraCaptureSession cameraCaptureSessionB = b(km0Var);
                CaptureRequest captureRequest = (CaptureRequest) km0Var.e(CaptureRequest.class);
                CaptureFailure captureFailure = (CaptureFailure) nf7Var.e(CaptureFailure.class);
                if (cameraCaptureSessionB != null && captureRequest != null && captureFailure != null) {
                    executor.execute(new qm0(ym0Var, (Object) cameraCaptureSessionB, (Object) captureRequest, (Object) captureFailure, (byte) 1));
                }
            } else {
                executor.execute(new g0(ym0Var, this, km0Var, new zh0((byte) 4), (byte) 4));
            }
        }
    }

    @Override // defpackage.cf7
    public final void w(km0 km0Var, long j, long j2) {
        km0Var.getClass();
        if (Build.VERSION.SDK_INT < 34) {
            return;
        }
        for (Map.Entry entry : this.Z.entrySet()) {
            ym0 ym0Var = (ym0) entry.getKey();
            Executor executor = (Executor) entry.getValue();
            if (ym0Var instanceof rr0) {
                CameraCaptureSession cameraCaptureSession = (CameraCaptureSession) km0Var.e(CameraCaptureSession.class);
                CaptureRequest captureRequest = (CaptureRequest) km0Var.e(CaptureRequest.class);
                if (cameraCaptureSession != null && captureRequest != null) {
                    executor.execute(new wm0((rr0) ym0Var, cameraCaptureSession, captureRequest, j2, j, (byte) 0));
                }
            }
        }
    }

    @Override // defpackage.cf7
    public final void y(km0 km0Var, long j, long j2) {
        km0Var.getClass();
        for (Map.Entry entry : this.Z.entrySet()) {
            ym0 ym0Var = (ym0) entry.getKey();
            Executor executor = (Executor) entry.getValue();
            if (ym0Var instanceof rr0) {
                CameraCaptureSession cameraCaptureSessionB = b(km0Var);
                CaptureRequest captureRequest = (CaptureRequest) km0Var.e(CaptureRequest.class);
                if (cameraCaptureSessionB != null && captureRequest != null) {
                    executor.execute(new wm0((rr0) ym0Var, cameraCaptureSessionB, captureRequest, j2, j, (byte) 1));
                }
            } else {
                executor.execute(new vm0(ym0Var, this, km0Var, (byte) 1));
            }
        }
    }
}
