package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class m implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ k76 Y;

    public /* synthetic */ m(k76 k76Var, byte b) {
        this.X = b;
        this.Y = k76Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        long j;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        k76 k76Var = this.Y;
        switch (b) {
            case 0:
                n92 n92Var = (n92) obj;
                n92Var.getClass();
                if (k76Var.n) {
                    List list = s50.a;
                    j = -4294967296L;
                } else {
                    List list2 = s50.a;
                    j = -64710545671979008L;
                }
                mj7.w0(n92Var, new q50(j, j), 0.0f, 0L, 0.0f, null, 62);
                break;
            default:
                n92 n92Var2 = (n92) obj;
                n92Var2.getClass();
                long jC = p81.c(k76Var.e, 0.08f);
                float fD0 = n92Var2.D0(2.0f);
                n92.M(n92Var2, jC, (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(fD0) & 4294967295L), n92Var2.b(), (4294967295L & Float.floatToRawIntBits(r1)) | (Float.floatToRawIntBits(n92Var2.D0(16.0f)) << 32), null, 0.0f, 240);
                break;
        }
        return dj9Var;
    }
}
