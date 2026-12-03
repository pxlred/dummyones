package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class b03 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ fj6 Y;
    public final /* synthetic */ u15 Z;

    public /* synthetic */ b03(u15 u15Var, fj6 fj6Var) {
        this.X = (byte) 0;
        this.Z = u15Var;
        this.Y = fj6Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        float fFloatValue = 0.0f;
        u15 u15Var = this.Z;
        fj6 fj6Var = this.Y;
        switch (b) {
            case 0:
                if (!u15Var.a() && ((Number) u15Var.b.e()).floatValue() <= 0.0f) {
                    fFloatValue = ((Number) fj6Var.a.a()).floatValue();
                }
                return Float.valueOf(fFloatValue);
            case 1:
                return Boolean.valueOf(((Boolean) fj6Var.b.getValue()).booleanValue() && !u15Var.a() && ((Number) u15Var.b.e()).floatValue() <= 0.0f);
            default:
                if (!((Boolean) fj6Var.c.getValue()).booleanValue() && (!u15Var.a() || ((Number) u15Var.b.e()).floatValue() < 1.0f)) {
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }

    public /* synthetic */ b03(fj6 fj6Var, u15 u15Var, byte b) {
        this.X = b;
        this.Y = fj6Var;
        this.Z = u15Var;
    }
}
