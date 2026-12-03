package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.HashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zw3 {
    public static final float[] n0 = {0.45f, 0.8f, 0.6f, 0.95f, 0.5f};
    public static final float[] o0 = {0.55f, 0.28f, 0.12f};
    public static final float[] p0 = {0.22f, 0.16f, 0.1f, 0.06f, 0.03f};
    public final Matrix A;
    public final Typeface B;
    public final Typeface C;
    public final boolean D;
    public final boolean E;
    public BlurMaskFilter F;
    public float G;
    public BlurMaskFilter H;
    public float I;
    public BitmapShader J;
    public Bitmap K;
    public final RectF L;
    public final RectF M;
    public final RectF N;
    public final RectF O;
    public final RectF P;
    public final RectF Q;
    public LinearGradient R;
    public int S;
    public int T;
    public int U;
    public final HashMap V;
    public LinearGradient W;
    public float X;
    public final LinearGradient Y;
    public LinearGradient Z;
    public final float a;
    public LinearGradient a0;
    public final Paint b = new Paint(1);
    public LinearGradient b0;
    public final Paint c;
    public float c0;
    public final Paint d;
    public final yw3[] d0;
    public final Paint e;
    public int e0;
    public final Paint f;
    public LinearGradient f0;
    public final Paint g;
    public long g0;
    public final Paint h;
    public final ww3[] h0;
    public final TextPaint i;
    public int i0;
    public final TextPaint j;
    public long j0;
    public final Path k;
    public String k0;
    public final Path l;
    public long l0;
    public final Path m;
    public String m0;
    public final Path n;
    public final RectF o;
    public final RectF p;
    public final RectF q;
    public final RectF r;
    public final RectF s;
    public final RectF t;
    public final RectF u;
    public final RectF v;
    public final RectF w;
    public final RectF x;
    public final RectF y;
    public final RectF z;

    public zw3(float f) {
        Typeface typefaceCreate;
        Typeface typefaceCreate2;
        this.a = f;
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.c = paint;
        this.d = new Paint(1);
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        this.e = paint2;
        this.f = new Paint(1);
        this.g = new Paint(3);
        this.h = new Paint(3);
        this.i = new TextPaint(1);
        TextPaint textPaint = new TextPaint(1);
        textPaint.setFontFeatureSettings("tnum");
        this.j = textPaint;
        this.k = new Path();
        this.l = new Path();
        this.m = new Path();
        this.n = new Path();
        this.o = new RectF();
        this.p = new RectF();
        this.q = new RectF();
        this.r = new RectF();
        this.s = new RectF();
        this.t = new RectF();
        this.u = new RectF();
        this.v = new RectF();
        this.w = new RectF();
        this.x = new RectF();
        this.y = new RectF();
        this.z = new RectF();
        this.A = new Matrix();
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            Typeface typeface = Typeface.DEFAULT;
            typefaceCreate = Typeface.create(Typeface.DEFAULT, 600, false);
        } else {
            typefaceCreate = Typeface.DEFAULT_BOLD;
        }
        typefaceCreate.getClass();
        this.B = typefaceCreate;
        if (i >= 28) {
            Typeface typeface2 = Typeface.DEFAULT;
            typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 700, false);
        } else {
            typefaceCreate2 = Typeface.DEFAULT_BOLD;
        }
        typefaceCreate2.getClass();
        this.C = typefaceCreate2;
        Typeface.DEFAULT.getClass();
        this.D = i >= 31;
        this.E = i >= 28;
        this.L = new RectF();
        this.M = new RectF();
        this.N = new RectF();
        this.O = new RectF();
        this.P = new RectF();
        this.Q = new RectF();
        this.V = new HashMap(8);
        this.X = -1.0f;
        this.Y = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{0, w02.D0(0.17f), 0}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
        this.c0 = -1.0f;
        this.d0 = new yw3[]{new yw3(), new yw3(), new yw3()};
        ww3[] ww3VarArr = new ww3[12];
        for (int i2 = 0; i2 < 12; i2++) {
            ww3 ww3Var = new ww3();
            ww3Var.e = "";
            ww3VarArr[i2] = ww3Var;
        }
        this.h0 = ww3VarArr;
        this.j0 = Long.MIN_VALUE;
        this.k0 = "";
        this.l0 = Long.MIN_VALUE;
        this.m0 = "";
    }

    public static final void g(Path path, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        float f9 = f8 * f2;
        path.addRoundRect((f4 * f2) + f, (f5 * f2) + f3, (f6 * f2) + f, (f7 * f2) + f3, f9, f9, Path.Direction.CW);
    }

    public static final void h(Path path, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        path.moveTo((f4 * f2) + f, (f5 * f2) + f3);
        path.lineTo((f6 * f2) + f, (0.0f * f2) + f3);
        path.lineTo((f7 * f2) + f, (f8 * f2) + f3);
        path.close();
    }

    public static String m(long j) {
        return j < 10 ? um2.i("0", j) : String.valueOf(j);
    }

    public static void p(Path path, uw3 uw3Var, RectF rectF, float f, float f2, float f3) {
        path.reset();
        float f4 = rectF.left + f3;
        float f5 = rectF.right - f3;
        float f6 = rectF.bottom - f3;
        float fMax = Math.max(0.0f, f - f3);
        boolean zB = uw3Var.a.b();
        float f7 = rectF.top;
        if (!zB) {
            path.addRoundRect(f4, f7 + f3, f5, f6, fMax, fMax, Path.Direction.CW);
            return;
        }
        float f8 = (1.0f - f2) * uw3Var.g;
        float fMin = Math.min(fMax, (f6 - f7) / 2.0f);
        float f9 = f4 - f8;
        path.moveTo(f9, f7);
        path.lineTo(f5 + f8, f7);
        if (f8 > 0.5f) {
            path.quadTo(f5, f7, f5, f7 + f8);
        }
        float f10 = f6 - fMin;
        path.lineTo(f5, f10);
        path.quadTo(f5, f6, f5 - fMin, f6);
        path.lineTo(fMin + f4, f6);
        path.quadTo(f4, f6, f4, f10);
        path.lineTo(f4, f8 + f7);
        if (f8 > 0.5f) {
            path.quadTo(f4, f7, f9, f7);
        }
        path.close();
    }

    public static float q(float f) {
        float fA = um2.a(f, 0.25f, 0.6f, 0.0f, 1.0f);
        return yf9.i(fA, 2.0f, 3.0f, fA * fA);
    }

    public static String s(long j) {
        String strM;
        StringBuilder sb;
        long j2 = j / 1000;
        if (j2 < 0) {
            j2 = 0;
        }
        long j3 = j2 / 60;
        long j4 = j2 % 60;
        if (j3 >= 60) {
            String strM2 = m(j3 % 60);
            strM = m(j4);
            sb = new StringBuilder();
            sb.append(j3 / 60);
            sb.append(":");
            sb.append(strM2);
        } else {
            strM = m(j4);
            sb = new StringBuilder();
            sb.append(j3);
        }
        sb.append(":");
        sb.append(strM);
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0437  */
    /* JADX WARN: Type inference failed for: r11v44, types: [android.graphics.Paint] */
    /* JADX WARN: Type inference failed for: r1v11, types: [android.graphics.Canvas] */
    /* JADX WARN: Type inference failed for: r1v12, types: [android.graphics.Canvas] */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29, types: [android.graphics.MaskFilter, android.graphics.Shader] */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r36v0, types: [android.graphics.Canvas, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Canvas canvas, uw3 uw3Var, tw3 tw3Var, float f, float f2, float f3) {
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        Paint paint;
        BlurMaskFilter blurMaskFilter;
        ew3 ew3Var;
        float f9;
        ?? r2;
        ?? r1;
        float f10;
        Object obj;
        canvas.getClass();
        uw3Var.getClass();
        ew3 ew3Var2 = uw3Var.a;
        tw3Var.getClass();
        float fA = v62.A(tw3Var.b, 0.0f, 1.0f);
        if (fA <= 0.001f) {
            return;
        }
        canvas.save();
        canvas.translate(-f, -f2);
        float fA2 = v62.A(tw3Var.a, 0.0f, 1.0f);
        RectF rectF = uw3Var.h;
        RectF rectF2 = uw3Var.q;
        float fQ0 = w02.q0(rectF.left, rectF2.left, fA2);
        float fQ02 = w02.q0(rectF.top, rectF2.top, fA2);
        float fQ03 = w02.q0(rectF.right, rectF2.right, fA2);
        float fQ04 = w02.q0(rectF.bottom, rectF2.bottom, fA2);
        RectF rectF3 = this.o;
        rectF3.set(fQ0, fQ02, fQ03, fQ04);
        float fQ05 = w02.q0(uw3Var.e, uw3Var.p, fA2);
        float fA3 = v62.A(Math.min(1.0f, fA / 0.3f) * f3, 0.0f, 1.0f);
        canvas.scale(fA, fA, rectF3.centerX(), rectF3.centerY());
        int i = (int) (fA3 * 255.0f);
        boolean z = i < 255;
        float f11 = this.a;
        if (z) {
            float f12 = 22.0f * f11;
            f5 = 255.0f;
            f4 = 1.0f;
            f6 = f11;
            canvas.saveLayerAlpha(rectF3.left - f12, rectF3.top - f12, rectF3.right + f12, f12 + rectF3.bottom, i);
        } else {
            f4 = 1.0f;
            f5 = 255.0f;
            f6 = f11;
        }
        Path path = this.k;
        p(path, uw3Var, rectF3, fQ05, fA2, 0.0f);
        boolean zB = ew3Var2.b();
        float f13 = ew3Var2.f;
        ly3 ly3Var = ew3Var2.b;
        Paint paint2 = this.c;
        if (zB) {
            f7 = fQ05;
            paint = paint2;
            f8 = f6;
        } else {
            dw3 dw3Var = tw3Var.p;
            paint2.setShader(null);
            paint2.setMaskFilter(null);
            RectF rectF4 = this.p;
            if (fA2 < 0.5f) {
                float f14 = f4 - (fA2 * 2.0f);
                int i2 = 1;
                f7 = fQ05;
                while (i2 < 4) {
                    float f15 = 0.6f * f6;
                    paint2.setStrokeWidth(f15);
                    float f16 = f6;
                    float f17 = i2;
                    int i3 = i2;
                    paint2.setColor(Color.argb((int) (((dw3Var.k ? 26 : 64) * f14) / f17), 0, 0, 0));
                    rectF4.set(rectF3);
                    float f18 = (-f15) * f17;
                    rectF4.inset(f18, f18);
                    float f19 = (f15 * f17) + f7;
                    canvas.drawRoundRect(rectF4, f19, f19, paint2);
                    i2 = i3 + 1;
                    f6 = f16;
                }
            } else {
                f7 = fQ05;
            }
            f8 = f6;
            if (fA2 > 0.0f) {
                float f20 = (dw3Var.k ? 0.24f : 0.5f) * fA2;
                Paint paint3 = this.f;
                paint3.setShader(null);
                if (this.E) {
                    float f21 = 5.0f * f8;
                    BlurMaskFilter blurMaskFilter2 = this.F;
                    if (blurMaskFilter2 == null || this.G != f21) {
                        paint = paint2;
                        blurMaskFilter = new BlurMaskFilter(f21, BlurMaskFilter.Blur.NORMAL);
                        this.F = blurMaskFilter;
                        this.G = f21;
                    } else {
                        blurMaskFilter = blurMaskFilter2;
                        paint = paint2;
                    }
                    paint3.setMaskFilter(blurMaskFilter);
                    paint3.setColor(Color.argb((int) (f20 * f5), 0, 0, 0));
                    canvas.save();
                    canvas.translate(0.0f, 3.0f * f8);
                    canvas.drawPath(path, paint3);
                    canvas.restore();
                } else {
                    paint = paint2;
                    paint3.setMaskFilter(null);
                    int i4 = 0;
                    while (i4 < 5) {
                        paint3.setColor(Color.argb((int) (p0[i4] * f20 * f5), 0, 0, 0));
                        int i5 = i4 + 1;
                        float f22 = 1.25f * f8 * i5;
                        float f23 = 3.0f * f8;
                        rectF4.set(rectF3.left - f22, f23 + (rectF3.top - f22), rectF3.right + f22, rectF3.bottom + f22 + f23);
                        float f24 = f7 + f22;
                        canvas.drawRoundRect(rectF4, f24, f24, paint3);
                        i4 = i5;
                    }
                }
            } else {
                paint = paint2;
            }
            if (ew3Var2.m && !tw3Var.I && fA2 > 0.02f) {
                float fA4 = v62.A(ew3Var2.n, 0.0f, 100.0f) / 100.0f;
                float fQ06 = w02.q0(0.35f, f4, fA4) * fA2;
                boolean z2 = this.D;
                Paint paint4 = this.e;
                if (z2) {
                    float fQ07 = w02.q0(5.0f, 9.0f, fA4) * f8;
                    BlurMaskFilter blurMaskFilter3 = this.H;
                    if (blurMaskFilter3 == null || this.I != fQ07) {
                        blurMaskFilter3 = new BlurMaskFilter(fQ07, BlurMaskFilter.Blur.NORMAL);
                        this.H = blurMaskFilter3;
                        this.I = fQ07;
                    }
                    paint4.setMaskFilter(blurMaskFilter3);
                    paint4.setStrokeWidth(w02.q0(1.6f, 4.5f, fA4) * f8);
                    paint4.setColor(w02.E0(fQ06, dw3Var.h));
                    canvas.drawPath(path, paint4);
                } else {
                    paint4.setMaskFilter(null);
                    int i6 = 0;
                    while (i6 < 3) {
                        paint4.setStrokeWidth(1.0f * f8);
                        paint4.setColor(w02.E0(o0[i6] * fQ06, dw3Var.h));
                        rectF4.set(rectF3);
                        float f25 = 1.5f * f8;
                        i6++;
                        dw3 dw3Var2 = dw3Var;
                        float f26 = i6;
                        float f27 = (-f25) * f26;
                        rectF4.inset(f27, f27);
                        float f28 = (f25 * f26) + f7;
                        canvas.drawRoundRect(rectF4, f28, f28, paint4);
                        dw3Var = dw3Var2;
                    }
                }
            }
        }
        dw3 dw3Var3 = tw3Var.p;
        Bitmap bitmap = tw3Var.k;
        Bitmap bitmap2 = tw3Var.l;
        ly3 ly3Var2 = ly3.i0;
        if (ly3Var != ly3Var2 || bitmap == null || bitmap2 == null) {
            ew3Var = ew3Var2;
            e(canvas, dw3Var3);
        } else {
            float fA5 = v62.A(tw3Var.o, 0.0f, 1.0f);
            if (fA5 < 1.0f) {
                Bitmap bitmap3 = tw3Var.m;
                Bitmap bitmap4 = tw3Var.n;
                if (bitmap3 == null || bitmap4 == null) {
                    ew3Var = ew3Var2;
                    e(canvas, dw3Var3);
                } else {
                    ew3Var = ew3Var2;
                    d(canvas, bitmap3, 1.0f);
                    d(canvas, bitmap4, fA2);
                }
            } else {
                ew3Var = ew3Var2;
            }
            d(canvas, bitmap, fA5);
            d(canvas, bitmap2, fA2 * fA5);
        }
        float fA6 = v62.A(f13, 0.0f, 100.0f) / 70.0f;
        Paint paint5 = this.b;
        ly3 ly3Var3 = ly3.Y;
        if ((ly3Var == ly3Var3 || ly3Var == ly3Var2) && fA6 > 0.0f) {
            float f29 = fA6 * (ly3Var == ly3Var3 ? 0.13f : 0.16f);
            LinearGradient linearGradient = this.W;
            f9 = 70.0f;
            if (linearGradient == null || this.X != f29) {
                this.X = f29;
                linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, w02.D0(f29), 0, Shader.TileMode.CLAMP);
                this.W = linearGradient;
            }
            o(linearGradient, rectF3.top, rectF3.height() * 0.55f);
            paint5.setShader(linearGradient);
            paint5.setColor(-16777216);
            canvas.drawPath(path, paint5);
            paint5.setShader(null);
        } else {
            f9 = 70.0f;
        }
        float f30 = tw3Var.H;
        Matrix matrix = this.A;
        if (0.0f > f30 || f30 > 1.0f || !dw3Var3.j) {
            r2 = 0;
        } else {
            float f31 = 90.0f * f8;
            float fWidth = (((f31 * 2.0f) + rectF3.width()) * f30) + (rectF3.left - f31);
            matrix.setScale(f31, 1.0f);
            matrix.postTranslate(fWidth - (f31 / 2.0f), 0.0f);
            matrix.postRotate(18.0f, rectF3.centerX(), rectF3.centerY());
            LinearGradient linearGradient2 = this.Y;
            linearGradient2.setLocalMatrix(matrix);
            paint5.setShader(linearGradient2);
            paint5.setColor(-16777216);
            canvas.drawPath(path, paint5);
            r2 = 0;
            paint5.setShader(null);
        }
        canvas.save();
        canvas.clipPath(path);
        c(canvas, uw3Var, tw3Var, fA2);
        canvas.restore();
        ?? r11 = paint;
        r11.setMaskFilter(r2);
        r11.setShader(r2);
        float fA7 = v62.A(f13, 0.0f, 100.0f) / f9;
        if (fA7 > 1.43f) {
            fA7 = 1.43f;
        }
        if (ly3Var != ly3Var3 || fA7 <= 0.0f) {
            ?? r12 = canvas;
            r1 = r12;
            if (ly3Var == ly3Var2) {
                r1 = r12;
                if (fA7 > 0.0f) {
                    i(fA7);
                    LinearGradient linearGradient3 = this.a0;
                    linearGradient3.getClass();
                    matrix.setScale(Math.max(1.0f, rectF3.width()), Math.max(1.0f, rectF3.height()));
                    matrix.postTranslate(rectF3.left, rectF3.top);
                    linearGradient3.setLocalMatrix(matrix);
                    r11.setShader(linearGradient3);
                    r11.setColor(-16777216);
                    r11.setStrokeWidth(0.9f * f8);
                    r12.drawPath(path, r11);
                    r11.setShader(null);
                    r1 = r12;
                }
            }
        } else {
            i(fA7);
            float f32 = 2.6f * f8;
            LinearGradient linearGradient4 = this.Z;
            linearGradient4.getClass();
            o(linearGradient4, rectF3.top, rectF3.height());
            r11.setShader(linearGradient4);
            r11.setColor(-16777216);
            if (ew3Var.b()) {
                canvas.save();
                canvas.clipPath(path);
                r11.setStrokeWidth(f32 * 2.0f);
                canvas.drawPath(path, r11);
                canvas.restore();
                f10 = f7;
            } else {
                Path path2 = this.l;
                f10 = f7;
                p(path2, uw3Var, rectF3, f10, fA2, f32 / 2.0f);
                r11.setStrokeWidth(f32);
                canvas.drawPath(path2, r11);
            }
            if (!ew3Var.b()) {
                float f33 = rectF3.left + f10;
                float f34 = rectF3.right - f10;
                float f35 = f34 - f33;
                if (f35 > 8.0f * f8) {
                    LinearGradient linearGradient5 = this.b0;
                    linearGradient5.getClass();
                    matrix.setScale(f35, 1.0f);
                    matrix.postTranslate(f33, 0.0f);
                    linearGradient5.setLocalMatrix(matrix);
                    r11.setShader(linearGradient5);
                    r11.setStrokeWidth(0.9f * f8);
                    float f36 = (1.1f * f8) + rectF3.top;
                    canvas.drawLine(f33, f36, f34, f36, r11);
                    obj = canvas;
                } else {
                    obj = canvas;
                }
                r11.setShader(null);
                r1 = obj;
            }
        }
        float f37 = tw3Var.p.g;
        if (f37 > 0.0f) {
            r11.setStrokeWidth(f37 * f8);
            r11.setColor(tw3Var.p.f);
            r1.drawPath(path, r11);
        }
        if (z) {
            r1.restore();
        }
        r1.restore();
    }

    public final void b(Canvas canvas, uw3 uw3Var, tw3 tw3Var, float f, float f2, boolean z, RectF rectF, float f3) {
        float f4;
        float f5;
        float fA;
        dw3 dw3Var = tw3Var.p;
        float fA2 = uw3Var.a(z ? 36.0f : 40.0f);
        float fA3 = z ? uw3Var.a(24.0f) : uw3Var.a(30.0f);
        float fA4 = uw3Var.a(z ? 28.0f : 34.0f);
        boolean z2 = !z && tw3Var.E && uw3Var.r >= uw3Var.a(50.0f);
        float fA5 = (rectF.right - uw3Var.k) - uw3Var.a(18.0f);
        if (z) {
            fA = uw3Var.a(2.0f);
            f5 = f3;
            f4 = 2.0f;
        } else {
            float f6 = rectF.left;
            f4 = 2.0f;
            float f7 = uw3Var.k;
            float f8 = f6 + f7;
            float fA6 = z2 ? (fA5 - uw3Var.a(20.0f)) - uw3Var.a(4.0f) : rectF.right - f7;
            float fMin = Math.min(uw3Var.a(30.0f), Math.max(uw3Var.a(4.0f), ((fA6 - f8) - (3.0f * fA2)) / 2.0f));
            float f9 = (1.5f * fA2) + fMin;
            float fCenterX = rectF.centerX();
            float f10 = fA6 - f9;
            if (fCenterX > f10) {
                fCenterX = f10;
            }
            float f11 = f8 + f9;
            if (fCenterX < f11) {
                fCenterX = f11;
            }
            f5 = fCenterX;
            fA = fMin;
        }
        float f12 = fA + fA2;
        float f13 = f5 - f12;
        float f14 = f5 + f12;
        float fMax = Math.max(fA2 / f4, uw3Var.a(22.0f));
        float f15 = f - fMax;
        float f16 = f + fMax;
        this.L.set(f13 - fMax, f15, f13 + fMax, f16);
        this.M.set(f5 - fMax, f15, f5 + fMax, f16);
        this.N.set(f14 - fMax, f15, f14 + fMax, f16);
        boolean z3 = uw3Var.a.J == gh0.Y;
        int i = dw3Var.d;
        int iE0 = w02.E0(f2, i);
        float f17 = f5;
        boolean z4 = z3;
        f(canvas, xw3.Z, f13, f, (tw3Var.t == 0 ? tw3Var.u : 1.0f) * fA3, iE0, z4);
        f(canvas, tw3Var.c ? xw3.Y : xw3.X, f17, f, fA4 * (tw3Var.t == 1 ? tw3Var.u : 1.0f), iE0, z4);
        float f18 = fA3 * (tw3Var.t == 2 ? tw3Var.u : 1.0f);
        if (!tw3Var.v) {
            iE0 = w02.E0(0.35f * f2, i);
        }
        f(canvas, xw3.h0, f14, f, f18, iE0, z4);
        RectF rectF2 = this.O;
        if (!z2) {
            rectF2.setEmpty();
            return;
        }
        rectF2.set(fA5 - uw3Var.a(20.0f), f15, uw3Var.a(20.0f) + fA5, f16);
        f(canvas, xw3.i0, fA5, f, uw3Var.a(24.0f) * (tw3Var.t == 3 ? tw3Var.u : 1.0f), w02.E0(f2 * (tw3Var.D <= 0.5f ? 0.62f : 1.0f), i), true);
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x0594  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x061d  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0627  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0634  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0674  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x072c  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0757  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x083a  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x083d  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0843  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0846  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0888  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x08b2  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x092f  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x094e  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0b71  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0b88  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0c0c  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0cf6  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0e23  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Canvas canvas, uw3 uw3Var, tw3 tw3Var, float f) {
        RectF rectF;
        float f2;
        RectF rectF2;
        RectF rectF3;
        boolean z;
        RectF rectF4;
        RectF rectF5;
        float f3;
        float f4;
        Paint paint;
        RectF rectF6;
        RectF rectF7;
        RectF rectF8;
        float f5;
        float fA;
        RectF rectF9;
        RectF rectF10;
        Paint paint2;
        int i;
        float f6;
        zw3 zw3Var;
        float fA2;
        Paint paint3;
        ew3 ew3Var;
        int i2;
        float f7;
        Typeface typeface;
        TextPaint textPaint;
        RectF rectF11;
        RectF rectF12;
        ew3 ew3Var2;
        RectF rectF13;
        float fA3;
        float f8;
        tw3 tw3Var2;
        uw3 uw3Var2;
        RectF rectF14;
        float f9;
        float f10;
        float f11;
        Shader shader;
        float f12;
        tw3 tw3Var3;
        float f13;
        int i3;
        int i4;
        RectF rectF15;
        float f14;
        Canvas canvas2;
        TextPaint textPaint2;
        dw3 dw3Var;
        zw3 zw3Var2;
        float f15;
        Paint paint4;
        float f16;
        float f17;
        float f18;
        float fA4;
        float f19;
        float f20;
        float f21;
        float f22;
        dw3 dw3Var2;
        RectF rectF16;
        float f23;
        float fA5;
        float f24;
        float fA6;
        ew3 ew3Var3;
        boolean z2;
        RectF rectF17;
        float f25;
        boolean z3;
        float f26;
        dw3 dw3Var3;
        String str;
        float f27;
        String str2;
        float f28;
        Canvas canvas3 = canvas;
        uw3 uw3Var3 = uw3Var;
        tw3 tw3Var4 = tw3Var;
        ew3 ew3Var4 = uw3Var3.a;
        ew3 ew3Var5 = uw3Var3.a;
        float f29 = uw3Var3.k;
        RectF rectF18 = uw3Var3.h;
        float fMin = Math.min(Math.max(rectF18.height() - uw3Var3.a(12.0f), uw3Var3.a(12.0f)), uw3Var3.a(26.0f));
        float fMin2 = Math.min(uw3Var3.a(6.0f), (rectF18.height() - fMin) / 2.0f);
        float f30 = rectF18.left + fMin2;
        float f31 = fMin / 2.0f;
        float fCenterY = rectF18.centerY() - f31;
        float f32 = rectF18.left + fMin2 + fMin;
        float fCenterY2 = rectF18.centerY() + f31;
        RectF rectF19 = this.q;
        rectF19.set(f30, fCenterY, f32, fCenterY2);
        float fA7 = uw3Var3.a(20.0f);
        float fA8 = uw3Var3.a(14.0f);
        ld6 ld6Var = ew3Var4.u;
        ld6 ld6Var2 = ld6.Z;
        RectF rectF20 = this.r;
        if (ld6Var == ld6Var2) {
            float f33 = fA7 / 2.0f;
            float f34 = fA8 / 2.0f;
            rectF20.set(rectF18.centerX() - f33, rectF18.centerY() - f34, rectF18.centerX() + f33, rectF18.centerY() + f34);
            rectF = rectF19;
        } else {
            float f35 = fA8 / 2.0f;
            rectF = rectF19;
            rectF20.set((rectF18.right - uw3Var3.a(14.0f)) - fA7, rectF18.centerY() - f35, rectF18.right - uw3Var3.a(14.0f), rectF18.centerY() + f35);
        }
        RectF rectF21 = uw3Var3.q;
        boolean z4 = ew3Var4.z == ru0.X;
        float f36 = uw3Var3.j;
        float f37 = rectF21.left + f29;
        float f38 = rectF21.top + uw3Var3.l;
        RectF rectF22 = this.s;
        rectF22.set(f37, f38, f37 + f36, f38 + f36);
        if (!z4) {
            rectF22.offsetTo(rectF21.left + f29, ((rectF21.height() - f36) / 2.0f) + rectF21.top + (ew3Var4.b() ? uw3Var3.a(7.0f) : 0.0f));
        }
        float fA9 = uw3Var3.a(22.0f);
        ew3 ew3Var6 = ew3Var5;
        float fA10 = uw3Var3.a(16.0f);
        float f39 = (rectF21.right - f29) - fA9;
        float f40 = fA10 / 2.0f;
        float fCenterY3 = rectF22.centerY() - f40;
        float f41 = rectF21.right - f29;
        float fCenterY4 = rectF22.centerY() + f40;
        RectF rectF23 = this.t;
        rectF23.set(f39, fCenterY3, f41, fCenterY4);
        ld6 ld6Var3 = ew3Var4.u;
        ld6 ld6Var4 = ld6.X;
        boolean z5 = ld6Var3 == ld6Var4 || ld6Var3 == ld6.Y || ld6Var3 == ld6.h0 || ld6Var3 == ld6.i0;
        boolean z6 = ld6Var3 == ld6Var4 || ld6Var3 == ld6Var2;
        boolean z7 = z4 || !ew3Var4.I;
        Paint paint5 = this.b;
        if (z5 || f > 0.0f) {
            if (z5) {
                rectF2 = rectF21;
                rectF3 = rectF;
                f2 = 10.0f;
            } else {
                float fCenterX = rectF.centerX();
                f2 = 10.0f;
                float fCenterY5 = rectF.centerY();
                float fCenterX2 = rectF.centerX();
                float fCenterY6 = rectF.centerY();
                rectF2 = rectF21;
                rectF3 = this.u;
                rectF3.set(fCenterX, fCenterY5, fCenterX2, fCenterY6);
            }
            float fQ0 = w02.q0(rectF3.left, rectF22.left, f);
            float fQ02 = w02.q0(rectF3.top, rectF22.top, f);
            float fQ03 = w02.q0(rectF3.right, rectF22.right, f);
            float fQ04 = w02.q0(rectF3.bottom, rectF22.bottom, f);
            RectF rectF24 = this.x;
            rectF24.set(fQ0, fQ02, fQ03, fQ04);
            float f42 = z5 ? 1.0f : f;
            in1 in1Var = ew3Var4.p;
            in1 in1Var2 = in1.Y;
            boolean z8 = in1Var == in1Var2;
            float f43 = f42;
            float f44 = (ew3Var4.q && in1Var == in1Var2) ? tw3Var4.f : 0.0f;
            Bitmap bitmap = tw3Var4.j;
            float fWidth = rectF24.width();
            float f45 = z8 ? fWidth / 2.0f : fWidth * 0.27f;
            if (bitmap == null || bitmap.isRecycled()) {
                z = z6;
                rectF4 = rectF22;
                paint5.setShader(null);
                paint5.setColor(w02.E0(0.14f * f43, tw3Var4.p.d));
                canvas3.drawRoundRect(rectF24, f45, f45, paint5);
                paint5.setColor(w02.E0(f43 * 0.6f, tw3Var4.p.d));
                float fWidth2 = rectF24.width() / 24.0f;
                float f46 = fWidth2 * 16.0f;
                canvas3.drawCircle((fWidth2 * f2) + rectF24.left, rectF24.top + f46, 2.6f * fWidth2, paint5);
                float f47 = rectF24.left;
                float f48 = fWidth2 * 11.8f;
                float f49 = rectF24.top;
                float f50 = fWidth2 * 6.0f;
                rectF5 = rectF;
                f3 = 1.0f;
                f4 = 8.0f;
                canvas3.drawRect(f47 + f48, f49 + f50, (13.2f * fWidth2) + f47, f49 + f46, paint5);
                float f51 = rectF24.left;
                float f52 = rectF24.top;
                canvas3 = canvas;
                canvas3.drawRect(f51 + f48, f52 + f50, (17.0f * fWidth2) + f51, (fWidth2 * 8.0f) + f52, paint5);
            } else {
                canvas3.save();
                if (f44 == 0.0f) {
                    z = z6;
                } else {
                    z = z6;
                    canvas3.rotate(f44, rectF24.centerX(), rectF24.centerY());
                }
                Paint paint6 = this.h;
                paint6.setAlpha((int) (255.0f * f43));
                if (this.K != bitmap) {
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    this.J = new BitmapShader(bitmap, tileMode, tileMode);
                    this.K = bitmap;
                }
                BitmapShader bitmapShader = this.J;
                bitmapShader.getClass();
                float fMax = Math.max(rectF24.width() / bitmap.getWidth(), rectF24.height() / bitmap.getHeight());
                Matrix matrix = this.A;
                matrix.setScale(fMax, fMax);
                rectF4 = rectF22;
                matrix.postTranslate(rectF24.centerX() - ((bitmap.getWidth() * fMax) / 2.0f), rectF24.centerY() - ((bitmap.getHeight() * fMax) / 2.0f));
                bitmapShader.setLocalMatrix(matrix);
                paint6.setShader(bitmapShader);
                canvas3.drawRoundRect(rectF24, f45, f45, paint6);
                paint6.setShader(null);
                paint6.setAlpha(255);
                canvas3.restore();
                rectF5 = rectF;
                f3 = 1.0f;
                f4 = 8.0f;
            }
            paint = paint5;
        } else {
            rectF2 = rectF21;
            paint = paint5;
            z = z6;
            rectF4 = rectF22;
            rectF5 = rectF;
            f3 = 1.0f;
            f4 = 8.0f;
        }
        float fA11 = v62.A(f / 0.65f, 0.0f, f3);
        RectF rectF25 = this.p;
        float f53 = 0.5f;
        float f54 = f3;
        if ((!z || (f >= f54 && !z7)) && (f <= 0.0f || !z7)) {
            rectF6 = rectF18;
            rectF7 = rectF25;
            rectF8 = rectF20;
        } else {
            RectF rectF26 = z ? rectF20 : rectF23;
            RectF rectF27 = z7 ? rectF23 : rectF20;
            float fQ05 = w02.q0(rectF26.left, rectF27.left, fA11);
            float fQ06 = w02.q0(rectF26.top, rectF27.top, fA11);
            rectF8 = rectF20;
            float fQ07 = w02.q0(rectF26.right, rectF27.right, fA11);
            float fQ08 = w02.q0(rectF26.bottom, rectF27.bottom, fA11);
            RectF rectF28 = this.w;
            rectF28.set(fQ05, fQ06, fQ07, fQ08);
            float f55 = (z && z7) ? f54 : z ? f54 - f : f;
            lh2 lh2Var = ew3Var4.x;
            if (f55 > 0.0f) {
                float f56 = tw3Var4.d;
                float f57 = ((tw3Var4.e % 2400) / 2400.0f) * 2.0f * 3.1415927f;
                float fA12 = yf9.a(f56, 0.3f, 0.7f, f55);
                paint.setShader(null);
                paint.setColor(w02.E0(fA12, tw3Var4.p.i));
                int iOrdinal = lh2Var.ordinal();
                float[] fArr = n0;
                float f58 = this.a;
                if (iOrdinal == 0) {
                    rectF6 = rectF18;
                    f5 = 0.7f;
                    float fMax2 = Math.max(1.5f * f58, rectF28.width() * 0.11f);
                    float fWidth3 = (rectF28.width() - fMax2) / 4.0f;
                    int i5 = 0;
                    while (i5 < 5) {
                        RectF rectF29 = rectF25;
                        float fMax3 = Math.max(fMax2, w02.q0(fArr[i5], (Math.abs((float) Math.sin((r7 * 1.3f) + yf9.a(r7, 0.17f, 1.0f, f57))) * 0.78f) + 0.22f, f56) * rectF28.height());
                        float f59 = (i5 * fWidth3) + rectF28.left;
                        float f60 = fMax3 / 2.0f;
                        float f61 = fMax2;
                        rectF29.set(f59, rectF28.centerY() - f60, f59 + fMax2, rectF28.centerY() + f60);
                        float f62 = f61 / 2.0f;
                        canvas3.drawRoundRect(rectF29, f62, f62, paint);
                        i5++;
                        rectF25 = rectF29;
                        fMax2 = f61;
                    }
                } else if (iOrdinal == 1) {
                    rectF6 = rectF18;
                    f5 = 0.7f;
                    float fWidth4 = rectF28.width() / 5.0f;
                    int i6 = 0;
                    while (i6 < 5) {
                        float f63 = fWidth4;
                        f53 = 0.5f;
                        canvas3.drawCircle(((i6 + 0.5f) * f63) + rectF28.left, rectF28.centerY() + (rectF28.height() * 0.22f * f56 * ((float) Math.sin((1.1f * r8) + (f57 * 2.0f)))), yf9.a(w02.q0(fArr[i6], (Math.abs((float) Math.sin((r8 * 1.3f) + yf9.a(r8, 0.17f, 1.0f, f57))) * 0.75f) + 0.25f, f56), f53, 0.45f, fWidth4 * f53), paint);
                        i6++;
                        fWidth4 = f63;
                    }
                } else {
                    if (iOrdinal != 2) {
                        k91.d();
                        return;
                    }
                    float fQ09 = w02.q0(0.7f, f54, f56) * rectF28.height() * 0.36f;
                    float f64 = f56 > 0.0f ? f56 * f57 : 0.0f;
                    Path path = this.n;
                    path.reset();
                    int i7 = 0;
                    while (true) {
                        rectF6 = rectF18;
                        float fCenterY7 = rectF28.centerY() - (((float) Math.sin((((3.2f * r7) * 3.1415927f) - (f64 * 1.5f)) + 0.6f)) * (((((float) Math.sin(r7 * 3.1415927f)) * 0.65f) + 0.35f) * fQ09));
                        float fWidth5 = (rectF28.width() * (i7 / 16.0f)) + rectF28.left;
                        if (i7 == 0) {
                            path.moveTo(fWidth5, fCenterY7);
                        } else {
                            path.lineTo(fWidth5, fCenterY7);
                        }
                        if (i7 == 16) {
                            break;
                        }
                        i7++;
                        rectF18 = rectF6;
                    }
                    Paint paint7 = this.c;
                    paint7.setShader(null);
                    paint7.setMaskFilter(null);
                    paint7.setStrokeCap(Paint.Cap.ROUND);
                    paint7.setStrokeJoin(Paint.Join.ROUND);
                    paint7.setStrokeWidth(Math.max(1.6f * f58, rectF28.height() * 0.15f));
                    paint7.setColor(w02.E0(fA12, tw3Var4.p.i));
                    canvas3.drawPath(path, paint7);
                    paint7.setStrokeCap(Paint.Cap.BUTT);
                    paint7.setStrokeJoin(Paint.Join.MITER);
                }
                rectF7 = rectF25;
                fA = 1.0f - v62.A(f / 0.33f, 0.0f, 1.0f);
                if (fA <= 0.0f) {
                    dw3 dw3Var4 = tw3Var4.p;
                    if (z5) {
                        fA5 = uw3Var3.a(10.0f) + rectF5.right;
                        rectF16 = rectF6;
                        f23 = 14.0f;
                    } else {
                        rectF16 = rectF6;
                        f23 = 14.0f;
                        fA5 = uw3Var3.a(14.0f) + rectF16.left;
                    }
                    if (z) {
                        f24 = rectF8.left;
                        fA6 = uw3Var3.a(f4);
                    } else {
                        f24 = rectF16.right;
                        fA6 = uw3Var3.a(f23);
                    }
                    float f65 = f24 - fA6;
                    if (f65 - fA5 >= uw3Var3.a(10.0f)) {
                        float fA13 = uw3Var3.a(13.0f) * 1.0f;
                        ew3Var3 = ew3Var6;
                        int iOrdinal2 = ew3Var3.u.ordinal();
                        if (iOrdinal2 == 3) {
                            rectF9 = rectF7;
                            rectF6 = rectF16;
                            ew3Var6 = ew3Var3;
                            paint2 = paint;
                            rectF10 = rectF4;
                            i = 1;
                            String str3 = tw3Var4.g;
                            float f66 = fA5;
                            float fCenterY8 = rectF6.centerY();
                            int i8 = dw3Var4.d;
                            if (tw3Var4.c) {
                                f6 = 0.0f;
                                if (tw3Var4.a == 0.0f) {
                                    z2 = true;
                                }
                                zw3Var = this;
                                canvas3 = canvas;
                                zw3Var.l(canvas3, str3, f66, f65, fCenterY8, fA13, i8, fA, tw3Var, z2, false);
                                tw3Var4 = tw3Var;
                            } else {
                                f6 = 0.0f;
                            }
                            z2 = false;
                            zw3Var = this;
                            canvas3 = canvas;
                            zw3Var.l(canvas3, str3, f66, f65, fCenterY8, fA13, i8, fA, tw3Var, z2, false);
                            tw3Var4 = tw3Var;
                        } else if (iOrdinal2 == 4 || iOrdinal2 == 5) {
                            String str4 = tw3Var4.w;
                            ew3Var6 = ew3Var3;
                            boolean z9 = ew3Var3.u == ld6.j0;
                            if (str4 != null) {
                                f25 = fA13;
                                rectF17 = rectF7;
                                if (tw3Var4.e >= tw3Var4.G) {
                                    z3 = false;
                                }
                                if (z9) {
                                    f26 = 14.0f;
                                } else {
                                    f26 = 14.0f;
                                    fA5 = uw3Var3.a(14.0f) + rectF16.left;
                                }
                                float fA14 = rectF16.right - uw3Var3.a(f26);
                                long j = tw3Var4.e;
                                if (z3) {
                                    rectF6 = rectF16;
                                    float f67 = fA5;
                                    i = 1;
                                    float fA15 = v62.A((j - tw3Var4.z) / 150.0f, 0.0f, 1.0f);
                                    String str5 = tw3Var4.y;
                                    if (fA15 >= 1.0f || str5 == null) {
                                        dw3Var3 = dw3Var4;
                                        str = str4;
                                        f27 = f25;
                                        paint2 = paint;
                                        rectF9 = rectF17;
                                        rectF10 = rectF4;
                                        str2 = str5;
                                        f28 = f67;
                                    } else {
                                        f28 = f67;
                                        str = str4;
                                        dw3Var3 = dw3Var4;
                                        paint2 = paint;
                                        float f68 = f25;
                                        rectF9 = rectF17;
                                        rectF10 = rectF4;
                                        str2 = str5;
                                        k(canvas, str2, str5.length(), f28, fA14, rectF6.centerY(), f68, dw3Var4.d, (1.0f - fA15) * fA, tw3Var4, z9, uw3Var3, true, true);
                                        f27 = f68;
                                    }
                                    str.getClass();
                                    float f69 = tw3Var4.x;
                                    float f70 = f27;
                                    float fCenterY9 = rectF6.centerY();
                                    int i9 = dw3Var3.d;
                                    if (str2 == null) {
                                        fA15 = 1.0f;
                                    }
                                    zw3Var = this;
                                    canvas3 = canvas;
                                    uw3Var3 = uw3Var;
                                    zw3Var.k(canvas3, str, f69, f28, fA14, fCenterY9, f70, i9, fA * fA15, tw3Var4, z9, uw3Var3, true, true);
                                } else {
                                    canvas3 = canvas;
                                    rectF6 = rectF16;
                                    i = 1;
                                    zw3Var = this;
                                    zw3Var.l(canvas3, (j >= tw3Var4.G || tw3Var4.h.length() <= 0) ? tw3Var4.g : tw3Var4.i, fA5, fA14, rectF16.centerY(), f25, dw3Var4.d, fA, tw3Var, true, z9);
                                    tw3Var4 = tw3Var;
                                    paint2 = paint;
                                    rectF9 = rectF17;
                                    rectF10 = rectF4;
                                }
                                f6 = 0.0f;
                            } else {
                                rectF17 = rectF7;
                                f25 = fA13;
                            }
                            z3 = true;
                            if (z9) {
                            }
                            float fA142 = rectF16.right - uw3Var3.a(f26);
                            long j2 = tw3Var4.e;
                            if (z3) {
                            }
                            f6 = 0.0f;
                        }
                        fA2 = um2.a(f, 0.42f, 0.38f, f6, 1.0f);
                        RectF rectF30 = zw3Var.O;
                        RectF rectF31 = zw3Var.N;
                        RectF rectF32 = zw3Var.M;
                        RectF rectF33 = zw3Var.L;
                        RectF rectF34 = zw3Var.Q;
                        RectF rectF35 = zw3Var.P;
                        TextPaint textPaint3 = zw3Var.i;
                        if (fA2 > f6) {
                            RectF rectF36 = zw3Var.o;
                            float f71 = rectF36.left;
                            float f72 = rectF36.top;
                            float f73 = rectF36.right;
                            float fHeight = rectF2.height() + f72;
                            RectF rectF37 = zw3Var.y;
                            rectF37.set(f71, f72, f73, fHeight);
                            RectF rectF38 = zw3Var.z;
                            rectF38.set(rectF10);
                            RectF rectF39 = rectF2;
                            rectF38.offset(rectF37.left - rectF39.left, rectF37.top - rectF39.top);
                            canvas3.save();
                            float f74 = (0.1f * fA2) + 0.9f;
                            canvas3.scale(f74, f74, rectF6.centerX(), rectF6.centerY());
                            Typeface typeface2 = zw3Var.C;
                            if (z4) {
                                float f75 = uw3Var3.m;
                                dw3 dw3Var5 = tw3Var4.p;
                                ew3 ew3Var7 = ew3Var6;
                                float f76 = ew3Var7.E;
                                boolean z10 = ew3Var7.F;
                                float f77 = f76 / 100.0f;
                                float fA16 = uw3Var3.a(12.0f) + rectF38.right;
                                float fA17 = (rectF37.right - f29) - uw3Var3.a(30.0f);
                                rectF34.set(rectF37.left, rectF37.top, fA17, rectF38.bottom);
                                float fA18 = uw3Var3.a(16.0f) * f77 * 1.0f;
                                float fA19 = uw3Var3.a(13.0f) * f77 * 1.0f;
                                float fA20 = uw3Var3.a(12.0f) * f77 * 1.0f;
                                if (!ew3Var7.H || tw3Var4.w == null) {
                                    ew3Var = ew3Var7;
                                } else {
                                    ew3Var = ew3Var7;
                                    if (rectF38.height() >= uw3Var3.a(z10 ? 50.5f : 34.0f) * f77) {
                                        i2 = i;
                                    }
                                    int i10 = (z10 ? 1 : 0) + 1 + i2;
                                    float fA21 = uw3Var3.a(2.0f);
                                    float f78 = 1.2f * fA18;
                                    float fCenterY10 = rectF38.centerY() - ((((i10 - 1) * fA21) + ((f78 + (!z10 ? fA19 * 1.25f : 0.0f)) + (i2 == 0 ? 1.3f * fA20 : 0.0f))) / 2.0f);
                                    float fMax4 = Math.max(1.0f, fA17 - fA16);
                                    textPaint3.setShader(null);
                                    textPaint3.setTypeface(typeface2);
                                    textPaint3.setTextSize(fA18);
                                    textPaint3.setColor(w02.E0(fA2, dw3Var5.d));
                                    canvas3.drawText(zw3Var.j(tw3Var4.g, fMax4), fA16, fCenterY10 - textPaint3.ascent(), textPaint3);
                                    float f79 = f78 + fA21 + fCenterY10;
                                    if (z10) {
                                        textPaint3.setTypeface(Typeface.DEFAULT);
                                        textPaint3.setTextSize(fA19);
                                        textPaint3.setColor(w02.E0(fA2 * 0.65f, dw3Var5.d));
                                        canvas3.drawText(zw3Var.j(tw3Var4.h, fMax4), fA16, f79 - textPaint3.ascent(), textPaint3);
                                        f79 = (fA19 * 1.25f) + fA21 + f79;
                                    }
                                    if (i2 == 0) {
                                        float fA22 = v62.A((tw3Var4.e - tw3Var4.z) / 140.0f, 0.0f, 1.0f);
                                        String str6 = tw3Var4.y;
                                        float f80 = (fA20 * 0.65f) + f79;
                                        if (fA22 >= 1.0f || str6 == null) {
                                            f7 = fA2;
                                            typeface = typeface2;
                                            f19 = fA16;
                                            f20 = fA17;
                                            textPaint = textPaint3;
                                            rectF11 = rectF35;
                                            rectF12 = rectF37;
                                            ew3Var2 = ew3Var;
                                            f21 = fA20;
                                            f22 = f80;
                                            rectF13 = rectF38;
                                            dw3Var2 = dw3Var5;
                                        } else {
                                            f7 = fA2;
                                            typeface = typeface2;
                                            f20 = fA17;
                                            rectF11 = rectF35;
                                            textPaint = textPaint3;
                                            rectF12 = rectF37;
                                            ew3Var2 = ew3Var;
                                            f21 = fA20;
                                            rectF13 = rectF38;
                                            dw3Var2 = dw3Var5;
                                            f19 = fA16;
                                            f22 = f80;
                                            k(canvas, str6, str6.length(), f19, f20, f22, f21, dw3Var5.d, (1.0f - fA22) * fA2, tw3Var4, false, uw3Var3, false, false);
                                        }
                                        String str7 = tw3Var4.w;
                                        str7.getClass();
                                        float f81 = tw3Var4.x;
                                        int i11 = dw3Var2.d;
                                        if (str6 == null) {
                                            fA22 = 1.0f;
                                        }
                                        zw3Var = this;
                                        canvas3 = canvas;
                                        uw3Var3 = uw3Var;
                                        zw3Var.k(canvas3, str7, f81, f19, f20, f22, f21, i11, f7 * fA22, tw3Var4, false, uw3Var3, false, false);
                                    } else {
                                        f7 = fA2;
                                        typeface = typeface2;
                                        textPaint = textPaint3;
                                        rectF11 = rectF35;
                                        rectF12 = rectF37;
                                        ew3Var2 = ew3Var;
                                        rectF13 = rectF38;
                                    }
                                    fA3 = v62.A(tw3Var4.D, 0.0f, 1.0f);
                                    float f82 = rectF13.bottom;
                                    if (fA3 >= 1.0f) {
                                        float f83 = (1.0f - fA3) * f7;
                                        if (f75 > 0.0f) {
                                            RectF rectF40 = rectF12;
                                            float f84 = rectF40.left + f29;
                                            float fA23 = uw3Var3.a(10.0f) + f82;
                                            float f85 = rectF40.right - f29;
                                            float fA24 = uw3Var3.a(18.0f);
                                            dw3 dw3Var6 = tw3Var4.p;
                                            f9 = 0.2f;
                                            int i12 = tw3Var4.r > 0 ? i : 0;
                                            float f86 = i12 != 0 ? f83 : 0.4f * f83;
                                            float fA25 = uw3Var3.a(11.0f) * 1.0f;
                                            TextPaint textPaint4 = zw3Var.j;
                                            textPaint4.setTextSize(fA25);
                                            Float f87 = tw3Var4.s;
                                            if (f87 != null) {
                                                f17 = f85;
                                                f18 = fA24;
                                                fA4 = f87.floatValue();
                                                f15 = f83;
                                            } else {
                                                f17 = f85;
                                                f15 = f83;
                                                if (i12 != 0) {
                                                    f18 = fA24;
                                                    fA4 = v62.A(tw3Var4.q / tw3Var4.r, 0.0f, 1.0f);
                                                } else {
                                                    f18 = fA24;
                                                    fA4 = 0.0f;
                                                }
                                            }
                                            float f88 = fA4;
                                            long j3 = i12 != 0 ? (long) (tw3Var4.r * fA4) : tw3Var4.q;
                                            long j4 = j3 / 1000;
                                            rectF12 = rectF40;
                                            if (j4 != zw3Var.j0) {
                                                zw3Var.j0 = j4;
                                                zw3Var.k0 = s(j3);
                                            }
                                            long j5 = i12 != 0 ? ((tw3Var4.r - j3) + 999) / 1000 : -1L;
                                            if (j5 != zw3Var.l0) {
                                                zw3Var.l0 = j5;
                                                zw3Var.m0 = i12 != 0 ? "-".concat(s(j5 * 1000)) : "--:--";
                                            }
                                            int i13 = dw3Var6.d;
                                            textPaint4.setColor(w02.E0(f86 * 0.75f, i13));
                                            float f89 = (f18 / 2.0f) + fA23;
                                            float fAscent = f89 - ((textPaint4.ascent() + textPaint4.descent()) / 2.0f);
                                            canvas3.drawText(zw3Var.k0, f84, fAscent, textPaint4);
                                            float fMeasureText = textPaint4.measureText(zw3Var.m0);
                                            f12 = 2.0f;
                                            canvas3.drawText(zw3Var.m0, f17 - fMeasureText, fAscent, textPaint4);
                                            float fMax5 = Math.max(uw3Var3.a(44.0f), uw3Var3.a(6.0f) + Math.max(fMeasureText, textPaint4.measureText(zw3Var.k0)));
                                            float fA26 = uw3Var3.a(5.0f) + f84 + fMax5;
                                            float fA27 = (f17 - fMax5) - uw3Var3.a(5.0f);
                                            float f90 = fA27 - fA26;
                                            if (f90 < uw3Var3.a(8.0f)) {
                                                rectF11.setEmpty();
                                                f8 = fA3;
                                                paint4 = paint2;
                                            } else {
                                                f8 = fA3;
                                                rectF11.set(fA26 - uw3Var3.a(6.0f), fA23 - uw3Var3.a(6.0f), uw3Var3.a(6.0f) + fA27, uw3Var3.a(6.0f) + fA23 + f18);
                                                int i14 = tw3Var4.s != null ? i : 0;
                                                float fA28 = uw3Var3.a(i14 != 0 ? 7.0f : 4.0f);
                                                paint4 = paint2;
                                                paint4.setShader(null);
                                                paint4.setColor(w02.E0(f86 * 0.2f, i13));
                                                float f91 = fA28 / 2.0f;
                                                float f92 = f89 - f91;
                                                float f93 = f89 + f91;
                                                int i15 = i14;
                                                RectF rectF41 = rectF9;
                                                rectF41.set(fA26, f92, fA27, f93);
                                                canvas3.drawRoundRect(rectF41, f91, f91, paint4);
                                                ew3 ew3Var8 = ew3Var2;
                                                paint4.setColor((ew3Var8.j != 0 || ew3Var8.b == ly3.Z) ? w02.E0(f86, dw3Var6.e) : w02.E0(0.92f * f86, i13));
                                                float f94 = (f90 * f88) + fA26;
                                                rectF41.set(fA26, f92, f94, f93);
                                                if (rectF41.width() > f53) {
                                                    canvas3.drawRoundRect(rectF41, f91, f91, paint4);
                                                }
                                                if (i15 != 0) {
                                                    paint4.setColor(w02.E0(f86, i13));
                                                    canvas3.drawCircle(f94, f89, uw3Var3.a(6.5f), paint4);
                                                }
                                            }
                                            f16 = f82 + f75;
                                        } else {
                                            f15 = f83;
                                            f8 = fA3;
                                            paint4 = paint2;
                                            f9 = 0.2f;
                                            f12 = 2.0f;
                                            rectF11.setEmpty();
                                            f16 = f82;
                                        }
                                        if (uw3Var3.n > 0.0f) {
                                            f10 = 22.0f;
                                            float fA29 = uw3Var3.a(22.0f) + f16;
                                            zw3Var = this;
                                            uw3 uw3Var4 = uw3Var3;
                                            float f95 = f15;
                                            rectF14 = rectF12;
                                            f11 = 8.0f;
                                            shader = null;
                                            paint3 = paint4;
                                            zw3Var.b(canvas3, uw3Var4, tw3Var, fA29, f95, false, rectF14, 0.0f);
                                            uw3Var2 = uw3Var4;
                                            tw3Var2 = tw3Var;
                                        } else {
                                            uw3 uw3Var5 = uw3Var3;
                                            paint3 = paint4;
                                            uw3Var2 = uw3Var5;
                                            zw3Var = this;
                                            tw3Var2 = tw3Var;
                                            rectF14 = rectF12;
                                            f10 = 22.0f;
                                            f11 = 8.0f;
                                            shader = null;
                                            rectF33.setEmpty();
                                            rectF32.setEmpty();
                                            rectF31.setEmpty();
                                            rectF30.setEmpty();
                                        }
                                    } else {
                                        f8 = fA3;
                                        tw3Var2 = tw3Var4;
                                        uw3Var2 = uw3Var3;
                                        paint3 = paint2;
                                        rectF14 = rectF12;
                                        f9 = 0.2f;
                                        f10 = 22.0f;
                                        f11 = 8.0f;
                                        shader = null;
                                        f12 = 2.0f;
                                    }
                                    if (f8 <= 0.0f) {
                                        float f96 = rectF14.left + f29;
                                        float fA30 = uw3Var2.a(f12) + f82;
                                        float f97 = rectF14.right - f29;
                                        float fA31 = (rectF14.top + uw3Var2.o) - uw3Var2.a(f11);
                                        RectF rectF42 = zw3Var.v;
                                        rectF42.set(f96, fA30, f97, fA31);
                                        float f98 = f7 * f8;
                                        dw3 dw3Var7 = tw3Var2.p;
                                        canvas3.save();
                                        canvas3.clipRect(rectF42);
                                        float fA32 = uw3Var2.a(15.0f) * 1.0f;
                                        float fA33 = uw3Var2.a(f10);
                                        TextPaint textPaint5 = textPaint;
                                        textPaint5.setTypeface(typeface);
                                        textPaint5.setShader(shader);
                                        String str8 = tw3Var2.C;
                                        if (str8 != null) {
                                            textPaint5.setTextSize(fA32);
                                            textPaint5.setColor(w02.E0(f98 * f5, dw3Var7.d));
                                            canvas3.drawText(str8, rectF42.centerX() - (textPaint5.measureText(str8) / 2.0f), rectF42.centerY() - ((textPaint5.ascent() + textPaint5.descent()) / 2.0f), textPaint5);
                                            canvas3.restore();
                                            textPaint3 = textPaint5;
                                        } else {
                                            int i16 = 0;
                                            int i17 = 5;
                                            while (i16 < i17) {
                                                String str9 = tw3Var2.A[i16];
                                                if (str9 == null) {
                                                    canvas2 = canvas3;
                                                    tw3Var3 = tw3Var2;
                                                    f13 = fA32;
                                                    i3 = i16;
                                                    i4 = i17;
                                                    rectF15 = rectF42;
                                                    f14 = f98;
                                                    zw3Var2 = zw3Var;
                                                    textPaint2 = textPaint5;
                                                    dw3Var = dw3Var7;
                                                } else {
                                                    float f99 = (i16 - 2) + tw3Var2.B;
                                                    float fAbs = Math.abs(f99);
                                                    float f100 = 1.0f - ((fAbs > 1.0f ? 1.0f : fAbs) * f9);
                                                    float fA34 = v62.A(1.0f - (fAbs * 0.35f), 0.0f, 1.0f) * f98;
                                                    if (fA34 > 0.0f) {
                                                        textPaint5.setTextSize(fA32 * f100);
                                                        float fCenterY11 = (f99 * fA33) + rectF42.centerY();
                                                        String strJ = zw3Var.j(str9, rectF42.width());
                                                        float fMeasureText2 = textPaint5.measureText(strJ);
                                                        float fAscent2 = fCenterY11 - ((textPaint5.ascent() + textPaint5.descent()) / 2.0f);
                                                        if (i16 == 2) {
                                                            int length = strJ.length();
                                                            float f101 = tw3Var2.x;
                                                            float length2 = strJ.length();
                                                            if (f101 > length2) {
                                                                f101 = length2;
                                                            }
                                                            f13 = fA32;
                                                            RectF rectF43 = rectF42;
                                                            dw3Var = dw3Var7;
                                                            rectF15 = rectF43;
                                                            i3 = i16;
                                                            f14 = f98;
                                                            textPaint2 = textPaint5;
                                                            i4 = 5;
                                                            tw3Var3 = tw3Var;
                                                            zw3Var.r(canvas3, strJ, 0, length, f101, rectF42.centerX() - (fMeasureText2 / 2.0f), fAscent2, dw3Var7.d, fA34, tw3Var2.I, false);
                                                            canvas2 = canvas3;
                                                            zw3Var2 = zw3Var;
                                                        } else {
                                                            tw3Var3 = tw3Var2;
                                                            f13 = fA32;
                                                            i3 = i16;
                                                            i4 = i17;
                                                            rectF15 = rectF42;
                                                            f14 = f98;
                                                            canvas2 = canvas3;
                                                            textPaint2 = textPaint5;
                                                            dw3Var = dw3Var7;
                                                            zw3Var2 = zw3Var;
                                                            textPaint2.setColor(w02.E0(fA34 * 0.55f, dw3Var.d));
                                                            canvas2.drawText(strJ, rectF15.centerX() - (fMeasureText2 / 2.0f), fAscent2, textPaint2);
                                                        }
                                                    }
                                                }
                                                i16 = i3 + 1;
                                                zw3Var = zw3Var2;
                                                canvas3 = canvas2;
                                                dw3Var7 = dw3Var;
                                                textPaint5 = textPaint2;
                                                tw3Var2 = tw3Var3;
                                                rectF42 = rectF15;
                                                fA32 = f13;
                                                f98 = f14;
                                                i17 = i4;
                                            }
                                            textPaint3 = textPaint5;
                                            canvas3.restore();
                                        }
                                    } else {
                                        textPaint3 = textPaint;
                                    }
                                }
                                i2 = 0;
                                int i102 = (z10 ? 1 : 0) + 1 + i2;
                                float fA212 = uw3Var3.a(2.0f);
                                float f782 = 1.2f * fA18;
                                float fCenterY102 = rectF38.centerY() - ((((i102 - 1) * fA212) + ((f782 + (!z10 ? fA19 * 1.25f : 0.0f)) + (i2 == 0 ? 1.3f * fA20 : 0.0f))) / 2.0f);
                                float fMax42 = Math.max(1.0f, fA17 - fA16);
                                textPaint3.setShader(null);
                                textPaint3.setTypeface(typeface2);
                                textPaint3.setTextSize(fA18);
                                textPaint3.setColor(w02.E0(fA2, dw3Var5.d));
                                canvas3.drawText(zw3Var.j(tw3Var4.g, fMax42), fA16, fCenterY102 - textPaint3.ascent(), textPaint3);
                                float f792 = f782 + fA212 + fCenterY102;
                                if (z10) {
                                }
                                if (i2 == 0) {
                                }
                                fA3 = v62.A(tw3Var4.D, 0.0f, 1.0f);
                                float f822 = rectF13.bottom;
                                if (fA3 >= 1.0f) {
                                }
                                if (f8 <= 0.0f) {
                                }
                            } else {
                                uw3 uw3Var6 = uw3Var3;
                                paint3 = paint2;
                                Canvas canvas4 = canvas3;
                                tw3 tw3Var5 = tw3Var4;
                                ew3 ew3Var9 = ew3Var6;
                                zw3 zw3Var3 = zw3Var;
                                dw3 dw3Var8 = tw3Var5.p;
                                float f102 = ew3Var9.E;
                                boolean z11 = ew3Var9.F;
                                float f103 = f102 / 100.0f;
                                boolean z12 = ew3Var9.I;
                                float fA35 = z12 ? uw3Var6.a(4.0f) + (uw3Var6.a(36.0f) * 3.0f) : 0.0f;
                                float fA36 = uw3Var6.a(10.0f) + rectF38.right;
                                float fA37 = (((rectF37.right - f29) - fA35) - uw3Var6.a(8.0f)) - (!z12 ? uw3Var6.a(30.0f) : 0.0f);
                                rectF34.set(rectF37.left, rectF37.top, fA37, rectF37.bottom);
                                float fA38 = uw3Var6.a(15.0f) * f103 * 1.0f;
                                float fA39 = uw3Var6.a(12.5f) * f103 * 1.0f;
                                float f104 = fA38 * 1.2f;
                                float fCenterY12 = rectF38.centerY() - ((f104 + (z11 ? fA39 * 1.25f : 0.0f)) / 2.0f);
                                float fMax6 = Math.max(1.0f, fA37 - fA36);
                                textPaint3.setShader(null);
                                textPaint3.setTypeface(typeface2);
                                textPaint3.setTextSize(fA38);
                                textPaint3.setColor(w02.E0(fA2, dw3Var8.d));
                                canvas4.drawText(zw3Var3.j(tw3Var5.g, fMax6), fA36, fCenterY12 - textPaint3.ascent(), textPaint3);
                                float f105 = fCenterY12 + f104;
                                if (z11) {
                                    textPaint3.setTypeface(Typeface.DEFAULT);
                                    textPaint3.setTextSize(fA39);
                                    textPaint3.setColor(w02.E0(fA2 * 0.65f, dw3Var8.d));
                                    canvas4.drawText(zw3Var3.j(tw3Var5.h, fMax6), fA36, f105 - textPaint3.ascent(), textPaint3);
                                }
                                rectF35.setEmpty();
                                rectF30.setEmpty();
                                if (z12) {
                                    zw3Var3.b(canvas4, uw3Var6, tw3Var5, rectF38.centerY(), fA2, true, rectF37, (rectF37.right - f29) - (fA35 / 2.0f));
                                } else {
                                    rectF33.setEmpty();
                                    rectF32.setEmpty();
                                    rectF31.setEmpty();
                                }
                            }
                            canvas.restore();
                        } else {
                            paint3 = paint2;
                            if (f < 0.42f) {
                                rectF33.setEmpty();
                                rectF32.setEmpty();
                                rectF31.setEmpty();
                                rectF30.setEmpty();
                                rectF35.setEmpty();
                                rectF34.setEmpty();
                            }
                        }
                        textPaint3.setAlpha(255);
                        textPaint3.setShader(null);
                        paint3.setAlpha(255);
                    }
                    ew3Var3 = ew3Var6;
                    rectF9 = rectF7;
                    rectF6 = rectF16;
                    ew3Var6 = ew3Var3;
                } else {
                    rectF9 = rectF7;
                }
                paint2 = paint;
                rectF10 = rectF4;
                f6 = 0.0f;
                i = 1;
                zw3Var = this;
                fA2 = um2.a(f, 0.42f, 0.38f, f6, 1.0f);
                RectF rectF302 = zw3Var.O;
                RectF rectF312 = zw3Var.N;
                RectF rectF322 = zw3Var.M;
                RectF rectF332 = zw3Var.L;
                RectF rectF342 = zw3Var.Q;
                RectF rectF352 = zw3Var.P;
                TextPaint textPaint32 = zw3Var.i;
                if (fA2 > f6) {
                }
                textPaint32.setAlpha(255);
                textPaint32.setShader(null);
                paint3.setAlpha(255);
            }
            rectF6 = rectF18;
            rectF7 = rectF25;
        }
        f5 = 0.7f;
        fA = 1.0f - v62.A(f / 0.33f, 0.0f, 1.0f);
        if (fA <= 0.0f) {
        }
        paint2 = paint;
        rectF10 = rectF4;
        f6 = 0.0f;
        i = 1;
        zw3Var = this;
        fA2 = um2.a(f, 0.42f, 0.38f, f6, 1.0f);
        RectF rectF3022 = zw3Var.O;
        RectF rectF3122 = zw3Var.N;
        RectF rectF3222 = zw3Var.M;
        RectF rectF3322 = zw3Var.L;
        RectF rectF3422 = zw3Var.Q;
        RectF rectF3522 = zw3Var.P;
        TextPaint textPaint322 = zw3Var.i;
        if (fA2 > f6) {
        }
        textPaint322.setAlpha(255);
        textPaint322.setShader(null);
        paint3.setAlpha(255);
    }

    public final void d(Canvas canvas, Bitmap bitmap, float f) {
        if (f <= 0.003f || bitmap.isRecycled()) {
            return;
        }
        HashMap map = this.V;
        BitmapShader bitmapShader = (BitmapShader) map.get(bitmap);
        if (bitmapShader == null) {
            if (map.size() >= 6) {
                map.clear();
            }
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
            map.put(bitmap, bitmapShader);
        }
        RectF rectF = this.o;
        float fWidth = rectF.width() / bitmap.getWidth();
        float fHeight = rectF.height() / bitmap.getHeight();
        Matrix matrix = this.A;
        matrix.setScale(fWidth, fHeight);
        matrix.postTranslate(rectF.left, rectF.top);
        bitmapShader.setLocalMatrix(matrix);
        Paint paint = this.g;
        paint.setShader(bitmapShader);
        paint.setAlpha(v62.B((int) (f * 255.0f), 0, 255));
        canvas.drawPath(this.k, paint);
        paint.setShader(null);
    }

    public final void e(Canvas canvas, dw3 dw3Var) {
        Paint paint = this.b;
        paint.setMaskFilter(null);
        int i = dw3Var.a;
        int i2 = dw3Var.b;
        int i3 = dw3Var.c;
        if (i == i3 && i2 == i) {
            paint.setShader(null);
            paint.setColor(w02.E0(1.0f, i));
        } else {
            LinearGradient linearGradient = this.R;
            if (linearGradient == null || i != this.S || i2 != this.T || i3 != this.U) {
                this.S = i;
                this.T = i2;
                this.U = i3;
                LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, new int[]{i, i2, i3}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
                this.R = linearGradient2;
                linearGradient = linearGradient2;
            }
            RectF rectF = this.o;
            o(linearGradient, rectF.top, rectF.height());
            paint.setShader(linearGradient);
            paint.setColor(-16777216);
            paint.setAlpha(255);
        }
        canvas.drawPath(this.k, paint);
        paint.setShader(null);
        paint.setAlpha(255);
    }

    public final void f(Canvas canvas, xw3 xw3Var, float f, float f2, float f3, int i, boolean z) {
        float f4 = f3 / 24.0f;
        Path path = this.m;
        path.reset();
        int iOrdinal = xw3Var.ordinal();
        Paint paint = this.c;
        if (iOrdinal == 0) {
            h(path, f, f4, f2, -4.6f, -7.2f, 7.4f, -4.6f, 7.2f);
        } else if (iOrdinal == 1) {
            g(path, f, f4, f2, -6.2f, -7.0f, -2.2f, 7.0f, 1.4f);
            g(path, f, f4, f2, 2.2f, -7.0f, 6.2f, 7.0f, 1.4f);
        } else if (iOrdinal == 2) {
            g(path, f, f4, f2, -6.6f, -6.0f, -4.4f, 6.0f, 1.1f);
            h(path, f, f4, f2, 6.2f, -6.2f, -2.8f, 6.2f, 6.2f);
        } else {
            if (iOrdinal != 3) {
                if (iOrdinal != 4) {
                    k91.d();
                    return;
                }
                float f5 = ((-5.8f) * f4) + f;
                float f6 = ((-7.6f) * f4) + f2;
                path.moveTo(f5, f6);
                float f7 = (5.8f * f4) + f;
                path.lineTo(f7, f6);
                float f8 = (8.6f * f4) + f;
                float f9 = ((-4.8f) * f4) + f2;
                path.quadTo(f8, f6, f8, f9);
                float f10 = (2.6000001f * f4) + f2;
                path.lineTo(f8, f10);
                float f11 = 5.4f * f4;
                float f12 = f2 + f11;
                path.quadTo(f8, f12, f7, f12);
                float f13 = 1.6f * f4;
                path.lineTo(f - f13, f12);
                float f14 = f - f11;
                path.lineTo(f14, (9.0f * f4) + f2);
                path.lineTo(f14, f12);
                path.lineTo(f5, f12);
                float f15 = ((-8.6f) * f4) + f;
                path.quadTo(f15, f12, f15, f10);
                path.lineTo(f15, f9);
                path.quadTo(f15, f6, f5, f6);
                path.close();
                float f16 = 4.6f * f4;
                float f17 = f - f16;
                float f18 = f2 - (3.2f * f4);
                path.moveTo(f17, f18);
                path.lineTo(f + f16, f18);
                float f19 = (0.8f * f4) + f2;
                path.moveTo(f17, f19);
                path.lineTo(f + f13, f19);
                paint.setShader(null);
                paint.setMaskFilter(null);
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStrokeJoin(Paint.Join.ROUND);
                paint.setStrokeWidth(f4 * 1.8f);
                paint.setColor(i);
                canvas.drawPath(path, paint);
                paint.setStrokeCap(Paint.Cap.BUTT);
                paint.setStrokeJoin(Paint.Join.MITER);
                return;
            }
            h(path, f, f4, f2, -6.2f, -6.2f, 2.8f, -6.2f, 6.2f);
            g(path, f, f4, f2, 4.4f, -6.0f, 6.6f, 6.0f, 1.1f);
        }
        paint.setShader(null);
        paint.setMaskFilter(null);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setColor(i);
        if (z) {
            paint.setStrokeWidth(f4 * 1.7f);
            canvas.drawPath(path, paint);
        } else {
            Paint paint2 = this.d;
            paint2.setColor(i);
            canvas.drawPath(path, paint2);
            paint.setStrokeWidth(f4 * 1.2f);
            canvas.drawPath(path, paint);
        }
        paint.setStrokeJoin(Paint.Join.MITER);
    }

    public final void i(float f) {
        if (this.c0 != f || this.Z == null) {
            this.c0 = f;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.Z = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, new int[]{w02.D0(0.34f * f), w02.D0(0.07f * f), w02.D0(0.19f * f)}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
            float f2 = 0.62f * f;
            this.a0 = new LinearGradient(0.0f, 0.0f, 1.0f, 1.0f, new int[]{w02.D0(f2), w02.D0(0.1f), w02.D0(0.08f), w02.D0(f * 0.36f)}, new float[]{0.0f, 0.38f, 0.66f, 1.0f}, tileMode);
            this.b0 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{0, w02.D0(f2), w02.D0(f2), 0}, new float[]{0.0f, 0.25f, 0.75f, 1.0f}, tileMode);
        }
    }

    public final String j(String str, float f) {
        int i = (int) f;
        TextPaint textPaint = this.i;
        float textSize = textPaint.getTextSize();
        Typeface typeface = textPaint.getTypeface();
        ww3[] ww3VarArr = this.h0;
        for (ww3 ww3Var : ww3VarArr) {
            if (ww3Var.b == i && ww3Var.c == textSize && ww3Var.d == typeface && tt3.o0(ww3Var.a, str)) {
                return ww3Var.e;
            }
        }
        float f2 = i;
        String string = textPaint.measureText(str) <= f2 ? str : TextUtils.ellipsize(str, textPaint, f2, TextUtils.TruncateAt.END).toString();
        int i2 = this.i0;
        ww3 ww3Var2 = ww3VarArr[i2];
        this.i0 = (i2 + 1) % ww3VarArr.length;
        ww3Var2.a = str;
        ww3Var2.b = i;
        ww3Var2.c = textSize;
        ww3Var2.d = typeface;
        string.getClass();
        ww3Var2.e = string;
        return string;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
    
        r11 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(Canvas canvas, String str, float f, float f2, float f3, float f4, float f5, int i, float f6, tw3 tw3Var, boolean z, uw3 uw3Var, boolean z2, boolean z3) {
        boolean z4;
        yw3 yw3Var;
        int iB0;
        if (f6 <= 0.003f || str.length() == 0) {
            return;
        }
        Typeface typeface = z3 ? this.C : this.B;
        TextPaint textPaint = this.i;
        textPaint.setTypeface(typeface);
        textPaint.setTextSize(f5);
        int length = str.length();
        int i2 = 0;
        while (true) {
            z4 = true;
            if (i2 >= length) {
                break;
            }
            byte directionality = Character.getDirectionality(str.charAt(i2));
            if (directionality == 1 || directionality == 2) {
                break;
            } else if (directionality == 0) {
                break;
            } else {
                i2++;
            }
        }
        boolean z5 = true;
        float fAscent = f4 - ((textPaint.ascent() + textPaint.descent()) / 2.0f);
        ew3 ew3Var = uw3Var.a;
        float f7 = tw3Var.J;
        float f8 = ew3Var.w;
        float f9 = this.a;
        float f10 = (8.0f * f9) + (f8 * f9);
        if (z2 && ew3Var.v && !z5 && !Float.isNaN(f7)) {
            float f11 = f10 / 2.0f;
            float f12 = f7 - f11;
            float f13 = 12.0f * f9;
            if (f12 > f13 + f2) {
                float f14 = f7 + f11;
                if (f14 < f3 - f13) {
                    float f15 = f12 - f2;
                    float textSize = textPaint.getTextSize();
                    yw3[] yw3VarArr = this.d0;
                    int length2 = yw3VarArr.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 < length2) {
                            yw3Var = yw3VarArr[i3];
                            boolean z6 = z4;
                            if (yw3Var.b == f15 && yw3Var.c == textSize && tt3.o0(yw3Var.a, str)) {
                                break;
                            }
                            i3++;
                            z4 = z6;
                        } else {
                            int i4 = this.e0;
                            yw3Var = yw3VarArr[i4];
                            this.e0 = (i4 + 1) % yw3VarArr.length;
                            if (textPaint.measureText(str) <= f15) {
                                iB0 = str.length();
                            } else {
                                int iB02 = rp8.b0(str, ' ', 0, 6);
                                int i5 = -1;
                                for (int i6 = 0; iB02 > 0 && textPaint.measureText(str, i6, iB02) <= f15; i6 = 0) {
                                    i5 = iB02;
                                    iB02 = rp8.b0(str, ' ', iB02 + 1, 4);
                                }
                                if (i5 < 0) {
                                    iB0 = rp8.b0(str, ' ', 0, 6);
                                    if (iB0 <= 0) {
                                        iB0 = str.length();
                                    }
                                } else {
                                    iB0 = i5;
                                }
                            }
                            int i7 = iB0;
                            while (i7 < str.length() && str.charAt(i7) == ' ') {
                                i7++;
                            }
                            yw3Var.a = str;
                            yw3Var.b = f15;
                            yw3Var.c = textSize;
                            yw3Var.d = iB0;
                            yw3Var.e = i7;
                        }
                    }
                    yw3 yw3Var2 = yw3Var;
                    n(canvas, str, 0, yw3Var2.d, f, f2, f12, fAscent, f4, f5, i, f6, tw3Var.I);
                    n(canvas, str, yw3Var2.e, str.length(), f - yw3Var2.e, f14, f3, fAscent, f4, f5, i, f6, tw3Var.I);
                    return;
                }
            }
        }
        float f16 = f3 - f2;
        float fMeasureText = textPaint.measureText(str);
        float length3 = f / str.length();
        float fQ = fMeasureText > f16 ? z5 ? (q(length3) * (fMeasureText - f16)) + (f3 - fMeasureText) : f2 - (q(length3) * (fMeasureText - f16)) : z ? wl1.B(f16, fMeasureText, 2.0f, f2) : z5 ? f3 - fMeasureText : f2;
        canvas.save();
        canvas.clipRect(f2, f4 - f5, f3, f4 + f5);
        r(canvas, str, 0, str.length(), f, fQ, fAscent, i, f6, tw3Var.I, z5);
        canvas.restore();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(Canvas canvas, String str, float f, float f2, float f3, float f4, int i, float f5, tw3 tw3Var, boolean z, boolean z2) {
        Typeface typeface = this.C;
        TextPaint textPaint = this.i;
        textPaint.setTypeface(typeface);
        textPaint.setTextSize(f4);
        textPaint.setShader(null);
        textPaint.setColor(w02.E0(f5, i));
        float f6 = f2 - f;
        float fMeasureText = textPaint.measureText(str);
        float fAscent = f3 - ((textPaint.ascent() + textPaint.descent()) / 2.0f);
        canvas.save();
        canvas.clipRect(f, f3 - f4, f2, f3 + f4);
        if (fMeasureText <= f6) {
            canvas.drawText(str, z2 ? wl1.B(f6, fMeasureText, 2.0f, f) : f, fAscent, textPaint);
        } else if (z) {
            if (tw3Var.e > tw3Var.F + 1200) {
                float f7 = this.a;
                float f8 = 32.0f * f7;
                float f9 = f - ((((r4 - r12) - 1200) * ((26.0f * f7) / 1000.0f)) % (fMeasureText + f8));
                canvas.drawText(str, f9, fAscent, textPaint);
                canvas.drawText(str, f9 + fMeasureText + f8, fAscent, textPaint);
            } else {
                canvas.drawText(j(str, f6), f, fAscent, textPaint);
            }
        }
        canvas.restore();
    }

    public final void n(Canvas canvas, String str, int i, int i2, float f, float f2, float f3, float f4, float f5, float f6, int i3, float f7, boolean z) {
        float fQ;
        if (i2 > i) {
            float f8 = f3 - f2;
            if (f8 < 1.0f) {
                return;
            }
            float f9 = i2 - i;
            float fA = v62.A(f, 0.0f, f9);
            float fMeasureText = this.i.measureText(str, i, i2);
            if (fMeasureText > f8) {
                fQ = f2 - (q(fA / f9) * (fMeasureText - f8));
            } else {
                fQ = f2;
            }
            canvas.save();
            canvas.clipRect(f2, f5 - f6, f3, f5 + f6);
            r(canvas, str, i, i2, fA, fQ, f4, i3, f7, z, false);
            canvas.restore();
        }
    }

    public final void o(LinearGradient linearGradient, float f, float f2) {
        float fMax = Math.max(1.0f, f2);
        Matrix matrix = this.A;
        matrix.setScale(1.0f, fMax);
        matrix.postTranslate(0.0f, f);
        linearGradient.setLocalMatrix(matrix);
    }

    public final void r(Canvas canvas, String str, int i, int i2, float f, float f2, float f3, int i3, float f4, boolean z, boolean z2) {
        float f5;
        if (i2 <= i) {
            return;
        }
        int iE0 = w02.E0(f4, i3);
        int iE02 = w02.E0(f4 * 0.5f, i3);
        int i4 = i2 - i;
        int iB = v62.B((int) f, 0, i4);
        int i5 = i + iB;
        TextPaint textPaint = this.i;
        float fA = (v62.A(f - iB, 0.0f, 1.0f) * (iB < i4 ? textPaint.measureText(str, i5, i5 + 1) : 0.0f)) + textPaint.measureText(str, i, i5);
        float fMeasureText = textPaint.measureText(str, i, i2);
        float f6 = (z ? 0.5f : 10.0f) * this.a;
        float f7 = z2 ? (f2 + fMeasureText) - fA : f2 + fA;
        if (f <= 0.0f) {
            f7 += z2 ? f6 : -f6;
        }
        if (f >= i4) {
            f7 += z2 ? -f6 : f6;
        }
        long j = (((iE0 << 32) | (iE02 & 4294967295L)) ^ (z2 ? 1L : 0L)) ^ (((long) f6) << 8);
        if (this.f0 == null || this.g0 != j) {
            f5 = f6;
            this.f0 = new LinearGradient(0.0f, 0.0f, f5, 0.0f, z2 ? iE02 : iE0, z2 ? iE0 : iE02, Shader.TileMode.CLAMP);
            this.g0 = j;
        } else {
            f5 = f6;
        }
        Matrix matrix = this.A;
        matrix.setTranslate(f7 - (f5 / 2.0f), 0.0f);
        LinearGradient linearGradient = this.f0;
        linearGradient.getClass();
        linearGradient.setLocalMatrix(matrix);
        textPaint.setColor(-1);
        textPaint.setShader(this.f0);
        canvas.drawText(str, i, i2, f2, f3, (Paint) textPaint);
        textPaint.setShader(null);
    }
}
