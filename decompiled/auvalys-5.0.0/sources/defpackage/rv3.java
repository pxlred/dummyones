package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class rv3 implements h13 {
    public final /* synthetic */ byte X = 2;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ long i0;
    public final /* synthetic */ Object j0;

    public /* synthetic */ rv3(long j, Float f, long j2, pj8 pj8Var, vm vmVar) {
        this.Z = j;
        this.Y = f;
        this.i0 = j2;
        this.j0 = pj8Var;
        this.h0 = vmVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v5, types: [n85] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v8, types: [long] */
    @Override // defpackage.h13
    public final Object b(Object obj) throws Throwable {
        long j;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.h0;
        Object obj3 = this.j0;
        Object obj4 = this.Y;
        switch (b) {
            case 0:
                xo6 xo6Var = (xo6) obj4;
                sj sjVar = (sj) obj3;
                long j2 = this.Z;
                float[] fArr = (float[]) obj2;
                long j3 = this.i0;
                n92 n92Var = (n92) obj;
                n92Var.getClass();
                lj3 lj3Var = xo6Var != null ? (lj3) xo6Var.a.getValue() : null;
                eq eqVarH0 = n92Var.H0();
                long jF = eqVarH0.F();
                eqVarH0.z().i();
                try {
                    long j4 = (n85) eqVarH0.Y;
                    j4.w(sjVar);
                    try {
                        if (lj3Var == null || xo6Var == null) {
                            j4 = jF;
                            n92.I0(n92Var, j2, 0L, 0L, 0.0f, null, 0, 126);
                        } else {
                            cw3.d(n92Var, xo6Var, lj3Var, xo6Var.b - fArr[0], xo6Var.c - fArr[1]);
                            j4 = jF;
                            n92.I0(n92Var, j3, 0L, 0L, 0.0f, null, 0, 126);
                        }
                        wl1.t(eqVarH0, j4);
                        return dj9Var;
                    } catch (Throwable th) {
                        th = th;
                        j = j4;
                        wl1.t(eqVarH0, j);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    j = jF;
                }
            case 1:
                ni0 ni0Var = (ni0) obj;
                ni0Var.getClass();
                return ni0Var.d(new rv3((xo6) obj4, w43.d(((fk7) obj3).a(ni0Var.X.b(), ni0Var.X.getLayoutDirection(), ni0Var)), this.Z, (float[]) obj2, this.i0));
            default:
                Float f = (Float) obj4;
                pj8 pj8Var = (pj8) obj3;
                pj8 pj8Var2 = (pj8) obj2;
                n92 n92Var2 = (n92) obj;
                n92Var2.getClass();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (n92Var2.b() & 4294967295L)) / 2.0f;
                long jFloatToRawIntBits = (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L);
                n92.M(n92Var2, this.Z, 0L, n92Var2.b(), jFloatToRawIntBits, null, 0.0f, 242);
                long j5 = this.i0;
                if (f != null) {
                    float fFloatValue = ((Number) pj8Var2.getValue()).floatValue() * Float.intBitsToFloat((int) (n92Var2.b() >> 32));
                    float fIntBitsToFloat2 = ((Number) pj8Var2.getValue()).floatValue() > 0.0f ? Float.intBitsToFloat((int) (n92Var2.b() & 4294967295L)) : 0.0f;
                    if (fFloatValue < fIntBitsToFloat2) {
                        fFloatValue = fIntBitsToFloat2;
                    }
                    if (fFloatValue > 0.0f) {
                        n92.M(n92Var2, j5, 0L, (Float.floatToRawIntBits(fFloatValue) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (n92Var2.b() & 4294967295L))) & 4294967295L), jFloatToRawIntBits, null, 0.0f, 242);
                    }
                } else {
                    float fIntBitsToFloat3 = Float.intBitsToFloat((int) (n92Var2.b() >> 32)) * 0.34f;
                    float fFloatValue2 = (((Number) pj8Var.getValue()).floatValue() * (Float.intBitsToFloat((int) (n92Var2.b() >> 32)) + fIntBitsToFloat3)) + (-fIntBitsToFloat3);
                    float f2 = fFloatValue2 < 0.0f ? 0.0f : fFloatValue2;
                    float f3 = fFloatValue2 + fIntBitsToFloat3;
                    float fIntBitsToFloat4 = Float.intBitsToFloat((int) (n92Var2.b() >> 32));
                    if (f3 > fIntBitsToFloat4) {
                        f3 = fIntBitsToFloat4;
                    }
                    if (po6.a()) {
                        n92.M(n92Var2, p81.c(j5, 0.5f), (Float.floatToRawIntBits(0.0f) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (n92Var2.b() >> 32)) * 0.34f) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (n92Var2.b() & 4294967295L))) & 4294967295L), jFloatToRawIntBits, null, 0.0f, 240);
                    } else if (f3 > f2) {
                        n92.M(n92Var2, j5, (Float.floatToRawIntBits(0.0f) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32), (Float.floatToRawIntBits(f3 - f2) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (n92Var2.b() & 4294967295L))) & 4294967295L), jFloatToRawIntBits, null, 0.0f, 240);
                        return dj9Var;
                    }
                }
                return dj9Var;
        }
    }

    public /* synthetic */ rv3(xo6 xo6Var, sj sjVar, long j, float[] fArr, long j2) {
        this.Y = xo6Var;
        this.j0 = sjVar;
        this.Z = j;
        this.h0 = fArr;
        this.i0 = j2;
    }

    public /* synthetic */ rv3(fk7 fk7Var, xo6 xo6Var, long j, float[] fArr, long j2) {
        this.j0 = fk7Var;
        this.Y = xo6Var;
        this.Z = j;
        this.h0 = fArr;
        this.i0 = j2;
    }
}
