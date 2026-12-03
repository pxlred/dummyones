package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class z50 {
    public final int a;
    public final int b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;

    public z50(float f, int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = f;
        if (i <= 0 || i2 <= 0 || f <= 0.0f) {
            qi0.n("empty picture or circle");
            throw null;
        }
        float fMin = f / Math.min(i, i2);
        this.d = fMin;
        float fMax = Math.max(fMin, Math.min(4.0f * fMin, f / 128.0f));
        this.e = fMax;
        this.f = (float) Math.log(fMin);
        this.g = (float) Math.log(fMax);
    }

    public static float a(float f, float f2, float f3) {
        return f3 == 1.0f ? f : f2 - ((f2 - f) * f3);
    }

    public final float b(float f) {
        float f2 = this.c;
        if (f >= f2) {
            return 0.0f;
        }
        return (f2 - f) / 2.0f;
    }

    public final float c(float f) {
        float f2 = this.c;
        float f3 = f2 - f;
        return f >= f2 ? f3 : f3 / 2.0f;
    }

    public final qp1 d(qp1 qp1Var, float f, float f2, float f3) {
        float f4 = this.a * f;
        float f5 = this.b * f;
        float f6 = qp1Var.b;
        float f7 = f / qp1Var.a;
        return new qp1(f, v62.A(a(f6, f2, f7), c(f4), b(f4)), v62.A(a(qp1Var.c, f3, f7), c(f5), b(f5)));
    }
}
