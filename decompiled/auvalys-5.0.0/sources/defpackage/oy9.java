package defpackage;

import android.graphics.Paint;
import android.graphics.Typeface;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class oy9 {
    public static final Paint a;

    static {
        Paint paint = new Paint(1);
        paint.setTypeface(Typeface.create(Typeface.SANS_SERIF, 1));
        a = paint;
    }

    public static f90 a(ky9 ky9Var, String str, String str2, String str3, float f, float f2, float f3, float f4, float f5) {
        float fMeasureText;
        float fMeasureText2;
        float fMeasureText3;
        if (!ky9Var.p || str == null || f <= 0.0f) {
            return f90.X;
        }
        Paint paint = a;
        synchronized (paint) {
            paint.setTextSize(12.0f * f4);
            fMeasureText = paint.measureText(str) + 21.0f;
        }
        float f6 = 3.2f * f2 * f4;
        synchronized (paint) {
            paint.setTextSize(f2 * f4);
            fMeasureText2 = paint.measureText(str2);
        }
        if (fMeasureText2 + fMeasureText <= f) {
            return f90.Y;
        }
        if (f - fMeasureText >= f6) {
            return f90.Y;
        }
        synchronized (paint) {
            paint.setTextSize(f3 * f4);
            fMeasureText3 = paint.measureText(str3);
        }
        return fMeasureText3 + fMeasureText <= f ? f90.Z : f5 >= f4 * 17.0f ? f90.h0 : f90.X;
    }

    public static hg9 b(float f, boolean z, boolean z2, float f2, Float f3) {
        float fFloatValue;
        float fFloatValue2 = f3 != null ? f3.floatValue() : 32.0f;
        if (z && f / c(z, z2) < fFloatValue2) {
            z = false;
        }
        if (z2) {
            if (f / c(z, z2) < (f3 != null ? f3.floatValue() : 28.0f)) {
                z2 = false;
            }
        }
        if (f3 != null) {
            fFloatValue = f3.floatValue();
        } else {
            float fC = f / c(z, z2);
            if (fC <= f2) {
                f2 = fC;
            }
            fFloatValue = f2;
        }
        return new hg9(Boolean.valueOf(z), Boolean.valueOf(z2), Float.valueOf(fFloatValue >= 28.0f ? fFloatValue : 28.0f));
    }

    public static int c(boolean z, boolean z2) {
        return (z ? 1 : 0) + 1 + (z2 ? 2 : 0);
    }

    public static float d(float f, float f2) {
        return f * f2 * 1.22f;
    }

    public static float e(ky9 ky9Var, float f, float f2) {
        if (ky9Var.m) {
            return Math.max(6.0f, d(f * 10.5f, f2));
        }
        return 6.0f;
    }

    public static final float f(float f, vc7 vc7Var, ky9 ky9Var, float f2, float f3, boolean z, xc7 xc7Var) {
        return (f - (vc7Var.X ? e(ky9Var, f2, f3) + 6.0f : 0.0f)) - (z ? 0.0f : xc7Var.X + 6.0f);
    }
}
