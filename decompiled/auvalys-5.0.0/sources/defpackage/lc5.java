package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class lc5 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ lz7 Y;
    public final /* synthetic */ tk4 Z;

    public /* synthetic */ lc5(lz7 lz7Var, tk4 tk4Var, byte b) {
        this.X = b;
        this.Y = lz7Var;
        this.Z = tk4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.X) {
            case 0:
                lz7 lz7Var = this.Y;
                tk4 tk4Var = this.Z;
                if (lz7Var.X instanceof d1) {
                    tk4Var.cancel(false);
                    break;
                }
                break;
            default:
                lz7 lz7Var2 = this.Y;
                tk4 tk4Var2 = this.Z;
                if (lz7Var2.X instanceof d1) {
                    tk4Var2.cancel(false);
                    break;
                }
                break;
        }
    }
}
