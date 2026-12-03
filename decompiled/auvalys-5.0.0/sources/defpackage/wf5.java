package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class wf5 implements ui1 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ yy2 Y;
    public final /* synthetic */ qu4 Z;
    public final /* synthetic */ uc5 h0;

    public /* synthetic */ wf5(yy2 yy2Var, qu4 qu4Var, uc5 uc5Var, byte b) {
        this.X = b;
        this.Y = yy2Var;
        this.Z = qu4Var;
        this.h0 = uc5Var;
    }

    @Override // defpackage.ui1
    public final void accept(Object obj) {
        byte b = this.X;
        uc5 uc5Var = this.h0;
        qu4 qu4Var = this.Z;
        yy2 yy2Var = this.Y;
        zf5 zf5Var = (zf5) obj;
        switch (b) {
            case 0:
                zf5Var.t(yy2Var.Y, (tf5) yy2Var.Z, qu4Var, uc5Var);
                break;
            default:
                zf5Var.q(yy2Var.Y, (tf5) yy2Var.Z, qu4Var, uc5Var);
                break;
        }
    }
}
