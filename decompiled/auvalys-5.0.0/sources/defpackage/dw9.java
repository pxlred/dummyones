package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class dw9 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ um Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ ai6 h0;
    public final /* synthetic */ float i0;
    public final /* synthetic */ l79 j0;
    public final /* synthetic */ b89 k0;
    public final /* synthetic */ k76 l0;

    public /* synthetic */ dw9(um umVar, boolean z, ai6 ai6Var, float f, l79 l79Var, b89 b89Var, k76 k76Var, byte b) {
        this.X = b;
        this.Y = umVar;
        this.Z = z;
        this.h0 = ai6Var;
        this.i0 = f;
        this.j0 = l79Var;
        this.k0 = b89Var;
        this.l0 = k76Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) throws Throwable {
        ai6 ai6Var;
        long j;
        eq eqVar;
        long j2;
        switch (this.X) {
            case 0:
                ni0 ni0Var = (ni0) obj;
                ni0Var.getClass();
                return ni0Var.d(new dw9(this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, this.l0, (byte) 1));
            default:
                ai6 ai6Var2 = this.h0;
                long j3 = ai6Var2.a;
                k76 k76Var = this.l0;
                n92 n92Var = (n92) obj;
                n92Var.getClass();
                float fFloatValue = ((Number) this.Y.e()).floatValue();
                float fD0 = n92Var.D0(9.0f);
                float fIntBitsToFloat = Float.intBitsToFloat((int) (n92Var.b() & 4294967295L)) / 2.0f;
                boolean z = this.Z;
                float f = this.i0;
                if (z) {
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (n92Var.b() >> 32)) * 0.015f * fFloatValue;
                    float f2 = fD0 - fIntBitsToFloat2;
                    float fIntBitsToFloat3 = (Float.intBitsToFloat((int) (n92Var.b() >> 32)) - fD0) + fIntBitsToFloat2;
                    float fD02 = n92Var.D0((5.0f * fFloatValue) + 0.0f + 6.0f + 0.0f);
                    n92.b1(n92Var, p81.c(j3, 0.25f), (Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L), (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat3) << 32), fD02, 1, null, 480);
                    if (f > 0.0f) {
                        n92.b1(n92Var, p81.c(j3, (fFloatValue * 0.28f) + 0.72f), (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32), (Float.floatToRawIntBits(((fIntBitsToFloat3 - f2) * f) + f2) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L), fD02, 1, null, 480);
                    }
                } else {
                    float fB = wl1.b(Float.intBitsToFloat((int) (n92Var.b() >> 32)) - fD0, fD0, f, fD0);
                    float fD03 = n92Var.D0((4.0f * fFloatValue) + 0.0f + 4.0f + 0.0f);
                    n92.b1(n92Var, p81.c(j3, 0.25f), (Float.floatToRawIntBits(fD0) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L), (Float.floatToRawIntBits(r10) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L), fD03, 1, null, 480);
                    if (f > 0.0f) {
                        j = j3;
                        ai6Var = ai6Var2;
                        n92.b1(n92Var, ai6Var2.a, (Float.floatToRawIntBits(fD0) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L), (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L) | (Float.floatToRawIntBits(fB) << 32), fD03, 1, null, 480);
                    } else {
                        ai6Var = ai6Var2;
                        j = j3;
                    }
                    if (fFloatValue > 0.01f) {
                        float fD04 = n92Var.D0(9.0f) * fFloatValue;
                        n92.X0(n92Var, ai6Var.a, fD04, (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L) | (Float.floatToRawIntBits(fB) << 32), 0.0f, null, 0, 120);
                        c79 c79VarA = l79.a(this.j0, fo0.o(k75.m0(f * 100.0f), "%"), this.k0, 0L, 1020);
                        float f3 = (int) (c79VarA.c >> 32);
                        float fMax = Math.max(n92Var.D0(20.0f) + f3, n92Var.D0(44.0f));
                        float fD05 = n92Var.D0(26.0f);
                        float fA = v62.A(fB - (fMax / 2.0f), 0.0f, Float.intBitsToFloat((int) (n92Var.b() >> 32)) - fMax);
                        float fD06 = ((fIntBitsToFloat - n92Var.D0(9.0f)) - n92Var.D0(4.0f)) - fD05;
                        float f4 = (0.12f * fFloatValue) + 0.88f;
                        long jFloatToRawIntBits = (Float.floatToRawIntBits(fA + r7) << 32) | (Float.floatToRawIntBits(fD06 + fD05) & 4294967295L);
                        eq eqVarH0 = n92Var.H0();
                        long jF = eqVarH0.F();
                        eqVarH0.z().i();
                        try {
                            ((n85) eqVarH0.Y).I(f4, f4, jFloatToRawIntBits);
                            long jFloatToRawIntBits2 = Float.floatToRawIntBits(r2) & 4294967295L;
                            eqVar = eqVarH0;
                            j2 = jF;
                            try {
                                n92.M(n92Var, p81.c(j, fFloatValue), (Float.floatToRawIntBits(fD06) & 4294967295L) | (Float.floatToRawIntBits(fA) << 32), (Float.floatToRawIntBits(fD05) & 4294967295L) | (Float.floatToRawIntBits(fMax) << 32), jFloatToRawIntBits2 | (Float.floatToRawIntBits(fD05 / 2.0f) << 32), null, 0.0f, 240);
                                aq8.d(n92Var, c79VarA, p81.c(k76Var.a, fFloatValue), (Float.floatToRawIntBits(((fMax - f3) / 2.0f) + fA) << 32) | (Float.floatToRawIntBits(((fD05 - ((int) (r1 & 4294967295L))) / 2.0f) + fD06) & 4294967295L), 248);
                                wl1.t(eqVar, j2);
                            } catch (Throwable th) {
                                th = th;
                                wl1.t(eqVar, j2);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            eqVar = eqVarH0;
                            j2 = jF;
                        }
                    }
                }
                return dj9.a;
        }
    }
}
