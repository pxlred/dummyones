package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class rk2 implements bl4, cl4 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ el2 Y;

    public /* synthetic */ rk2(el2 el2Var, byte b) {
        this.X = b;
        this.Y = el2Var;
    }

    @Override // defpackage.bl4
    public void b(Object obj) {
        byte b = this.X;
        el2 el2Var = this.Y;
        lh6 lh6Var = (lh6) obj;
        switch (b) {
            case 0:
                lh6Var.F(el2Var.R);
                break;
            default:
                lh6Var.O(el2Var.P);
                break;
        }
    }

    @Override // defpackage.cl4
    public void g(Object obj, wq2 wq2Var) {
        ((lh6) obj).z(this.Y.f, new kh6(wq2Var));
    }
}
