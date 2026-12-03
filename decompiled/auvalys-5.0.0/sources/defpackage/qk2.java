package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class qk2 implements bl4, ui1 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ float Y;

    public /* synthetic */ qk2(float f, byte b) {
        this.X = b;
        this.Y = f;
    }

    @Override // defpackage.ui1
    public void accept(Object obj) {
        byte b = this.X;
        float f = this.Y;
        jj6 jj6Var = (jj6) obj;
        switch (b) {
            case 3:
                jj6Var.g(f);
                break;
            default:
                jj6Var.f(f);
                break;
        }
    }

    @Override // defpackage.bl4
    public void b(Object obj) {
        byte b = this.X;
        float f = this.Y;
        lh6 lh6Var = (lh6) obj;
        switch (b) {
            case 0:
                lh6Var.o(f);
                break;
            case 1:
                lh6Var.o(f);
                break;
            default:
                lh6Var.o(f);
                break;
        }
    }
}
