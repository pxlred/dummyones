package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cb1 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ za1 Y;
    public final /* synthetic */ km0 Z;
    public final /* synthetic */ long h0;
    public final /* synthetic */ tj9 i0;

    public /* synthetic */ cb1(za1 za1Var, km0 km0Var, long j, tj9 tj9Var, byte b) {
        this.X = b;
        this.Y = za1Var;
        this.Z = km0Var;
        this.h0 = j;
        this.i0 = tj9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.X;
        tj9 tj9Var = this.i0;
        long j = this.h0;
        km0 km0Var = this.Z;
        za1 za1Var = this.Y;
        switch (b) {
            case 0:
                za1Var.a.p(km0Var, j, (nf7) tj9Var);
                break;
            default:
                za1Var.a.B(km0Var, j, (li) tj9Var);
                break;
        }
    }
}
