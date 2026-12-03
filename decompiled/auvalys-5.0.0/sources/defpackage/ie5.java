package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ie5 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ se5 Y;

    public /* synthetic */ ie5(se5 se5Var, byte b) {
        this.X = b;
        this.Y = se5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.X;
        se5 se5Var = this.Y;
        switch (b) {
            case 0:
                ao9.P(se5Var.g.l, new ie5(se5Var, (byte) 1));
                break;
            default:
                se5Var.O();
                break;
        }
    }
}
