package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class bp1 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ pj8 Y;
    public final /* synthetic */ pj8 Z;

    public /* synthetic */ bp1(pj8 pj8Var, pj8 pj8Var2, byte b) {
        this.X = b;
        this.Y = pj8Var;
        this.Z = pj8Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        pj8 pj8Var = this.Z;
        pj8 pj8Var2 = this.Y;
        switch (b) {
            case 0:
                z63 z63Var = (z63) obj;
                z63Var.getClass();
                z63Var.q(((Number) pj8Var2.getValue()).floatValue());
                z63Var.i(((Number) pj8Var2.getValue()).floatValue());
                z63Var.m(((Number) pj8Var.getValue()).floatValue());
                break;
            case 1:
                n92 n92Var = (n92) obj;
                n92Var.getClass();
                n92.T0(n92Var, n69.F(r55.Z(pj8Var2.getValue(), pj8Var.getValue()), 0.0f, 0.0f, 14), 0L, 0L, 0.0f, null, 0, 126);
                break;
            case 2:
                z63 z63Var2 = (z63) obj;
                z63Var2.getClass();
                float fFloatValue = ((Number) pj8Var2.getValue()).floatValue();
                float fFloatValue2 = ((Number) pj8Var.getValue()).floatValue() * ((0.28f * fFloatValue) + 0.72f);
                z63Var2.q(fFloatValue2);
                z63Var2.i(fFloatValue2);
                z63Var2.m(v62.A((fFloatValue - 0.35f) / 0.2f, 0.0f, 1.0f));
                break;
            case 3:
                z63 z63Var3 = (z63) obj;
                z63Var3.getClass();
                z63Var3.m(((Number) pj8Var2.getValue()).floatValue() * (((Boolean) pj8Var.getValue()).booleanValue() ? 0.45f : 1.0f));
                break;
            default:
                n92 n92Var2 = (n92) obj;
                float fD0 = n92Var2.D0(2.0f);
                float f = fD0 / 2.0f;
                n92.X0(n92Var2, ((p81) pj8Var2.getValue()).a, n92Var2.D0(10.0f) - f, 0L, 0.0f, new bq8(fD0, 0.0f, 0, 0, null, 30), 0, 108);
                if (d72.a(((d72) pj8Var.getValue()).X, 0.0f) > 0) {
                    n92.X0(n92Var2, ((p81) pj8Var2.getValue()).a, n92Var2.D0(((d72) pj8Var.getValue()).X) - f, 0L, 0.0f, lp2.a, 0, 108);
                    break;
                }
                break;
        }
        return dj9Var;
    }
}
