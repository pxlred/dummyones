package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class hp5 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ dr9 h0;

    public /* synthetic */ hp5(dr9 dr9Var, long j, boolean z, byte b) {
        this.X = b;
        this.h0 = dr9Var;
        this.Y = j;
        this.Z = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.X;
        boolean z = this.Z;
        long j = this.Y;
        dr9 dr9Var = this.h0;
        switch (b) {
            case 0:
                ((ip5) dr9Var).Y.e.e(j, z);
                break;
            default:
                ((i58) ((uy0) dr9Var).Y).d.e(j, z);
                break;
        }
    }
}
