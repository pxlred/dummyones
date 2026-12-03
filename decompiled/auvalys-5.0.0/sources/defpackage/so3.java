package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class so3 extends fa0 {
    public f13 G0;
    public f13 H0;
    public f13 I0;
    public f13 J0;
    public float K0;
    public final float[] L0;
    public final li0 M0;

    public so3(float f, float f2, float f3, float f4, long j, long j2, f13 f13Var, f13 f13Var2, f13 f13Var3, f13 f13Var4, bq8 bq8Var, bq8 bq8Var2) {
        super(j, j2, bq8Var, bq8Var2, f2, f3, f4);
        this.G0 = f13Var;
        this.H0 = f13Var2;
        this.I0 = f13Var3;
        this.J0 = f13Var4;
        f = f < 0.0f ? 0.0f : f;
        this.K0 = f > 1.0f ? 1.0f : f;
        this.L0 = new float[]{0.0f, 0.0f, 0.0f, 0.0f};
        li0 li0Var = new li0(new ni0(), new ro3(this, (byte) 0));
        r1(li0Var);
        this.M0 = li0Var;
    }

    @Override // defpackage.fa0
    public final void u1() {
        y12.i0(this.M0);
    }

    @Override // defpackage.fa0
    public final void v1() {
        this.M0.r1();
    }
}
