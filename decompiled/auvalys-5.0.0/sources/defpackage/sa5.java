package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class sa5 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ db5 Y;

    public /* synthetic */ sa5(db5 db5Var, byte b) {
        this.X = b;
        this.Y = db5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.X;
        db5 db5Var = this.Y;
        switch (b) {
            case 0:
                bb5 bb5Var = db5Var.o;
                if (bb5Var != null) {
                    db5Var.d.unbindService(bb5Var);
                    db5Var.o = null;
                }
                db5Var.c.g.clear();
                break;
            default:
                zh6 zh6Var = db5Var.H;
                if (zh6Var != null) {
                    db5Var.o1(zh6Var, xh6.c);
                    break;
                }
                break;
        }
    }
}
