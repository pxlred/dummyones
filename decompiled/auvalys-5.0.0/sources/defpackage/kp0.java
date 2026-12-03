package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import java.util.HashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kp0 {
    public static final /* synthetic */ kp0 a = new kp0();
    public static final int[] b;

    static {
        HashMap map = ki5.c;
        d6.A(jr0.class, "androidx.camera.camera2.pipe.scalar.streamConfigurationMap");
        d6.A(np0.class, "androidx.camera.camera2.pipe.scalar.multiResolutionStreamConfigurationMap");
        d6.A(jn0.class, "androidx.camera.camera2.pipe.request.availableColorSpaceProfilesMap");
        b = new int[0];
    }

    public static boolean a(lp0 lp0Var) {
        lp0Var.getClass();
        if (Build.VERSION.SDK_INT < 33) {
            return false;
        }
        lp0.i.getClass();
        CameraCharacteristics.Key key = CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES;
        key.getClass();
        int[] iArr = (int[]) ((uk0) lp0Var).h(key);
        if (iArr == null) {
            iArr = b;
        }
        return rt.t0(2, iArr);
    }

    public static boolean b(lp0 lp0Var) {
        lp0Var.getClass();
        CameraCharacteristics.Key key = CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES;
        key.getClass();
        int[] iArr = (int[]) ((uk0) lp0Var).h(key);
        if (iArr == null) {
            iArr = b;
        }
        return rt.t0(4, iArr);
    }

    public static boolean c(lp0 lp0Var) {
        lp0Var.getClass();
        CameraCharacteristics.Key key = CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL;
        key.getClass();
        Integer num = (Integer) ((uk0) lp0Var).h(key);
        return num != null && num.intValue() == 2;
    }
}
