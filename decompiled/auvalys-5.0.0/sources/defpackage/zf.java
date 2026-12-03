package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraConstrainedHighSpeedCaptureSession;
import android.os.Handler;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zf extends CameraCaptureSession.StateCallback {
    public final qf a;
    public final gn0 b;
    public final fm0 c;
    public final xd5 d;
    public final Handler e;
    public final py f;
    public final py g;

    public zf(qf qfVar, gn0 gn0Var, xy7 xy7Var, fm0 fm0Var, xd5 xd5Var, Handler handler) {
        fm0Var.getClass();
        handler.getClass();
        this.a = qfVar;
        this.b = gn0Var;
        this.c = fm0Var;
        this.d = xd5Var;
        this.e = handler;
        this.f = rw.w(xy7Var);
        this.g = rw.w(null);
    }

    public final hn0 a(CameraCaptureSession cameraCaptureSession, fm0 fm0Var) {
        hn0 hn0Var = (hn0) this.g.a;
        if (hn0Var != null) {
            return hn0Var;
        }
        Handler handler = this.e;
        boolean z = cameraCaptureSession instanceof CameraConstrainedHighSpeedCaptureSession;
        qf qfVar = this.a;
        hn0 pfVar = z ? new pf(qfVar, (CameraConstrainedHighSpeedCaptureSession) cameraCaptureSession, fm0Var, handler) : new of(qfVar, cameraCaptureSession, fm0Var, handler);
        if (this.g.a(null, pfVar)) {
            return pfVar;
        }
        Object obj = this.g.a;
        obj.getClass();
        return (hn0) obj;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onActive(CameraCaptureSession cameraCaptureSession) {
        cameraCaptureSession.getClass();
        a(cameraCaptureSession, this.c);
        this.b.c(a(cameraCaptureSession, this.c));
        xd5 xd5Var = this.d;
        if (xd5Var != null) {
            this.a.Z.getClass();
            Iterator it = ((List) ((py) xd5Var.Z).a).iterator();
            while (it.hasNext()) {
                ((CameraCaptureSession.StateCallback) it.next()).onActive((rd7) xd5Var.Y);
            }
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onCaptureQueueEmpty(CameraCaptureSession cameraCaptureSession) {
        cameraCaptureSession.getClass();
        a(cameraCaptureSession, this.c);
        this.b.f(a(cameraCaptureSession, this.c));
        xd5 xd5Var = this.d;
        if (xd5Var != null) {
            this.a.Z.getClass();
            rd7 rd7Var = (rd7) xd5Var.Y;
            Iterator it = ((List) ((py) xd5Var.Z).a).iterator();
            while (it.hasNext()) {
                ((CameraCaptureSession.StateCallback) it.next()).onCaptureQueueEmpty(rd7Var);
            }
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onClosed(CameraCaptureSession cameraCaptureSession) {
        cameraCaptureSession.getClass();
        fm0 fm0Var = this.c;
        a(cameraCaptureSession, fm0Var);
        hn0 hn0VarA = a(cameraCaptureSession, fm0Var);
        gn0 gn0Var = this.b;
        gn0Var.d(hn0VarA);
        xy7 xy7Var = (xy7) py.b.getAndSet(this.f, null);
        if (xy7Var != null) {
            xy7Var.a();
        }
        gn0Var.a();
        xd5 xd5Var = this.d;
        if (xd5Var != null) {
            xd5Var.v(this.a.Z);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        cameraCaptureSession.getClass();
        hn0 hn0VarA = a(cameraCaptureSession, this.c);
        gn0 gn0Var = this.b;
        gn0Var.h(hn0VarA);
        xy7 xy7Var = (xy7) py.b.getAndSet(this.f, null);
        if (xy7Var != null) {
            xy7Var.a();
        }
        gn0Var.a();
        xd5 xd5Var = this.d;
        if (xd5Var != null) {
            xd5Var.w(this.a.Z);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
        cameraCaptureSession.getClass();
        this.b.g(a(cameraCaptureSession, this.c));
        xy7 xy7Var = (xy7) py.b.getAndSet(this.f, null);
        if (xy7Var != null) {
            xy7Var.a();
        }
        xd5 xd5Var = this.d;
        if (xd5Var != null) {
            xd5Var.x(this.a.Z);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onReady(CameraCaptureSession cameraCaptureSession) {
        cameraCaptureSession.getClass();
        a(cameraCaptureSession, this.c);
        this.b.e(a(cameraCaptureSession, this.c));
        xd5 xd5Var = this.d;
        if (xd5Var != null) {
            this.a.Z.getClass();
            Iterator it = ((List) ((py) xd5Var.Z).a).iterator();
            while (it.hasNext()) {
                ((CameraCaptureSession.StateCallback) it.next()).onReady((rd7) xd5Var.Y);
            }
        }
    }
}
