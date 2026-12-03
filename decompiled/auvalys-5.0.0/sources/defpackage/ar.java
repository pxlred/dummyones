package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ar implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ ej6 Y;

    public /* synthetic */ ar(ej6 ej6Var, byte b) {
        this.X = b;
        this.Y = ej6Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        byte b2 = 1;
        ek1 ek1Var = null;
        dj9 dj9Var = dj9.a;
        ej6 ej6Var = this.Y;
        switch (b) {
            case 0:
                z63 z63Var = (z63) obj;
                z63Var.getClass();
                z63Var.m(((Number) ej6Var.b.e()).floatValue() <= 0.0f ? 1.0f : 0.0f);
                break;
            case 1:
                z63 z63Var2 = (z63) obj;
                z63Var2.getClass();
                z63Var2.m(((Number) ej6Var.b.e()).floatValue() > 0.02f ? 1.0f : 0.0f);
                break;
            case 2:
                float f = -((Float) obj).floatValue();
                ej6Var.i();
                rr5.Y(ej6Var.a, null, null, new wd4(ej6Var, f, ek1Var, b2), 3);
                break;
            case 3:
                x64 x64Var = (x64) obj;
                x64Var.getClass();
                ej6Var.k = x64Var;
                break;
            case 4:
                float fFloatValue = ((Float) obj).floatValue();
                ej6Var.i();
                rr5.Y(ej6Var.a, null, null, new wd4(ej6Var, fFloatValue, ek1Var, b2), 3);
                break;
            case 5:
                ej6Var.g(((Float) obj).floatValue());
                break;
            case 6:
                z63 z63Var3 = (z63) obj;
                z63Var3.getClass();
                z63Var3.m((float) Math.pow(v62.A(1.0f - (v62.A(((Number) ej6Var.b.e()).floatValue(), 0.0f, 1.0f) / 0.45f), 0.0f, 1.0f), 1.5d));
                z63Var3.N0(ut8.a(0.5f, 0.0f));
                break;
            case 7:
                z63 z63Var4 = (z63) obj;
                z63Var4.getClass();
                z63Var4.m(k02.S(((Number) ej6Var.b.e()).floatValue() / 0.2f));
                break;
            case 8:
                z63 z63Var5 = (z63) obj;
                z63Var5.getClass();
                z63Var5.m(k02.S((((Number) ej6Var.b.e()).floatValue() - 0.08f) / 0.42f));
                break;
            default:
                z63 z63Var6 = (z63) obj;
                z63Var6.getClass();
                float fFloatValue2 = ((Number) ej6Var.b.e()).floatValue();
                z63Var6.m(fFloatValue2 < 0.999f ? k02.S((fFloatValue2 - 0.08f) / 0.42f) : 1.0f);
                z63Var6.W(2);
                break;
        }
        return dj9Var;
    }
}
