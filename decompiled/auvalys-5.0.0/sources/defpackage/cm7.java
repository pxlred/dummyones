package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class cm7 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ km7 Y;

    public /* synthetic */ cm7(km7 km7Var, byte b) {
        this.X = b;
        this.Y = km7Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        km7 km7Var = this.Y;
        switch (b) {
            case 0:
                km7Var.b.i(((Float) obj).floatValue());
                break;
            case 1:
                km7Var.a.i(((Float) obj).floatValue());
                break;
            case 2:
                z63 z63Var = (z63) obj;
                z63Var.getClass();
                z63Var.s(km7Var.a.h());
                z63Var.f(km7Var.b.h());
                break;
            case 3:
                km7Var.b.i(((Float) obj).floatValue());
                break;
            default:
                km7Var.a.i(((Float) obj).floatValue());
                break;
        }
        return dj9Var;
    }
}
