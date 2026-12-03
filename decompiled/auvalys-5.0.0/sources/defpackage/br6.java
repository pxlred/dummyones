package defpackage;

import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.LruCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class br6 {
    public final LruCache a = new LruCache(14);
    public final LruCache b = new LruCache(2);
    public final LruCache c = new LruCache(2);
    public final LruCache d = new LruCache(6);

    public static Bitmap a(Bitmap bitmap, float f) {
        Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        x33 x33Var = x33.a;
        bitmapCopy.getClass();
        x33.a(Math.max(1, k75.m0(f / 1.73f)), bitmapCopy);
        Canvas canvas = new Canvas(bitmapCopy);
        Paint paint = new Paint();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return bitmapCopy;
    }

    public static void d(Canvas canvas, fp6 fp6Var, ne7 ne7Var, y01 y01Var) {
        int iIntValue;
        int i;
        int i2;
        fp6Var.getClass();
        dd6 dd6Var = fp6Var.h;
        ne7Var.getClass();
        ps3 ps3VarQ = r55.Q(fp6Var.b);
        ArrayList arrayList = new ArrayList(j81.r0(ps3VarQ, 10));
        Iterator it = ps3VarQ.iterator();
        while (true) {
            os3 os3Var = (os3) it;
            iIntValue = -9462584;
            if (!os3Var.Z) {
                break;
            }
            int iNextInt = os3Var.nextInt();
            List list = ne7Var.b.a;
            arrayList.add(Integer.valueOf(((Number) ((iNextInt < 0 || iNextInt >= list.size()) ? -9462584 : list.get(iNextInt))).intValue()));
        }
        boolean z = y01Var != null && fp6Var.f == j80.Y;
        Long l = dd6Var.i.X;
        if (l != null) {
            i = (int) l.longValue();
            i2 = (int) l.longValue();
        } else {
            if (y01Var != null) {
                x33 x33Var = x33.a;
                iIntValue = x33.l((Bitmap) y01Var.c);
            }
            Integer num = (Integer) i81.M0(0, arrayList);
            int iIntValue2 = num != null ? num.intValue() : iIntValue;
            x33 x33Var2 = x33.a;
            float[] fArrP = x33.p(iIntValue2);
            i = x33.i(fArrP[0], v62.A(fArrP[1], 0.18f, 0.62f), v62.A(fArrP[2], 0.5f, 0.6f));
            Integer num2 = (Integer) i81.M0(1, arrayList);
            if (num2 != null) {
                iIntValue = num2.intValue();
            } else {
                Integer num3 = (Integer) i81.M0(0, arrayList);
                if (num3 != null) {
                    iIntValue = num3.intValue();
                }
            }
            float[] fArrP2 = x33.p(iIntValue);
            i2 = x33.i(fArrP2[0], v62.A(fArrP2[1], 0.18f, 0.62f), v62.A(fArrP2[2], 0.5f, 0.6f));
        }
        int i3 = i;
        int i4 = i2;
        or6 or6Var = fp6Var.a;
        short s = or6Var.X;
        short s2 = or6Var.Y;
        float f = dd6Var.h * (z ? 0.22f : 0.3f);
        if (f <= 0.005f) {
            return;
        }
        float f2 = s;
        float f3 = s2;
        float fSqrt = (float) Math.sqrt((f2 * f3) / 2073600.0f);
        HashMap map = fd2.a;
        fd2.d(canvas, f2 * 0.1574074f, f3 * 0.1875f, fSqrt * 820.0f, i3, f);
        fd2.d(canvas, f2 * 0.8611111f, f3 * 0.78125f, fSqrt * 760.0f, i4, f);
    }

    public static final float g(float f, v13 v13Var, ar6 ar6Var, int i) {
        for (float f2 = 4.0f; f2 < f; f2 += 6.0f) {
            if (((Number) v13Var.l(Float.valueOf((i * f2) + ar6Var.a), Float.valueOf(ar6Var.b))).floatValue() > 0.5f) {
                return Math.max(0.0f, f2 - 32.0f);
            }
        }
        return f;
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List h(fp6 fp6Var, ne7 ne7Var, Matrix matrix) {
        RectF rectF;
        int i;
        float f;
        Iterator it;
        int i2;
        d2a d2aVar;
        int i3;
        boolean z;
        float f2;
        float fC;
        ArrayList arrayList;
        float f3;
        Object next;
        fp6Var.getClass();
        List list = fp6Var.c;
        c53 c53Var = fp6Var.e;
        or6 or6Var = fp6Var.a;
        ne7Var.getClass();
        y01 y01Var = ne7Var.c;
        float f4 = fp6Var.i.e;
        if (f4 <= 0.01f) {
            return ge2.X;
        }
        ArrayList arrayList2 = new ArrayList();
        double radians = Math.toRadians(c53Var.k + 180.0d);
        float fCos = (float) Math.cos(radians);
        float fSin = (float) Math.sin(radians);
        if (f4 >= 0.25f) {
            Iterator it2 = list.iterator();
            int i4 = 0;
            while (it2.hasNext()) {
                Object next2 = it2.next();
                int i5 = i4 + 1;
                if (i4 < 0) {
                    r55.l0();
                    throw null;
                }
                vu0 vu0Var = (vu0) next2;
                Camera camera = su0.a;
                Matrix matrixF = su0.f(vu0Var, c53Var, 440, 660, 0.0f);
                float f5 = vu0Var.b;
                List list2 = list;
                float f6 = vu0Var.a;
                float fI = su0.i(c53Var) * 0.45f;
                float f7 = 440.0f - fI;
                float f8 = 660.0f - fI;
                float f9 = fCos;
                Iterator it3 = it2;
                float[] fArr = {fI, fI, f7, fI, f7, f8, fI, f8};
                matrixF.mapPoints(fArr);
                ArrayList arrayList3 = new ArrayList(4);
                int i6 = 0;
                for (int i7 = 4; i6 < i7; i7 = 4) {
                    int i8 = i6 * 2;
                    arrayList3.add(new PointF(fArr[i8], fArr[i8 + 1]));
                    i6++;
                    f4 = f4;
                }
                float f10 = f4;
                Iterator it4 = arrayList3.iterator();
                if (it4.hasNext()) {
                    next = it4.next();
                    if (it4.hasNext()) {
                        PointF pointF = (PointF) next;
                        float fB = wl1.b(pointF.y, f5, fSin, (pointF.x - f6) * f9);
                        while (true) {
                            Object next3 = it4.next();
                            Iterator it5 = it4;
                            PointF pointF2 = (PointF) next3;
                            Object obj = next;
                            float fB2 = wl1.b(pointF2.y, f5, fSin, (pointF2.x - f6) * f9);
                            if (Float.compare(fB, fB2) < 0) {
                                fB = fB2;
                                next = next3;
                            } else {
                                next = obj;
                            }
                            if (!it5.hasNext()) {
                                break;
                            }
                            it4 = it5;
                        }
                    }
                } else {
                    next = null;
                }
                PointF pointF3 = (PointF) next;
                if (pointF3 != null) {
                    float f11 = pointF3.x;
                    float fB3 = wl1.b(f6, f11, 0.06f, f11);
                    float f12 = pointF3.y;
                    arrayList2.add(new zq6(fB3, wl1.b(f5, f12, 0.06f, f12), (vu0Var.g * 0.25f) + 0.75f, i4));
                }
                i4 = i5;
                list = list2;
                fCos = f9;
                it2 = it3;
                f4 = f10;
            }
        }
        List<vu0> list3 = list;
        float f13 = f4;
        int i9 = 2;
        float f14 = 0.5f;
        if (y01Var != null) {
            Bitmap bitmap = (Bitmap) y01Var.c;
            if (matrix != null) {
                Matrix matrix2 = new Matrix(matrix);
                matrix2.preScale(bitmap.getWidth() / y01Var.a, bitmap.getHeight() / y01Var.b);
                for (la3 la3Var : ne7Var.d) {
                    float f15 = la3Var.a;
                    float f16 = la3Var.b;
                    float[] fArr2 = new float[i9];
                    fArr2[0] = f15;
                    fArr2[1] = f16;
                    matrix2.mapPoints(fArr2);
                    if (fp6Var.f == j80.Y || j(ne7Var, matrix, fArr2[0], fArr2[1]) > 0.5f) {
                        arrayList2.add(new zq6(fArr2[0], fArr2[1], la3Var.c, -1));
                    }
                    i9 = 2;
                }
            }
        }
        RectF rectF2 = ne7Var.h;
        if (rectF2 != null && y01Var != null) {
            Bitmap bitmap2 = (Bitmap) y01Var.c;
            if (matrix == null) {
                rectF = null;
            } else {
                rectF = new RectF((rectF2.width() * 0.18f) + rectF2.left, rectF2.top, rectF2.right - (rectF2.width() * 0.18f), (rectF2.height() * 0.3f) + rectF2.top);
                Matrix matrix3 = new Matrix(matrix);
                matrix3.preScale(bitmap2.getWidth() / y01Var.a, bitmap2.getHeight() / y01Var.b);
                matrix3.mapRect(rectF);
            }
        }
        short s = or6Var.Y;
        float f17 = s - (s == 1920 ? 260 : 190);
        ArrayList arrayList4 = new ArrayList();
        int size = arrayList2.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList2.get(i10);
            i10++;
            zq6 zq6Var = (zq6) obj2;
            float f18 = or6Var.X;
            float f19 = zq6Var.a;
            float f20 = f14;
            float f21 = zq6Var.b;
            or6 or6Var2 = or6Var;
            if (0.0f > f19 || f19 > f18 || 0.0f > f21 || f21 > f17 || (rectF != null && rectF.contains(f19, f21))) {
                f3 = f17;
                arrayList = arrayList2;
                f14 = f20;
                or6Var = or6Var2;
                f17 = f3;
                arrayList2 = arrayList;
                break;
            }
            float f22 = zq6Var.a;
            for (vu0 vu0Var2 : list3) {
                if (i52.k(vu0Var2).contains(f22, f21)) {
                    Matrix matrix4 = new Matrix();
                    Camera camera2 = su0.a;
                    float f23 = f21;
                    f3 = f17;
                    arrayList = arrayList2;
                    if (su0.f(vu0Var2, c53Var, 440, 660, 0.0f).invert(matrix4)) {
                        float[] fArr3 = {f22, f23};
                        matrix4.mapPoints(fArr3);
                        float f24 = fArr3[0];
                        if (0.0f <= f24 && f24 <= 440.0f) {
                            float f25 = fArr3[1];
                            if (430.0f <= f25 && f25 <= 660.0f) {
                                f14 = f20;
                                or6Var = or6Var2;
                                f17 = f3;
                                arrayList2 = arrayList;
                                break;
                            }
                        }
                    }
                    f21 = f23;
                    f17 = f3;
                    arrayList2 = arrayList;
                }
            }
            arrayList4.add(obj2);
            f14 = f20;
            or6Var = or6Var2;
        }
        float f26 = f14;
        or6 or6Var3 = or6Var;
        List listK1 = i81.k1(arrayList4, new sg5((byte) 11));
        float f27 = 1.0f;
        int iM0 = k75.m0((13.0f * f13) + 1.0f);
        int iM02 = k75.m0(2.0f * f13) + 1;
        float f28 = 90.0f - (22.0f * f13);
        int iOrdinal = or6Var3.ordinal() + (fp6Var.b.hashCode() * 31);
        d2a d2aVar2 = new d2a(iOrdinal, iOrdinal >> 31);
        ArrayList arrayList5 = new ArrayList();
        Iterator it6 = listK1.iterator();
        while (it6.hasNext()) {
            zq6 zq6Var2 = (zq6) it6.next();
            if (arrayList5.size() >= iM0) {
                break;
            }
            float f29 = 60.0f;
            if (arrayList5.isEmpty()) {
                i = 0;
            } else {
                int size2 = arrayList5.size();
                i = 0;
                int i11 = 0;
                while (i11 < size2) {
                    Object obj3 = arrayList5.get(i11);
                    i11++;
                    if (((ar6) obj3).c > 60.0f && (i = i + 1) < 0) {
                        r55.k0();
                        throw null;
                    }
                }
            }
            boolean z2 = i < iM02;
            float f30 = z2 ? 300.0f : f28;
            if (arrayList5.isEmpty()) {
                d2aVar = d2aVar2;
                it = it6;
                i2 = iM0;
                f = f27;
                i3 = iM02;
                float f31 = zq6Var2.a;
                float f32 = zq6Var2.c;
                z = j(ne7Var, matrix, f31, zq6Var2.b) <= f26;
                if (z || f32 >= f26) {
                    if (z2) {
                        f2 = f13;
                        fC = 12.0f + (((d2aVar.c() * f26) + f26) * yf9.a(f2, 50.0f, 30.0f, f32));
                    } else {
                        fC = (120.0f * f13) + 70.0f;
                        f2 = f13;
                    }
                    if (z) {
                        fC = Math.min(fC, 34.0f);
                    }
                    float f33 = fC;
                    float f34 = zq6Var2.a;
                    float f35 = zq6Var2.b;
                    float f36 = zq6Var2.c;
                    float f37 = (f36 * 0.45f) + 0.55f;
                    arrayList5.add(new ar6(f34, f35, f33, f37 <= f ? f : f37, z, f36, zq6Var2.d));
                    f13 = f2;
                    iM0 = i2;
                    f27 = f;
                    it6 = it;
                    iM02 = i3;
                } else {
                    iM02 = i3;
                    iM0 = i2;
                    f27 = f;
                    it6 = it;
                }
            } else {
                int size3 = arrayList5.size();
                int i12 = 0;
                while (i12 < size3) {
                    Object obj4 = arrayList5.get(i12);
                    i12++;
                    f = f27;
                    float f38 = f29;
                    it = it6;
                    i2 = iM0;
                    d2aVar = d2aVar2;
                    i3 = iM02;
                    if (((float) Math.hypot(r15.a - zq6Var2.a, r15.b - zq6Var2.b)) < ((!z2 || ((ar6) obj4).c <= f38) ? f28 : f30)) {
                        break;
                    }
                    iM02 = i3;
                    iM0 = i2;
                    f27 = f;
                    it6 = it;
                    d2aVar2 = d2aVar;
                    f29 = f38;
                }
                d2aVar = d2aVar2;
                it = it6;
                i2 = iM0;
                f = f27;
                i3 = iM02;
                float f312 = zq6Var2.a;
                float f322 = zq6Var2.c;
                if (j(ne7Var, matrix, f312, zq6Var2.b) <= f26) {
                }
                if (z) {
                }
                if (z2) {
                }
                if (z) {
                }
                float f332 = fC;
                float f342 = zq6Var2.a;
                float f352 = zq6Var2.b;
                float f362 = zq6Var2.c;
                float f372 = (f362 * 0.45f) + 0.55f;
                arrayList5.add(new ar6(f342, f352, f332, f372 <= f ? f : f372, z, f362, zq6Var2.d));
                f13 = f2;
                iM0 = i2;
                f27 = f;
                it6 = it;
                iM02 = i3;
            }
            d2aVar2 = d2aVar;
        }
        return arrayList5;
    }

    public static float i(Matrix matrix) {
        matrix.mapPoints(new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f});
        float fHypot = (((float) Math.hypot(r0[2] - r0[0], r0[3] - r0[1])) + ((float) Math.hypot(r0[4] - r0[0], r0[5] - r0[1]))) / 2.0f;
        if (fHypot < 1.0E-4f) {
            return 1.0E-4f;
        }
        return fHypot;
    }

    public static float j(ne7 ne7Var, Matrix matrix, float f, float f2) {
        ne7Var.getClass();
        y01 y01Var = ne7Var.c;
        if (y01Var == null) {
            return 0.0f;
        }
        Bitmap bitmap = (Bitmap) y01Var.c;
        Bitmap bitmap2 = (Bitmap) y01Var.e;
        if (bitmap2 == null || matrix == null) {
            return 0.0f;
        }
        Matrix matrix2 = new Matrix();
        Matrix matrix3 = new Matrix(matrix);
        matrix3.preScale(bitmap.getWidth() / bitmap2.getWidth(), bitmap.getHeight() / bitmap2.getHeight());
        if (!matrix3.invert(matrix2)) {
            return 0.0f;
        }
        float[] fArr = {f, f2};
        matrix2.mapPoints(fArr);
        int i = (int) fArr[0];
        int i2 = (int) fArr[1];
        if (i < 0 || i >= bitmap2.getWidth() || i2 < 0 || i2 >= bitmap2.getHeight()) {
            return 0.0f;
        }
        return (bitmap2.getPixel(i, i2) >>> 24) / 255.0f;
    }

    public static Matrix k(fp6 fp6Var, int i, int i2, int i3, int i4) {
        fp6Var.getClass();
        or6 or6Var = fp6Var.a;
        dd6 dd6Var = fp6Var.h;
        int i5 = ((dd6Var.d % 360) + 360) % 360;
        int i6 = i5 % 180;
        int i7 = i6 == 0 ? i : i2;
        int i8 = i6 == 0 ? i2 : i;
        short s = or6Var.X;
        short s2 = or6Var.Y;
        float fMax = Math.max(s / i7, s2 / i8) * dd6Var.a;
        Matrix matrix = new Matrix();
        matrix.setTranslate((-i3) / 2.0f, (-i4) / 2.0f);
        matrix.postScale((i / i3) * (dd6Var.e ? -1.0f : 1.0f), i2 / i4);
        matrix.postRotate(i5);
        matrix.postScale(fMax, fMax);
        matrix.postTranslate((or6Var.X / 2.0f) + dd6Var.b, (s2 / 2.0f) + dd6Var.c);
        return matrix;
    }

    public static Matrix l(fp6 fp6Var, y01 y01Var, Bitmap bitmap) {
        fp6Var.getClass();
        y01Var.getClass();
        bitmap.getClass();
        return k(fp6Var, y01Var.a, y01Var.b, bitmap.getWidth(), bitmap.getHeight());
    }

    public final void b() {
        synchronized (this.a) {
            this.a.evictAll();
        }
        synchronized (this.b) {
            this.b.evictAll();
        }
        synchronized (this.c) {
            this.c.evictAll();
        }
        synchronized (this.d) {
            this.d.evictAll();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Canvas canvas, fp6 fp6Var, ne7 ne7Var, y01 y01Var, Matrix matrix, boolean z, boolean z2) {
        PointF pointF;
        Bitmap bitmap;
        fp6Var.getClass();
        ne7Var.getClass();
        or6 or6Var = fp6Var.a;
        short s = or6Var.X;
        short s2 = or6Var.Y;
        if (y01Var == null || fp6Var.f != j80.Y) {
            int iOrdinal = fp6Var.f.ordinal();
            if (iOrdinal == 0) {
                float f = 0.34f;
                if (fp6Var.f != j80.Y) {
                    List list = fp6Var.c;
                    if (list.isEmpty()) {
                        or6 or6Var2 = fp6Var.a;
                        pointF = new PointF(or6Var2.X / 2.0f, or6Var2.Y * 0.45f);
                    } else {
                        ArrayList arrayList = new ArrayList(j81.r0(list, 10));
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(Float.valueOf(((vu0) it.next()).a));
                        }
                        float fB0 = (float) i81.B0(arrayList);
                        ArrayList arrayList2 = new ArrayList(j81.r0(list, 10));
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(Float.valueOf(((vu0) it2.next()).b));
                        }
                        pointF = new PointF(fB0, (float) i81.B0(arrayList2));
                    }
                    gn1 gn1Var = ne7Var.b;
                    float f2 = pointF.x;
                    float f3 = pointF.y;
                    gn1Var.getClass();
                    Float f4 = gn1Var.b;
                    float fFloatValue = f4 != null ? f4.floatValue() : 215.0f;
                    float f5 = f4 != null ? 0.16f + (gn1Var.c * 0.1f) : 0.16f;
                    if (f4 == null || 12.0f > fFloatValue || fFloatValue > 52.0f) {
                        f = f5;
                    } else {
                        fFloatValue = 354.0f;
                    }
                    x33 x33Var = x33.a;
                    canvas.drawColor(x33.i(fFloatValue, f, 0.075f));
                    float f6 = s;
                    float f7 = s2;
                    Paint paint = new Paint(5);
                    RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, 1.0f, new int[]{x33.i(fFloatValue, f, 0.255f), x33.i(fFloatValue, f, 0.17f), x33.i(fFloatValue, f, 0.075f)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
                    Matrix matrix2 = new Matrix();
                    matrix2.setScale(0.78f * f6, 0.52f * f7);
                    matrix2.postTranslate(f2, f3);
                    radialGradient.setLocalMatrix(matrix2);
                    paint.setShader(radialGradient);
                    canvas.drawRect(0.0f, 0.0f, f6, f7, paint);
                } else {
                    gn1 gn1Var2 = ne7Var.b;
                    gn1Var2.getClass();
                    x33 x33Var2 = x33.a;
                    Integer num = (Integer) i81.L0(gn1Var2.a);
                    float[] fArrP = x33.p(num != null ? num.intValue() : -9462584);
                    canvas.drawColor(x33.i(fArrP[0], v62.A(fArrP[1], 0.34f, 0.62f), 0.2f));
                }
            } else if (iOrdinal == 1) {
                Bitmap bitmap2 = (Bitmap) i81.L0(ne7Var.a);
                if (bitmap2 != null) {
                    String str = ((tr6) i81.J0(fp6Var.b)).a;
                    synchronized (this.c) {
                        bitmap = (Bitmap) this.c.get(str);
                        if (bitmap == null) {
                            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap2, 48, 48, true);
                            bitmapCreateScaledBitmap.getClass();
                            Bitmap bitmapCopy = bitmapCreateScaledBitmap.copy(Bitmap.Config.ARGB_8888, true);
                            if (bitmapCreateScaledBitmap != bitmap2 && bitmapCreateScaledBitmap != bitmapCopy) {
                                bitmapCreateScaledBitmap.recycle();
                            }
                            x33 x33Var3 = x33.a;
                            bitmapCopy.getClass();
                            x33.a(4, bitmapCopy);
                            this.c.put(str, bitmapCopy);
                            bitmap = bitmapCopy;
                        }
                    }
                    RectF rectF = new RectF(0.0f, 0.0f, s, s2);
                    rectF.inset((-s) * 0.125f, (-s2) * 0.125f);
                    x33 x33Var4 = x33.a;
                    x33.f(canvas, bitmap, rectF, new Paint(6));
                    canvas.drawColor(x33.r(0.4f, -16777216));
                } else {
                    sg0.V(canvas, s, s2, ne7Var.b);
                }
            } else if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    k91.d();
                    return;
                }
                float f8 = 0.34f;
                if (fp6Var.f != j80.Y) {
                }
            } else {
                sg0.V(canvas, s, s2, ne7Var.b);
            }
        } else {
            e(canvas, fp6Var, y01Var, matrix, z);
        }
        if (z2) {
            d(canvas, fp6Var, ne7Var, y01Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(Canvas canvas, fp6 fp6Var, y01 y01Var, Matrix matrix, boolean z) {
        boolean z2;
        Bitmap bitmapB;
        Bitmap bitmap;
        fp6Var.getClass();
        y01Var.getClass();
        dd6 dd6Var = fp6Var.h;
        Matrix matrixL = matrix == null ? l(fp6Var, y01Var, (Bitmap) y01Var.c) : matrix;
        RectF rectF = new RectF(0.0f, 0.0f, ((Bitmap) y01Var.c).getWidth(), ((Bitmap) y01Var.c).getHeight());
        matrixL.mapRect(rectF);
        if (rectF.left > 1.0f || rectF.top > 1.0f) {
            z2 = false;
        } else {
            float f = rectF.right;
            or6 or6Var = fp6Var.a;
            if (f >= or6Var.X - 1.0f && rectF.bottom >= or6Var.Y - 1.0f) {
                z2 = true;
            }
        }
        float f2 = dd6Var.g * 36.0f;
        if (f2 >= 0.8f) {
            float fI = i(matrixL);
            String str = System.identityHashCode((Bitmap) y01Var.c) + "|" + k75.m0(4.0f * f2);
            if (z) {
                synchronized (this.b) {
                    bitmapB = (Bitmap) this.b.get(str);
                    if (bitmapB == null) {
                        x33 x33Var = x33.a;
                        bitmapB = x33.b((Bitmap) y01Var.c, f2 / fI, true);
                        this.b.put(str, bitmapB);
                    }
                }
            } else {
                x33 x33Var2 = x33.a;
                bitmapB = x33.b((Bitmap) y01Var.c, f2 / fI, true);
            }
        } else {
            bitmapB = (Bitmap) y01Var.c;
        }
        Paint paint = new Paint(7);
        if (z2) {
            canvas.drawBitmap(bitmapB, matrixL, paint);
            float f3 = dd6Var.f;
            if (f3 > 0.0f) {
                x33 x33Var3 = x33.a;
                canvas.drawColor(x33.r(f3, -16777216));
            }
        } else {
            String strO = fo0.o(System.identityHashCode((Bitmap) y01Var.c), "|frame");
            vy5 vy5Var = new vy5(y01Var, (byte) 10);
            if (z) {
                synchronized (this.b) {
                    bitmap = (Bitmap) this.b.get(strO);
                    if (bitmap == null) {
                        Object objA = vy5Var.a();
                        this.b.put(strO, (Bitmap) objA);
                        bitmap = (Bitmap) objA;
                    }
                }
            } else {
                bitmap = (Bitmap) vy5Var.a();
            }
            or6 or6Var2 = fp6Var.a;
            RectF rectF2 = new RectF(0.0f, 0.0f, or6Var2.X, or6Var2.Y);
            or6 or6Var3 = fp6Var.a;
            rectF2.inset((-or6Var3.X) * 0.15f, (-or6Var3.Y) * 0.15f);
            x33 x33Var4 = x33.a;
            x33.f(canvas, bitmap, rectF2, new Paint(6));
            canvas.drawColor(x33.r(0.42f, -16777216));
            RectF rectF3 = new RectF(rectF);
            rectF3.offset(0.0f, 18.0f);
            Paint paint2 = new Paint(1);
            paint2.setColor(x33.r(0.5f, -16777216));
            paint2.setMaskFilter(new BlurMaskFilter(40.0f, BlurMaskFilter.Blur.NORMAL));
            canvas.drawRoundRect(rectF3, 34.0f, 34.0f, paint2);
            canvas.save();
            Path path = new Path();
            path.addRoundRect(rectF, 34.0f, 34.0f, Path.Direction.CW);
            canvas.clipPath(path);
            canvas.drawBitmap(bitmapB, matrixL, paint);
            float f4 = dd6Var.f;
            if (f4 > 0.0f) {
                canvas.drawColor(x33.r(f4, -16777216));
            }
            canvas.restore();
            if (!z) {
                bitmap.recycle();
            }
        }
        if (z || bitmapB == ((Bitmap) y01Var.c)) {
            return;
        }
        bitmapB.recycle();
    }

    public final void f(Canvas canvas, fp6 fp6Var, ne7 ne7Var, Matrix matrix, ArrayList arrayList, v13 v13Var) {
        fp6Var.getClass();
        ne7Var.getClass();
        wy4 wy4Var = fp6Var.i;
        float f = wy4Var.d;
        v13 kl6Var = v13Var == null ? new kl6(this, ne7Var, matrix) : v13Var;
        if (f > 0.01f) {
            Object next = null;
            if (v13Var == null) {
                y01 y01Var = ne7Var.c;
                if ((y01Var != null ? (Bitmap) y01Var.e : null) == null) {
                    return;
                }
            }
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    float f2 = ((ar6) next).f;
                    do {
                        Object next2 = it.next();
                        float f3 = ((ar6) next2).f;
                        if (Float.compare(f2, f3) < 0) {
                            next = next2;
                            f2 = f3;
                        }
                    } while (it.hasNext());
                }
            }
            ar6 ar6Var = (ar6) next;
            if (ar6Var == null) {
                return;
            }
            float f4 = ar6Var.f;
            float f5 = ar6Var.a;
            if (f4 < 0.45f) {
                return;
            }
            float f6 = ((0.32f * f) + 0.1f) * fp6Var.a.X * f4;
            int i = -1;
            float fG = f5 - g(f6, kl6Var, ar6Var, -1);
            boolean z = true;
            float fG2 = g(f6, kl6Var, ar6Var, 1) + f5;
            int iOrdinal = wy4Var.a.ordinal();
            int i2 = (iOrdinal == 1 || iOrdinal == 4) ? -13926 : -6502145;
            HashMap map = fd2.a;
            float f7 = ar6Var.b;
            float fA = yf9.a(f, 0.45f, 0.55f, f4);
            float f8 = fG2 - fG;
            if (f8 < 4.0f) {
                return;
            }
            Paint paint = new Paint(1);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SCREEN));
            float fA2 = v62.A((f5 - fG) / f8, 0.0f, 1.0f);
            for (g76 g76Var : r55.Z(new g76(Float.valueOf(10.0f), Float.valueOf(0.18f)), new g76(Float.valueOf(3.5f), Float.valueOf(0.55f)), new g76(Float.valueOf(1.4f), Float.valueOf(0.9f)))) {
                float fFloatValue = ((Number) g76Var.X).floatValue();
                float fFloatValue2 = ((Number) g76Var.Y).floatValue();
                x33 x33Var = x33.a;
                float f9 = fFloatValue2 * fA;
                boolean z2 = z;
                float f10 = f9 * 0.6f;
                int[] iArr = {x33.r(0.0f, i2), x33.r(f10, i2), x33.r(f9, i), x33.r(f10, i2), x33.r(0.0f, i2)};
                float f11 = fA2 * 0.6f;
                if (f11 < 0.001f) {
                    f11 = 0.001f;
                }
                float fB = wl1.b(1.0f, fA2, 0.4f, fA2);
                if (fB > 0.999f) {
                    fB = 0.999f;
                }
                float[] fArr = new float[5];
                fArr[0] = 0.0f;
                fArr[z2 ? 1 : 0] = f11;
                fArr[2] = fA2;
                fArr[3] = fB;
                fArr[4] = 1.0f;
                paint.setShader(new LinearGradient(fG, f7, fG2, f7, iArr, fArr, Shader.TileMode.CLAMP));
                float f12 = fFloatValue / 2.0f;
                canvas.drawOval(new RectF(fG, f7 - f12, fG2, f7 + f12), paint);
                z = z2 ? 1 : 0;
                i = -1;
            }
        }
    }

    public final Bitmap m(fp6 fp6Var, ne7 ne7Var, float f, boolean z, boolean z2) {
        fp6Var.getClass();
        or6 or6Var = fp6Var.a;
        int iB = u06.b(or6Var.X, f, 1);
        int iB2 = u06.b(or6Var.Y, f, 1);
        fr6 fr6Var = new fr6(this, fp6Var, ne7Var, iB, iB2, z, z2, np7.X);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iB, iB2, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        try {
            List list = fp6Var.c;
            list.getClass();
            float[] fArr = new float[list.size() * 2];
            float[] fArr2 = new float[list.size()];
            int size = list.size();
            float[] fArr3 = new float[size];
            for (int i = 0; i < size; i++) {
                fArr3[i] = -1.0f;
            }
            fr6Var.a(bitmapCreateBitmap, new wm5(0, 0.0f, list, fArr, fArr2, fArr3, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f), null);
            return bitmapCreateBitmap;
        } finally {
            fr6Var.h();
        }
    }
}
