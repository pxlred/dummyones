package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class la5 implements bl4, ui1 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ cg6 Y;

    public /* synthetic */ la5(cg6 cg6Var, byte b) {
        this.X = b;
        this.Y = cg6Var;
    }

    @Override // defpackage.ui1
    public void accept(Object obj) {
        ((jj6) obj).b(this.Y);
    }

    @Override // defpackage.bl4
    public void b(Object obj) {
        byte b = this.X;
        cg6 cg6Var = this.Y;
        lh6 lh6Var = (lh6) obj;
        switch (b) {
            case 0:
                lh6Var.N(cg6Var);
                break;
            default:
                lh6Var.N(cg6Var);
                break;
        }
    }
}
