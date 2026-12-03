package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class y11 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ pj8 Z;

    public /* synthetic */ y11(long j, pj8 pj8Var, byte b) {
        this.X = b;
        this.Y = j;
        this.Z = pj8Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        pj8 pj8Var = this.Z;
        long j = this.Y;
        switch (b) {
            case 0:
                n92 n92Var = (n92) obj;
                n92Var.getClass();
                float fFloatValue = ((Number) pj8Var.getValue()).floatValue();
                if (fFloatValue < 0.0f) {
                    fFloatValue = 0.0f;
                }
                if (fFloatValue > 0.01f) {
                    float fB = (f68.b(n92Var.b()) / 2.0f) * fFloatValue;
                    n92.X0(n92Var, p81.c(j, (fFloatValue > 1.0f ? 1.0f : fFloatValue) * 0.22f), fB, 0L, 0.0f, null, 0, 124);
                    if (fFloatValue > 1.0f) {
                        fFloatValue = 1.0f;
                    }
                    n92.X0(n92Var, p81.c(j, fFloatValue * 0.45f), fB - n92Var.D0(0.5f), 0L, 0.0f, new bq8(n92Var.D0(1.0f), 0.0f, 0, 0, null, 30), 0, 108);
                    break;
                }
                break;
            default:
                n92 n92Var2 = (n92) obj;
                n92Var2.getClass();
                if (((Number) pj8Var.getValue()).floatValue() > 0.001f) {
                    long jC = p81.c(j, 0.28f);
                    float fFloatValue2 = ((Number) pj8Var.getValue()).floatValue() * Float.intBitsToFloat((int) (n92Var2.b() >> 32));
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (n92Var2.b() & 4294967295L)) / 2.0f;
                    n92.M(n92Var2, jC, 0L, (Float.floatToRawIntBits(Float.intBitsToFloat((int) (n92Var2.b() & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits(fFloatValue2) << 32), (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L), null, 0.0f, 242);
                    break;
                }
                break;
        }
        return dj9Var;
    }
}
