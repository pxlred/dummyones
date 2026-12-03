package defpackage;

import ai.onnxruntime.R;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import android.util.Size;
import android.view.Display;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowManager;
import android.window.BackEvent;
import androidx.camera.camera2.compat.quirk.ExcludePhysicalCameraIdQuirk;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.math.RoundingMode;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class y32 {
    public static hl3 a;
    public static hl3 b;

    public static or1 A(lp0 lp0Var) {
        lp0Var.getClass();
        int i = Build.VERSION.SDK_INT;
        or1 or1Var = null;
        if (i >= 33) {
            CameraCharacteristics.Key key = CameraCharacteristics.REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES;
            key.getClass();
            DynamicRangeProfiles dynamicRangeProfilesE = h4.e(((uk0) lp0Var).h(key));
            if (dynamicRangeProfilesE != null) {
                if (i < 33) {
                    w57.d(u06.l("DynamicRangeProfiles can only be converted to DynamicRangesCompat on API 33 or higher. is not supported on API ", i, " (requires API 33)"));
                    return null;
                }
                or1Var = new or1((Object) new wb2(dynamicRangeProfilesE), (byte) 12);
            }
        }
        return or1Var == null ? xb2.a : or1Var;
    }

    public static long B(long j, long j2) {
        q("a", j);
        q("b", j2);
        if (j == 0) {
            return j2;
        }
        if (j2 == 0) {
            return j;
        }
        int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j);
        long jNumberOfTrailingZeros = j >> iNumberOfTrailingZeros;
        int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(j2);
        long j3 = j2 >> iNumberOfTrailingZeros2;
        while (jNumberOfTrailingZeros != j3) {
            long j4 = jNumberOfTrailingZeros - j3;
            long j5 = (j4 >> 63) & j4;
            long j6 = (j4 - j5) - j5;
            j3 += j5;
            jNumberOfTrailingZeros = j6 >> Long.numberOfTrailingZeros(j6);
        }
        return jNumberOfTrailingZeros << Math.min(iNumberOfTrailingZeros, iNumberOfTrailingZeros2);
    }

    public static final long C(long j) {
        return (((j << 32) >> 33) & 4294967295L) | ((j >> 33) << 32);
    }

    public static final Rect D(TextPaint textPaint, CharSequence charSequence, int i, int i2) {
        int i3 = i;
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            if (spanned.nextSpanTransition(i3 - 1, i2, MetricAffectingSpan.class) != i2) {
                Rect rect = new Rect();
                Rect rect2 = new Rect();
                TextPaint textPaint2 = new TextPaint();
                while (i3 < i2) {
                    int iNextSpanTransition = spanned.nextSpanTransition(i3, i2, MetricAffectingSpan.class);
                    MetricAffectingSpan[] metricAffectingSpanArr = (MetricAffectingSpan[]) spanned.getSpans(i3, iNextSpanTransition, MetricAffectingSpan.class);
                    textPaint2.set(textPaint);
                    for (MetricAffectingSpan metricAffectingSpan : metricAffectingSpanArr) {
                        if (spanned.getSpanStart(metricAffectingSpan) != spanned.getSpanEnd(metricAffectingSpan)) {
                            metricAffectingSpan.updateMeasureState(textPaint2);
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 29) {
                        textPaint2.getTextBounds(charSequence, i3, iNextSpanTransition, rect2);
                    } else {
                        textPaint2.getTextBounds(charSequence.toString(), i3, iNextSpanTransition, rect2);
                    }
                    rect.right = rect2.width() + rect.right;
                    rect.top = Math.min(rect.top, rect2.top);
                    rect.bottom = Math.max(rect.bottom, rect2.bottom);
                    i3 = iNextSpanTransition;
                }
                return rect;
            }
        }
        Rect rect3 = new Rect();
        if (Build.VERSION.SDK_INT >= 29) {
            textPaint.getTextBounds(charSequence, i3, i2, rect3);
            return rect3;
        }
        textPaint.getTextBounds(charSequence.toString(), i3, i2, rect3);
        return rect3;
    }

    public static final Size E(Context context, Display display) {
        display.getClass();
        if (Build.VERSION.SDK_INT < 31) {
            Point point = new Point();
            display.getRealSize(point);
            return new Size(point.x, point.y);
        }
        Context contextCreateWindowContext = context.createDisplayContext(display).createWindowContext(2038, null);
        contextCreateWindowContext.getClass();
        WindowManager windowManager = (WindowManager) contextCreateWindowContext.getSystemService(WindowManager.class);
        if (windowManager == null) {
            qi0.p("WindowManager is not available.");
            return null;
        }
        Rect bounds = windowManager.getMaximumWindowMetrics().getBounds();
        bounds.getClass();
        return new Size(bounds.width(), bounds.height());
    }

    public static long F(s57 s57Var, long j) {
        long j2 = 0;
        double dMin = 0.0d;
        while (j2 < j) {
            long jY = s57Var.y(j2);
            if (jY == -9223372036854775807L) {
                jY = Long.MAX_VALUE;
            }
            w02.L(jY > j2);
            dMin += (Math.min(jY, j) - j2) / s57Var.z(j2);
            j2 = jY;
        }
        return (long) Math.floor(dMin);
    }

    public static final View G(kl5 kl5Var) {
        du9 du9Var = eh9.A0(kl5Var.X).s0;
        View interopView = du9Var != null ? du9Var.getInteropView() : null;
        if (interopView != null) {
            return interopView;
        }
        qi0.p("Could not fetch interop view");
        return null;
    }

    public static final hl3 H() {
        hl3 hl3Var = a;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Gradient", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86Var = new w86();
        w86Var.j(11.0f, 9.0f);
        w86Var.g(2.0f);
        w86Var.n(2.0f);
        w86Var.g(-2.0f);
        w86Var.h(11.0f, 9.0f);
        w86Var.c();
        w86Var.j(9.0f, 11.0f);
        w86Var.g(2.0f);
        w86Var.n(2.0f);
        w86Var.h(9.0f, 13.0f);
        w86Var.n(-2.0f);
        w86Var.c();
        w86Var.j(13.0f, 11.0f);
        w86Var.g(2.0f);
        w86Var.n(2.0f);
        w86Var.g(-2.0f);
        w86Var.n(-2.0f);
        w86Var.c();
        w86Var.j(15.0f, 9.0f);
        w86Var.g(2.0f);
        w86Var.n(2.0f);
        w86Var.g(-2.0f);
        w86Var.h(15.0f, 9.0f);
        w86Var.c();
        w86Var.j(7.0f, 9.0f);
        w86Var.g(2.0f);
        w86Var.n(2.0f);
        w86Var.h(7.0f, 11.0f);
        w86Var.h(7.0f, 9.0f);
        w86Var.c();
        w86Var.j(19.0f, 3.0f);
        w86Var.h(5.0f, 3.0f);
        w86Var.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        w86Var.n(14.0f);
        w86Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        w86Var.g(14.0f);
        w86Var.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        w86Var.h(21.0f, 5.0f);
        w86Var.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        u06.y(w86Var, 9.0f, 18.0f, 7.0f, 18.0f);
        w86Var.n(-2.0f);
        w86Var.g(2.0f);
        w86Var.n(2.0f);
        w86Var.c();
        w86Var.j(13.0f, 18.0f);
        w86Var.g(-2.0f);
        w86Var.n(-2.0f);
        w86Var.g(2.0f);
        w86Var.n(2.0f);
        w86Var.c();
        w86Var.j(17.0f, 18.0f);
        w86Var.g(-2.0f);
        w86Var.n(-2.0f);
        w86Var.g(2.0f);
        w86Var.n(2.0f);
        w86Var.c();
        w86Var.j(19.0f, 11.0f);
        w86Var.g(-2.0f);
        w86Var.n(2.0f);
        w86Var.g(2.0f);
        w86Var.n(2.0f);
        w86Var.g(-2.0f);
        w86Var.n(-2.0f);
        w86Var.g(-2.0f);
        w86Var.n(2.0f);
        w86Var.g(-2.0f);
        w86Var.n(-2.0f);
        w86Var.g(-2.0f);
        w86Var.n(2.0f);
        w86Var.h(9.0f, 15.0f);
        w86Var.n(-2.0f);
        w86Var.h(7.0f, 13.0f);
        w86Var.n(2.0f);
        w86Var.h(5.0f, 15.0f);
        w86Var.n(-2.0f);
        w86Var.g(2.0f);
        w86Var.n(-2.0f);
        w86Var.h(5.0f, 11.0f);
        w86Var.h(5.0f, 6.0f);
        w86Var.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        w86Var.g(12.0f);
        w86Var.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        w86Var.n(5.0f);
        w86Var.c();
        gl3.c(gl3Var, w86Var.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        a = hl3VarD;
        return hl3VarD;
    }

    public static long I(int i, long j, s57 s57Var) {
        w02.A(j >= 0);
        w02.A(i > 0);
        long jY = s57Var.y(ao9.Q(i, j));
        if (jY == -9223372036854775807L) {
            return -1L;
        }
        return ao9.n(i, jY);
    }

    public static final hl3 J() {
        hl3 hl3Var = b;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("AutoMirrored.Rounded.QueueMusic", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarG = u06.g(14.0f, 6.0f, 4.0f, 6.0f);
        w86VarG.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86VarG.l(0.45f, 1.0f, 1.0f, 1.0f);
        w86VarG.g(10.0f);
        w86VarG.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86VarG.l(-0.45f, -1.0f, -1.0f, -1.0f);
        u06.y(w86VarG, 14.0f, 10.0f, 4.0f, 10.0f);
        w86VarG.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86VarG.l(0.45f, 1.0f, 1.0f, 1.0f);
        w86VarG.g(10.0f);
        w86VarG.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86VarG.l(-0.45f, -1.0f, -1.0f, -1.0f);
        um2.x(w86VarG, 4.0f, 16.0f, 6.0f);
        w86VarG.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86VarG.l(-0.45f, -1.0f, -1.0f, -1.0f);
        w86VarG.h(4.0f, 14.0f);
        w86VarG.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86VarG.l(0.45f, 1.0f, 1.0f, 1.0f);
        w86VarG.c();
        w86VarG.j(19.0f, 6.0f);
        w86VarG.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        w86VarG.n(6.18f);
        w86VarG.e(-0.31f, -0.11f, -0.65f, -0.18f, -1.0f, -0.18f);
        w86VarG.e(-1.84f, 0.0f, -3.28f, 1.64f, -2.95f, 3.54f);
        w86VarG.e(0.21f, 1.21f, 1.2f, 2.2f, 2.41f, 2.41f);
        w86VarG.e(1.9f, 0.33f, 3.54f, -1.11f, 3.54f, -2.95f);
        w86VarG.h(19.0f, 8.0f);
        w86VarG.g(2.0f);
        w86VarG.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86VarG.l(-0.45f, -1.0f, -1.0f, -1.0f);
        w86VarG.g(-2.0f);
        w86VarG.c();
        gl3.c(gl3Var, w86VarG.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        b = hl3VarD;
        return hl3VarD;
    }

    public static int K(Uri uri) {
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            return -1;
        }
        if (lastPathSegment.endsWith(".ac3") || lastPathSegment.endsWith(".ec3")) {
            return 0;
        }
        if (lastPathSegment.endsWith(".ac4")) {
            return 1;
        }
        if (lastPathSegment.endsWith(".adts") || lastPathSegment.endsWith(".aac")) {
            return 2;
        }
        if (lastPathSegment.endsWith(".amr")) {
            return 3;
        }
        if (lastPathSegment.endsWith(".flac")) {
            return 4;
        }
        if (lastPathSegment.endsWith(".flv")) {
            return 5;
        }
        if (lastPathSegment.endsWith(".mid") || lastPathSegment.endsWith(".midi") || lastPathSegment.endsWith(".smf")) {
            return 15;
        }
        if (lastPathSegment.startsWith(".mk", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".webm")) {
            return 6;
        }
        if (lastPathSegment.endsWith(".mp3")) {
            return 7;
        }
        if (lastPathSegment.endsWith(".mp4") || lastPathSegment.startsWith(".m4", lastPathSegment.length() - 4) || lastPathSegment.startsWith(".mp4", lastPathSegment.length() - 5) || lastPathSegment.startsWith(".cmf", lastPathSegment.length() - 5)) {
            return 8;
        }
        if (lastPathSegment.startsWith(".og", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".opus")) {
            return 9;
        }
        if (lastPathSegment.endsWith(".ps") || lastPathSegment.endsWith(".mpeg") || lastPathSegment.endsWith(".mpg") || lastPathSegment.endsWith(".m2p")) {
            return 10;
        }
        if (lastPathSegment.endsWith(".ts") || lastPathSegment.startsWith(".ts", lastPathSegment.length() - 4)) {
            return 11;
        }
        if (lastPathSegment.endsWith(".wav") || lastPathSegment.endsWith(".wave")) {
            return 12;
        }
        if (lastPathSegment.endsWith(".vtt") || lastPathSegment.endsWith(".webvtt")) {
            return 13;
        }
        if (lastPathSegment.endsWith(".jpg") || lastPathSegment.endsWith(".jpeg")) {
            return 14;
        }
        if (lastPathSegment.endsWith(".avi")) {
            return 16;
        }
        if (lastPathSegment.endsWith(".png")) {
            return 17;
        }
        if (lastPathSegment.endsWith(".webp")) {
            return 18;
        }
        if (lastPathSegment.endsWith(".bmp") || lastPathSegment.endsWith(".dib")) {
            return 19;
        }
        if (lastPathSegment.endsWith(".heic") || lastPathSegment.endsWith(".heif")) {
            return 20;
        }
        return lastPathSegment.endsWith(".avif") ? 21 : -1;
    }

    public static final void L(ow7 ow7Var) {
        eh9.A0(ow7Var).F();
    }

    public static boolean M(int i) {
        return i == 87 || i == 88 || i == 86 || i == 90 || i == 89 || i == 85;
    }

    public static b89 N(lf1 lf1Var) {
        return b89.a(((dh9) ((b33) lf1Var).k(i89.b)).d, 0L, hk8.h(17), null, null, null, null, hk8.g(-0.2d), null, 0, hk8.h(22), null, 0, 16646013);
    }

    public static b89 O(lf1 lf1Var) {
        return b89.a(((dh9) ((b33) lf1Var).k(i89.b)).d, 0L, hk8.h(13), null, null, null, null, hk8.h(0), null, 0, hk8.h(17), null, 0, 16646013);
    }

    public static final void P(f92 f92Var, float f, float f2, boolean z) {
        float[] fArr;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            if (f <= 0.0f || f2 <= 0.0f) {
                return;
            }
            float f3 = f92Var.i0;
            if (f3 > 0.0f) {
                float f4 = f3 - f;
                if (f4 < 0.0f) {
                    f4 = 0.0f;
                }
                f92Var.i0 = f4;
            }
            p08 p08Var = (p08) ((f13) f92Var.l0.t0.c).a();
            if (p08Var instanceof fk7) {
                long j = f92Var.Z;
                float fB = f68.b(j) / 2.0f;
                boolean z2 = f92Var.h0 == y64.X;
                float fA = z2 ? ((fk7) p08Var).a.a(j, f92Var) : ((fk7) p08Var).b.a(j, f92Var);
                float fA2 = z2 ? ((fk7) p08Var).b.a(j, f92Var) : ((fk7) p08Var).a.a(j, f92Var);
                float fA3 = z2 ? ((fk7) p08Var).c.a(j, f92Var) : ((fk7) p08Var).d.a(j, f92Var);
                float fA4 = z2 ? ((fk7) p08Var).d.a(j, f92Var) : ((fk7) p08Var).c.a(j, f92Var);
                if (fA > fB) {
                    fA = fB;
                }
                if (fA2 > fB) {
                    fA2 = fB;
                }
                if (fA3 > fB) {
                    fA3 = fB;
                }
                if (fA4 <= fB) {
                    fB = fA4;
                }
                fArr = new float[]{fA, fA2, fA3, fB};
            } else {
                fArr = null;
            }
            if (fArr == null) {
                w57.p("Only RoundedRectangularShape or CornerBasedShape is supported in lens effects.");
                return;
            }
            sk skVarD = f92Var.k0.d("RefractionWithDispersion", "\nuniform shader content;\n\nuniform float2 size;\nuniform float2 offset;\nuniform float4 cornerRadii;\nuniform float refractionHeight;\nuniform float refractionAmount;\nuniform float depthEffect;\nuniform float chromaticAberration;\n\n\nfloat radiusAt(float2 coord, float4 radii) {\n    if (coord.x >= 0.0) {\n        if (coord.y <= 0.0) return radii.y;\n        else return radii.z;\n    } else {\n        if (coord.y <= 0.0) return radii.x;\n        else return radii.w;\n    }\n}\n\nfloat sdRoundedRect(float2 coord, float2 halfSize, float radius) {\n    float2 cornerCoord = abs(coord) - (halfSize - float2(radius));\n    float outside = length(max(cornerCoord, 0.0)) - radius;\n    float inside = min(max(cornerCoord.x, cornerCoord.y), 0.0);\n    return outside + inside;\n}\n\nfloat2 gradSdRoundedRect(float2 coord, float2 halfSize, float radius) {\n    float2 cornerCoord = abs(coord) - (halfSize - float2(radius));\n    if (cornerCoord.x >= 0.0 || cornerCoord.y >= 0.0) {\n        return sign(coord) * normalize(max(cornerCoord, 0.0));\n    } else {\n        float gradX = step(cornerCoord.y, cornerCoord.x);\n        return sign(coord) * float2(gradX, 1.0 - gradX);\n    }\n}\n\nfloat circleMap(float x) {\n    return 1.0 - sqrt(1.0 - x * x);\n}\n\nhalf4 main(float2 coord) {\n    float2 halfSize = size * 0.5;\n    float2 centeredCoord = (coord + offset) - halfSize;\n    float radius = radiusAt(coord, cornerRadii);\n    \n    float sd = sdRoundedRect(centeredCoord, halfSize, radius);\n    if (-sd >= refractionHeight) {\n        return content.eval(coord);\n    }\n    sd = min(sd, 0.0);\n    \n    float d = circleMap(1.0 - -sd / refractionHeight) * refractionAmount;\n    float gradRadius = min(radius * 1.5, min(halfSize.x, halfSize.y));\n    float2 grad = normalize(gradSdRoundedRect(centeredCoord, halfSize, gradRadius) + depthEffect * normalize(centeredCoord));\n    \n    float2 refractedCoord = coord + d * grad;\n    float dispersionIntensity = chromaticAberration * ((centeredCoord.x * centeredCoord.y) / (halfSize.x * halfSize.y));\n    float2 dispersedCoord = d * grad * dispersionIntensity;\n    \n    half4 color = half4(0.0);\n    \n    half4 red = content.eval(refractedCoord + dispersedCoord);\n    color.r += red.r / 3.5;\n    color.a += red.a / 7.0;\n    \n    half4 orange = content.eval(refractedCoord + dispersedCoord * (2.0 / 3.0));\n    color.r += orange.r / 3.5;\n    color.g += orange.g / 7.0;\n    color.a += orange.a / 7.0;\n    \n    half4 yellow = content.eval(refractedCoord + dispersedCoord * (1.0 / 3.0));\n    color.r += yellow.r / 3.5;\n    color.g += yellow.g / 3.5;\n    color.a += yellow.a / 7.0;\n    \n    half4 green = content.eval(refractedCoord);\n    color.g += green.g / 3.5;\n    color.a += green.a / 7.0;\n    \n    half4 cyan = content.eval(refractedCoord - dispersedCoord * (1.0 / 3.0));\n    color.g += cyan.g / 3.5;\n    color.b += cyan.b / 3.0;\n    color.a += cyan.a / 7.0;\n    \n    half4 blue = content.eval(refractedCoord - dispersedCoord * (2.0 / 3.0));\n    color.b += blue.b / 3.0;\n    color.a += blue.a / 7.0;\n    \n    half4 purple = content.eval(refractedCoord - dispersedCoord);\n    color.r += purple.r / 7.0;\n    color.b += purple.b / 3.0;\n    color.a += purple.a / 7.0;\n    \n    return color;\n}");
            skVarD.a.setFloatUniform("size", Float.intBitsToFloat((int) (f92Var.Z >> 32)), Float.intBitsToFloat((int) (f92Var.Z & 4294967295L)));
            float f5 = -f92Var.i0;
            skVarD.a.setFloatUniform("offset", f5, f5);
            skVarD.a.setFloatUniform("cornerRadii", fArr);
            skVarD.a.setFloatUniform("refractionHeight", f);
            skVarD.a.setFloatUniform("refractionAmount", -f2);
            skVarD.a.setFloatUniform("depthEffect", z ? 1.0f : 0.0f);
            skVarD.a.setFloatUniform("chromaticAberration", 1.0f);
            RenderEffect renderEffectCreateRuntimeShaderEffect = RenderEffect.createRuntimeShaderEffect(skVarD.a, "content");
            renderEffectCreateRuntimeShaderEffect.getClass();
            pk pkVar = new pk(renderEffectCreateRuntimeShaderEffect);
            if (i >= 31) {
                le7 le7Var = f92Var.j0;
                if (le7Var != null) {
                    RenderEffect renderEffectCreateChainEffect = RenderEffect.createChainEffect(pkVar.a(), le7Var.a());
                    renderEffectCreateChainEffect.getClass();
                    pkVar = new pk(renderEffectCreateChainEffect);
                }
                f92Var.j0 = pkVar;
            }
        }
    }

    public static Set Q() {
        Object obj;
        Set set;
        String str = Build.BRAND;
        str.getClass();
        String string = rp8.D0(str).toString();
        Locale locale = Locale.US;
        locale.getClass();
        String upperCase = string.toUpperCase(locale);
        upperCase.getClass();
        String str2 = Build.MANUFACTURER;
        str2.getClass();
        String upperCase2 = rp8.D0(str2).toString().toUpperCase(locale);
        upperCase2.getClass();
        String str3 = Build.MODEL;
        str3.getClass();
        String upperCase3 = rp8.D0(str3).toString().toUpperCase(locale);
        upperCase3.getClass();
        hg9 hg9Var = new hg9(upperCase, upperCase2, upperCase3);
        g76 g76Var = ExcludePhysicalCameraIdQuirk.f;
        if (g76Var != null) {
            hg9 hg9Var2 = (hg9) g76Var.X;
            Set set2 = (Set) g76Var.Y;
            if (tt3.o0(hg9Var2, hg9Var)) {
                return set2;
            }
        }
        Set setEntrySet = ((rp8.R(upperCase, "SAMSUNG", false) || rp8.R(upperCase2, "SAMSUNG", false)) ? ExcludePhysicalCameraIdQuirk.b : (rp8.R(upperCase, "OPPO", false) || rp8.R(upperCase2, "OPPO", false) || rp8.R(upperCase, "ONEPLUS", false) || rp8.R(upperCase2, "ONEPLUS", false)) ? ExcludePhysicalCameraIdQuirk.c : (rp8.R(upperCase, "XIAOMI", false) || rp8.R(upperCase2, "XIAOMI", false)) ? ExcludePhysicalCameraIdQuirk.d : (rp8.R(upperCase, "SONY", false) || rp8.R(upperCase2, "SONY", false)) ? ExcludePhysicalCameraIdQuirk.e : he2.X).entrySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : setEntrySet) {
            if (zp8.N(upperCase3, (String) ((Map.Entry) obj2).getKey(), false)) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                int length = ((String) ((Map.Entry) next).getKey()).length();
                do {
                    Object next2 = it.next();
                    int length2 = ((String) ((Map.Entry) next2).getKey()).length();
                    if (length < length2) {
                        next = next2;
                        length = length2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry == null || (set = (Set) entry.getValue()) == null) {
            set = le2.X;
        }
        ExcludePhysicalCameraIdQuirk.f = new g76(hg9Var, set);
        return set;
    }

    public static int R(float f, int i) {
        return Color.rgb(k75.m0(((Color.red(-16777216) - Color.red(i)) * f) + Color.red(i)), k75.m0(((Color.green(-16777216) - Color.green(i)) * f) + Color.green(i)), k75.m0(((Color.blue(-16777216) - Color.blue(i)) * f) + Color.blue(i)));
    }

    public static al5 S(String str, List list, Float f, Map map, Map map2) {
        float[] fArr;
        float fFloatValue;
        d64 d64VarD;
        HashMap map3 = new HashMap(k64.e(str));
        Iterator it = i81.m1(list, 2).iterator();
        while (true) {
            mapSingletonMap = null;
            Map mapSingletonMap = null;
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            Set set = k64.a;
            if (str2 != null && (d64VarD = k64.d(str2)) != null) {
                mapSingletonMap = Collections.singletonMap(d64VarD, Float.valueOf(3.0f));
                mapSingletonMap.getClass();
            }
            if (mapSingletonMap == null) {
                mapSingletonMap = he2.X;
            }
            for (Map.Entry entry : mapSingletonMap.entrySet()) {
                d64 d64Var = (d64) entry.getKey();
                Float fValueOf = Float.valueOf(((Number) entry.getValue()).floatValue());
                xk5 xk5Var = xk5.l0;
                map3.merge(d64Var, fValueOf, new fu((byte) 11));
            }
        }
        float fL1 = i81.l1(map.values());
        if (fL1 > 0.0f) {
            for (Map.Entry entry2 : map.entrySet()) {
                d64 d64Var2 = (d64) entry2.getKey();
                Float fValueOf2 = Float.valueOf((((Number) entry2.getValue()).floatValue() * 1.5f) / fL1);
                yk5 yk5Var = yk5.l0;
                map3.merge(d64Var2, fValueOf2, new fu((byte) 12));
            }
        }
        d64 d64VarB = k64.b(map3, 1.0f);
        HashMap map4 = new HashMap(map3);
        float fL12 = i81.l1(map2.values());
        if (fL12 > 0.0f) {
            for (Map.Entry entry3 : map2.entrySet()) {
                d64 d64Var3 = (d64) entry3.getKey();
                Float fValueOf3 = Float.valueOf((((Number) entry3.getValue()).floatValue() * 1.5f) / fL12);
                zk5 zk5Var = zk5.l0;
                map4.merge(d64Var3, fValueOf3, new fu((byte) 13));
            }
        }
        int iA = d64.r0.a();
        float[] fArr2 = new float[iA];
        for (Map.Entry entry4 : map4.entrySet()) {
            d64 d64Var4 = (d64) entry4.getKey();
            Float f2 = (Float) entry4.getValue();
            int iOrdinal = d64Var4.ordinal();
            float f3 = fArr2[iOrdinal];
            f2.getClass();
            fArr2[iOrdinal] = f2.floatValue() + f3;
        }
        boolean z = false;
        double d = 0.0d;
        for (int i = 0; i < iA; i++) {
            float f4 = fArr2[i];
            d += f4 * f4;
        }
        float fSqrt = (float) Math.sqrt(d);
        if (fSqrt > 0.0f) {
            float[] fArr3 = new float[iA];
            for (int i2 = 0; i2 < iA; i2++) {
                fArr3[i2] = fArr2[i2] / fSqrt;
            }
            fArr = fArr3;
        } else {
            fArr = null;
        }
        String str3 = (String) i81.L0(list);
        if (d64VarB == d64.m0 || k64.a(str)) {
            z = true;
            break;
        }
        List list2 = cm5.a;
        String strC = cm5.c((str == null ? "" : str) + " " + (str3 != null ? str3 : ""));
        List list3 = cm5.e;
        if (list3 == null || !list3.isEmpty()) {
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                if (cm5.a(strC, (String) it2.next())) {
                    z = true;
                    break;
                }
            }
        }
        boolean z2 = z;
        if (f != null) {
            fFloatValue = f.floatValue();
        } else {
            bm5 bm5VarB = cm5.b(str, str3);
            Float fValueOf4 = bm5VarB != null ? Float.valueOf(bm5VarB.X) : null;
            fFloatValue = fValueOf4 != null ? fValueOf4.floatValue() : 0.35f;
        }
        return new al5(list, d64VarB, fFloatValue, cm5.b(str, str3), z2, fArr);
    }

    public static final int T(y84 y84Var, q26 q26Var) {
        return (int) (q26Var == q26.X ? y84Var.w & 4294967295L : y84Var.w >> 32);
    }

    public static final ll5 U(lf1 lf1Var, ll5 ll5Var) {
        ll5Var.getClass();
        return bi1.j(ll5Var, n62.I(lf1Var), ((k76) ((b33) lf1Var).k(i89.a)).d, hk7.a);
    }

    public static final b89 V(lf1 lf1Var) {
        return b89.a(((dh9) ((b33) lf1Var).k(i89.b)).e, 0L, hk8.h(13), null, null, null, null, 0L, null, 0, hk8.h(17), null, 0, 16646141);
    }

    public static final b89 W(lf1 lf1Var) {
        return b89.a(((dh9) ((b33) lf1Var).k(i89.b)).d, 0L, hk8.h(15), null, null, null, null, hk8.g(-0.1d), null, 0, hk8.h(20), null, 0, 16646013);
    }

    public static final b89 X(lf1 lf1Var) {
        return b89.a(((dh9) ((b33) lf1Var).k(i89.b)).n, 0L, hk8.h(26), null, null, null, null, hk8.g(-0.4d), null, 0, hk8.h(32), null, 0, 16646013);
    }

    public static String Y(String str, String str2) {
        Object tg7Var;
        try {
            tg7Var = new URI(str).resolve(rp8.D0(str2).toString()).toString();
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (tg7Var instanceof tg7) {
            tg7Var = null;
        }
        String str3 = (String) tg7Var;
        if (str3 == null || !zp8.N(str3, "https://", false)) {
            return null;
        }
        return str3;
    }

    public static long Z(long j, long j2) {
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(~j2) + Long.numberOfLeadingZeros(j2) + Long.numberOfLeadingZeros(~j) + Long.numberOfLeadingZeros(j);
        if (iNumberOfLeadingZeros > 65) {
            return j * j2;
        }
        long j3 = ((j ^ j2) >>> 63) + Long.MAX_VALUE;
        if (!((iNumberOfLeadingZeros < 64) | ((j2 == Long.MIN_VALUE) & (j < 0)))) {
            long j4 = j * j2;
            if (j == 0 || j4 / j == j2) {
                return j4;
            }
        }
        return j3;
    }

    public static final void a(String str, boolean z, h13 h13Var, lf1 lf1Var, int i) {
        str.getClass();
        h13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-2073988171);
        int i2 = i | (b33Var.g(str) ? 4 : 2) | (b33Var.h(z) ? 32 : 16) | (b33Var.i(h13Var) ? 256 : 128);
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            z83 z83Var = (z83) b33Var.k(jg1.m);
            boolean zI = ((i2 & 896) == 256) | b33Var.i(z83Var) | ((i2 & 112) == 32);
            Object objP = b33Var.P();
            if (zI || objP == kf1.a) {
                objP = new kx6(z83Var, h13Var, z, (byte) 0);
                b33Var.k0(objP);
            }
            b(str, (f13) objP, false, false, false, rw.Y(-427090059, new au5(h13Var, z), b33Var), b33Var, (i2 & 14) | 199680, 20);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new a20(str, z, h13Var, i, (byte) 2);
        }
    }

    public static b89 a0(boolean z, lf1 lf1Var) {
        b89 b89Var;
        b33 b33Var = (b33) lf1Var;
        if (z) {
            b33Var.b0(-776224764);
            b89Var = ((dh9) b33Var.k(i89.b)).c;
        } else {
            b33Var.b0(-776224188);
            b89Var = ((dh9) b33Var.k(i89.b)).d;
        }
        b33Var.q(false);
        return b89.a(b89Var, 0L, hk8.h(20), null, null, null, null, hk8.g(-0.3d), null, 0, hk8.h(25), null, 0, 16646013);
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(final String str, final f13 f13Var, boolean z, boolean z2, boolean z3, v13 v13Var, lf1 lf1Var, final int i, final int i2) {
        f13 f13Var2;
        boolean z4;
        boolean z5;
        int i3;
        int i4;
        v13 v13Var2;
        final boolean z6;
        final boolean z7;
        final boolean z8;
        b33 b33Var;
        v13 v13Var3;
        zb7 zb7VarU;
        boolean z9;
        boolean z10;
        v13 v13Var4;
        str.getClass();
        f13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1130383130);
        int i5 = (b33Var2.g(str) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            f13Var2 = f13Var;
            i5 |= b33Var2.i(f13Var2) ? 32 : 16;
        } else {
            f13Var2 = f13Var;
        }
        int i6 = i2 & 4;
        if (i6 != 0) {
            i5 |= 384;
        } else {
            if ((i & 384) == 0) {
                z4 = z;
                i5 |= b33Var2.h(z4) ? 256 : 128;
            }
            if ((i & 3072) != 0) {
                if ((i2 & 8) == 0) {
                    z5 = z2;
                    int i7 = b33Var2.h(z5) ? 2048 : 1024;
                    i5 |= i7;
                } else {
                    z5 = z2;
                }
                i5 |= i7;
            } else {
                z5 = z2;
            }
            i3 = i5 | 24576;
            i4 = i2 & 32;
            if (i4 != 0) {
                if ((196608 & i) == 0) {
                    v13 v13Var5 = v13Var;
                    i3 |= b33Var2.i(v13Var5) ? 131072 : 65536;
                    v13Var2 = v13Var5;
                }
                if (b33Var2.S(i3 & 1, (74899 & i3) != 74898)) {
                    b33Var2.X();
                    if ((i & 1) == 0 || b33Var2.B()) {
                        if (i6 != 0) {
                            z4 = false;
                        }
                        if ((i2 & 8) != 0) {
                            z9 = !z4;
                            i3 &= -7169;
                        } else {
                            z9 = z5;
                        }
                        if (i4 != 0) {
                            v13Var2 = null;
                        }
                        z10 = true;
                        v13Var4 = v13Var2;
                    } else {
                        b33Var2.V();
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                        }
                        z10 = z3;
                        z9 = z5;
                        v13Var4 = v13Var2;
                    }
                    b33Var2.r();
                    k76 k76Var = (k76) b33Var2.k(i89.a);
                    Object objP = b33Var2.P();
                    if (objP == kf1.a) {
                        objP = fo0.h(b33Var2);
                    }
                    aq5 aq5Var = (aq5) objP;
                    il5 il5Var = il5.b;
                    boolean z11 = z10;
                    ll5 ll5VarI0 = rr5.i0(l68.j(eh9.Y(cw3.e(l68.f(il5Var, 1.0f), aq5Var, b33Var2, 54), aq5Var, null, z10, null, new zi7(0), f13Var2, 8), 52.0f, 0.0f, 2), 16.0f, 10.0f, z4 ? 16.0f : v13Var4 != null ? 12.0f : 14.0f, 10.0f);
                    el7 el7VarA = cl7.a(rw.c, t.t0, b33Var2, 48);
                    boolean z12 = z9;
                    int iHashCode = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM = b33Var2.m();
                    ll5 ll5VarB = bi1.B(b33Var2, ll5VarI0);
                    ff1.l.getClass();
                    b33Var2.e0();
                    if (b33Var2.T) {
                        b33Var2.l(p74.W0);
                    } else {
                        b33Var2.n0();
                    }
                    nl8.B(b33Var2, t.O0, el7VarA);
                    nl8.B(b33Var2, t.N0, sb6VarM);
                    nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var2);
                    nl8.B(b33Var2, t.M0, ll5VarB);
                    z69.b(str, new e84(1.0f, true), z4 ? k76Var.n ? -205359566290944L : -216397632241664L : k76Var.e, 0L, null, 0L, new k39(z4 ? 3 : 5), 0L, 2, false, 2, 0, b89.a(((dh9) b33Var2.k(i89.b)).d, 0L, hk8.h(17), null, null, null, null, hk8.g(-0.2d), null, 0, hk8.h(22), null, 0, 16646013), b33Var2, i3 & 14, 24960, 109560);
                    b33 b33Var3 = b33Var2;
                    if (v13Var4 != null) {
                        fo0.s(10.0f, 1586030184, b33Var3, b33Var3, il5Var);
                        v13Var4.l(b33Var3, Integer.valueOf((i3 >> 15) & 14));
                        b33Var3.q(false);
                    } else if (z12) {
                        b33Var3.b0(1586141753);
                        e86 e86Var = di3.a;
                        fi3.a(wl1.f(null, "chevron_right"), null, l68.m(rr5.j0(il5Var, 8.0f, 0.0f, 0.0f, 0.0f, 14), 20.0f), k76Var.g, b33Var3, 432, 0);
                        b33Var3.q(false);
                    } else {
                        b33Var3.b0(1586250656);
                        b33Var3.q(false);
                    }
                    b33Var3.q(true);
                    z6 = z4;
                    z8 = z11;
                    z7 = z12;
                    v13Var3 = v13Var4;
                    b33Var = b33Var3;
                } else {
                    b33Var2.V();
                    z6 = z4;
                    z7 = z5;
                    z8 = z3;
                    v13Var3 = v13Var2;
                    b33Var = b33Var2;
                }
                final v13 v13Var6 = v13Var3;
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    zb7VarU.d = new v13() { // from class: mx6
                        @Override // defpackage.v13
                        public final Object l(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            y32.b(str, f13Var, z6, z7, z8, v13Var6, (lf1) obj, o42.t0(i | 1), i2);
                            return dj9.a;
                        }
                    };
                    return;
                }
                return;
            }
            i3 = 221184 | i5;
            v13Var2 = v13Var;
            if (b33Var2.S(i3 & 1, (74899 & i3) != 74898)) {
            }
            final v13 v13Var62 = v13Var3;
            zb7VarU = b33Var.u();
            if (zb7VarU != null) {
            }
        }
        z4 = z;
        if ((i & 3072) != 0) {
        }
        i3 = i5 | 24576;
        i4 = i2 & 32;
        if (i4 != 0) {
        }
        v13Var2 = v13Var;
        if (b33Var2.S(i3 & 1, (74899 & i3) != 74898)) {
        }
        final v13 v13Var622 = v13Var3;
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
        }
    }

    public static final int b0(y84 y84Var, q26 q26Var) {
        return (int) (q26Var == q26.X ? y84Var.v & 4294967295L : y84Var.v >> 32);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(final long j, ll5 ll5Var, float f, final ce1 ce1Var, lf1 lf1Var, final int i, final int i2) {
        float f2;
        b33 b33Var;
        final float f3;
        final ll5 ll5Var2;
        zb7 zb7VarU;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-782351453);
        int i3 = (b33Var2.f(j) ? 4 : 2) | i;
        int i4 = i3 | 48;
        int i5 = i2 & 4;
        if (i5 == 0) {
            if ((i & 384) == 0) {
                f2 = f;
                i4 |= b33Var2.d(f2) ? 256 : 128;
            }
            if (b33Var2.S(i4 & 1, (i4 & 1171) == 1170)) {
                b33Var = b33Var2;
                b33Var.V();
                f3 = f2;
                ll5Var2 = ll5Var;
            } else {
                float f4 = i5 != 0 ? 16.0f : f2;
                fk7 fk7Var = ix6.a;
                il5 il5Var = il5.b;
                b33Var = b33Var2;
                n62.d(rr5.B(bi1.h(l68.f(rr5.h0(il5Var, 16.0f, 0.0f, 2), 1.0f), j, fk7Var), fk7Var), 0.0f, ((k76) b33Var2.k(i89.a)).n ? -9199635401877225472L : 5565389497983565824L, n62.I(b33Var2), f4, 0.0f, false, ce1Var, b33Var, (57344 & (i4 << 6)) | 12779520, 66);
                ll5Var2 = il5Var;
                f3 = f4;
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new v13() { // from class: jx6
                    @Override // defpackage.v13
                    public final Object l(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        y32.c(j, ll5Var2, f3, ce1Var, (lf1) obj, o42.t0(i | 1), i2);
                        return dj9.a;
                    }
                };
                return;
            }
            return;
        }
        i4 = i3 | 432;
        f2 = f;
        if (b33Var2.S(i4 & 1, (i4 & 1171) == 1170)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final long c0(long j, long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) * Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L)) * Float.intBitsToFloat((int) (j & 4294967295L));
        return (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(boolean z, String str, h13 h13Var, f13 f13Var, f13 f13Var2, lf1 lf1Var, int i) {
        b33 b33Var;
        boolean z2;
        byte b2;
        kv2 kv2Var;
        zq5 zq5Var;
        h13Var.getClass();
        f13Var.getClass();
        f13Var2.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-624554832);
        int i2 = (b33Var2.h(z) ? 4 : 2) | i | (b33Var2.g(str) ? 32 : 16) | (b33Var2.i(h13Var) ? 256 : 128);
        if ((i & 3072) == 0) {
            i2 |= b33Var2.i(f13Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= b33Var2.i(f13Var2) ? 16384 : 8192;
        }
        if (b33Var2.S(i2 & 1, (i2 & 9363) != 9362)) {
            Context context = (Context) b33Var2.k(ch.b);
            k76 k76Var = (k76) b33Var2.k(i89.a);
            Object objP = b33Var2.P();
            Object obj = kf1.a;
            if (objP == obj) {
                objP = n62.N("");
                b33Var2.k0(objP);
            }
            zq5 zq5Var2 = (zq5) objP;
            Object objP2 = b33Var2.P();
            if (objP2 == obj) {
                objP2 = n62.N(Boolean.FALSE);
                b33Var2.k0(objP2);
            }
            zq5 zq5Var3 = (zq5) objP2;
            Object objR = u02.r((String) zq5Var2.getValue());
            if (objR == null) {
                String str2 = (String) zq5Var2.getValue();
                int i3 = 0;
                for (int i4 = 0; i4 < str2.length(); i4++) {
                    if (Character.isLetterOrDigit(str2.charAt(i4))) {
                        i3++;
                    }
                }
                boolean z3 = i3 >= 8;
                Object objP3 = b33Var2.P();
                if (objP3 == obj) {
                    objP3 = new kv2();
                    b33Var2.k0(objP3);
                }
                kv2 kv2Var2 = (kv2) objP3;
                Object objP4 = b33Var2.P();
                if (objP4 == obj) {
                    z2 = z3;
                    objP4 = new mb3(kv2Var2, null, (byte) 2);
                    b33Var2.k0(objP4);
                } else {
                    z2 = z3;
                }
                mj7.W(b33Var2, (v13) objP4, dj9.a);
                q9 q9Var = new q9((byte) 4);
                boolean zI = b33Var2.i(context);
                Object objP5 = b33Var2.P();
                if (zI || objP5 == obj) {
                    b2 = 0;
                    objP5 = new hp4(context, zq5Var3, b2);
                    b33Var2.k0(objP5);
                } else {
                    b2 = 0;
                }
                u55 u55VarI0 = k75.i0(q9Var, (h13) objP5, b33Var2, b2);
                int i5 = i2 & 14;
                int i6 = i2 & 896;
                int i7 = i2;
                boolean zG = (i5 == 4) | b33Var2.g(objR) | (i6 == 256);
                Object objP6 = b33Var2.P();
                if (zG || objP6 == obj) {
                    objP6 = new xu(z, objR, (Object) h13Var, (byte) 4);
                    b33Var2.k0(objP6);
                }
                f13 f13Var3 = (f13) objP6;
                String strI = un9.i(R.string.live_join_code, b33Var2);
                String strI2 = un9.i(R.string.look_cancel, b33Var2);
                boolean z4 = !z;
                int i8 = i7 & 57344;
                boolean z5 = i8 == 16384;
                Object objP7 = b33Var2.P();
                if (z5 || objP7 == obj) {
                    kv2Var = kv2Var2;
                    objP7 = new u50(f13Var2, (byte) 7);
                    b33Var2.k0(objP7);
                } else {
                    kv2Var = kv2Var2;
                }
                f22 f22Var = new f22(strI2, false, false, z4, true, (f13) objP7, 22);
                String strI3 = un9.i(R.string.live_join, b33Var2);
                boolean z6 = (objR == null || z) ? false : true;
                boolean zG2 = b33Var2.g(f13Var3);
                Object objP8 = b33Var2.P();
                if (zG2 || objP8 == obj) {
                    objP8 = new u50(f13Var3, (byte) 8);
                    b33Var2.k0(objP8);
                }
                List listZ = r55.Z(f22Var, new f22(strI3, true, false, z6, false, (f13) objP8, 36));
                boolean z7 = (i5 == 4) | (i8 == 16384);
                Object objP9 = b33Var2.P();
                if (z7 || objP9 == obj) {
                    objP9 = new zj1(z, f13Var2, (byte) 3);
                    b33Var2.k0(objP9);
                }
                ce1 ce1VarY = rw.Y(777343536, new dp1(kv2Var, z2, str, f13Var, f13Var3, z, k76Var, context, u55VarI0, zq5Var2, zq5Var3), b33Var2);
                b33Var = b33Var2;
                w02.c(strI, null, listZ, (f13) objP9, null, false, ce1VarY, b33Var, 12582912, 114);
                if (((Boolean) zq5Var3.getValue()).booleanValue()) {
                    b33Var.b0(-311010971);
                    boolean z8 = ((i7 & 7168) == 2048) | (i6 == 256);
                    Object objP10 = b33Var.P();
                    if (z8 || objP10 == obj) {
                        Object kbVar = new kb((Object) f13Var, (Object) h13Var, (Object) zq5Var3, (Object) zq5Var2, (byte) 15);
                        zq5Var = zq5Var3;
                        b33Var.k0(kbVar);
                        objP10 = kbVar;
                    } else {
                        zq5Var = zq5Var3;
                    }
                    h13 h13Var2 = (h13) objP10;
                    boolean zI2 = b33Var.i(context);
                    Object objP11 = b33Var.P();
                    if (zI2 || objP11 == obj) {
                        objP11 = new bx3(context, zq5Var, (byte) 1);
                        b33Var.k0(objP11);
                    }
                    f13 f13Var4 = (f13) objP11;
                    Object objP12 = b33Var.P();
                    if (objP12 == obj) {
                        objP12 = new ay3(zq5Var, (byte) 25);
                        b33Var.k0(objP12);
                    }
                    l80.l(h13Var2, f13Var4, (f13) objP12, un9.i(R.string.live_join_scan_prompt, b33Var), b33Var, 384);
                    b33Var.q(false);
                } else {
                    b33Var.b0(-310383438);
                    b33Var.q(false);
                }
            }
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new jp4(z, str, h13Var, f13Var, f13Var2, i);
        }
    }

    public static final long d0(long j) {
        return (((int) Float.intBitsToFloat((int) (j & 4294967295L))) & 4294967295L) | (((int) Float.intBitsToFloat((int) (j >> 32))) << 32);
    }

    public static final rt5 e(BackEvent backEvent) {
        float touchX = backEvent.getTouchX();
        float touchY = backEvent.getTouchY();
        return new rt5(backEvent.getSwipeEdge(), backEvent.getProgress(), touchX, touchY, Build.VERSION.SDK_INT >= 36 ? backEvent.getFrameTimeMillis() : 0L);
    }

    public static final long e0(long j) {
        return (Float.floatToRawIntBits((int) (j & 4294967295L)) & 4294967295L) | (Float.floatToRawIntBits((int) (j >> 32)) << 32);
    }

    public static final void f(String str, String str2, String str3, ce1 ce1Var, lf1 lf1Var, int i) {
        ce1 ce1Var2;
        il5 il5Var;
        str.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-975229131);
        int i2 = i | (b33Var.g(str) ? 4 : 2);
        if ((i & 48) == 0) {
            i2 |= b33Var.g(str2) ? 32 : 16;
        }
        int i3 = i2 | (b33Var.g(str3) ? 256 : 128);
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            il5 il5Var2 = il5.b;
            ll5 ll5VarF = l68.f(il5Var2, 1.0f);
            boolean z = (i3 & 896) == 256;
            Object objP = b33Var.P();
            if (z || objP == kf1.a) {
                objP = new sj6(str3, (byte) 17);
                b33Var.k0(objP);
            }
            ll5 ll5VarI0 = rr5.i0(l68.j(nw7.a(ll5VarF, (h13) objP), 52.0f, 0.0f, 2), 16.0f, 11.0f, 16.0f, 11.0f);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarI0);
            ff1.l.getClass();
            b33Var.e0();
            boolean z2 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z2) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, el7VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            e84 e84Var = new e84(1.0f, true);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, e84Var);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, ka1VarA);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            z69.b(str, null, k76Var.e, 0L, null, 0L, null, 0L, 2, false, 2, 0, N(b33Var), b33Var, i3 & 14, 24960, 110586);
            b33Var = b33Var;
            if (str2 != null) {
                fo0.C(2.0f, -1375137532, b33Var, b33Var, il5Var2);
                il5Var = il5Var2;
                z69.b(str2, null, k76Var.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, O(b33Var), b33Var, (i3 >> 3) & 14, 0, 131066);
                b33Var = b33Var;
                b33Var.q(false);
            } else {
                il5Var = il5Var2;
                b33Var.b0(-1375011641);
                b33Var.q(false);
            }
            fo0.w(b33Var, true, il5Var, 12.0f, b33Var);
            ce1Var2 = ce1Var;
            um2.p(6, ce1Var2, b33Var, true);
        } else {
            ce1Var2 = ce1Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ri2((byte) 6, i, str, str2, str3, ce1Var2);
        }
    }

    public static int f0(float f, int i) {
        return Color.argb(k75.m0(f * 255.0f), Color.red(i), Color.green(i), Color.blue(i));
    }

    public static final void g(final String str, final String str2, hl3 hl3Var, long j, lf1 lf1Var, final int i, final int i2) {
        hl3 hl3Var2;
        int i3;
        long j2;
        int i4;
        final hl3 hl3Var3;
        final long j3;
        int iG;
        hl3 hl3Var4;
        long j4;
        str2.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-654407053);
        int i5 = i | (b33Var.g(str) ? 4 : 2) | (b33Var.g(str2) ? 32 : 16);
        int i6 = i2 & 4;
        if (i6 != 0) {
            i3 = i5 | 384;
            hl3Var2 = hl3Var;
        } else {
            hl3Var2 = hl3Var;
            i3 = i5 | (b33Var.g(hl3Var2) ? 256 : 128);
        }
        int i7 = i2 & 8;
        if (i7 != 0) {
            i4 = i3 | 3072;
            j2 = j;
        } else {
            j2 = j;
            i4 = i3 | (b33Var.f(j2) ? 2048 : 1024);
        }
        if (b33Var.S(i4 & 1, (i4 & 1171) != 1170)) {
            hl3 hl3Var5 = i6 != 0 ? null : hl3Var2;
            long jD = i7 != 0 ? k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u) : j2;
            k76 k76Var = (k76) b33Var.k(i89.a);
            boolean zF = ((i4 & 14) == 4) | ((i4 & 112) == 32) | b33Var.f(k76Var.e) | b33Var.f(k76Var.f);
            Object objP = b33Var.P();
            if (zF || objP == kf1.a) {
                ap apVar = new ap();
                if (str != null) {
                    iG = apVar.g(new ke8(k76Var.e, 0L, ax2.k0, (ww2) null, (xw2) null, (aw2) null, (String) null, 0L, (la0) null, (m69) null, (vw4) null, 0L, (l49) null, (g08) null, 65530));
                    try {
                        apVar.c(str);
                        apVar.e(iG);
                        apVar.X.append((char) 160);
                    } finally {
                    }
                }
                iG = apVar.g(new ke8(k76Var.f, 0L, (ax2) null, (ww2) null, (xw2) null, (aw2) null, (String) null, 0L, (la0) null, (m69) null, (vw4) null, 0L, (l49) null, (g08) null, 65534));
                try {
                    apVar.c(str2);
                    apVar.e(iG);
                    objP = apVar.h();
                    b33Var.k0(objP);
                } finally {
                }
            }
            cp cpVar = (cp) objP;
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            il5 il5Var = il5.b;
            ll5 ll5VarB = bi1.B(b33Var, il5Var);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, el7VarA);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            if (hl3Var5 != null) {
                b33Var.b0(-1125647576);
                hl3 hl3Var6 = hl3Var5;
                fi3.a(hl3Var6, null, l68.m(il5Var, 18.0f), jD, b33Var, ((i4 >> 6) & 14) | 432 | (i4 & 7168), 0);
                hl3Var4 = hl3Var6;
                j4 = jD;
                d6.j(b33Var, l68.o(il5Var, 5.0f));
                b33Var.q(false);
            } else {
                hl3Var4 = hl3Var5;
                j4 = jD;
                b33Var.b0(-1125521685);
                b33Var.q(false);
            }
            z69.c(cpVar, null, 0L, 0L, 0L, null, 0L, 0, false, 1, 0, null, null, b89.a(b89.a(((dh9) b33Var.k(i89.b)).d, 0L, hk8.h(17), null, null, null, null, hk8.g(-0.2d), null, 0, hk8.h(22), null, 0, 16646013), 0L, 0L, null, null, null, "tnum", 0L, null, 0, 0L, null, 0, 16777151), b33Var, 0, 27648, 237566);
            b33Var = b33Var;
            b33Var.q(true);
            hl3Var3 = hl3Var4;
            j3 = j4;
        } else {
            b33Var.V();
            hl3Var3 = hl3Var2;
            j3 = j2;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13(str, str2, hl3Var3, j3, i, i2) { // from class: nx6
                public final /* synthetic */ String X;
                public final /* synthetic */ String Y;
                public final /* synthetic */ hl3 Z;
                public final /* synthetic */ long h0;
                public final /* synthetic */ byte i0;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.i0 = i2;
                }

                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(1);
                    y32.g(this.X, this.Y, this.Z, this.h0, (lf1) obj, iT0, this.i0);
                    return dj9.a;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void h(final String str, boolean z, final f13 f13Var, lf1 lf1Var, final int i, final int i2) {
        String str2;
        int i3;
        boolean z2;
        final boolean z3;
        zb7 zb7VarU;
        str.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-215913472);
        if ((i & 6) == 0) {
            str2 = str;
            i3 = (b33Var.g(str2) ? 4 : 2) | i;
        } else {
            str2 = str;
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 == 0) {
            if ((i & 48) == 0) {
                z2 = z;
                i3 |= b33Var.h(z2) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                i3 |= b33Var.i(f13Var) ? 256 : 128;
            }
            if (b33Var.S(i3 & 1, (i3 & 147) == 146)) {
                b33Var.V();
                z3 = z2;
            } else {
                boolean z4 = i4 != 0 ? true : z2;
                k76 k76Var = (k76) b33Var.k(i89.a);
                Object objP = b33Var.P();
                if (objP == kf1.a) {
                    objP = fo0.h(b33Var);
                }
                aq5 aq5Var = (aq5) objP;
                ll5 ll5VarN = k02.N(l68.h(il5.b, 32.0f), aq5Var, 0.0f, 0.0f, b33Var, 54, 6);
                fk7 fk7Var = sy.a;
                boolean z5 = z4;
                ll5 ll5VarH0 = rr5.h0(eh9.Y(rr5.B(t32.o(ll5VarN, fk7Var, b33Var, 2), fk7Var), aq5Var, null, z5, null, new zi7(0), f13Var, 8), 14.0f, 0.0f, 2);
                b85 b85VarC = de0.c(t.n0, false);
                int iHashCode = Long.hashCode(b33Var.U);
                sb6 sb6VarM = b33Var.m();
                ll5 ll5VarB = bi1.B(b33Var, ll5VarH0);
                ff1.l.getClass();
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(p74.W0);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, t.O0, b85VarC);
                nl8.B(b33Var, t.N0, sb6VarM);
                nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                nl8.y(b33Var);
                nl8.B(b33Var, t.M0, ll5VarB);
                b89 b89Var = ((dh9) b33Var.k(i89.b)).i;
                z69.b(str2, null, z5 ? k76Var.h : k76Var.f, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89Var, b33Var, i3 & 14, 24960, 110586);
                b33Var = b33Var;
                b33Var.q(true);
                z3 = z5;
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new v13() { // from class: lx6
                    @Override // defpackage.v13
                    public final Object l(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        y32.h(str, z3, f13Var, (lf1) obj, o42.t0(i | 1), i2);
                        return dj9.a;
                    }
                };
                return;
            }
            return;
        }
        i3 |= 48;
        z2 = z;
        if ((i & 384) == 0) {
        }
        if (b33Var.S(i3 & 1, (i3 & 147) == 146)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static void i(r78 r78Var, List list, fg1 fg1Var) {
        if (list.isEmpty()) {
            return;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            int iC = r78Var.c((w23) list.get(i));
            int iM = r78Var.M(r78Var.q(iC), r78Var.b);
            Object obj = iM < r78Var.f(r78Var.q(iC + 1), r78Var.b) ? r78Var.c[r78Var.g(iM)] : kf1.a;
            zb7 zb7Var = obj instanceof zb7 ? (zb7) obj : null;
            if (zb7Var != null) {
                zb7Var.a = fg1Var;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object j(kq7 kq7Var, float f, ro roVar, jt1 jt1Var, h13 h13Var, fk1 fk1Var) {
        v88 v88Var;
        float f2;
        xc7 xc7Var;
        if (fk1Var instanceof v88) {
            v88Var = (v88) fk1Var;
            int i = v88Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                v88Var.l0 = i - Integer.MIN_VALUE;
            } else {
                v88Var = new v88(fk1Var);
            }
        }
        Object obj = v88Var.k0;
        int i2 = v88Var.l0;
        if (i2 == 0) {
            x32.R(obj);
            xc7 xc7Var2 = new xc7();
            boolean z = ((Number) roVar.a()).floatValue() == 0.0f;
            u88 u88Var = new u88(f, xc7Var2, kq7Var, h13Var, (byte) 0);
            v88Var.i0 = roVar;
            v88Var.j0 = xc7Var2;
            v88Var.h0 = f;
            v88Var.l0 = 1;
            Object objE = ut8.e(roVar, jt1Var, !z, u88Var, v88Var);
            jm1 jm1Var = jm1.X;
            if (objE == jm1Var) {
                return jm1Var;
            }
            f2 = f;
            xc7Var = xc7Var2;
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            f2 = v88Var.h0;
            xc7Var = v88Var.j0;
            roVar = v88Var.i0;
            x32.R(obj);
        }
        return new no(new Float(f2 - xc7Var.X), roVar);
    }

    public static final void k(po poVar, kq7 kq7Var, h13 h13Var, float f) {
        float fA;
        try {
            fA = kq7Var.a(f);
        } catch (CancellationException unused) {
            poVar.a();
            fA = 0.0f;
        }
        h13Var.b(Float.valueOf(fA));
        if (Math.abs(f - fA) > 0.5f) {
            poVar.a();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object l(kq7 kq7Var, float f, float f2, ro roVar, li8 li8Var, h13 h13Var, fk1 fk1Var) {
        w88 w88Var;
        float fFloatValue;
        ro roVar2;
        xc7 xc7Var;
        float f3 = f;
        if (fk1Var instanceof w88) {
            w88Var = (w88) fk1Var;
            int i = w88Var.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                w88Var.m0 = i - Integer.MIN_VALUE;
            } else {
                w88Var = new w88(fk1Var);
            }
        }
        w88 w88Var2 = w88Var;
        Object obj = w88Var2.l0;
        int i2 = w88Var2.m0;
        if (i2 == 0) {
            x32.R(obj);
            xc7 xc7Var2 = new xc7();
            fFloatValue = ((Number) roVar.a()).floatValue();
            Float f4 = new Float(f3);
            boolean z = ((Number) roVar.a()).floatValue() == 0.0f;
            u88 u88Var = new u88(f2, xc7Var2, kq7Var, h13Var, (byte) 1);
            w88Var2.j0 = roVar;
            w88Var2.k0 = xc7Var2;
            w88Var2.h0 = f3;
            w88Var2.i0 = fFloatValue;
            w88Var2.m0 = 1;
            Object objF = ut8.f(roVar, f4, li8Var, !z, u88Var, w88Var2);
            jm1 jm1Var = jm1.X;
            if (objF == jm1Var) {
                return jm1Var;
            }
            roVar2 = roVar;
            xc7Var = xc7Var2;
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            float f5 = w88Var2.i0;
            float f6 = w88Var2.h0;
            xc7Var = w88Var2.k0;
            roVar2 = w88Var2.j0;
            x32.R(obj);
            fFloatValue = f5;
            f3 = f6;
        }
        return new no(new Float(f3 - xc7Var.X), oz.f0(roVar2, 0.0f, t(((Number) roVar2.a()).floatValue(), fFloatValue), 29));
    }

    public static float m(float[] fArr) {
        if (fArr.length < 6) {
            return 0.0f;
        }
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = fArr[4];
        float f6 = fArr[5];
        float fI = yf9.i(f, f6, (((f3 * f6) + ((f2 * f5) + (f * f4))) - (f4 * f5)) - (f2 * f3), 0.5f);
        return fI < 0.0f ? -fI : fI;
    }

    public static HashMap n(String str) {
        int iB0;
        int i;
        String strSubstring;
        HashMap map = new HashMap();
        int i2 = 0;
        while (i2 < str.length() && (iB0 = rp8.b0(str, '=', i2, 4)) >= 0) {
            String string = rp8.D0(rp8.I0(rp8.D0(str.substring(i2, iB0)).toString(), ',')).toString();
            int i3 = iB0 + 1;
            if (i3 >= str.length() || str.charAt(i3) != '\"') {
                int iB02 = rp8.b0(str, ',', i3, 4);
                if (iB02 < 0) {
                    iB02 = str.length();
                }
                i = iB02;
                strSubstring = str.substring(i3, i);
            } else {
                int i4 = iB0 + 2;
                int iB03 = rp8.b0(str, '\"', i4, 4);
                if (iB03 < 0) {
                    iB03 = str.length();
                }
                strSubstring = str.substring(i4, iB03);
                i = iB03 + 1;
            }
            map.put(string, strSubstring);
            i2 = i + 1;
        }
        return map;
    }

    public static void o(long j, tf0 tf0Var, int i, ArrayList arrayList, int i2, int i3, ArrayList arrayList2) {
        int i4;
        int i5;
        ArrayList arrayList3;
        long j2;
        int i6;
        int i7 = i;
        ArrayList arrayList4 = arrayList;
        ArrayList arrayList5 = arrayList2;
        if (i2 >= i3) {
            qi0.n("Failed requirement.");
            return;
        }
        for (int i8 = i2; i8 < i3; i8++) {
            if (((ci0) arrayList4.get(i8)).d() < i7) {
                qi0.n("Failed requirement.");
                return;
            }
        }
        ci0 ci0Var = (ci0) arrayList.get(i2);
        ci0 ci0Var2 = (ci0) arrayList4.get(i3 - 1);
        if (i7 == ci0Var.d()) {
            int iIntValue = ((Number) arrayList5.get(i2)).intValue();
            int i9 = i2 + 1;
            ci0 ci0Var3 = (ci0) arrayList4.get(i9);
            i4 = i9;
            i5 = iIntValue;
            ci0Var = ci0Var3;
        } else {
            i4 = i2;
            i5 = -1;
        }
        if (ci0Var.i(i7) == ci0Var2.i(i7)) {
            int iMin = Math.min(ci0Var.d(), ci0Var2.d());
            int i10 = 0;
            for (int i11 = i7; i11 < iMin && ci0Var.i(i11) == ci0Var2.i(i11); i11++) {
                i10++;
            }
            long j3 = (tf0Var.Y / 4) + j + 2 + i10 + 1;
            tf0Var.x0(-i10);
            tf0Var.x0(i5);
            int i12 = i7 + i10;
            while (i7 < i12) {
                tf0Var.x0(ci0Var.i(i7) & 255);
                i7++;
            }
            if (i4 + 1 == i3) {
                if (i12 == ((ci0) arrayList4.get(i4)).d()) {
                    tf0Var.x0(((Number) arrayList5.get(i4)).intValue());
                    return;
                } else {
                    qi0.p("Check failed.");
                    return;
                }
            }
            tf0 tf0Var2 = new tf0();
            tf0Var.x0(((int) ((tf0Var2.Y / 4) + j3)) * (-1));
            o(j3, tf0Var2, i12, arrayList4, i4, i3, arrayList5);
            tf0Var.k0(tf0Var2);
            return;
        }
        int i13 = 1;
        for (int i14 = i4 + 1; i14 < i3; i14++) {
            if (((ci0) arrayList4.get(i14 - 1)).i(i7) != ((ci0) arrayList4.get(i14)).i(i7)) {
                i13++;
            }
        }
        long j4 = (tf0Var.Y / 4) + j + 2 + (i13 * 2);
        tf0Var.x0(i13);
        tf0Var.x0(i5);
        for (int i15 = i4; i15 < i3; i15++) {
            int i16 = ((ci0) arrayList4.get(i15)).i(i7);
            if (i15 == i4 || i16 != ((ci0) arrayList4.get(i15 - 1)).i(i7)) {
                tf0Var.x0(i16 & 255);
            }
        }
        tf0 tf0Var3 = new tf0();
        int i17 = i4;
        while (i17 < i3) {
            byte bI = ((ci0) arrayList4.get(i17)).i(i7);
            int i18 = i17 + 1;
            int i19 = i18;
            while (true) {
                if (i19 >= i3) {
                    i19 = i3;
                    break;
                } else if (bI != ((ci0) arrayList4.get(i19)).i(i7)) {
                    break;
                } else {
                    i19++;
                }
            }
            if (i18 == i19 && i7 + 1 == ((ci0) arrayList4.get(i17)).d()) {
                tf0Var.x0(((Number) arrayList5.get(i17)).intValue());
                arrayList3 = arrayList5;
                j2 = j4;
                i6 = i19;
            } else {
                tf0Var.x0(((int) ((tf0Var3.Y / 4) + j4)) * (-1));
                arrayList3 = arrayList5;
                j2 = j4;
                i6 = i19;
                o(j2, tf0Var3, i7 + 1, arrayList, i17, i6, arrayList3);
                arrayList4 = arrayList;
            }
            j4 = j2;
            i17 = i6;
            arrayList5 = arrayList3;
        }
        tf0Var.k0(tf0Var3);
    }

    public static b89 p(boolean z, lf1 lf1Var) {
        b89 b89Var;
        b33 b33Var = (b33) lf1Var;
        if (z) {
            b33Var.b0(79706235);
            b89Var = ((dh9) b33Var.k(i89.b)).c;
        } else {
            b33Var.b0(79706811);
            b89Var = ((dh9) b33Var.k(i89.b)).d;
        }
        b33Var.q(false);
        return b89.a(b89Var, 0L, hk8.h(17), null, null, null, null, hk8.g(-0.2d), null, 0, hk8.h(22), null, 0, 16646013);
    }

    public static void q(String str, long j) {
        if (j >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " (" + j + ") must be >= 0");
    }

    public static void r(boolean z) {
        if (!z) {
            throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
        }
    }

    public static long s(long j, long j2) {
        long j3 = j + j2;
        if (((j ^ j2) < 0) || ((j ^ j3) >= 0)) {
            return j3;
        }
        throw new ArithmeticException(u06.q(um2.m(j, "overflow: checkedAdd(", ", "), j2, ")"));
    }

    public static final float t(float f, float f2) {
        if (f2 == 0.0f) {
            return 0.0f;
        }
        return (f2 <= 0.0f ? f >= f2 : f <= f2) ? f : f2;
    }

    public static ArrayList u(Bitmap bitmap) {
        byte b2;
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, 24, 24, true);
        bitmapCreateScaledBitmap.getClass();
        int[] iArr = new int[576];
        bitmapCreateScaledBitmap.getPixels(iArr, 0, 24, 0, 0, 24, 24);
        HashMap map = new HashMap();
        int i = 0;
        while (true) {
            b2 = 3;
            if (i >= 576) {
                break;
            }
            int i2 = iArr[i];
            Integer numValueOf = Integer.valueOf((Color.blue(i2) >> 5) | ((Color.red(i2) >> 5) << 6) | ((Color.green(i2) >> 5) << 3));
            Object obj = map.get(numValueOf);
            if (obj == null) {
                obj = new int[4];
                map.put(numValueOf, obj);
            }
            int[] iArr2 = (int[]) obj;
            iArr2[0] = Color.red(i2) + iArr2[0];
            iArr2[1] = Color.green(i2) + iArr2[1];
            iArr2[2] = Color.blue(i2) + iArr2[2];
            iArr2[3] = iArr2[3] + 1;
            i++;
        }
        Collection collectionValues = map.values();
        collectionValues.getClass();
        List<int[]> listM1 = i81.m1(i81.k1(collectionValues, new sp7(b2)), 5);
        ArrayList arrayList = new ArrayList(j81.r0(listM1, 10));
        for (int[] iArr3 : listM1) {
            int i3 = iArr3[0];
            int i4 = iArr3[3];
            arrayList.add(Integer.valueOf(Color.rgb(i3 / i4, iArr3[1] / i4, iArr3[2] / i4)));
        }
        return arrayList;
    }

    public static Intent v(Context context, int i, Bundle bundle, String str, Class cls) {
        w02.A(M(i));
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setData(tc5.b(str));
        intent.setComponent(new ComponentName(context, (Class<?>) cls));
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        intent.putExtra("android.intent.extra.KEY_EVENT", new KeyEvent(0, i));
        return intent;
    }

    public static iu9 w(Class cls) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            Constructor declaredConstructor = cls.getDeclaredConstructor(null);
            if (!Modifier.isPublic(declaredConstructor.getModifiers())) {
                throw new RuntimeException("Cannot create an instance of " + cls);
            }
            try {
                Object objNewInstance = declaredConstructor.newInstance(null);
                objNewInstance.getClass();
                return (iu9) objNewInstance;
            } catch (IllegalAccessException e) {
                w57.l("Cannot create an instance of ", cls, e);
                return null;
            } catch (InstantiationException e2) {
                w57.l("Cannot create an instance of ", cls, e2);
                return null;
            }
        } catch (NoSuchMethodException e3) {
            w57.l("Cannot create an instance of ", cls, e3);
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static long x(long j, long j2, RoundingMode roundingMode) {
        roundingMode.getClass();
        long j3 = j / j2;
        long j4 = j - (j2 * j3);
        if (j4 == 0) {
            return j3;
        }
        int i = ((int) ((j ^ j2) >> 63)) | 1;
        switch (wx4.a[roundingMode.ordinal()]) {
            case 1:
                r(j4 == 0);
                return j3;
            case 2:
                return j3;
            case 3:
                if (i >= 0) {
                    return j3;
                }
                return j3 + i;
            case 4:
                return j3 + i;
            case 5:
                if (i <= 0) {
                    return j3;
                }
                return j3 + i;
            case 6:
            case 7:
            case 8:
                long jAbs = Math.abs(j4);
                long jAbs2 = jAbs - (Math.abs(j2) - jAbs);
                if (jAbs2 == 0) {
                    if (roundingMode != RoundingMode.HALF_UP && (roundingMode != RoundingMode.HALF_EVEN || (1 & j3) == 0)) {
                        return j3;
                    }
                } else if (jAbs2 <= 0) {
                    return j3;
                }
                return j3 + i;
            default:
                throw new AssertionError();
        }
    }

    public static void y(Canvas canvas, RectF rectF, float f) {
        Paint paint = new Paint(1);
        float f2 = 56.0f * f;
        paint.setColor(Color.argb(46, 255, 255, 255));
        canvas.drawRoundRect(rectF, f2, f2, paint);
        paint.setColor(-16777216);
        float f3 = rectF.top;
        float fHeight = (rectF.height() * 0.35f) + f3;
        int iArgb = Color.argb(40, 255, 255, 255);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new LinearGradient(0.0f, f3, 0.0f, fHeight, iArgb, 0, tileMode));
        canvas.drawRoundRect(rectF, f2, f2, paint);
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(2.2f * f);
        paint2.setShader(new LinearGradient(rectF.left, rectF.top, rectF.right, rectF.bottom, Color.argb(150, 255, 255, 255), Color.argb(30, 255, 255, 255), tileMode));
        canvas.drawRoundRect(rectF, f2, f2, paint2);
    }

    public static final qc7 z(kl5 kl5Var, boolean z, boolean z2) {
        if (!kl5Var.X.r0) {
            return qc7.e;
        }
        if (z) {
            return eh9.x0(kl5Var, 8).X1();
        }
        yv5 yv5VarX0 = eh9.x0(kl5Var, 8);
        return w02.T(yv5VarX0).k0(yv5VarX0, z2);
    }
}
