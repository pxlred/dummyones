package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class r40 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ q50 Y;
    public final /* synthetic */ pj8 Z;
    public final /* synthetic */ float[] h0;

    public /* synthetic */ r40(q50 q50Var, up3 up3Var, float[] fArr, byte b) {
        this.X = b;
        this.Y = q50Var;
        this.Z = up3Var;
        this.h0 = fArr;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = 0;
        pj8 pj8Var = this.Z;
        switch (b) {
            case 0:
                n92 n92Var = (n92) obj;
                n92Var.getClass();
                float fFloatValue = ((Number) pj8Var.getValue()).floatValue();
                float[] fArr = this.h0;
                fArr.getClass();
                while (i < 3) {
                    fArr[i] = ((0.5f - (((float) Math.cos((fFloatValue - (i / 3.0f)) * 6.2831855f)) * 0.5f)) * 0.45f) + 0.55f;
                    i++;
                }
                mj7.w0(n92Var, this.Y, 0.0f, 0L, 0.0f, fArr, 46);
                break;
            default:
                n92 n92Var2 = (n92) obj;
                n92Var2.getClass();
                float fFloatValue2 = ((Number) pj8Var.getValue()).floatValue();
                float[] fArr2 = this.h0;
                fArr2.getClass();
                while (i < 3) {
                    fArr2[i] = ((0.5f - (((float) Math.cos((fFloatValue2 - (i / 3.0f)) * 6.2831855f)) * 0.5f)) * 0.45f) + 0.55f;
                    i++;
                }
                mj7.w0(n92Var2, this.Y, 0.0f, 0L, 0.0f, fArr2, 46);
                break;
        }
        return dj9Var;
    }
}
