package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ec9 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ f13 Y;

    public /* synthetic */ ec9(f13 f13Var, byte b) {
        this.X = b;
        this.Y = f13Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        f13 f13Var = this.Y;
        switch (b) {
            case 0:
                z63 z63Var = (z63) obj;
                z63Var.getClass();
                z63Var.m(1.0f - ((Number) f13Var.a()).floatValue());
                break;
            case 1:
                z63 z63Var2 = (z63) obj;
                z63Var2.getClass();
                z63Var2.m(((Number) f13Var.a()).floatValue());
                break;
            case 2:
                z63 z63Var3 = (z63) obj;
                z63Var3.getClass();
                z63Var3.m(((Number) f13Var.a()).floatValue());
                break;
            case 3:
                ((h54) obj).getClass();
                if (f13Var != null) {
                    f13Var.a();
                    break;
                }
                break;
            default:
                ww7 ww7Var = (ww7) obj;
                Object objA = f13Var.a();
                if (Float.isNaN(((Number) objA).floatValue())) {
                    objA = null;
                }
                Float f = (Float) objA;
                float fFloatValue = f != null ? f.floatValue() : 0.0f;
                if (fFloatValue < 0.0f) {
                    fFloatValue = 0.0f;
                }
                if (fFloatValue > 1.0f) {
                    fFloatValue = 1.0f;
                }
                uw7.k(ww7Var, new ty6(fFloatValue, new x31(0.0f, 1.0f), 0));
                break;
        }
        return dj9Var;
    }
}
