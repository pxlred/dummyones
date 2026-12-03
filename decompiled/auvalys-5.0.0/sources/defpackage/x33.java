package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class x33 {
    public static final x33 a = new x33();
    public static final HashMap b = new HashMap();

    public static void a(int i, Bitmap bitmap) {
        if (i < 1) {
            return;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i2 = width * height;
        int[] iArr = new int[i2];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        int[] iArr2 = new int[i2];
        for (int i3 = 0; i3 < 3; i3++) {
            c(width, height, i, iArr, iArr2);
            d(width, height, i, iArr2, iArr);
        }
        bitmap.setPixels(iArr, 0, width, 0, 0, width, height);
    }

    public static Bitmap b(Bitmap bitmap, float f, boolean z) {
        bitmap.getClass();
        if (f < 0.7f) {
            Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
            bitmapCopy.getClass();
            return bitmapCopy;
        }
        float fMax = Math.max(1.0f, f / 4.0f);
        int iMax = Math.max(2, k75.m0(bitmap.getWidth() / fMax));
        int iMax2 = Math.max(2, k75.m0(bitmap.getHeight() / fMax));
        Bitmap bitmapCopy2 = (iMax == bitmap.getWidth() && iMax2 == bitmap.getHeight()) ? bitmap.copy(Bitmap.Config.ARGB_8888, true) : Bitmap.createScaledBitmap(bitmap, iMax, iMax2, true);
        int iMax3 = Math.max(1, k75.m0((f / fMax) / 1.73f));
        bitmapCopy2.getClass();
        a(iMax3, bitmapCopy2);
        if (!z) {
            return bitmapCopy2;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCopy2, bitmap.getWidth(), bitmap.getHeight(), true);
        bitmapCreateScaledBitmap.getClass();
        if (bitmapCreateScaledBitmap != bitmapCopy2) {
            bitmapCopy2.recycle();
        }
        return bitmapCreateScaledBitmap;
    }

    public static void c(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        int i4 = (i3 * 2) + 1;
        for (int i5 = 0; i5 < i2; i5++) {
            int i6 = i5 * i;
            int i7 = -i3;
            int i8 = 0;
            int i9 = 0;
            int i10 = 0;
            int i11 = 0;
            if (i7 <= i3) {
                while (true) {
                    int i12 = iArr[v62.B(i7, 0, i - 1) + i6];
                    i8 += i12 >>> 24;
                    i9 += (i12 >> 16) & 255;
                    i10 += (i12 >> 8) & 255;
                    i11 += i12 & 255;
                    if (i7 == i3) {
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            for (int i13 = 0; i13 < i; i13++) {
                iArr2[i6 + i13] = ((i8 / i4) << 24) | ((i9 / i4) << 16) | ((i10 / i4) << 8) | (i11 / i4);
                int i14 = iArr[Math.max(0, i13 - i3) + i6];
                int i15 = iArr[Math.min(i - 1, i13 + i3 + 1) + i6];
                i8 += (i15 >>> 24) - (i14 >>> 24);
                i9 += ((i15 >> 16) & 255) - ((i14 >> 16) & 255);
                i10 += ((i15 >> 8) & 255) - ((i14 >> 8) & 255);
                i11 += (i15 & 255) - (i14 & 255);
            }
        }
    }

    public static void d(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        int i4 = (i3 * 2) + 1;
        for (int i5 = 0; i5 < i; i5++) {
            int i6 = -i3;
            int i7 = 0;
            int i8 = 0;
            int i9 = 0;
            int i10 = 0;
            if (i6 <= i3) {
                while (true) {
                    int i11 = iArr[(v62.B(i6, 0, i2 - 1) * i) + i5];
                    i7 += i11 >>> 24;
                    i8 += (i11 >> 16) & 255;
                    i9 += (i11 >> 8) & 255;
                    i10 += i11 & 255;
                    if (i6 == i3) {
                        break;
                    } else {
                        i6++;
                    }
                }
            }
            for (int i12 = 0; i12 < i2; i12++) {
                iArr2[(i12 * i) + i5] = ((i7 / i4) << 24) | ((i8 / i4) << 16) | ((i9 / i4) << 8) | (i10 / i4);
                int i13 = iArr[(Math.max(0, i12 - i3) * i) + i5];
                int i14 = iArr[(Math.min(i2 - 1, i12 + i3 + 1) * i) + i5];
                i7 += (i14 >>> 24) - (i13 >>> 24);
                i8 += ((i14 >> 16) & 255) - ((i13 >> 16) & 255);
                i9 += ((i14 >> 8) & 255) - ((i13 >> 8) & 255);
                i10 += (i14 & 255) - (i13 & 255);
            }
        }
    }

    public static Bitmap e(int i, byte[] bArr) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        int i2 = 1;
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        if (options.outWidth <= 0 || options.outHeight <= 0) {
            return null;
        }
        while (true) {
            int i3 = i2 * 2;
            if (Math.max(options.outWidth, options.outHeight) / i3 < i) {
                break;
            }
            i2 = i3;
        }
        int length = bArr.length;
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inSampleSize = i2;
        options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, length, options2);
        if (bitmapDecodeByteArray == null) {
            return null;
        }
        return g(i, bitmapDecodeByteArray);
    }

    public static void f(Canvas canvas, Bitmap bitmap, RectF rectF, Paint paint) {
        bitmap.getClass();
        float fMax = Math.max(rectF.width() / bitmap.getWidth(), rectF.height() / bitmap.getHeight());
        float fWidth = rectF.width() / fMax;
        float fHeight = rectF.height() / fMax;
        float width = (bitmap.getWidth() - fWidth) / 2.0f;
        float height = (bitmap.getHeight() - fHeight) / 2.0f;
        canvas.drawBitmap(bitmap, new Rect(k75.m0(width), k75.m0(height), k75.m0(width + fWidth), k75.m0(height + fHeight)), rectF, paint);
    }

    public static Bitmap g(int i, Bitmap bitmap) {
        int iMax = Math.max(bitmap.getWidth(), bitmap.getHeight());
        if (iMax <= i) {
            return bitmap;
        }
        float f = i / iMax;
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, u06.b(bitmap.getWidth(), f, 1), u06.b(bitmap.getHeight(), f, 1), true);
        bitmapCreateScaledBitmap.getClass();
        if (bitmapCreateScaledBitmap != bitmap) {
            bitmap.recycle();
        }
        return bitmapCreateScaledBitmap;
    }

    public static Typeface h(x33 x33Var, Context context, String str, int i) {
        Typeface typeface;
        Object tg7Var;
        context.getClass();
        str.getClass();
        HashMap map = b;
        synchronized (map) {
            try {
                Object obj = map.get(str);
                if (obj == null) {
                    Object obj2 = null;
                    try {
                        int identifier = context.getResources().getIdentifier(str, "font", context.getPackageName());
                        tg7Var = identifier != 0 ? ig7.a(identifier, context) : null;
                    } catch (Throwable th) {
                        tg7Var = new tg7(th);
                    }
                    if (!(tg7Var instanceof tg7)) {
                        obj2 = tg7Var;
                    }
                    obj = (Typeface) obj2;
                    map.put(str, obj);
                }
                typeface = (Typeface) obj;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (typeface == null) {
            typeface = Typeface.SANS_SERIF;
        }
        typeface.getClass();
        if (Build.VERSION.SDK_INT >= 28) {
            Typeface typefaceCreate = Typeface.create(typeface, v62.B(i, 100, 900), false);
            typefaceCreate.getClass();
            return typefaceCreate;
        }
        Typeface typefaceCreate2 = Typeface.create(typeface, i >= 600 ? 1 : 0);
        typefaceCreate2.getClass();
        return typefaceCreate2;
    }

    public static int i(float f, float f2, float f3) {
        return ea1.a(new float[]{((f % 360.0f) + 360.0f) % 360.0f, v62.A(f2, 0.0f, 1.0f), v62.A(f3, 0.0f, 1.0f)});
    }

    public static Bitmap k(Context context, String str, int i) {
        Object tg7Var;
        t77 t77Var;
        context.getClass();
        if (str.length() == 0) {
            return null;
        }
        try {
            if (zp8.N(str, "content:", false) || zp8.N(str, "file:", false)) {
                InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(Uri.parse(str));
                if (inputStreamOpenInputStream != null) {
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, inputStreamOpenInputStream.available()));
                        l6a.r(inputStreamOpenInputStream, byteArrayOutputStream, 8192);
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArray.getClass();
                        tg7Var = e(i, byteArray);
                        inputStreamOpenInputStream.close();
                    } finally {
                    }
                } else {
                    tg7Var = null;
                }
            } else {
                ry5 ry5VarA = y76.D(context).c.a();
                ry5VarA.a(15L, TimeUnit.SECONDS);
                sy5 sy5Var = new sy5(ry5VarA);
                r81 r81Var = new r81((byte) 14);
                r81Var.P(str);
                kg7 kg7VarE = new e77(sy5Var, r81Var.m(), false).e();
                try {
                    tg7Var = (kg7VarE.j() && (t77Var = kg7VarE.k0) != null) ? e(i, t77Var.j()) : null;
                    kg7VarE.close();
                } finally {
                }
            }
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        return (Bitmap) (tg7Var instanceof tg7 ? null : tg7Var);
    }

    public static int l(Bitmap bitmap) {
        bitmap.getClass();
        int[] iArrN = n(16, bitmap);
        long jRed = 0;
        long jBlue = 0;
        long jGreen = 0;
        for (int i : iArrN) {
            jRed += Color.red(i);
            jGreen += Color.green(i);
            jBlue += Color.blue(i);
        }
        long length = iArrN.length;
        return Color.rgb((int) (jRed / length), (int) (jGreen / length), (int) (jBlue / length));
    }

    public static int m(float f, int i, int i2) {
        float fA = v62.A(f, 0.0f, 1.0f);
        ThreadLocal threadLocal = ea1.a;
        float f2 = 1.0f - fA;
        return Color.argb((int) ((Color.alpha(i2) * fA) + (Color.alpha(i) * f2)), (int) ((Color.red(i2) * fA) + (Color.red(i) * f2)), (int) ((Color.green(i2) * fA) + (Color.green(i) * f2)), (int) ((Color.blue(i2) * fA) + (Color.blue(i) * f2)));
    }

    public static int[] n(int i, Bitmap bitmap) {
        bitmap.getClass();
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i, i, true);
        bitmapCreateScaledBitmap.getClass();
        int[] iArr = new int[i * i];
        bitmapCreateScaledBitmap.getPixels(iArr, 0, i, 0, 0, i, i);
        if (bitmapCreateScaledBitmap != bitmap) {
            bitmapCreateScaledBitmap.recycle();
        }
        return iArr;
    }

    public static String o(int i, String str) {
        str.getClass();
        int iH0 = rp8.h0(str, "=w", 6);
        if (iH0 < 0 || !(rp8.R(str, "googleusercontent.com", false) || rp8.R(str, "ggpht.com", false))) {
            return str;
        }
        return str.substring(0, iH0) + "=w" + i + "-h" + i + "-l90-rj";
    }

    public static float[] p(int i) {
        float[] fArr = new float[3];
        ea1.g(i, fArr);
        return fArr;
    }

    public static Integer q(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        float[] fArr = new float[3];
        float[] fArr2 = new float[36];
        float[] fArr3 = new float[36];
        float[] fArr4 = new float[36];
        float[] fArr5 = new float[36];
        for (int i : n(24, bitmap)) {
            ea1.g(i, fArr);
            float f = fArr[1];
            if (f >= 0.18f) {
                float f2 = fArr[2];
                if (f2 >= 0.12f && f2 <= 0.9f) {
                    float fAbs = 1.0f - (Math.abs(f2 - 0.5f) * 1.4f);
                    if (fAbs < 0.05f) {
                        fAbs = 0.05f;
                    }
                    float f3 = f * fAbs;
                    int iB = v62.B((int) (fArr[0] / 10.0f), 0, 35);
                    fArr2[iB] = fArr2[iB] + f3;
                    fArr3[iB] = (Color.red(r10) * f3) + fArr3[iB];
                    fArr4[iB] = (Color.green(r10) * f3) + fArr4[iB];
                    fArr5[iB] = (Color.blue(r10) * f3) + fArr5[iB];
                }
            }
        }
        int i2 = -1;
        for (int i3 = 0; i3 < 36; i3++) {
            if (i2 < 0 || fArr2[i3] > fArr2[i2]) {
                i2 = i3;
            }
        }
        if (i2 < 0) {
            return null;
        }
        float f4 = fArr2[i2];
        if (f4 < 0.5f) {
            return null;
        }
        return Integer.valueOf(Color.rgb(k75.m0(fArr3[i2] / f4), k75.m0(fArr4[i2] / f4), k75.m0(fArr5[i2] / f4)));
    }

    public static int r(float f, int i) {
        return (k75.m0(v62.A(f, 0.0f, 1.0f) * 255.0f) << 24) | (i & 16777215);
    }

    public final Typeface j(int i, Context context) {
        context.getClass();
        return h(this, context, "plus_jakarta_sans", i);
    }
}
