package defpackage;

import android.hardware.camera2.CameraManager;
import android.util.Log;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vk0 extends CameraManager.AvailabilityCallback {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ gw6 b;
    public final /* synthetic */ Object c;

    public vk0(gw6 gw6Var, wk0 wk0Var) {
        this.b = gw6Var;
        this.c = wk0Var;
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public void onCameraAccessPrioritiesChanged() {
        switch (this.a) {
            case 0:
                if (y06.l0(this.b, dr0.a) instanceof hw0) {
                    Log.w("CXCP", "Failed to emit CameraPrioritiesChanged");
                    break;
                }
                break;
            default:
                super.onCameraAccessPrioritiesChanged();
                break;
        }
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public final void onCameraAvailable(String str) {
        byte b = this.a;
        gw6 gw6Var = this.b;
        Object obj = this.c;
        str.getClass();
        switch (b) {
            case 0:
                if (str.equals(((wk0) obj).Y)) {
                    vo0.a(str);
                    if (y06.l0(gw6Var, new cr0(str)) instanceof hw0) {
                        Log.w("CXCP", "Failed to emit CameraAvailable(" + str + ")");
                        break;
                    }
                }
                break;
            default:
                int i = kl0.o;
                ((kl0) obj).d(gw6Var, str, true);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public final void onCameraUnavailable(String str) {
        byte b = this.a;
        gw6 gw6Var = this.b;
        Object obj = this.c;
        str.getClass();
        switch (b) {
            case 0:
                if (str.equals(((wk0) obj).Y)) {
                    vo0.a(str);
                    if (y06.l0(gw6Var, new er0(str)) instanceof hw0) {
                        Log.w("CXCP", "Failed to emit CameraUnavailable(" + str + ")");
                        break;
                    }
                }
                break;
            default:
                int i = kl0.o;
                ((kl0) obj).d(gw6Var, str, false);
                break;
        }
    }

    public vk0(kl0 kl0Var, gw6 gw6Var) {
        this.c = kl0Var;
        this.b = gw6Var;
    }
}
