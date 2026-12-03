package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class fp5 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ float Y;
    public final /* synthetic */ dr9 Z;

    public /* synthetic */ fp5(dr9 dr9Var, float f, byte b) {
        this.X = b;
        this.Z = dr9Var;
        this.Y = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.X;
        float f = this.Y;
        dr9 dr9Var = this.Z;
        switch (b) {
            case 0:
                ((ip5) dr9Var).Y.e.h(f);
                break;
            default:
                ((i58) ((uy0) dr9Var).Y).d.h(f);
                break;
        }
    }
}
