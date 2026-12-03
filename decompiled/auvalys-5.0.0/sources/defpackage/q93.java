package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class q93 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ float Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ q93(eu8 eu8Var, float f, long j) {
        this.X = (byte) 1;
        this.h0 = eu8Var;
        this.Y = f;
        this.Z = j;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        sj sjVarA;
        bq8 bq8Var;
        byte b = this.X;
        long j = this.Z;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.h0;
        float f = this.Y;
        switch (b) {
            case 0:
                zq5 zq5Var = (zq5) obj2;
                n92 n92Var = (n92) obj;
                n92Var.getClass();
                if (!di9.a(((p81) zq5Var.getValue()).a, j)) {
                    float fD0 = n92Var.D0(f);
                    float fMin = Math.min(n92Var.D0(240.0f) + fD0, Float.intBitsToFloat((int) (n92Var.b() & 4294967295L)));
                    if (fMin > fD0) {
                        p81 p81Var = (p81) zq5Var.getValue();
                        long j2 = p81Var.a;
                        n92.T0(n92Var, n69.F(r55.Z(p81Var, new p81(j)), fD0, fMin, 8), (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(fD0) & 4294967295L), 0L, 0.0f, null, 0, 124);
                    }
                }
                return dj9Var;
            case 1:
                n92 n92Var2 = (n92) obj;
                n92Var2.getClass();
                float fH = ((eu8) obj2).a.h();
                if (fH > 1.0f) {
                    float fA = v62.A(fH / f, 0.0f, 1.0f);
                    float fD02 = n92Var2.D0(15.0f);
                    float fD03 = n92Var2.D0(14.0f) + fD02;
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (n92Var2.b() & 4294967295L)) / 2.0f;
                    float f2 = (0.4f * fA) + 0.6f;
                    n92.X0(n92Var2, p81.c(j, 0.1f * fA), fD02 * f2, (Float.floatToRawIntBits(fD03) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L), 0.0f, null, 0, 120);
                    float fD04 = n92Var2.D0(9.0f);
                    eq eqVarH0 = n92Var2.H0();
                    long jF = eqVarH0.F();
                    eqVarH0.z().i();
                    try {
                        n85 n85Var = (n85) eqVarH0.Y;
                        float f3 = fD04 * f2;
                        n85Var.J(fD03 - f3, fIntBitsToFloat - f3);
                        n85Var.I(f2, f2, 0L);
                        float fD05 = n92Var2.D0(18.0f) / 24.0f;
                        sj sjVar = d6.g;
                        if (sjVar == null || d6.f != fD05) {
                            d6.f = fD05;
                            sjVarA = vj.a();
                            float f4 = 9.5f * fD05;
                            sjVarA.h(f4, 6.0f * fD05);
                            float f5 = 4.0f * fD05;
                            float f6 = 11.5f * fD05;
                            sjVarA.g(f5, f6);
                            sjVarA.g(f4, 17.0f * fD05);
                            sjVarA.h(f5, f6);
                            sjVarA.g(14.0f * fD05, f6);
                            float f7 = fD05 * 20.0f;
                            sjVarA.e(fD05 * 17.3f, f6, f7, fD05 * 14.2f, f7, fD05 * 17.5f);
                            sjVarA.g(f7, fD05 * 19.0f);
                            d6.g = sjVarA;
                        } else {
                            sjVarA = sjVar;
                        }
                        long jC = p81.c(j, fA);
                        float fD06 = n92Var2.D0(1.8f);
                        bq8 bq8Var2 = d6.i;
                        if (bq8Var2 == null || d6.h != fD06) {
                            d6.h = fD06;
                            bq8 bq8Var3 = new bq8(fD06, 0.0f, 1, 1, null, 18);
                            d6.i = bq8Var3;
                            bq8Var = bq8Var3;
                        } else {
                            bq8Var = bq8Var2;
                        }
                        n92.d1(n92Var2, sjVarA, jC, 0.0f, bq8Var, 52);
                    } finally {
                        wl1.t(eqVarH0, jF);
                    }
                }
                return dj9Var;
            default:
                pj8 pj8Var = (pj8) obj2;
                n92 n92Var3 = (n92) obj;
                n92Var3.getClass();
                float fD07 = n92Var3.D0(88.0f);
                int i = 0;
                while (true) {
                    long j3 = this.Z;
                    if (i >= 2) {
                        float fD08 = n92Var3.D0(100.0f);
                        float fD09 = n92Var3.D0(4.0f);
                        n92.X0(n92Var3, p81.c(j3, 0.18f), fD08, 0L, 0.0f, new bq8(fD09, 0.0f, 0, 0, null, 30), 0, 108);
                        float fA2 = v62.A(f, 0.0f, 1.0f) * 360.0f;
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (n92Var3.P0() >> 32)) - fD08;
                        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (n92Var3.P0() & 4294967295L)) - fD08;
                        float f8 = fD08 * 2.0f;
                        n92.Y(n92Var3, j3, -90.0f, fA2, (Float.floatToRawIntBits(fIntBitsToFloat2) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat3) & 4294967295L), (Float.floatToRawIntBits(f8) << 32) | (Float.floatToRawIntBits(f8) & 4294967295L), 0.0f, new bq8(fD09, 0.0f, 1, 0, null, 26), 832);
                        return dj9Var;
                    }
                    float fFloatValue = ((i * 0.5f) + ((Number) pj8Var.getValue()).floatValue()) % 1.0f;
                    n92.X0(n92Var3, p81.c(j3, 0.32f * (1.0f - fFloatValue)), yf9.a(fFloatValue, 0.5f, 1.0f, fD07), 0L, 0.0f, null, 0, 124);
                    i++;
                }
        }
    }

    public /* synthetic */ q93(long j, float f, pj8 pj8Var, byte b) {
        this.X = b;
        this.Z = j;
        this.Y = f;
        this.h0 = pj8Var;
    }
}
