package defpackage;

import android.hardware.camera2.CaptureResult;
import android.os.Build;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tz4 implements cf7 {
    public final /* synthetic */ uz4 X;

    public tz4(uz4 uz4Var) {
        this.X = uz4Var;
    }

    @Override // defpackage.cf7
    public final void E(km0 km0Var, long j, ki kiVar) {
        if (Build.VERSION.SDK_INT >= 35) {
            uz4 uz4Var = this.X;
            if (uz4Var.Z == null || !uz4Var.i0 || this.X.j0) {
                return;
            }
            li liVar = kiVar.Y;
            CaptureResult.Key key = CaptureResult.CONTROL_LOW_LIGHT_BOOST_STATE;
            key.getClass();
            liVar.getClass();
            Integer num = (Integer) liVar.X.get(key);
            if (num != null) {
                uz4 uz4Var2 = this.X;
                uz4Var2.c(uz4Var2.l0, num.intValue() != 1 ? 0 : 1);
            }
        }
    }
}
