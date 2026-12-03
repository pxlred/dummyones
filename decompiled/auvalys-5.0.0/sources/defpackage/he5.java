package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class he5 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ se5 Y;
    public final /* synthetic */ jj6 Z;

    public /* synthetic */ he5(se5 se5Var, jj6 jj6Var, byte b) {
        this.X = b;
        this.Y = se5Var;
        this.Z = jj6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.X;
        jj6 jj6Var = this.Z;
        se5 se5Var = this.Y;
        switch (b) {
            case 0:
                se5Var.m.M(se5Var.H(jj6Var));
                se5Var.i.v(jj6Var.q().a(17) ? jj6Var.v0() : la9.a);
                break;
            default:
                se5Var.m.M(se5Var.H(jj6Var));
                break;
        }
    }
}
