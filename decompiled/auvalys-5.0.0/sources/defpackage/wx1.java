package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class wx1 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ nt8 Y;

    public /* synthetic */ wx1(nt8 nt8Var, byte b) {
        this.X = b;
        this.Y = nt8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.X;
        nt8 nt8Var = this.Y;
        switch (b) {
            case 0:
                nt8Var.c();
                break;
            default:
                nt8Var.f.cancel(true);
                break;
        }
    }
}
