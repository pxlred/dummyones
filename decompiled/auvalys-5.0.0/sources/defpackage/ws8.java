package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ws8 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ zs8 Y;

    public /* synthetic */ ws8(zs8 zs8Var, byte b) {
        this.X = b;
        this.Y = zs8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.X;
        zs8 zs8Var = this.Y;
        switch (b) {
            case 0:
                zs8Var.a();
                break;
            case 1:
                zs8Var.b();
                break;
            default:
                it8 it8Var = zs8Var.q;
                if (it8Var != null) {
                    it8Var.l();
                }
                if (zs8Var.p == null) {
                    zs8Var.o.b();
                }
                zs8Var.p = null;
                break;
        }
    }
}
