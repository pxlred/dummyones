package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class mw9 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ mw9(byte b, Object obj, boolean z, boolean z2) {
        this.X = b;
        this.h0 = obj;
        this.Y = z;
        this.Z = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.X;
        boolean z = this.Z;
        boolean z2 = this.Y;
        yz4 yz4Var = (yz4) this.h0;
        switch (b) {
            case 0:
                ((ka4) yz4Var.d).l0(z2, z);
                break;
            default:
                ((ya4) yz4Var.d).T(z2, z);
                break;
        }
    }
}
