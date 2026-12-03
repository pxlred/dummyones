package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class qa5 implements ab5 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ db5 Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ int h0;

    public /* synthetic */ qa5(db5 db5Var, int i, int i2, byte b) {
        this.X = b;
        this.Y = db5Var;
        this.Z = i;
        this.h0 = i2;
    }

    @Override // defpackage.ab5
    public final void d(ph3 ph3Var, int i) {
        byte b = this.X;
        int i2 = this.h0;
        int i3 = this.Z;
        db5 db5Var = this.Y;
        switch (b) {
            case 0:
                ph3Var.s(db5Var.c, i, i3, i2);
                break;
            case 1:
                ph3Var.C0(db5Var.c, i, i3, i2);
                break;
            default:
                ph3Var.M(db5Var.c, i, i3, i2);
                break;
        }
    }
}
