package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class vs8 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ at8 Y;

    public /* synthetic */ vs8(at8 at8Var, byte b) {
        this.X = b;
        this.Y = at8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.X;
        at8 at8Var = this.Y;
        switch (b) {
            case 0:
                ((u83) s55.B()).execute(new vs8(at8Var, (byte) 1));
                break;
            default:
                if (!at8Var.n) {
                    at8Var.d();
                    break;
                }
                break;
        }
    }
}
