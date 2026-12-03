package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class t73 implements h13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ float Y;
    public final /* synthetic */ float Z;
    public final /* synthetic */ float h0;
    public final /* synthetic */ long i0;
    public final /* synthetic */ Object j0;

    public /* synthetic */ t73(float f, float f2, float f3, long j, um umVar) {
        this.Y = f;
        this.Z = f2;
        this.h0 = f3;
        this.i0 = j;
        this.j0 = umVar;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        long j = 4294967295L;
        Object obj2 = this.j0;
        float f = this.h0;
        float f2 = this.Z;
        float f3 = this.Y;
        switch (b) {
            case 0:
                r74 r74Var = (r74) obj;
                r74Var.getClass();
                r74Var.d();
                int[] iArr = ((w42) obj2).a;
                if (iArr.length != 0) {
                    float fD0 = r74Var.D0(f3);
                    float fD02 = r74Var.D0(f2);
                    float fMax = Math.max(0.5f, r74Var.D0(f));
                    int length = iArr.length;
                    int i = 0;
                    while (i < length) {
                        float f4 = iArr[i] - (fMax / 2.0f);
                        long j2 = j;
                        n92.I0(r74Var, this.i0, (Float.floatToRawIntBits(fD0) << 32) | (Float.floatToRawIntBits(f4) & j), (Float.floatToRawIntBits((Float.intBitsToFloat((int) (r74Var.X.b() >> 32)) - fD0) - fD02) << 32) | (Float.floatToRawIntBits(fMax) & j2), 0.0f, null, 0, 120);
                        i++;
                        j = j2;
                    }
                }
                return dj9.a;
            default:
                final um umVar = (um) obj2;
                ni0 ni0Var = (ni0) obj;
                ni0Var.getClass();
                float fA = ni0Var.a() * f3;
                float fA2 = ni0Var.a() * f2;
                final long jFloatToRawIntBits = (Float.floatToRawIntBits(fA) << 32) | (4294967295L & Float.floatToRawIntBits(fA2));
                final float fA3 = ni0Var.a() * f;
                final long j3 = this.i0;
                return ni0Var.d(new h13() { // from class: f97
                    @Override // defpackage.h13
                    public final Object b(Object obj3) {
                        n92 n92Var = (n92) obj3;
                        n92Var.getClass();
                        n92.X0(n92Var, j3, ((Number) umVar.e()).floatValue() * fA3, jFloatToRawIntBits, 0.0f, null, 0, 120);
                        return dj9.a;
                    }
                });
        }
    }

    public /* synthetic */ t73(w42 w42Var, float f, float f2, float f3, long j) {
        this.j0 = w42Var;
        this.Y = f;
        this.Z = f2;
        this.h0 = f3;
        this.i0 = j;
    }
}
