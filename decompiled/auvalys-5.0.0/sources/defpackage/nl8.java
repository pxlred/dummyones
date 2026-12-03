package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class nl8 {
    public static hl3 a;
    public static hl3 b;

    public static final int A(int i, float f, int i2, int i3, int i4, float f2, int i5) {
        float f3 = 1.0f - f;
        return v62.B(k75.m0((((((i4 >> i5) & 255) * f) + (((i3 >> i5) & 255) * f3)) * f2) + ((1.0f - f2) * ((((i2 >> i5) & 255) * f) + (((i >> i5) & 255) * f3)))), 0, 255);
    }

    public static final void B(lf1 lf1Var, v13 v13Var, Object obj) {
        if (((b33) lf1Var).T || !tt3.o0(((b33) lf1Var).P(), obj)) {
            b33 b33Var = (b33) lf1Var;
            b33Var.k0(obj);
            b33Var.b(v13Var, obj);
        }
    }

    public static Bitmap C(Bitmap bitmap, gy9 gy9Var, int i) {
        float f;
        float f2;
        bitmap.getClass();
        gy9Var.getClass();
        int iB = v62.B(i, 24, 256);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iB, iB, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(3);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        float fMin = Math.min(bitmap.getWidth(), bitmap.getHeight());
        Matrix matrix = new Matrix();
        float f3 = iB;
        float f4 = f3 / fMin;
        matrix.setScale(f4, f4);
        matrix.postTranslate(((-(bitmap.getWidth() - fMin)) / 2.0f) * f4, ((-(bitmap.getHeight() - fMin)) / 2.0f) * f4);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        RectF rectF = new RectF(0.0f, 0.0f, f3, f3);
        int iOrdinal = gy9Var.ordinal();
        if (iOrdinal == 0) {
            f = 0.16f;
        } else {
            if (iOrdinal == 1) {
                f2 = f3 / 2.0f;
                canvas.drawRoundRect(rectF, f2, f2, paint);
                Paint paint2 = new Paint(1);
                paint2.setStyle(Paint.Style.STROKE);
                paint2.setStrokeWidth(Math.max(1.0f, f3 / 160.0f));
                paint2.setColor(Color.argb(34, 255, 255, 255));
                float strokeWidth = paint2.getStrokeWidth() / 2.0f;
                float f5 = f3 - strokeWidth;
                float f6 = f2 - strokeWidth;
                canvas.drawRoundRect(new RectF(strokeWidth, strokeWidth, f5, f5), Math.max(0.0f, f6), Math.max(0.0f, f6), paint2);
                return bitmapCreateBitmap;
            }
            if (iOrdinal != 2) {
                k91.d();
                return null;
            }
            f = 0.03f;
        }
        f2 = f * f3;
        canvas.drawRoundRect(rectF, f2, f2, paint);
        Paint paint22 = new Paint(1);
        paint22.setStyle(Paint.Style.STROKE);
        paint22.setStrokeWidth(Math.max(1.0f, f3 / 160.0f));
        paint22.setColor(Color.argb(34, 255, 255, 255));
        float strokeWidth2 = paint22.getStrokeWidth() / 2.0f;
        float f52 = f3 - strokeWidth2;
        float f62 = f2 - strokeWidth2;
        canvas.drawRoundRect(new RectF(strokeWidth2, strokeWidth2, f52, f52), Math.max(0.0f, f62), Math.max(0.0f, f62), paint22);
        return bitmapCreateBitmap;
    }

    public static void D(Canvas canvas, RectF rectF, float f) {
        if (f <= 0.0f) {
            return;
        }
        Paint paint = new Paint();
        float f2 = rectF.top;
        paint.setShader(new LinearGradient(0.0f, f2, 0.0f, (rectF.height() * 0.5f) + f2, Color.argb(k75.m0(f * 255.0f), 255, 255, 255), 0, Shader.TileMode.CLAMP));
        canvas.drawRect(rectF, paint);
    }

    public static void E(Bitmap bitmap, float f, float f2, ky9 ky9Var, int i, Integer num, boolean z) {
        float f3;
        float f4;
        float f5;
        int i2;
        float f6;
        float f7;
        int[] iArr;
        int i3;
        float fB;
        float fB2;
        float fB3;
        Canvas canvas = new Canvas(bitmap);
        RectF rectF = new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
        Path path = new Path();
        path.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(path);
        int iM0 = k75.m0((ky9Var.c / 100.0f) * 255.0f);
        Paint paint = new Paint(1);
        if (num != null) {
            float f8 = rectF.left;
            float f9 = rectF.top;
            f3 = 100.0f;
            float f10 = rectF.right;
            f5 = 255.0f;
            float f11 = rectF.bottom;
            int iU = u(0.18f, num.intValue());
            f4 = 0.18f;
            int iArgb = Color.argb(iM0, Color.red(iU), Color.green(iU), Color.blue(iU));
            int iJ = j(0.55f, num.intValue());
            paint.setShader(new LinearGradient(f8, f9, f10, f11, iArgb, Color.argb(iM0, Color.red(iJ), Color.green(iJ), Color.blue(iJ)), Shader.TileMode.CLAMP));
        } else {
            f3 = 100.0f;
            f4 = 0.18f;
            f5 = 255.0f;
            paint.setColor(Color.argb(iM0, Color.red(i), Color.green(i), Color.blue(i)));
        }
        canvas.drawRect(rectF, paint);
        float f12 = ky9Var.d / f3;
        float f13 = ky9Var.e / f3;
        Paint paint2 = new Paint();
        float f14 = rectF.top;
        float fHeight = (rectF.height() * 0.45f) + f14;
        float f15 = f5 * f12;
        int iArgb2 = Color.argb(k75.m0((z ? 0.35f : 0.16f) * f15), 255, 255, 255);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint2.setShader(new LinearGradient(0.0f, f14, 0.0f, fHeight, iArgb2, 0, tileMode));
        canvas.drawRect(rectF, paint2);
        float fWidth = (rectF.width() * f4) + rectF.left;
        float fHeight2 = (rectF.height() * 0.12f) + rectF.top;
        float fMax = Math.max(4.0f, rectF.height() * 0.45f);
        Paint paint3 = new Paint(1);
        paint3.setShader(new RadialGradient(fWidth, fHeight2, fMax, Color.argb(k75.m0(f15 * 0.2f), 255, 255, 255), 0, tileMode));
        canvas.drawCircle(fWidth, fHeight2, fMax, paint3);
        Paint paint4 = new Paint();
        paint4.setShader(new LinearGradient(0.0f, (rectF.height() * 0.55f) + rectF.top, 0.0f, rectF.bottom, 0, Color.argb(k75.m0(f5 * (z ? 0.07f : 0.2f)), 0, 0, 0), tileMode));
        canvas.drawRect(rectF, paint4);
        canvas.restore();
        float f16 = ((f13 * 8.0f) + 1.5f) * f2;
        float f17 = (f12 * 0.2f) + 0.05f;
        float f18 = z ? 0.07f : 0.2f;
        if (f16 < 0.5f) {
            f6 = 1.0f;
            i2 = 255;
        } else {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int[] iArr2 = new int[width * height];
            float f19 = 1.0f;
            bitmap.getPixels(iArr2, 0, width, 0, 0, width, height);
            ly9 ly9Var = new ly9(f, Math.max(f, f16 + 2.0f), width, height);
            int i4 = 0;
            while (i4 < height) {
                int i5 = 0;
                while (i5 < width) {
                    int i6 = (i4 * width) + i5;
                    int i7 = iArr2[i6];
                    int i8 = i7 >>> 24;
                    if (i8 != 0) {
                        float f20 = f19;
                        f7 = f16;
                        ly9Var.a(i5 + 0.5f, i4 + 0.5f);
                        float f21 = -ly9Var.e;
                        if (f21 < f7 && f21 >= -0.5f) {
                            iArr = iArr2;
                            float fA = v62.A(f20 - (f21 / f7), 0.0f, f20);
                            float f22 = ((-ly9Var.f) - ly9Var.g) * 0.7071f;
                            i3 = i4;
                            float f23 = (i7 >> 16) & 255;
                            float f24 = (i7 >> 8) & 255;
                            float f25 = i7 & 255;
                            if (f22 > 0.0f) {
                                float f26 = f22 * f17 * fA * fA;
                                float f27 = f5;
                                fB = wl1.b(f27, f23, f26, f23);
                                fB2 = wl1.b(f27, f24, f26, f24);
                                fB3 = wl1.b(f27, f25, f26, f25);
                            } else {
                                float f28 = 1.0f - (((f18 * fA) * fA) * (-f22));
                                fB = f23 * f28;
                                fB2 = f24 * f28;
                                fB3 = f25 * f28;
                            }
                            iArr[i6] = v62.B(k75.m0(fB3), 0, 255) | (i8 << 24) | (v62.B(k75.m0(fB), 0, 255) << 16) | (v62.B(k75.m0(fB2), 0, 255) << 8);
                        }
                        i5++;
                        f16 = f7;
                        iArr2 = iArr;
                        i4 = i3;
                        f19 = 1.0f;
                        f5 = 255.0f;
                    } else {
                        f7 = f16;
                    }
                    iArr = iArr2;
                    i3 = i4;
                    i5++;
                    f16 = f7;
                    iArr2 = iArr;
                    i4 = i3;
                    f19 = 1.0f;
                    f5 = 255.0f;
                }
                i4++;
                f16 = f16;
                f19 = 1.0f;
                f5 = 255.0f;
            }
            i2 = 255;
            bitmap.setPixels(iArr2, 0, width, 0, 0, width, height);
            f6 = 1.0f;
        }
        float f29 = f2 * f6;
        Paint paint5 = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint5.setStyle(style);
        paint5.setStrokeWidth(f29);
        paint5.setColor(z ? Color.argb(30, 0, 0, 0) : Color.argb(k75.m0(((0.22f * f12) + 0.1f) * 255.0f), i2, i2, i2));
        RectF rectF2 = new RectF(rectF);
        float f30 = f29 / 2.0f;
        rectF2.inset(f30, f30);
        canvas.drawRoundRect(rectF2, f, f, paint5);
        Paint paint6 = new Paint(1);
        paint6.setStyle(style);
        paint6.setStrokeWidth(0.7f * f2);
        paint6.setColor(Color.argb(z ? 40 : 18, i2, i2, i2));
        RectF rectF3 = new RectF(rectF);
        float f31 = 2.2f * f2;
        rectF3.inset(f31, f31);
        float f32 = f - f31;
        canvas.drawRoundRect(rectF3, Math.max(0.0f, f32), Math.max(0.0f, f32), paint6);
        float f33 = (1.3f * f2) + rectF.top;
        float f34 = f * 0.8f;
        float f35 = rectF.left + f34;
        float f36 = rectF.right - f34;
        if (f36 > f35) {
            Paint paint7 = new Paint(1);
            paint7.setStrokeWidth(f29);
            paint7.setStrokeCap(Paint.Cap.ROUND);
            paint7.setShader(new LinearGradient(f35, f33, f36, f33, new int[]{0, Color.argb(k75.m0(((f12 * 0.45f) + 0.15f) * 255.0f), i2, i2, i2), 0}, new float[]{0.0f, 0.35f, 1.0f}, Shader.TileMode.CLAMP));
            canvas.drawLine(f35, f33, f36, f33, paint7);
        }
    }

    public static final long F(long j, long j2, long j3, String str) {
        String property;
        int i = gx8.a;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j;
        }
        Long lQ = zp8.Q(property);
        if (lQ == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + property + '\'').toString());
        }
        long jLongValue = lQ.longValue();
        if (j2 <= jLongValue && jLongValue <= j3) {
            return jLongValue;
        }
        StringBuilder sbQ = wl1.q("System property '", str, "' should be in range ", j2);
        u06.B(sbQ, "..", j3, ", but is '");
        sbQ.append(jLongValue);
        sbQ.append('\'');
        throw new IllegalStateException(sbQ.toString().toString());
    }

    public static int G(int i, int i2, String str) {
        return (int) F(i, 1L, (i2 & 8) != 0 ? Integer.MAX_VALUE : 2097150, str);
    }

    public static final float H(lf1 lf1Var) {
        float f = ((d72) ((b33) lf1Var).k(zs3.c)).X;
        if (Float.isNaN(f)) {
            f = 0.0f;
        }
        float f2 = (((f - 24.0f) + 0.0f) / 2.0f) + 0.0f;
        if (f2 < 0.0f) {
            return 0.0f;
        }
        return f2;
    }

    public static int I(float f, int i, int i2) {
        return v62.B(k75.m0((i - ((1.0f - f) * i2)) / f), 0, 255);
    }

    public static void J(int i, byte[] bArr, boolean[] zArr, ArrayDeque arrayDeque) {
        if (zArr[i] || (bArr[i] & 255) < 16) {
            return;
        }
        zArr[i] = true;
        arrayDeque.add(Integer.valueOf(i));
    }

    public static final ll5 K(ll5 ll5Var, CharSequence charSequence, boolean z) {
        ll5 ll5VarB = il5.b;
        if (z && charSequence.length() > 0) {
            ll5VarB = nw7.b(ll5VarB, false, new gs7((Object) charSequence, (byte) 20));
        }
        return ll5Var.c(ll5VarB);
    }

    public static Object L(Context context, Uri uri, h13 h13Var) {
        Object objB;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                mediaMetadataRetriever.setDataSource(context, uri);
                objB = h13Var.b(mediaMetadataRetriever);
            } finally {
                try {
                    mediaMetadataRetriever.release();
                } catch (Throwable unused) {
                }
            }
        } catch (RuntimeException e) {
            Log.w("AuvalysPoster", "video " + uri + " cannot be read", e);
            try {
                mediaMetadataRetriever.release();
            } catch (Throwable unused2) {
            }
            objB = null;
        }
        return objB;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:189:0x029d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02e6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x03c9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:249:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0413 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0445  */
    /* JADX WARN: Type inference failed for: r25v1, types: [v13] */
    /* JADX WARN: Type inference failed for: r26v1, types: [v13] */
    /* JADX WARN: Type inference failed for: r27v2, types: [v13] */
    /* JADX WARN: Type inference failed for: r28v3, types: [v13] */
    /* JADX WARN: Type inference failed for: r35v0, types: [v13] */
    /* JADX WARN: Type inference failed for: r36v0, types: [v13] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final CharSequence charSequence, final v13 v13Var, final tm8 tm8Var, final x13 x13Var, final v13 v13Var2, final boolean z, final boolean z2, final boolean z3, final aq5 aq5Var, final x46 x46Var, final r49 r49Var, final v13 v13Var3, lf1 lf1Var, final int i, final int i2) {
        CharSequence charSequence2;
        int i3;
        int i4;
        b33 b33Var;
        boolean z4;
        b33 b33Var2;
        oe9 oe9Var;
        le9 le9Var;
        le9 le9Var2;
        b33 b33Var3;
        oe9 oe9Var2;
        boolean z5;
        le9 le9VarL;
        zh0 zh0Var;
        s57 s57Var;
        b33 b33Var4;
        boolean z6;
        le9 le9Var3;
        r49 r49Var2;
        ce1 ce1VarY;
        s57 s57Var2;
        ce1 ce1Var;
        pj8 pj8Var;
        hq2 hq2Var;
        boolean z7;
        Object objM;
        float f;
        boolean zG;
        Object objP;
        int iOrdinal;
        boolean z8;
        float f2;
        boolean zG2;
        Object objP2;
        z88 z88VarC;
        h13 h13VarE;
        z88 z88VarG;
        Object objM2;
        boolean zG3;
        Object objB;
        int iOrdinal2;
        boolean zG4;
        Object objP3;
        s57 s57Var3 = s57.J0;
        bh9 bh9Var = mj7.n;
        b33 b33Var5 = (b33) lf1Var;
        b33Var5.c0(-1478429597);
        if ((i & 6) == 0) {
            charSequence2 = charSequence;
            i3 = (b33Var5.i(charSequence2) ? 4 : 2) | i;
        } else {
            charSequence2 = charSequence;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= b33Var5.i(v13Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= b33Var5.g(tm8Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= b33Var5.i(x13Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= b33Var5.i(v13Var2) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= b33Var5.i(null) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= b33Var5.i(null) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= b33Var5.i(null) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= b33Var5.i(null) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= b33Var5.i(null) ? 536870912 : 268435456;
        }
        int i5 = i3;
        if ((i2 & 6) == 0) {
            i4 = (b33Var5.h(z) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= b33Var5.h(z2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= b33Var5.h(z3) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= b33Var5.g(aq5Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= b33Var5.g(x46Var) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i4 |= b33Var5.g(r49Var) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= b33Var5.i(v13Var3) ? 1048576 : 524288;
        }
        int i6 = i4;
        if (b33Var5.S(i5 & 1, ((i5 & 306783379) == 306783378 && (i6 & 599187) == 599186) ? false : true)) {
            boolean zBooleanValue = ((Boolean) o42.M(aq5Var, b33Var5, (i6 >> 9) & 14).getValue()).booleanValue();
            dr3 dr3Var = dr3.Z;
            dr3 dr3Var2 = dr3.Y;
            dr3 dr3Var3 = dr3.X;
            dr3 dr3Var4 = zBooleanValue ? dr3Var3 : charSequence2.length() == 0 ? dr3Var2 : dr3Var;
            rh9 rh9Var = ((h75) b33Var5.k(j75.b)).b;
            b89 b89Var = rh9Var.j;
            b89 b89Var2 = rh9Var.l;
            long jB = b89Var.b();
            di7 di7Var = l91.u;
            boolean z9 = (di9.a(jB, k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var)) && !di9.a(b89Var2.b(), k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var))) || (!di9.a(b89Var.b(), k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var)) && di9.a(b89Var2.b(), k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var)));
            oe9 oe9VarA = kl8.A(dr3Var4, "TextFieldInputState", b33Var5, 48, 0);
            boolean z10 = x13Var != null && ((tm8Var instanceof l59) || (tm8Var instanceof k59));
            zh0 zh0Var2 = kf1.a;
            if (x13Var != null) {
                b33Var5.b0(994993276);
                hq2 hq2VarG0 = d6.g0(1, b33Var5);
                if (oe9VarA.h()) {
                    z4 = z9;
                    objM2 = fo0.m(b33Var5, 1666827533, false, oe9VarA);
                } else {
                    b33Var5.b0(1666573488);
                    boolean zG5 = b33Var5.g(oe9VarA);
                    objM2 = b33Var5.P();
                    if (zG5 || objM2 == zh0Var2) {
                        z88VarC = ww6.c();
                        h13VarE = z88VarC != null ? z88VarC.e() : null;
                        z88VarG = ww6.g(z88VarC);
                        z4 = z9;
                        try {
                            Object objC = oe9VarA.c();
                            ww6.v(z88VarC, z88VarG, h13VarE);
                            b33Var5.k0(objC);
                            objM2 = objC;
                        } finally {
                        }
                    } else {
                        z4 = z9;
                    }
                    b33Var5.q(false);
                }
                b33Var5.b0(1071902915);
                int iOrdinal3 = ((dr3) objM2).ordinal();
                if (iOrdinal3 == 0) {
                    b33Var5.q(false);
                    Float fValueOf = Float.valueOf(f);
                    zG3 = b33Var5.g(oe9VarA);
                    Object objP4 = b33Var5.P();
                    if (zG3 || objP4 == zh0Var2) {
                        objB = o98.b(new e91(oe9VarA, (byte) 14));
                        b33Var5.k0(objB);
                    } else {
                        objB = objP4;
                    }
                    dr3 dr3Var5 = (dr3) ((pj8) objB).getValue();
                    b33Var5.b0(1071902915);
                    iOrdinal2 = dr3Var5.ordinal();
                    if (iOrdinal2 == 0) {
                        b33Var5.q(false);
                        Float fValueOf2 = Float.valueOf(f);
                        zG4 = b33Var5.g(oe9VarA);
                        objP3 = b33Var5.P();
                        if (zG4 || objP3 == zh0Var2) {
                            objP3 = o98.b(new e91(oe9VarA, (byte) 15));
                            b33Var5.k0(objP3);
                        }
                        b33Var5.b0(1806589607);
                        b33Var5.q(false);
                        le9 le9VarL2 = kl8.l(oe9VarA, fValueOf, fValueOf2, hq2VarG0, bh9Var, b33Var5, 196608);
                        oe9Var = oe9VarA;
                        b33Var2 = b33Var5;
                        b33Var2.q(false);
                        le9Var = le9VarL2;
                    } else {
                        if (iOrdinal2 == 1) {
                            float f3 = z10 ? 0.0f : 1.0f;
                            b33Var5.q(false);
                            Float fValueOf22 = Float.valueOf(f3);
                            zG4 = b33Var5.g(oe9VarA);
                            objP3 = b33Var5.P();
                            if (zG4) {
                                objP3 = o98.b(new e91(oe9VarA, (byte) 15));
                                b33Var5.k0(objP3);
                                b33Var5.b0(1806589607);
                                b33Var5.q(false);
                                le9 le9VarL22 = kl8.l(oe9VarA, fValueOf, fValueOf22, hq2VarG0, bh9Var, b33Var5, 196608);
                                oe9Var = oe9VarA;
                                b33Var2 = b33Var5;
                                b33Var2.q(false);
                                le9Var = le9VarL22;
                            }
                        } else if (iOrdinal2 != 2) {
                            k91.d();
                            return;
                        }
                        b33Var5.q(false);
                        Float fValueOf222 = Float.valueOf(f3);
                        zG4 = b33Var5.g(oe9VarA);
                        objP3 = b33Var5.P();
                        if (zG4) {
                        }
                    }
                } else {
                    if (iOrdinal3 == 1) {
                        float f4 = z10 ? 0.0f : 1.0f;
                        b33Var5.q(false);
                        Float fValueOf3 = Float.valueOf(f4);
                        zG3 = b33Var5.g(oe9VarA);
                        Object objP42 = b33Var5.P();
                        if (zG3) {
                            objB = o98.b(new e91(oe9VarA, (byte) 14));
                            b33Var5.k0(objB);
                            dr3 dr3Var52 = (dr3) ((pj8) objB).getValue();
                            b33Var5.b0(1071902915);
                            iOrdinal2 = dr3Var52.ordinal();
                            if (iOrdinal2 == 0) {
                            }
                        }
                    } else if (iOrdinal3 != 2) {
                        k91.d();
                        return;
                    }
                    b33Var5.q(false);
                    Float fValueOf32 = Float.valueOf(f4);
                    zG3 = b33Var5.g(oe9VarA);
                    Object objP422 = b33Var5.P();
                    if (zG3) {
                    }
                }
            } else {
                z4 = z9;
                b33Var2 = b33Var5;
                oe9Var = oe9VarA;
                b33Var2.b0(995064483);
                b33Var2.q(false);
                le9Var = null;
            }
            if (v13Var2 != null) {
                b33Var2.b0(995155127);
                hq2 hq2VarG02 = d6.g0(4, b33Var2);
                hq2 hq2VarG03 = d6.g0(5, b33Var2);
                if (oe9Var.h()) {
                    hq2Var = hq2VarG02;
                    le9Var2 = le9Var;
                    z7 = z10;
                    objM = fo0.m(b33Var2, 1666827533, false, oe9Var);
                } else {
                    b33Var2.b0(1666573488);
                    boolean zG6 = b33Var2.g(oe9Var);
                    hq2Var = hq2VarG02;
                    objM = b33Var2.P();
                    if (zG6 || objM == zh0Var2) {
                        z88VarC = ww6.c();
                        h13VarE = z88VarC != null ? z88VarC.e() : null;
                        le9Var2 = le9Var;
                        z88VarG = ww6.g(z88VarC);
                        z7 = z10;
                        try {
                            Object objC2 = oe9Var.c();
                            ww6.v(z88VarC, z88VarG, h13VarE);
                            b33Var2.k0(objC2);
                            objM = objC2;
                        } finally {
                        }
                    } else {
                        le9Var2 = le9Var;
                        z7 = z10;
                    }
                    b33Var2.q(false);
                }
                b33Var2.b0(-2037958114);
                int iOrdinal4 = ((dr3) objM).ordinal();
                if (iOrdinal4 == 0) {
                    f = 1.0f;
                    b33Var2.q(false);
                    Float fValueOf4 = Float.valueOf(f);
                    zG = b33Var2.g(oe9Var);
                    objP = b33Var2.P();
                    if (zG || objP == zh0Var2) {
                        objP = o98.b(new e91(oe9Var, (byte) 18));
                        b33Var2.k0(objP);
                    }
                    dr3 dr3Var6 = (dr3) ((pj8) objP).getValue();
                    b33Var2.b0(-2037958114);
                    iOrdinal = dr3Var6.ordinal();
                    if (iOrdinal != 0) {
                        if (iOrdinal == 1) {
                            if (z7) {
                            }
                            b33Var2.q(z8);
                            Float fValueOf5 = Float.valueOf(f2);
                            zG2 = b33Var2.g(oe9Var);
                            objP2 = b33Var2.P();
                            if (!zG2 || objP2 == zh0Var2) {
                                objP2 = o98.b(new e91(oe9Var, (byte) 19));
                                b33Var2.k0(objP2);
                            }
                            je9 je9Var = (je9) ((pj8) objP2).getValue();
                            b33Var2.b0(-1370891590);
                            hq2 hq2Var2 = (!je9Var.c(dr3Var3, dr3Var2) && (je9Var.c(dr3Var2, dr3Var3) || je9Var.c(dr3Var, dr3Var2))) ? hq2VarG03 : hq2Var;
                            z5 = false;
                            b33Var2.q(false);
                            b33 b33Var6 = b33Var2;
                            oe9Var2 = oe9Var;
                            le9VarL = kl8.l(oe9Var2, fValueOf4, fValueOf5, hq2Var2, bh9Var, b33Var6, 196608);
                            b33Var3 = b33Var6;
                            b33Var3.q(false);
                        } else if (iOrdinal != 2) {
                            k91.d();
                            return;
                        }
                        z8 = false;
                        f2 = 0.0f;
                        b33Var2.q(z8);
                        Float fValueOf52 = Float.valueOf(f2);
                        zG2 = b33Var2.g(oe9Var);
                        objP2 = b33Var2.P();
                        if (!zG2) {
                            objP2 = o98.b(new e91(oe9Var, (byte) 19));
                            b33Var2.k0(objP2);
                            je9 je9Var2 = (je9) ((pj8) objP2).getValue();
                            b33Var2.b0(-1370891590);
                            if (je9Var2.c(dr3Var3, dr3Var2)) {
                                z5 = false;
                                b33Var2.q(false);
                                b33 b33Var62 = b33Var2;
                                oe9Var2 = oe9Var;
                                le9VarL = kl8.l(oe9Var2, fValueOf4, fValueOf52, hq2Var2, bh9Var, b33Var62, 196608);
                                b33Var3 = b33Var62;
                                b33Var3.q(false);
                            }
                        }
                    }
                    z8 = false;
                    f2 = 1.0f;
                    b33Var2.q(z8);
                    Float fValueOf522 = Float.valueOf(f2);
                    zG2 = b33Var2.g(oe9Var);
                    objP2 = b33Var2.P();
                    if (!zG2) {
                    }
                } else {
                    if (iOrdinal4 == 1) {
                        if (z7) {
                        }
                        b33Var2.q(false);
                        Float fValueOf42 = Float.valueOf(f);
                        zG = b33Var2.g(oe9Var);
                        objP = b33Var2.P();
                        if (zG) {
                            objP = o98.b(new e91(oe9Var, (byte) 18));
                            b33Var2.k0(objP);
                            dr3 dr3Var62 = (dr3) ((pj8) objP).getValue();
                            b33Var2.b0(-2037958114);
                            iOrdinal = dr3Var62.ordinal();
                            if (iOrdinal != 0) {
                            }
                            z8 = false;
                            f2 = 1.0f;
                            b33Var2.q(z8);
                            Float fValueOf5222 = Float.valueOf(f2);
                            zG2 = b33Var2.g(oe9Var);
                            objP2 = b33Var2.P();
                            if (!zG2) {
                            }
                        }
                    } else if (iOrdinal4 != 2) {
                        k91.d();
                        return;
                    }
                    f = 0.0f;
                    b33Var2.q(false);
                    Float fValueOf422 = Float.valueOf(f);
                    zG = b33Var2.g(oe9Var);
                    objP = b33Var2.P();
                    if (zG) {
                    }
                }
            } else {
                le9Var2 = le9Var;
                b33Var3 = b33Var2;
                oe9Var2 = oe9Var;
                z5 = false;
                b33Var3.b0(995231139);
                b33Var3.q(false);
                le9VarL = null;
            }
            b33Var3.b0(995398787);
            b33Var3.q(z5);
            if (x13Var == null) {
                b33Var3.b0(995475232);
                b33Var3.q(z5);
                b33Var4 = b33Var3;
                zh0Var = zh0Var2;
                s57Var = s57Var3;
                z6 = zBooleanValue;
                le9Var3 = le9Var2;
                ce1VarY = null;
                r49Var2 = r49Var;
            } else {
                b33Var3.b0(995475233);
                zh0Var = zh0Var2;
                s57Var = s57Var3;
                b33Var4 = b33Var3;
                z6 = zBooleanValue;
                le9Var3 = le9Var2;
                r49Var2 = r49Var;
                ce1VarY = rw.Y(-568812970, new x49(le9Var3, r49Var, z2, z3, z6, z4, oe9Var2, b89Var2, b89Var, x13Var), b33Var4);
                b33Var4.q(false);
            }
            long j = !z2 ? r49Var2.D : z3 ? r49Var2.E : z6 ? r49Var2.B : r49Var2.C;
            Object objP5 = b33Var4.P();
            if (objP5 == zh0Var) {
                hq hqVar = new hq(le9VarL, (byte) 13);
                z44 z44Var = o98.a;
                s57Var2 = s57Var;
                j12 j12Var = new j12(hqVar, s57Var2);
                b33Var4.k0(j12Var);
                objP5 = j12Var;
            } else {
                s57Var2 = s57Var;
            }
            pj8 pj8Var2 = (pj8) objP5;
            if (v13Var2 != null && charSequence.length() == 0 && ((Boolean) pj8Var2.getValue()).booleanValue()) {
                b33Var4.b0(996489057);
                ce1 ce1VarY2 = rw.Y(1789869489, new ma7(j, b89Var, v13Var2), b33Var4);
                b33Var4.q(false);
                ce1Var = ce1VarY2;
            } else {
                b33Var4.b0(996800730);
                b33Var4.q(false);
                ce1Var = null;
            }
            Object objP6 = b33Var4.P();
            byte b2 = 9;
            if (objP6 == zh0Var) {
                pj8Var = null;
                hq hqVar2 = new hq(pj8Var, b2);
                z44 z44Var2 = o98.a;
                j12 j12Var2 = new j12(hqVar2, s57Var2);
                b33Var4.k0(j12Var2);
                objP6 = j12Var2;
            } else {
                pj8Var = null;
            }
            b33Var4.b0(997244154);
            b33Var4.q(false);
            b33Var4.b0(997564570);
            b33Var4.q(false);
            b33Var4.b0(997719105);
            b33Var4.q(false);
            b33Var4.b0(997963168);
            b33Var4.q(false);
            b33Var4.b0(998217523);
            b33Var4.q(false);
            boolean zG7 = b33Var4.g(le9Var3);
            Object objP7 = b33Var4.P();
            if (zG7 || objP7 == zh0Var) {
                objP7 = new hq(le9Var3, (byte) 10);
                b33Var4.k0(objP7);
            }
            f13 f13Var = (f13) objP7;
            boolean zG8 = b33Var4.g(le9VarL);
            Object objP8 = b33Var4.P();
            if (zG8 || objP8 == zh0Var) {
                objP8 = new hq(le9VarL, (byte) 11);
                b33Var4.k0(objP8);
            }
            f13 f13Var2 = (f13) objP8;
            boolean zG9 = b33Var4.g(pj8Var);
            Object objP9 = b33Var4.P();
            if (zG9 || objP9 == zh0Var) {
                objP9 = new hq(pj8Var, (byte) 12);
                b33Var4.k0(objP9);
            }
            f13 f13Var3 = (f13) objP9;
            if (tm8Var instanceof k59) {
                b33Var4.b0(998651493);
                Object objP10 = b33Var4.P();
                if (objP10 == zh0Var) {
                    objP10 = n62.N(new f68(0L));
                    b33Var4.k0(objP10);
                }
                zq5 zq5Var = (zq5) objP10;
                b33Var = b33Var4;
                ce1 ce1VarY3 = rw.Y(-852893942, new kq6((Object) zq5Var, (Object) tm8Var, (Object) x46Var, (Object) v13Var3, (byte) 19), b33Var);
                k59 k59Var = (k59) tm8Var;
                d59 d59Var = new d59(f13Var);
                d59 d59Var2 = new d59(f13Var2);
                d59 d59Var3 = new d59(f13Var3);
                boolean zG10 = b33Var.g(f13Var);
                Object objP11 = b33Var.P();
                if (zG10 || objP11 == zh0Var) {
                    objP11 = new ip4(f13Var, zq5Var, (byte) 2);
                    b33Var.k0(objP11);
                }
                b(v13Var, charSequence, ce1Var, ce1VarY, pj8Var, pj8Var, pj8Var, pj8Var, z, k59Var, d59Var, d59Var2, d59Var3, (h13) objP11, ce1VarY3, pj8Var, x46Var, b33Var, (i5 & 112) | 6 | ((i5 << 6) & 896) | ((i6 << 27) & 1879048192), ((i5 >> 6) & 14) | 196608 | (29360128 & (i6 << 9)));
                b33Var.q(false);
            } else {
                b33 b33Var7 = b33Var4;
                ?? r35 = pj8Var;
                b33Var7.b0(1000371776);
                e(v13Var, charSequence, ce1VarY, ce1Var, r35, r35, r35, r35, z, tm8Var, new d59(f13Var), new d59(f13Var2), new d59(f13Var3), rw.Y(590261845, new hv3(v13Var3, (byte) 3), b33Var7), r35, x46Var, b33Var7, (i5 & 112) | 6 | ((i5 << 6) & 896) | ((i6 << 27) & 1879048192), ((i5 >> 6) & 14) | 24576 | (3670016 & (i6 << 6)));
                b33Var = b33Var7;
                b33Var.q(false);
            }
        } else {
            b33Var = b33Var5;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: z49
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(i | 1);
                    int iT02 = o42.t0(i2);
                    nl8.a(charSequence, v13Var, tm8Var, x13Var, v13Var2, z, z2, z3, aq5Var, x46Var, r49Var, v13Var3, (lf1) obj, iT0, iT02);
                    return dj9.a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0587  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x058e  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x05ca  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x05ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(final v13 v13Var, CharSequence charSequence, final x13 x13Var, v13 v13Var2, final v13 v13Var3, final v13 v13Var4, final v13 v13Var5, final v13 v13Var6, final boolean z, final k59 k59Var, final d59 d59Var, final d59 d59Var2, final d59 d59Var3, final h13 h13Var, final ce1 ce1Var, v13 v13Var7, x46 x46Var, lf1 lf1Var, final int i, final int i2) {
        int i3;
        int i4;
        il5 il5Var;
        v13 v13Var8;
        v13 v13Var9;
        CharSequence charSequence2;
        b33 b33Var;
        x46 x46Var2;
        float f;
        int i5;
        nb0 nb0Var;
        il5 il5Var2;
        int i6;
        zh0 zh0Var;
        y64 y64Var;
        boolean z2;
        v13 v13Var10;
        float f2;
        boolean z3;
        d59 d59Var4;
        boolean z4;
        Object objP;
        boolean z5;
        nb0 nb0Var2 = t.j0;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(720589198);
        int i7 = i & 6;
        il5 il5Var3 = il5.b;
        if (i7 == 0) {
            i3 = i | (b33Var2.g(il5Var3) ? 4 : 2);
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= b33Var2.i(v13Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= b33Var2.i(charSequence) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= b33Var2.i(x13Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= b33Var2.i(v13Var2) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= b33Var2.i(v13Var3) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= b33Var2.i(v13Var4) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= b33Var2.i(v13Var5) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= b33Var2.i(v13Var6) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= b33Var2.h(z) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (b33Var2.g(k59Var) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= (i2 & 64) == 0 ? b33Var2.g(d59Var) : b33Var2.i(d59Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= (i2 & 512) == 0 ? b33Var2.g(d59Var2) : b33Var2.i(d59Var2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= (i2 & 4096) == 0 ? b33Var2.g(d59Var3) : b33Var2.i(d59Var3) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= b33Var2.i(h13Var) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i4 |= b33Var2.i(ce1Var) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            il5Var = il5Var3;
            i4 |= b33Var2.i(v13Var7) ? 1048576 : 524288;
        } else {
            il5Var = il5Var3;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= b33Var2.g(x46Var) ? 8388608 : 4194304;
        }
        int i8 = i4;
        if (b33Var2.S(i3 & 1, ((i3 & 306783379) == 306783378 && (4793491 & i8) == 4793490) ? false : true)) {
            float fH = H(b33Var2);
            int i9 = i8 & 112;
            boolean zD = ((57344 & i8) == 16384) | ((i3 & 1879048192) == 536870912) | ((i8 & 14) == 4) | (i9 == 32 || ((i8 & 64) != 0 && b33Var2.g(d59Var))) | ((i8 & 896) == 256 || ((i8 & 512) != 0 && b33Var2.g(d59Var2))) | ((i8 & 7168) == 2048 || ((i8 & 4096) != 0 && b33Var2.g(d59Var3))) | ((29360128 & i8) == 8388608) | b33Var2.d(fH);
            Object objP2 = b33Var2.P();
            zh0 zh0Var2 = kf1.a;
            if (zD || objP2 == zh0Var2) {
                f = fH;
                i5 = i8;
                nb0Var = nb0Var2;
                il5Var2 = il5Var;
                i6 = i9;
                zh0Var = zh0Var2;
                b33Var = b33Var2;
                c36 c36Var = new c36(h13Var, z, k59Var, d59Var, d59Var2, d59Var3, x46Var, f);
                b33Var.k0(c36Var);
                objP2 = c36Var;
            } else {
                i5 = i8;
                f = fH;
                nb0Var = nb0Var2;
                il5Var2 = il5Var;
                i6 = i9;
                zh0Var = zh0Var2;
                b33Var = b33Var2;
            }
            c36 c36Var2 = (c36) objP2;
            y64 y64Var2 = (y64) b33Var.k(jg1.o);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, il5Var2);
            ff1.l.getClass();
            b33Var.e0();
            boolean z6 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z6) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            B(b33Var, ne1Var, c36Var2);
            ne1 ne1Var2 = t.N0;
            B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            B(b33Var, ne1Var3, numValueOf);
            y(b33Var);
            ne1 ne1Var4 = t.M0;
            B(b33Var, ne1Var4, ll5VarB);
            ce1Var.l(b33Var, Integer.valueOf((i5 >> 15) & 14));
            ok5 ok5Var = ok5.b;
            if (v13Var3 != null) {
                b33Var.b0(1958829341);
                ll5 ll5VarC = rr5.Z(il5Var2, "Leading").c(ok5Var);
                b85 b85VarC = de0.c(t.n0, false);
                int iHashCode2 = Long.hashCode(b33Var.U);
                sb6 sb6VarM2 = b33Var.m();
                ll5 ll5VarB2 = bi1.B(b33Var, ll5VarC);
                b33Var.e0();
                y64Var = y64Var2;
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                B(b33Var, ne1Var, b85VarC);
                B(b33Var, ne1Var2, sb6VarM2);
                fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
                B(b33Var, ne1Var4, ll5VarB2);
                v13Var3.l(b33Var, Integer.valueOf((i3 >> 15) & 14));
                b33Var.q(true);
                z2 = false;
                b33Var.q(false);
            } else {
                y64Var = y64Var2;
                z2 = false;
                b33Var.b0(1959075357);
                b33Var.q(false);
            }
            if (v13Var4 != null) {
                b33Var.b0(1959118075);
                ll5 ll5VarC2 = rr5.Z(il5Var2, "Trailing").c(ok5Var);
                b85 b85VarC2 = de0.c(t.n0, z2);
                int iHashCode3 = Long.hashCode(b33Var.U);
                sb6 sb6VarM3 = b33Var.m();
                ll5 ll5VarB3 = bi1.B(b33Var, ll5VarC2);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                B(b33Var, ne1Var, b85VarC2);
                B(b33Var, ne1Var2, sb6VarM3);
                fo0.t(iHashCode3, b33Var, ne1Var3, b33Var);
                B(b33Var, ne1Var4, ll5VarB3);
                v13Var4.l(b33Var, Integer.valueOf((i3 >> 18) & 14));
                b33Var.q(true);
                b33Var.q(false);
            } else {
                b33Var.b0(1959366013);
                b33Var.q(z2);
            }
            x46Var2 = x46Var;
            y64 y64Var3 = y64Var;
            float fY = rr5.y(x46Var2, y64Var3);
            float fX = rr5.x(x46Var2, y64Var3);
            if (v13Var3 != null) {
                fY = (fY - f) + 0.0f;
                if (fY < 0.0f) {
                    fY = 0.0f;
                }
            }
            float f3 = fY;
            if (v13Var4 != null) {
                fX = (fX - f) + 0.0f;
                if (fX < 0.0f) {
                    fX = 0.0f;
                }
            }
            if (v13Var5 != null) {
                b33Var.b0(1960069992);
                ll5 ll5VarJ0 = rr5.j0(l68.r(l68.j(rr5.Z(il5Var2, "Prefix"), 24.0f, 0.0f, 2)), f3, 0.0f, 2.0f, 0.0f, 10);
                b85 b85VarC3 = de0.c(nb0Var, false);
                int iHashCode4 = Long.hashCode(b33Var.U);
                sb6 sb6VarM4 = b33Var.m();
                ll5 ll5VarB4 = bi1.B(b33Var, ll5VarJ0);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                B(b33Var, ne1Var, b85VarC3);
                B(b33Var, ne1Var2, sb6VarM4);
                fo0.t(iHashCode4, b33Var, ne1Var3, b33Var);
                B(b33Var, ne1Var4, ll5VarB4);
                v13Var5.l(b33Var, Integer.valueOf((i3 >> 21) & 14));
                b33Var.q(true);
                b33Var.q(false);
            } else {
                b33Var.b0(1960397693);
                b33Var.q(false);
            }
            if (v13Var6 != null) {
                b33Var.b0(1960440938);
                f2 = fX;
                ll5 ll5VarJ02 = rr5.j0(l68.r(l68.j(rr5.Z(il5Var2, "Suffix"), 24.0f, 0.0f, 2)), 2.0f, 0.0f, f2, 0.0f, 10);
                b85 b85VarC4 = de0.c(nb0Var, false);
                int iHashCode5 = Long.hashCode(b33Var.U);
                sb6 sb6VarM5 = b33Var.m();
                ll5 ll5VarB5 = bi1.B(b33Var, ll5VarJ02);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                B(b33Var, ne1Var, b85VarC4);
                B(b33Var, ne1Var2, sb6VarM5);
                fo0.t(iHashCode5, b33Var, ne1Var3, b33Var);
                B(b33Var, ne1Var4, ll5VarB5);
                v13Var10 = v13Var6;
                v13Var10.l(b33Var, Integer.valueOf((i3 >> 24) & 14));
                b33Var.q(true);
                b33Var.q(false);
            } else {
                v13Var10 = v13Var6;
                f2 = fX;
                b33Var.b0(1960766717);
                b33Var.q(false);
            }
            ll5 ll5VarJ03 = rr5.j0(l68.r(l68.j(il5Var2, 24.0f, 0.0f, 2)), v13Var5 == null ? f3 : 0.0f, 0.0f, v13Var10 == null ? f2 : 0.0f, 0.0f, 10);
            if (x13Var != null) {
                b33Var.b0(1961136702);
                x13Var.d(rr5.Z(il5Var2, "Hint").c(ll5VarJ03), b33Var, Integer.valueOf((i3 >> 6) & 112));
                b33Var.q(false);
            } else {
                b33Var.b0(1961227997);
                b33Var.q(false);
            }
            charSequence2 = charSequence;
            ll5 ll5VarC3 = K(rr5.Z(il5Var2, "TextField"), charSequence2, (v13Var5 == null && v13Var10 == null) ? false : true).c(ll5VarJ03);
            b85 b85VarC5 = de0.c(nb0Var, true);
            int iHashCode6 = Long.hashCode(b33Var.U);
            sb6 sb6VarM6 = b33Var.m();
            ll5 ll5VarB6 = bi1.B(b33Var, ll5VarC3);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            B(b33Var, ne1Var, b85VarC5);
            B(b33Var, ne1Var2, sb6VarM6);
            fo0.t(iHashCode6, b33Var, ne1Var3, b33Var);
            B(b33Var, ne1Var4, ll5VarB6);
            v13Var.l(b33Var, Integer.valueOf((i3 >> 3) & 14));
            b33Var.q(true);
            if (v13Var2 != null) {
                b33Var.b0(1962015552);
                if (i6 != 32) {
                    if ((i5 & 64) != 0) {
                        d59Var4 = d59Var;
                        if (b33Var.i(d59Var4)) {
                        }
                        objP = b33Var.P();
                        if (z4 || objP == zh0Var) {
                            z5 = false;
                            objP = new v49(d59Var4, 0 == true ? 1 : 0);
                            b33Var.k0(objP);
                        } else {
                            z5 = false;
                        }
                        ll5 ll5VarC4 = rr5.Z(l68.r(y76.O(il5Var2, new vk8((f13) objP, (byte) 1))), "Label").c(il5Var2);
                        b85 b85VarC6 = de0.c(nb0Var, z5);
                        int iHashCode7 = Long.hashCode(b33Var.U);
                        sb6 sb6VarM7 = b33Var.m();
                        ll5 ll5VarB7 = bi1.B(b33Var, ll5VarC4);
                        b33Var.e0();
                        if (b33Var.T) {
                            b33Var.n0();
                        } else {
                            b33Var.l(do3Var);
                        }
                        B(b33Var, ne1Var, b85VarC6);
                        B(b33Var, ne1Var2, sb6VarM7);
                        fo0.t(iHashCode7, b33Var, ne1Var3, b33Var);
                        B(b33Var, ne1Var4, ll5VarB7);
                        v13Var8 = v13Var2;
                        v13Var8.l(b33Var, Integer.valueOf((i3 >> 12) & 14));
                        b33Var.q(true);
                        b33Var.q(false);
                    } else {
                        d59Var4 = d59Var;
                    }
                    z4 = false;
                    objP = b33Var.P();
                    if (z4) {
                        z5 = false;
                        objP = new v49(d59Var4, 0 == true ? 1 : 0);
                        b33Var.k0(objP);
                        ll5 ll5VarC42 = rr5.Z(l68.r(y76.O(il5Var2, new vk8((f13) objP, (byte) 1))), "Label").c(il5Var2);
                        b85 b85VarC62 = de0.c(nb0Var, z5);
                        int iHashCode72 = Long.hashCode(b33Var.U);
                        sb6 sb6VarM72 = b33Var.m();
                        ll5 ll5VarB72 = bi1.B(b33Var, ll5VarC42);
                        b33Var.e0();
                        if (b33Var.T) {
                        }
                        B(b33Var, ne1Var, b85VarC62);
                        B(b33Var, ne1Var2, sb6VarM72);
                        fo0.t(iHashCode72, b33Var, ne1Var3, b33Var);
                        B(b33Var, ne1Var4, ll5VarB72);
                        v13Var8 = v13Var2;
                        v13Var8.l(b33Var, Integer.valueOf((i3 >> 12) & 14));
                        b33Var.q(true);
                        b33Var.q(false);
                    }
                } else {
                    d59Var4 = d59Var;
                }
                z4 = true;
                objP = b33Var.P();
                if (z4) {
                }
            } else {
                v13Var8 = v13Var2;
                b33Var.b0(1962412445);
                b33Var.q(false);
            }
            if (v13Var7 != null) {
                b33Var.b0(1962460960);
                ll5 ll5VarE0 = rr5.e0(l68.r(l68.j(rr5.Z(il5Var2, "Supporting"), 16.0f, 0.0f, 2)), new z46(16.0f, 4.0f, 16.0f, 0.0f));
                b85 b85VarC7 = de0.c(nb0Var, false);
                int iHashCode8 = Long.hashCode(b33Var.U);
                sb6 sb6VarM8 = b33Var.m();
                ll5 ll5VarB8 = bi1.B(b33Var, ll5VarE0);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                B(b33Var, ne1Var, b85VarC7);
                B(b33Var, ne1Var2, sb6VarM8);
                fo0.t(iHashCode8, b33Var, ne1Var3, b33Var);
                B(b33Var, ne1Var4, ll5VarB8);
                v13Var9 = v13Var7;
                v13Var9.l(b33Var, Integer.valueOf((i5 >> 18) & 14));
                z3 = true;
                b33Var.q(true);
                b33Var.q(false);
            } else {
                v13Var9 = v13Var7;
                z3 = true;
                b33Var.b0(1962796349);
                b33Var.q(false);
            }
            b33Var.q(z3);
        } else {
            v13Var8 = v13Var2;
            v13Var9 = v13Var7;
            charSequence2 = charSequence;
            b33Var = b33Var2;
            x46Var2 = x46Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            final v13 v13Var11 = v13Var9;
            final v13 v13Var12 = v13Var8;
            final CharSequence charSequence3 = charSequence2;
            final x46 x46Var3 = x46Var2;
            zb7VarU.d = new v13() { // from class: w49
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(i | 1);
                    int iT02 = o42.t0(i2);
                    nl8.b(v13Var, charSequence3, x13Var, v13Var12, v13Var3, v13Var4, v13Var5, v13Var6, z, k59Var, d59Var, d59Var2, d59Var3, h13Var, ce1Var, v13Var11, x46Var3, (lf1) obj, iT0, iT02);
                    return dj9.a;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x023f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x038d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:204:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x03f6 A[PHI: r69
      0x03f6: PHI (r69v4 k69) = (r69v3 k69), (r69v3 k69), (r69v10 k69) binds: [B:223:0x0419, B:228:0x042a, B:214:0x03ee] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x04b4  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x04c7  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x04cd  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x050b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0519  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0541  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0596  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0598  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x05f6  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x05fc  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0622  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0626  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x062b  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0630  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x06b6  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x06e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(pj8 pj8Var, r49 r49Var, boolean z, boolean z2, boolean z3, boolean z4, oe9 oe9Var, b89 b89Var, b89 b89Var2, x13 x13Var, lf1 lf1Var, int i) {
        b89 b89Var3;
        x13 x13Var2;
        e86 e86Var;
        jk jkVar;
        b59 b59Var;
        zh0 zh0Var;
        long j;
        boolean z5;
        int i2;
        le9 le9VarL;
        Object objM;
        le9 le9Var;
        boolean z6;
        Object objP;
        boolean z7;
        Object objP2;
        float fFloatValue;
        ke8 ke8Var;
        ke8 ke8Var2;
        l69 l69Var;
        l69 l69Var2;
        boolean z8;
        k69 k69Var;
        k69 k69Var2;
        l69 pf0Var;
        ax2 ax2Var;
        ax2 ax2Var2;
        m69 m69Var;
        m69 m69Var2;
        g08 g08Var;
        le9 le9Var2;
        b59 b59Var2;
        m69 m69Var3;
        g08 g08Var2;
        g08 g08Var3;
        we6 we6Var;
        we6 we6Var2;
        o69 o69Var;
        o69 o69Var2;
        ne6 ne6Var;
        ne6 ne6Var2;
        ne6 ne6Var3;
        b89 b89VarA;
        z88 z88VarC;
        h13 h13VarE;
        z88 z88VarG;
        int i3;
        bh9 bh9Var;
        boolean z9;
        Object objM2;
        p81 p81Var;
        boolean z10;
        Object objP3;
        boolean z11;
        Object objP4;
        e86 e86Var2 = oe9Var.d;
        jk jkVar2 = jk.Z;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(376119213);
        int i4 = i | (b33Var.g(pj8Var) ? 4 : 2) | (b33Var.g(r49Var) ? 32 : 16) | (b33Var.h(z) ? 256 : 128) | (b33Var.h(z2) ? 2048 : 1024) | (b33Var.h(z3) ? 16384 : 8192) | (b33Var.h(z4) ? 131072 : 65536) | (b33Var.g(oe9Var) ? 1048576 : 524288) | (b33Var.g(b89Var) ? 8388608 : 4194304) | (b33Var.g(b89Var2) ? 67108864 : 33554432) | (b33Var.i(x13Var) ? 536870912 : 268435456);
        if (b33Var.S(i4 & 1, (i4 & 306783379) != 306783378)) {
            Object objP5 = b33Var.P();
            zh0 zh0Var2 = kf1.a;
            if (objP5 == zh0Var2) {
                objP5 = new b59();
                b33Var.k0(objP5);
            }
            b59 b59Var3 = (b59) objP5;
            long j2 = !z ? r49Var.z : z2 ? r49Var.A : z3 ? r49Var.x : r49Var.y;
            if (z4) {
                b33Var.b0(-601510006);
                long jB = b89Var.b();
                if (z4 && jB == 16) {
                    jB = j2;
                }
                long jB2 = b89Var2.b();
                if (z4 && jB2 == 16) {
                    jB2 = j2;
                }
                hq2 hq2VarG0 = d6.g0(4, b33Var);
                int i5 = ((i4 >> 18) & 14) | 384;
                dr3 dr3Var = (dr3) e86Var2.getValue();
                b33Var.b0(-759924327);
                int[] iArr = c59.a;
                long j3 = iArr[dr3Var.ordinal()] == 1 ? jB : jB2;
                b33Var.q(false);
                h91 h91VarF = p81.f(j3);
                boolean zG = b33Var.g(h91VarF);
                Object objP6 = b33Var.P();
                if (zG || objP6 == zh0Var2) {
                    objP6 = u06.i(jkVar2, new kk(h91VarF, (byte) 2), b33Var);
                }
                bh9 bh9Var2 = (bh9) objP6;
                int i6 = (i5 & 14) | 3072;
                if (oe9Var.h()) {
                    i3 = i6;
                    bh9Var = bh9Var2;
                    z9 = false;
                    objM2 = fo0.m(b33Var, 1666827533, false, oe9Var);
                } else {
                    b33Var.b0(1666573488);
                    i3 = i6;
                    boolean z12 = (((i6 & 14) ^ 6) > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
                    objM2 = b33Var.P();
                    if (z12 || objM2 == zh0Var2) {
                        z88VarC = ww6.c();
                        h13VarE = z88VarC != null ? z88VarC.e() : null;
                        bh9Var = bh9Var2;
                        z88VarG = ww6.g(z88VarC);
                        try {
                            Object objC = oe9Var.c();
                            ww6.v(z88VarC, z88VarG, h13VarE);
                            b33Var.k0(objC);
                            objM2 = objC;
                        } finally {
                        }
                    } else {
                        bh9Var = bh9Var2;
                    }
                    z9 = false;
                    b33Var.q(false);
                }
                b33Var.b0(-759924327);
                p81 p81VarF = u06.f(b33Var, z9, iArr[((dr3) objM2).ordinal()] == 1 ? jB : jB2);
                int i7 = i3 & 14;
                int i8 = i7 ^ 6;
                if (i8 <= 4 || !b33Var.g(oe9Var)) {
                    p81Var = p81VarF;
                    if ((i3 & 6) != 4) {
                        z10 = false;
                    }
                    objP3 = b33Var.P();
                    if (!z10 || objP3 == zh0Var2) {
                        objP3 = o98.b(new e91(oe9Var, (byte) 16));
                        b33Var.k0(objP3);
                    }
                    dr3 dr3Var2 = (dr3) ((pj8) objP3).getValue();
                    b33Var.b0(-759924327);
                    p81 p81VarF2 = u06.f(b33Var, false, iArr[dr3Var2.ordinal()] != 1 ? jB : jB2);
                    z11 = (i8 <= 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
                    objP4 = b33Var.P();
                    if (z11 || objP4 == zh0Var2) {
                        objP4 = o98.b(new e91(oe9Var, (byte) 17));
                        b33Var.k0(objP4);
                    }
                    b33Var.b0(1730286052);
                    b33Var.q(false);
                    int i9 = i7 | 196608;
                    zh0Var = zh0Var2;
                    j = j2;
                    i2 = 4;
                    z5 = false;
                    e86Var = e86Var2;
                    jkVar = jkVar2;
                    b59Var = b59Var3;
                    le9VarL = kl8.l(oe9Var, p81Var, p81VarF2, hq2VarG0, bh9Var, b33Var, i9);
                    b33Var.q(false);
                } else {
                    p81Var = p81VarF;
                }
                z10 = true;
                objP3 = b33Var.P();
                if (!z10) {
                    objP3 = o98.b(new e91(oe9Var, (byte) 16));
                    b33Var.k0(objP3);
                    dr3 dr3Var22 = (dr3) ((pj8) objP3).getValue();
                    b33Var.b0(-759924327);
                    p81 p81VarF22 = u06.f(b33Var, false, iArr[dr3Var22.ordinal()] != 1 ? jB : jB2);
                    if (i8 <= 4) {
                        objP4 = b33Var.P();
                        if (z11) {
                            objP4 = o98.b(new e91(oe9Var, (byte) 17));
                            b33Var.k0(objP4);
                            b33Var.b0(1730286052);
                            b33Var.q(false);
                            int i92 = i7 | 196608;
                            zh0Var = zh0Var2;
                            j = j2;
                            i2 = 4;
                            z5 = false;
                            e86Var = e86Var2;
                            jkVar = jkVar2;
                            b59Var = b59Var3;
                            le9VarL = kl8.l(oe9Var, p81Var, p81VarF22, hq2VarG0, bh9Var, b33Var, i92);
                            b33Var.q(false);
                        }
                    } else {
                        objP4 = b33Var.P();
                        if (z11) {
                        }
                    }
                }
            } else {
                e86Var = e86Var2;
                jkVar = jkVar2;
                b59Var = b59Var3;
                zh0Var = zh0Var2;
                j = j2;
                z5 = false;
                i2 = 4;
                b33Var.b0(-601031335);
                b33Var.q(false);
                le9VarL = null;
            }
            hq2 hq2VarG02 = d6.g0(i2, b33Var);
            int i10 = ((i4 >> 18) & 14) | 384;
            b33Var.b0(1139343725);
            b33Var.q(z5);
            h91 h91VarF2 = p81.f(j);
            boolean zG2 = b33Var.g(h91VarF2);
            Object objP7 = b33Var.P();
            if (zG2 || objP7 == zh0Var) {
                objP7 = u06.i(jkVar, new kk(h91VarF2, (byte) 2), b33Var);
            }
            bh9 bh9Var3 = (bh9) objP7;
            int i11 = (i10 & 14) | 3072;
            if (oe9Var.h()) {
                objM = fo0.m(b33Var, 1666827533, z5, oe9Var);
            } else {
                b33Var.b0(1666573488);
                boolean z13 = ((((i11 & 14) ^ 6) <= i2 || !b33Var.g(oe9Var)) && (i11 & 6) != i2) ? z5 : true;
                objM = b33Var.P();
                if (z13 || objM == zh0Var) {
                    z88VarC = ww6.c();
                    h13VarE = z88VarC != null ? z88VarC.e() : null;
                    z88VarG = ww6.g(z88VarC);
                    try {
                        Object objC2 = oe9Var.c();
                        ww6.v(z88VarC, z88VarG, h13VarE);
                        b33Var.k0(objC2);
                        objM = objC2;
                    } finally {
                    }
                }
                b33Var.q(z5);
            }
            b33Var.b0(1139343725);
            b33Var.q(z5);
            le9 le9Var3 = le9VarL;
            long j4 = j;
            p81 p81Var2 = new p81(j4);
            int i12 = i11 & 14;
            int i13 = i12 ^ 6;
            if (i13 <= 4 || !b33Var.g(oe9Var)) {
                le9Var = le9Var3;
                if ((i11 & 6) != 4) {
                    z6 = false;
                }
                objP = b33Var.P();
                if (!z6 || objP == zh0Var) {
                    objP = o98.b(new e91(oe9Var, (byte) 12));
                    b33Var.k0(objP);
                }
                b33Var.b0(1139343725);
                b33Var.q(false);
                p81 p81Var3 = new p81(j4);
                z7 = (i13 <= 4 && b33Var.g(oe9Var)) || (i11 & 6) == 4;
                objP2 = b33Var.P();
                if (z7 || objP2 == zh0Var) {
                    objP2 = o98.b(new e91(oe9Var, (byte) 13));
                    b33Var.k0(objP2);
                }
                b33Var.b0(-1207102280);
                b33Var.q(false);
                le9 le9Var4 = le9Var;
                le9 le9VarL2 = kl8.l(oe9Var, p81Var2, p81Var3, hq2VarG02, bh9Var3, b33Var, i12 | 196608);
                fFloatValue = pj8Var == null ? ((Number) pj8Var.getValue()).floatValue() : 1.0f;
                b89Var3 = b89Var2;
                ke8Var = b89Var3.a;
                ke8Var2 = b89Var.a;
                l69 l69Var3 = le8.c;
                l69Var = ke8Var.a;
                l69Var2 = ke8Var2.a;
                z8 = l69Var instanceof pf0;
                k69Var = k69.a;
                if (!z8 || (l69Var2 instanceof pf0)) {
                    k69Var2 = k69Var;
                    if (z8 || !(l69Var2 instanceof pf0)) {
                        pf0Var = (l69) le8.b(l69Var, l69Var2, fFloatValue);
                    } else {
                        pf0 pf0Var2 = (pf0) l69Var;
                        pf0 pf0Var3 = (pf0) l69Var2;
                        nf0 nf0Var = (nf0) le8.b(pf0Var2.a, pf0Var3.a, fFloatValue);
                        float fB = x32.B(pf0Var2.b, pf0Var3.b, fFloatValue);
                        if (nf0Var != null) {
                            if (nf0Var instanceof nb8) {
                                long jN = hl8.n(((nb8) nf0Var).a, fB);
                                pf0Var = jN != 16 ? new da1(jN) : k69Var2;
                            } else {
                                if (!(nf0Var instanceof b08)) {
                                    k91.d();
                                    return;
                                }
                                pf0Var = new pf0((b08) nf0Var, fB);
                            }
                        }
                    }
                    l69 l69Var4 = pf0Var;
                    aw2 aw2Var = (aw2) le8.b(ke8Var.f, ke8Var2.f, fFloatValue);
                    long jC = le8.c(ke8Var.b, ke8Var2.b, fFloatValue);
                    ax2Var = ke8Var.c;
                    if (ax2Var == null) {
                        ax2Var = ax2.i0;
                    }
                    ax2Var2 = ke8Var2.c;
                    if (ax2Var2 == null) {
                        ax2Var2 = ax2.i0;
                    }
                    ax2 ax2Var3 = new ax2(v62.B(x32.C(fFloatValue, ax2Var.X, ax2Var2.X), 1, 1000));
                    ww2 ww2Var = (ww2) le8.b(ke8Var.d, ke8Var2.d, fFloatValue);
                    xw2 xw2Var = (xw2) le8.b(ke8Var.e, ke8Var2.e, fFloatValue);
                    String str = (String) le8.b(ke8Var.g, ke8Var2.g, fFloatValue);
                    long jC2 = le8.c(ke8Var.h, ke8Var2.h, fFloatValue);
                    la0 la0Var = ke8Var.i;
                    float f = la0Var != null ? la0Var.a : 0.0f;
                    la0 la0Var2 = ke8Var2.i;
                    float fB2 = x32.B(f, la0Var2 != null ? la0Var2.a : 0.0f, fFloatValue);
                    m69Var = ke8Var.j;
                    m69 m69Var4 = m69.c;
                    if (m69Var == null) {
                        m69Var = m69Var4;
                    }
                    m69Var2 = ke8Var2.j;
                    if (m69Var2 != null) {
                        m69Var4 = m69Var2;
                    }
                    m69 m69Var5 = new m69(x32.B(m69Var.a, m69Var4.a, fFloatValue), x32.B(m69Var.b, m69Var4.b, fFloatValue));
                    vw4 vw4Var = (vw4) le8.b(ke8Var.k, ke8Var2.k, fFloatValue);
                    long jZ = k75.Z(ke8Var.l, ke8Var2.l, fFloatValue);
                    l49 l49Var = (l49) le8.b(ke8Var.m, ke8Var2.m, fFloatValue);
                    g08Var = ke8Var.n;
                    g08 g08Var4 = ke8Var2.n;
                    if (g08Var == null && g08Var4 == null) {
                        le9Var2 = le9Var4;
                        b59Var2 = b59Var;
                        m69Var3 = m69Var5;
                        g08Var2 = null;
                    } else {
                        if (g08Var != null) {
                            g08Var4.getClass();
                            float f2 = g08Var4.c;
                            long j5 = g08Var4.b;
                            m69Var3 = m69Var5;
                            long j6 = g08Var4.a;
                            le9Var2 = le9Var4;
                            b59Var2 = b59Var;
                            g08Var3 = new g08(k75.Z(p81.c(j6, 0.0f), j6, fFloatValue), w02.r0(j5, j5, fFloatValue), x32.B(f2, f2, fFloatValue));
                        } else {
                            le9Var2 = le9Var4;
                            b59Var2 = b59Var;
                            m69Var3 = m69Var5;
                            float f3 = g08Var.c;
                            long j7 = g08Var.b;
                            long j8 = g08Var.a;
                            if (g08Var4 == null) {
                                g08Var3 = new g08(k75.Z(j8, p81.c(j8, 0.0f), fFloatValue), w02.r0(j7, j7, fFloatValue), x32.B(f3, f3, fFloatValue));
                            } else {
                                g08Var2 = new g08(k75.Z(g08Var.a, g08Var4.a, fFloatValue), w02.r0(g08Var.b, g08Var4.b, fFloatValue), x32.B(g08Var.c, g08Var4.c, fFloatValue));
                            }
                        }
                        g08Var2 = g08Var3;
                    }
                    we6Var = ke8Var.o;
                    we6 we6Var3 = ke8Var2.o;
                    if (we6Var == null || we6Var3 != null) {
                        if (we6Var == null) {
                            we6Var = we6.a;
                        }
                        we6Var2 = we6Var;
                    } else {
                        we6Var2 = null;
                    }
                    ke8 ke8Var3 = new ke8(l69Var4, jC, ax2Var3, ww2Var, xw2Var, aw2Var, str, jC2, new la0(fB2), m69Var3, vw4Var, jZ, l49Var, g08Var2, we6Var2, (o92) le8.b(ke8Var.p, ke8Var2.p, fFloatValue));
                    s76 s76Var = b89Var3.b;
                    s76 s76Var2 = b89Var.b;
                    int i14 = t76.b;
                    int i15 = ((k39) le8.b(new k39(s76Var.a), new k39(s76Var2.a), fFloatValue)).a;
                    int i16 = ((n49) le8.b(new n49(s76Var.b), new n49(s76Var2.b), fFloatValue)).a;
                    long jC3 = le8.c(s76Var.c, s76Var2.c, fFloatValue);
                    o69Var = s76Var.d;
                    if (o69Var == null) {
                        o69Var = o69.c;
                    }
                    o69Var2 = s76Var2.d;
                    if (o69Var2 == null) {
                        o69Var2 = o69.c;
                    }
                    o69 o69Var3 = new o69(le8.c(o69Var.a, o69Var2.a, fFloatValue), le8.c(o69Var.b, o69Var2.b, fFloatValue));
                    ne6Var = s76Var.e;
                    ne6Var2 = s76Var2.e;
                    if (ne6Var == null || ne6Var2 != null) {
                        ne6 ne6Var4 = ne6.c;
                        if (ne6Var == null) {
                            ne6Var = ne6Var4;
                        }
                        boolean z14 = ne6Var.a;
                        if (ne6Var2 == null) {
                            ne6Var2 = ne6Var4;
                        }
                        boolean z15 = ne6Var2.a;
                        ne6Var3 = z14 != z15 ? ne6Var : new ne6(((zd2) le8.b(new zd2(ne6Var.b), new zd2(ne6Var2.b), fFloatValue)).a, ((Boolean) le8.b(Boolean.valueOf(z14), Boolean.valueOf(z15), fFloatValue)).booleanValue());
                    } else {
                        ne6Var3 = null;
                    }
                    b89 b89Var4 = new b89(ke8Var3, new s76(i15, i16, jC3, o69Var3, ne6Var3, (aj4) le8.b(s76Var.f, s76Var2.f, fFloatValue), ((vi4) le8.b(new vi4(s76Var.g), new vi4(s76Var2.g), fFloatValue)).a, ((dh3) le8.b(new dh3(s76Var.h), new dh3(s76Var2.h), fFloatValue)).a, (n79) le8.b(s76Var.i, s76Var2.i, fFloatValue)));
                    if (z4) {
                        b89VarA = b89Var4;
                    } else {
                        le9Var2.getClass();
                        b89VarA = b89.a(b89Var4, ((p81) le9Var2.l0.getValue()).a, 0L, null, null, null, null, 0L, null, 0, 0L, null, 0, 16777214);
                    }
                    x13Var2 = x13Var;
                    b33Var = b33Var;
                    d(((p81) le9VarL2.l0.getValue()).a, b89VarA, rw.Y(57043598, new ah8(x13Var2, b59Var2, (byte) 17), b33Var), b33Var, 384);
                } else {
                    k69Var2 = k69Var;
                    long jZ2 = k75.Z(l69Var.a(), l69Var2.a(), fFloatValue);
                    if (jZ2 != 16) {
                        pf0Var = new da1(jZ2);
                    }
                    l69 l69Var42 = pf0Var;
                    aw2 aw2Var2 = (aw2) le8.b(ke8Var.f, ke8Var2.f, fFloatValue);
                    long jC4 = le8.c(ke8Var.b, ke8Var2.b, fFloatValue);
                    ax2Var = ke8Var.c;
                    if (ax2Var == null) {
                    }
                    ax2Var2 = ke8Var2.c;
                    if (ax2Var2 == null) {
                    }
                    ax2 ax2Var32 = new ax2(v62.B(x32.C(fFloatValue, ax2Var.X, ax2Var2.X), 1, 1000));
                    ww2 ww2Var2 = (ww2) le8.b(ke8Var.d, ke8Var2.d, fFloatValue);
                    xw2 xw2Var2 = (xw2) le8.b(ke8Var.e, ke8Var2.e, fFloatValue);
                    String str2 = (String) le8.b(ke8Var.g, ke8Var2.g, fFloatValue);
                    long jC22 = le8.c(ke8Var.h, ke8Var2.h, fFloatValue);
                    la0 la0Var3 = ke8Var.i;
                    if (la0Var3 != null) {
                    }
                    la0 la0Var22 = ke8Var2.i;
                    float fB22 = x32.B(f, la0Var22 != null ? la0Var22.a : 0.0f, fFloatValue);
                    m69Var = ke8Var.j;
                    m69 m69Var42 = m69.c;
                    if (m69Var == null) {
                    }
                    m69Var2 = ke8Var2.j;
                    if (m69Var2 != null) {
                    }
                    m69 m69Var52 = new m69(x32.B(m69Var.a, m69Var42.a, fFloatValue), x32.B(m69Var.b, m69Var42.b, fFloatValue));
                    vw4 vw4Var2 = (vw4) le8.b(ke8Var.k, ke8Var2.k, fFloatValue);
                    long jZ3 = k75.Z(ke8Var.l, ke8Var2.l, fFloatValue);
                    l49 l49Var2 = (l49) le8.b(ke8Var.m, ke8Var2.m, fFloatValue);
                    g08Var = ke8Var.n;
                    g08 g08Var42 = ke8Var2.n;
                    if (g08Var == null) {
                        if (g08Var != null) {
                        }
                        g08Var2 = g08Var3;
                        we6Var = ke8Var.o;
                        we6 we6Var32 = ke8Var2.o;
                        if (we6Var == null) {
                            if (we6Var == null) {
                            }
                            we6Var2 = we6Var;
                            ke8 ke8Var32 = new ke8(l69Var42, jC4, ax2Var32, ww2Var2, xw2Var2, aw2Var2, str2, jC22, new la0(fB22), m69Var3, vw4Var2, jZ3, l49Var2, g08Var2, we6Var2, (o92) le8.b(ke8Var.p, ke8Var2.p, fFloatValue));
                            s76 s76Var3 = b89Var3.b;
                            s76 s76Var22 = b89Var.b;
                            int i142 = t76.b;
                            int i152 = ((k39) le8.b(new k39(s76Var3.a), new k39(s76Var22.a), fFloatValue)).a;
                            int i162 = ((n49) le8.b(new n49(s76Var3.b), new n49(s76Var22.b), fFloatValue)).a;
                            long jC32 = le8.c(s76Var3.c, s76Var22.c, fFloatValue);
                            o69Var = s76Var3.d;
                            if (o69Var == null) {
                            }
                            o69Var2 = s76Var22.d;
                            if (o69Var2 == null) {
                            }
                            o69 o69Var32 = new o69(le8.c(o69Var.a, o69Var2.a, fFloatValue), le8.c(o69Var.b, o69Var2.b, fFloatValue));
                            ne6Var = s76Var3.e;
                            ne6Var2 = s76Var22.e;
                            if (ne6Var == null) {
                                ne6 ne6Var42 = ne6.c;
                                if (ne6Var == null) {
                                }
                                boolean z142 = ne6Var.a;
                                if (ne6Var2 == null) {
                                }
                                boolean z152 = ne6Var2.a;
                                if (z142 != z152) {
                                }
                                b89 b89Var42 = new b89(ke8Var32, new s76(i152, i162, jC32, o69Var32, ne6Var3, (aj4) le8.b(s76Var3.f, s76Var22.f, fFloatValue), ((vi4) le8.b(new vi4(s76Var3.g), new vi4(s76Var22.g), fFloatValue)).a, ((dh3) le8.b(new dh3(s76Var3.h), new dh3(s76Var22.h), fFloatValue)).a, (n79) le8.b(s76Var3.i, s76Var22.i, fFloatValue)));
                                if (z4) {
                                }
                                x13Var2 = x13Var;
                                b33Var = b33Var;
                                d(((p81) le9VarL2.l0.getValue()).a, b89VarA, rw.Y(57043598, new ah8(x13Var2, b59Var2, (byte) 17), b33Var), b33Var, 384);
                            }
                        }
                    }
                }
            } else {
                le9Var = le9Var3;
            }
            z6 = true;
            objP = b33Var.P();
            if (!z6) {
                objP = o98.b(new e91(oe9Var, (byte) 12));
                b33Var.k0(objP);
                b33Var.b0(1139343725);
                b33Var.q(false);
                p81 p81Var32 = new p81(j4);
                if (i13 <= 4) {
                    objP2 = b33Var.P();
                    if (z7) {
                        objP2 = o98.b(new e91(oe9Var, (byte) 13));
                        b33Var.k0(objP2);
                        b33Var.b0(-1207102280);
                        b33Var.q(false);
                        le9 le9Var42 = le9Var;
                        le9 le9VarL22 = kl8.l(oe9Var, p81Var2, p81Var32, hq2VarG02, bh9Var3, b33Var, i12 | 196608);
                        if (pj8Var == null) {
                        }
                        b89Var3 = b89Var2;
                        ke8Var = b89Var3.a;
                        ke8Var2 = b89Var.a;
                        l69 l69Var32 = le8.c;
                        l69Var = ke8Var.a;
                        l69Var2 = ke8Var2.a;
                        z8 = l69Var instanceof pf0;
                        k69Var = k69.a;
                        if (z8) {
                            k69Var2 = k69Var;
                            if (z8) {
                                pf0Var = (l69) le8.b(l69Var, l69Var2, fFloatValue);
                                l69 l69Var422 = pf0Var;
                                aw2 aw2Var22 = (aw2) le8.b(ke8Var.f, ke8Var2.f, fFloatValue);
                                long jC42 = le8.c(ke8Var.b, ke8Var2.b, fFloatValue);
                                ax2Var = ke8Var.c;
                                if (ax2Var == null) {
                                }
                                ax2Var2 = ke8Var2.c;
                                if (ax2Var2 == null) {
                                }
                                ax2 ax2Var322 = new ax2(v62.B(x32.C(fFloatValue, ax2Var.X, ax2Var2.X), 1, 1000));
                                ww2 ww2Var22 = (ww2) le8.b(ke8Var.d, ke8Var2.d, fFloatValue);
                                xw2 xw2Var22 = (xw2) le8.b(ke8Var.e, ke8Var2.e, fFloatValue);
                                String str22 = (String) le8.b(ke8Var.g, ke8Var2.g, fFloatValue);
                                long jC222 = le8.c(ke8Var.h, ke8Var2.h, fFloatValue);
                                la0 la0Var32 = ke8Var.i;
                                if (la0Var32 != null) {
                                }
                                la0 la0Var222 = ke8Var2.i;
                                float fB222 = x32.B(f, la0Var222 != null ? la0Var222.a : 0.0f, fFloatValue);
                                m69Var = ke8Var.j;
                                m69 m69Var422 = m69.c;
                                if (m69Var == null) {
                                }
                                m69Var2 = ke8Var2.j;
                                if (m69Var2 != null) {
                                }
                                m69 m69Var522 = new m69(x32.B(m69Var.a, m69Var422.a, fFloatValue), x32.B(m69Var.b, m69Var422.b, fFloatValue));
                                vw4 vw4Var22 = (vw4) le8.b(ke8Var.k, ke8Var2.k, fFloatValue);
                                long jZ32 = k75.Z(ke8Var.l, ke8Var2.l, fFloatValue);
                                l49 l49Var22 = (l49) le8.b(ke8Var.m, ke8Var2.m, fFloatValue);
                                g08Var = ke8Var.n;
                                g08 g08Var422 = ke8Var2.n;
                                if (g08Var == null) {
                                }
                            }
                        }
                    }
                } else {
                    objP2 = b33Var.P();
                    if (z7) {
                    }
                }
            }
        } else {
            b89Var3 = b89Var2;
            x13Var2 = x13Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new x49(pj8Var, r49Var, z, z2, z3, z4, oe9Var, b89Var, b89Var3, x13Var2, i);
        }
    }

    public static final void d(long j, b89 b89Var, v13 v13Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(396611577);
        int i2 = (b33Var.f(j) ? 4 : 2) | i | (b33Var.g(b89Var) ? 32 : 16);
        if ((i & 384) == 0) {
            i2 |= b33Var.i(v13Var) ? 256 : 128;
        }
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            v62.p(j, b89Var, v13Var, b33Var, i2 & 1022);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new yz6(j, b89Var, v13Var, i, (byte) 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:242:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0518  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void e(v13 v13Var, CharSequence charSequence, final v13 v13Var2, final x13 x13Var, final v13 v13Var3, final v13 v13Var4, final v13 v13Var5, v13 v13Var6, final boolean z, final tm8 tm8Var, final d59 d59Var, final d59 d59Var2, final d59 d59Var3, final ce1 ce1Var, v13 v13Var7, x46 x46Var, lf1 lf1Var, final int i, final int i2) {
        int i3;
        int i4;
        v13 v13Var8;
        il5 il5Var;
        final v13 v13Var9;
        CharSequence charSequence2;
        v13 v13Var10;
        b33 b33Var;
        x46 x46Var2;
        Object n59Var;
        nb0 nb0Var;
        zh0 zh0Var;
        nb0 nb0Var2;
        int i5;
        il5 il5Var2;
        nb0 nb0Var3;
        y64 y64Var;
        boolean z2;
        v13 v13Var11;
        ne1 ne1Var;
        nb0 nb0Var4;
        boolean z3;
        d59 d59Var4;
        boolean z4;
        Object objP;
        byte b2;
        final v13 v13Var12 = v13Var6;
        nb0 nb0Var5 = t.n0;
        nb0 nb0Var6 = t.j0;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(908032139);
        int i6 = i & 6;
        il5 il5Var3 = il5.b;
        if (i6 == 0) {
            i3 = i | (b33Var2.g(il5Var3) ? 4 : 2);
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= b33Var2.i(v13Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= b33Var2.i(charSequence) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= b33Var2.i(v13Var2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= b33Var2.i(x13Var) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= b33Var2.i(v13Var3) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= b33Var2.i(v13Var4) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= b33Var2.i(v13Var5) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= b33Var2.i(v13Var12) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= b33Var2.h(z) ? 536870912 : 268435456;
        }
        int i7 = i3;
        if ((i2 & 6) == 0) {
            i4 = i2 | (b33Var2.g(tm8Var) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= (i2 & 64) == 0 ? b33Var2.g(d59Var) : b33Var2.i(d59Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= (i2 & 512) == 0 ? b33Var2.g(d59Var2) : b33Var2.i(d59Var2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= (i2 & 4096) == 0 ? b33Var2.g(d59Var3) : b33Var2.i(d59Var3) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            v13Var8 = ce1Var;
            i4 |= b33Var2.i(v13Var8) ? 16384 : 8192;
        } else {
            v13Var8 = ce1Var;
        }
        if ((i2 & 196608) == 0) {
            il5Var = il5Var3;
            i4 |= b33Var2.i(v13Var7) ? 131072 : 65536;
        } else {
            il5Var = il5Var3;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= b33Var2.g(x46Var) ? 1048576 : 524288;
        }
        int i8 = i4;
        if (b33Var2.S(i7 & 1, ((i7 & 306783379) == 306783378 && (599187 & i8) == 599186) ? false : true)) {
            float fV = v(b33Var2);
            int i9 = i8 & 112;
            boolean zD = ((3670016 & i8) == 1048576) | ((i7 & 1879048192) == 536870912) | ((i8 & 14) == 4) | (i9 == 32 || ((i8 & 64) != 0 && b33Var2.g(d59Var))) | ((i8 & 896) == 256 || ((i8 & 512) != 0 && b33Var2.g(d59Var2))) | ((i8 & 7168) == 2048 || ((i8 & 4096) != 0 && b33Var2.g(d59Var3))) | b33Var2.d(fV);
            Object objP2 = b33Var2.P();
            zh0 zh0Var2 = kf1.a;
            if (zD || objP2 == zh0Var2) {
                nb0Var = nb0Var5;
                zh0Var = zh0Var2;
                b33Var = b33Var2;
                nb0Var2 = nb0Var6;
                i5 = i9;
                il5Var2 = il5Var;
                x46Var2 = x46Var;
                n59Var = new n59(z, tm8Var, d59Var, d59Var2, d59Var3, x46Var2, fV);
                b33Var.k0(n59Var);
            } else {
                n59Var = objP2;
                zh0Var = zh0Var2;
                b33Var = b33Var2;
                nb0Var = nb0Var5;
                nb0Var2 = nb0Var6;
                i5 = i9;
                il5Var2 = il5Var;
                x46Var2 = x46Var;
            }
            n59 n59Var2 = (n59) n59Var;
            y64 y64Var2 = (y64) b33Var.k(jg1.o);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, il5Var2);
            ff1.l.getClass();
            b33Var.e0();
            boolean z5 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z5) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var2 = t.O0;
            B(b33Var, ne1Var2, n59Var2);
            ne1 ne1Var3 = t.N0;
            B(b33Var, ne1Var3, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var4 = t.P0;
            B(b33Var, ne1Var4, numValueOf);
            y(b33Var);
            ne1 ne1Var5 = t.M0;
            B(b33Var, ne1Var5, ll5VarB);
            v13Var8.l(b33Var, Integer.valueOf((i8 >> 12) & 14));
            ok5 ok5Var = ok5.b;
            if (v13Var3 != null) {
                b33Var.b0(-556998400);
                ll5 ll5VarZ = rr5.Z(il5Var2, "Leading");
                we3 we3Var = zs3.a;
                ll5 ll5VarC = ll5VarZ.c(ok5Var);
                nb0Var3 = nb0Var2;
                b85 b85VarC = de0.c(nb0Var, false);
                int iHashCode2 = Long.hashCode(b33Var.U);
                sb6 sb6VarM2 = b33Var.m();
                ll5 ll5VarB2 = bi1.B(b33Var, ll5VarC);
                b33Var.e0();
                y64Var = y64Var2;
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                B(b33Var, ne1Var2, b85VarC);
                B(b33Var, ne1Var3, sb6VarM2);
                fo0.t(iHashCode2, b33Var, ne1Var4, b33Var);
                B(b33Var, ne1Var5, ll5VarB2);
                v13Var3.l(b33Var, Integer.valueOf((i7 >> 15) & 14));
                b33Var.q(true);
                z2 = false;
                b33Var.q(false);
            } else {
                nb0Var3 = nb0Var2;
                y64Var = y64Var2;
                z2 = false;
                b33Var.b0(-556752384);
                b33Var.q(false);
            }
            if (v13Var4 != null) {
                b33Var.b0(-556709666);
                ll5 ll5VarZ2 = rr5.Z(il5Var2, "Trailing");
                we3 we3Var2 = zs3.a;
                ll5 ll5VarC2 = ll5VarZ2.c(ok5Var);
                b85 b85VarC2 = de0.c(nb0Var, z2);
                int iHashCode3 = Long.hashCode(b33Var.U);
                sb6 sb6VarM3 = b33Var.m();
                ll5 ll5VarB3 = bi1.B(b33Var, ll5VarC2);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                B(b33Var, ne1Var2, b85VarC2);
                B(b33Var, ne1Var3, sb6VarM3);
                fo0.t(iHashCode3, b33Var, ne1Var4, b33Var);
                B(b33Var, ne1Var5, ll5VarB3);
                v13Var11 = v13Var4;
                v13Var11.l(b33Var, Integer.valueOf((i7 >> 18) & 14));
                b33Var.q(true);
                b33Var.q(false);
            } else {
                v13Var11 = v13Var4;
                b33Var.b0(-556461728);
                b33Var.q(z2);
            }
            y64 y64Var3 = y64Var;
            float fY = rr5.y(x46Var2, y64Var3);
            float fX = rr5.x(x46Var2, y64Var3);
            float fH = H(b33Var);
            if (v13Var3 != null) {
                fY = (fY - fH) + 0.0f;
                if (fY < 0.0f) {
                    fY = 0.0f;
                }
            }
            float f = fY;
            if (v13Var11 != null) {
                fX = (fX - fH) + 0.0f;
                if (fX < 0.0f) {
                    fX = 0.0f;
                }
            }
            float f2 = fX;
            if (v13Var5 != null) {
                b33Var.b0(-555685333);
                ll5 ll5VarJ0 = rr5.j0(l68.r(l68.j(rr5.Z(il5Var2, "Prefix"), 24.0f, 0.0f, 2)), f, 0.0f, 2.0f, 0.0f, 10);
                nb0Var4 = nb0Var3;
                b85 b85VarC3 = de0.c(nb0Var4, false);
                ne1Var = ne1Var4;
                int iHashCode4 = Long.hashCode(b33Var.U);
                sb6 sb6VarM4 = b33Var.m();
                ll5 ll5VarB4 = bi1.B(b33Var, ll5VarJ0);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                B(b33Var, ne1Var2, b85VarC3);
                B(b33Var, ne1Var3, sb6VarM4);
                fo0.t(iHashCode4, b33Var, ne1Var, b33Var);
                B(b33Var, ne1Var5, ll5VarB4);
                v13Var5.l(b33Var, Integer.valueOf((i7 >> 21) & 14));
                b33Var.q(true);
                b33Var.q(false);
            } else {
                ne1Var = ne1Var4;
                nb0Var4 = nb0Var3;
                b33Var.b0(-555357632);
                b33Var.q(false);
            }
            if (v13Var6 != null) {
                b33Var.b0(-555314387);
                ll5 ll5VarJ02 = rr5.j0(l68.r(l68.j(rr5.Z(il5Var2, "Suffix"), 24.0f, 0.0f, 2)), 2.0f, 0.0f, f2, 0.0f, 10);
                b85 b85VarC4 = de0.c(nb0Var4, false);
                int iHashCode5 = Long.hashCode(b33Var.U);
                sb6 sb6VarM5 = b33Var.m();
                ll5 ll5VarB5 = bi1.B(b33Var, ll5VarJ02);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                B(b33Var, ne1Var2, b85VarC4);
                B(b33Var, ne1Var3, sb6VarM5);
                fo0.t(iHashCode5, b33Var, ne1Var, b33Var);
                B(b33Var, ne1Var5, ll5VarB5);
                v13Var12 = v13Var6;
                v13Var12.l(b33Var, Integer.valueOf((i7 >> 24) & 14));
                b33Var.q(true);
                b33Var.q(false);
            } else {
                v13Var12 = v13Var6;
                b33Var.b0(-554988608);
                b33Var.q(false);
            }
            ll5 ll5VarJ03 = rr5.j0(il5Var2, f, 0.0f, f2, 0.0f, 10);
            if (v13Var2 != null) {
                b33Var.b0(-554488733);
                ll5 ll5VarZ3 = rr5.Z(il5Var2, "Label");
                if (i5 != 32) {
                    if ((i8 & 64) != 0) {
                        d59Var4 = d59Var;
                        if (b33Var.i(d59Var4)) {
                        }
                        objP = b33Var.P();
                        if (z4 || objP == zh0Var) {
                            b2 = 1;
                            objP = new v49(d59Var4, b2);
                            b33Var.k0(objP);
                        } else {
                            b2 = 1;
                        }
                        ll5 ll5VarC3 = l68.r(y76.O(ll5VarZ3, new vk8((f13) objP, b2))).c(ll5VarJ03);
                        b85 b85VarC5 = de0.c(nb0Var4, false);
                        int iHashCode6 = Long.hashCode(b33Var.U);
                        sb6 sb6VarM6 = b33Var.m();
                        ll5 ll5VarB6 = bi1.B(b33Var, ll5VarC3);
                        b33Var.e0();
                        if (b33Var.T) {
                            b33Var.n0();
                        } else {
                            b33Var.l(do3Var);
                        }
                        B(b33Var, ne1Var2, b85VarC5);
                        B(b33Var, ne1Var3, sb6VarM6);
                        fo0.t(iHashCode6, b33Var, ne1Var, b33Var);
                        B(b33Var, ne1Var5, ll5VarB6);
                        v13Var2.l(b33Var, Integer.valueOf((i7 >> 9) & 14));
                        b33Var.q(true);
                        b33Var.q(false);
                    } else {
                        d59Var4 = d59Var;
                    }
                    z4 = false;
                    objP = b33Var.P();
                    if (z4) {
                        b2 = 1;
                        objP = new v49(d59Var4, b2);
                        b33Var.k0(objP);
                        ll5 ll5VarC32 = l68.r(y76.O(ll5VarZ3, new vk8((f13) objP, b2))).c(ll5VarJ03);
                        b85 b85VarC52 = de0.c(nb0Var4, false);
                        int iHashCode62 = Long.hashCode(b33Var.U);
                        sb6 sb6VarM62 = b33Var.m();
                        ll5 ll5VarB62 = bi1.B(b33Var, ll5VarC32);
                        b33Var.e0();
                        if (b33Var.T) {
                        }
                        B(b33Var, ne1Var2, b85VarC52);
                        B(b33Var, ne1Var3, sb6VarM62);
                        fo0.t(iHashCode62, b33Var, ne1Var, b33Var);
                        B(b33Var, ne1Var5, ll5VarB62);
                        v13Var2.l(b33Var, Integer.valueOf((i7 >> 9) & 14));
                        b33Var.q(true);
                        b33Var.q(false);
                    }
                } else {
                    d59Var4 = d59Var;
                }
                z4 = true;
                objP = b33Var.P();
                if (z4) {
                }
            } else {
                b33Var.b0(-554091840);
                b33Var.q(false);
            }
            ll5 ll5VarJ04 = rr5.j0(l68.r(l68.j(il5Var2, 24.0f, 0.0f, 2)), v13Var5 == null ? f : 0.0f, 0.0f, v13Var12 == null ? f2 : 0.0f, 0.0f, 10);
            if (x13Var != null) {
                b33Var.b0(-553721855);
                x13Var.d(rr5.Z(il5Var2, "Hint").c(ll5VarJ04), b33Var, Integer.valueOf((i7 >> 9) & 112));
                b33Var.q(false);
            } else {
                b33Var.b0(-553630560);
                b33Var.q(false);
            }
            charSequence2 = charSequence;
            ll5 ll5VarC4 = K(rr5.Z(il5Var2, "TextField"), charSequence2, (v13Var5 == null && v13Var12 == null) ? false : true).c(ll5VarJ04);
            b85 b85VarC6 = de0.c(nb0Var4, true);
            int iHashCode7 = Long.hashCode(b33Var.U);
            sb6 sb6VarM7 = b33Var.m();
            ll5 ll5VarB7 = bi1.B(b33Var, ll5VarC4);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            B(b33Var, ne1Var2, b85VarC6);
            B(b33Var, ne1Var3, sb6VarM7);
            fo0.t(iHashCode7, b33Var, ne1Var, b33Var);
            B(b33Var, ne1Var5, ll5VarB7);
            v13Var9 = v13Var;
            v13Var9.l(b33Var, Integer.valueOf((i7 >> 3) & 14));
            b33Var.q(true);
            if (v13Var7 != null) {
                b33Var.b0(-553246997);
                ll5 ll5VarE0 = rr5.e0(l68.r(l68.j(rr5.Z(il5Var2, "Supporting"), 16.0f, 0.0f, 2)), new z46(16.0f, 4.0f, 16.0f, 0.0f));
                b85 b85VarC7 = de0.c(nb0Var4, false);
                int iHashCode8 = Long.hashCode(b33Var.U);
                sb6 sb6VarM8 = b33Var.m();
                ll5 ll5VarB8 = bi1.B(b33Var, ll5VarE0);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                B(b33Var, ne1Var2, b85VarC7);
                B(b33Var, ne1Var3, sb6VarM8);
                fo0.t(iHashCode8, b33Var, ne1Var, b33Var);
                B(b33Var, ne1Var5, ll5VarB8);
                v13Var10 = v13Var7;
                v13Var10.l(b33Var, Integer.valueOf((i8 >> 15) & 14));
                z3 = true;
                b33Var.q(true);
                b33Var.q(false);
            } else {
                v13Var10 = v13Var7;
                z3 = true;
                b33Var.b0(-552857792);
                b33Var.q(false);
            }
            b33Var.q(z3);
        } else {
            v13Var9 = v13Var;
            charSequence2 = charSequence;
            v13Var10 = v13Var7;
            b33Var = b33Var2;
            x46Var2 = x46Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            final CharSequence charSequence3 = charSequence2;
            final x46 x46Var3 = x46Var2;
            final v13 v13Var13 = v13Var10;
            zb7VarU.d = new v13() { // from class: y49
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(i | 1);
                    int iT02 = o42.t0(i2);
                    nl8.e(v13Var9, charSequence3, v13Var2, x13Var, v13Var3, v13Var4, v13Var5, v13Var12, z, tm8Var, d59Var, d59Var2, d59Var3, ce1Var, v13Var13, x46Var3, (lf1) obj, iT0, iT02);
                    return dj9.a;
                }
            };
        }
    }

    public static Bitmap f(Bitmap bitmap, float f) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        if (f < 0.6f) {
            return bitmap;
        }
        float fMax = Math.max(1.0f, f / 3.0f);
        int iMax = Math.max(4, k75.m0(bitmap.getWidth() / fMax));
        int iMax2 = Math.max(4, k75.m0(bitmap.getHeight() / fMax));
        int i10 = 1;
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, iMax, iMax2, true);
        bitmapCreateScaledBitmap.getClass();
        int iMax3 = Math.max(1, k75.m0((f / fMax) / 1.7f));
        int i11 = iMax * iMax2;
        int[] iArr = new int[i11];
        int i12 = 0;
        bitmapCreateScaledBitmap.getPixels(iArr, 0, iMax, 0, 0, iMax, iMax2);
        int[] iArr2 = new int[i11];
        int i13 = 0;
        while (i13 < 3) {
            int i14 = (iMax3 * 2) + i10;
            int i15 = i12;
            while (i15 < iMax2) {
                int i16 = i15 * iMax;
                int i17 = -iMax3;
                if (i17 <= iMax3) {
                    i6 = i12;
                    i7 = i6;
                    i8 = i7;
                    i9 = i8;
                    while (true) {
                        i5 = i10;
                        int i18 = iArr[v62.B(i17, i12, iMax - 1) + i16];
                        i6 += i18 >>> 24;
                        i7 += (i18 >> 16) & 255;
                        i8 += (i18 >> 8) & 255;
                        i9 += i18 & 255;
                        if (i17 == iMax3) {
                            break;
                        }
                        i17++;
                        i10 = i5;
                        i12 = 0;
                    }
                } else {
                    i5 = i10;
                    i6 = 0;
                    i7 = 0;
                    i8 = 0;
                    i9 = 0;
                }
                int i19 = 0;
                while (i19 < iMax) {
                    iArr2[i16 + i19] = ((i6 / i14) << 24) | ((i7 / i14) << 16) | ((i8 / i14) << 8) | (i9 / i14);
                    int i20 = iMax - 1;
                    int i21 = i19;
                    int i22 = iArr[v62.B(i19 - iMax3, 0, i20) + i16];
                    int i23 = iArr[v62.B(i21 + iMax3 + 1, 0, i20) + i16];
                    i6 += (i23 >>> 24) - (i22 >>> 24);
                    i7 += ((i23 >> 16) & 255) - ((i22 >> 16) & 255);
                    i8 = (((i23 >> 8) & 255) - ((i22 >> 8) & 255)) + i8;
                    i9 = ((i23 & 255) - (i22 & 255)) + i9;
                    i19 = i21 + 1;
                    iArr2 = iArr2;
                }
                i15++;
                i10 = i5;
                i12 = 0;
            }
            int i24 = i10;
            int[] iArr3 = iArr2;
            int i25 = 0;
            while (i25 < iMax) {
                int i26 = -iMax3;
                if (i26 <= iMax3) {
                    int i27 = i26;
                    i = 0;
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                    while (true) {
                        int i28 = iArr3[(v62.B(i27, 0, iMax2 - 1) * iMax) + i25];
                        i += i28 >>> 24;
                        i2 += (i28 >> 16) & 255;
                        i3 += (i28 >> 8) & 255;
                        i4 += i28 & 255;
                        if (i27 == iMax3) {
                            break;
                        }
                        i27++;
                    }
                } else {
                    i = 0;
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                }
                int i29 = i4;
                int i30 = i3;
                int i31 = i2;
                int i32 = i;
                int i33 = 0;
                while (i33 < iMax2) {
                    iArr[(i33 * iMax) + i25] = ((i32 / i14) << 24) | ((i31 / i14) << 16) | ((i30 / i14) << 8) | (i29 / i14);
                    int i34 = iMax2 - 1;
                    int i35 = iMax3;
                    int i36 = iArr3[(v62.B(i33 - iMax3, 0, i34) * iMax) + i25];
                    int i37 = i25;
                    int i38 = iArr3[(v62.B(i33 + i35 + 1, 0, i34) * iMax) + i37];
                    i32 += (i38 >>> 24) - (i36 >>> 24);
                    i31 += ((i38 >> 16) & 255) - ((i36 >> 16) & 255);
                    i30 += ((i38 >> 8) & 255) - ((i36 >> 8) & 255);
                    i29 += (i38 & 255) - (i36 & 255);
                    i33++;
                    iMax3 = i35;
                    i25 = i37;
                }
                i25++;
            }
            i13++;
            i10 = i24;
            iArr2 = iArr3;
            i12 = 0;
        }
        if (bitmapCreateScaledBitmap == bitmap) {
            bitmapCreateScaledBitmap = Bitmap.createBitmap(iMax, iMax2, Bitmap.Config.ARGB_8888);
        }
        bitmapCreateScaledBitmap.getClass();
        bitmapCreateScaledBitmap.setPixels(iArr, 0, iMax, 0, 0, iMax, iMax2);
        return bitmapCreateScaledBitmap;
    }

    public static int[] g(int i, int i2, int[] iArr) {
        ArrayList arrayList = new ArrayList((i + i2) * 2);
        for (int i3 = 0; i3 < i; i3++) {
            arrayList.add(Integer.valueOf(iArr[i3]));
            arrayList.add(Integer.valueOf(iArr[((i2 - 1) * i) + i3]));
        }
        int i4 = i2 - 1;
        for (int i5 = 1; i5 < i4; i5++) {
            int i6 = i5 * i;
            arrayList.add(Integer.valueOf(iArr[i6]));
            arrayList.add(Integer.valueOf(iArr[(i6 + i) - 1]));
        }
        return i81.r1(arrayList);
    }

    public static final float h(int i, ArrayList arrayList) {
        int size = arrayList.size();
        float fMin = Float.MAX_VALUE;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            fMin = Math.min(fMin, k(i, ((Number) obj).intValue()));
        }
        return fMin;
    }

    public static final void i(boolean[] zArr, int[] iArr, float f, ArrayDeque arrayDeque, ArrayList arrayList, int i) {
        if (zArr[i] || h(iArr[i], arrayList) > f) {
            return;
        }
        zArr[i] = true;
        arrayDeque.add(Integer.valueOf(i));
    }

    public static int j(float f, int i) {
        return Color.rgb(k75.m0(Color.red(i) * f), k75.m0(Color.green(i) * f), k75.m0(Color.blue(i) * f));
    }

    public static float k(int i, int i2) {
        int i3 = ((i >> 16) & 255) - ((i2 >> 16) & 255);
        int i4 = ((i >> 8) & 255) - ((i2 >> 8) & 255);
        int i5 = (i & 255) - (i2 & 255);
        return (float) Math.sqrt((i5 * i5) + (i4 * i4) + (i3 * i3));
    }

    public static Bitmap l(Context context, Uri uri, final long j, final int i, final lt9 lt9Var) {
        uri.getClass();
        return (Bitmap) L(context, uri, new h13() { // from class: kt9
            @Override // defpackage.h13
            public final Object b(Object obj) {
                MediaMetadataRetriever mediaMetadataRetriever = (MediaMetadataRetriever) obj;
                mediaMetadataRetriever.getClass();
                return nl8.q(mediaMetadataRetriever, j, i, lt9Var);
            }
        });
    }

    public static final lb0 m(tm8 tm8Var) {
        lb0 lb0Var = t.v0;
        if ((tm8Var instanceof l59) || (tm8Var instanceof k59)) {
            return lb0Var;
        }
        w57.g("Unknown position: ", tm8Var);
        return null;
    }

    public static final lb0 n(tm8 tm8Var) {
        lb0 lb0Var = t.v0;
        if ((tm8Var instanceof l59) || (tm8Var instanceof k59)) {
            return lb0Var;
        }
        w57.g("Unknown position: ", tm8Var);
        return null;
    }

    public static final hl3 o() {
        hl3 hl3Var = a;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.ThumbDown", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarE = um2.e(10.88f, 21.94f, 5.53f, -5.54f);
        w86VarE.e(0.37f, -0.37f, 0.58f, -0.88f, 0.58f, -1.41f);
        w86VarE.m(5.0f);
        w86VarE.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        w86VarE.f(6.0f);
        w86VarE.e(-0.8f, 0.0f, -1.52f, 0.48f, -1.83f, 1.21f);
        w86VarE.h(0.91f, 11.82f);
        w86VarE.d(0.06f, 13.8f, 1.51f, 16.0f, 3.66f, 16.0f);
        w86VarE.g(5.65f);
        w86VarE.i(-0.95f, 4.58f);
        w86VarE.e(-0.1f, 0.5f, 0.05f, 1.01f, 0.41f, 1.37f);
        w86VarE.e(0.59f, 0.58f, 1.53f, 0.58f, 2.11f, -0.01f);
        w86VarE.c();
        w86VarE.j(21.0f, 3.0f);
        w86VarE.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        w86VarE.n(8.0f);
        w86VarE.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        w86VarE.l(2.0f, -0.9f, 2.0f, -2.0f);
        w86VarE.m(5.0f);
        w86VarE.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        w86VarE.c();
        gl3.c(gl3Var, w86VarE.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        a = hl3VarD;
        return hl3VarD;
    }

    public static final hl3 p() {
        hl3 hl3Var = b;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Translate", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(12.65f, 15.67f);
        w86VarD.e(0.14f, -0.36f, 0.05f, -0.77f, -0.23f, -1.05f);
        w86VarD.i(-2.09f, -2.06f);
        w86VarD.i(0.03f, -0.03f);
        w86VarD.e(1.74f, -1.94f, 2.98f, -4.17f, 3.71f, -6.53f);
        w86VarD.g(1.94f);
        w86VarD.e(0.54f, 0.0f, 0.99f, -0.45f, 0.99f, -0.99f);
        w86VarD.n(-0.02f);
        w86VarD.e(0.0f, -0.54f, -0.45f, -0.99f, -0.99f, -0.99f);
        w86VarD.h(10.0f, 4.0f);
        w86VarD.h(10.0f, 3.0f);
        w86VarD.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        w86VarD.l(-1.0f, 0.45f, -1.0f, 1.0f);
        w86VarD.n(1.0f);
        w86VarD.h(1.99f, 4.0f);
        w86VarD.e(-0.54f, 0.0f, -0.99f, 0.45f, -0.99f, 0.99f);
        w86VarD.e(0.0f, 0.55f, 0.45f, 0.99f, 0.99f, 0.99f);
        w86VarD.g(10.18f);
        w86VarD.d(11.5f, 7.92f, 10.44f, 9.75f, 9.0f, 11.35f);
        w86VarD.e(-0.81f, -0.89f, -1.49f, -1.86f, -2.06f, -2.88f);
        w86VarD.e(-0.16f, -0.29f, -0.45f, -0.47f, -0.78f, -0.47f);
        w86VarD.e(-0.69f, 0.0f, -1.13f, 0.75f, -0.79f, 1.35f);
        w86VarD.e(0.63f, 1.13f, 1.4f, 2.21f, 2.3f, 3.21f);
        w86VarD.h(3.3f, 16.87f);
        w86VarD.e(-0.4f, 0.39f, -0.4f, 1.03f, 0.0f, 1.42f);
        w86VarD.e(0.39f, 0.39f, 1.02f, 0.39f, 1.42f, 0.0f);
        w86VarD.h(9.0f, 14.0f);
        w86VarD.i(2.02f, 2.02f);
        w86VarD.e(0.51f, 0.51f, 1.38f, 0.32f, 1.63f, -0.35f);
        w86VarD.c();
        w86VarD.j(17.5f, 10.0f);
        w86VarD.e(-0.6f, 0.0f, -1.14f, 0.37f, -1.35f, 0.94f);
        w86VarD.i(-3.67f, 9.8f);
        w86VarD.e(-0.24f, 0.61f, 0.22f, 1.26f, 0.87f, 1.26f);
        w86VarD.e(0.39f, 0.0f, 0.74f, -0.24f, 0.88f, -0.61f);
        w86VarD.i(0.89f, -2.39f);
        w86VarD.g(4.75f);
        w86VarD.i(0.9f, 2.39f);
        w86VarD.e(0.14f, 0.36f, 0.49f, 0.61f, 0.88f, 0.61f);
        w86VarD.e(0.65f, 0.0f, 1.11f, -0.65f, 0.88f, -1.26f);
        w86VarD.i(-3.67f, -9.8f);
        w86VarD.e(-0.22f, -0.57f, -0.76f, -0.94f, -1.36f, -0.94f);
        w86VarD.c();
        w86VarD.j(15.88f, 17.0f);
        w86VarD.i(1.62f, -4.33f);
        w86VarD.h(19.12f, 17.0f);
        w86VarD.g(-3.24f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        b = hl3VarD;
        return hl3VarD;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap q(MediaMetadataRetriever mediaMetadataRetriever, long j, int i, lt9 lt9Var) {
        Bitmap bitmap;
        Bitmap frameAtTime;
        int i2 = lt9Var.b;
        int i3 = lt9Var.c;
        long j2 = 1000 * j;
        try {
            if (Build.VERSION.SDK_INT >= 27) {
                int iMin = Math.min(i, Math.max(i2, i3));
                frameAtTime = mediaMetadataRetriever.getScaledFrameAtTime(j2, 3, iMin, iMin);
            } else {
                frameAtTime = mediaMetadataRetriever.getFrameAtTime(j2, 3);
            }
            bitmap = frameAtTime;
        } catch (OutOfMemoryError unused) {
            bitmap = null;
            if (bitmap == null) {
            }
        } catch (RuntimeException e) {
            Log.w("AuvalysPoster", fo0.p(j, "frame at ", " ms failed"), e);
            bitmap = null;
            if (bitmap == null) {
            }
        }
        if (bitmap == null) {
            return null;
        }
        boolean z = i3 > i2;
        boolean z2 = bitmap.getHeight() > bitmap.getWidth();
        if (i2 != i3 && z != z2) {
            Matrix matrix = new Matrix();
            matrix.postRotate(lt9Var.d);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
            if (bitmapCreateBitmap != bitmap) {
                bitmap.recycle();
            }
            bitmapCreateBitmap.getClass();
            bitmap = bitmapCreateBitmap;
        }
        int iMax = Math.max(bitmap.getWidth(), bitmap.getHeight());
        if (iMax > i) {
            float f = i / iMax;
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, u06.b(bitmap.getWidth(), f, 1), u06.b(bitmap.getHeight(), f, 1), true);
            if (bitmapCreateScaledBitmap != bitmap) {
                bitmap.recycle();
            }
            bitmapCreateScaledBitmap.getClass();
            bitmap = bitmapCreateScaledBitmap;
        }
        Bitmap.Config config = bitmap.getConfig();
        Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
        if (config == config2) {
            return bitmap;
        }
        Bitmap bitmapCopy = bitmap.copy(config2, false);
        bitmap.recycle();
        bitmapCopy.getClass();
        return bitmapCopy;
    }

    public static void r(Canvas canvas, RectF rectF, float f, float f2, float f3) {
        float f4 = 0.9f * f2;
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(f4);
        paint.setShader(new LinearGradient(rectF.left, rectF.top, rectF.right, rectF.bottom, new int[]{Color.argb(k75.m0(((f3 * 0.6f) + 0.35f) * 255.0f), 255, 255, 255), Color.argb(k75.m0(30.599998f), 255, 255, 255), Color.argb(k75.m0(12.75f), 255, 255, 255), Color.argb(k75.m0(30.599998f), 255, 255, 255), Color.argb(k75.m0(((0.5f * f3) + 0.25f) * 255.0f), 255, 255, 255)}, new float[]{0.0f, 0.3f, 0.5f, 0.7f, 1.0f}, Shader.TileMode.CLAMP));
        RectF rectF2 = new RectF(rectF);
        float f5 = f4 / 2.0f;
        rectF2.inset(f5, f5);
        float f6 = f - f5;
        canvas.drawRoundRect(rectF2, Math.max(0.0f, f6), Math.max(0.0f, f6), paint);
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setStrokeWidth(f2 * 0.6f);
        paint2.setColor(Color.argb(k75.m0(((0.06f * f3) + 0.04f) * 255.0f), 255, 255, 255));
        float f7 = (1.4f * f2) + f4;
        RectF rectF3 = new RectF(rectF);
        rectF3.inset(f7, f7);
        float f8 = f - f7;
        canvas.drawRoundRect(rectF3, Math.max(0.0f, f8), Math.max(0.0f, f8), paint2);
    }

    public static final void s(lf1 lf1Var, Integer num) {
        ne1 ne1Var = t.P0;
        if (((b33) lf1Var).T) {
            ((b33) lf1Var).b(ne1Var, num);
        }
    }

    public static boolean t(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            String str2 = Build.MODEL;
            str2.getClass();
            String upperCase = str2.toUpperCase(Locale.ROOT);
            upperCase.getClass();
            if (zp8.N(upperCase, str, false)) {
                return true;
            }
        }
        return false;
    }

    public static int u(float f, int i) {
        return Color.rgb(k75.m0(((255 - Color.red(i)) * f) + Color.red(i)), k75.m0(((255 - Color.green(i)) * f) + Color.green(i)), k75.m0(((255 - Color.blue(i)) * f) + Color.blue(i)));
    }

    public static final float v(lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        long j = ((h75) b33Var.k(j75.b)).b.l.b.c;
        long jG = hk8.g(16.0d);
        if ((1095216660480L & j) != 4294967296L) {
            j = jG;
        }
        return (((r02) b33Var.k(jg1.i)).Q(j) / 2.0f) + 0.0f;
    }

    public static ArrayList w(int i, int[] iArr) {
        Object obj;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (int i3 : iArr) {
            if ((i3 >>> 24) >= 128) {
                int size = arrayList.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size) {
                        obj = null;
                        break;
                    }
                    obj = arrayList.get(i4);
                    i4++;
                    if (k(((ml8) obj).a(), i3) <= 26.0f) {
                        break;
                    }
                }
                ml8 ml8Var = (ml8) obj;
                if (ml8Var != null) {
                    ml8Var.a += (i3 >> 16) & 255;
                    ml8Var.b += (i3 >> 8) & 255;
                    ml8Var.c += i3 & 255;
                    ml8Var.d++;
                } else if (arrayList.size() < 48) {
                    ml8 ml8Var2 = new ml8();
                    ml8Var2.a = (i3 >> 16) & 255;
                    ml8Var2.b = (i3 >> 8) & 255;
                    ml8Var2.c = i3 & 255;
                    ml8Var2.d = 1;
                    arrayList.add(ml8Var2);
                }
            }
        }
        float length = iArr.length * 0.03f;
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            if (((ml8) obj2).d >= length) {
                arrayList2.add(obj2);
            }
        }
        List listM1 = i81.m1(i81.k1(arrayList2, new sp7((byte) 6)), i);
        ArrayList arrayList3 = new ArrayList(j81.r0(listM1, 10));
        Iterator it = listM1.iterator();
        while (it.hasNext()) {
            arrayList3.add(Integer.valueOf(((ml8) it.next()).a()));
        }
        return arrayList3;
    }

    public static my9 x(float f, float f2, float f3, ky9 ky9Var, Bitmap bitmap, int i) {
        iy9 iy9Var;
        Bitmap bitmap2;
        boolean z;
        boolean z2;
        int i2;
        float f4;
        int[] iArr;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        int i3;
        float f10;
        float f11;
        ky9Var.getClass();
        int i4 = ky9Var.d;
        int i5 = ky9Var.e;
        Integer num = ky9Var.b;
        float f12 = f * f3;
        float f13 = f2 * f3;
        float fMin = Math.min(1.0f, 900.0f / Math.max(f12, f13));
        int iB = u06.b(f12, fMin, 8);
        int iB2 = u06.b(f13, fMin, 8);
        float f14 = fMin * f3;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iB, iB2, config);
        bitmapCreateBitmap.getClass();
        float fMin2 = Math.min(((ky9Var.f * 36.0f) / 100.0f) + 4.0f, Math.min(f, f2) / 2.0f) * f14;
        iy9 iy9Var2 = ky9Var.a;
        int iOrdinal = iy9Var2.ordinal();
        float f15 = 0.9f;
        float f16 = 255.0f;
        if (iOrdinal == 0) {
            iy9Var = iy9Var2;
            Bitmap bitmap3 = num == null ? bitmap : null;
            int iIntValue = num != null ? num.intValue() : i;
            int width = bitmapCreateBitmap.getWidth();
            int height = bitmapCreateBitmap.getHeight();
            float f17 = i5 / 100.0f;
            float f18 = i4 / 100.0f;
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(width, height, config);
            bitmapCreateBitmap2.getClass();
            Canvas canvas = new Canvas(bitmapCreateBitmap2);
            if (bitmap3 != null) {
                float f19 = width;
                float f20 = height;
                float fMax = Math.max(f19 / bitmap3.getWidth(), f20 / bitmap3.getHeight());
                float f21 = f19 / fMax;
                float f22 = f20 / fMax;
                int iM0 = k75.m0((bitmap3.getWidth() - f21) / 2.0f);
                int iM02 = k75.m0((bitmap3.getHeight() - f22) / 2.0f);
                bitmap2 = bitmapCreateBitmap;
                canvas.drawBitmap(bitmap3, new Rect(iM0, iM02, k75.m0(f21) + iM0, k75.m0(f22) + iM02), new Rect(0, 0, width, height), new Paint(2));
            } else {
                bitmap2 = bitmapCreateBitmap;
                canvas.drawColor(j(0.8f, iIntValue));
                Paint paint = new Paint(1);
                float f23 = width;
                float f24 = height;
                int iU = u(0.35f, iIntValue);
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint.setShader(new RadialGradient(f23 * 0.18f, f24 * 0.15f, Math.max(width, height) * 0.75f, iU, 0, tileMode));
                canvas.drawRect(0.0f, 0.0f, f23, f24, paint);
                paint.setShader(new RadialGradient(0.88f * f23, f24 * 0.95f, Math.max(width, height) * 0.65f, j(0.45f, iIntValue), 0, tileMode));
                canvas.drawRect(0.0f, 0.0f, f23, f24, paint);
            }
            float f25 = bitmap3 != null ? ky9Var.g / 100.0f : 0.4f;
            Paint paint2 = new Paint(2);
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(1.5f);
            paint2.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
            Bitmap bitmapF = f(bitmapCreateBitmap2, ((f25 * 12.5f) + 1.5f) * f14);
            int iMax = Math.max(1, k75.m0((float) Math.sqrt((bitmapF.getHeight() * bitmapF.getWidth()) / 400.0f)));
            double dBlue = 0.0d;
            int i6 = 0;
            int i7 = 0;
            while (i7 < bitmapF.getHeight()) {
                int i8 = 0;
                while (i8 < bitmapF.getWidth()) {
                    int pixel = bitmapF.getPixel(i8, i7);
                    dBlue = (((Color.blue(pixel) * 0.0722d) + ((Color.green(pixel) * 0.7152d) + (Color.red(pixel) * 0.2126d))) / 255.0d) + dBlue;
                    i6++;
                    i8 += iMax;
                    i7 = i7;
                }
                i7 += iMax;
            }
            float fA = i6 == 0 ? 0.5f : v62.A((float) (dBlue / i6), 0.0f, 1.0f);
            int i9 = width * height;
            int[] iArr2 = new int[i9];
            Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
            Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap(width, height, config2);
            bitmapCreateBitmap3.getClass();
            Canvas canvas2 = new Canvas(bitmapCreateBitmap3);
            float f26 = fA;
            float f27 = width;
            float f28 = height;
            canvas2.drawBitmap(bitmapF, (Rect) null, new RectF(0.0f, 0.0f, f27, f28), paint2);
            bitmapCreateBitmap3.getPixels(iArr2, 0, width, 0, 0, width, height);
            bitmapCreateBitmap3.recycle();
            if (bitmapF != bitmapCreateBitmap2) {
                bitmapF.recycle();
            }
            float fA2 = yf9.a(f17, 16.0f, 4.0f, f14);
            int[] iArr3 = new int[i9];
            Bitmap bitmapF2 = f(bitmapCreateBitmap2, f14 * 1.2f);
            Bitmap bitmapCreateBitmap4 = Bitmap.createBitmap(width, height, config2);
            bitmapCreateBitmap4.getClass();
            new Canvas(bitmapCreateBitmap4).drawBitmap(bitmapF2, (Rect) null, new RectF(0.0f, 0.0f, f27, f28), paint2);
            bitmapCreateBitmap4.getPixels(iArr3, 0, width, 0, 0, width, height);
            int[] iArr4 = iArr3;
            bitmapCreateBitmap4.recycle();
            if (bitmapF2 != bitmapCreateBitmap2) {
                bitmapF2.recycle();
            }
            bitmapCreateBitmap2.recycle();
            float f29 = (0.32f * f26) + 0.1f;
            float fA3 = yf9.a(f17, 0.45f, 0.3f, fA2);
            float f30 = (0.42f * f18) + 0.1f;
            float fA4 = yf9.a(f17, 1.4f, 0.9f, f14);
            float f31 = (0.6f * f18) + 0.3f;
            int[] iArr5 = new int[i9];
            ly9 ly9Var = new ly9(fMin2, Math.max(fMin2, fA2 + 2.0f), width, height);
            int i10 = 0;
            while (i10 < height) {
                float f32 = fA4;
                int i11 = 0;
                while (i11 < width) {
                    int i12 = (i10 * width) + i11;
                    int[] iArr6 = iArr5;
                    float f33 = i11 + 0.5f;
                    int i13 = i11;
                    float f34 = i10 + 0.5f;
                    ly9Var.a(f33, f34);
                    float f35 = f29;
                    float fA5 = v62.A(0.5f - ly9Var.e, 0.0f, 1.0f);
                    if (fA5 <= 0.0f) {
                        iArr6[i12] = 0;
                        iArr = iArr4;
                        i2 = i10;
                        f5 = fA3;
                        f6 = f27;
                    } else {
                        int i14 = iArr2[i12];
                        float fB = (i14 >> 16) & 255;
                        i2 = i10;
                        float fB2 = (i14 >> 8) & 255;
                        float fB3 = i14 & 255;
                        float f36 = -ly9Var.e;
                        if (f36 < fA2) {
                            f4 = f36;
                            float f37 = 1.0f - (f36 / fA2);
                            float f38 = fA3 * f37 * f37;
                            f5 = fA3;
                            f6 = f27;
                            int iZ = z(iArr4, width, height, f33 - ((ly9Var.f * f38) * 1.07f), f34 - ((ly9Var.g * f38) * 1.07f));
                            int iZ2 = z(iArr4, width, height, f33 - (ly9Var.f * f38), f34 - (ly9Var.g * f38));
                            int iZ3 = z(iArr4, width, height, f33 - ((ly9Var.f * f38) * 0.93f), f34 - ((ly9Var.g * f38) * 0.93f));
                            iArr = iArr4;
                            float fA6 = v62.A(f37, 0.0f, 1.0f);
                            float f39 = 0.94f * (3.0f - (fA6 * 2.0f)) * fA6 * fA6;
                            fB = wl1.b((iZ >> 16) & 255, fB, f39, fB);
                            fB2 = wl1.b((iZ2 >> 8) & 255, fB2, f39, fB2);
                            fB3 = wl1.b(iZ3 & 255, fB3, f39, fB3);
                        } else {
                            f4 = f36;
                            iArr = iArr4;
                            f5 = fA3;
                            f6 = f27;
                        }
                        float f40 = 1.0f - f35;
                        float fB4 = fB * f40;
                        float fB5 = fB2 * f40;
                        float fB6 = fB3 * f40;
                        if (f36 < fA2) {
                            float fAbs = Math.abs((-ly9Var.f) - ly9Var.g) * 0.7071f;
                            float f41 = 1.0f - (f4 / fA2);
                            float fA7 = yf9.a(fAbs, 0.7f, 0.3f, f30 * f41 * f41);
                            if (f4 < f32) {
                                fA7 += ((fAbs * 0.5f) + 0.5f) * (1.0f - (f4 / f32)) * f31;
                            }
                            if (fA7 > 0.92f) {
                                fA7 = 0.92f;
                            }
                            f7 = f16;
                            fB4 = wl1.b(f7, fB4, fA7, fB4);
                            fB5 = wl1.b(f7, fB5, fA7, fB5);
                            fB6 = wl1.b(f7, fB6, fA7, fB6);
                        } else {
                            f7 = f16;
                        }
                        iArr6[i12] = v62.B(k75.m0(fB6), 0, 255) | (v62.B(k75.m0(fB4), 0, 255) << 16) | (v62.B(k75.m0(fA5 * f7), 0, 255) << 24) | (v62.B(k75.m0(fB5), 0, 255) << 8);
                    }
                    i11 = i13 + 1;
                    iArr5 = iArr6;
                    f29 = f35;
                    iArr4 = iArr;
                    i10 = i2;
                    fA3 = f5;
                    f27 = f6;
                    f16 = 255.0f;
                }
                i10++;
                fA4 = f32;
                iArr5 = iArr5;
                iArr4 = iArr4;
                f27 = f27;
                f16 = 255.0f;
            }
            z = false;
            bitmapCreateBitmap = bitmap2;
            z2 = true;
            bitmapCreateBitmap.setPixels(iArr5, 0, width, 0, 0, width, height);
            Canvas canvas3 = new Canvas(bitmapCreateBitmap);
            RectF rectF = new RectF(0.0f, 0.0f, f27, f28);
            Path path = new Path();
            path.addRoundRect(rectF, fMin2, fMin2, Path.Direction.CW);
            canvas3.save();
            canvas3.clipPath(path);
            D(canvas3, rectF, f18 * 0.1f);
            canvas3.restore();
            r(canvas3, rectF, fMin2, f14, f18);
        } else if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                E(bitmapCreateBitmap, fMin2, f14, ky9Var, Color.rgb(20, 22, 26), null, false);
            } else if (iOrdinal == 3) {
                E(bitmapCreateBitmap, fMin2, f14, ky9Var, Color.rgb(244, 241, 248), null, true);
            } else {
                if (iOrdinal != 4) {
                    k91.d();
                    return null;
                }
                E(bitmapCreateBitmap, fMin2, f14, ky9Var, num != null ? num.intValue() : i, Integer.valueOf(num != null ? num.intValue() : i), false);
            }
            z2 = true;
            iy9Var = iy9Var2;
            z = false;
        } else {
            int width2 = bitmapCreateBitmap.getWidth();
            int height2 = bitmapCreateBitmap.getHeight();
            float f42 = (ky9Var.c - 30) / 70.0f;
            float f43 = i5 / 100.0f;
            float f44 = i4 / 100.0f;
            float f45 = (0.22f * f42) + 0.08f;
            float f46 = (f42 * 0.16f) + 0.04f;
            float fB7 = wl1.b(1.0f, f46, f45, f46);
            float f47 = (f46 * 255.0f) / fB7;
            float fA8 = yf9.a(f43, 16.0f, 4.0f, f14);
            float f48 = (f44 * 0.45f) + 0.1f;
            float fA9 = yf9.a(f43, 1.4f, 0.9f, f14);
            float f49 = (0.6f * f44) + 0.25f;
            int[] iArr7 = new int[width2 * height2];
            ly9 ly9Var2 = new ly9(fMin2, Math.max(fMin2, fA8 + 2.0f), width2, height2);
            int i15 = 0;
            while (i15 < height2) {
                float f50 = f15;
                int i16 = 0;
                while (i16 < width2) {
                    float f51 = fA9;
                    ly9Var2.a(i16 + 0.5f, i15 + 0.5f);
                    int i17 = width2;
                    float fA10 = v62.A(0.5f - ly9Var2.e, 0.0f, 1.0f);
                    if (fA10 > 0.0f) {
                        float f52 = -ly9Var2.e;
                        if (f52 < fA8) {
                            f10 = fA10;
                            float fAbs2 = Math.abs((-ly9Var2.f) - ly9Var2.g) * 0.7071f;
                            float f53 = 1.0f - (f52 / fA8);
                            f8 = f47;
                            float fA11 = yf9.a(fAbs2, 0.7f, 0.3f, f53 * f48 * f53);
                            if (f52 < f51) {
                                fA11 += ((fAbs2 * 0.5f) + 0.5f) * (1.0f - (f52 / f51)) * f49;
                            }
                            if (fA11 > f50) {
                                fA11 = f50;
                            }
                            float f54 = 1.0f - fA11;
                            f11 = (fB7 * f54) + fA11;
                            f47 = (((f8 * fB7) * f54) + (fA11 * 255.0f)) / f11;
                        } else {
                            f10 = fA10;
                            f8 = f47;
                            f11 = fB7;
                        }
                        float f55 = f47;
                        f9 = fA8;
                        i3 = i16;
                        iArr7[(i15 * i17) + i16] = Color.argb(v62.B(k75.m0(f11 * f10 * 255.0f), 0, 255), v62.B(k75.m0(f55), 0, 255), v62.B(k75.m0(f55), 0, 255), v62.B(k75.m0(f55), 0, 255));
                    } else {
                        f8 = f47;
                        f9 = fA8;
                        i3 = i16;
                    }
                    i16 = i3 + 1;
                    fA9 = f51;
                    f47 = f8;
                    width2 = i17;
                    fA8 = f9;
                }
                i15++;
                fA9 = fA9;
                f15 = f50;
            }
            int i18 = width2;
            iy9Var = iy9Var2;
            bitmapCreateBitmap.setPixels(iArr7, 0, i18, 0, 0, i18, height2);
            Canvas canvas4 = new Canvas(bitmapCreateBitmap);
            RectF rectF2 = new RectF(0.0f, 0.0f, i18, height2);
            canvas4.save();
            Path path2 = new Path();
            path2.addRoundRect(rectF2, fMin2, fMin2, Path.Direction.CW);
            canvas4.clipPath(path2);
            D(canvas4, rectF2, 0.12f * f44);
            canvas4.restore();
            r(canvas4, rectF2, fMin2, f14, f44);
            z = false;
            z2 = true;
        }
        return new my9(bitmapCreateBitmap, iy9Var == iy9.h0 ? z2 : z);
    }

    public static final void y(lf1 lf1Var) {
        ((b33) lf1Var).b(new mh8((byte) 16), dj9.a);
    }

    public static int z(int[] iArr, int i, int i2, float f, float f2) {
        int i3 = i - 1;
        float fA = v62.A(f - 0.5f, 0.0f, i3);
        int i4 = i2 - 1;
        float fA2 = v62.A(f2 - 0.5f, 0.0f, i4);
        int iFloor = (int) Math.floor(fA);
        int iFloor2 = (int) Math.floor(fA2);
        int iMin = Math.min(i3, iFloor + 1);
        int iMin2 = Math.min(i4, iFloor2 + 1);
        float f3 = fA - iFloor;
        float f4 = fA2 - iFloor2;
        int i5 = iFloor2 * i;
        int i6 = iArr[i5 + iFloor];
        int i7 = iArr[i5 + iMin];
        int i8 = iMin2 * i;
        int i9 = iArr[iFloor + i8];
        int i10 = iArr[i8 + iMin];
        return (A(i6, f3, i7, i9, i10, f4, 16) << 16) | (A(i6, f3, i7, i9, i10, f4, 8) << 8) | A(i6, f3, i7, i9, i10, f4, 0);
    }
}
