package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sr2 {
    public long a = 0;
    public final Paint b = new Paint(3);
    public final Paint c;
    public final Paint d;
    public Bitmap e;
    public BitmapShader f;
    public final LinearGradient[] g;
    public final ComposeShader[] h;
    public final Matrix i;

    public sr2() {
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        this.c = paint;
        this.d = new Paint(1);
        this.g = new LinearGradient[25];
        this.h = new ComposeShader[25];
        this.i = new Matrix();
    }

    public static int a(float f, int i) {
        return (Math.round(v62.A(f, 0.0f, 1.0f) * 255.0f) << 24) | (i & 16777215);
    }

    public final void b(Canvas canvas, Bitmap bitmap, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10) {
        ComposeShader[] composeShaderArr;
        LinearGradient linearGradient;
        int i;
        canvas.getClass();
        bitmap.getClass();
        Bitmap bitmap2 = this.e;
        ComposeShader[] composeShaderArr2 = this.h;
        if (bitmap != bitmap2) {
            this.e = bitmap;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.f = new BitmapShader(bitmap, tileMode, tileMode);
            rt.F0(0, composeShaderArr2.length, null, composeShaderArr2);
        }
        Shader shader = this.f;
        if (shader == null) {
            return;
        }
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float fMax = Math.max(f3 / width, f4 / height);
        float f11 = f3 / fMax;
        float f12 = f4 / fMax;
        float f13 = (width - f11) / 2.0f;
        float f14 = (height - f12) / 2.0f;
        int iRound = Math.round(v62.A(f9, 0.0f, 1.0f) * 24.0f);
        if (iRound != 0) {
            LinearGradient[] linearGradientArr = this.g;
            LinearGradient linearGradient2 = linearGradientArr[iRound];
            if (linearGradient2 == null) {
                float f15 = iRound / 24.0f;
                composeShaderArr = composeShaderArr2;
                float[] fArr = new float[8];
                int[] iArr = new int[8];
                int i2 = 0;
                for (int i3 = 8; i2 < i3; i3 = 8) {
                    if (i2 == 0) {
                        fArr[i2] = 0.0f;
                        i = i2;
                        iArr[i] = a(1.0f, 0);
                    } else {
                        i = i2;
                        float f16 = i - 1;
                        fArr[i] = ((0.4f * f16) / 6.0f) + 0.6f;
                        iArr[i] = a(1.0f - ((1.0f - (1.0f - k02.S(f16 / 6.0f))) * f15), 0);
                    }
                    i2 = i + 1;
                }
                LinearGradient linearGradient3 = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, iArr, fArr, Shader.TileMode.CLAMP);
                linearGradientArr[iRound] = linearGradient3;
                linearGradient = linearGradient3;
            } else {
                composeShaderArr = composeShaderArr2;
                linearGradient = linearGradient2;
            }
            Matrix matrix = this.i;
            matrix.setScale(1.0f, f12);
            matrix.postTranslate(0.0f, f14);
            linearGradient.setLocalMatrix(matrix);
            ComposeShader composeShader = composeShaderArr[iRound];
            if (composeShader == null) {
                composeShader = new ComposeShader(shader, linearGradient, PorterDuff.Mode.DST_IN);
                composeShaderArr[iRound] = composeShader;
            }
            shader = composeShader;
        }
        Paint paint = this.b;
        paint.setShader(shader);
        paint.setAlpha(Math.round(255.0f * f7));
        int iSave = canvas.save();
        if (f6 != 0.0f) {
            canvas.rotate(f6, f, f2);
        }
        int iSave2 = canvas.save();
        canvas.translate(f, f2);
        canvas.scale(fMax, fMax);
        canvas.translate(-((f11 / 2.0f) + f13), -((f12 / 2.0f) + f14));
        float f17 = f5 / fMax;
        canvas.drawRoundRect(f13, f14, f13 + f11, f14 + f12, f17, f17, paint);
        canvas.restoreToCount(iSave2);
        if (f8 > 0.0f) {
            float fMin = Math.min(f3, f4) / 2.0f;
            float f18 = f8 * f7;
            Paint paint2 = this.c;
            paint2.setStrokeWidth(f10);
            paint2.setColor(a(0.2f * f18, 0));
            canvas.drawCircle(f, f2, 0.72f * fMin, paint2);
            paint2.setColor(a(0.14f * f18, 0));
            canvas.drawCircle(f, f2, 0.54f * fMin, paint2);
            int iA = a(0.55f * f18, 0);
            Paint paint3 = this.d;
            paint3.setColor(iA);
            float f19 = 0.24f * fMin;
            canvas.drawCircle(f, f2, f19, paint3);
            paint2.setColor(a(0.3f * f18, 16777215));
            canvas.drawCircle(f, f2, f19, paint2);
            paint3.setColor(a(f18, 1118483));
            canvas.drawCircle(f, f2, fMin * 0.09f, paint3);
        }
        canvas.restoreToCount(iSave);
    }
}
