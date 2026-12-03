package defpackage;

import android.graphics.RectF;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uw3 {
    public final ew3 a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final RectF h;
    public final float i;
    public final float j;
    public final float k;
    public final float l;
    public final float m;
    public final float n;
    public final float o;
    public final float p;
    public final RectF q;
    public final float r;
    public final RectF s;
    public final RectF t;

    public uw3(ew3 ew3Var, float f, int i, int i2, int i3, boolean z, Float f2, Float f3) {
        float f4;
        float f5;
        float fA;
        float fA2;
        float fA3;
        ew3Var.getClass();
        float f6 = ew3Var.S;
        float f7 = ew3Var.R;
        float f8 = ew3Var.c;
        ru0 ru0Var = ew3Var.z;
        this.a = ew3Var;
        this.b = f;
        float fA4 = v62.A(ew3Var.r, 80.0f, 320.0f);
        ld6 ld6Var = ew3Var.u;
        float fA5 = a(Math.max(fA4, (ld6Var == ld6.i0 || ld6Var == ld6.j0) ? 240.0f : 0.0f));
        float f9 = i;
        float f10 = 16.0f * f;
        float f11 = f9 - f10;
        float fMin = Math.min(fA5, f11);
        this.c = fMin;
        float fA6 = a(v62.A(ew3Var.s, 24.0f, 64.0f));
        this.d = fA6;
        float fA7 = a(8.0f);
        float f12 = fA6 / 2.0f;
        this.e = (v62.A(f8 / 100.0f, 0.0f, 1.0f) * (f12 - fA7)) + fA7;
        float f13 = 2.0f * f;
        this.f = f13;
        float fMin2 = ew3Var.b() ? Math.min(a(16.0f), f12) : 0.0f;
        this.g = fMin2;
        float f14 = f9 - fMin;
        if (f2 != null) {
            fA = f2.floatValue() - (fMin / 2.0f);
            f4 = fMin2;
            f5 = f6;
        } else {
            f4 = fMin2;
            f5 = f6;
            fA = (ew3Var.P * f) + ((v62.A((!z || Float.isNaN(f7)) ? ew3Var.O : f7, -1.0f, 1.0f) + 1.0f) * (f14 / 2.0f));
        }
        float fA8 = v62.A(fA, 0.0f, Math.max(0.0f, f14));
        if (ew3Var.b()) {
            fA2 = 0.0f;
        } else if (f3 != null) {
            fA2 = f3.floatValue();
        } else {
            fA2 = v62.A((((!z || Float.isNaN(f5)) ? ew3Var.Q : f5) * f) + i3, 0.0f, i2 - fA6);
        }
        RectF rectF = new RectF(fA8, fA2, fMin + fA8, fA6 + fA2);
        this.h = rectF;
        float fA9 = ew3Var.b() ? a(14.0f) : 0.0f;
        float fMin3 = Math.min(a(v62.A(ew3Var.A, 240.0f, 420.0f)), f11);
        this.i = fMin3;
        float f15 = ew3Var.D;
        ru0 ru0Var2 = ru0.X;
        float fA10 = a((ru0Var == ru0Var2 ? f15 * 52.0f : f15 * 48.0f) / 100.0f);
        this.j = fA10;
        this.k = ru0Var == ru0Var2 ? a(20.0f) : a(12.0f);
        float fA11 = (ru0Var == ru0Var2 ? a(16.0f) : a(12.0f)) + fA9;
        this.l = fA11;
        float fA12 = (ru0Var == ru0Var2 && ew3Var.G) ? a(28.0f) : 0.0f;
        this.m = fA12;
        float fA13 = (ru0Var == ru0Var2 && ew3Var.I) ? a(48.0f) : 0.0f;
        this.n = fA13;
        float f16 = fA2;
        if (ru0Var == ru0.Y) {
            fA3 = Math.max(a(72.0f), a(24.0f) + fA10) + fA9;
        } else {
            fA3 = ((fA12 == 0.0f && fA13 == 0.0f) ? a(4.0f) : 0.0f) + a(12.0f) + fA11 + fA10 + fA12 + fA13;
        }
        this.o = fA3;
        float fA14 = a(12.0f);
        this.p = Math.min((v62.A((ew3Var.B ? f8 : ew3Var.C) / 100.0f, 0.0f, 1.0f) * (a(40.0f) - fA14)) + fA14, fA3 / 2.0f);
        float f17 = 8.0f * f;
        float fA15 = v62.A(rectF.centerX() - (fMin3 / 2.0f), f17, Math.max(f17, (f9 - f17) - fMin3));
        float f18 = i2 - f17;
        float fMax = f16 + fA3 > f18 ? Math.max(0.0f, f18 - fA3) : f16;
        RectF rectF2 = new RectF(fA15, fMax, fMin3 + fA15, fA3 + fMax);
        this.q = rectF2;
        this.r = fA12 + fA13;
        this.s = new RectF(Math.min(rectF2.left, rectF.left) - f10, Math.min(rectF2.top, rectF.top) - f10, Math.max(rectF2.right, rectF.right) + f10, Math.max(rectF2.bottom, rectF.bottom) + f10);
        this.t = new RectF((rectF.left - f13) - f4, rectF.top - f13, rectF.right + f13 + f4, rectF.bottom + f13);
    }

    public final float a(float f) {
        return f * this.b * this.a.T;
    }
}
