package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class az1 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ iz1 Y;
    public final /* synthetic */ InterruptedException Z;

    public /* synthetic */ az1(iz1 iz1Var, InterruptedException interruptedException, byte b) {
        this.X = b;
        this.Y = iz1Var;
        this.Z = interruptedException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.X;
        InterruptedException interruptedException = this.Z;
        iz1 iz1Var = this.Y;
        switch (b) {
            case 0:
                iz1Var.h.a(vq9.a(-9223372036854775807L, interruptedException));
                break;
            default:
                iz1Var.h.a(new vq9(interruptedException));
                break;
        }
    }
}
