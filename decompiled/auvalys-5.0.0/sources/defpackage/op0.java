package defpackage;

import android.hardware.camera2.CameraDevice;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class op0 {
    public final CameraDevice.StateCallback a;
    public final xd5 b;
    public final ta2 c;

    public op0(CameraDevice.StateCallback stateCallback, xd5 xd5Var, ta2 ta2Var, int i) {
        stateCallback = (i & 1) != 0 ? null : stateCallback;
        xd5Var = (i & 2) != 0 ? null : xd5Var;
        ta2Var = (i & 4) != 0 ? null : ta2Var;
        this.a = stateCallback;
        this.b = xd5Var;
        this.c = ta2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof op0)) {
            return false;
        }
        op0 op0Var = (op0) obj;
        return tt3.o0(this.a, op0Var.a) && tt3.o0(this.b, op0Var.b) && tt3.o0(this.c, op0Var.c);
    }

    public final int hashCode() {
        CameraDevice.StateCallback stateCallback = this.a;
        int iHashCode = (stateCallback == null ? 0 : stateCallback.hashCode()) * 31;
        xd5 xd5Var = this.b;
        int iHashCode2 = (iHashCode + (xd5Var == null ? 0 : xd5Var.hashCode())) * 31;
        ta2 ta2Var = this.c;
        return (iHashCode2 + (ta2Var != null ? Long.hashCode(ta2Var.X) : 0)) * 31;
    }

    public final String toString() {
        return "CameraInteropConfig(cameraDeviceStateCallback=" + this.a + ", cameraCaptureSessionListener=" + this.b + ", cameraOpenRetryMaxTimeout=" + this.c + ", cameraSystemCallbacks=null)";
    }
}
