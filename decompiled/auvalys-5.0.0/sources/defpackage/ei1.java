package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class ei1 {
    public final h91 a;
    public final h91 b;
    public final h91 c;
    public final float[] d;

    /* JADX WARN: Illegal instructions before constructor call */
    public ei1(h91 h91Var, h91 h91Var2, int i) {
        h91 h91VarX = rr5.I(h91Var.b, 12884901888L) ? y06.x(h91Var) : h91Var;
        h91 h91VarX2 = rr5.I(h91Var2.b, 12884901888L) ? y06.x(h91Var2) : h91Var2;
        float[] fArrA = rw.C;
        float[] fArr = null;
        if (i == 3) {
            boolean zI = rr5.I(h91Var.b, 12884901888L);
            boolean zI2 = rr5.I(h91Var2.b, 12884901888L);
            if ((!zI || !zI2) && (zI || zI2)) {
                yx9 yx9Var = ((di7) (zI ? h91Var : h91Var2)).d;
                float[] fArrA2 = zI ? yx9Var.a() : fArrA;
                fArrA = zI2 ? yx9Var.a() : fArrA;
                fArr = new float[]{fArrA2[0] / fArrA[0], fArrA2[1] / fArrA[1], fArrA2[2] / fArrA[2]};
            }
        }
        this(h91Var2, h91VarX, h91VarX2, fArr);
    }

    public long a(long j) {
        float fH = p81.h(j);
        float fG = p81.g(j);
        float fE = p81.e(j);
        float fD = p81.d(j);
        h91 h91Var = this.b;
        long jD = h91Var.d(fH, fG, fE);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jD >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jD & 4294967295L));
        float fE2 = h91Var.e(fH, fG, fE);
        float[] fArr = this.d;
        if (fArr != null) {
            fIntBitsToFloat *= fArr[0];
            fIntBitsToFloat2 *= fArr[1];
            fE2 *= fArr[2];
        }
        float f = fIntBitsToFloat;
        float f2 = fIntBitsToFloat2;
        return this.c.f(f, f2, fE2, fD, this.a);
    }

    public ei1(h91 h91Var, h91 h91Var2, h91 h91Var3, float[] fArr) {
        this.a = h91Var;
        this.b = h91Var2;
        this.c = h91Var3;
        this.d = fArr;
    }
}
