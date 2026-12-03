package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class gp5 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ gp5(byte b, int i, int i2, Object obj) {
        this.X = b;
        this.h0 = obj;
        this.Y = i;
        this.Z = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        byte b = this.X;
        int i = this.Z;
        int i2 = this.Y;
        Object obj = this.h0;
        switch (b) {
            case 0:
                ((ip5) obj).Y.e.c(i2, i);
                break;
            case 1:
                ((i58) ((uy0) obj).Y).d.c(i2, i);
                break;
            default:
                at8 at8Var = (at8) obj;
                boolean z2 = true;
                if (at8Var.i != i2) {
                    at8Var.i = i2;
                    z = true;
                } else {
                    z = false;
                }
                if (at8Var.h != i) {
                    at8Var.h = i;
                } else {
                    z2 = z;
                }
                if (z2) {
                    at8Var.e();
                    break;
                }
                break;
        }
    }
}
