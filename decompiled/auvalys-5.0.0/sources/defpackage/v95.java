package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class v95 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ fa5 Y;
    public final /* synthetic */ y95 Z;

    public /* synthetic */ v95(fa5 fa5Var, y95 y95Var, byte b) {
        this.X = b;
        this.Y = fa5Var;
        this.Z = y95Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.X) {
            case 0:
                fa5 fa5Var = this.Y;
                y95 y95Var = this.Z;
                fa5Var.m0 = y95Var;
                if (fa5Var.n0) {
                    fa5Var.k(y95Var);
                }
                fa5Var.a(new v95(fa5Var, y95Var, (byte) 1), new fg(fa5Var, (byte) 1));
                break;
            default:
                fa5 fa5Var2 = this.Y;
                y95 y95Var2 = this.Z;
                if (fa5Var2.X instanceof d1) {
                    y95Var2.V0();
                    break;
                }
                break;
        }
    }
}
