package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ut implements bs2 {
    public final float X;
    public final float Y;

    public ut() {
        this.X = Math.max(1.0E-7f, Math.abs(0.1f));
        this.Y = Math.max(1.0E-4f, 1.8f) * (-4.2f);
    }

    public ur2 a(float f) {
        double dB = b(f);
        double d = vr2.a;
        double d2 = d - 1.0d;
        return new ur2(f, (float) (Math.exp((d / d2) * dB) * this.X * this.Y), (long) (Math.exp(dB / d2) * 1000.0d));
    }

    public double b(float f) {
        float[] fArr = hi.a;
        return Math.log((Math.abs(f) * 0.35f) / (this.X * this.Y));
    }

    @Override // defpackage.bs2
    public float d() {
        return this.X;
    }

    @Override // defpackage.bs2
    public float j(float f, float f2, long j) {
        float f3 = this.Y;
        return ((f2 / f3) * ((float) Math.exp((f3 * (j / 1000000)) / 1000.0f))) + (f - (f2 / f3));
    }

    @Override // defpackage.bs2
    public long m(float f) {
        return ((long) ((((float) Math.log(this.X / Math.abs(f))) * 1000.0f) / this.Y)) * 1000000;
    }

    @Override // defpackage.bs2
    public float n(float f, float f2) {
        if (Math.abs(f2) <= this.X) {
            return f;
        }
        double dLog = Math.log(Math.abs(r1 / f2));
        float f3 = this.Y;
        return ((f2 / f3) * ((float) Math.exp((f3 * ((dLog / f3) * 1000.0d)) / 1000.0d))) + (f - (f2 / f3));
    }

    @Override // defpackage.bs2
    public float p(long j, float f) {
        return f * ((float) Math.exp(((j / 1000000) / 1000.0f) * this.Y));
    }

    public ut(float f, r02 r02Var) {
        this.X = f;
        float fA = r02Var.a();
        float f2 = vr2.a;
        this.Y = fA * 386.0878f * 160.0f * 0.84f;
    }

    public ut(float f, float f2, float f3, float f4) {
        this.X = f3;
        this.Y = f4;
    }
}
