package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class zr7 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ tr7 Y;

    public /* synthetic */ zr7(tr7 tr7Var, byte b) {
        this.X = b;
        this.Y = tr7Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        tr7 tr7Var = this.Y;
        switch (b) {
            case 0:
                tr7Var.f();
                break;
            case 1:
                break;
            case 2:
                tr7Var.j.setValue(p12.Z);
                break;
            case 3:
                tr7Var.j.setValue(p12.i0);
                break;
            case 4:
                tr7Var.j.setValue(p12.Y);
                break;
            default:
                tr7Var.j.setValue(p12.h0);
                break;
        }
        return dj9Var;
    }
}
