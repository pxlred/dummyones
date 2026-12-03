package defpackage;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.compat.quirk.ImageCapturePixelHDRPlusQuirk;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vr0 extends tr0 {
    public static final vr0 b = new vr0();

    @Override // defpackage.tr0
    public final void a(uj3 uj3Var, cd9 cd9Var) {
        super.a(uj3Var, cd9Var);
        mq5 mq5VarV = mq5.v();
        if (((ImageCapturePixelHDRPlusQuirk) w12.a().b(ImageCapturePixelHDRPlusQuirk.class)) != null) {
            i30 i30Var = uj3.Y;
            if (uj3Var.g(i30Var)) {
                int iIntValue = ((Integer) uj3Var.d(i30Var)).intValue();
                if (iIntValue == 0) {
                    CaptureRequest.Key key = CaptureRequest.CONTROL_ENABLE_ZSL;
                    key.getClass();
                    mq5VarV.y(st3.o(key), Boolean.TRUE);
                } else if (iIntValue == 1) {
                    CaptureRequest.Key key2 = CaptureRequest.CONTROL_ENABLE_ZSL;
                    key2.getClass();
                    mq5VarV.y(st3.o(key2), Boolean.FALSE);
                }
            }
        }
        cd9Var.f(new hm0(k26.m(mq5VarV), (byte) 22));
    }
}
