package defpackage;

import android.os.SystemClock;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ji8 {
    public final float a;
    public final boolean b;
    public final float c;
    public float d;
    public float e;
    public long f;
    public float g;

    public ji8(float f, float f2, boolean z) {
        this.a = f;
        this.b = z;
        this.c = (float) Math.sqrt(f2);
    }

    public static void a(ji8 ji8Var, float f) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (f != ji8Var.g || ji8Var.b(jUptimeMillis)) {
            float fD = ji8Var.d(jUptimeMillis);
            float fD2 = (ji8Var.d(8 + jUptimeMillis) - ji8Var.d(jUptimeMillis)) / 0.008f;
            ji8Var.d = fD;
            ji8Var.e = fD2;
            ji8Var.g = f;
            ji8Var.f = jUptimeMillis;
        }
    }

    public final boolean b(long j) {
        return Math.abs(d(j) - this.g) > 0.001f || j - this.f < 50;
    }

    public final void c(float f) {
        this.d = f;
        this.e = 0.0f;
        this.g = f;
        this.f = SystemClock.uptimeMillis();
    }

    public final float d(long j) {
        float fExp;
        long j2 = j - this.f;
        if (j2 < 0) {
            j2 = 0;
        }
        float f = j2 / 1000.0f;
        float f2 = this.d;
        float f3 = this.g;
        float f4 = f2 - f3;
        float f5 = this.a;
        float f6 = this.c;
        if (f5 < 1.0f) {
            float fSqrt = ((float) Math.sqrt(1.0f - (f5 * f5))) * f6;
            float f7 = (((f5 * f6) * f4) + this.e) / fSqrt;
            float f8 = this.g;
            float fExp2 = (float) Math.exp((-f5) * f6 * f);
            double d = fSqrt * f;
            fExp = (((f7 * ((float) Math.sin(d))) + (f4 * ((float) Math.cos(d)))) * fExp2) + f8;
        } else {
            fExp = (((((f6 * f4) + this.e) * f) + f4) * ((float) Math.exp((-f6) * f))) + f3;
        }
        return !this.b ? v62.A(fExp, Math.min(this.d, this.g), Math.max(this.d, this.g)) : fExp;
    }
}
