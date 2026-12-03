package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class lb3 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ wb4 Y;
    public final /* synthetic */ float Z;

    public /* synthetic */ lb3(wb4 wb4Var, float f, byte b) {
        this.X = b;
        this.Y = wb4Var;
        this.Z = f;
    }

    @Override // defpackage.f13
    public final Object a() {
        float fS;
        byte b = this.X;
        float f = this.Z;
        wb4 wb4Var = this.Y;
        switch (b) {
            case 0:
                fS = sp8.s(sp8.v(wb4Var), f);
                break;
            case 1:
                return Float.valueOf(wb4Var.h() <= 0 ? sp8.q(wb4Var.i(), f) : 1.0f);
            case 2:
                return Float.valueOf(wb4Var.h() <= 0 ? sp8.q(wb4Var.i(), f) : 1.0f);
            case 3:
                fS = sp8.s(sp8.v(wb4Var), f);
                break;
            case 4:
                fS = sp8.s(sp8.v(wb4Var), f);
                break;
            case 5:
                fS = sp8.s(sp8.v(wb4Var), f);
                break;
            case 6:
                fS = sp8.s(sp8.v(wb4Var), f);
                break;
            case 7:
                fS = sp8.s(sp8.v(wb4Var), f);
                break;
            case 8:
                return Float.valueOf(wb4Var.h() <= 0 ? sp8.q(wb4Var.i(), f) : 1.0f);
            default:
                return Float.valueOf(wb4Var.h() <= 0 ? sp8.q(wb4Var.i(), f) : 1.0f);
        }
        return Float.valueOf(fS);
    }
}
