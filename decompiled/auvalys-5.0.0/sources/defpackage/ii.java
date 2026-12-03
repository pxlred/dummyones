package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ii implements a95, pd2 {
    public final Context X;

    public ii(Context context, byte b) {
        switch (b) {
            case 1:
                context.getClass();
                this.X = context;
                break;
            case 5:
                this.X = context.getApplicationContext();
                break;
            case 6:
                context.getClass();
                this.X = context;
                break;
            default:
                this.X = context.getApplicationContext();
                break;
        }
    }

    public static Bitmap c(Bitmap bitmap) {
        bitmap.getClass();
        int i = 64;
        boolean z = true;
        int iMax = Math.max(1, (bitmap.getHeight() * 64) / Math.max(1, bitmap.getWidth()));
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, 64, iMax, true);
        bitmapCreateScaledBitmap.getClass();
        int i2 = 64 * iMax;
        int[] iArr = new int[i2];
        bitmapCreateScaledBitmap.getPixels(iArr, 0, 64, 0, 0, 64, iMax);
        int i3 = 0;
        while (true) {
            char c = 3;
            if (i3 >= 3) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(64, iMax, Bitmap.Config.ARGB_8888);
                bitmapCreateBitmap.getClass();
                bitmapCreateBitmap.setPixels(iArr, 0, 64, 0, 0, 64, iMax);
                return bitmapCreateBitmap;
            }
            int[] iArr2 = new int[i2];
            int i4 = 0;
            while (i4 < 2) {
                int[] iArr3 = i4 == 0 ? iArr : iArr2;
                int[] iArr4 = i4 == 0 ? iArr2 : iArr;
                int i5 = i4 == 0 ? iMax : i;
                int i6 = i4 == 0 ? i : iMax;
                for (int i7 = 0; i7 < i5; i7++) {
                    int i8 = 0;
                    while (i8 < i6) {
                        int i9 = 0;
                        int i10 = 0;
                        int i11 = 0;
                        int i12 = 0;
                        boolean z2 = z;
                        int i13 = -3;
                        int i14 = 0;
                        while (true) {
                            int iB = v62.B(i8 + i13, 0, i6 - 1);
                            int i15 = i4 == 0 ? iArr3[(i7 * 64) + iB] : iArr3[(iB * 64) + i7];
                            i14 += i15 >>> 24;
                            i9 += (i15 >> 16) & 255;
                            i10 += (i15 >> 8) & 255;
                            i11 += i15 & 255;
                            i12++;
                            if (i13 == 3) {
                                break;
                            }
                            i13++;
                        }
                        int i16 = ((i14 / i12) << 24) | ((i9 / i12) << 16) | ((i10 / i12) << 8) | (i11 / i12);
                        if (i4 == 0) {
                            iArr4[(i7 * 64) + i8] = i16;
                        } else {
                            iArr4[(i8 * 64) + i7] = i16;
                        }
                        i8++;
                        c = 3;
                        z = z2;
                    }
                }
                i4++;
                i = 64;
            }
            i3++;
            i = 64;
        }
    }

    public static gm2 f(jx2 jx2Var, String str) {
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException(str);
        String string = jx2Var.toString();
        String str2 = jx2Var.o;
        str2.getClass();
        return gm2.c(illegalArgumentException, 3003, new oh1(string, tj5.j(str2), true, (String) null));
    }

    public static void g(Canvas canvas, Bitmap bitmap, RectF rectF, float f, int i) {
        Paint paint = new Paint(3);
        if (bitmap != null) {
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
            float fMax = Math.max(rectF.width() / bitmap.getWidth(), rectF.height() / bitmap.getHeight());
            Matrix matrix = new Matrix();
            matrix.setScale(fMax, fMax);
            matrix.postTranslate(((rectF.width() - (bitmap.getWidth() * fMax)) / 2.0f) + rectF.left, ((rectF.height() - (bitmap.getHeight() * fMax)) / 2.0f) + rectF.top);
            bitmapShader.setLocalMatrix(matrix);
            paint.setShader(bitmapShader);
        } else {
            paint.setColor(i);
        }
        canvas.drawRoundRect(rectF, f, f, paint);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0071, code lost:
    
        if (android.os.Build.VERSION.SDK_INT >= 34) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int l(jx2 jx2Var) {
        String str = jx2Var.o;
        if (str == null || !tj5.h(str)) {
            return ha0.c(0, 0, 0, 0);
        }
        String str2 = jx2Var.o;
        str2.getClass();
        switch (str2) {
            case "image/heic":
            case "image/heif":
            case "image/jpeg":
            case "image/webp":
            case "image/bmp":
            case "image/png":
                return ha0.c(4, 0, 0, 0);
        }
        return ha0.c(1, 0, 0, 0);
    }

    @Override // defpackage.pd2
    public void a(v62 v62Var) {
        pg1 pg1Var = new pg1("EmojiCompatInitializer", (byte) 0);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), pg1Var);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new g0((Object) this, (Object) v62Var, (Object) threadPoolExecutor, (byte) 12));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(TextPaint textPaint, String str, int i) {
        Typeface typeface;
        Typeface typefaceCreate;
        Object tg7Var;
        if (str != null) {
            Context context = this.X;
            int identifier = context.getResources().getIdentifier(str, "font", context.getPackageName());
            if (identifier == 0) {
                typeface = null;
            } else {
                try {
                    tg7Var = ig7.a(identifier, context);
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                if (tg7Var instanceof tg7) {
                    tg7Var = null;
                }
                typeface = (Typeface) tg7Var;
            }
        }
        if (typeface != null) {
            textPaint.setTypeface(typeface);
            textPaint.setFontVariationSettings(null);
            textPaint.setFontVariationSettings("'wght' " + i);
            return;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            Typeface typeface2 = Typeface.DEFAULT;
            typefaceCreate = Typeface.create(Typeface.DEFAULT, i, false);
        } else {
            typefaceCreate = i >= 600 ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT;
        }
        textPaint.setTypeface(typefaceCreate);
        textPaint.setFontVariationSettings(null);
    }

    @Override // defpackage.a95
    public b95 d(w30 w30Var) {
        Context context;
        int i = Build.VERSION.SDK_INT;
        if (i < 31 && ((context = this.X) == null || i < 28 || !context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen"))) {
            return new jm8((byte) 8).d(w30Var);
        }
        int iF = tj5.f(((jx2) w30Var.c).o);
        r55.V("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(ao9.A(iF)));
        xi xiVar = new xi(new dy(iF, (byte) 0), new dy(iF, (byte) 1));
        xiVar.Y = true;
        return xiVar.d(w30Var);
    }

    public yu1 e(MediaFormat mediaFormat, jx2 jx2Var, Surface surface, boolean z, LogSessionId logSessionId) throws gm2 {
        Iterable iterableE;
        xt2 xt2Var = fm3.Y;
        jd7 jd7Var = jd7.i0;
        jx2Var.o.getClass();
        try {
            Context context = this.X;
            List listE = o95.e(jx2Var.o, false, false);
            String strC = o95.c(jx2Var);
            if (strC == null) {
                xt2 xt2Var2 = fm3.Y;
                iterableE = jd7.i0;
            } else {
                iterableE = o95.e(strC, false, false);
            }
            cm3 cm3VarJ = fm3.j();
            cm3VarJ.d(listE);
            cm3VarJ.d(iterableE);
            ArrayList arrayList = new ArrayList(cm3VarJ.f());
            Collections.sort(arrayList, new dd1(new k95(context, jx2Var, (byte) 1), (byte) 4));
            if (arrayList.isEmpty()) {
                throw f(jx2Var, "No decoders for format");
            }
            if (z) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    f95 f95Var = (f95) arrayList.get(i);
                    if (!f95Var.g) {
                        arrayList2.add(f95Var);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    arrayList = arrayList2;
                }
            }
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 31 && ((f95) arrayList.get(0)).c.equals("video/dolby-vision")) {
                mediaFormat.setInteger("color-transfer-request", 7);
            }
            if (i2 >= 35 && logSessionId != null) {
                hl8.q(mediaFormat, logSessionId);
            }
            ArrayList arrayList3 = new ArrayList();
            Context context2 = this.X;
            for (f95 f95Var2 : arrayList.subList(0, 1)) {
                mediaFormat.setString("mime", f95Var2.c);
                try {
                    yu1 yu1Var = new yu1(context2, jx2Var, mediaFormat, f95Var2.a, true, surface);
                    yu1Var.getName();
                    return yu1Var;
                } catch (gm2 e) {
                    arrayList3.add(e);
                }
            }
            throw ((gm2) arrayList3.get(0));
        } catch (m95 e2) {
            r55.N("DefaultDecoderFactory", "Error querying decoders", e2);
            throw f(jx2Var, "Querying codecs failed");
        }
    }

    public void h(Canvas canvas, fu2 fu2Var, String str, String str2, Bitmap bitmap, int i, y08 y08Var, int i2) throws Resources.NotFoundException {
        float f = fu2Var.d;
        y08Var.getClass();
        String str3 = y08Var.c;
        float f2 = fu2Var.a;
        ae0 ae0Var = fu2Var.b;
        if (ae0Var != null) {
            y32.y(canvas, new RectF(ae0Var.a, ae0Var.b, ae0Var.c, ae0Var.d), f2);
        }
        ae0 ae0Var2 = fu2Var.c;
        g(canvas, bitmap, new RectF(ae0Var2.a, ae0Var2.b, ae0Var2.c, ae0Var2.d), (fu2Var.q ? 36 : 24) * f2, i);
        TextPaint textPaint = new TextPaint(1);
        textPaint.setColor(i2);
        b(textPaint, str3, Math.max(700, (int) y08Var.d.Y));
        textPaint.setTextSize(fu2Var.h);
        float f3 = fu2Var.e - f;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        canvas.drawText(TextUtils.ellipsize(str, textPaint, f3, truncateAt).toString(), f, fu2Var.f, textPaint);
        b(textPaint, str3, 400);
        textPaint.setTextSize(fu2Var.i);
        textPaint.setColor(y32.f0(0.7f, i2));
        canvas.drawText(TextUtils.ellipsize(str2, textPaint, f3, truncateAt).toString(), f, fu2Var.g, textPaint);
        i(canvas, fu2Var.j, fu2Var.k, fu2Var.l, y32.f0(0.85f, i2));
        b(textPaint, "inter", 700);
        textPaint.setTextSize(fu2Var.m);
        textPaint.setColor(y32.f0(0.85f, i2));
        float f4 = fu2Var.j;
        float f5 = fu2Var.l;
        canvas.drawText("Auvalys", (16.0f * f2) + f4 + f5, (fu2Var.k + f5) - (10.0f * f2), textPaint);
    }

    public void i(Canvas canvas, float f, float f2, float f3, int i) throws Resources.NotFoundException {
        Resources resources = this.X.getResources();
        int i2 = ig7.a;
        Drawable drawable = resources.getDrawable(R.drawable.ic_notification, null);
        if (drawable == null) {
            return;
        }
        drawable.setBounds(k75.m0(f), k75.m0(f2), k75.m0(f + f3), k75.m0(f2 + f3));
        drawable.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        drawable.draw(canvas);
    }

    public Typeface j(eg7 eg7Var) {
        String strA;
        boolean z;
        float fB;
        if (!(eg7Var instanceof eg7)) {
            return null;
        }
        int i = eg7Var.a;
        Context context = this.X;
        Typeface typefaceA = ig7.a(i, context);
        typefaceA.getClass();
        List list = eg7Var.c.a;
        ThreadLocal threadLocal = gh9.a;
        if (typefaceA == null) {
            return null;
        }
        if (list.isEmpty()) {
            return typefaceA;
        }
        ThreadLocal threadLocal2 = gh9.a;
        Paint paint = (Paint) threadLocal2.get();
        if (paint == null) {
            paint = new Paint();
            threadLocal2.set(paint);
        }
        paint.setFontVariationSettings(null);
        paint.setTypeface(typefaceA);
        x02 x02VarM = sg0.m(context);
        int i2 = 0;
        int i3 = (Build.VERSION.SDK_INT < 31 || context.getResources().getConfiguration().fontWeightAdjustment == Integer.MAX_VALUE) ? 0 : context.getResources().getConfiguration().fontWeightAdjustment;
        if (i3 == 0) {
            strA = sk4.a(list, null, new r46(x02VarM), 31);
        } else {
            int size = list.size();
            String str = "";
            boolean z2 = false;
            while (i2 < size) {
                yw2 yw2Var = (yw2) list.get(i2);
                if (tt3.o0(yw2Var.a(), "wght")) {
                    fB = v62.A(yw2Var.b() + i3, 1.0f, 1000.0f);
                    z = true;
                } else {
                    z = z2;
                    fB = yw2Var.b();
                }
                if (i2 != 0) {
                    str = ((Object) str) + ",";
                }
                str = ((Object) str) + "'" + yw2Var.a() + "' " + fB;
                i2++;
                z2 = z;
            }
            if (z2) {
                strA = str;
            } else {
                float fA = v62.A(i3 + 400.0f, 1.0f, 1000.0f);
                if (!list.isEmpty()) {
                    str = ((Object) str) + ",";
                }
                strA = ((Object) str) + "'wght' " + fA;
            }
        }
        paint.setFontVariationSettings(strA);
        return paint.getTypeface();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Bitmap k(List list, String str, String str2, Bitmap bitmap, List list2, y08 y08Var, g76 g76Var, dv2 dv2Var) throws Resources.NotFoundException {
        Object obj;
        float f;
        int i;
        int i2;
        int i3;
        float f2;
        float f3;
        Layout.Alignment alignment;
        StaticLayout staticLayoutBuild;
        int i4;
        int iIntValue;
        ii iiVar;
        String str3;
        String str4;
        Canvas canvas;
        boolean z;
        int i5;
        Canvas canvas2;
        int i6;
        Float fValueOf;
        float fA;
        list2.getClass();
        y08Var.getClass();
        x08 x08Var = y08Var.a;
        int iIntValue2 = ((Number) g76Var.X).intValue();
        int iIntValue3 = ((Number) g76Var.Y).intValue();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iIntValue2, iIntValue3, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        Canvas canvas3 = new Canvas(bitmapCreateBitmap);
        Integer num = (Integer) i81.L0(list2);
        int iIntValue4 = num != null ? num.intValue() : -12891526;
        Paint paint = new Paint(3);
        int i7 = y08Var.f;
        int iOrdinal = x08Var.ordinal();
        if (iOrdinal == 0) {
            obj = null;
            canvas3.drawColor(y32.R(0.6f, iIntValue4));
            if (bitmap != null) {
                Bitmap bitmapC = c(bitmap);
                ColorMatrix colorMatrix = new ColorMatrix();
                colorMatrix.setSaturation(1.45f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                float f4 = iIntValue2;
                float f5 = iIntValue3;
                f = 0.6f;
                float fMax = Math.max(f4 / bitmapC.getWidth(), f5 / bitmapC.getHeight()) * 1.15f;
                float width = bitmapC.getWidth() * fMax;
                float height = bitmapC.getHeight() * fMax;
                obj = null;
                canvas3.drawBitmap(bitmapC, (Rect) null, new RectF((f4 - width) / 2.0f, (f5 - height) / 2.0f, (f4 + width) / 2.0f, (f5 + height) / 2.0f), paint);
                paint.setColorFilter(null);
            } else {
                f = 0.6f;
            }
            float f6 = iIntValue3;
            i = 0;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f6, Color.argb(90, 0, 0, 0), Color.argb(150, 0, 0, 0), Shader.TileMode.CLAMP));
            i2 = 2;
            canvas3.drawRect(0.0f, 0.0f, iIntValue2, f6, paint);
            i3 = i;
        } else if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    k91.d();
                    return null;
                }
                float f7 = iIntValue2;
                float f8 = iIntValue3;
                i2 = 2;
                obj = null;
                paint.setShader(new LinearGradient(0.0f, 0.0f, f7, f8, iIntValue4, y32.R(0.78f, iIntValue4), Shader.TileMode.CLAMP));
                canvas3.drawRect(0.0f, 0.0f, f7, f8, paint);
                f = 0.6f;
                i = 0;
            }
            i3 = i;
        } else {
            obj = null;
            canvas3.drawColor(i7);
            if (((Color.blue(i7) * 0.0722f) + ((Color.green(i7) * 0.7152f) + (Color.red(i7) * 0.2126f))) / 255.0f > 0.5f) {
                i3 = 1;
                f = 0.6f;
                i2 = 2;
                i = 0;
            } else {
                f = 0.6f;
                i2 = 2;
                i = 0;
                i3 = 0;
            }
        }
        int i8 = y08Var.g;
        if (i8 == 0) {
            i8 = i3 != 0 ? -15461356 : -1;
        }
        int i9 = i8;
        x08 x08Var2 = x08.Y;
        if (dv2Var != null) {
            fu2 fu2VarH = x32.H(iIntValue2, iIntValue3, x08Var == x08Var2 ? 1 : i);
            Integer num2 = (Integer) i81.L0(list2);
            if (num2 != null) {
                i4 = i9;
                iIntValue = num2.intValue();
                iiVar = this;
                str3 = str;
                canvas = canvas3;
                z = true;
                i5 = i;
                str4 = str2;
            } else {
                i4 = i9;
                iIntValue = -12891526;
                iiVar = this;
                str3 = str;
                str4 = str2;
                canvas = canvas3;
                z = true;
                i5 = i;
            }
            iiVar.h(canvas, fu2VarH, str3, str4, bitmap, iIntValue, y08Var, i4);
            ae0 ae0Var = fu2VarH.n;
            RectF rectF = new RectF(ae0Var.a, ae0Var.b, ae0Var.c, ae0Var.d);
            ArrayList arrayList = dv2Var.a;
            ps3 ps3Var = dv2Var.b;
            Canvas canvas4 = canvas;
            boolean z2 = z;
            cv2 cv2Var = new cv2(this, arrayList, ps3Var, rectF, y08Var, i4, fu2VarH.a, fu2VarH.o, fu2VarH.p);
            int i10 = dv2Var.c;
            float f9 = dv2Var.d;
            if (!arrayList.isEmpty() && !ps3Var.isEmpty()) {
                int i11 = ps3Var.X;
                int iB = v62.B(i10, i5, ps3Var.Y - i11) + i11;
                float f10 = cv2Var.i[iB];
                cv2Var.C++;
                Bitmap bitmap2 = cv2Var.y;
                bitmap2.eraseColor(i5);
                canvas4.save();
                Canvas canvas5 = canvas4;
                canvas5.clipRect(rectF);
                int size = arrayList.size();
                int i12 = i5;
                while (i12 < size) {
                    Float fH = cv2Var.h(f10, i12);
                    if (fH != null) {
                        float fFloatValue = fH.floatValue();
                        ur9 ur9Var = (ur9) arrayList.get(i12);
                        boolean z3 = i12 == iB ? z2 : false;
                        if (z3 && !ur9Var.d.isEmpty() && cv2Var.g(i12)) {
                            List list3 = ur9Var.d;
                            list3.getClass();
                            if (list3.isEmpty()) {
                                fA = 0.0f;
                            } else {
                                float f11 = ((tt9) i81.J0(list3)).c;
                                fA = (v62.A(f9, 0.0f, 1.0f) * (((tt9) i81.R0(list3)).d - f11)) + f11;
                            }
                            fValueOf = Float.valueOf(cv2Var.a(fA, i12));
                        } else {
                            fValueOf = null;
                        }
                        cv2 cv2Var2 = cv2Var;
                        Canvas canvas6 = canvas5;
                        int i13 = i12;
                        cv2Var2.d(canvas6, i13, fFloatValue, Math.abs(i12 - iB), z3 ? 1.0f : 0.0f, fValueOf);
                        cv2Var = cv2Var2;
                        canvas2 = canvas6;
                        i6 = i13;
                    } else {
                        canvas2 = canvas5;
                        i6 = i12;
                    }
                    i12 = i6 + 1;
                    canvas5 = canvas2;
                }
                Canvas canvas7 = canvas5;
                long jNanoTime = System.nanoTime();
                cv2Var.z.drawRect(0.0f, 0.0f, bitmap2.getWidth(), bitmap2.getHeight(), cv2Var.A);
                float f12 = rectF.left;
                float f13 = rectF.top;
                float width2 = bitmap2.getWidth();
                float f14 = cv2Var.x;
                float height2 = (bitmap2.getHeight() * f14) + rectF.top;
                RectF rectF2 = cv2Var.t;
                rectF2.set(f12, f13, (width2 * f14) + f12, height2);
                canvas7.drawBitmap(bitmap2, (Rect) null, rectF2, cv2Var.B);
                cv2Var.G = (System.nanoTime() - jNanoTime) + cv2Var.G;
                canvas7.restore();
            }
            cv2Var.i();
            return bitmapCreateBitmap;
        }
        float fMin = Math.min(iIntValue2, iIntValue3) / 1080.0f;
        Integer num3 = (Integer) i81.L0(list2);
        int iIntValue5 = num3 != null ? num3.intValue() : -12891526;
        int i14 = i2;
        Paint paint2 = new Paint(3);
        float f15 = 84.0f * fMin;
        float f16 = f15 * f;
        float f17 = iIntValue2;
        float f18 = iIntValue3;
        RectF rectF3 = new RectF(f16, f16, f17 - f16, f18 - f16);
        b28 b28Var = y08Var.d;
        String str5 = y08Var.c;
        if (x08Var == x08Var2) {
            y32.y(canvas3, rectF3, fMin);
        }
        if (x08Var == x08Var2) {
            f2 = (f15 * 0.7f) + rectF3.left;
            f3 = f15;
        } else {
            f2 = f15;
            f3 = f2;
        }
        float f19 = f17 - f2;
        float f20 = 132.0f * fMin;
        float f21 = x08Var == x08Var2 ? (f3 * 0.7f) + rectF3.top : f3;
        RectF rectF4 = new RectF(f2, f21, f2 + f20, f21 + f20);
        g(canvas3, bitmap, rectF4, 26.0f * fMin, iIntValue5);
        TextPaint textPaint = new TextPaint(1);
        textPaint.setColor(i9);
        b(textPaint, str5, Math.max(700, (int) b28Var.Y));
        textPaint.setTextSize(46.0f * fMin);
        float f22 = (32.0f * fMin) + rectF4.right;
        float f23 = f19 - f22;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        float f24 = f2;
        canvas3.drawText(TextUtils.ellipsize(str, textPaint, f23, truncateAt).toString(), f22, rectF4.centerY() - (8.0f * fMin), textPaint);
        b(textPaint, str5, 400);
        textPaint.setTextSize(36.0f * fMin);
        textPaint.setColor(y32.f0(0.7f, i9));
        canvas3.drawText(TextUtils.ellipsize(str2, textPaint, f23, truncateAt).toString(), f22, (42.0f * fMin) + rectF4.centerY(), textPaint);
        float f25 = x08Var == x08Var2 ? rectF3.bottom - (f3 * 0.7f) : f18 - f3;
        paint2.setColor(y32.f0(0.22f, i9));
        float f26 = f25 - (96.0f * fMin);
        canvas3.drawRect(f24, f26, f19, Math.max(1.0f, 2.0f * fMin) + f26, paint2);
        float f27 = 54.0f * fMin;
        float f28 = 1.0f;
        i(canvas3, f24, f25 - f27, f27, i9);
        b(textPaint, "inter", 700);
        textPaint.setTextSize(38.0f * fMin);
        textPaint.setColor(i9);
        canvas3.drawText("Auvalys", (18.0f * fMin) + f24 + f27, f25 - (14.0f * fMin), textPaint);
        TextPaint textPaint2 = new TextPaint(1);
        textPaint2.setColor(y32.f0(0.18f, i9));
        textPaint2.setTextSize(260.0f * fMin);
        b(textPaint2, "playfair_display", 900);
        float f29 = (60.0f * fMin) + rectF4.bottom;
        float f30 = f25 - (140.0f * fMin);
        canvas3.drawText("“", f24 - (12.0f * fMin), (170.0f * fMin) + f29, textPaint2);
        boolean zO0 = tt3.o0(str5, "caveat");
        float f31 = f18 / f17;
        float f32 = f31 < 1.7f ? f31 >= 1.2f ? 124.0f : 118.0f : 132.0f;
        if (zO0) {
            f28 = 1.18f;
        }
        float f33 = f32 * f28;
        TextPaint textPaint3 = new TextPaint(1);
        textPaint3.setColor(i9);
        b(textPaint3, str5, b28Var.Y);
        String strQ0 = i81.Q0(list, "\n", null, null, null, 62);
        int iM0 = k75.m0(f19 - f24);
        float f34 = (90.0f * fMin) + f29;
        float f35 = f30 - f34;
        while (true) {
            textPaint3.setTextSize(f33 * fMin);
            int iOrdinal2 = y08Var.e.ordinal();
            if (iOrdinal2 == 0) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else if (iOrdinal2 == 1) {
                alignment = Layout.Alignment.ALIGN_CENTER;
            } else {
                if (iOrdinal2 != i14) {
                    k91.d();
                    return null;
                }
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            }
            staticLayoutBuild = StaticLayout.Builder.obtain(strQ0, 0, strQ0.length(), textPaint3, iM0).setAlignment(alignment).setLineSpacing(0.0f, 1.18f).setIncludePad(false).build();
            staticLayoutBuild.getClass();
            if (staticLayoutBuild.getHeight() <= f35 || f33 <= 36.0f) {
                break;
            }
            f33 -= 4.0f;
        }
        canvas3.save();
        canvas3.translate(f24, ((f35 - staticLayoutBuild.getHeight()) / 2.0f) + f34);
        staticLayoutBuild.draw(canvas3);
        canvas3.restore();
        return bitmapCreateBitmap;
    }

    public /* synthetic */ ii(Context context, short s) {
        this.X = context;
    }

    public ii(yq3 yq3Var) {
        this.X = (Context) yq3Var.Y;
    }
}
