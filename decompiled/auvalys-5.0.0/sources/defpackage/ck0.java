package defpackage;

import android.hardware.camera2.CameraManager;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ck0 extends CameraManager.AvailabilityCallback {
    public final /* synthetic */ gw6 a;

    public ck0(gw6 gw6Var) {
        this.a = gw6Var;
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public final void onCameraAvailable(String str) {
        str.getClass();
        vo0.a(str);
        y06.l0(this.a, new vo0(str));
    }
}
