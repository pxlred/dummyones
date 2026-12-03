package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class s60 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ s60(long j, g6 g6Var) {
        this.X = (byte) 1;
        this.Y = j;
        this.Z = g6Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        long j = this.Y;
        Object obj2 = this.Z;
        switch (b) {
            case 0:
                sp1 sp1Var = (sp1) obj2;
                long jE = dy5.e(((dy5) obj).a, j);
                z50 z50Var = sp1Var.a;
                qp1 qp1VarA = sp1Var.a();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (jE >> 32));
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jE & 4294967295L));
                qp1VarA.getClass();
                float f = qp1VarA.a;
                float fMin = z50Var.d;
                if (f <= 1.05f * fMin) {
                    fMin = Math.min(fMin * 2.0f, z50Var.e);
                }
                sp1Var.b(z50Var.d(qp1VarA, fMin, fIntBitsToFloat, fIntBitsToFloat2));
                break;
            case 1:
                q7 q7Var = (q7) obj;
                q7Var.getClass();
                Long l = ((g6) obj2).Z;
                break;
            case 2:
                Float f2 = (Float) obj;
                ((zq5) obj2).setValue(f2);
                e86 e86Var = w05.a;
                w05.g.setValue(Long.valueOf(f2 != null ? (long) (f2.floatValue() * j) : -1L));
                break;
            case 3:
                List list = (List) obj2;
                n92 n92Var = (n92) obj;
                n92Var.getClass();
                float fD0 = n92Var.D0(60.0f);
                float fD02 = n92Var.D0(64.0f);
                float fD03 = n92Var.D0(0.5f);
                float f3 = fD03 < 1.0f ? 1.0f : fD03;
                int size = list.size();
                for (int i = 1; i < size; i++) {
                    float f4 = i * fD02;
                    n92.b1(n92Var, this.Y, (Float.floatToRawIntBits(fD0) << 32) | (Float.floatToRawIntBits(f4) & 4294967295L), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (n92Var.b() >> 32))) << 32) | (Float.floatToRawIntBits(f4) & 4294967295L), f3, 0, null, 496);
                }
                break;
            default:
                ca4 ca4Var = (ca4) obj2;
                ca4Var.d(ms3.c(((ms3) ((um) obj).e()).a, j));
                ca4Var.c.a();
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ s60(byte b, long j, Object obj) {
        this.X = b;
        this.Z = obj;
        this.Y = j;
    }
}
