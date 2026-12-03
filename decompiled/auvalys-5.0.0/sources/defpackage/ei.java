package defpackage;

import android.hardware.camera2.CameraExtensionSession;
import android.hardware.camera2.CameraExtensionSession$StateCallback;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ei extends CameraExtensionSession$StateCallback {
    public final qf a;
    public final wm2 b;
    public final fm0 c;
    public final xd5 d;
    public final nu3 e;
    public final py f;
    public final py g;

    public ei(qf qfVar, wm2 wm2Var, xy7 xy7Var, fm0 fm0Var, xd5 xd5Var, nu3 nu3Var) {
        fm0Var.getClass();
        this.a = qfVar;
        this.b = wm2Var;
        this.c = fm0Var;
        this.d = xd5Var;
        this.e = nu3Var;
        this.f = rw.w(xy7Var);
        this.g = rw.w(null);
    }

    public final sf a(CameraExtensionSession cameraExtensionSession, fm0 fm0Var) {
        sf sfVar = (sf) this.g.a;
        if (sfVar != null) {
            return sfVar;
        }
        sf sfVar2 = new sf(this.a, cameraExtensionSession, fm0Var, this.e);
        if (this.g.a(null, sfVar2)) {
            return sfVar2;
        }
        Object obj = this.g.a;
        obj.getClass();
        return (sf) obj;
    }

    public final void onClosed(CameraExtensionSession cameraExtensionSession) {
        cameraExtensionSession.getClass();
        fm0 fm0Var = this.c;
        a(cameraExtensionSession, fm0Var);
        sf sfVarA = a(cameraExtensionSession, fm0Var);
        wm2 wm2Var = this.b;
        wm2Var.a.d(sfVarA);
        xy7 xy7Var = (xy7) py.b.getAndSet(this.f, null);
        if (xy7Var != null) {
            xy7Var.a();
        }
        wm2Var.a();
        xd5 xd5Var = this.d;
        if (xd5Var != null) {
            xd5Var.v(this.a.Z);
        }
    }

    public final void onConfigureFailed(CameraExtensionSession cameraExtensionSession) {
        cameraExtensionSession.getClass();
        sf sfVarA = a(cameraExtensionSession, this.c);
        wm2 wm2Var = this.b;
        wm2Var.a.h(sfVarA);
        xy7 xy7Var = (xy7) py.b.getAndSet(this.f, null);
        if (xy7Var != null) {
            xy7Var.a();
        }
        wm2Var.a();
        xd5 xd5Var = this.d;
        if (xd5Var != null) {
            xd5Var.w(this.a.Z);
        }
    }

    public final void onConfigured(CameraExtensionSession cameraExtensionSession) {
        cameraExtensionSession.getClass();
        this.b.a.g(a(cameraExtensionSession, this.c));
        xy7 xy7Var = (xy7) py.b.getAndSet(this.f, null);
        if (xy7Var != null) {
            xy7Var.a();
        }
        xd5 xd5Var = this.d;
        if (xd5Var != null) {
            xd5Var.x(this.a.Z);
        }
    }
}
