package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class pc5 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ tc5 Y;
    public final /* synthetic */ tl3 Z;
    public final /* synthetic */ md5 h0;
    public final /* synthetic */ int i0;

    public /* synthetic */ pc5(tc5 tc5Var, tl3 tl3Var, md5 md5Var, int i, byte b) {
        this.X = b;
        this.Y = tc5Var;
        this.Z = tl3Var;
        this.h0 = md5Var;
        this.i0 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.X;
        int i = this.i0;
        md5 md5Var = this.h0;
        tl3 tl3Var = this.Z;
        tc5 tc5Var = this.Y;
        switch (b) {
            case 0:
                tc5Var.getClass();
                de4 de4Var = (de4) tc5.F(tl3Var);
                if (de4Var != null) {
                    tc5Var.m(md5Var, de4Var);
                    tc5.H(i, de4Var);
                    break;
                }
                break;
            default:
                de4 de4Var2 = (de4) tc5.F(tl3Var);
                if (de4Var2 != null) {
                    tc5Var.m(md5Var, de4Var2);
                    tc5.H(i, de4Var2);
                    break;
                }
                break;
        }
    }
}
