package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class dw implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ f13 Y;
    public final /* synthetic */ float Z;

    public /* synthetic */ dw(f13 f13Var, float f, byte b) {
        this.X = b;
        this.Y = f13Var;
        this.Z = f;
    }

    @Override // defpackage.f13
    public final Object a() {
        float fS;
        byte b = this.X;
        float f = this.Z;
        f13 f13Var = this.Y;
        switch (b) {
            case 0:
                fS = sp8.s(((Number) f13Var.a()).floatValue(), f);
                break;
            case 1:
                fS = sp8.s(((Number) f13Var.a()).floatValue(), f);
                break;
            case 2:
                return Float.valueOf(((Number) ((g76) f13Var.a()).X).intValue() > 0 ? 1.0f : sp8.q(((Number) r2.Y).intValue(), f));
            default:
                fS = ((Number) f13Var.a()).floatValue() / f;
                break;
        }
        return Float.valueOf(fS);
    }
}
