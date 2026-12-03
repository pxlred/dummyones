package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ry3 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ h13 Y;
    public final /* synthetic */ xb8 Z;

    public /* synthetic */ ry3(h13 h13Var, xb8 xb8Var, byte b) {
        this.X = b;
        this.Y = h13Var;
        this.Z = xb8Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        xb8 xb8Var = this.Z;
        h13 h13Var = this.Y;
        switch (b) {
            case 0:
                h13Var.b(new fh5(xb8Var));
                break;
            default:
                h13Var.b(new gh5(xb8Var));
                break;
        }
        return dj9Var;
    }
}
