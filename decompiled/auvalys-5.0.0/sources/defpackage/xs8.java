package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class xs8 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ oz1 Y;

    public /* synthetic */ xs8(oz1 oz1Var, byte b) {
        this.X = b;
        this.Y = oz1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.X;
        oz1 oz1Var = this.Y;
        switch (b) {
            case 0:
                oz1Var.a();
                break;
            default:
                oz1Var.b();
                break;
        }
    }
}
