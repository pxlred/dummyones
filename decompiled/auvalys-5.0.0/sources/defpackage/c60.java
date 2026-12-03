package defpackage;

import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class c60 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ float Z;

    public /* synthetic */ c60(long j, float f, byte b) {
        this.X = b;
        this.Y = j;
        this.Z = f;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        long j = this.Y;
        switch (b) {
            case 0:
                z63 z63Var = (z63) obj;
                z63Var.getClass();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
                float f = this.Z / 2.0f;
                z63Var.s((fIntBitsToFloat + f) - (Float.intBitsToFloat((int) (z63Var.b() >> 32)) / 2.0f));
                z63Var.f((Float.intBitsToFloat((int) (j & 4294967295L)) + f) - (Float.intBitsToFloat((int) (4294967295L & z63Var.b())) / 2.0f));
                return dj9.a;
            default:
                ni0 ni0Var = (ni0) obj;
                ni0Var.getClass();
                sj sjVarA = vj.a();
                sjVarA.l(1);
                sj.b(sjVarA, n62.k(0L, ni0Var.X.b()));
                float f2 = this.Z;
                qc7 qc7VarK = n62.k(j, (Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L));
                RectF rectF = sjVarA.b;
                if (rectF == null) {
                    rectF = new RectF();
                    sjVarA.b = rectF;
                }
                rectF.set(qc7VarK.a, qc7VarK.b, qc7VarK.c, qc7VarK.d);
                Path path = sjVarA.a;
                RectF rectF2 = sjVarA.b;
                rectF2.getClass();
                path.addOval(rectF2, vj.c(u86.X));
                return ni0Var.d(new i60(sjVarA, f2, new bq8(ni0Var.a() * 1.0f, 0.0f, 0, 0, null, 30), dy5.f(j, (Float.floatToRawIntBits(r0) & 4294967295L) | (Float.floatToRawIntBits(f2 / 2.0f) << 32))));
        }
    }
}
