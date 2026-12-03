package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class iq implements f13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ f13 Y;
    public final /* synthetic */ zt5 Z;

    public /* synthetic */ iq(f13 f13Var, zt5 zt5Var) {
        this.Y = f13Var;
        this.Z = zt5Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        zt5 zt5Var = this.Z;
        f13 f13Var = this.Y;
        switch (b) {
            case 0:
                if (!zt5Var.a()) {
                    f13Var.a();
                    break;
                }
                break;
            default:
                f13Var.a();
                zt5Var.d(new pk7("auvalys_profile", 2));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ iq(zt5 zt5Var, f13 f13Var) {
        this.Z = zt5Var;
        this.Y = f13Var;
    }
}
