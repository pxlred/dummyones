package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ys9 {
    public final ct9 a;
    public final int b;
    public final int c;
    public final Resources d;
    public final ii e;
    public final y08 f;
    public final float g;
    public final int h;
    public final boolean i;
    public final boolean j;
    public final int k;
    public final int l;
    public final Paint m;
    public final Matrix n;
    public final Bitmap o;
    public final RadialGradient p;
    public final LinearGradient q;
    public final Object r;
    public Bitmap s;

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ys9(Context context, ct9 ct9Var, int i, int i2) {
        boolean z;
        boolean z2;
        Bitmap bitmapCreateBitmap;
        Object ws9Var;
        context.getClass();
        ct9Var.getClass();
        this.a = ct9Var;
        this.b = i;
        this.c = i2;
        this.d = context.getResources();
        this.e = new ii(context, (byte) 6);
        y08 y08Var = ct9Var.b;
        this.f = y08Var;
        this.g = Math.min(i, i2) / 1080.0f;
        Integer num = (Integer) i81.L0(ct9Var.f);
        int iIntValue = num != null ? num.intValue() : -12891526;
        this.h = iIntValue;
        ArrayList arrayList = ct9Var.g;
        if (arrayList.isEmpty()) {
            z = false;
            break;
        }
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                if (((ur9) obj).b < 0) {
                    z = false;
                    break;
                }
            }
        }
        z = true;
        this.i = z;
        if (y08Var.a == x08.Z) {
            int i4 = y08Var.f;
            z2 = ((((float) Color.blue(i4)) * 0.0722f) + ((((float) Color.green(i4)) * 0.7152f) + (((float) Color.red(i4)) * 0.2126f))) / 255.0f > 0.5f;
        }
        this.j = z2;
        int i5 = y08Var.g;
        this.k = i5 == 0 ? z2 ? -15461356 : -1 : i5;
        this.l = z2 ? -15461356 : -1;
        this.m = new Paint(3);
        this.n = new Matrix();
        Bitmap bitmap = ct9Var.e;
        if (bitmap != null) {
            Bitmap bitmapC = ii.c(bitmap);
            bitmapCreateBitmap = Bitmap.createBitmap(bitmapC.getWidth(), bitmapC.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            Paint paint = new Paint(2);
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(1.45f);
            paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
            canvas.drawBitmap(bitmapC, 0.0f, 0.0f, paint);
        } else {
            bitmapCreateBitmap = null;
        }
        this.o = bitmapCreateBitmap;
        int[] iArr = {y32.f0(0.07f, z2 ? -16777216 : -1), 0};
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.p = new RadialGradient(0.0f, 0.0f, 1.0f, iArr, (float[]) null, tileMode);
        this.q = new LinearGradient(-1.0f, 0.0f, 1.0f, 0.0f, iIntValue, y32.R(0.78f, iIntValue), tileMode);
        int iOrdinal = ct9Var.a.ordinal();
        if (iOrdinal == 0) {
            ws9Var = new ws9(this);
        } else if (iOrdinal == 1) {
            ws9Var = new xs9(this);
        } else {
            if (iOrdinal != 2) {
                k91.d();
                throw null;
            }
            ws9Var = new vs9(this);
        }
        this.r = ws9Var;
    }

    public static float g(float f) {
        float fA = v62.A(f, 0.0f, 1.0f);
        return yf9.i(2.0f, fA, 3.0f, fA * fA);
    }

    public static StaticLayout h(String str, TextPaint textPaint, int i, w08 w08Var, int i2, float f) {
        Layout.Alignment alignment;
        int iOrdinal = w08Var.ordinal();
        if (iOrdinal == 0) {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        } else if (iOrdinal == 1) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        } else {
            if (iOrdinal != 2) {
                k91.d();
                return null;
            }
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(str, 0, str.length(), textPaint, Math.max(1, i)).setAlignment(alignment).setLineSpacing(0.0f, f).setIncludePad(false).setMaxLines(i2).setEllipsize(i2 != Integer.MAX_VALUE ? TextUtils.TruncateAt.END : null).build();
        staticLayoutBuild.getClass();
        return staticLayoutBuild;
    }

    public final int a(float f) {
        int i = -1;
        if (!this.i) {
            return -1;
        }
        int size = this.a.g.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (((ur9) r5.g.get(i2)).b <= f) {
                i = i2;
            }
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:164:0x0c38  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0d3b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x098d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x09aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas, float f) {
        int i;
        Bitmap bitmap;
        Object obj;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        Object obj2;
        char c;
        float f7;
        float f8;
        xs9 xs9Var;
        ArrayList arrayList;
        float f9;
        float f10;
        float fG;
        float f11;
        float f12;
        float f13;
        float f14;
        int i2;
        float fExp;
        ArrayList arrayList2;
        int i3;
        float f15;
        Bitmap bitmap2;
        float f16;
        float f17;
        float f18;
        float fMin;
        Bitmap bitmap3;
        Paint paint;
        Canvas canvas2;
        Paint paint2;
        int iRgb;
        Bitmap bitmap4;
        Canvas canvas3;
        Canvas canvas4;
        ys9 ys9Var = this;
        canvas.getClass();
        float f19 = f / 1000.0f;
        int i4 = ys9Var.b;
        float f20 = i4;
        int i5 = ys9Var.c;
        float f21 = i5;
        y08 y08Var = ys9Var.f;
        x08 x08Var = y08Var.a;
        x08 x08Var2 = x08.Y;
        x08 x08Var3 = x08.h0;
        boolean z = x08Var == x08Var3 || x08Var == x08Var2;
        x08 x08Var4 = x08.Z;
        float f22 = 2.0f;
        boolean z2 = z;
        Paint paint3 = ys9Var.m;
        if (x08Var == x08Var4) {
            canvas.drawColor(y08Var.f);
            ys9Var.e(canvas, f19, f20, f21);
        } else {
            x08 x08Var5 = x08.i0;
            Matrix matrix = ys9Var.n;
            if (x08Var != x08Var5) {
                int i6 = ys9Var.h;
                if (z2) {
                    i = -16777216;
                    canvas.drawColor(Color.rgb(k75.m0(((Color.red(-16777216) - Color.red(i6)) * 0.6f) + Color.red(i6)), k75.m0(((Color.green(-16777216) - Color.green(i6)) * 0.6f) + Color.green(i6)), k75.m0(((Color.blue(-16777216) - Color.blue(i6)) * 0.6f) + Color.blue(i6))));
                    Bitmap bitmap5 = ys9Var.o;
                    if (bitmap5 != null) {
                        float f23 = f19 * 6.2831855f;
                        float fA = yf9.a((float) Math.sin(f23 / 17.0f), 0.06f, 1.24f, Math.max(f20 / bitmap5.getWidth(), f21 / bitmap5.getHeight()));
                        float fSin = ((float) Math.sin(f23 / 13.0f)) * 0.035f * f20;
                        float fSin2 = 0.025f * f21 * ((float) Math.sin((f23 / 19.0f) + 1.0f));
                        matrix.reset();
                        matrix.setScale(fA, fA);
                        matrix.postTranslate(((f20 - (bitmap5.getWidth() * fA)) / 2.0f) + fSin, ((f21 - (bitmap5.getHeight() * fA)) / 2.0f) + fSin2);
                        paint3.setAlpha(255);
                        canvas.drawBitmap(bitmap5, matrix, paint3);
                    }
                } else {
                    i = -16777216;
                    canvas.drawColor(Color.rgb(k75.m0(((Color.red(-16777216) - Color.red(i6)) * 0.6f) + Color.red(i6)), k75.m0(((Color.green(-16777216) - Color.green(i6)) * 0.6f) + Color.green(i6)), k75.m0(((Color.blue(-16777216) - Color.blue(i6)) * 0.6f) + Color.blue(i6))));
                }
                bitmap = ys9Var.s;
                Object obj3 = ys9Var.r;
                if (bitmap != null) {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i4, i5, Bitmap.Config.ARGB_8888);
                    Canvas canvas5 = new Canvas(bitmapCreateBitmap);
                    f3 = 0.62f;
                    f4 = 20.0f;
                    if (obj3 instanceof ws9) {
                        ws9 ws9Var = (ws9) obj3;
                        f5 = 18.0f;
                        ys9 ys9Var2 = ws9Var.c;
                        f6 = 8.0f;
                        int i7 = ys9Var2.c;
                        y08 y08Var2 = ys9Var2.f;
                        Paint paint4 = ys9Var2.m;
                        x08 x08Var6 = y08Var2.a;
                        if (x08Var6 == x08Var3 || x08Var6 == x08Var2) {
                            paint4.setColor(i);
                            paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, i7, Color.argb(90, 0, 0, 0), Color.argb(150, 0, 0, 0), Shader.TileMode.CLAMP));
                            canvas4 = canvas5;
                            canvas4.drawRect(0.0f, 0.0f, ys9Var2.b, i7, paint4);
                            paint4.setShader(null);
                        } else {
                            canvas4 = canvas5;
                        }
                        ii iiVar = ys9Var2.e;
                        fu2 fu2Var = ws9Var.a;
                        ct9 ct9Var = ys9Var2.a;
                        iiVar.h(canvas4, fu2Var, ct9Var.c, ct9Var.d, ct9Var.e, ys9Var2.h, ys9Var2.f, ys9Var2.k);
                        bitmap4 = bitmapCreateBitmap;
                        obj = obj3;
                        paint = paint3;
                        f2 = f19;
                    } else {
                        f5 = 18.0f;
                        f6 = 8.0f;
                        if (obj3 instanceof xs9) {
                            xs9 xs9Var2 = (xs9) obj3;
                            ys9 ys9Var3 = xs9Var2.l;
                            float f24 = xs9Var2.c;
                            float f25 = xs9Var2.f;
                            RectF rectF = xs9Var2.e;
                            RectF rectF2 = xs9Var2.b;
                            f2 = f19;
                            ct9 ct9Var2 = ys9Var3.a;
                            int i8 = ys9Var3.b;
                            y08 y08Var3 = ys9Var3.f;
                            int i9 = ys9Var3.k;
                            paint = paint3;
                            Paint paint5 = ys9Var3.m;
                            float f26 = ys9Var3.g;
                            float f27 = i8;
                            float f28 = ys9Var3.c;
                            x08 x08Var7 = y08Var3.a;
                            String str = y08Var3.c;
                            if (x08Var7 == x08Var3 || x08Var7 == x08Var2) {
                                paint5.setColor(-16777216);
                                paint5.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f28, Color.argb(90, 0, 0, 0), Color.argb(150, 0, 0, 0), Shader.TileMode.CLAMP));
                                canvas5.drawRect(0.0f, 0.0f, f27, f28, paint5);
                                canvas3 = canvas5;
                                paint5.setShader(null);
                            } else {
                                canvas3 = canvas5;
                            }
                            if (xs9Var2.a) {
                                float f29 = 56.0f * f26;
                                bitmap3 = bitmapCreateBitmap;
                                paint5.setColor(Color.argb(46, 255, 255, 255));
                                canvas3.drawRoundRect(rectF2, f29, f29, paint5);
                                paint5.setColor(-16777216);
                                float f30 = rectF2.top;
                                float fHeight = (rectF2.height() * 0.35f) + f30;
                                int iArgb = Color.argb(40, 255, 255, 255);
                                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                                paint5.setShader(new LinearGradient(0.0f, f30, 0.0f, fHeight, iArgb, 0, tileMode));
                                canvas3.drawRoundRect(rectF2, f29, f29, paint5);
                                paint5.setShader(null);
                                Paint paint6 = new Paint(1);
                                paint6.setStyle(Paint.Style.STROKE);
                                paint6.setStrokeWidth(2.2f * f26);
                                obj = obj3;
                                paint6.setShader(new LinearGradient(rectF2.left, rectF2.top, rectF2.right, rectF2.bottom, Color.argb(150, 255, 255, 255), Color.argb(30, 255, 255, 255), tileMode));
                                canvas3.drawRoundRect(rectF2, f29, f29, paint6);
                            } else {
                                bitmap3 = bitmapCreateBitmap;
                                obj = obj3;
                            }
                            ys9Var3.c(canvas3, rectF, 26.0f * f26);
                            float f31 = (32.0f * f26) + rectF.right;
                            float f32 = xs9Var2.d - f31;
                            TextPaint textPaintI = ys9Var3.i(str, Math.max(700, (int) y08Var3.d.Y), 46.0f * f26, i9);
                            String str2 = ct9Var2.c;
                            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                            canvas3.drawText(TextUtils.ellipsize(str2, textPaintI, f32, truncateAt).toString(), f31, rectF.centerY() - (8.0f * f26), textPaintI);
                            TextPaint textPaintI2 = ys9Var3.i(str, 400, 36.0f * f26, Color.argb(k75.m0(178.5f), Color.red(i9), Color.green(i9), Color.blue(i9)));
                            canvas3.drawText(TextUtils.ellipsize(ct9Var2.d, textPaintI2, f32, truncateAt).toString(), f31, (42.0f * f26) + rectF.centerY(), textPaintI2);
                            paint5.setColor(Color.argb(k75.m0(56.1f), Color.red(i9), Color.green(i9), Color.blue(i9)));
                            float f33 = f25 - (96.0f * f26);
                            Canvas canvas6 = canvas3;
                            canvas6.drawRect(xs9Var2.c, f33, xs9Var2.d, Math.max(1.0f, 2.0f * f26) + f33, paint5);
                            float f34 = 54.0f * ys9Var3.g;
                            ys9Var3.f(canvas6, xs9Var2.c, f25 - f34, f34, ys9Var3.k);
                            canvas6.drawText("Auvalys", (18.0f * f26) + f24 + f34, f25 - (14.0f * f26), ys9Var3.i("inter", 700, 38.0f * f26, i9));
                            canvas6.drawText("“", f24 - (12.0f * f26), (170.0f * f26) + xs9Var2.g, ys9Var3.i("playfair_display", 900, 260.0f * f26, Color.argb(k75.m0(45.9f), Color.red(i9), Color.green(i9), Color.blue(i9))));
                        } else {
                            bitmap3 = bitmapCreateBitmap;
                            paint = paint3;
                            f2 = f19;
                            if (obj3 instanceof vs9) {
                                vs9 vs9Var = (vs9) obj3;
                                float f35 = vs9Var.l;
                                float f36 = vs9Var.n;
                                float f37 = vs9Var.m;
                                RectF rectF3 = vs9Var.k;
                                float f38 = vs9Var.a;
                                ys9 ys9Var4 = vs9Var.u;
                                int i10 = ys9Var4.b;
                                y08 y08Var4 = ys9Var4.f;
                                boolean z3 = ys9Var4.j;
                                int i11 = ys9Var4.l;
                                Paint paint7 = ys9Var4.m;
                                float f39 = i10;
                                float f40 = ys9Var4.c;
                                x08 x08Var8 = y08Var4.a;
                                if (x08Var8 == x08Var3 || x08Var8 == x08Var2) {
                                    paint7.setColor(-16777216);
                                    paint7.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f40, Color.argb(150, 0, 0, 0), Color.argb(195, 0, 0, 0), Shader.TileMode.CLAMP));
                                    canvas5.drawRect(0.0f, 0.0f, f39, f40, paint7);
                                    canvas2 = canvas5;
                                    paint2 = paint7;
                                    paint2.setShader(null);
                                } else {
                                    paint2 = paint7;
                                    canvas2 = canvas5;
                                }
                                Path path = new Path();
                                path.addRoundRect(rectF3, f35, f35, Path.Direction.CW);
                                canvas2.save();
                                canvas2.clipOutPath(path);
                                Paint paint8 = new Paint(1);
                                paint8.setColor(Color.argb(z3 ? 50 : 110, 0, 0, 0));
                                obj = obj3;
                                paint8.setMaskFilter(new BlurMaskFilter(56.0f * f38, BlurMaskFilter.Blur.NORMAL));
                                float f41 = 22.0f * f38;
                                canvas2.drawRoundRect(new RectF(rectF3.left, f41 + rectF3.top, rectF3.right, f41 + rectF3.bottom), f35, f35, paint8);
                                canvas2.restore();
                                int i12 = z3 ? -16777216 : -1;
                                if (z3) {
                                    iRgb = -16777216;
                                } else {
                                    int i13 = ys9Var4.h;
                                    iRgb = Color.rgb(k75.m0(((Color.red(i13) - Color.red(-1)) * 0.18f) + Color.red(-1)), k75.m0(((Color.green(i13) - Color.green(-1)) * 0.18f) + Color.green(-1)), k75.m0(((Color.blue(i13) - Color.blue(-1)) * 0.18f) + Color.blue(-1)));
                                }
                                paint2.setColor(-16777216);
                                float f42 = rectF3.top;
                                float f43 = rectF3.bottom;
                                int iF0 = y32.f0(z3 ? 0.07f : 0.36f, iRgb);
                                int iF02 = y32.f0(z3 ? 0.04f : 0.27f, iRgb);
                                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                                paint2.setShader(new LinearGradient(0.0f, f42, 0.0f, f43, iF0, iF02, tileMode2));
                                canvas2.drawPath(path, paint2);
                                paint2.setShader(null);
                                Paint paint9 = new Paint(1);
                                Paint.Style style = Paint.Style.STROKE;
                                paint9.setStyle(style);
                                paint9.setStrokeWidth(2.4f * f38);
                                paint9.setShader(new LinearGradient(rectF3.left, rectF3.top, rectF3.right, rectF3.bottom, y32.f0(0.5f, i12), y32.f0(0.08f, i12), tileMode2));
                                canvas2.drawPath(path, paint9);
                                ys9Var4.c(canvas2, vs9Var.o, 26.0f * f38);
                                float f44 = 42.0f * f38;
                                TextPaint textPaintI3 = ys9Var4.i(y08Var4.c, 700, f44, ys9Var4.k);
                                String str3 = ys9Var4.a.c;
                                float f45 = (f36 - f37) - (92.0f * f38);
                                TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
                                canvas2.drawText(TextUtils.ellipsize(str3, textPaintI3, f45, truncateAt2).toString(), f37, rectF3.top + vs9Var.c, textPaintI3);
                                TextPaint textPaintI4 = ys9Var4.i(y08Var4.c, 500, f44, y32.f0(0.55f, ys9Var4.k));
                                canvas2.drawText(TextUtils.ellipsize(ys9Var4.a.d, textPaintI4, f45, truncateAt2).toString(), f37, rectF3.top + vs9Var.d, textPaintI4);
                                float f46 = rectF3.top + vs9Var.h;
                                float fCenterX = rectF3.centerX();
                                Paint paint10 = new Paint(1);
                                paint10.setColor(i11);
                                paint10.setStyle(Paint.Style.FILL_AND_STROKE);
                                paint10.setStrokeJoin(Paint.Join.ROUND);
                                float f47 = 7.0f * f38;
                                paint10.setStrokeWidth(f47);
                                float f48 = (20.0f * f38) / 2.0f;
                                float f49 = fCenterX - f48;
                                float f50 = (82.0f * f38) / 2.0f;
                                float f51 = f46 - f50;
                                float f52 = f46 + f50;
                                canvas2.drawRoundRect(new RectF(f49 - f41, f51, f49, f52), f47, f47, paint10);
                                float f53 = fCenterX + f48;
                                canvas2.drawRoundRect(new RectF(f53, f51, f53 + f41, f52), f47, f47, paint10);
                                paint10.setColor(y32.f0(0.6f, i11));
                                float f54 = 176.0f * f38;
                                canvas2.drawPath(vs9Var.c(fCenterX - f54, f46, false), paint10);
                                paint10.setColor(i11);
                                canvas2.drawPath(vs9Var.c(f54 + fCenterX, f46, true), paint10);
                                float f55 = rectF3.top + vs9Var.i;
                                float f56 = 70.0f * f38;
                                RectF rectF4 = new RectF(f56 + f37, f55 - f47, f36 - f56, f47 + f55);
                                paint2.setColor(y32.f0(0.32f, i11));
                                canvas2.drawRoundRect(rectF4, f47, f47, paint2);
                                paint2.setColor(y32.f0(0.78f, i11));
                                float f57 = rectF4.left;
                                canvas2.drawRoundRect(new RectF(f57, rectF4.top, (rectF4.width() * 0.62f) + f57, rectF4.bottom), f47, f47, paint2);
                                float f58 = 14.0f * f38;
                                Canvas canvas7 = canvas2;
                                vs9Var.b(canvas7, f58 + f37, f55, 0, y32.f0(0.55f, i11));
                                vs9Var.b(canvas7, f36 - (52.0f * f38), f55, 3, y32.f0(0.55f, i11));
                                float f59 = rectF3.top + vs9Var.j;
                                TextPaint textPaintI5 = ys9Var4.i("inter", 600, 34.0f * f38, i11);
                                float f60 = 40.0f * f38;
                                float fMeasureText = ((64.0f * f38) + ((f58 + f60) + textPaintI5.measureText("Auvalys"))) / 2.0f;
                                RectF rectF5 = new RectF(fCenterX - fMeasureText, f59 - f44, fCenterX + fMeasureText, f44 + f59);
                                paint2.setColor(y32.f0(0.13f, i11));
                                canvas7.drawRoundRect(rectF5, f44, f44, paint2);
                                ys9 ys9Var5 = vs9Var.u;
                                float f61 = 32.0f * f38;
                                ys9Var5.f(canvas7, f61 + rectF5.left, f59 - (f60 / 2.0f), f60, ys9Var5.l);
                                canvas7.drawText("Auvalys", f61 + rectF5.left + f60 + f58, (12.0f * f38) + f59, textPaintI5);
                                float f62 = (54.0f * f38) + rectF3.right;
                                float fCenterY = rectF3.centerY() - (60.0f * f38);
                                float f63 = 150.0f * f38;
                                float f64 = fCenterY - f63;
                                int iF03 = y32.f0(0.55f, i11);
                                Path path2 = new Path();
                                float f65 = (0.42f * f60) + f64;
                                path2.moveTo(f62, f65);
                                float f66 = f60 * 0.62f;
                                float f67 = 0.58f * f60;
                                float f68 = f64 - (f60 * 0.5f);
                                float f69 = f60 * 0.26f;
                                float f70 = f64 - (f60 * 0.46f);
                                path2.cubicTo(f62 - f66, f64, f62 - f67, f68, f62 - f69, f70);
                                float f71 = 0.1f * f60;
                                float f72 = f64 - (0.44f * f60);
                                float f73 = f64 - (f60 * 0.3f);
                                path2.cubicTo(f62 - f71, f72, f62, f73, f62, f64 - (f60 * 0.22f));
                                path2.cubicTo(f62, f73, f62 + f71, f72, f62 + f69, f70);
                                path2.cubicTo(f62 + f67, f68, f62 + f66, f64, f62, f65);
                                path2.close();
                                paint2.setColor(iF03);
                                canvas7.drawPath(path2, paint2);
                                float f74 = 44.0f * f38;
                                Paint paint11 = ys9Var4.m;
                                paint11.setColor(i11);
                                float f75 = f74 * 0.2f;
                                float f76 = f62 - (0.26f * f74);
                                float f77 = (0.3f * f74) + f62;
                                float f78 = (0.34f * f74) + fCenterY;
                                float f79 = (0.24f * f74) + fCenterY;
                                canvas7.save();
                                canvas7.rotate(-20.0f, f76, f78);
                                float f80 = 1.25f * f75;
                                canvas7.drawOval(new RectF(f76 - f80, f78 - f75, f76 + f80, f78 + f75), paint11);
                                canvas7.restore();
                                canvas7.save();
                                canvas7.rotate(-20.0f, f77, f79);
                                canvas7.drawOval(new RectF(f77 - f80, f79 - f75, f77 + f80, f79 + f75), paint11);
                                canvas7.restore();
                                float f81 = 0.09f * f74;
                                float f82 = f75 * 1.05f;
                                float f83 = f76 + f82;
                                float f84 = f77 + f82;
                                float f85 = f83 - f81;
                                float f86 = fCenterY - (f74 * 0.38f);
                                canvas7.drawRect(f85, f86, f83, f78, paint11);
                                canvas7.drawRect(f84 - f81, fCenterY - (0.48f * f74), f84, f79, paint11);
                                Path path3 = new Path();
                                path3.moveTo(f85, f86);
                                path3.lineTo(f84, fCenterY - (f74 * 0.5f));
                                path3.lineTo(f84, fCenterY - (f74 * 0.32f));
                                path3.lineTo(f85, fCenterY - f75);
                                path3.close();
                                canvas7.drawPath(path3, paint11);
                                float f87 = f63 + fCenterY;
                                int iF04 = y32.f0(0.55f, i11);
                                paint2.setColor(iF04);
                                float f88 = f74 * 0.08f;
                                float f89 = f87 - f88;
                                canvas7.drawCircle(f62, f89, f81, paint2);
                                Paint paint12 = new Paint(1);
                                paint12.setColor(iF04);
                                paint12.setStyle(style);
                                paint12.setStrokeCap(Paint.Cap.ROUND);
                                paint12.setStrokeWidth(0.085f * f74);
                                for (int i14 = 1; i14 < 3; i14++) {
                                    float fA2 = yf9.a(i14, 0.15f, 0.2f, f74);
                                    RectF rectF6 = new RectF(f62 - fA2, f89 - fA2, f62 + fA2, fA2 + f89);
                                    canvas7.drawArc(rectF6, 140.0f, 80.0f, false, paint12);
                                    canvas7.drawArc(rectF6, -40.0f, 80.0f, false, paint12);
                                }
                                canvas7.drawLine(f62, f87 + f88, f62, (f74 * 0.46f) + f87, paint12);
                            } else {
                                obj = obj3;
                            }
                        }
                        ys9Var = this;
                        bitmap4 = bitmap3;
                    }
                    ys9Var.s = bitmap4;
                    bitmap4.getClass();
                    bitmap = bitmap4;
                    paint3 = paint;
                } else {
                    obj = obj3;
                    f2 = f19;
                    f3 = 0.62f;
                    f4 = 20.0f;
                    f5 = 18.0f;
                    f6 = 8.0f;
                }
                paint3.setAlpha(255);
                Canvas canvas8 = canvas;
                canvas8.drawBitmap(bitmap, 0.0f, 0.0f, paint3);
                obj2 = obj;
                if (obj2 instanceof ws9) {
                    if (obj2 instanceof xs9) {
                        xs9 xs9Var3 = (xs9) obj2;
                        ArrayList arrayList3 = xs9Var3.i;
                        TextPaint textPaint = xs9Var3.h;
                        ys9 ys9Var6 = xs9Var3.l;
                        int iA = ys9Var6.a(f);
                        int i15 = ys9Var6.k;
                        float f90 = iA >= 0 ? ((ur9) ys9Var6.a.g.get(iA)).b : 0.0f;
                        int size = arrayList3.size();
                        int i16 = 0;
                        while (i16 < size) {
                            ur9 ur9Var = (ur9) ys9Var6.a.g.get(i16);
                            StaticLayout staticLayout = (StaticLayout) arrayList3.get(i16);
                            if (ys9Var6.i) {
                                c = 0;
                                f7 = 255.0f;
                                f8 = (f - (ur9Var.b - 300.0f)) / 350.0f;
                            } else {
                                c = 0;
                                f7 = 255.0f;
                                f8 = f / 400.0f;
                            }
                            float fG2 = g(f8);
                            if (fG2 > 0.0f) {
                                if (!ys9Var6.i) {
                                    arrayList = arrayList3;
                                    f9 = fG2;
                                    fG = 1.0f;
                                } else if (i16 == iA) {
                                    arrayList = arrayList3;
                                    f9 = fG2;
                                    fG = (g((f - ur9Var.b) / 200.0f) * f3) + 0.38f;
                                } else {
                                    arrayList = arrayList3;
                                    f9 = fG2;
                                    if (i16 == iA - 1) {
                                        f10 = 1.0f;
                                        fG = 1.0f - (g((f - f90) / 200.0f) * f3);
                                    } else {
                                        f10 = 1.0f;
                                        fG = 0.38f;
                                    }
                                    canvas8.save();
                                    f11 = fG;
                                    canvas8.translate(xs9Var3.c, ((f10 - f9) * xs9Var3.k) + xs9Var3.j[i16]);
                                    if (i16 == iA || ur9Var.d.isEmpty()) {
                                        xs9Var = xs9Var3;
                                        textPaint.setColor(Color.argb(k75.m0(f11 * f9 * f7), Color.red(i15), Color.green(i15), Color.blue(i15)));
                                        staticLayout.draw(canvas8);
                                    } else {
                                        xs9Var = xs9Var3;
                                        textPaint.setColor(Color.argb(k75.m0(f9 * 0.38f * f7), Color.red(i15), Color.green(i15), Color.blue(i15)));
                                        staticLayout.draw(canvas8);
                                        textPaint.setColor(Color.argb(k75.m0(f9 * f7), Color.red(i15), Color.green(i15), Color.blue(i15)));
                                        ys9Var6.d(canvas8, staticLayout, ur9Var, f);
                                    }
                                    canvas8.restore();
                                }
                                f10 = 1.0f;
                                canvas8.save();
                                f11 = fG;
                                canvas8.translate(xs9Var3.c, ((f10 - f9) * xs9Var3.k) + xs9Var3.j[i16]);
                                if (i16 == iA) {
                                    xs9Var = xs9Var3;
                                    textPaint.setColor(Color.argb(k75.m0(f11 * f9 * f7), Color.red(i15), Color.green(i15), Color.blue(i15)));
                                    staticLayout.draw(canvas8);
                                    canvas8.restore();
                                }
                            } else {
                                xs9Var = xs9Var3;
                                arrayList = arrayList3;
                            }
                            i16++;
                            arrayList3 = arrayList;
                            xs9Var3 = xs9Var;
                        }
                        return;
                    }
                    if (obj2 instanceof vs9) {
                        vs9 vs9Var2 = (vs9) obj2;
                        List list = vs9Var2.r;
                        float[] fArr = vs9Var2.s;
                        TextPaint textPaint2 = vs9Var2.p;
                        float f91 = vs9Var2.n;
                        float f92 = vs9Var2.m;
                        RectF rectF7 = vs9Var2.k;
                        RectF rectF8 = vs9Var2.t;
                        float f93 = vs9Var2.a;
                        ys9 ys9Var7 = vs9Var2.u;
                        int i17 = ys9Var7.l;
                        Paint paint13 = ys9Var7.m;
                        ct9 ct9Var3 = ys9Var7.a;
                        long jC = ct9Var3.h + v62.C((long) f, 0L, ct9Var3.i);
                        long j = ct9Var3.j;
                        if (j <= 0) {
                            j = ct9Var3.h + ct9Var3.i;
                        }
                        float fA3 = v62.A(jC / j, 0.0f, 1.0f);
                        float f94 = rectF7.top + vs9Var2.f;
                        float f95 = f6 * f93;
                        long j2 = j;
                        rectF8.set(f92, f94 - f95, f91, f94 + f95);
                        paint13.setColor(Color.argb(k75.m0(71.4f), Color.red(i17), Color.green(i17), Color.blue(i17)));
                        canvas8.drawRoundRect(rectF8, f95, f95, paint13);
                        rectF8.right = Math.max(16.0f * f93, (f91 - f92) * fA3) + f92;
                        paint13.setColor(Color.argb(k75.m0(216.75f), Color.red(i17), Color.green(i17), Color.blue(i17)));
                        canvas8.drawRoundRect(rectF8, f95, f95, paint13);
                        float f96 = rectF7.top + vs9Var2.g;
                        canvas8.drawText(kl8.i(jC), f92, f96, textPaint2);
                        long j3 = j2 - jC;
                        if (j3 < 0) {
                            j3 = 0;
                        }
                        String strConcat = "−".concat(kl8.i(j3));
                        canvas8.drawText(strConcat, f91 - textPaint2.measureText(strConcat), f96, textPaint2);
                        float f97 = f91 - (14.0f * f93);
                        float f98 = rectF7.top + vs9Var2.c + f95;
                        float f99 = 5.0f * f93;
                        float f100 = f93 * 4.5f;
                        paint13.setColor(i17);
                        int length = fArr.length;
                        int i18 = 0;
                        while (i18 < length) {
                            float f101 = i18;
                            float f102 = f100;
                            int i19 = length;
                            float length2 = f97 - ((f99 + f102) * (fArr.length - i18));
                            float fMax = Math.max(f99, ((26.0f * f93) * fArr[i18]) * ((Math.abs((float) Math.sin((((f101 * 0.9f) + 5.2f) * f2) + (1.7f * f101))) * 0.55f) + 0.45f)) / 2.0f;
                            float f103 = f98;
                            rectF8.set(length2, f98 - fMax, length2 + f99, f103 + fMax);
                            float f104 = f99 / 2.0f;
                            canvas8.drawRoundRect(rectF8, f104, f104, paint13);
                            i18++;
                            f100 = f102;
                            length = i19;
                            f98 = f103;
                        }
                        if (list.isEmpty()) {
                            return;
                        }
                        float f105 = vs9Var2.e + rectF7.top;
                        if (ys9Var7.i) {
                            int iA2 = ys9Var7.a(f);
                            int i20 = iA2 < 0 ? 0 : iA2;
                            float fG3 = iA2 <= 0 ? 1.0f : g((iA2 < 0 ? 0.0f : f - ((ur9) ct9Var3.g.get(iA2)).b) / 250.0f);
                            if (iA2 > 0 && fG3 < 1.0f) {
                                vs9Var2.a(canvas8, iA2 - 1, f105, 1.0f - fG3, f, true);
                            }
                            vs9Var2.a(canvas, i20, f105 + ((1.0f - fG3) * f5 * f93), fG3, f, iA2 >= 0);
                            return;
                        }
                        TextPaint textPaint3 = vs9Var2.q;
                        int i21 = ys9Var7.k;
                        textPaint3.setColor(Color.argb(k75.m0(g(f / 400.0f) * 255.0f), Color.red(i21), Color.green(i21), Color.blue(i21)));
                        canvas8.save();
                        canvas8.translate(f92, f105);
                        ((StaticLayout) list.get(0)).draw(canvas8);
                        canvas8.restore();
                        return;
                    }
                    return;
                }
                cv2 cv2Var = ((ws9) obj2).b;
                float f106 = cv2Var.x;
                RectF rectF9 = cv2Var.t;
                RectF rectF10 = cv2Var.c;
                ArrayList arrayList4 = cv2Var.n;
                ps3 ps3Var = cv2Var.b;
                float[] fArr2 = cv2Var.i;
                Bitmap bitmap6 = cv2Var.y;
                ArrayList arrayList5 = cv2Var.a;
                if (arrayList5.isEmpty()) {
                    return;
                }
                boolean zIsEmpty = ps3Var.isEmpty();
                int i22 = ps3Var.X;
                if (zIsEmpty) {
                    return;
                }
                arrayList4.getClass();
                wu2 wu2Var = (wu2) i81.L0(arrayList4);
                int i23 = wu2Var != null ? wu2Var.b : 0;
                int size2 = arrayList4.size();
                int i24 = 0;
                while (i24 < size2) {
                    Object obj4 = arrayList4.get(i24);
                    i24++;
                    wu2 wu2Var2 = (wu2) obj4;
                    if (wu2Var2.a <= f) {
                        i23 = wu2Var2.b;
                    }
                }
                int i25 = i22 + i23;
                float f107 = i22;
                if (arrayList4.isEmpty()) {
                    f12 = 0.0f;
                } else {
                    float f108 = ((wu2) arrayList4.get(0)).b;
                    int size3 = arrayList4.size();
                    f12 = f108;
                    int i26 = 1;
                    while (i26 < size3) {
                        wu2 wu2Var3 = (wu2) arrayList4.get(i26);
                        float[] fArr3 = fArr2;
                        float f109 = wu2Var3.b - ((wu2) arrayList4.get(i26 - 1)).b;
                        float fA4 = um2.a(f, wu2Var3.a, 380.0f, 0.0f, 1.0f);
                        f12 = ((3.0f - (fA4 * 2.0f)) * fA4 * fA4 * f109) + f12;
                        i26++;
                        fArr2 = fArr3;
                        i25 = i25;
                        f107 = f107;
                    }
                }
                float[] fArr4 = fArr2;
                int i27 = i25;
                float f110 = 3.0f;
                float f111 = f107 + f12;
                cv2Var.C++;
                bitmap6.eraseColor(0);
                canvas8.save();
                canvas8.clipRect(rectF10);
                int size4 = arrayList5.size();
                int i28 = 0;
                while (i28 < size4) {
                    float f112 = fArr4[i28] - fArr4[i27];
                    float f113 = cv2Var.j;
                    float fMin2 = f - ((f112 <= 0.0f || f113 <= 0.0f) ? 0.0f : Math.min(200.0f, (f112 / (f113 * 1.9f)) * f4));
                    if (arrayList4.isEmpty()) {
                        f13 = 0.0f;
                    } else {
                        float f114 = fArr4[((wu2) arrayList4.get(0)).b + i22];
                        int size5 = arrayList4.size();
                        float f115 = f114;
                        int i29 = 1;
                        while (i29 < size5) {
                            int i30 = size5;
                            wu2 wu2Var4 = (wu2) arrayList4.get(i29);
                            Bitmap bitmap7 = bitmap6;
                            float f116 = fArr4[wu2Var4.b + i22] - fArr4[((wu2) arrayList4.get(i29 - 1)).b + i22];
                            if (f116 == 0.0f) {
                                f14 = f111;
                                i2 = size4;
                            } else {
                                float f117 = (fMin2 - wu2Var4.a) / 1000.0f;
                                if (f117 <= 0.0f) {
                                    f14 = f111;
                                    i2 = size4;
                                    fExp = 0.0f;
                                } else {
                                    f14 = f111;
                                    i2 = size4;
                                    fExp = 1.0f - (((f117 * 9.0f) + 1.0f) * ((float) Math.exp(-r1)));
                                }
                                f115 = (f116 * fExp) + f115;
                            }
                            i29++;
                            bitmap6 = bitmap7;
                            size5 = i30;
                            f111 = f14;
                            size4 = i2;
                        }
                        f13 = f115;
                    }
                    Bitmap bitmap8 = bitmap6;
                    float f118 = f111;
                    int i31 = size4;
                    Float fH = cv2Var.h(f13, i28);
                    if (fH != null) {
                        float fFloatValue = fH.floatValue();
                        ur9 ur9Var2 = (ur9) arrayList5.get(i28);
                        if (i28 > ps3Var.Y || i22 > i28) {
                            f16 = fFloatValue;
                            arrayList2 = arrayList5;
                            i3 = i22;
                            f15 = f110;
                            f17 = 0.0f;
                        } else {
                            long j4 = ur9Var2.b;
                            f16 = fFloatValue;
                            ArrayList arrayList6 = arrayList5;
                            long j5 = ur9Var2.c;
                            if (j4 < 0) {
                                arrayList2 = arrayList6;
                                i3 = i22;
                                f15 = f110;
                                fMin = 0.0f;
                            } else {
                                arrayList2 = arrayList6;
                                i3 = i22;
                                float fA5 = um2.a(f, j4, 200.0f, 0.0f, 1.0f);
                                float f119 = f22;
                                f15 = f110;
                                float fI = yf9.i(f119, fA5, f15, fA5 * fA5);
                                if (j5 > j4) {
                                    float fA6 = um2.a(f, j5, 320.0f, 0.0f, 1.0f);
                                    f18 = 1.0f - ((f15 - (fA6 * f119)) * (fA6 * fA6));
                                } else {
                                    f18 = 1.0f;
                                }
                                fMin = Math.min(fI, f18);
                            }
                            f17 = fMin;
                        }
                        Float fValueOf = (f17 <= 0.0f || ur9Var2.d.isEmpty() || !cv2Var.g(i28)) ? null : Float.valueOf(cv2Var.a(f, i28));
                        canvas8 = canvas;
                        bitmap2 = bitmap8;
                        cv2Var.d(canvas8, i28, f16, Math.abs(i28 - f118), f17, fValueOf);
                    } else {
                        canvas8 = canvas;
                        arrayList2 = arrayList5;
                        i3 = i22;
                        f15 = f110;
                        bitmap2 = bitmap8;
                    }
                    i28++;
                    bitmap6 = bitmap2;
                    f110 = f15;
                    arrayList5 = arrayList2;
                    i22 = i3;
                    f111 = f118;
                    size4 = i31;
                    f22 = 2.0f;
                }
                long jNanoTime = System.nanoTime();
                cv2Var.z.drawRect(0.0f, 0.0f, r8.getWidth(), r8.getHeight(), cv2Var.A);
                float f120 = rectF10.left;
                rectF9.set(f120, rectF10.top, (r8.getWidth() * f106) + f120, (r8.getHeight() * f106) + rectF10.top);
                canvas8.drawBitmap(bitmap6, (Rect) null, rectF9, cv2Var.B);
                cv2Var.G = (System.nanoTime() - jNanoTime) + cv2Var.G;
                canvas8.restore();
                return;
            }
            float fSin3 = (((float) Math.sin((f19 * 6.2831855f) / 16.0f)) * 14.0f) + 35.0f;
            float fMax2 = Math.max(f20, f21) * 0.75f;
            matrix.reset();
            matrix.setScale(fMax2, fMax2);
            matrix.postRotate(fSin3);
            matrix.postTranslate(f20 / 2.0f, f21 / 2.0f);
            LinearGradient linearGradient = ys9Var.q;
            linearGradient.setLocalMatrix(matrix);
            paint3.setColor(-16777216);
            paint3.setShader(linearGradient);
            canvas.drawRect(0.0f, 0.0f, f20, f21, paint3);
            paint3.setShader(null);
            ys9Var.e(canvas, f19, f20, f21);
        }
        i = -16777216;
        bitmap = ys9Var.s;
        Object obj32 = ys9Var.r;
        if (bitmap != null) {
        }
        paint3.setAlpha(255);
        Canvas canvas82 = canvas;
        canvas82.drawBitmap(bitmap, 0.0f, 0.0f, paint3);
        obj2 = obj;
        if (obj2 instanceof ws9) {
        }
    }

    public final void c(Canvas canvas, RectF rectF, float f) {
        Bitmap bitmap = this.a.e;
        Paint paint = this.m;
        if (bitmap == null) {
            paint.setColor(this.h);
            canvas.drawRoundRect(rectF, f, f, paint);
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        float fMax = Math.max(rectF.width() / bitmap.getWidth(), rectF.height() / bitmap.getHeight());
        Matrix matrix = new Matrix();
        matrix.setScale(fMax, fMax);
        matrix.postTranslate(((rectF.width() - (bitmap.getWidth() * fMax)) / 2.0f) + rectF.left, ((rectF.height() - (bitmap.getHeight() * fMax)) / 2.0f) + rectF.top);
        bitmapShader.setLocalMatrix(matrix);
        paint.setColor(-16777216);
        paint.setShader(bitmapShader);
        canvas.drawRoundRect(rectF, f, f, paint);
        paint.setShader(null);
    }

    public final void d(Canvas canvas, StaticLayout staticLayout, ur9 ur9Var, float f) {
        float fMeasureText;
        int i = -1;
        int i2 = -1;
        float fA = 0.0f;
        for (tt9 tt9Var : ur9Var.d) {
            long j = tt9Var.c;
            float f2 = j;
            if (f2 > f) {
                break;
            }
            i = tt9Var.a;
            i2 = tt9Var.b;
            fA = tt9Var.d > j ? v62.A((f - f2) / (r3 - j), 0.0f, 1.0f) : 1.0f;
        }
        if (i < 0) {
            return;
        }
        int length = staticLayout.getText().length();
        int iB = v62.B(i, 0, length);
        int iB2 = v62.B(i2, iB, length);
        int lineForOffset = staticLayout.getLineForOffset(iB);
        if (staticLayout.getParagraphDirection(lineForOffset) != 1) {
            staticLayout.draw(canvas);
            return;
        }
        float primaryHorizontal = staticLayout.getPrimaryHorizontal(iB);
        if (iB2 > iB) {
            int i3 = iB2 - 1;
            fMeasureText = staticLayout.getPaint().measureText(staticLayout.getText(), i3, iB2) + staticLayout.getPrimaryHorizontal(i3);
        } else {
            fMeasureText = primaryHorizontal;
        }
        float fB = wl1.b(fMeasureText, primaryHorizontal, fA, primaryHorizontal);
        int i4 = this.b;
        if (lineForOffset > 0) {
            canvas.save();
            float f3 = i4;
            canvas.clipRect(-f3, -this.c, f3 * 2.0f, staticLayout.getLineTop(lineForOffset));
            staticLayout.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.clipRect(-i4, staticLayout.getLineTop(lineForOffset), fB, staticLayout.getLineBottom(lineForOffset));
        staticLayout.draw(canvas);
        canvas.restore();
    }

    public final void e(Canvas canvas, float f, float f2, float f3) {
        float f4 = 0.9f * f2;
        Matrix matrix = this.n;
        matrix.reset();
        matrix.setScale(f4, f4);
        float f5 = f * 6.2831855f;
        matrix.postTranslate(yf9.a((float) Math.sin(f5 / 15.0f), 0.25f, 0.5f, f2), yf9.a((float) Math.sin((f5 / 21.0f) + 0.7f), 0.18f, 0.42f, f3));
        RadialGradient radialGradient = this.p;
        radialGradient.setLocalMatrix(matrix);
        Paint paint = this.m;
        paint.setColor(-16777216);
        paint.setShader(radialGradient);
        canvas.drawRect(0.0f, 0.0f, f2, f3, paint);
        paint.setShader(null);
    }

    public final void f(Canvas canvas, float f, float f2, float f3, int i) throws Resources.NotFoundException {
        int i2 = ig7.a;
        Drawable drawable = this.d.getDrawable(R.drawable.ic_notification, null);
        if (drawable == null) {
            return;
        }
        drawable.setBounds(k75.m0(f), k75.m0(f2), k75.m0(f + f3), k75.m0(f2 + f3));
        drawable.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        drawable.draw(canvas);
    }

    public final TextPaint i(String str, int i, float f, int i2) {
        TextPaint textPaint = new TextPaint(1);
        this.e.b(textPaint, str, i);
        textPaint.setTextSize(f);
        textPaint.setColor(i2);
        return textPaint;
    }
}
