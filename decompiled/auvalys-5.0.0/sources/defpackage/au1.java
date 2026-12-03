package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class au1 {
    public static final sw8 a = new sw8(new un1(4));

    public static void a(Canvas canvas, w69 w69Var, List list) {
        w69Var.getClass();
        zt1 zt1VarB = b(w69Var, list);
        List list2 = zt1VarB.d;
        float f = zt1VarB.e;
        Paint paint = zt1VarB.a;
        canvas.save();
        canvas.translate(w69Var.e, w69Var.f);
        canvas.rotate(w69Var.h);
        float f2 = zt1VarB.g;
        float f3 = (-f2) / 2.0f;
        Integer num = zt1VarB.c;
        if (num != null) {
            float textSize = paint.getTextSize() * 0.28f;
            float f4 = zt1VarB.f;
            RectF rectF = new RectF((-f4) / 2.0f, f3, f4 / 2.0f, f3 + f2);
            Paint paint2 = new Paint(1);
            paint2.setColor(num.intValue());
            x33 x33Var = x33.a;
            paint2.setShadowLayer(textSize, 0.0f, textSize * 0.3f, x33.r(0.3f, -16777216));
            canvas.drawRoundRect(rectF, textSize, textSize, paint2);
        }
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float size = ((f2 - (list2.size() * f)) / 2.0f) + f3;
        int i = 0;
        for (Object obj : list2) {
            int i2 = i + 1;
            if (i < 0) {
                r55.l0();
                throw null;
            }
            String str = (String) obj;
            float fMeasureText = paint.measureText(str);
            float f5 = ((i * f) + size) - fontMetrics.ascent;
            Paint paint3 = zt1VarB.b;
            if (paint3 != null) {
                canvas.drawText(str, (-fMeasureText) / 2.0f, f5, paint3);
            }
            if (paint.getColor() != 0) {
                canvas.drawText(str, (-fMeasureText) / 2.0f, f5, paint);
            }
            i = i2;
        }
        canvas.restore();
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static zt1 b(w69 w69Var, List list) {
        List list2;
        Paint paint;
        Integer num;
        Iterator it;
        Integer num2;
        w69Var.getClass();
        int i = w69Var.d;
        int iIntValue = i != -3 ? i != -2 ? (i == -1 || (num2 = (Integer) i81.M0(i, list)) == null) ? -1 : num2.intValue() : -15724010 : -14249;
        float f = w69Var.g * 104.0f * 0.78f;
        Paint paint2 = new Paint(129);
        List listM1 = i81.m1(rp8.r0(w69Var.b, new char[]{'\n'}), 3);
        int iOrdinal = w69Var.c.ordinal();
        if (iOrdinal == 0) {
            paint2.setTypeface(Typeface.create("sans-serif-medium", 0));
            paint2.setTextSize(f);
            paint2.setColor(iIntValue);
            x33 x33Var = x33.a;
            paint2.setShadowLayer(0.14f * f, 0.0f, f * 0.04f, x33.r(0.45f, -16777216));
        } else if (iOrdinal == 1) {
            paint2.setTypeface(Typeface.create("sans-serif-black", 0));
            paint2.setTextSize(f);
            paint2.setColor(iIntValue);
            paint2.setLetterSpacing(0.12f);
            ArrayList arrayList = new ArrayList(j81.r0(listM1, 10));
            Iterator it2 = listM1.iterator();
            while (it2.hasNext()) {
                String upperCase = ((String) it2.next()).toUpperCase(Locale.ROOT);
                upperCase.getClass();
                arrayList.add(upperCase);
            }
            x33 x33Var2 = x33.a;
            paint2.setShadowLayer(0.1f * f, 0.0f, f * 0.03f, x33.r(0.35f, -16777216));
            list2 = arrayList;
            paint = null;
            num = null;
            Paint.FontMetrics fontMetrics = paint2.getFontMetrics();
            float f2 = (fontMetrics.descent - fontMetrics.ascent) * 1.02f;
            it = list2.iterator();
            if (!it.hasNext()) {
            }
        } else {
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    paint2.setTypeface(Typeface.create("sans-serif-black", 0));
                    paint2.setTextSize(f * 0.82f);
                    paint2.setLetterSpacing(0.06f);
                    ArrayList arrayList2 = new ArrayList(j81.r0(listM1, 10));
                    Iterator it3 = listM1.iterator();
                    while (it3.hasNext()) {
                        String upperCase2 = ((String) it3.next()).toUpperCase(Locale.ROOT);
                        upperCase2.getClass();
                        arrayList2.add(upperCase2);
                    }
                    Integer numValueOf = Integer.valueOf(iIntValue);
                    paint2.setColor(ea1.e(iIntValue) > 0.45d ? -15724010 : -1);
                    list2 = arrayList2;
                    num = numValueOf;
                    paint = null;
                } else {
                    if (iOrdinal != 4) {
                        k91.d();
                        return null;
                    }
                    paint2.setTypeface(Typeface.create("sans-serif-black", 0));
                    paint2.setTextSize(f);
                    paint2.setColor(0);
                    Paint paint3 = new Paint(paint2);
                    paint3.setStyle(Paint.Style.STROKE);
                    paint3.setStrokeWidth(5.0f);
                    paint3.setColor(iIntValue);
                    paint3.setStrokeJoin(Paint.Join.ROUND);
                    paint = paint3;
                    list2 = listM1;
                    num = null;
                }
                Paint.FontMetrics fontMetrics2 = paint2.getFontMetrics();
                float f22 = (fontMetrics2.descent - fontMetrics2.ascent) * 1.02f;
                it = list2.iterator();
                if (!it.hasNext()) {
                    ju1.p();
                    return null;
                }
                float fMeasureText = paint2.measureText((String) it.next());
                while (it.hasNext()) {
                    fMeasureText = Math.max(fMeasureText, paint2.measureText((String) it.next()));
                }
                float textSize = num != null ? paint2.getTextSize() * 0.32f : 0.0f;
                return new zt1(paint2, paint, num, list2, f22, (2.0f * textSize) + fMeasureText, (textSize * 1.2f) + (list2.size() * f22));
            }
            paint2.setTypeface(Typeface.create(Typeface.SERIF, 3));
            paint2.setTextSize(1.08f * f);
            paint2.setColor(iIntValue);
            x33 x33Var3 = x33.a;
            paint2.setShadowLayer(0.12f * f, 0.0f, f * 0.04f, x33.r(0.4f, -16777216));
        }
        list2 = listM1;
        paint = null;
        num = null;
        Paint.FontMetrics fontMetrics22 = paint2.getFontMetrics();
        float f222 = (fontMetrics22.descent - fontMetrics22.ascent) * 1.02f;
        it = list2.iterator();
        if (!it.hasNext()) {
        }
    }

    public static g76 c(dm8 dm8Var, Bitmap bitmap) {
        dm8Var.getClass();
        float f = dm8Var.f * 240.0f;
        if (dm8Var.b != fm8.h0 || bitmap == null) {
            return new g76(Float.valueOf(f), Float.valueOf(f));
        }
        float fMax = f / Math.max(bitmap.getWidth(), bitmap.getHeight());
        return new g76(Float.valueOf(bitmap.getWidth() * fMax), Float.valueOf(bitmap.getHeight() * fMax));
    }
}
