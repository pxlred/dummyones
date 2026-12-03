package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class gb4 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ hb4 Y;

    public /* synthetic */ gb4(hb4 hb4Var, byte b) {
        this.X = b;
        this.Y = hb4Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        hb4 hb4Var = this.Y;
        switch (b) {
            case 0:
                return Float.valueOf(hb4Var.t0.b());
            case 1:
                return Float.valueOf(hb4Var.t0.e());
            default:
                return Float.valueOf(hb4Var.t0.a() - hb4Var.t0.d());
        }
    }
}
