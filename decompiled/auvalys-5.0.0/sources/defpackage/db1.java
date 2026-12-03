package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class db1 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ za1 Y;
    public final /* synthetic */ km0 Z;

    public /* synthetic */ db1(za1 za1Var, km0 km0Var, byte b) {
        this.X = b;
        this.Y = za1Var;
        this.Z = km0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.X;
        km0 km0Var = this.Z;
        za1 za1Var = this.Y;
        switch (b) {
            case 0:
                za1Var.a.d(km0Var);
                break;
            default:
                za1Var.a.K(km0Var);
                break;
        }
    }
}
