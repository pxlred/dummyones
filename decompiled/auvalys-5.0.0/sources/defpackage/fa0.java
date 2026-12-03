package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class fa0 extends c02 {
    public float A0;
    public yi8 C0;
    public um D0;
    public yi8 E0;
    public long u0;
    public long v0;
    public bq8 w0;
    public bq8 x0;
    public float y0;
    public float z0;
    public final a86 B0 = new a86(0.0f);
    public final fj4 F0 = new fj4();

    public fa0(long j, long j2, bq8 bq8Var, bq8 bq8Var2, float f, float f2, float f3) {
        this.u0 = j;
        this.v0 = j2;
        this.w0 = bq8Var;
        this.x0 = bq8Var2;
        this.y0 = f;
        this.z0 = f2;
        this.A0 = f3;
    }

    @Override // defpackage.kl5
    public final void j1() {
        x1();
    }

    @Override // defpackage.kl5
    public final void k1() {
        this.D0 = null;
    }

    public abstract void u1();

    public abstract void v1();

    public final void w1(float f) {
        um umVarA = this.D0;
        if (umVarA == null) {
            umVarA = rr5.a(f);
            this.D0 = umVarA;
        }
        if (!this.r0 || ((Number) umVarA.f.getValue()).floatValue() == f) {
            return;
        }
        yi8 yi8Var = this.E0;
        if (yi8Var == null || yi8Var.V()) {
            this.E0 = rr5.Y(f1(), null, null, new da0(umVarA, f, null, (byte) 0), 3);
        }
    }

    public final void x1() {
        yi8 yi8Var = this.C0;
        ek1 ek1Var = null;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        this.C0 = null;
        if (this.r0) {
            if (d72.a(this.A0, 0.0f) <= 0 || d72.a(this.z0, 0.0f) <= 0) {
                this.B0.i(0.0f);
                return;
            }
            int iRound = Math.round((this.z0 / this.A0) * 1000.0f);
            if (iRound < 50) {
                iRound = 50;
            }
            this.C0 = rr5.Y(f1(), null, null, new ea0((byte) 0, iRound, ek1Var, this), 3);
        }
    }
}
