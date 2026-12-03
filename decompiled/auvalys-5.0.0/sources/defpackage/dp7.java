package defpackage;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.os.Build;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dp7 implements f80 {
    public final f80 a;
    public final v63 b;
    public float c;
    public float d;
    public h13 e;
    public float f;
    public float g;

    public dp7(f80 f80Var, v63 v63Var) {
        v63Var.getClass();
        this.a = f80Var;
        this.b = v63Var;
        this.c = 0.5f;
        this.d = 1.5f;
        this.e = new vo7((byte) 17);
        this.f = -1.0f;
        this.g = -1.0f;
    }

    @Override // defpackage.f80
    public final boolean a() {
        return this.a.a();
    }

    @Override // defpackage.f80
    public final void b(n92 n92Var, final r02 r02Var, final x64 x64Var, final h13 h13Var) {
        pk pkVar;
        r02Var.getClass();
        final float fA = v62.A(this.c, 0.1f, 1.0f);
        float fFloatValue = ((Number) this.e.b(r02Var)).floatValue() * fA;
        float f = this.f;
        v63 v63Var = this.b;
        if (fFloatValue != f || this.d != this.g) {
            float f2 = this.d;
            if (Build.VERSION.SDK_INT < 31) {
                pkVar = null;
            } else {
                float f3 = 1.0f - f2;
                float f4 = 0.213f * f3;
                float f5 = 0.715f * f3;
                float f6 = f3 * 0.072f;
                RenderEffect renderEffectCreateColorFilterEffect = RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(new ColorMatrix(new float[]{f4 + f2, f5, f6, 0.0f, 0.0f, f4, f5 + f2, f6, 0.0f, 0.0f, f4, f5, f2 + f6, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f})));
                renderEffectCreateColorFilterEffect.getClass();
                if (fFloatValue >= 0.5f) {
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    renderEffectCreateColorFilterEffect = RenderEffect.createBlurEffect(fFloatValue, fFloatValue, renderEffectCreateColorFilterEffect, Shader.TileMode.CLAMP);
                }
                renderEffectCreateColorFilterEffect.getClass();
                pkVar = new pk(renderEffectCreateColorFilterEffect);
            }
            v63Var.g(pkVar);
            this.f = fFloatValue;
            this.g = this.d;
        }
        final float fCeil = (float) Math.ceil(fFloatValue * 2.0f);
        final long jB = n92Var.b();
        float f7 = 2.0f * fCeil;
        int iCeil = (int) (((float) Math.ceil(Float.intBitsToFloat((int) (jB >> 32)) * fA)) + f7);
        if (iCeil < 1) {
            iCeil = 1;
        }
        int iCeil2 = (int) (((float) Math.ceil(Float.intBitsToFloat((int) (jB & 4294967295L)) * fA)) + f7);
        int i = iCeil2 >= 1 ? iCeil2 : 1;
        y64 layoutDirection = n92Var.getLayoutDirection();
        long j = (iCeil << 32) | (i & 4294967295L);
        final f80 f80Var = this.a;
        this.b.e(r02Var, layoutDirection, j, new h13() { // from class: cp7
            @Override // defpackage.h13
            public final Object b(Object obj) {
                float f8 = fA;
                long j2 = jB;
                f80 f80Var2 = f80Var;
                r02 r02Var2 = r02Var;
                x64 x64Var2 = x64Var;
                h13 h13Var2 = h13Var;
                n92 n92Var2 = (n92) obj;
                n92Var2.getClass();
                n85 n85Var = (n85) n92Var2.H0().Y;
                float f9 = fCeil;
                n85Var.J(f9, f9);
                try {
                    eq eqVarH0 = n92Var2.H0();
                    long jF = eqVarH0.F();
                    eqVarH0.z().i();
                    try {
                        ((n85) eqVarH0.Y).I(f8, f8, 0L);
                        long jF2 = n92Var2.H0().F();
                        n92Var2.H0().R(j2);
                        f80Var2.b(n92Var2, r02Var2, x64Var2, h13Var2);
                        n92Var2.H0().R(jF2);
                        float f10 = -f9;
                        ((n85) n92Var2.H0().Y).J(f10, f10);
                        return dj9.a;
                    } finally {
                        eqVarH0.z().q();
                        eqVarH0.R(jF);
                    }
                } catch (Throwable th) {
                    float f11 = -f9;
                    ((n85) n92Var2.H0().Y).J(f11, f11);
                    throw th;
                }
            }
        });
        float f8 = 1.0f / fA;
        eq eqVarH0 = n92Var.H0();
        long jF = eqVarH0.F();
        eqVarH0.z().i();
        try {
            ((n85) eqVarH0.Y).I(f8, f8, 0L);
            float f9 = -fCeil;
            ((n85) n92Var.H0().Y).J(f9, f9);
            try {
                a52.y(n92Var, v63Var);
            } finally {
                float f10 = -f9;
                ((n85) n92Var.H0().Y).J(f10, f10);
            }
        } finally {
            wl1.t(eqVarH0, jF);
        }
    }
}
