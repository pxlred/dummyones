package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class wx9 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;

    public /* synthetic */ wx9(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
        this.h0 = obj3;
        this.i0 = obj4;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.i0;
        Object obj3 = this.h0;
        Object obj4 = this.Z;
        Object obj5 = this.Y;
        switch (b) {
            case 0:
                float[] fArr = (float[]) obj3;
                q50 q50Var = (q50) obj2;
                n92 n92Var = (n92) obj;
                n92Var.getClass();
                float fFloatValue = ((Number) ((um) obj5).e()).floatValue();
                float fA = um2.a(fFloatValue, 0.3f, 0.7f, 0.0f, 1.0f);
                float fFloatValue2 = ((Number) ((pj8) obj4).getValue()).floatValue();
                fArr.getClass();
                for (int i = 0; i < 3; i++) {
                    fArr[i] = ((0.5f - (((float) Math.cos((fFloatValue2 - (i / 3.0f)) * 6.2831855f)) * 0.5f)) * 0.19999999f) + 0.8f;
                }
                for (int i2 = 0; i2 < 3; i2++) {
                    fArr[i2] = yf9.a(fA, fArr[i2], 1.0f - fA, fA);
                }
                mj7.w0(n92Var, q50Var, 0.0f, 0L, v62.A(fFloatValue / 0.6f, 0.0f, 1.0f), fArr, 38);
                break;
            default:
                k76 k76Var = (k76) obj5;
                lb4 lb4Var = (lb4) obj;
                lb4Var.getClass();
                lb4.b0(lb4Var, "title", new ce1(-1562834726, true, new vm3(k76Var, (byte) 4)), 2);
                lb4.b0(lb4Var, "sub", new ce1(-1500747837, true, new vm3(k76Var, (byte) 5)), 2);
                ArrayList arrayList = kn8.a;
                lb4Var.c0(arrayList.size(), new ls7(new hg8((byte) 14), arrayList, (byte) 26), new lk(arrayList, (byte) 5), new ce1(802480018, true, new bz4(arrayList, obj4, obj3, (zq5) obj2, (byte) 5)));
                break;
        }
        return dj9Var;
    }
}
