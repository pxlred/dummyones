package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ex4 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ float Y;
    public final /* synthetic */ um Z;

    public /* synthetic */ ex4(float f, um umVar) {
        this.X = (byte) 1;
        this.Y = f;
        this.Z = umVar;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        float f = this.Y;
        um umVar = this.Z;
        z63 z63Var = (z63) obj;
        switch (b) {
            case 0:
                z63Var.getClass();
                z63Var.f(((Number) umVar.e()).floatValue());
                z63Var.m(v62.A(1.0f - (Math.abs(((Number) umVar.e()).floatValue()) / (f * 3.0f)), 0.3f, 1.0f));
                break;
            case 1:
                z63Var.getClass();
                float fFloatValue = (((Number) umVar.e()).floatValue() * ((z63Var.a() * 16.0f) / f)) + 1.0f;
                z63Var.q(fFloatValue);
                z63Var.i(fFloatValue);
                break;
            case 2:
                z63Var.getClass();
                float fFloatValue2 = ((Number) umVar.e()).floatValue();
                z63Var.f(fFloatValue2);
                float f2 = fFloatValue2 / f;
                float fA = 1.0f - (v62.A(f2, 0.0f, 1.0f) * 0.1f);
                z63Var.q(fA);
                z63Var.i(fA);
                z63Var.r(fFloatValue2 > 0.0f);
                float f3 = f2 * 240.0f;
                if (f3 > 28.0f) {
                    f3 = 28.0f;
                }
                z63Var.B0(hk7.b(f3 + 0.0f));
                break;
            case 3:
                z63Var.getClass();
                z63Var.m(((Number) umVar.e()).floatValue());
                z63Var.f((1.0f - ((Number) umVar.e()).floatValue()) * f);
                break;
            case 4:
                z63Var.getClass();
                z63Var.m(((Number) umVar.e()).floatValue());
                z63Var.s((1.0f - ((Number) umVar.e()).floatValue()) * f);
                break;
            default:
                z63Var.getClass();
                float fFloatValue3 = ((Number) umVar.e()).floatValue();
                float f4 = 1.03f - (0.03f * fFloatValue3);
                z63Var.q(f4);
                z63Var.i(f4);
                z63Var.f((1.0f - fFloatValue3) * f);
                float f5 = fFloatValue3 * 4.0f;
                z63Var.m(f5 <= 1.0f ? f5 : 1.0f);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ ex4(um umVar, float f, byte b) {
        this.X = b;
        this.Z = umVar;
        this.Y = f;
    }
}
