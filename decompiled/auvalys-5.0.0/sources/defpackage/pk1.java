package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class pk1 implements h13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ long Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ pk1(long j, long j2, zq5 zq5Var) {
        this.Y = j;
        this.Z = j2;
        this.h0 = zq5Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        char c = ' ';
        long j = 4294967295L;
        Object obj2 = this.h0;
        switch (b) {
            case 0:
                n92 n92Var = (n92) obj;
                n92Var.getClass();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (n92Var.b() & 4294967295L)) / 2.0f;
                long jFloatToRawIntBits = (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L);
                n92.M(n92Var, this.Y, 0L, 0L, jFloatToRawIntBits, null, 0.0f, 246);
                float fFloatValue = (((Number) ((zq5) obj2).getValue()).floatValue() * (Float.intBitsToFloat((int) (n92Var.b() >> 32)) - n92Var.D0(28.0f))) + (n92Var.D0(28.0f) / 2.0f);
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (n92Var.b() & 4294967295L));
                if (fFloatValue < fIntBitsToFloat2) {
                    fFloatValue = fIntBitsToFloat2;
                }
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (n92Var.b() & 4294967295L));
                n92.M(n92Var, this.Z, 0L, (Float.floatToRawIntBits(fFloatValue) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat3) & 4294967295L), jFloatToRawIntBits, null, 0.0f, 242);
                break;
            default:
                ri8 ri8Var = (ri8) obj2;
                r74 r74Var = (r74) obj;
                r74Var.getClass();
                lt0 lt0Var = r74Var.X;
                int[] iArr = ri8Var.a;
                int length = iArr.length;
                int i = 0;
                while (i < length) {
                    float f = iArr[i];
                    char c2 = c;
                    long j2 = j;
                    n92.I0(r74Var, this.Y, (Float.floatToRawIntBits(0.0f) << c) | (Float.floatToRawIntBits(f) & j), (Float.floatToRawIntBits(1.0f) & j2) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (lt0Var.b() >> c))) << c2), 0.0f, null, 0, 120);
                    i++;
                    length = length;
                    iArr = iArr;
                    c = c2;
                    j = j2;
                }
                char c3 = c;
                long j3 = j;
                float fD0 = r74Var.D0(8.0f);
                int[] iArr2 = ri8Var.b;
                for (float f2 : iArr2) {
                    n92.I0(r74Var, this.Z, (Float.floatToRawIntBits(f2) & j3) | (Float.floatToRawIntBits(0.0f) << c3), (Float.floatToRawIntBits(fD0) & j3) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (lt0Var.b() >> c3))) << c3), 0.0f, null, 0, 120);
                }
                r74Var.d();
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ pk1(ri8 ri8Var, long j, long j2) {
        this.h0 = ri8Var;
        this.Y = j;
        this.Z = j2;
    }
}
