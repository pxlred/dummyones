package defpackage;

import android.hardware.camera2.CaptureResult;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ui2 implements cf7 {
    public final /* synthetic */ ed1 X;

    public ui2(ed1 ed1Var) {
        this.X = ed1Var;
    }

    @Override // defpackage.cf7
    public final void l(km0 km0Var, long j, ki kiVar) {
        li liVar = kiVar.Y;
        CaptureResult.Key key = CaptureResult.CONTROL_AE_STATE;
        key.getClass();
        liVar.getClass();
        Integer num = (Integer) liVar.X.get(key);
        CaptureResult.Key key2 = CaptureResult.CONTROL_AE_EXPOSURE_COMPENSATION;
        key2.getClass();
        liVar.getClass();
        Integer num2 = (Integer) liVar.X.get(key2);
        ed1 ed1Var = this.X;
        if (num == null || num2 == null) {
            if (num2 == null || num2.intValue() != 0) {
                return;
            }
            ed1Var.X(0);
            return;
        }
        int iIntValue = num.intValue();
        if ((iIntValue == 2 || iIntValue == 3 || iIntValue == 4) && num2.intValue() == 0) {
            ed1Var.X(0);
        }
    }
}
