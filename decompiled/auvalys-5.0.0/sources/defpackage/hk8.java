package defpackage;

import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Size;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class hk8 {
    public static hl3 a;
    public static hl3 b;
    public static hl3 c;

    public static final String a(h34 h34Var) {
        String strI;
        if (h34Var == null || tt3.o0(zr8.i(zr8.f(h34Var, "kind")), "asr") || (strI = zr8.i(zr8.f(h34Var, "baseUrl"))) == null || !zp8.N(strI, "https://", false)) {
            return null;
        }
        return strI;
    }

    public static final int b(float f) {
        return Math.round((float) Math.ceil(f));
    }

    public static final void c(long j) {
        if ((j & 1095216660480L) == 0) {
            iq3.a("Cannot perform operation for Unspecified type.");
        }
    }

    public static final void d(long j, long j2) {
        if ((j & 1095216660480L) == 0 || (1095216660480L & j2) == 0) {
            iq3.a("Cannot perform operation for Unspecified type.");
        }
        if (f89.a(e89.b(j), e89.b(j2))) {
            return;
        }
        iq3.a("Cannot perform operation for " + f89.b(e89.b(j)) + " and " + f89.b(e89.b(j2)));
    }

    public static StaticLayout e(CharSequence charSequence, TextPaint textPaint, int i, int i2, TextDirectionHeuristic textDirectionHeuristic, Layout.Alignment alignment, int i3, TextUtils.TruncateAt truncateAt, int i4, int i5, boolean z, int i6, int i7, int i8, int i9) {
        if (i2 < 0) {
            hq3.a("invalid start value");
        }
        int length = charSequence.length();
        if (i2 < 0 || i2 > length) {
            hq3.a("invalid end value");
        }
        if (i3 < 0) {
            hq3.a("invalid maxLines value");
        }
        if (i < 0) {
            hq3.a("invalid width value");
        }
        if (i4 < 0) {
            hq3.a("invalid ellipsizedWidth value");
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequence, 0, i2, textPaint, i);
        builderObtain.setTextDirection(textDirectionHeuristic);
        builderObtain.setAlignment(alignment);
        builderObtain.setMaxLines(i3);
        builderObtain.setEllipsize(truncateAt);
        builderObtain.setEllipsizedWidth(i4);
        builderObtain.setLineSpacing(0.0f, 1.0f);
        builderObtain.setIncludePad(z);
        builderObtain.setBreakStrategy(i6);
        builderObtain.setHyphenationFrequency(i9);
        builderObtain.setIndents(null, null);
        builderObtain.setJustificationMode(i5);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            builderObtain.setUseLineSpacingFromFallbacks(true);
        }
        if (i10 >= 33) {
            l4.o(builderObtain, i7, i8);
        }
        if (i10 >= 35) {
            builderObtain.setUseBoundsForWidth(false);
        }
        return builderObtain.build();
    }

    public static RectF f(sd9 sd9Var, Size size) {
        float f = sd9Var.c;
        if (Float.isNaN(f)) {
            f = 0.0f;
        }
        float f2 = sd9Var.d;
        float f3 = Float.isNaN(f2) ? 0.0f : f2;
        float width = sd9Var.e;
        if (Float.isNaN(width)) {
            width = size.getWidth();
        }
        float height = sd9Var.f;
        if (Float.isNaN(height)) {
            height = size.getHeight();
        }
        return new RectF(f, f3, width, height);
    }

    public static final long g(double d) {
        return m(4294967296L, (float) d);
    }

    public static final long h(int i) {
        return m(4294967296L, i);
    }

    public static final hl3 i() {
        hl3 hl3Var = a;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Swipe", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarE = um2.e(21.15f, 2.85f, -1.02f, 1.02f);
        w86VarE.d(18.69f, 2.17f, 15.6f, 1.0f, 12.0f, 1.0f);
        w86VarE.k(5.31f, 2.17f, 3.87f, 3.87f);
        w86VarE.h(2.85f, 2.85f);
        w86VarE.d(2.54f, 2.54f, 2.0f, 2.76f, 2.0f, 3.21f);
        w86VarE.m(6.5f);
        w86VarE.d(2.0f, 6.78f, 2.22f, 7.0f, 2.5f, 7.0f);
        w86VarE.g(3.29f);
        w86VarE.e(0.45f, 0.0f, 0.67f, -0.54f, 0.35f, -0.85f);
        w86VarE.h(4.93f, 4.93f);
        w86VarE.e(1.0f, -1.29f, 3.7f, -2.43f, 7.07f, -2.43f);
        w86VarE.l(6.07f, 1.14f, 7.07f, 2.43f);
        w86VarE.i(-1.22f, 1.22f);
        w86VarE.d(17.54f, 6.46f, 17.76f, 7.0f, 18.21f, 7.0f);
        w86VarE.g(3.29f);
        w86VarE.d(21.78f, 7.0f, 22.0f, 6.78f, 22.0f, 6.5f);
        w86VarE.m(3.21f);
        w86VarE.d(22.0f, 2.76f, 21.46f, 2.54f, 21.15f, 2.85f);
        w86VarE.c();
        gl3.c(gl3Var, w86VarE.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        nb8 nb8Var2 = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(14.5f, 12.71f);
        w86VarD.e(-0.28f, -0.14f, -0.58f, -0.21f, -0.89f, -0.21f);
        w86VarD.f(13.0f);
        w86VarD.n(-6.0f);
        w86VarD.d(13.0f, 5.67f, 12.33f, 5.0f, 11.5f, 5.0f);
        w86VarD.k(10.0f, 5.67f, 10.0f, 6.5f);
        w86VarD.n(10.74f);
        w86VarD.i(-3.44f, -0.72f);
        w86VarD.e(-0.37f, -0.08f, -0.76f, 0.04f, -1.03f, 0.31f);
        w86VarD.i(0.0f, 0.0f);
        w86VarD.e(-0.43f, 0.44f, -0.43f, 1.14f, 0.01f, 1.58f);
        w86VarD.i(4.01f, 4.01f);
        w86VarD.d(9.92f, 22.79f, 10.43f, 23.0f, 10.96f, 23.0f);
        w86VarD.g(6.41f);
        w86VarD.e(1.0f, 0.0f, 1.84f, -0.73f, 1.98f, -1.72f);
        w86VarD.i(0.63f, -4.46f);
        w86VarD.e(0.12f, -0.85f, -0.32f, -1.69f, -1.09f, -2.07f);
        w86VarD.h(14.5f, 12.71f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var2, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        a = hl3VarD;
        return hl3VarD;
    }

    public static final hl3 j() {
        hl3 hl3Var = b;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.VerifiedUser", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarE = um2.e(11.19f, 1.36f, -7.0f, 3.11f);
        w86VarE.d(3.47f, 4.79f, 3.0f, 5.51f, 3.0f, 6.3f);
        w86VarE.h(3.0f, 11.0f);
        w86VarE.e(0.0f, 5.55f, 3.84f, 10.74f, 9.0f, 12.0f);
        w86VarE.e(5.16f, -1.26f, 9.0f, -6.45f, 9.0f, -12.0f);
        w86VarE.h(21.0f, 6.3f);
        w86VarE.e(0.0f, -0.79f, -0.47f, -1.51f, -1.19f, -1.83f);
        w86VarE.i(-7.0f, -3.11f);
        w86VarE.e(-0.51f, -0.23f, -1.11f, -0.23f, -1.62f, 0.0f);
        u06.y(w86VarE, 9.29f, 16.29f, 6.7f, 13.7f);
        w86VarE.e(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
        w86VarE.e(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        w86VarE.h(10.0f, 14.17f);
        w86VarE.i(5.88f, -5.88f);
        w86VarE.e(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        w86VarE.e(0.39f, 0.39f, 0.39f, 1.02f, 0.0f, 1.41f);
        w86VarE.i(-6.59f, 6.59f);
        w86VarE.e(-0.38f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
        w86VarE.c();
        gl3.c(gl3Var, w86VarE.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        b = hl3VarD;
        return hl3VarD;
    }

    public static final hl3 k() {
        hl3 hl3Var = c;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Warning", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86Var = new w86();
        w86Var.j(4.47f, 21.0f);
        w86Var.g(15.06f);
        w86Var.e(1.54f, 0.0f, 2.5f, -1.67f, 1.73f, -3.0f);
        w86Var.h(13.73f, 4.99f);
        w86Var.e(-0.77f, -1.33f, -2.69f, -1.33f, -3.46f, 0.0f);
        w86Var.h(2.74f, 18.0f);
        w86Var.e(-0.77f, 1.33f, 0.19f, 3.0f, 1.73f, 3.0f);
        w86Var.c();
        w86Var.j(12.0f, 14.0f);
        w86Var.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        w86Var.n(-2.0f);
        w86Var.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        w86Var.l(1.0f, 0.45f, 1.0f, 1.0f);
        w86Var.n(2.0f);
        w86Var.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        w86Var.c();
        w86Var.j(13.0f, 18.0f);
        w86Var.g(-2.0f);
        w86Var.n(-2.0f);
        w86Var.g(2.0f);
        w86Var.n(2.0f);
        w86Var.c();
        gl3.c(gl3Var, w86Var.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        c = hl3VarD;
        return hl3VarD;
    }

    public static boolean l(int i) {
        if (i == 0) {
            return false;
        }
        if (i == 90) {
            return true;
        }
        if (i == 180) {
            return false;
        }
        if (i == 270) {
            return true;
        }
        qi0.n(u06.k(i, "Invalid rotation degrees: "));
        return false;
    }

    public static final long m(long j, float f) {
        return j | (Float.floatToRawIntBits(f) & 4294967295L);
    }

    public static final double n(long j) {
        return ((j >>> 11) * 2048.0d) + (j & 2047);
    }
}
