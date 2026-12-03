package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.BlurMaskFilter;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.HashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class su0 {
    public static final Camera a = new Camera();
    public static final HashMap b = new HashMap();

    public static String a(int i) {
        if (i < 0) {
            i = 0;
        }
        return String.format("%d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i / 60), Integer.valueOf(i % 60)}, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0312  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap b(tr6 tr6Var, Bitmap bitmap, int i, c53 c53Var, float f, qu0 qu0Var, o84 o84Var) {
        float f2;
        float f3;
        int iIntValue;
        c53Var.getClass();
        qu0Var.getClass();
        Typeface typeface = qu0Var.b;
        int iB = u06.b(f, 440.0f, 8);
        int iB2 = u06.b(f, 660.0f, 8);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iB, iB2, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.scale(iB / 440.0f, iB2 / 660.0f);
        float fI = i(c53Var);
        RectF rectF = new RectF(0.0f, 0.0f, 440.0f, 660.0f);
        canvas.save();
        Path path = new Path();
        path.addRoundRect(rectF, fI, fI, Path.Direction.CW);
        canvas.clipPath(path);
        Paint paint = new Paint(1);
        x33 x33Var = x33.a;
        paint.setShader(new RadialGradient(220.0f, 250.0f, 380.0f, x33.r(0.24f, i), x33.r(0.0f, i), Shader.TileMode.CLAMP));
        canvas.drawCircle(220.0f, 250.0f, 380.0f, paint);
        canvas.restore();
        int iR = x33.r(0.38f, -16777216);
        TextPaint textPaint = new TextPaint(129);
        o84Var.l(canvas, new RectF(44.0f, 30.0f, 72.0f, 58.0f));
        textPaint.setTypeface(qu0Var.c);
        textPaint.setTextSize(19.0f);
        textPaint.setColor(-3946028);
        textPaint.setShadowLayer(2.5f, 0.0f, 1.0f, iR);
        canvas.drawText("Auvalys", 80.0f, 51.0f, textPaint);
        Paint paint2 = new Paint(1);
        paint2.setColor(x33.r(0.85f, -3946028));
        for (int i2 = 0; i2 < 3; i2++) {
            canvas.drawCircle((i2 * 10.0f) + 370.0f, 44.0f, 3.0f, paint2);
        }
        RectF rectF2 = new RectF(44.0f, 72.0f, 396.0f, 424.0f);
        float fA = v62.A(fI * 0.5f, 12.0f, 36.0f);
        RectF rectF3 = new RectF(rectF2);
        rectF3.offset(0.0f, 10.0f);
        Paint paint3 = new Paint(1);
        x33 x33Var2 = x33.a;
        paint3.setColor(x33.r(0.42f, -16777216));
        paint3.setMaskFilter(new BlurMaskFilter(18.0f, BlurMaskFilter.Blur.NORMAL));
        canvas.drawRoundRect(rectF3, fA, fA, paint3);
        Path path2 = new Path();
        path2.addRoundRect(rectF2, fA, fA, Path.Direction.CW);
        if (bitmap != null) {
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
            float fMin = Math.min(bitmap.getWidth(), bitmap.getHeight());
            Matrix matrix = new Matrix();
            float fWidth = rectF2.width() / fMin;
            matrix.setScale(fWidth, fWidth);
            f2 = 90.0f;
            f3 = 2.0f;
            matrix.postTranslate(rectF2.left - (((bitmap.getWidth() - fMin) / 2.0f) * fWidth), rectF2.top - (((bitmap.getHeight() - fMin) / 2.0f) * fWidth));
            bitmapShader.setLocalMatrix(matrix);
            Paint paint4 = new Paint(3);
            paint4.setShader(bitmapShader);
            canvas.drawPath(path2, paint4);
        } else {
            f2 = 90.0f;
            f3 = 2.0f;
            Paint paint5 = new Paint(1);
            paint5.setShader(new LinearGradient(rectF2.left, rectF2.top, rectF2.right, rectF2.bottom, -13946822, -15460579, Shader.TileMode.CLAMP));
            canvas.drawPath(path2, paint5);
            canvas.save();
            canvas.clipPath(path2);
            Object rectF4 = new RectF(rectF2.centerX() - 90.0f, rectF2.centerY() - 90.0f, rectF2.centerX() + 90.0f, rectF2.centerY() + 90.0f);
            int iSaveLayerAlpha = canvas.saveLayerAlpha(rectF2, 46);
            o84Var.l(canvas, rectF4);
            canvas.restoreToCount(iSaveLayerAlpha);
            canvas.restore();
        }
        Paint paint6 = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint6.setStyle(style);
        paint6.setStrokeWidth(1.2f);
        paint6.setColor(x33.r(0.16f, -1));
        canvas.drawPath(path2, paint6);
        textPaint.setTypeface(qu0Var.a);
        textPaint.setTextSize(34.0f);
        textPaint.setColor(-657414);
        textPaint.setShadowLayer(3.0f, 0.0f, 1.2f, iR);
        String str = tr6Var.b;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        canvas.drawText(TextUtils.ellipsize(str, textPaint, 352.0f, truncateAt).toString(), 44.0f, 474.0f, textPaint);
        textPaint.setTypeface(typeface);
        textPaint.setTextSize(24.0f);
        textPaint.setColor(-3946028);
        textPaint.setShadowLayer(2.5f, 0.0f, 1.0f, iR);
        canvas.drawText(TextUtils.ellipsize(tr6Var.c, textPaint, 300.0f, truncateAt).toString(), 44.0f, 508.0f, textPaint);
        Paint paint7 = new Paint(1);
        paint7.setColor(x33.r(0.9f, -657414));
        paint7.setStyle(style);
        paint7.setStrokeWidth(2.6f);
        paint7.setStrokeJoin(Paint.Join.ROUND);
        paint7.setShadowLayer(f3, 0.0f, 1.0f, iR);
        Path path3 = new Path();
        path3.moveTo(382.0f, 510.35f);
        path3.cubicTo(361.2f, 496.7f, 372.25f, 481.75f, 382.0f, 492.15f);
        path3.cubicTo(391.75f, 481.75f, 402.8f, 496.7f, 382.0f, 510.35f);
        path3.close();
        canvas.drawPath(path3, paint7);
        long jCharAt = 1125899906842597L;
        for (int i3 = 0; i3 < tr6Var.a.length(); i3++) {
            jCharAt = (31 * jCharAt) + r3.charAt(i3);
        }
        float f4 = ((jCharAt >>> 11) & 65535) / 65535.0f;
        float f5 = ((jCharAt >>> 27) & 65535) / 65535.0f;
        float f6 = ((jCharAt >>> 43) & 65535) / 65535.0f;
        Integer num = tr6Var.e;
        if (num == null) {
            iIntValue = ((int) (f6 * f2)) + 160;
        } else {
            int iIntValue2 = num.intValue();
            if (20 > iIntValue2 || iIntValue2 >= 3601) {
                num = null;
            }
            if (num != null) {
                iIntValue = num.intValue();
            }
        }
        float f7 = (f4 * 0.5f) + 0.2f;
        Paint paint8 = new Paint(1);
        x33 x33Var3 = x33.a;
        paint8.setColor(x33.r(0.26f, -1));
        Paint paint9 = new Paint(1);
        paint9.setColor(-657414);
        canvas.drawRoundRect(new RectF(44.0f, 532.0f, 396.0f, 538.0f), 3.0f, 3.0f, paint8);
        float f8 = (f7 * 352.0f) + 44.0f;
        canvas.drawRoundRect(new RectF(44.0f, 532.0f, f8, 538.0f), 3.0f, 3.0f, paint9);
        Paint paint10 = new Paint(paint9);
        paint10.setShadowLayer(3.0f, 0.0f, 1.0f, iR);
        canvas.drawCircle(f8, 535.0f, 7.0f, paint10);
        textPaint.setTypeface(typeface);
        textPaint.setTextSize(17.0f);
        textPaint.setColor(-6051145);
        textPaint.setShadowLayer(2.0f, 0.0f, 1.0f, iR);
        int i4 = (int) (iIntValue * f7);
        canvas.drawText(a(i4), 44.0f, 565.0f, textPaint);
        String strConcat = "-".concat(a(iIntValue - i4));
        canvas.drawText(strConcat, 396.0f - textPaint.measureText(strConcat), 565.0f, textPaint);
        Paint paint11 = new Paint(1);
        paint11.setColor(-657414);
        paint11.setShadowLayer(2.5f, 0.0f, 1.0f, iR);
        j(canvas, 140.0f, false, paint11);
        canvas.drawRoundRect(new RectF(207.0f, 589.0f, 216.0f, 623.0f), 3.0f, 3.0f, paint11);
        canvas.drawRoundRect(new RectF(224.0f, 589.0f, 233.0f, 623.0f), 3.0f, 3.0f, paint11);
        j(canvas, 300.0f, true, paint11);
        Paint paint12 = new Paint(paint11);
        paint12.setColor(-6051145);
        k(canvas, 50.0f, false, paint12);
        canvas.drawRoundRect(new RectF(76.0f, 641.0f, 364.0f, 645.0f), 2.0f, 2.0f, paint8);
        RectF rectF5 = new RectF(76.0f, 641.0f, (((f5 * 0.4f) + 0.42f) * 288.0f) + 76.0f, 645.0f);
        Paint paint13 = new Paint(paint9);
        paint13.setColor(x33.r(0.88f, -657414));
        canvas.drawRoundRect(rectF5, 2.0f, 2.0f, paint13);
        Paint paint14 = new Paint(paint11);
        paint14.setColor(-6051145);
        k(canvas, 378.0f, true, paint14);
        return bitmapCreateBitmap;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x03c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void c(Canvas canvas, vu0 vu0Var, c53 c53Var, Bitmap bitmap, Bitmap bitmap2, int i, float f, int i2, float f2, Bitmap bitmap3, float f3) {
        float f4;
        float f5;
        Path.Direction direction;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        char c;
        float f11 = vu0Var.f;
        float f12 = vu0Var.e;
        c53Var.getClass();
        float fI = i(c53Var);
        x33 x33Var = x33.a;
        int i3 = x33.i(x33.p(i)[0], v62.A(x33.p(i)[1], 0.15f, 0.6f), 0.72f);
        float f13 = c53Var.b * 30.0f;
        if (f13 > 0.5f && i2 > 0 && (Math.abs(f12) > 1.0f || Math.abs(f11) > 1.0f)) {
            Paint paint = new Paint(1);
            f4 = 1.0f;
            int i4 = i2;
            while (true) {
                f5 = 0.3f;
                if (i4 <= 0) {
                    break;
                }
                float f14 = i4;
                float f15 = i2;
                float f16 = (f13 * f14) / f15;
                if (i4 == i2) {
                    x33 x33Var2 = x33.a;
                    paint.setColor(x33.r((c53Var.d * 0.25f) + 0.55f, x33.m(0.18f, -16315889, i)));
                } else {
                    float f17 = 1.0f - (f14 / f15);
                    x33 x33Var3 = x33.a;
                    paint.setColor(x33.r((f17 * 0.18f) + 0.16f, x33.m((f17 * 0.3f) + 0.35f, i3, -1)));
                }
                canvas.drawPath(h(vu0Var, c53Var, f16), paint);
                i4--;
            }
        } else {
            f4 = 1.0f;
            f5 = 0.3f;
        }
        Path pathH = h(vu0Var, c53Var, 0.0f);
        Matrix matrixF = f(vu0Var, c53Var, 440, 660, 0.0f);
        if (bitmap2 != null) {
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
            Matrix matrix = new Matrix(matrixF);
            matrix.preScale(440.0f / bitmap2.getWidth(), 660.0f / bitmap2.getHeight());
            bitmapShader.setLocalMatrix(matrix);
            Paint paint2 = new Paint(7);
            paint2.setShader(bitmapShader);
            canvas.drawPath(pathH, paint2);
        }
        canvas.save();
        canvas.concat(f(vu0Var, c53Var, bitmap.getWidth(), bitmap.getHeight(), 0.0f));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, new Paint(3));
        canvas.restore();
        canvas.save();
        canvas.concat(matrixF);
        RectF rectF = new RectF(0.0f, 0.0f, 440.0f, 660.0f);
        Path path = new Path();
        Path.Direction direction2 = Path.Direction.CW;
        path.addRoundRect(rectF, fI, fI, direction2);
        float f18 = c53Var.f;
        if (f18 > 0.01f) {
            float f19 = ((f12 / 60.0f) * 440.0f * 0.45f) + 44.0f;
            Path path2 = new Path();
            path2.moveTo(f19, 0.0f);
            f6 = 0.7f;
            float f20 = f19 + 132.0f;
            path2.lineTo(f20, 0.0f);
            path2.lineTo(f20 - 277.19998f, 660.0f);
            path2.lineTo(f19 - 277.19998f, 660.0f);
            path2.close();
            Path path3 = new Path();
            Path.Op op = Path.Op.INTERSECT;
            path3.op(path2, path, op);
            Paint paint3 = new Paint(1);
            x33 x33Var4 = x33.a;
            int iR = x33.r(0.1f * f18, -1);
            int iR2 = x33.r(0.0f, -1);
            Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
            paint3.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, 660.0f, iR, iR2, tileMode2));
            canvas.drawPath(path3, paint3);
            float fA = v62.A(((f11 / 45.0f) * 660.0f * 0.14f) + 237.6f, 79.2f, 396.00003f);
            Path path4 = new Path();
            direction = direction2;
            path4.addRect(0.0f, 0.0f, 440.0f, fA, direction);
            Path path5 = new Path();
            path5.op(path4, path, op);
            Paint paint4 = new Paint(1);
            paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, fA, x33.r(((f18 * 0.7f) + f5) * 0.2f, -1), x33.r(0.0f, -1), tileMode2));
            canvas.drawPath(path5, paint4);
        } else {
            direction = direction2;
            f6 = 0.7f;
        }
        if (0.0f > f2 || f2 > f4) {
            f7 = f18;
            f8 = fI;
            f9 = 330.0f;
            f10 = 220.0f;
        } else {
            float f21 = ((1.7f * f2) * 440.0f) - 154.0f;
            float fA2 = yf9.a(f18, 0.55f, 0.45f, 0.26f);
            Matrix matrix2 = new Matrix();
            matrix2.setRotate(-24.0f, 220.0f, 330.0f);
            Path path6 = new Path();
            float f22 = f21 - 96.8f;
            float f23 = f21 + 96.8f;
            path6.addRect(f22, -660.0f, f23, 1320.0f, direction);
            path6.transform(matrix2);
            Path path7 = new Path();
            f9 = 330.0f;
            path7.op(path6, path, Path.Op.INTERSECT);
            Paint paint5 = new Paint(1);
            x33 x33Var5 = x33.a;
            f10 = 220.0f;
            float f24 = fA2 * 0.45f;
            f7 = f18;
            f8 = fI;
            LinearGradient linearGradient = new LinearGradient(f22, 0.0f, f23, 0.0f, new int[]{x33.r(0.0f, -1), x33.r(f24, -1), x33.r(fA2, -1), x33.r(f24, -1), x33.r(0.0f, -1)}, new float[]{0.0f, 0.3f, 0.5f, 0.7f, 1.0f}, Shader.TileMode.CLAMP);
            linearGradient.setLocalMatrix(matrix2);
            paint5.setShader(linearGradient);
            canvas.drawPath(path7, paint5);
        }
        float[] fArr = new float[73];
        double radians = Math.toRadians(f3 - vu0Var.d);
        float fCos = (float) Math.cos(radians);
        float fSin = (float) Math.sin(radians);
        float fSqrt = (float) Math.sqrt((fSin * fSin * 0.5184f) + (fCos * fCos * 0.5184f) + 0.48999998f);
        float f25 = (fSin * 0.72f) / fSqrt;
        float f26 = f6 / fSqrt;
        double radians2 = Math.toRadians(f12);
        double radians3 = Math.toRadians(-f11);
        float fCos2 = (float) Math.cos(radians2);
        float fSin2 = (float) Math.sin(radians2);
        float fCos3 = (float) Math.cos(radians3);
        float fSin3 = (float) Math.sin(radians3);
        float fMax = (Math.max(0.0f, (fCos2 * fCos3 * f26) + ((-fCos2) * fSin3 * f25) + (fSin2 * ((fCos * 0.72f) / fSqrt))) * 0.5f) + 0.75f;
        float[] fArr2 = new float[2];
        int i5 = 0;
        while (i5 < 73) {
            float f27 = fCos2;
            double radians4 = Math.toRadians((i5 * 360.0d) / 72.0d);
            float fCos4 = (float) Math.cos(radians4);
            float fSin4 = (float) Math.sin(radians4);
            float fMin = Math.min(Math.abs(fCos4) > 1.0E-5f ? f10 / Math.abs(fCos4) : Float.MAX_VALUE, Math.abs(fSin4) > 1.0E-5f ? f9 / Math.abs(fSin4) : Float.MAX_VALUE);
            float f28 = fCos4 * fMin;
            float f29 = fMin * fSin4;
            if (Math.abs(f28) > 172.0f) {
                if (Math.abs(f29) > 282.0f) {
                    float f30 = f28 - (f28 < 0.0f ? -172.0f : 172.0f);
                    float f31 = f29 - (f29 < 0.0f ? -282.0f : 282.0f);
                    float fSqrt2 = (float) Math.sqrt((f31 * f31) + (f30 * f30));
                    if (fSqrt2 < 1.0E-4f) {
                        fSqrt2 = 1.0E-4f;
                    }
                    fArr2[0] = f30 / fSqrt2;
                    fArr2[1] = f31 / fSqrt2;
                    c = 1;
                } else if (Math.abs(f28) >= 219.99f) {
                    fArr2[0] = f28 >= 0.0f ? f4 : -1.0f;
                    c = 1;
                    fArr2[1] = 0.0f;
                } else {
                    c = 1;
                    fArr2[0] = 0.0f;
                    fArr2[1] = f29 >= 0.0f ? f4 : -1.0f;
                }
            }
            float f32 = fArr2[0] * 0.78f;
            float f33 = fArr2[c] * 0.78f;
            float f34 = (fSin2 * 0.62f) + (f32 * f27);
            float f35 = (f27 * 0.62f) + ((-f32) * fSin2);
            float f36 = (f33 * fCos3) - (f35 * fSin3);
            float f37 = ((f35 * fCos3) + (f33 * fSin3)) * f26;
            float[] fArr3 = fArr;
            fArr3[i5] = yf9.a((float) Math.pow(Math.max(0.0f, -((fArr2[1] * fSin) + (fArr2[0] * fCos))), 3.0d), 0.32f, (float) Math.pow(Math.max(0.0f, f37 + (f36 * f25) + (f34 * r12)), 10.0d), fMax);
            i5++;
            fArr = fArr3;
            fSin2 = fSin2;
            fCos2 = f27;
            fSin3 = fSin3;
        }
        float[] fArr4 = fArr;
        float f38 = (0.9f * f) + 0.35f;
        int i6 = 73;
        int[] iArr = new int[73];
        int i7 = 0;
        while (i7 < i6) {
            x33 x33Var6 = x33.a;
            iArr[i7] = x33.r(v62.A(((f7 * 0.8f) + 0.4f) * yf9.a(fArr4[i7], f6, 0.12f, 0.8f) * f38, 0.0f, f4), x33.m(f5, -1, i3));
            i7++;
            i6 = 73;
            f4 = 1.0f;
            f5 = 0.3f;
        }
        Paint paint6 = new Paint(3);
        paint6.setShader(new SweepGradient(f10, f9, iArr, l()));
        canvas.drawBitmap(bitmap3, (Rect) null, rectF, paint6);
        RectF rectF2 = new RectF(rectF);
        rectF2.inset(3.2f, 3.2f);
        float f39 = f8 - 3.2f;
        Paint paint7 = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint7.setStyle(style);
        paint7.setStrokeWidth(1.1f);
        x33 x33Var7 = x33.a;
        paint7.setColor(x33.r(0.2f, -16777216));
        canvas.drawRoundRect(rectF2, f39, f39, paint7);
        RectF rectF3 = new RectF(rectF);
        rectF3.inset(4.6f, 4.6f);
        float f40 = f8 - 4.6f;
        Paint paint8 = new Paint(1);
        paint8.setStyle(style);
        paint8.setStrokeWidth(1.1f);
        float fA3 = yf9.a(f7, 0.6f, 0.4f, 0.12f);
        paint8.setShader(new SweepGradient(220.0f, 330.0f, new int[]{x33.r(fA3, -8394497), x33.r(fA3, -3761153), x33.r(fA3, -12150), x33.r(fA3, -8394497)}, (float[]) null));
        canvas.drawRoundRect(rectF3, f40, f40, paint8);
        int[] iArr2 = new int[73];
        int i8 = 0;
        for (int i9 = 73; i8 < i9; i9 = 73) {
            x33 x33Var8 = x33.a;
            iArr2[i8] = x33.r(v62.A(fArr4[i8] * 0.3f * f38, 0.0f, 0.5f), -1);
            i8++;
        }
        RectF rectF4 = new RectF(rectF);
        rectF4.inset(4.0f, 4.0f);
        float f41 = f8 - 4.0f;
        Paint paint9 = new Paint(1);
        paint9.setStyle(Paint.Style.STROKE);
        paint9.setStrokeWidth(8.0f);
        paint9.setShader(new SweepGradient(220.0f, 330.0f, iArr2, l()));
        canvas.drawRoundRect(rectF4, f41, f41, paint9);
        int[] iArr3 = new int[73];
        for (int i10 = 0; i10 < 73; i10++) {
            x33 x33Var9 = x33.a;
            iArr3[i10] = x33.r(v62.A(yf9.a(fArr4[i10], 1.05f, 0.14f, f38), 0.0f, 1.0f) * 0.97f, -1);
        }
        RectF rectF5 = new RectF(rectF);
        rectF5.inset(1.4f, 1.4f);
        float f42 = f8 - 1.4f;
        Paint paint10 = new Paint(1);
        paint10.setStyle(Paint.Style.STROKE);
        paint10.setStrokeWidth(2.8f);
        paint10.setShader(new SweepGradient(220.0f, 330.0f, iArr3, l()));
        canvas.drawRoundRect(rectF5, f42, f42, paint10);
        canvas.restore();
    }

    public static void d(Canvas canvas, vu0 vu0Var, c53 c53Var, int i, float f) {
        float f2;
        vu0Var.getClass();
        float f3 = vu0Var.c;
        c53Var.getClass();
        float f4 = c53Var.h;
        if (f4 <= 0.01f) {
            return;
        }
        float f5 = (c53Var.j * 80.0f) + 4.0f;
        float f6 = vu0Var.g;
        float fA = yf9.a(f3, 0.4f, 0.6f, yf9.a(f6, 1.6f, 0.2f, f5));
        float fA2 = yf9.a(f6, 1.1f, 0.5f, (c53Var.i * 34.0f) + 3.0f);
        double radians = Math.toRadians(c53Var.k);
        float fCos = (float) Math.cos(radians);
        float fSin = (float) Math.sin(radians);
        o08 o08Var = c53Var.l;
        o08Var.getClass();
        int iOrdinal = o08Var.ordinal();
        int iM = -16777216;
        if (iOrdinal == 0) {
            f2 = 0.01f;
        } else if (iOrdinal != 1) {
            f2 = 0.01f;
            if (iOrdinal != 2) {
                k91.d();
                return;
            } else {
                x33 x33Var = x33.a;
                iM = x33.m(0.5f, -16777216, x33.i(x33.p(i)[0], 0.6f, 0.22f));
            }
        } else {
            f2 = 0.01f;
            x33 x33Var2 = x33.a;
            iM = x33.m(0.75f, -16777216, -11917296);
        }
        Path pathH = h(vu0Var, c53Var, 0.0f);
        Paint paint = new Paint(1);
        canvas.save();
        float f7 = fCos * fA;
        float f8 = fSin * fA;
        canvas.translate(f7, f8);
        x33 x33Var3 = x33.a;
        paint.setColor(x33.r(0.72f * f4, iM));
        float fMax = Math.max(0.5f, fA2 * f);
        if (f >= f2) {
            f2 = f;
        }
        BlurMaskFilter.Blur blur = BlurMaskFilter.Blur.NORMAL;
        paint.setMaskFilter(new BlurMaskFilter((fMax / f2) * 1.0f, blur));
        canvas.drawPath(pathH, paint);
        canvas.restore();
        canvas.save();
        canvas.translate(f7 * 0.1f, (5.0f * f3) + (f8 * 0.1f));
        paint.setColor(x33.r(f4 * 0.46f, iM));
        if (f3 < 0.4f) {
            f3 = 0.4f;
        }
        paint.setMaskFilter(new BlurMaskFilter(f3 * 7.0f, blur));
        canvas.drawPath(pathH, paint);
        canvas.restore();
    }

    public static Bitmap e(c53 c53Var, float f) {
        c53Var.getClass();
        int iMax = Math.max(8, k75.m0(f * 440.0f));
        int iB = u06.b(f, 660.0f, 8);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMax, iB, Bitmap.Config.ALPHA_8);
        bitmapCreateBitmap.getClass();
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.scale(iMax / 440.0f, iB / 660.0f);
        float fI = i(c53Var);
        RectF rectF = new RectF(0.0f, 0.0f, 440.0f, 660.0f);
        Path path = new Path();
        path.addRoundRect(rectF, fI, fI, Path.Direction.CW);
        canvas.clipPath(path);
        RectF rectF2 = new RectF(rectF);
        rectF2.inset(5.0f, 5.0f);
        float f2 = fI - 5.0f;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(12.0f);
        paint.setColor(-16777216);
        paint.setMaskFilter(new BlurMaskFilter(7.0f, BlurMaskFilter.Blur.NORMAL));
        canvas.drawRoundRect(rectF2, f2, f2, paint);
        return bitmapCreateBitmap;
    }

    public static Matrix f(vu0 vu0Var, c53 c53Var, int i, int i2, float f) {
        vu0Var.getClass();
        c53Var.getClass();
        Matrix matrix = new Matrix();
        Camera camera = a;
        synchronized (camera) {
            camera.save();
            camera.setLocation(0.0f, 0.0f, (-Math.max(3200.0f - (c53Var.a * 2600.0f), ((((float) Math.sin(Math.toRadians(Math.max(Math.abs(vu0Var.e), Math.abs(vu0Var.f))))) * 1.6f) + 1.15f) * ((((float) Math.sqrt(629200.0d)) / 2.0f) * vu0Var.c))) / 72.0f);
            camera.rotateY(vu0Var.e);
            camera.rotateX(-vu0Var.f);
            if (f != 0.0f) {
                camera.translate(0.0f, 0.0f, f * vu0Var.c);
            }
            camera.getMatrix(matrix);
            camera.restore();
        }
        float f2 = vu0Var.c;
        matrix.preScale((440.0f * f2) / i, (f2 * 660.0f) / i2);
        matrix.preTranslate((-i) / 2.0f, (-i2) / 2.0f);
        matrix.postRotate(vu0Var.d);
        matrix.postTranslate(vu0Var.a, vu0Var.b);
        return matrix;
    }

    public static Path h(vu0 vu0Var, c53 c53Var, float f) {
        vu0Var.getClass();
        c53Var.getClass();
        float fI = i(c53Var);
        Path path = new Path();
        path.addRoundRect(new RectF(0.0f, 0.0f, 440.0f, 660.0f), fI, fI, Path.Direction.CW);
        path.transform(f(vu0Var, c53Var, 440, 660, f));
        return path;
    }

    public static float i(c53 c53Var) {
        c53Var.getClass();
        return (c53Var.e * 60.0f) + 18.0f;
    }

    public static void j(Canvas canvas, float f, boolean z, Paint paint) {
        float f2 = z ? 1.0f : -1.0f;
        Path path = new Path();
        for (int i = 0; i < 2; i++) {
            float f3 = (((i * 15.0f) - 15.0f) * f2) + f;
            path.moveTo(f3, 591.0f);
            path.lineTo((15.0f * f2 * 1.05f) + f3, 606.0f);
            path.lineTo(f3, 621.0f);
            path.close();
        }
        Paint paint2 = new Paint(paint);
        paint2.setPathEffect(new CornerPathEffect(4.2f));
        canvas.drawPath(path, paint2);
    }

    public static void k(Canvas canvas, float f, boolean z, Paint paint) {
        Path path = new Path();
        float f2 = f - 7.0f;
        path.moveTo(f2, 639.85f);
        float f3 = f - 2.45f;
        path.lineTo(f3, 639.85f);
        float f4 = 2.45f + f;
        path.lineTo(f4, 636.0f);
        path.lineTo(f4, 650.0f);
        path.lineTo(f3, 646.15f);
        path.lineTo(f2, 646.15f);
        path.close();
        canvas.drawPath(path, paint);
        if (z) {
            Paint paint2 = new Paint(paint);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setStrokeWidth(1.8f);
            paint2.setStrokeCap(Paint.Cap.ROUND);
            float f5 = f - 1.4f;
            canvas.drawArc(new RectF(f5, 637.4f, 8.400001f + f, 648.6f), -50.0f, 100.0f, false, paint2);
            canvas.drawArc(new RectF(f5, 633.2f, 13.3f + f, 652.8f), -45.0f, 90.0f, false, paint2);
        }
    }

    public static float[] l() {
        float[] fArr;
        HashMap map = b;
        synchronized (map) {
            try {
                Object obj = map.get(73);
                Object obj2 = obj;
                if (obj == null) {
                    float[] fArr2 = new float[73];
                    for (int i = 0; i < 73; i++) {
                        fArr2[i] = i / 72.0f;
                    }
                    map.put(73, fArr2);
                    obj2 = fArr2;
                }
                fArr = (float[]) obj2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return fArr;
    }
}
