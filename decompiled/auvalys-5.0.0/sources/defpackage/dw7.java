package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class dw7 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ ew7 Y;

    public /* synthetic */ dw7(ew7 ew7Var, byte b) {
        this.X = b;
        this.Y = ew7Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        ew7 ew7Var = this.Y;
        switch (b) {
            case 0:
                return Long.valueOf(ew7Var.v0);
            case 1:
                return (x64) ew7Var.w0.a();
            case 2:
                return Long.valueOf(ew7Var.v0);
            default:
                return (x64) ew7Var.w0.a();
        }
    }
}
