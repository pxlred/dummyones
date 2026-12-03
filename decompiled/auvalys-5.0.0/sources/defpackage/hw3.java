package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class hw3 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ by1 Y;

    public /* synthetic */ hw3(by1 by1Var, byte b) {
        this.X = b;
        this.Y = by1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.X;
        by1 by1Var = this.Y;
        switch (b) {
            case 0:
                by1Var.a();
                break;
            case 1:
                by1Var.a();
                break;
            default:
                by1Var.a();
                break;
        }
    }
}
