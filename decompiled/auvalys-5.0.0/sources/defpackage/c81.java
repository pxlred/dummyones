package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class c81 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 2;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;
    public final /* synthetic */ Object n0;
    public final /* synthetic */ Object o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c81(g06 g06Var, wp7 wp7Var, zq5 zq5Var, pj8 pj8Var, zq5 zq5Var2, zq5 zq5Var3, ek1 ek1Var) {
        super(2, ek1Var);
        this.k0 = g06Var;
        this.l0 = wp7Var;
        this.m0 = zq5Var;
        this.j0 = pj8Var;
        this.n0 = zq5Var2;
        this.o0 = zq5Var3;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 0:
                return ((c81) o(ek1Var, im1Var)).q(dj9Var);
            case 1:
                ((c81) o(ek1Var, im1Var)).q(dj9Var);
                return dj9Var;
            default:
                return ((c81) o(ek1Var, im1Var)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.o0;
        Object obj3 = this.n0;
        Object obj4 = this.m0;
        Object obj5 = this.l0;
        Object obj6 = this.j0;
        Object obj7 = this.k0;
        switch (b) {
            case 0:
                return new c81((List) obj7, (String) obj5, (pj8) obj6, (pj8) obj4, (pj8) obj3, (pj8) obj2, ek1Var);
            case 1:
                return new c81((g06) obj7, (wp7) obj5, (zq5) obj4, (pj8) obj6, (zq5) obj3, (zq5) obj2, ek1Var);
            default:
                return new c81((Context) obj7, (s09) obj6, (String) obj5, (Integer) obj4, (qz8) obj3, (Bitmap) obj2, ek1Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v39, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.List] */
    @Override // defpackage.t90
    public final Object q(Object obj) {
        Bitmap bitmap;
        ?? arrayList;
        Object obj2;
        Object obj3;
        double d;
        List list;
        Typeface typeface;
        float f;
        Typeface typeface2;
        float f2;
        float f3;
        List list2;
        Iterator it;
        Map map;
        Object obj4;
        String upperCase;
        byte b = this.i0;
        Object obj5 = this.o0;
        Object obj6 = this.l0;
        Object obj7 = this.j0;
        Object obj8 = this.k0;
        Object obj9 = this.n0;
        Object obj10 = this.m0;
        switch (b) {
            case 0:
                x32.R(obj);
                List<g76> list3 = (List) obj8;
                int iG0 = r65.g0(j81.r0(list3, 10));
                if (iG0 < 16) {
                    iG0 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iG0);
                for (g76 g76Var : list3) {
                    linkedHashMap.put(((xb8) g76Var.X).a, (Long) g76Var.Y);
                }
                ArrayList arrayList2 = new ArrayList(j81.r0(list3, 10));
                Iterator it2 = list3.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((xb8) ((g76) it2.next()).X);
                }
                pj8 pj8Var = (pj8) obj7;
                pj8 pj8Var2 = (pj8) obj10;
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj11 = arrayList2.get(i);
                    i++;
                    xb8 xb8Var = (xb8) obj11;
                    if (!((Boolean) pj8Var.getValue()).booleanValue() || !xb8Var.i) {
                        if (!((Boolean) pj8Var2.getValue()).booleanValue() || !xb8Var.j) {
                            arrayList3.add(obj11);
                        }
                    }
                }
                List<xb8> listL0 = dt1.l0(arrayList3, (jd8) ((pj8) obj9).getValue(), ((Boolean) ((pj8) obj5).getValue()).booleanValue(), ((String) obj6).equals("liked"), new b81(linkedHashMap, (byte) 0));
                ArrayList arrayList4 = new ArrayList(j81.r0(listL0, 10));
                for (xb8 xb8Var2 : listL0) {
                    arrayList4.add(new rk4(xb8Var2.a, xb8Var2, 0, null, 12));
                }
                return arrayList4;
            case 1:
                pj8 pj8Var3 = (pj8) obj7;
                wp7 wp7Var = (wp7) obj6;
                l0 l0Var = wp7Var.e;
                Map map2 = wp7Var.d;
                x32.R(obj);
                if (((zo4) ((zq5) obj10).getValue()) == zo4.i0) {
                    g06 g06Var = (g06) obj8;
                    if (!g06Var.a) {
                        g06Var.a = true;
                        String strP = op8.p((String) map2.get("join"));
                        if (strP != null) {
                            zq5 zq5Var = (zq5) obj9;
                            js4 js4Var = (js4) pj8Var3.getValue();
                            if (tt3.o0(js4Var != null ? js4Var.b : null, strP)) {
                                um2.t("live.room", l0Var);
                            } else {
                                zq5Var.setValue(new g76(strP, map2.get("joinName")));
                            }
                        }
                        if (tt3.o0(map2.get("start"), "1")) {
                            if (((js4) pj8Var3.getValue()) != null) {
                                um2.t("live.room", l0Var);
                            } else {
                                ((zq5) obj5).setValue(Boolean.TRUE);
                            }
                        }
                    }
                }
                return dj9.a;
            default:
                Integer num = (Integer) obj10;
                qz8 qz8Var = (qz8) obj9;
                x32.R(obj);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1080, 1920, Bitmap.Config.ARGB_8888);
                bitmapCreateBitmap.getClass();
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                canvas.drawColor(-15724010);
                x33 x33Var = x33.a;
                Context context = (Context) obj8;
                Typeface typefaceJ = x33Var.j(700, context);
                Typeface typefaceH = x33.h(x33Var, context, "plus_jakarta_sans", 800);
                Typeface typefaceH2 = x33.h(x33Var, context, "plus_jakarta_sans", 500);
                Paint paint = new Paint(129);
                paint.setTypeface(typefaceJ);
                paint.setTextSize(34.0f);
                paint.setColor(-6643282);
                paint.setLetterSpacing(0.18f);
                String string = context.getString(R.string.temu_title);
                string.getClass();
                String upperCase2 = string.toUpperCase(Locale.ROOT);
                upperCase2.getClass();
                canvas.drawText(upperCase2, 540.0f - (paint.measureText(upperCase2) / 2.0f), 170.0f, paint);
                s09 s09Var = (s09) obj7;
                List listA = s09Var.a();
                Map mapB = a19.b(s09Var);
                int size2 = listA.size();
                float f4 = size2 <= 2 ? 89.6f : size2 <= 4 ? 75.600006f : size2 <= 6 ? 64.4f : 53.2f;
                float f5 = size2 <= 2 ? 156.8f : 184.8f;
                if (size2 <= 1) {
                    bitmap = bitmapCreateBitmap;
                    arrayList = r55.Y(new g76(Float.valueOf(540.0f - f5), Float.valueOf(470.0f)));
                } else {
                    bitmap = bitmapCreateBitmap;
                    arrayList = new ArrayList(size2);
                    int i2 = 0;
                    while (i2 < size2) {
                        if (size2 == 2) {
                            obj2 = obj5;
                            obj3 = obj6;
                            d = i2 * 3.141592653589793d;
                        } else {
                            obj2 = obj5;
                            obj3 = obj6;
                            d = ((i2 * 6.283185307179586d) / size2) - 1.5707963267948966d;
                        }
                        double d2 = d;
                        double d3 = f5;
                        arrayList.add(new g76(Float.valueOf(540.0f + ((float) (Math.cos(d2) * d3))), Float.valueOf(470.0f + ((float) (Math.sin(d2) * d3)))));
                        i2++;
                        obj5 = obj2;
                        obj6 = obj3;
                    }
                }
                Object obj12 = obj5;
                Object obj13 = obj6;
                Paint paint2 = new Paint(1);
                x33 x33Var2 = x33.a;
                paint2.setColor(x33.r(0.3f, -854793));
                paint2.setStrokeWidth(6.7200003f);
                paint2.setStrokeCap(Paint.Cap.ROUND);
                paint2.setStyle(Paint.Style.STROKE);
                if (size2 <= 1) {
                    typeface2 = typefaceJ;
                    typeface = typefaceH;
                    f = f4;
                    canvas.drawLine(((Number) ((g76) arrayList.get(0)).X).floatValue(), ((Number) ((g76) arrayList.get(0)).Y).floatValue(), 540.0f, 470.0f, paint2);
                    Paint paint3 = new Paint(paint2);
                    list = listA;
                    paint3.setPathEffect(new DashPathEffect(new float[]{16.800001f, 16.800001f}, 0.0f));
                    float f6 = 540.0f + f5;
                    canvas.drawLine(540.0f, 470.0f, f6, 470.0f, paint3);
                    canvas.drawCircle(f6, 470.0f, f, paint3);
                    f2 = 540.0f;
                    f3 = 470.0f;
                } else {
                    list = listA;
                    typeface = typefaceH;
                    f = f4;
                    float f7 = 540.0f;
                    Paint paint4 = paint2;
                    typeface2 = typefaceJ;
                    for (g76 g76Var2 : arrayList) {
                        Paint paint5 = paint4;
                        canvas.drawLine(((Number) g76Var2.X).floatValue(), ((Number) g76Var2.Y).floatValue(), 540.0f, 470.0f, paint5);
                        f7 = 540.0f;
                        paint4 = paint5;
                    }
                    f2 = f7;
                    f3 = 470.0f;
                }
                Paint paint6 = new Paint(1);
                paint6.setColor(-15724010);
                canvas.drawCircle(f2, f3, 22.4f, paint6);
                Paint paint7 = new Paint(1);
                paint7.setColor(-854793);
                canvas.drawCircle(f2, f3, 15.68f, paint7);
                Iterator it3 = list.iterator();
                int i3 = 0;
                List list4 = arrayList;
                while (it3.hasNext()) {
                    Object next = it3.next();
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        r55.l0();
                        throw null;
                    }
                    h19 h19Var = (h19) next;
                    g76 g76Var3 = (g76) i81.M0(i3, list4);
                    if (g76Var3 == null) {
                        list2 = list4;
                        it = it3;
                        map = mapB;
                        obj4 = obj12;
                    } else {
                        list2 = list4;
                        float fFloatValue = ((Number) g76Var3.X).floatValue();
                        float fFloatValue2 = ((Number) g76Var3.Y).floatValue();
                        it = it3;
                        p81 p81Var = (p81) mapB.get(h19Var.a);
                        map = mapB;
                        int iV0 = k75.v0(p81Var != null ? p81Var.a : a19.a(i3));
                        obj4 = obj12;
                        Paint paint8 = new Paint(1);
                        paint8.setColor(-15724010);
                        canvas.drawCircle(fFloatValue, fFloatValue2, 10.08f + f, paint8);
                        Paint paint9 = new Paint(1);
                        paint9.setColor(iV0);
                        canvas.drawCircle(fFloatValue, fFloatValue2, f, paint9);
                        int iV02 = k75.v0(a19.c(iV0 << 32));
                        Paint paint10 = new Paint(129);
                        paint10.setTypeface(typeface2);
                        paint10.setTextSize(0.95f * f);
                        paint10.setColor(iV02);
                        Paint.FontMetrics fontMetrics = paint10.getFontMetrics();
                        String str = h19Var.b;
                        str.getClass();
                        String string2 = rp8.D0(str).toString();
                        int iCharCount = 0;
                        while (true) {
                            if (iCharCount < string2.length()) {
                                int iCodePointAt = string2.codePointAt(iCharCount);
                                if (Character.isLetterOrDigit(iCodePointAt)) {
                                    char[] chars = Character.toChars(iCodePointAt);
                                    chars.getClass();
                                    String str2 = new String(chars);
                                    Locale locale = Locale.ROOT;
                                    locale.getClass();
                                    upperCase = str2.toUpperCase(locale);
                                    upperCase.getClass();
                                } else {
                                    iCharCount += Character.charCount(iCodePointAt);
                                }
                            } else {
                                upperCase = "?";
                            }
                        }
                        canvas.drawText(upperCase, fFloatValue - (paint10.measureText(upperCase) / 2.0f), fFloatValue2 - ((fontMetrics.ascent + fontMetrics.descent) / 2.0f), paint10);
                    }
                    i3 = i4;
                    list4 = list2;
                    it3 = it;
                    mapB = map;
                    obj12 = obj4;
                }
                Object obj14 = obj12;
                StaticLayout staticLayoutA = c09.a((String) obj13, new TextPaint(c09.b(typeface2, 66.0f, -854793)), 880, 2, Layout.Alignment.ALIGN_CENTER);
                canvas.save();
                canvas.translate(100.0f, 800.0f);
                staticLayoutA.draw(canvas);
                canvas.restore();
                float height = staticLayoutA.getHeight() + 800.0f + 50.0f;
                if (num != null) {
                    Paint paintB = c09.b(typeface, 230.0f, -854793);
                    Paint.FontMetrics fontMetrics2 = paintB.getFontMetrics();
                    String str3 = num + "%";
                    canvas.drawText(str3, 540.0f - (paintB.measureText(str3) / 2.0f), height - (fontMetrics2.ascent * 0.82f), paintB);
                    float f8 = ((-fontMetrics2.ascent) * 0.82f) + 24.0f + height;
                    String string3 = context.getString(R.string.temu_card_match);
                    string3.getClass();
                    Paint paintB2 = c09.b(typefaceH2, 52.0f, -6643282);
                    canvas.drawText(string3, 540.0f - (paintB2.measureText(string3) / 2.0f), f8 + 52.0f, paintB2);
                    height = 120.0f + f8;
                }
                if (qz8Var != null) {
                    float fMax = Math.max(height + 30.0f, 1340.0f);
                    String string4 = context.getString(R.string.temu_card_bridge);
                    string4.getClass();
                    String upperCase3 = string4.toUpperCase(Locale.ROOT);
                    upperCase3.getClass();
                    Paint paintB3 = c09.b(typeface2, 34.0f, -6643282);
                    paintB3.setLetterSpacing(0.1f);
                    canvas.drawText(upperCase3, 540.0f - (paintB3.measureText(upperCase3) / 2.0f), fMax, paintB3);
                    float f9 = fMax + 40.0f;
                    RectF rectF = new RectF(110.0f, f9, 970.0f, 220.0f + f9);
                    Paint paint11 = new Paint(1);
                    paint11.setColor(-14934234);
                    canvas.drawRoundRect(rectF, 44.0f, 44.0f, paint11);
                    float f10 = rectF.left;
                    float f11 = rectF.top;
                    RectF rectF2 = new RectF(f10 + 30.0f, 30.0f + f11, f10 + 190.0f, f11 + 190.0f);
                    Bitmap bitmap2 = (Bitmap) obj14;
                    if (bitmap2 == null) {
                        Paint paint12 = new Paint(1);
                        paint12.setColor(-14012873);
                        canvas.drawRoundRect(rectF2, 28.0f, 28.0f, paint12);
                    } else {
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                        float fMin = Math.min(bitmap2.getWidth(), bitmap2.getHeight());
                        float fMax2 = Math.max(rectF2.width(), rectF2.height()) / fMin;
                        Matrix matrix = new Matrix();
                        matrix.setScale(fMax2, fMax2);
                        matrix.postTranslate(rectF2.left - (((bitmap2.getWidth() - fMin) / 2.0f) * fMax2), rectF2.top - (((bitmap2.getHeight() - fMin) / 2.0f) * fMax2));
                        bitmapShader.setLocalMatrix(matrix);
                        Paint paint13 = new Paint(3);
                        paint13.setShader(bitmapShader);
                        canvas.drawRoundRect(rectF2, 28.0f, 28.0f, paint13);
                    }
                    float f12 = rectF2.right + 34.0f;
                    int i5 = (int) ((rectF.right - 34.0f) - f12);
                    String str4 = qz8Var.b;
                    TextPaint textPaint = new TextPaint(c09.b(typeface2, 48.0f, -854793));
                    Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                    StaticLayout staticLayoutA2 = c09.a(str4, textPaint, i5, 2, alignment);
                    StaticLayout staticLayoutA3 = c09.a(i81.Q0(qz8Var.c, ", ", null, null, null, 62), new TextPaint(c09.b(typefaceH2, 38.0f, -6643282)), i5, 1, alignment);
                    canvas.save();
                    canvas.translate(f12, rectF.centerY() - (((staticLayoutA2.getHeight() + 10.0f) + staticLayoutA3.getHeight()) / 2.0f));
                    staticLayoutA2.draw(canvas);
                    canvas.translate(0.0f, staticLayoutA2.getHeight() + 10.0f);
                    staticLayoutA3.draw(canvas);
                    canvas.restore();
                }
                t.q(canvas, 1080, 1920, typeface);
                return bitmap;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c81(Context context, s09 s09Var, String str, Integer num, qz8 qz8Var, Bitmap bitmap, ek1 ek1Var) {
        super(2, ek1Var);
        this.k0 = context;
        this.j0 = s09Var;
        this.l0 = str;
        this.m0 = num;
        this.n0 = qz8Var;
        this.o0 = bitmap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c81(List list, String str, pj8 pj8Var, pj8 pj8Var2, pj8 pj8Var3, pj8 pj8Var4, ek1 ek1Var) {
        super(2, ek1Var);
        this.k0 = list;
        this.l0 = str;
        this.j0 = pj8Var;
        this.m0 = pj8Var2;
        this.n0 = pj8Var3;
        this.o0 = pj8Var4;
    }
}
