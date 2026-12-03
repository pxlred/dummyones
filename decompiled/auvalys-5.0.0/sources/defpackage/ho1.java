package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ho1 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ um Y;
    public final /* synthetic */ um Z;

    public /* synthetic */ ho1(um umVar, um umVar2, byte b) {
        this.X = b;
        this.Y = umVar;
        this.Z = umVar2;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        float fFloatValue;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        um umVar = this.Z;
        um umVar2 = this.Y;
        z63 z63Var = (z63) obj;
        switch (b) {
            case 0:
                z63Var.getClass();
                float fFloatValue2 = 1.1f - (((Number) umVar2.e()).floatValue() * 0.1f);
                z63Var.q(fFloatValue2);
                z63Var.i(fFloatValue2);
                z63Var.m(((Number) umVar.e()).floatValue());
                break;
            case 1:
                z63Var.getClass();
                fFloatValue = po6.a() ? 1.0f : 1.1f - (((Number) umVar2.e()).floatValue() * 0.1f);
                z63Var.q(fFloatValue);
                z63Var.i(fFloatValue);
                z63Var.m(((Number) umVar.e()).floatValue());
                break;
            case 2:
                z63Var.getClass();
                fFloatValue = po6.a() ? 1.0f : 1.1f - (((Number) umVar2.e()).floatValue() * 0.1f);
                z63Var.q(fFloatValue);
                z63Var.i(fFloatValue);
                z63Var.m(((Number) umVar.e()).floatValue());
                break;
            case 3:
                z63Var.getClass();
                z63Var.q((((Number) umVar.e()).floatValue() * 0.12f) + (((Number) umVar2.e()).floatValue() * 0.07f) + 1.0f);
                z63Var.i((((Number) umVar2.e()).floatValue() * 0.05f) + 1.0f);
                break;
            default:
                z63Var.getClass();
                z63Var.f(((Number) umVar.e()).floatValue() + (((z63Var.a() * 24.0f) + Float.intBitsToFloat((int) (z63Var.b() & 4294967295L))) * (1.0f - ((Number) umVar2.e()).floatValue())));
                break;
        }
        return dj9Var;
    }
}
