package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zq0 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 4;
    public boolean j0;
    public /* synthetic */ Object k0;
    public Serializable l0;
    public Object m0;
    public Object n0;
    public Object o0;
    public Object p0;
    public final /* synthetic */ Object q0;
    public final /* synthetic */ Object r0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zq0(rj4 rj4Var, qn3 qn3Var, String str, zq5 zq5Var, im1 im1Var, zq5 zq5Var2, Context context, zq5 zq5Var3, ek1 ek1Var) {
        super(2, ek1Var);
        this.m0 = rj4Var;
        this.n0 = qn3Var;
        this.l0 = str;
        this.o0 = zq5Var;
        this.p0 = im1Var;
        this.k0 = zq5Var2;
        this.q0 = context;
        this.r0 = zq5Var3;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return ((zq0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 1:
                return ((zq0) o((ek1) obj2, (fw6) obj)).q(dj9Var);
            case 2:
                return ((zq0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 3:
                return ((zq0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            default:
                return ((zq0) o((ek1) obj2, (im1) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.r0;
        Object obj3 = this.q0;
        switch (b) {
            case 0:
                zq0 zq0Var = new zq0((ar0) obj3, (String) this.l0, (vf) obj2, ek1Var);
                zq0Var.k0 = obj;
                return zq0Var;
            case 1:
                zq0 zq0Var2 = new zq0((zq5) this.n0, (String) this.l0, (pj8) this.o0, (pj8) this.p0, (pj8) obj3, (pj8) obj2, ek1Var);
                zq0Var2.k0 = obj;
                return zq0Var2;
            case 2:
                return new zq0((rj4) this.m0, (qn3) this.n0, (String) this.l0, (zq5) this.o0, (im1) this.p0, (zq5) this.k0, (Context) obj3, (zq5) obj2, ek1Var);
            case 3:
                zq0 zq0Var3 = new zq0((List) this.m0, (List) this.n0, (bx7) this.o0, (oc9[]) this.p0, (v13) obj3, (yc7) this.l0, (bq) obj2, ek1Var);
                zq0Var3.k0 = obj;
                return zq0Var3;
            default:
                zq0 zq0Var4 = new zq0((Context) this.o0, (String) this.p0, (String) obj3, (String) obj2, ek1Var);
                zq0Var4.k0 = obj;
                return zq0Var4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x050c A[Catch: all -> 0x04af, TRY_ENTER, TryCatch #3 {all -> 0x04af, blocks: (B:107:0x04a4, B:133:0x058a, B:135:0x058e, B:137:0x05a8, B:138:0x05ad, B:140:0x05b3, B:141:0x05b8, B:143:0x05be, B:144:0x05c1, B:146:0x05c7, B:116:0x050c, B:118:0x051c, B:120:0x052b, B:122:0x0531, B:123:0x053e, B:125:0x0544, B:127:0x0563, B:129:0x0569, B:130:0x0576), top: B:155:0x04a4 }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x058e A[Catch: all -> 0x04af, TryCatch #3 {all -> 0x04af, blocks: (B:107:0x04a4, B:133:0x058a, B:135:0x058e, B:137:0x05a8, B:138:0x05ad, B:140:0x05b3, B:141:0x05b8, B:143:0x05be, B:144:0x05c1, B:146:0x05c7, B:116:0x050c, B:118:0x051c, B:120:0x052b, B:122:0x0531, B:123:0x053e, B:125:0x0544, B:127:0x0563, B:129:0x0569, B:130:0x0576), top: B:155:0x04a4 }] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x05cc  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x05d5  */
    /* JADX WARN: Type inference failed for: r0v12, types: [t14] */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v3, types: [vf] */
    /* JADX WARN: Type inference failed for: r12v9, types: [java.util.concurrent.CancellationException] */
    /* JADX WARN: Type inference failed for: r1v10, types: [t14] */
    /* JADX WARN: Type inference failed for: r2v11, types: [g24] */
    /* JADX WARN: Type inference failed for: r3v7, types: [g24] */
    /* JADX WARN: Type inference failed for: r5v20, types: [android.graphics.Bitmap, java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:131:0x0587 -> B:109:0x04ac). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        ad7 ad7VarE;
        ek1 ek1Var;
        ad7 ad7Var;
        ad7 ad7Var2;
        ad7 ad7Var3;
        ek1 ek1Var2;
        Object objX0;
        Integer num;
        Object objA;
        tg7 tg7Var;
        String str;
        Object objX02;
        Context context;
        String str2;
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.r0;
        Object obj3 = this.q0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                ar0 ar0Var = (ar0) obj3;
                vf vfVar = (vf) obj2;
                im1 im1Var = (im1) this.k0;
                boolean z = this.j0;
                if (!z) {
                    ad7VarE = yf9.e(obj);
                    ek1Var = null;
                    ad7VarE.X = rr5.v(im1Var, null, new m0((Object) ar0Var, this.l0, (Object) vfVar, ek1Var, (byte) 14), 3);
                    ad7 ad7Var4 = new ad7();
                    ad7Var4.X = rr5.v(im1Var, null, new j9(vfVar, ek1Var, (byte) 5), 3);
                    ad7 ad7Var5 = new ad7();
                    ad7Var5.X = rr5.Y(im1Var, null, null, new b7(2, ek1Var, (byte) 3), 3);
                    ad7 ad7Var6 = new ad7();
                    ad7Var6.X = rr5.Y(im1Var, null, null, new lv(ar0Var, ek1Var, (byte) 1), 3);
                    ad7Var = ad7Var5;
                    ad7Var2 = ad7Var4;
                    ad7Var3 = ad7Var6;
                    if (r55.X(im1Var)) {
                    }
                } else {
                    if (!z) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ad7Var3 = (ad7) this.p0;
                    ad7Var = (ad7) this.o0;
                    ad7Var2 = (ad7) this.n0;
                    ad7 ad7Var7 = (ad7) this.m0;
                    try {
                        x32.R(obj);
                        Object objD = obj;
                        ?? r12 = 0;
                        ad7VarE = ad7Var7;
                        w06 w06Var = (w06) objD;
                        if (w06Var == null) {
                            Log.i("CXCP", "Camera open completed: " + w06Var);
                            t14 t14Var = (pz1) ad7VarE.X;
                            if (t14Var != null) {
                                ((g24) t14Var).j(r12);
                            }
                            t14 t14Var2 = (pz1) ad7Var2.X;
                            if (t14Var2 != null) {
                                ((g24) t14Var2).j(r12);
                            }
                            ?? r1 = (t14) ad7Var.X;
                            if (r1 != 0) {
                                r1.j(r12);
                            }
                            ?? r0 = (t14) ad7Var3.X;
                            if (r0 != 0) {
                                r0.j(r12);
                            }
                            return w06Var;
                        }
                        ek1Var = r12;
                        if (r55.X(im1Var)) {
                            return new w06(ek1Var, new ao0(12), 1);
                        }
                        zl1 zl1Var = this.Y;
                        zl1Var.getClass();
                        xt7 xt7Var = new xt7(zl1Var);
                        pz1 pz1Var = (pz1) ad7VarE.X;
                        if (pz1Var != null) {
                            xt7Var.g(pz1Var.p(), new xq0(ad7VarE, ek1Var, (byte) 0));
                        }
                        pz1 pz1Var2 = (pz1) ad7Var2.X;
                        if (pz1Var2 != null) {
                            xt7Var.g(pz1Var2.p(), new xq0(ad7Var2, ek1Var, (byte) 1));
                        }
                        t14 t14Var3 = (t14) ad7Var.X;
                        if (t14Var3 != null) {
                            ek1 ek1Var3 = ek1Var;
                            ad7 ad7Var8 = ad7VarE;
                            ad7Var7 = ad7Var8;
                            ek1Var2 = ek1Var3;
                            xt7Var.h(t14Var3.g0(), new yq0(ad7Var, ad7Var8, vfVar, ek1Var3, (byte) 0));
                        } else {
                            ek1Var2 = ek1Var;
                            ad7Var7 = ad7VarE;
                        }
                        t14 t14Var4 = (t14) ad7Var3.X;
                        if (t14Var4 != null) {
                            xt7Var.h(t14Var4.g0(), new tm(ad7Var3, ek1Var2, (byte) 1));
                        }
                        this.k0 = im1Var;
                        this.m0 = ad7Var7;
                        this.n0 = ad7Var2;
                        this.o0 = ad7Var;
                        this.p0 = ad7Var3;
                        this.j0 = true;
                        objD = xt7.d(xt7Var, this);
                        r12 = ek1Var2;
                        if (objD == jm1Var) {
                            return jm1Var;
                        }
                        ad7VarE = ad7Var7;
                        w06 w06Var2 = (w06) objD;
                        if (w06Var2 == null) {
                        }
                    } catch (Throwable th) {
                        Log.e("CXCP", "Unexpected throwable during camera opening!", th);
                        throw th;
                    }
                }
            case 1:
                fw6 fw6Var = (fw6) this.k0;
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    List list = (List) ((zq5) this.n0).getValue();
                    if (list == null) {
                        return dj9Var;
                    }
                    px1 px1Var = w32.a;
                    c81 c81Var = new c81(list, (String) this.l0, (pj8) this.o0, (pj8) this.p0, (pj8) obj3, (pj8) obj2, (ek1) null);
                    this.k0 = null;
                    this.m0 = fw6Var;
                    this.j0 = true;
                    objX0 = rr5.x0(px1Var, c81Var, this);
                    if (objX0 == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fw6Var = (fw6) this.m0;
                    x32.R(obj);
                    objX0 = obj;
                }
                fw6Var.setValue(objX0);
                return dj9Var;
            case 2:
                zq5 zq5Var = (zq5) obj2;
                zq5 zq5Var2 = (zq5) this.k0;
                boolean z3 = this.j0;
                vi8 vi8Var = vi8.a;
                try {
                } catch (cn3 e) {
                    zq5Var2.setValue(vi8Var);
                    int iOrdinal = e.X.ordinal();
                    if (iOrdinal == 0) {
                        num = new Integer(R.string.imports_error_link);
                    } else if (iOrdinal == 1) {
                        num = new Integer(R.string.imports_error_read);
                    } else if (iOrdinal == 2) {
                        num = new Integer(R.string.imports_error_empty);
                    } else if (iOrdinal == 3) {
                        num = new Integer(R.string.imports_error_none);
                    } else if (iOrdinal == 4) {
                        num = new Integer(R.string.imports_error_save);
                    } else {
                        k91.d();
                    }
                    zq5Var.setValue(num);
                    return dj9Var;
                } catch (CancellationException e2) {
                    throw e2;
                } catch (Exception unused) {
                    zq5Var2.setValue(vi8Var);
                    zq5Var.setValue(new Integer(R.string.imports_error_read));
                    return dj9Var;
                }
                if (!z3) {
                    x32.R(obj);
                    rj4 rj4Var = (rj4) this.m0;
                    qn3 qn3Var = (qn3) this.n0;
                    String str3 = (String) ((zq5) this.o0).getValue();
                    String str4 = (String) this.l0;
                    im1 im1Var2 = (im1) this.p0;
                    jr2 jr2Var = new jr2(im1Var2, zq5Var2, (byte) 18);
                    zm3 zm3Var = new zm3((Context) obj3, im1Var2, null);
                    this.j0 = true;
                    objA = rj4Var.a(qn3Var, str3, str4, jr2Var, zm3Var, this);
                    if (objA == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z3) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objA = obj;
                }
                zq5Var2.setValue(new ui8((on3) objA));
                return dj9Var;
            case 3:
                im1 im1Var3 = (im1) this.k0;
                boolean z4 = this.j0;
                if (z4) {
                    if (z4) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                List list2 = (List) this.m0;
                List list3 = (List) this.n0;
                bx7 bx7Var = (bx7) this.o0;
                oc9[] oc9VarArr = (oc9[]) this.p0;
                v13 v13Var = (v13) obj3;
                yc7 yc7Var = (yc7) this.l0;
                bq bqVar = (bq) obj2;
                ArrayList arrayList = new ArrayList(j81.r0(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    px1 px1Var2 = w32.a;
                    arrayList.add(rr5.v(im1Var3, mw1.Z, new ln3(list3, iIntValue, bx7Var, oc9VarArr, v13Var, yc7Var, bqVar, null), 2));
                }
                this.k0 = null;
                this.j0 = true;
                Object objY = oz.Y(arrayList, this);
                return objY == jm1Var ? jm1Var : objY;
            default:
                boolean z5 = this.j0;
                try {
                    if (!z5) {
                        x32.R(obj);
                        Context context2 = (Context) this.o0;
                        str = (String) this.p0;
                        String str5 = (String) obj3;
                        String str6 = (String) obj2;
                        px1 px1Var3 = w32.a;
                        mw1 mw1Var = mw1.Z;
                        gm6 gm6Var = new gm6(str6, context2, null);
                        this.k0 = null;
                        this.m0 = context2;
                        this.l0 = str;
                        this.n0 = str5;
                        this.j0 = true;
                        objX02 = rr5.x0(mw1Var, gm6Var, this);
                        if (objX02 == jm1Var) {
                            return jm1Var;
                        }
                        context = context2;
                        str2 = str5;
                    } else {
                        if (!z5) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        str2 = (String) this.n0;
                        String str7 = (String) this.l0;
                        context = (Context) this.m0;
                        x32.R(obj);
                        str = str7;
                        objX02 = obj;
                    }
                    Bitmap bitmap = (Bitmap) objX02;
                    ?? CreateBitmap = Bitmap.createBitmap(1620, 2025, Bitmap.Config.ARGB_8888);
                    CreateBitmap.getClass();
                    Canvas canvas = new Canvas(CreateBitmap);
                    canvas.scale(1.5f, 1.5f);
                    canvas.drawColor(-16053233);
                    x33 x33Var = x33.a;
                    Integer numQ = x33.q(bitmap);
                    int iIntValue2 = numQ != null ? numQ.intValue() : -7564381;
                    if (bitmap != null) {
                        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, 96, 96, true);
                        bitmapCreateScaledBitmap.getClass();
                        x33.f(canvas, x33.b(bitmapCreateScaledBitmap, 6.0f, false), new RectF(-60.0f, -60.0f, 1140.0f, 1410.0f), new Paint(6));
                        canvas.drawColor(x33.r(0.6f, -16777216));
                    }
                    s57.A(canvas, 180.0f, 220.0f, 700.0f, iIntValue2, 0.45f);
                    s57.A(canvas, 920.0f, 1180.0f, 640.0f, iIntValue2, 0.32f);
                    RectF rectF = new RectF(80.0f, 110.0f, 1000.0f, 1200.0f);
                    Paint paint = new Paint(1);
                    paint.setColor(x33.r(0.35f, -16777216));
                    BlurMaskFilter.Blur blur = BlurMaskFilter.Blur.NORMAL;
                    paint.setMaskFilter(new BlurMaskFilter(40.0f, blur));
                    canvas.drawRoundRect(rectF, 84.0f, 84.0f, paint);
                    Paint paint2 = new Paint(1);
                    float f = rectF.top;
                    float f2 = rectF.bottom;
                    int iR = x33.r(0.13f, -1);
                    int iR2 = x33.r(0.05f, -1);
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    paint2.setShader(new LinearGradient(0.0f, f, 0.0f, f2, iR, iR2, tileMode));
                    canvas.drawRoundRect(rectF, 84.0f, 84.0f, paint2);
                    RectF rectF2 = new RectF(rectF);
                    rectF2.inset(1.5f, 1.5f);
                    Paint paint3 = new Paint(1);
                    paint3.setStyle(Paint.Style.STROKE);
                    paint3.setStrokeWidth(3.0f);
                    paint3.setShader(new LinearGradient(rectF.left, rectF.top, rectF.right, rectF.bottom, new int[]{x33.r(0.5f, -1), x33.r(0.08f, -1), x33.r(0.35f, iIntValue2)}, new float[]{0.0f, 0.55f, 1.0f}, tileMode));
                    canvas.drawRoundRect(rectF2, 84.0f, 84.0f, paint3);
                    float f3 = rectF.left + 70.0f;
                    float f4 = rectF.top + 70.0f;
                    RectF rectF3 = new RectF(f3, f4, rectF.right - 70.0f, (rectF.width() - 140.0f) + f4);
                    RectF rectF4 = new RectF(rectF3);
                    rectF4.offset(0.0f, 18.0f);
                    Paint paint4 = new Paint(1);
                    paint4.setColor(x33.r(0.5f, -16777216));
                    paint4.setMaskFilter(new BlurMaskFilter(36.0f, blur));
                    canvas.drawRoundRect(rectF4, 56.0f, 56.0f, paint4);
                    s57.J(canvas, bitmap, rectF3, iIntValue2);
                    Typeface typefaceJ = x33Var.j(700, context);
                    Typeface typefaceH = x33.h(x33Var, context, "plus_jakarta_sans", 500);
                    TextPaint textPaint = new TextPaint(129);
                    textPaint.setTypeface(typefaceJ);
                    textPaint.setTextSize(58.0f);
                    textPaint.setColor(-723464);
                    StaticLayout.Builder maxLines = StaticLayout.Builder.obtain(str, 0, str.length(), textPaint, Math.max(1, (int) rectF3.width())).setAlignment(Layout.Alignment.ALIGN_NORMAL).setMaxLines(2);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    StaticLayout staticLayoutBuild = maxLines.setEllipsize(truncateAt).setLineSpacing(0.0f, 1.05f).build();
                    staticLayoutBuild.getClass();
                    canvas.save();
                    canvas.translate(rectF3.left, rectF3.bottom + 44.0f);
                    staticLayoutBuild.draw(canvas);
                    canvas.restore();
                    TextPaint textPaint2 = new TextPaint(1);
                    textPaint2.setTypeface(typefaceH);
                    textPaint2.setTextSize(40.0f);
                    textPaint2.setColor(-4932922);
                    canvas.drawText(TextUtils.ellipsize(str2, textPaint2, rectF3.width(), truncateAt).toString(), rectF3.left, rectF3.bottom + 44.0f + staticLayoutBuild.getHeight() + 52.0f, textPaint2);
                    Paint paint5 = new Paint(129);
                    paint5.setTypeface(typefaceJ);
                    paint5.setTextSize(50.0f);
                    paint5.setColor(-854793);
                    float fMeasureText = 540.0f - ((paint5.measureText("Auvalys") + 107.520004f) / 2.0f);
                    t.x(canvas, fMeasureText, 1233.0f, 84.0f);
                    Paint.FontMetrics fontMetrics = paint5.getFontMetrics();
                    canvas.drawText("Auvalys", fMeasureText + 84.0f + 23.52f, 1275.0f - ((fontMetrics.ascent + fontMetrics.descent) / 2.0f), paint5);
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                    tg7Var = CreateBitmap;
                } catch (Throwable th2) {
                    tg7Var = new tg7(th2);
                }
                if (tg7Var instanceof tg7) {
                    return null;
                }
                return tg7Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zq0(ar0 ar0Var, String str, vf vfVar, ek1 ek1Var) {
        super(2, ek1Var);
        this.q0 = ar0Var;
        this.l0 = str;
        this.r0 = vfVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zq0(zq5 zq5Var, String str, pj8 pj8Var, pj8 pj8Var2, pj8 pj8Var3, pj8 pj8Var4, ek1 ek1Var) {
        super(2, ek1Var);
        this.n0 = zq5Var;
        this.l0 = str;
        this.o0 = pj8Var;
        this.p0 = pj8Var2;
        this.q0 = pj8Var3;
        this.r0 = pj8Var4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zq0(Context context, String str, String str2, String str3, ek1 ek1Var) {
        super(2, ek1Var);
        this.o0 = context;
        this.p0 = str;
        this.q0 = str2;
        this.r0 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zq0(List list, List list2, bx7 bx7Var, oc9[] oc9VarArr, v13 v13Var, yc7 yc7Var, bq bqVar, ek1 ek1Var) {
        super(2, ek1Var);
        this.m0 = list;
        this.n0 = list2;
        this.o0 = bx7Var;
        this.p0 = oc9VarArr;
        this.q0 = v13Var;
        this.l0 = yc7Var;
        this.r0 = bqVar;
    }
}
