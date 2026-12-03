package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ek5 implements h13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ long h0;
    public final /* synthetic */ pj8 i0;
    public final /* synthetic */ Object j0;

    public /* synthetic */ ek5(th6 th6Var, c86 c86Var, long j, boolean z, long j2) {
        this.j0 = th6Var;
        this.i0 = c86Var;
        this.Z = j;
        this.Y = z;
        this.h0 = j2;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        long j;
        long j2;
        long j3;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.j0;
        pj8 pj8Var = this.i0;
        boolean z = this.Y;
        switch (b) {
            case 0:
                r74 r74Var = (r74) obj;
                r74Var.getClass();
                lt0 lt0Var = r74Var.X;
                r74Var.d();
                long jH = ((th6) obj2).j.h();
                float fA = jH > 0 ? v62.A(((Number) pj8Var.getValue()).longValue() / jH, 0.0f, 1.0f) : 0.0f;
                float fD0 = r74Var.D0(2.0f);
                n92.I0(r74Var, this.Z, 0L, (Float.floatToRawIntBits(Float.intBitsToFloat((int) (lt0Var.b() >> 32))) << 32) | (Float.floatToRawIntBits(fD0) & 4294967295L), 0.0f, null, 0, 122);
                long j4 = this.h0;
                if (!z) {
                    n92.I0(r74Var, j4, 0L, (Float.floatToRawIntBits(Float.intBitsToFloat((int) (lt0Var.b() >> 32)) * fA) << 32) | (Float.floatToRawIntBits(fD0) & 4294967295L), 0.0f, null, 0, 122);
                    break;
                } else {
                    n92.I0(r74Var, j4, (Float.floatToRawIntBits((1.0f - fA) * Float.intBitsToFloat((int) (lt0Var.b() >> 32))) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (lt0Var.b() >> 32)) * fA) << 32) | (Float.floatToRawIntBits(fD0) & 4294967295L), 0.0f, null, 0, 120);
                    break;
                }
            default:
                pj8 pj8Var2 = (pj8) obj2;
                n92 n92Var = (n92) obj;
                n92Var.getClass();
                float fD02 = n92Var.D0(8.0f);
                float fD03 = n92Var.D0(14.0f);
                long jFloatToRawIntBits = (Float.floatToRawIntBits(fD03) & 4294967295L) | (Float.floatToRawIntBits(fD03) << 32);
                long jFloatToRawIntBits2 = (Float.floatToRawIntBits(n92Var.D0(2.0f)) & 4294967295L) | (Float.floatToRawIntBits(fD02) << 32);
                long jFloatToRawIntBits3 = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (n92Var.b() >> 32)) - (2.0f * fD02)) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (n92Var.b() & 4294967295L)) - n92Var.D0(4.0f)) & 4294967295L);
                if (z) {
                    float fD04 = n92Var.D0(14.0f);
                    n92.M(n92Var, this.Z, 0L, n92Var.b(), (Float.floatToRawIntBits(fD04) << 32) | (Float.floatToRawIntBits(fD04) & 4294967295L), null, 0.0f, 242);
                }
                if (p81.d(((p81) pj8Var.getValue()).a) > 0.001f) {
                    j = jFloatToRawIntBits;
                    j2 = jFloatToRawIntBits2;
                    j3 = jFloatToRawIntBits3;
                    n92.M(n92Var, ((p81) pj8Var.getValue()).a, j2, j3, j, null, 0.0f, 240);
                } else {
                    j = jFloatToRawIntBits;
                    j2 = jFloatToRawIntBits2;
                    j3 = jFloatToRawIntBits3;
                }
                if (((Boolean) pj8Var2.getValue()).booleanValue() && !z) {
                    n92.M(n92Var, this.h0, j2, j3, j, null, 0.0f, 240);
                    break;
                }
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ ek5(boolean z, long j, long j2, vm vmVar, zq5 zq5Var) {
        this.Y = z;
        this.Z = j;
        this.h0 = j2;
        this.i0 = vmVar;
        this.j0 = zq5Var;
    }
}
