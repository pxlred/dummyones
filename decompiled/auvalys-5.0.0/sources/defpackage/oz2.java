package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class oz2 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ u15 Y;

    public /* synthetic */ oz2(u15 u15Var, byte b) {
        this.X = b;
        this.Y = u15Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        u15 u15Var = this.Y;
        switch (b) {
            case 0:
                z63 z63Var = (z63) obj;
                z63Var.getClass();
                z63Var.m(1.0f - k02.S(((Number) u15Var.b.e()).floatValue() / 0.45f));
                break;
            case 1:
                z63 z63Var2 = (z63) obj;
                z63Var2.getClass();
                float fS = k02.S((((Number) u15Var.b.e()).floatValue() - 0.55f) / 0.45f);
                z63Var2.m(fS);
                float f = (fS * 0.1f) + 0.9f;
                z63Var2.q(f);
                z63Var2.i(f);
                break;
            case 2:
                z63 z63Var3 = (z63) obj;
                z63Var3.getClass();
                float fFloatValue = ((Number) u15Var.b.e()).floatValue();
                float fS2 = k02.S(u15Var.k ? (fFloatValue - 0.3f) / 0.55f : (fFloatValue - 0.35f) / 0.5f);
                z63Var3.m(fS2);
                z63Var3.f(z63Var3.a() * 24.0f * (1.0f - fS2));
                if (!u15Var.a() && fFloatValue <= 0.0f) {
                    f = 100000.0f;
                }
                z63Var3.s(f);
                z63Var3.W(2);
                break;
            case 3:
                x64 x64Var = (x64) obj;
                x64Var.getClass();
                u15Var.d = x64Var;
                break;
            case 4:
                z63 z63Var4 = (z63) obj;
                z63Var4.getClass();
                z63Var4.f((((Number) u15Var.b.e()).floatValue() - (u15Var.a() ? 1.0f : 0.0f)) * u15Var.c);
                break;
            case 5:
                x64 x64Var2 = (x64) obj;
                x64Var2.getClass();
                u15Var.e = x64Var2;
                break;
            case 6:
                x64 x64Var3 = (x64) obj;
                x64Var3.getClass();
                u15Var.f = x64Var3;
                u15Var.m = true;
                break;
            case 7:
                z63 z63Var5 = (z63) obj;
                z63Var5.getClass();
                float fFloatValue2 = ((Number) u15Var.b.e()).floatValue();
                z63Var5.m(k02.S(u15Var.k ? (fFloatValue2 - 0.96f) / 0.04f : (fFloatValue2 - 0.5f) / 0.5f));
                float fS3 = u15Var.k ? 1.0f : (k02.S((fFloatValue2 - 0.5f) / 0.5f) * 0.08f) + 0.92f;
                z63Var5.q(fS3);
                z63Var5.i(fS3);
                break;
            case 8:
                z63 z63Var6 = (z63) obj;
                z63Var6.getClass();
                float fFloatValue3 = ((Number) u15Var.b.e()).floatValue();
                z63Var6.m(1.0f - k02.S(u15Var.k ? fFloatValue3 / 0.3f : fFloatValue3 / 0.4f));
                z63Var6.W(2);
                break;
            case 9:
                z63 z63Var7 = (z63) obj;
                z63Var7.getClass();
                float fFloatValue4 = ((Number) u15Var.b.e()).floatValue();
                z63Var7.m(1.0f - k02.S(fFloatValue4 / 0.35f));
                z63Var7.f((fFloatValue4 - (u15Var.a() ? 1.0f : 0.0f)) * u15Var.c);
                break;
            default:
                z63 z63Var8 = (z63) obj;
                z63Var8.getClass();
                float fFloatValue5 = ((Number) u15Var.b.e()).floatValue();
                z63Var8.m(1.0f - k02.S(u15Var.k ? fFloatValue5 / 0.3f : fFloatValue5 / 0.4f));
                z63Var8.W(2);
                break;
        }
        return dj9Var;
    }
}
