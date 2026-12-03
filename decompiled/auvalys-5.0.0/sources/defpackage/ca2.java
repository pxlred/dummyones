package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ca2 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ ea2 Y;
    public final /* synthetic */ fa2 Z;

    public /* synthetic */ ca2(ea2 ea2Var, fa2 fa2Var, byte b) {
        this.X = b;
        this.Y = ea2Var;
        this.Z = fa2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.X;
        fa2 fa2Var = this.Z;
        ea2 ea2Var = this.Y;
        switch (b) {
            case 0:
                fa2Var.M(ea2Var.a, ea2Var.b);
                break;
            default:
                fa2Var.x(ea2Var.a, ea2Var.b);
                break;
        }
    }
}
