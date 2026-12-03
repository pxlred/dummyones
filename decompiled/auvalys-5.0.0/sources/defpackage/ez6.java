package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ez6 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ lz6 Y;

    public /* synthetic */ ez6(lz6 lz6Var, byte b) {
        this.X = b;
        this.Y = lz6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.X;
        lz6 lz6Var = this.Y;
        switch (b) {
            case 0:
                lz6Var.P0 = true;
                break;
            case 1:
                lz6Var.w();
                break;
            default:
                if (!lz6Var.V0) {
                    fd5 fd5Var = lz6Var.w0;
                    fd5Var.getClass();
                    fd5Var.e(lz6Var);
                    break;
                }
                break;
        }
    }
}
