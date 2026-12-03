package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class vm0 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ ym0 Y;
    public final /* synthetic */ km0 Z;

    public /* synthetic */ vm0(ym0 ym0Var, xm0 xm0Var, km0 km0Var, byte b) {
        this.X = b;
        this.Y = ym0Var;
        this.Z = km0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.X) {
            case 0:
                this.Y.a(xm0.c(this.Z));
                break;
            default:
                this.Y.e(xm0.c(this.Z));
                break;
        }
    }
}
