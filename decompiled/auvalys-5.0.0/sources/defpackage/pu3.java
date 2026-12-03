package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class pu3 implements f13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ float Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ zq5 h0;

    public /* synthetic */ pu3(um umVar, b86 b86Var, float f) {
        this.Z = umVar;
        this.h0 = b86Var;
        this.Y = f;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        float fQ = 1.0f;
        zq5 zq5Var = this.h0;
        float f = this.Y;
        Object obj = this.Z;
        switch (b) {
            case 0:
                return Float.valueOf((((b86) zq5Var).h() + f) * (1.0f - ((Number) ((um) obj).e()).floatValue()));
            default:
                wb4 wb4Var = (wb4) obj;
                if (!((Boolean) zq5Var.getValue()).booleanValue() && wb4Var.h() <= 0) {
                    fQ = sp8.q(wb4Var.i(), f);
                }
                return Float.valueOf(fQ);
        }
    }

    public /* synthetic */ pu3(wb4 wb4Var, float f, zq5 zq5Var) {
        this.Z = wb4Var;
        this.Y = f;
        this.h0 = zq5Var;
    }
}
