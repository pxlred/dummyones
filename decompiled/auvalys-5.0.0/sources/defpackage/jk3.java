package defpackage;

import androidx.camera.core.ImageProcessingUtil;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class jk3 implements px2 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ nk3 Y;

    public /* synthetic */ jk3(nk3 nk3Var, nk3 nk3Var2, byte b) {
        this.X = b;
        this.Y = nk3Var2;
    }

    @Override // defpackage.px2
    public final void d(qx2 qx2Var) {
        byte b = this.X;
        nk3 nk3Var = this.Y;
        switch (b) {
            case 0:
                int i = ImageProcessingUtil.a;
                nk3Var.close();
                break;
            default:
                int i2 = ImageProcessingUtil.a;
                nk3Var.close();
                break;
        }
    }
}
