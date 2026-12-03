package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class pk2 implements bl4, ui1 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ boolean Y;

    public /* synthetic */ pk2(byte b, boolean z) {
        this.X = b;
        this.Y = z;
    }

    @Override // defpackage.ui1
    public void accept(Object obj) {
        byte b = this.X;
        boolean z = this.Y;
        jj6 jj6Var = (jj6) obj;
        switch (b) {
            case 4:
                jj6Var.V(z);
                break;
            case 5:
                jj6Var.o0(z);
                break;
            default:
                jj6Var.u(z);
                break;
        }
    }

    @Override // defpackage.bl4
    public void b(Object obj) {
        byte b = this.X;
        boolean z = this.Y;
        lh6 lh6Var = (lh6) obj;
        switch (b) {
            case 0:
                lh6Var.J(z);
                break;
            case 1:
                lh6Var.u(z);
                break;
            case 2:
                lh6Var.J(z);
                break;
            default:
                lh6Var.u(z);
                break;
        }
    }
}
