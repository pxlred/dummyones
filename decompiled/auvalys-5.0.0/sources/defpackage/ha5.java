package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ha5 implements ab5 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ db5 Y;
    public final /* synthetic */ fc5 Z;

    public /* synthetic */ ha5(db5 db5Var, fc5 fc5Var, byte b) {
        this.X = b;
        this.Y = db5Var;
        this.Z = fc5Var;
    }

    @Override // defpackage.ab5
    public final void d(ph3 ph3Var, int i) {
        byte b = this.X;
        fc5 fc5Var = this.Z;
        db5 db5Var = this.Y;
        switch (b) {
            case 0:
                ph3Var.m0(db5Var.c, i, fc5Var.c(db5Var.g1(), true), true);
                break;
            default:
                ph3Var.g0(db5Var.c, i, fc5Var.c(db5Var.g1(), true));
                break;
        }
    }
}
