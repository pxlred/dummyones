package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class t27 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ s47 Y;

    public /* synthetic */ t27(s47 s47Var, byte b) {
        this.X = b;
        this.Y = s47Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        s47 s47Var = this.Y;
        switch (b) {
            case 0:
                return Boolean.valueOf(((Number) s47Var.a.e()).floatValue() > 0.001f || s47Var.a.f() || ((Boolean) s47Var.e.getValue()).booleanValue() || s47Var.b());
            case 1:
                if (((Number) s47Var.a.e()).floatValue() > 0.001f && ((Number) s47Var.a.f.getValue()).floatValue() > 0.0f) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 2:
                return Boolean.valueOf(((Number) s47Var.a.e()).floatValue() > 5.0E-4f);
            case 3:
                return Boolean.valueOf(((Number) s47Var.a.f.getValue()).floatValue() > 0.0f);
            case 4:
                return Boolean.valueOf(((Number) s47Var.a.e()).floatValue() > 5.0E-4f);
            default:
                if (((Number) s47Var.a.e()).floatValue() <= 5.0E-4f && !s47Var.a.f()) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
