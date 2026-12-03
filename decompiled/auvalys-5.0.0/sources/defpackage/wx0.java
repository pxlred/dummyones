package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class wx0 implements h13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ float Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ pj8 k0;
    public final /* synthetic */ Object l0;

    public /* synthetic */ wx0(float f, le9 le9Var, le9 le9Var2, nx0 nx0Var, pj8 pj8Var, pj8 pj8Var2, vm vmVar) {
        this.Y = f;
        this.Z = le9Var;
        this.h0 = le9Var2;
        this.l0 = nx0Var;
        this.i0 = pj8Var;
        this.j0 = pj8Var2;
        this.k0 = vmVar;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        pj8 pj8Var;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.l0;
        pj8 pj8Var2 = this.k0;
        Object obj3 = this.j0;
        Object obj4 = this.i0;
        Object obj5 = this.Z;
        switch (b) {
            case 0:
                pj8 pj8Var3 = (pj8) obj5;
                pj8 pj8Var4 = (pj8) this.h0;
                nx0 nx0Var = (nx0) obj2;
                n92 n92Var = (n92) obj;
                long j = ((p81) ((pj8) obj4).getValue()).a;
                long j2 = ((p81) ((pj8) obj3).getValue()).a;
                float fD0 = n92Var.D0(2.0f);
                float f = this.Y;
                bq8 bq8Var = new bq8(f, 0.0f, 0, 0, null, 30);
                float f2 = bq8Var.a;
                float f3 = f2 / 2.0f;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (n92Var.b() >> 32));
                boolean zA = di9.a(j, j2);
                lp2 lp2Var = lp2.a;
                if (zA) {
                    n92.M(n92Var, j, 0L, (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L), (Float.floatToRawIntBits(fD0) << 32) | (Float.floatToRawIntBits(fD0) & 4294967295L), lp2Var, 0.0f, 226);
                    pj8Var = pj8Var4;
                } else {
                    long jFloatToRawIntBits = (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32);
                    float f4 = fIntBitsToFloat - (f2 * 2.0f);
                    pj8Var = pj8Var4;
                    long jFloatToRawIntBits2 = (Float.floatToRawIntBits(f4) & 4294967295L) | (Float.floatToRawIntBits(f4) << 32);
                    float fMax = Math.max(0.0f, fD0 - f2);
                    n92.M(n92Var, j, jFloatToRawIntBits, jFloatToRawIntBits2, (Float.floatToRawIntBits(fMax) << 32) | (Float.floatToRawIntBits(fMax) & 4294967295L), lp2Var, 0.0f, 224);
                    float f5 = fD0 - f3;
                    n92.M(n92Var, j2, (Float.floatToRawIntBits(f3) & 4294967295L) | (Float.floatToRawIntBits(f3) << 32), (Float.floatToRawIntBits(r23) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat - f2) << 32), (Float.floatToRawIntBits(f5) << 32) | (Float.floatToRawIntBits(f5) & 4294967295L), bq8Var, 0.0f, 224);
                }
                long j3 = ((p81) pj8Var2.getValue()).a;
                float fFloatValue = ((Number) pj8Var3.getValue()).floatValue();
                float fFloatValue2 = ((Number) pj8Var.getValue()).floatValue();
                bq8 bq8Var2 = new bq8(f, 0.0f, 2, 0, null, 26);
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (n92Var.b() >> 32));
                float fB = x32.B(0.4f, 0.5f, fFloatValue2);
                float fB2 = x32.B(0.7f, 0.5f, fFloatValue2);
                float fB3 = x32.B(0.5f, 0.5f, fFloatValue2);
                float fB4 = x32.B(0.3f, 0.5f, fFloatValue2);
                sj sjVar = nx0Var.a;
                sj sjVar2 = nx0Var.c;
                sjVar.k();
                sj sjVar3 = nx0Var.a;
                sjVar3.h(0.2f * fIntBitsToFloat2, fB3 * fIntBitsToFloat2);
                sjVar3.g(fB * fIntBitsToFloat2, fB2 * fIntBitsToFloat2);
                sjVar3.g(0.8f * fIntBitsToFloat2, fIntBitsToFloat2 * fB4);
                uj ujVar = nx0Var.b;
                ujVar.b(sjVar3);
                sjVar2.k();
                ujVar.a(0.0f, ujVar.a.getLength() * fFloatValue, sjVar2);
                n92.d1(n92Var, sjVar2, j3, 0.0f, bq8Var2, 52);
                break;
            default:
                lo loVar = (lo) obj4;
                ro roVar = (ro) pj8Var2;
                long jLongValue = ((Long) obj).longValue();
                po poVar = new po(this.h0, loVar.d(), (wo) obj3, jLongValue, loVar.h(), jLongValue, new st8(roVar, (byte) 1));
                ut8.j(poVar, jLongValue, this.Y, loVar, roVar, (h13) obj2);
                ((ad7) obj5).X = poVar;
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ wx0(ad7 ad7Var, Object obj, lo loVar, wo woVar, ro roVar, float f, h13 h13Var) {
        this.Z = ad7Var;
        this.h0 = obj;
        this.i0 = loVar;
        this.j0 = woVar;
        this.k0 = roVar;
        this.Y = f;
        this.l0 = h13Var;
    }
}
