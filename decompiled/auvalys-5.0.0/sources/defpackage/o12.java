package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class o12 extends fa0 {
    public f13 G0;
    public h13 H0;
    public float I0;
    public final float[] J0;
    public final li0 K0;

    public o12(float f, float f2, float f3, float f4, long j, long j2, f13 f13Var, h13 h13Var, bq8 bq8Var, bq8 bq8Var2) {
        super(j, j2, bq8Var, bq8Var2, f2, f3, f4);
        this.G0 = f13Var;
        this.H0 = h13Var;
        this.I0 = f;
        this.J0 = new float[]{0.0f, 0.0f};
        li0 li0Var = new li0(new ni0(), new n12(this, (byte) 0));
        r1(li0Var);
        this.K0 = li0Var;
    }

    @Override // defpackage.fa0
    public final void u1() {
        y12.i0(this.K0);
    }

    @Override // defpackage.fa0
    public final void v1() {
        this.K0.r1();
    }

    public final float[] y1() {
        float[] fArr = this.J0;
        fArr[0] = 0.0f;
        float fFloatValue = ((Number) this.G0.a()).floatValue();
        float f = fFloatValue >= 0.0f ? fFloatValue : 0.0f;
        if (f > 1.0f) {
            f = 1.0f;
        }
        fArr[1] = f;
        return fArr;
    }
}
