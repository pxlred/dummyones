package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.Log;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cv2 {
    public static final float[] H = {0.0f, 0.13f, 0.86f, 1.0f};
    public final Paint A;
    public final Paint B;
    public int C;
    public long D;
    public long E;
    public long F;
    public long G;
    public final ArrayList a;
    public final ps3 b;
    public final RectF c;
    public final int d;
    public final float e;
    public final float f;
    public final TextPaint g;
    public final ArrayList h;
    public final float[] i;
    public final float j;
    public final float k;
    public final float l;
    public final float m;
    public final ArrayList n;
    public final int o;
    public final HashMap p;
    public final HashMap q;
    public final Paint r;
    public final Paint s;
    public final RectF t;
    public final LinearGradient u;
    public final float v;
    public final float w;
    public final float x;
    public final Bitmap y;
    public final Canvas z;

    public cv2(ii iiVar, ArrayList arrayList, ps3 ps3Var, RectF rectF, y08 y08Var, int i, float f, float f2, float f3) {
        ArrayList arrayList2;
        Integer numValueOf;
        float fWidth;
        Layout.Alignment alignment;
        iiVar.getClass();
        ps3Var.getClass();
        y08Var.getClass();
        w08 w08Var = y08Var.e;
        this.a = arrayList;
        this.b = ps3Var;
        this.c = rectF;
        this.d = i;
        this.e = f;
        this.f = f3;
        TextPaint textPaint = new TextPaint(1);
        this.g = textPaint;
        this.o = k75.m0(rectF.left);
        this.p = new HashMap();
        this.q = new HashMap();
        this.r = new Paint();
        this.s = new Paint(3);
        this.t = new RectF();
        this.x = Math.max(1.0f, f * 2.5f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(Math.max(1, (int) Math.ceil(rectF.width() / r4)), Math.max(1, (int) Math.ceil(rectF.height() / r4)), Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        this.y = bitmapCreateBitmap;
        this.z = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        float[] fArr = H;
        paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, bitmapCreateBitmap.getHeight(), new int[]{0, -16777216, -16777216, 0}, fArr, tileMode));
        this.A = paint;
        this.B = new Paint(2);
        String str = y08Var.c;
        iiVar.b(textPaint, str, y08Var.d.Y);
        textPaint.setColor(i);
        int iMax = Math.max(1, k75.m0(rectF.width()));
        float f4 = (tt3.o0(str, "caveat") ? 1.15f : 1.0f) * f2;
        while (true) {
            this.g.setTextSize(this.e * f4);
            ArrayList arrayList3 = this.a;
            arrayList2 = new ArrayList(j81.r0(arrayList3, 10));
            int size = arrayList3.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList3.get(i2);
                i2++;
                String str2 = ((ur9) obj).a;
                int iOrdinal = w08Var.ordinal();
                if (iOrdinal == 0) {
                    alignment = Layout.Alignment.ALIGN_NORMAL;
                } else if (iOrdinal == 1) {
                    alignment = Layout.Alignment.ALIGN_CENTER;
                } else {
                    if (iOrdinal != 2) {
                        k91.d();
                        throw null;
                    }
                    alignment = Layout.Alignment.ALIGN_OPPOSITE;
                }
                StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(str2, 0, str2.length(), this.g, iMax).setAlignment(alignment).setLineSpacing(0.0f, 1.1f).setIncludePad(false).build();
                staticLayoutBuild.getClass();
                arrayList2.add(staticLayoutBuild);
            }
            ps3 ps3Var2 = this.b;
            ArrayList arrayList4 = new ArrayList();
            Iterator it = ps3Var2.iterator();
            while (true) {
                os3 os3Var = (os3) it;
                if (!os3Var.Z) {
                    break;
                }
                Object next = os3Var.next();
                int iIntValue = ((Number) next).intValue();
                if (iIntValue >= 0 && iIntValue < arrayList2.size()) {
                    arrayList4.add(next);
                }
            }
            Iterator it2 = arrayList4.iterator();
            if (it2.hasNext()) {
                numValueOf = Integer.valueOf(((StaticLayout) arrayList2.get(((Number) it2.next()).intValue())).getHeight());
                while (it2.hasNext()) {
                    Integer numValueOf2 = Integer.valueOf(((StaticLayout) arrayList2.get(((Number) it2.next()).intValue())).getHeight());
                    if (numValueOf.compareTo(numValueOf2) < 0) {
                        numValueOf = numValueOf2;
                    }
                }
            } else {
                numValueOf = null;
            }
            if ((numValueOf != null ? numValueOf.intValue() : 0) <= this.c.height() * 0.46f || f4 <= 40.0f) {
                break;
            } else {
                f4 -= 4.0f;
            }
        }
        this.h = arrayList2;
        float f5 = f4 * this.e;
        this.j = f5;
        this.k = 0.36f * f5;
        this.l = 0.18f * f5;
        float f6 = f5 * 0.58f;
        this.i = new float[this.a.size()];
        int size2 = this.a.size();
        float height = 0.0f;
        for (int i3 = 0; i3 < size2; i3++) {
            this.i[i3] = height;
            height += ((StaticLayout) this.h.get(i3)).getHeight() + f6;
        }
        int iOrdinal2 = w08Var.ordinal();
        if (iOrdinal2 == 0) {
            fWidth = 0.0f;
        } else if (iOrdinal2 == 1) {
            fWidth = this.c.width() / 2.0f;
        } else {
            if (iOrdinal2 != 2) {
                k91.d();
                throw null;
            }
            fWidth = this.c.width();
        }
        this.m = fWidth;
        ArrayList arrayList5 = this.a;
        ps3 ps3Var3 = this.b;
        ps3Var3.getClass();
        List listS1 = ps3Var3.isEmpty() ? ge2.X : i81.s1(arrayList5.subList(ps3Var3.X, ps3Var3.Y + 1));
        ArrayList arrayList6 = new ArrayList(listS1.size());
        float fMax = Float.NEGATIVE_INFINITY;
        arrayList6.add(new wu2(Float.NEGATIVE_INFINITY, 0));
        int size3 = listS1.size() - 1;
        for (int i4 = 0; i4 < size3; i4++) {
            ur9 ur9Var = (ur9) listS1.get(i4);
            long j = ur9Var.b;
            long j2 = ur9Var.c;
            if (j >= 0 && j2 >= 0) {
                fMax = Math.max(fMax, j2 - (ur9Var.d.isEmpty() ? 250L : 0L));
                arrayList6.add(new wu2(fMax, i4 + 1));
            }
        }
        this.n = arrayList6;
        RectF rectF2 = this.c;
        this.v = (rectF2.height() * 0.13f) + rectF2.top;
        RectF rectF3 = this.c;
        this.w = (rectF3.height() * 0.86f) + rectF3.top;
        int[] iArr = {y32.f0(0.0f, this.d), y32.f0(1.0f, this.d), y32.f0(1.0f, this.d), y32.f0(0.0f, this.d)};
        RectF rectF4 = this.c;
        this.u = new LinearGradient(0.0f, rectF4.top, 0.0f, rectF4.bottom, iArr, fArr, Shader.TileMode.CLAMP);
    }

    public static g76 f(StaticLayout staticLayout) {
        int lineCount = staticLayout.getLineCount();
        float fMin = Float.MAX_VALUE;
        float fMax = -3.4028235E38f;
        for (int i = 0; i < lineCount; i++) {
            fMin = Math.min(fMin, staticLayout.getLineLeft(i));
            fMax = Math.max(fMax, staticLayout.getLineRight(i));
        }
        return fMax < fMin ? new g76(Float.valueOf(0.0f), Float.valueOf(1.0f)) : new g76(Float.valueOf(fMin), Float.valueOf(fMax));
    }

    public final float a(float f, int i) {
        float fFloatValue;
        StaticLayout staticLayout = (StaticLayout) this.h.get(i);
        ArrayList arrayList = this.a;
        List list = ((ur9) arrayList.get(i)).d;
        String str = ((ur9) arrayList.get(i)).a;
        int lineCount = staticLayout.getLineCount();
        float f2 = 0.0f;
        int i2 = 0;
        float lineRight = 0.0f;
        for (int i3 = 0; i3 < lineCount; i3++) {
            lineRight += (staticLayout.getLineRight(i3) - staticLayout.getLineLeft(i3)) + this.k;
        }
        kb kbVar = new kb((Object) list, (Object) str, (Object) this, (Object) staticLayout, (byte) 10);
        list.getClass();
        if (!list.isEmpty()) {
            if (f <= ((tt9) i81.J0(list)).c) {
                return 0.0f;
            }
            if (f < ((tt9) i81.R0(list)).d) {
                int size = list.size();
                while (i2 < size) {
                    tt9 tt9Var = (tt9) list.get(i2);
                    long j = tt9Var.c;
                    float f3 = j;
                    float f4 = this.l;
                    if (f < f3) {
                        if (i2 == 0) {
                            fFloatValue = f2;
                        } else {
                            int i4 = i2 - 1;
                            fFloatValue = i4 == list.size() + (-1) ? lineRight : ((Number) kbVar.b(Integer.valueOf(i4))).floatValue();
                        }
                        float fB = i2 == 0 ? f2 : b(staticLayout, ((tt9) list.get(i2)).a) + f4;
                        long j2 = i2 == 0 ? j : ((tt9) list.get(i2 - 1)).d;
                        float f5 = f - j2;
                        long j3 = j - j2;
                        if (j3 < 1) {
                            j3 = 1;
                        }
                        return v62.A(wl1.b(fB, fFloatValue, v62.A(f5 / j3, f2, 1.0f), fFloatValue), f2, lineRight);
                    }
                    int i5 = i2;
                    long j4 = tt9Var.d;
                    if (f < j4) {
                        float f6 = f - f3;
                        long j5 = j4 - j;
                        if (j5 < 1) {
                            j5 = 1;
                        }
                        float fA = v62.A(f6 / j5, 0.0f, 1.0f);
                        float fB2 = i5 == 0 ? 0.0f : b(staticLayout, ((tt9) list.get(i5)).a) + f4;
                        return v62.A(wl1.b(i5 == list.size() + (-1) ? lineRight : ((Number) kbVar.b(Integer.valueOf(i5))).floatValue(), fB2, fA, fB2), 0.0f, lineRight);
                    }
                    i2 = i5 + 1;
                    f2 = 0.0f;
                }
            }
        }
        return lineRight;
    }

    public final float b(StaticLayout staticLayout, int i) {
        int length = staticLayout.getText().length();
        int iB = v62.B(i, 0, length);
        int lineCount = iB >= length ? staticLayout.getLineCount() - 1 : staticLayout.getLineForOffset(iB);
        float lineRight = 0.0f;
        for (int i2 = 0; i2 < lineCount; i2++) {
            lineRight += (staticLayout.getLineRight(i2) - staticLayout.getLineLeft(i2)) + this.k;
        }
        float lineRight2 = (iB >= length ? staticLayout.getLineRight(lineCount) : staticLayout.getPrimaryHorizontal(iB)) - staticLayout.getLineLeft(lineCount);
        return lineRight + (lineRight2 >= 0.0f ? lineRight2 : 0.0f);
    }

    public final void c(float f, int i, int i2) {
        float f2;
        float fA = v62.A(f, 0.0f, 1.0f);
        if (fA <= 0.002f) {
            return;
        }
        Integer numValueOf = Integer.valueOf((i * 8) + i2);
        HashMap map = this.q;
        Object av2Var = map.get(numValueOf);
        if (av2Var == null) {
            StaticLayout staticLayout = (StaticLayout) this.h.get(i);
            long jNanoTime = System.nanoTime();
            float f3 = (((i2 - 1) * 3.0f) + 4.0f) * this.e;
            float fMax = Math.max(1.0f, f3 / 2.45f);
            int i3 = f3 / fMax >= 2.0f ? 2 : 1;
            float fCeil = (float) Math.ceil((this.j * 0.25f) + (f3 * 3.0f));
            g76 g76VarF = f(staticLayout);
            float fFloatValue = ((Number) g76VarF.X).floatValue();
            float fFloatValue2 = ((Number) g76VarF.Y).floatValue();
            float fFloor = ((float) Math.floor(fFloatValue)) - fCeil;
            int iMax = Math.max(1, (int) Math.ceil(((fFloatValue2 - fFloor) + fCeil) / fMax));
            int iMax2 = Math.max(1, (int) Math.ceil(((2.0f * fCeil) + staticLayout.getHeight()) / fMax));
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMax, iMax2, Bitmap.Config.ALPHA_8);
            bitmapCreateBitmap.getClass();
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            float f4 = 1.0f / fMax;
            canvas.scale(f4, f4);
            canvas.translate(-fFloor, fCeil);
            TextPaint textPaint = this.g;
            textPaint.setShader(null);
            textPaint.setColor(-1);
            staticLayout.draw(canvas);
            int rowBytes = bitmapCreateBitmap.getRowBytes();
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(rowBytes * iMax2);
            bitmapCreateBitmap.copyPixelsToBuffer(byteBufferAllocate);
            byte[] bArrArray = byteBufferAllocate.array();
            int i4 = iMax * iMax2;
            int[] iArr = new int[i4];
            f2 = fA;
            int i5 = 0;
            while (i5 < iMax2) {
                int i6 = 0;
                while (i6 < iMax) {
                    iArr[(i5 * iMax) + i6] = bArrArray[(i5 * rowBytes) + i6] & 255;
                    i6++;
                    i5 = i5;
                }
                i5++;
            }
            int[] iArr2 = new int[i4];
            int i7 = 0;
            while (i7 < 3) {
                int i8 = (i3 * 2) + 1;
                int[] iArr3 = iArr2;
                int i9 = 0;
                while (i9 < iMax2) {
                    int i10 = i9 * iMax;
                    int i11 = i9;
                    int i12 = 0;
                    int i13 = 0;
                    while (true) {
                        if (i12 < iMax) {
                            i13 += iArr[i10 + i12];
                        }
                        if (i12 == i3) {
                            break;
                        } else {
                            i12++;
                        }
                    }
                    int i14 = 0;
                    while (i14 < iMax) {
                        iArr3[i10 + i14] = ((i8 / 2) + i13) / i8;
                        int i15 = i14;
                        int i16 = i14 + i3 + 1;
                        int i17 = i15 - i3;
                        if (i16 < iMax) {
                            i13 += iArr[i10 + i16];
                        }
                        if (i17 >= 0) {
                            i13 -= iArr[i10 + i17];
                        }
                        i14 = i15 + 1;
                    }
                    i9 = i11 + 1;
                }
                int i18 = 0;
                while (i18 < iMax) {
                    int i19 = i18;
                    int i20 = 0;
                    int i21 = 0;
                    while (true) {
                        if (i20 < iMax2) {
                            i21 += iArr3[(i20 * iMax) + i19];
                        }
                        if (i20 == i3) {
                            break;
                        } else {
                            i20++;
                        }
                    }
                    int i22 = 0;
                    while (i22 < iMax2) {
                        iArr[(i22 * iMax) + i19] = ((i8 / 2) + i21) / i8;
                        int i23 = i22;
                        int i24 = i22 + i3 + 1;
                        int i25 = i23 - i3;
                        if (i24 < iMax2) {
                            i21 += iArr3[(i24 * iMax) + i19];
                        }
                        if (i25 >= 0) {
                            i21 -= iArr3[(i25 * iMax) + i19];
                        }
                        i22 = i23 + 1;
                    }
                    i18 = i19 + 1;
                }
                i7++;
                iArr2 = iArr3;
            }
            int i26 = 0;
            while (i26 < iMax2) {
                int i27 = 0;
                while (i27 < iMax) {
                    bArrArray[(i26 * rowBytes) + i27] = (byte) v62.B(iArr[(i26 * iMax) + i27], 0, 255);
                    i27++;
                    i26 = i26;
                }
                i26++;
            }
            byteBufferAllocate.rewind();
            bitmapCreateBitmap.copyPixelsFromBuffer(byteBufferAllocate);
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(iMax, iMax2, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap2.getClass();
            Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
            Paint paint = new Paint();
            paint.setColor(this.d | (-16777216));
            canvas2.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, paint);
            bitmapCreateBitmap.recycle();
            this.D = (System.nanoTime() - jNanoTime) + this.D;
            av2Var = new av2(bitmapCreateBitmap2, fMax, fFloor, -fCeil);
            map.put(numValueOf, av2Var);
        } else {
            f2 = fA;
        }
        av2 av2Var2 = (av2) av2Var;
        float f5 = av2Var2.b;
        float f6 = av2Var2.d;
        Bitmap bitmap = av2Var2.a;
        int iArgb = Color.argb(k75.m0(255.0f * f2), 0, 0, 0);
        Paint paint2 = this.s;
        paint2.setColor(iArgb);
        float f7 = av2Var2.c;
        float width = (bitmap.getWidth() * f5) + f7;
        float height = (bitmap.getHeight() * f5) + f6;
        RectF rectF = this.t;
        rectF.set(f7, f6, width, height);
        this.z.drawBitmap(bitmap, (Rect) null, rectF, paint2);
    }

    public final void d(Canvas canvas, int i, float f, float f2, float f3, Float f4) {
        int i2;
        float f5;
        int i3;
        int i4;
        int i5;
        int i6;
        cv2 cv2Var = this;
        float fMax = Math.max(0.56f - (Math.max(f2, 1.0f) * 0.09f), 0.18f);
        float fMin = (1.0f - f3) * Math.min(Math.max(f2, 0.0f), 3.0f);
        float fA = (v62.A(f3, 0.0f, 1.0f) * 0.06f) + 0.94f;
        boolean z = f4 != null;
        float fA2 = v62.A(f3, 0.0f, 1.0f);
        float f6 = (1.0f - fA2) * fMax;
        float f7 = fA2 + f6;
        float f8 = z ? (fA2 * 0.4f) + f6 : f7;
        Float fValueOf = Float.valueOf(f7);
        Float fValueOf2 = Float.valueOf(f8);
        float fFloatValue = fValueOf.floatValue();
        float fFloatValue2 = fValueOf2.floatValue();
        float f9 = 1.0f - (fMin > 1.0f ? 1.0f : fMin);
        float f10 = cv2Var.m;
        if (f9 > 0.002f) {
            long jNanoTime = System.nanoTime();
            if (fA >= 1.0f) {
                cv2Var.e(canvas, i, 0, f, fFloatValue * f9, fFloatValue2 * f9, f4);
                i3 = 1;
                cv2Var = this;
                i2 = i;
                f5 = 0.002f;
            } else if (fA <= 0.9401f) {
                cv2Var = this;
                cv2Var.e(canvas, i, 1, f, fFloatValue * f9, fFloatValue2 * f9, null);
                i2 = i;
                f5 = 0.002f;
                i3 = 1;
            } else {
                cv2Var = this;
                i2 = i;
                float f11 = fFloatValue * f9;
                float f12 = fFloatValue2 * f9;
                bv2 bv2VarJ = cv2Var.j(i2, 0);
                StaticLayout staticLayout = (StaticLayout) cv2Var.h.get(i2);
                canvas.save();
                f5 = 0.002f;
                canvas.translate(cv2Var.o, f);
                canvas.scale(fA, fA, f10, 0.0f);
                int i7 = bv2VarJ.b;
                i3 = 1;
                float f13 = i7;
                int i8 = bv2VarJ.c;
                float f14 = i8;
                Bitmap bitmap = bv2VarJ.a;
                float width = bitmap.getWidth() + i7;
                float height = bitmap.getHeight() + i8;
                RectF rectF = cv2Var.t;
                rectF.set(f13, f14, width, height);
                int i9 = cv2Var.d;
                Paint paint = cv2Var.s;
                if (f4 == null) {
                    paint.setColor(Color.argb(k75.m0(v62.A(f11, 0.0f, 1.0f) * 255.0f), Color.red(i9), Color.green(i9), Color.blue(i9)));
                    canvas.drawBitmap(bitmap, (Rect) null, rectF, paint);
                } else {
                    int iArgb = Color.argb(k75.m0(v62.A(f11, 0.0f, 1.0f) * 255.0f), Color.red(i9), Color.green(i9), Color.blue(i9));
                    int iArgb2 = Color.argb(k75.m0(v62.A(f12, 0.0f, 1.0f) * 255.0f), Color.red(i9), Color.green(i9), Color.blue(i9));
                    int lineCount = staticLayout.getLineCount();
                    int i10 = 0;
                    float f15 = 0.0f;
                    while (i10 < lineCount) {
                        float lineLeft = staticLayout.getLineLeft(i10);
                        float lineRight = staticLayout.getLineRight(i10) - lineLeft;
                        int i11 = lineCount;
                        float f16 = cv2Var.k;
                        float f17 = lineRight + f16;
                        float lineTop = i10 == 0 ? rectF.top : staticLayout.getLineTop(i10);
                        float f18 = f15;
                        float lineBottom = i10 == staticLayout.getLineCount() + (-1) ? rectF.bottom : staticLayout.getLineBottom(i10);
                        canvas.save();
                        StaticLayout staticLayout2 = staticLayout;
                        int i12 = i10;
                        canvas.clipRect(rectF.left, lineTop, rectF.right, lineBottom);
                        float f19 = f18 + f17;
                        if (f4.floatValue() >= f19) {
                            paint.setColor(iArgb);
                        } else if (f4.floatValue() <= f18) {
                            paint.setColor(iArgb2);
                        } else {
                            float fFloatValue3 = (f4.floatValue() - f18) + lineLeft;
                            paint.setColor(-16777216);
                            i5 = iArgb2;
                            i6 = iArgb;
                            paint.setShader(new LinearGradient(fFloatValue3 - f16, 0.0f, fFloatValue3, 0.0f, i6, i5, Shader.TileMode.CLAMP));
                            canvas.drawBitmap(bitmap, (Rect) null, rectF, paint);
                            paint.setShader(null);
                            canvas.restore();
                            i10 = i12 + 1;
                            f15 = f19;
                            iArgb = i6;
                            iArgb2 = i5;
                            staticLayout = staticLayout2;
                            lineCount = i11;
                        }
                        i5 = iArgb2;
                        i6 = iArgb;
                        canvas.drawBitmap(bitmap, (Rect) null, rectF, paint);
                        paint.setShader(null);
                        canvas.restore();
                        i10 = i12 + 1;
                        f15 = f19;
                        iArgb = i6;
                        iArgb2 = i5;
                        staticLayout = staticLayout2;
                        lineCount = i11;
                    }
                }
                canvas.restore();
            }
            cv2Var.E = (System.nanoTime() - jNanoTime) + cv2Var.E;
        } else {
            i2 = i;
            f5 = 0.002f;
            i3 = 1;
        }
        if (fMin > f5) {
            long jNanoTime2 = System.nanoTime();
            Canvas canvas2 = cv2Var.z;
            canvas2.save();
            float f20 = 1.0f / cv2Var.x;
            canvas2.scale(f20, f20);
            canvas2.translate(0.0f, f - cv2Var.c.top);
            if (fA != 1.0f) {
                canvas2.scale(fA, fA, f10, 0.0f);
            }
            int iFloor = (int) Math.floor(fMin);
            float f21 = fMin - iFloor;
            int i13 = i3;
            if (iFloor >= i13) {
                cv2Var.c((1.0f - f21) * fFloatValue, i2, iFloor);
            }
            if (f21 > f5 && (i4 = iFloor + i13) <= 3) {
                cv2Var.c(fFloatValue * f21, i2, i4);
            }
            canvas2.restore();
            cv2Var.F = (System.nanoTime() - jNanoTime2) + cv2Var.F;
        }
    }

    public final void e(Canvas canvas, int i, int i2, float f, float f2, float f3, Float f4) {
        int i3;
        int i4;
        cv2 cv2Var = this;
        bv2 bv2VarJ = cv2Var.j(i, i2);
        Bitmap bitmap = bv2VarJ.a;
        int iM0 = k75.m0(f);
        int i5 = bv2VarJ.b;
        int i6 = cv2Var.o;
        float f5 = i5 + i6;
        float f6 = bv2VarJ.c + iM0;
        int i7 = cv2Var.d;
        float f7 = 0.0f;
        Paint paint = cv2Var.r;
        if (f4 == null) {
            float fA = v62.A(f2, 0.0f, 1.0f);
            if (fA <= 0.002f) {
                return;
            }
            boolean z = f6 < cv2Var.v || ((float) bitmap.getHeight()) + f6 > cv2Var.w;
            paint.setShader(z ? cv2Var.u : null);
            paint.setColor(z ? Color.argb(k75.m0(fA * 255.0f), 0, 0, 0) : Color.argb(k75.m0(fA * 255.0f), Color.red(i7), Color.green(i7), Color.blue(i7)));
            canvas.drawBitmap(bitmap, f5, f6, paint);
            paint.setShader(null);
            return;
        }
        StaticLayout staticLayout = (StaticLayout) cv2Var.h.get(i);
        int iArgb = Color.argb(k75.m0(v62.A(f2, 0.0f, 1.0f) * 255.0f), Color.red(i7), Color.green(i7), Color.blue(i7));
        int iArgb2 = Color.argb(k75.m0(v62.A(f3, 0.0f, 1.0f) * 255.0f), Color.red(i7), Color.green(i7), Color.blue(i7));
        int lineCount = staticLayout.getLineCount();
        int i8 = 0;
        while (i8 < lineCount) {
            float lineLeft = staticLayout.getLineLeft(i8);
            float lineRight = staticLayout.getLineRight(i8) - lineLeft;
            int i9 = iM0;
            float f8 = cv2Var.k;
            float f9 = lineRight + f8;
            float lineTop = i8 == 0 ? f6 : staticLayout.getLineTop(i8) + i9;
            float height = i8 == staticLayout.getLineCount() + (-1) ? bitmap.getHeight() + f6 : staticLayout.getLineBottom(i8) + i9;
            canvas.save();
            StaticLayout staticLayout2 = staticLayout;
            canvas.clipRect(f5, lineTop, bitmap.getWidth() + f5, height);
            float f10 = f7 + f9;
            if (f4.floatValue() >= f10) {
                paint.setColor(iArgb);
            } else if (f4.floatValue() <= f7) {
                paint.setColor(iArgb2);
            } else {
                float fFloatValue = (f4.floatValue() - f7) + i6 + lineLeft;
                paint.setColor(-16777216);
                i3 = iArgb;
                i4 = iArgb2;
                paint.setShader(new LinearGradient(fFloatValue - f8, 0.0f, fFloatValue, 0.0f, i3, i4, Shader.TileMode.CLAMP));
                canvas.drawBitmap(bitmap, f5, f6, paint);
                paint.setShader(null);
                canvas.restore();
                i8++;
                cv2Var = this;
                iM0 = i9;
                f7 = f10;
                iArgb = i3;
                iArgb2 = i4;
                staticLayout = staticLayout2;
            }
            i3 = iArgb;
            i4 = iArgb2;
            canvas.drawBitmap(bitmap, f5, f6, paint);
            paint.setShader(null);
            canvas.restore();
            i8++;
            cv2Var = this;
            iM0 = i9;
            f7 = f10;
            iArgb = i3;
            iArgb2 = i4;
            staticLayout = staticLayout2;
        }
    }

    public final boolean g(int i) {
        ArrayList arrayList = this.h;
        return ((StaticLayout) arrayList.get(i)).getLineCount() == 0 || ((StaticLayout) arrayList.get(i)).getParagraphDirection(0) == 1;
    }

    public final Float h(float f, int i) {
        RectF rectF = this.c;
        float fHeight = (((rectF.height() * this.f) + rectF.top) + this.i[i]) - f;
        if (fHeight > rectF.bottom || ((StaticLayout) this.h.get(i)).getHeight() + fHeight < rectF.top) {
            return null;
        }
        return Float.valueOf(fHeight);
    }

    public final void i() {
        int i = this.C;
        HashMap map = this.q;
        HashMap map2 = this.p;
        if (i > 1) {
            long j = this.E / 1000000;
            long j2 = this.F / 1000000;
            long j3 = this.G / 1000000;
            int size = map.size() + map2.size();
            long j4 = this.D / 1000000;
            StringBuilder sb = new StringBuilder("focus: ");
            sb.append(i);
            sb.append(" frames; sharp ");
            sb.append(j);
            u06.B(sb, " ms, blurred ", j2, " ms, layer ");
            sb.append(j3);
            sb.append(" ms; ");
            sb.append(size);
            Log.i("AuvalysVideo", u06.r(sb, " masks made in ", j4, " ms"));
        }
        for (Object obj : map2.values()) {
            obj.getClass();
            ((bv2) obj).a.recycle();
        }
        for (Object obj2 : map.values()) {
            obj2.getClass();
            ((av2) obj2).a.recycle();
        }
        map2.clear();
        map.clear();
    }

    public final bv2 j(int i, int i2) {
        Integer numValueOf = Integer.valueOf((i * 2) + i2);
        HashMap map = this.p;
        Object bv2Var = map.get(numValueOf);
        if (bv2Var == null) {
            long jNanoTime = System.nanoTime();
            StaticLayout staticLayout = (StaticLayout) this.h.get(i);
            float f = i2 == 0 ? 1.0f : 0.94f;
            g76 g76VarF = f(staticLayout);
            float fFloatValue = ((Number) g76VarF.X).floatValue();
            float fFloatValue2 = ((Number) g76VarF.Y).floatValue();
            int iCeil = (int) Math.ceil(this.j * 0.25f);
            float f2 = this.m;
            int iFloor = ((int) Math.floor(wl1.b(fFloatValue, f2, f, f2))) - iCeil;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(Math.max(1, (((int) Math.ceil(wl1.b(fFloatValue2, f2, f, f2))) + iCeil) - iFloor), Math.max(1, (iCeil * 2) + ((int) Math.ceil(staticLayout.getHeight() * f))), Bitmap.Config.ALPHA_8);
            bitmapCreateBitmap.getClass();
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            canvas.translate(-iFloor, iCeil);
            if (f != 1.0f) {
                canvas.scale(f, f, f2, 0.0f);
            }
            TextPaint textPaint = this.g;
            textPaint.setShader(null);
            textPaint.setColor(-1);
            staticLayout.draw(canvas);
            this.D = (System.nanoTime() - jNanoTime) + this.D;
            bv2Var = new bv2(bitmapCreateBitmap, iFloor, -iCeil);
            map.put(numValueOf, bv2Var);
        }
        return (bv2) bv2Var;
    }
}
