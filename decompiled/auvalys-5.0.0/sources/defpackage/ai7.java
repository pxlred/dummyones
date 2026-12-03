package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ai7 implements e52 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ di7 Y;

    public /* synthetic */ ai7(di7 di7Var, byte b) {
        this.X = b;
        this.Y = di7Var;
    }

    @Override // defpackage.e52
    public final double c(double d) {
        byte b = this.X;
        di7 di7Var = this.Y;
        switch (b) {
            case 0:
                return v62.z(di7Var.k.c(d), di7Var.e, di7Var.f);
            default:
                return di7Var.n.c(v62.z(d, di7Var.e, di7Var.f));
        }
    }
}
