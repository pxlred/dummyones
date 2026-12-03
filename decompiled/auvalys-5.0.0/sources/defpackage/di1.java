package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class di1 extends ei1 {
    public final di7 e;
    public final di7 f;
    public final float[] g;

    public di1(di7 di7Var, di7 di7Var2) {
        float[] fArrZ;
        super(di7Var2, di7Var, di7Var2, null);
        this.e = di7Var;
        this.f = di7Var2;
        float[] fArr = (float[]) n85.Z.Y;
        yx9 yx9Var = di7Var.d;
        float[] fArr2 = di7Var.i;
        yx9 yx9Var2 = di7Var2.d;
        float[] fArr3 = di7Var2.j;
        if (y06.C(yx9Var, yx9Var2)) {
            fArrZ = y06.Z(fArr3, fArr2);
        } else {
            float[] fArrA = yx9Var.a();
            float[] fArrA2 = yx9Var2.a();
            yx9 yx9Var3 = rw.z;
            fArrZ = y06.Z(y06.C(yx9Var2, yx9Var3) ? fArr3 : y06.T(y06.Z(y06.B(fArr, fArrA2, new float[]{0.964212f, 1.0f, 0.825188f}), di7Var2.i)), y06.C(yx9Var, yx9Var3) ? fArr2 : y06.Z(y06.B(fArr, fArrA, new float[]{0.964212f, 1.0f, 0.825188f}), fArr2));
        }
        this.g = fArrZ;
    }

    @Override // defpackage.ei1
    public final long a(long j) {
        float fH = p81.h(j);
        float fG = p81.g(j);
        float fE = p81.e(j);
        float fD = p81.d(j);
        ai7 ai7Var = this.e.p;
        float fC = (float) ai7Var.c(fH);
        float fC2 = (float) ai7Var.c(fG);
        float fC3 = (float) ai7Var.c(fE);
        float[] fArr = this.g;
        float f = (fArr[6] * fC3) + (fArr[3] * fC2) + (fArr[0] * fC);
        float f2 = (fArr[7] * fC3) + (fArr[4] * fC2) + (fArr[1] * fC);
        float f3 = (fArr[8] * fC3) + (fArr[5] * fC2) + (fArr[2] * fC);
        di7 di7Var = this.f;
        ai7 ai7Var2 = di7Var.m;
        return k75.d((float) ai7Var2.c(f), (float) ai7Var2.c(f2), (float) ai7Var2.c(f3), fD, di7Var);
    }
}
