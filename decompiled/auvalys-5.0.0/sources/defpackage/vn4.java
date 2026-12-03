package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vn4 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ zq5 Y;

    public /* synthetic */ vn4(zq5 zq5Var, byte b) {
        this.X = b;
        this.Y = zq5Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var = this.Y;
        switch (b) {
            case 0:
                sg0.t(zq5Var, true);
                break;
            default:
                zq5Var.setValue(Boolean.FALSE);
                break;
        }
        return dj9Var;
    }
}
