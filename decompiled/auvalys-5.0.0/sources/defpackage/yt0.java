package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class yt0 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ r77 Y;

    public /* synthetic */ yt0(r77 r77Var, byte b) {
        this.X = b;
        this.Y = r77Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.X;
        r77 r77Var = this.Y;
        switch (b) {
            case 0:
                r77Var.i();
                break;
            case 1:
                if (r77Var != null) {
                    r77Var.i();
                    break;
                }
                break;
            case 2:
                if (r77Var != null) {
                    r77Var.i();
                    break;
                }
                break;
            case 3:
                r77Var.i();
                break;
            default:
                r77Var.i();
                break;
        }
    }
}
