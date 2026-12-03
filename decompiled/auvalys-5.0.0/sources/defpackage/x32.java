package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Camera;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import android.media.ImageReader;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Display;
import android.view.RoundedCorner;
import android.view.View;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class x32 {
    public static hl3 a;
    public static volatile boolean b;
    public static volatile boolean c;
    public static volatile boolean d;
    public static hl3 e;

    public static final boolean A(float f, float f2, float f3, float f4, long j) {
        float f5 = f - f3;
        float f6 = f2 - f4;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        return ((f6 * f6) / (fIntBitsToFloat2 * fIntBitsToFloat2)) + ((f5 * f5) / (fIntBitsToFloat * fIntBitsToFloat)) <= 1.0f;
    }

    public static final float B(float f, float f2, float f3) {
        return (f3 * f2) + ((1.0f - f3) * f);
    }

    public static final int C(float f, int i, int i2) {
        return i + ((int) Math.round((i2 - i) * f));
    }

    public static final float D(hv3 hv3Var, al5 al5Var, al5 al5Var2) {
        float fFloatValue = ((Number) hv3Var.l(al5Var, al5Var2)).floatValue();
        String str = (String) i81.L0(al5Var.f);
        return (str == null || !str.equals(i81.L0(al5Var2.f))) ? fFloatValue : fFloatValue - 0.2f;
    }

    public static final float E(int i, HashMap map, ArrayList arrayList, hv3 hv3Var, int i2, int i3) {
        if (i2 < 0 || i3 >= i) {
            return 0.0f;
        }
        return D(hv3Var, (al5) q65.h0(arrayList.get(i2), map), (al5) q65.h0(arrayList.get(i3), map));
    }

    public static ArrayList F(Collection collection) {
        collection.getClass();
        return collection instanceof Collection ? new ArrayList(collection) : G(collection.iterator());
    }

    public static ArrayList G(Iterator it) {
        ArrayList arrayList = new ArrayList();
        it.getClass();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public static fu2 H(int i, int i2, boolean z) {
        ae0 ae0Var;
        float fMin = Math.min(i, i2) / 1080.0f;
        float f = i / fMin;
        float f2 = i2 / fMin;
        float f3 = z ? 106.0f : 84.0f;
        if (z) {
            float f4 = 50.0f * fMin;
            ae0Var = new ae0(f4, f4, (f - 50.0f) * fMin, (f2 - 50.0f) * fMin);
        } else {
            ae0Var = null;
        }
        float f5 = f2 - f3;
        float f6 = f5 - 46.0f;
        if (f > 1.25f * f2) {
            float f7 = 0.38f * f;
            float f8 = (f6 - 40.0f) - f3;
            float fMin2 = Math.min((f7 - f3) - 40.0f, f8 - 130.0f);
            float f9 = fMin2 >= 120.0f ? fMin2 : 120.0f;
            float f10 = (((f8 - f9) - 130.0f) / 2.0f) + f3;
            float f11 = f3 * fMin;
            float f12 = f10 + f9;
            return new fu2(fMin, ae0Var, new ae0(f11, f10 * fMin, (f3 + f9) * fMin, f12 * fMin), f11, (f7 - 20.0f) * fMin, (66.0f + f12) * fMin, (f12 + 112.0f) * fMin, 44.0f * fMin, 34.0f * fMin, f11, f6 * fMin, fMin * 46.0f, 36.0f * fMin, new ae0((f7 + 40.0f) * fMin, f11, (f - f3) * fMin, f5 * fMin), 88.0f, 0.36f, true);
        }
        float f13 = f3;
        float f14 = f13 * fMin;
        float f15 = f13 + 120.0f;
        float f16 = f15 * fMin;
        float f17 = f2 / f;
        float f18 = (f - f13) * fMin;
        float f19 = f13 + 60.0f;
        return new fu2(fMin, ae0Var, new ae0(f14, f14, f16, f16), (30.0f + f15) * fMin, f18, (f19 - 6.0f) * fMin, (f19 + 40.0f) * fMin, 44.0f * fMin, 34.0f * fMin, f14, f6 * fMin, fMin * 46.0f, 36.0f * fMin, new ae0(f14, (f15 + 44.0f) * fMin, f18, (f6 - 44.0f) * fMin), f17 >= 1.7f ? 96.0f : f17 >= 1.2f ? 88.0f : 80.0f, 0.3f, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:179:0x04ec  */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List I(List list, h13 h13Var, al5 al5Var, v13 v13Var, y57 y57Var, h13 h13Var2) {
        byte b2;
        List listS1;
        List list2;
        int i;
        float f;
        float fD;
        boolean z;
        Iterator it;
        boolean z2;
        Iterator it2;
        int i2;
        float fD2;
        int i3;
        float fD3;
        AbstractCollection linkedHashSet;
        ArrayList arrayList;
        y57 y57Var2 = y57Var;
        h13 h13Var3 = h13Var2;
        int i4 = 1;
        if (list.size() <= 1) {
            return i81.s1(list);
        }
        byte b3 = 2;
        HashMap map = new HashMap(list.size() * 2);
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            int iIntValue = ((Number) it3.next()).intValue();
            map.put(Integer.valueOf(iIntValue), h13Var.b(Integer.valueOf(iIntValue)));
        }
        ArrayList arrayList2 = new ArrayList(list);
        HashMap map2 = new HashMap();
        if (list.size() > 500) {
            Iterator it4 = list.iterator();
            while (it4.hasNext()) {
                int iIntValue2 = ((Number) it4.next()).intValue();
                String str = (String) i81.L0(((al5) q65.h0(Integer.valueOf(iIntValue2), map)).f);
                if (str != null) {
                    Object arrayList3 = map2.get(str);
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                        map2.put(str, arrayList3);
                    }
                    ((Collection) arrayList3).add(Integer.valueOf(iIntValue2));
                }
            }
        }
        hv3 hv3Var = new hv3(v13Var, b3);
        ArrayList arrayList4 = new ArrayList(list.size());
        al5 al5Var2 = al5Var == null ? (al5) q65.h0(arrayList2.get(y57Var2.e(arrayList2.size())), map) : al5Var;
        et etVar = new et();
        String str2 = (String) i81.L0(al5Var2.f);
        if (str2 != null) {
            etVar.addFirst(str2);
        }
        HashMap map3 = new HashMap();
        Iterator it5 = list.iterator();
        while (true) {
            b2 = b3;
            byte b4 = 9;
            if (!it5.hasNext()) {
                break;
            }
            String str3 = (String) i81.L0(((al5) q65.h0(Integer.valueOf(((Number) it5.next()).intValue()), map)).f);
            if (str3 != null) {
                int i5 = i4;
                Integer numValueOf = Integer.valueOf(i5);
                vk5 vk5Var = vk5.l0;
                b3 = b2;
                i4 = i5;
            } else {
                b3 = b2;
            }
        }
        int i6 = i4;
        HashMap map4 = new HashMap(list.size() * 2);
        Iterator it6 = arrayList2.iterator();
        int i7 = 0;
        while (it6.hasNext()) {
            map4.put((Integer) it6.next(), Integer.valueOf(i7));
            i7++;
        }
        while (!arrayList2.isEmpty()) {
            if (arrayList2.size() <= 500) {
                linkedHashSet = arrayList2;
            } else {
                linkedHashSet = new LinkedHashSet(800);
                for (int i8 = 0; i8 < 400; i8++) {
                    linkedHashSet.add(arrayList2.get(y57Var2.e(arrayList2.size())));
                }
                String str4 = (String) i81.L0(al5Var2.f);
                if (str4 != null && (arrayList = (ArrayList) map2.get(str4)) != null) {
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj = arrayList.get(i9);
                        i9++;
                        int iIntValue3 = ((Number) obj).intValue();
                        if (map4.containsKey(Integer.valueOf(iIntValue3))) {
                            linkedHashSet.add(Integer.valueOf(iIntValue3));
                        }
                    }
                }
            }
            List listS12 = i81.s1(linkedHashSet);
            int size2 = listS12.size();
            double[] dArr = new double[size2];
            Iterator it7 = listS12.iterator();
            double d2 = Double.NEGATIVE_INFINITY;
            int i10 = 0;
            while (true) {
                if (!it7.hasNext()) {
                    break;
                }
                int i11 = i10 + 1;
                int iIntValue4 = ((Number) it7.next()).intValue();
                HashMap map5 = map2;
                al5 al5Var3 = (al5) q65.h0(Integer.valueOf(iIntValue4), map);
                hv3 hv3Var2 = hv3Var;
                double[] dArr2 = dArr;
                al5 al5Var4 = al5Var2;
                double dFloatValue = ((Number) hv3Var.l(al5Var2, al5Var3)).floatValue();
                String str5 = (String) i81.L0(al5Var3.f);
                if (str5 != null) {
                    int iIndexOf = etVar.indexOf(str5);
                    if (iIndexOf == 0) {
                        dFloatValue -= 0.2d;
                    }
                    double d3 = dFloatValue;
                    int i12 = i6;
                    if (iIndexOf == i12) {
                        d3 -= 0.1d;
                    }
                    if (iIndexOf == b2) {
                        d3 -= 0.05d;
                    }
                    if (iIndexOf == 0 && tt3.o0(i81.M0(i12, etVar), str5)) {
                        d3 -= 0.19d;
                    }
                    Integer num = (Integer) map3.get(str5);
                    int iIntValue5 = (num != null ? num.intValue() : 1) - 1;
                    if (iIntValue5 > 4) {
                        iIntValue5 = 4;
                    }
                    dFloatValue = (iIntValue5 * 0.015d) + d3;
                }
                float fFloatValue = ((Number) h13Var3.b(Integer.valueOf(iIntValue4))).floatValue();
                if (fFloatValue > 0.0f) {
                    double d4 = fFloatValue * 0.35d;
                    double d5 = dFloatValue;
                    double size3 = 1.0d - (arrayList4.size() / Math.max(6.0d, list.size() * 0.5d));
                    dFloatValue = d5 - (d4 * (size3 >= 0.0d ? size3 : 0.0d));
                }
                dArr2[i10] = dFloatValue;
                if (dFloatValue > d2) {
                    d2 = dFloatValue;
                }
                i10 = i11;
                map2 = map5;
                al5Var2 = al5Var4;
                hv3Var = hv3Var2;
                dArr = dArr2;
                b2 = 2;
                i6 = 1;
            }
            HashMap map6 = map2;
            hv3 hv3Var3 = hv3Var;
            double[] dArr3 = dArr;
            double d6 = 0.0d;
            for (int i13 = 0; i13 < size2; i13++) {
                double dExp = Math.exp((dArr3[i13] - d2) * 13.0d);
                dArr3[i13] = dExp;
                d6 += dExp;
            }
            double dB = y57Var2.b() * d6;
            int iIntValue6 = ((Number) i81.R0(listS12)).intValue();
            int i14 = 0;
            while (true) {
                if (i14 >= size2) {
                    break;
                }
                dB -= dArr3[i14];
                if (dB <= 0.0d) {
                    iIntValue6 = ((Number) listS12.get(i14)).intValue();
                    break;
                }
                i14++;
            }
            Object objRemove = map4.remove(Integer.valueOf(iIntValue6));
            objRemove.getClass();
            int iIntValue7 = ((Number) objRemove).intValue();
            Integer num2 = (Integer) arrayList2.remove(arrayList2.size() - 1);
            if (num2 == null || num2.intValue() != iIntValue6) {
                arrayList2.set(iIntValue7, num2);
                map4.put(num2, Integer.valueOf(iIntValue7));
            }
            arrayList4.add(Integer.valueOf(iIntValue6));
            al5Var2 = (al5) q65.h0(Integer.valueOf(iIntValue6), map);
            String str6 = (String) i81.L0(al5Var2.f);
            if (str6 != null) {
                etVar.addFirst(str6);
                while (etVar.Z > 3) {
                    etVar.removeLast();
                }
                wk5 wk5Var = wk5.l0;
            }
            map2 = map6;
            hv3Var = hv3Var3;
            b2 = 2;
            i6 = 1;
        }
        hv3 hv3Var4 = hv3Var;
        int size4 = arrayList4.size();
        if (size4 >= 4) {
            int i15 = 0;
            while (i15 < 8) {
                ps3 ps3VarN0 = v62.n0(0, size4 - 1);
                ArrayList arrayList5 = new ArrayList();
                Iterator it8 = ps3VarN0.iterator();
                while (true) {
                    os3 os3Var = (os3) it8;
                    if (!os3Var.Z) {
                        break;
                    }
                    Object next = os3Var.next();
                    int iIntValue8 = ((Number) next).intValue();
                    ArrayList arrayList6 = arrayList4;
                    hv3 hv3Var5 = hv3Var4;
                    if (E(size4, map, arrayList6, hv3Var5, iIntValue8, iIntValue8 + 1) < 0.45f) {
                        arrayList5.add(next);
                    }
                    arrayList4 = arrayList6;
                    hv3Var4 = hv3Var5;
                }
                ArrayList arrayList7 = arrayList4;
                hv3 hv3Var6 = hv3Var4;
                int size5 = arrayList5.size();
                ArrayList arrayListM1 = arrayList5;
                if (size5 > 40) {
                    List listV1 = i81.v1(arrayList5);
                    i81.g1(listV1, y57Var2);
                    arrayListM1 = i81.m1(listV1, 40);
                }
                if (arrayListM1.isEmpty()) {
                    return arrayList7;
                }
                if (size4 <= 300) {
                    listS1 = i81.s1(new ps3(1, size4, 1));
                } else {
                    int i16 = 1;
                    ArrayList arrayList8 = new ArrayList(300);
                    int i17 = 0;
                    while (i17 < 300) {
                        arrayList8.add(Integer.valueOf(y57Var2.e(size4) + i16));
                        i17++;
                        i16 = 1;
                    }
                    listS1 = arrayList8;
                }
                HashSet hashSet = new HashSet();
                Iterator it9 = arrayListM1.iterator();
                float f2 = 0.15f;
                hg9 hg9Var = null;
                while (it9.hasNext()) {
                    int iIntValue9 = ((Number) it9.next()).intValue();
                    int i18 = 1;
                    while (i18 < 9) {
                        int i19 = 1;
                        int[] iArr = {iIntValue9 + 1, (iIntValue9 - i18) + 1};
                        float f3 = f2;
                        hg9 hg9Var2 = hg9Var;
                        int i20 = 0;
                        int i21 = 2;
                        while (i20 < i21) {
                            int i22 = i21;
                            int i23 = iArr[i20];
                            int i24 = i23 + i18;
                            int i25 = i24 - 1;
                            int i26 = i15;
                            if (i23 < i19 || i25 >= size4) {
                                list2 = listS1;
                            } else {
                                list2 = listS1;
                                if (hashSet.add(Long.valueOf((i23 * 100000) + i25))) {
                                    int i27 = i20;
                                    int i28 = i23 - 1;
                                    float fE = E(size4, map, arrayList7, hv3Var6, i28, i23);
                                    i = i27;
                                    int i29 = i23;
                                    int i30 = i24;
                                    float fE2 = fE + E(size4, map, arrayList7, hv3Var6, i25, i30);
                                    if (i30 < size4) {
                                        f = fE2;
                                        fD = D(hv3Var6, (al5) q65.h0(arrayList7.get(i28), map), (al5) q65.h0(arrayList7.get(i30), map));
                                    } else {
                                        f = fE2;
                                        fD = 0.0f;
                                    }
                                    float f4 = f - fD;
                                    Iterable ps3Var = new ps3(i29, i25, 1);
                                    if ((ps3Var instanceof Collection) && ((Collection) ps3Var).isEmpty()) {
                                        z = false;
                                        it = list2.iterator();
                                        while (it.hasNext()) {
                                        }
                                    } else {
                                        Iterator it10 = ps3Var.iterator();
                                        while (true) {
                                            os3 os3Var2 = (os3) it10;
                                            Iterator it11 = it10;
                                            if (!os3Var2.Z) {
                                                break;
                                            }
                                            if (((Number) h13Var3.b(arrayList7.get(os3Var2.nextInt()))).floatValue() > 0.3f) {
                                                z = true;
                                                break;
                                            }
                                            it10 = it11;
                                        }
                                        it = list2.iterator();
                                        while (it.hasNext()) {
                                            int iIntValue10 = ((Number) it.next()).intValue();
                                            if (i29 > iIntValue10 || iIntValue10 > i30) {
                                                if (!z || iIntValue10 >= i29) {
                                                    z2 = z;
                                                } else {
                                                    z2 = z;
                                                    if (iIntValue10 < size4 / 2) {
                                                        i3 = i29;
                                                    }
                                                }
                                                int i31 = iIntValue10 - 1;
                                                it2 = it;
                                                if (iIntValue10 < size4) {
                                                    i2 = i30;
                                                    fD2 = D(hv3Var6, (al5) q65.h0(arrayList7.get(i31), map), (al5) q65.h0(arrayList7.get(iIntValue10), map));
                                                } else {
                                                    i2 = i30;
                                                    fD2 = 0.0f;
                                                }
                                                float fD4 = D(hv3Var6, (al5) q65.h0(arrayList7.get(i31), map), (al5) q65.h0(arrayList7.get(i29), map));
                                                if (iIntValue10 < size4) {
                                                    i3 = i29;
                                                    fD3 = D(hv3Var6, (al5) q65.h0(arrayList7.get(i25), map), (al5) q65.h0(arrayList7.get(iIntValue10), map));
                                                } else {
                                                    i3 = i29;
                                                    fD3 = 0.0f;
                                                }
                                                float f5 = ((fD4 + fD3) - fD2) - f4;
                                                if (f5 > f3) {
                                                    f3 = f5;
                                                    hg9Var2 = new hg9(Integer.valueOf(i3), Integer.valueOf(i25), Integer.valueOf(iIntValue10));
                                                }
                                                z = z2;
                                                it = it2;
                                                i30 = i2;
                                                i29 = i3;
                                            } else {
                                                i3 = i29;
                                                z2 = z;
                                            }
                                            it2 = it;
                                            i2 = i30;
                                            z = z2;
                                            it = it2;
                                            i30 = i2;
                                            i29 = i3;
                                        }
                                    }
                                }
                                i20 = i + 1;
                                listS1 = list2;
                                h13Var3 = h13Var2;
                                i21 = i22;
                                i15 = i26;
                                i19 = 1;
                            }
                            i = i20;
                            i20 = i + 1;
                            listS1 = list2;
                            h13Var3 = h13Var2;
                            i21 = i22;
                            i15 = i26;
                            i19 = 1;
                        }
                        i18++;
                        h13Var3 = h13Var2;
                        f2 = f3;
                        hg9Var = hg9Var2;
                    }
                    h13Var3 = h13Var2;
                }
                int i32 = i15;
                if (hg9Var == null) {
                    return arrayList7;
                }
                int iIntValue11 = ((Number) hg9Var.X).intValue();
                int iIntValue12 = ((Number) hg9Var.Y).intValue();
                int iIntValue13 = ((Number) hg9Var.Z).intValue();
                List listS13 = i81.s1(arrayList7.subList(iIntValue11, iIntValue12 + 1));
                int size6 = listS13.size();
                for (int i33 = 0; i33 < size6; i33++) {
                    arrayList7.remove(iIntValue11);
                }
                if (iIntValue13 > iIntValue12) {
                    iIntValue13 -= listS13.size();
                }
                arrayList7.addAll(iIntValue13, listS13);
                i15 = i32 + 1;
                y57Var2 = y57Var;
                h13Var3 = h13Var2;
                arrayList4 = arrayList7;
                hv3Var4 = hv3Var6;
            }
        }
        return arrayList4;
    }

    public static void J(ar8 ar8Var, int i, ui1 ui1Var) {
        long jK = ar8Var.k(i);
        List listL = ar8Var.l(jK);
        if (listL.isEmpty()) {
            return;
        }
        if (i == ar8Var.q() - 1) {
            w57.m();
            return;
        }
        long jK2 = ar8Var.k(i + 1) - ar8Var.k(i);
        if (jK2 > 0) {
            ui1Var.accept(new nq1(jK, jK2, listL));
        }
    }

    public static final String K(Context context, Throwable th) {
        int i;
        context.getClass();
        boolean z = th instanceof v4a;
        int i2 = R.string.yt_error_offline;
        if (!z || ((v4a) th).X != 0) {
            if (z && ((i = ((v4a) th).X) == 401 || i == 403)) {
                i2 = R.string.yt_error_signin;
            } else if (z && ((v4a) th).X == 404) {
                i2 = R.string.yt_error_not_found;
            } else if (z && ((v4a) th).X == 429) {
                i2 = R.string.yt_error_busy;
            } else if (z && ((v4a) th).X >= 500) {
                i2 = R.string.yt_error_server;
            } else if (th instanceof lj9) {
                i2 = R.string.yt_error_unplayable;
            } else if (!(th instanceof IOException)) {
                i2 = R.string.yt_error_generic;
            }
        }
        String string = context.getString(i2);
        string.getClass();
        return string;
    }

    public static Bitmap L(l43 l43Var, y01 y01Var, Matrix matrix, c53 c53Var, int i, float f, float f2, boolean z, float f3) {
        int[] iArr;
        int[] iArr2;
        int i2;
        float fN;
        float f4;
        float f5;
        float[] fArr;
        float fMax;
        float fSqrt;
        y01 y01Var2 = y01Var;
        l43Var.getClass();
        c53Var.getClass();
        float f6 = c53Var.d;
        float fA = v62.A(f2 / (f >= 0.05f ? f : 0.05f), 1.2f, 14.0f);
        int iB = v62.B((int) Math.ceil(440.0f / fA), 12, 220);
        int iB2 = v62.B((int) Math.ceil(660.0f / fA), 18, 330);
        int i3 = iB * iB2;
        Bitmap bitmap = l43Var.a;
        if (bitmap == null || bitmap.getWidth() != iB || bitmap.getHeight() != iB2 || bitmap.isRecycled()) {
            Bitmap bitmap2 = l43Var.a;
            if (bitmap2 != null) {
                bitmap2.recycle();
            }
            l43Var.a = Bitmap.createBitmap(iB, iB2, Bitmap.Config.ARGB_8888);
        }
        if (l43Var.b.length != i3) {
            l43Var.b = new int[i3];
            l43Var.c = new int[i3];
            l43Var.d = new float[i3 * 2];
            l43Var.g = new float[i3];
            l43Var.e = new float[i3 * 4];
            l43Var.f = new int[i3];
        }
        Camera camera = su0.a;
        float fI = su0.i(c53Var);
        float f7 = c53Var.b;
        Float fValueOf = Float.valueOf((50.0f * f7) + 30.0f);
        Float fValueOf2 = Float.valueOf((f7 * 40.0f) + 12.0f);
        float fFloatValue = fValueOf.floatValue();
        float fFloatValue2 = fValueOf2.floatValue();
        float f8 = 440.0f / iB;
        float f9 = iB2;
        float f10 = 660.0f / f9;
        float[] fArr2 = new float[2];
        float f11 = fFloatValue;
        float[] fArr3 = l43Var.d;
        float[] fArr4 = l43Var.e;
        int[] iArr3 = l43Var.f;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            iArr = iArr3;
            float f12 = f11;
            if (i4 >= iB2) {
                break;
            }
            float f13 = 1.0f;
            float f14 = (i4 + 0.5f) * f10;
            int i7 = 0;
            while (i7 < iB) {
                int i8 = i4;
                float f15 = (i7 + 0.5f) * f8;
                float f16 = f10;
                float f17 = fFloatValue2;
                float fA2 = v62.A(f13 - (Math.max(0.0f, x(f15, f14, fI, fArr2)) / f12), 0.0f, f13);
                float[] fArr5 = fArr3;
                float fSqrt2 = fA2 * fA2 * ((float) Math.sqrt(fA2));
                l43Var.g[i5] = fSqrt2;
                float f18 = f17 * fSqrt2;
                float f19 = ((((fArr2[0] * f18) + f15) - 220.0f) * 0.9661836f) + 220.0f;
                float f20 = ((((fArr2[1] * f18) + f14) - 330.0f) * 0.9661836f) + 330.0f;
                int i9 = i5 * 2;
                fArr5[i9] = f19;
                fArr5[i9 + 1] = f20;
                if (z && fSqrt2 > 0.02f) {
                    float f21 = 1.1f * f18;
                    float f22 = f18 * 0.9f;
                    int i10 = i6 * 4;
                    fArr4[i10] = ((((fArr2[0] * f21) + f15) - 220.0f) * 0.9661836f) + 220.0f;
                    fArr4[i10 + 1] = ((((fArr2[1] * f21) + f14) - 330.0f) * 0.9661836f) + 330.0f;
                    fArr4[i10 + 2] = ((((fArr2[0] * f22) + f15) - 220.0f) * 0.9661836f) + 220.0f;
                    fArr4[i10 + 3] = ((((fArr2[1] * f22) + f14) - 330.0f) * 0.9661836f) + 330.0f;
                    iArr[i6] = i5;
                    i6++;
                }
                i5++;
                i7++;
                fFloatValue2 = f17;
                i4 = i8;
                f10 = f16;
                fArr3 = fArr5;
                f13 = 1.0f;
            }
            i4++;
            iArr3 = iArr;
            f11 = f12;
        }
        float f23 = f10;
        float[] fArr6 = fArr3;
        Matrix matrix2 = new Matrix();
        ((Matrix) y01Var2.d).invert(matrix2);
        Matrix matrix3 = new Matrix(matrix);
        matrix3.postConcat(matrix2);
        matrix3.mapPoints(fArr6, 0, fArr6, 0, i3);
        int i11 = i6;
        if (i11 > 0) {
            matrix3.mapPoints(fArr4, 0, fArr4, 0, i11 * 2);
        }
        x33 x33Var = x33.a;
        float[] fArrP = x33.p(i);
        int i12 = x33.i(fArrP[0], v62.A(fArrP[1], 0.2f, 0.65f), 0.62f);
        float f24 = (0.12f * f6) + 0.06f;
        float f25 = ((i12 >> 16) & 255) * f24;
        float f26 = ((i12 >> 8) & 255) * f24;
        float f27 = (i12 & 255) * f24;
        float f28 = c53Var.c;
        float f29 = f28 * 0.24f * f28;
        float f30 = 1.0f - f29;
        float f31 = (1.0f - f24) * f30;
        float f32 = 238.0f * f29;
        float f33 = 241.0f * f29;
        float f34 = 246.0f * f29;
        double radians = Math.toRadians(f3);
        float fCos = (float) Math.cos(radians);
        float fSin = (float) Math.sin(radians);
        float fA3 = yf9.a(c53Var.f, 0.24f, 0.1f, 255.0f);
        float[] fArr7 = new float[2];
        int[] iArr4 = l43Var.c;
        double d2 = 0.0d;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (true) {
            iArr2 = iArr4;
            if (i14 >= i3) {
                break;
            }
            int i16 = i14 * 2;
            float f35 = f31;
            int iN = N(y01Var2, fArr6[i16], fArr6[i16 + 1]);
            float f36 = (iN >> 16) & 255;
            float f37 = (iN >> 8) & 255;
            float fN2 = iN & 255;
            int i17 = i11;
            if (i15 >= i11 || iArr[i15] != i14) {
                i2 = i14;
                fN = f36;
            } else {
                int i18 = i15 * 4;
                i2 = i14;
                fN = (N(y01Var2, fArr4[i18], fArr4[i18 + 1]) >> 16) & 255;
                fN2 = N(y01Var2, fArr4[i18 + 2], fArr4[i18 + 3]) & 255;
                i15++;
            }
            float f38 = (fN2 * 0.0722f) + (f37 * 0.7152f) + (fN * 0.2126f);
            float fB = wl1.b(fN, f38, 1.42f, f38);
            float fB2 = wl1.b(f37, f38, 1.42f, f38);
            float fB3 = wl1.b(fN2, f38, 1.42f, f38);
            float f39 = l43Var.g[i2];
            float f40 = (0.07f * f39) + 1.03f;
            if (f39 > 0.001f) {
                f4 = fB3;
                f5 = fB;
                x(((i2 % iB) + 0.5f) * f8, ((i2 / iB) + 0.5f) * f23, fI, fArr7);
                float f41 = (fArr7[1] * fSin) + (fArr7[0] * fCos);
                fArr = fArr7;
                double d3 = f39;
                fSqrt = fA3 * f39 * ((float) Math.sqrt(d3)) * ((Math.max(0.0f, f41) * 0.5f) + 0.5f);
                float fSqrt3 = (float) Math.sqrt(d3);
                fMax = 1.0f - (((1.0f - fSqrt3) * (4.0f * fSqrt3)) * (Math.max(0.0f, -f41) * 0.16f));
            } else {
                f4 = fB3;
                f5 = fB;
                fArr = fArr7;
                fMax = 1.0f;
                fSqrt = 0.0f;
            }
            float f42 = fSqrt;
            iArr2[i2] = (k75.m0(v62.A(((((f25 * f30) + ((f5 * f40) * f35)) + f32) * fMax) + fSqrt, 0.0f, 255.0f)) << 16) | (-16777216) | (k75.m0(v62.A(((((f26 * f30) + ((fB2 * f40) * f35)) + f33) * fMax) + f42, 0.0f, 255.0f)) << 8) | k75.m0(v62.A((((f27 * f30) + (f40 * f4 * f35) + f34) * fMax) + f42, 0.0f, 255.0f));
            d2 += ((r5 * 0.0722f) + ((r11 * 0.7152f) + (r8 * 0.2126f))) / 255.0f;
            i13++;
            i14 = i2 + 1;
            y01Var2 = y01Var;
            iArr4 = iArr2;
            f31 = f35;
            i11 = i17;
            fArr7 = fArr;
        }
        float f43 = i13 == 0 ? 0.0f : (float) (d2 / i13);
        float fA4 = v62.A(Math.max((((float) Math.pow(v62.A(f6, 0.0f, 1.0f), 3.0d)) * 0.45f) + 0.02f, f43 > 0.4f ? (1.0f - (0.4f / f43)) * 0.95f : 0.0f), 0.0f, 0.8f);
        x33 x33Var2 = x33.a;
        int iM = x33.m(0.16f, -16118509, i);
        int i19 = (iM >> 16) & 255;
        int i20 = (iM >> 8) & 255;
        int i21 = iM & 255;
        int[] iArr5 = l43Var.b;
        for (int i22 = 0; i22 < iB2; i22++) {
            float fA5 = v62.A(((((i22 + 0.5f) * 0.52f) / f9) + 0.62f) * fA4, 0.0f, 0.86f);
            float f44 = 1.0f - fA5;
            float f45 = i19 * fA5;
            float f46 = i20 * fA5;
            float f47 = i21 * fA5;
            int i23 = i22 * iB;
            int i24 = 0;
            while (i24 < iB) {
                int i25 = i23 + i24;
                float f48 = fA4;
                int i26 = iArr2[i25];
                iArr5[i25] = k75.m0(((i26 & 255) * f44) + f47) | (k75.m0((((i26 >> 16) & 255) * f44) + f45) << 16) | (-16777216) | (k75.m0((((i26 >> 8) & 255) * f44) + f46) << 8);
                i24++;
                fA4 = f48;
                i21 = i21;
            }
        }
        Bitmap bitmap3 = l43Var.a;
        bitmap3.getClass();
        bitmap3.setPixels(iArr5, 0, iB, 0, 0, iB, iB2);
        return bitmap3;
    }

    public static final qs3 M(qc7 qc7Var) {
        return new qs3(Math.round(qc7Var.a), Math.round(qc7Var.b), Math.round(qc7Var.c), Math.round(qc7Var.d));
    }

    public static int N(y01 y01Var, float f, float f2) {
        int i = y01Var.a;
        float fA = v62.A(f - 0.5f, 0.0f, i - 1);
        int i2 = y01Var.b - 1;
        float fA2 = v62.A(f2 - 0.5f, 0.0f, i2);
        int i3 = (int) fA;
        int i4 = (int) fA2;
        int iMin = Math.min(i3 + 1, i - 1);
        int iMin2 = Math.min(i4 + 1, i2);
        float f3 = fA - i3;
        float f4 = fA2 - i4;
        int[] iArr = (int[]) y01Var.e;
        int i5 = i4 * i;
        int i6 = iArr[i5 + i3];
        int i7 = iArr[i5 + iMin];
        int i8 = iMin2 * i;
        int i9 = iArr[i3 + i8];
        int i10 = iArr[i8 + iMin];
        return (O(i6, f3, i7, i9, i10, f4, 16) << 16) | (-16777216) | (O(i6, f3, i7, i9, i10, f4, 8) << 8) | O(i6, f3, i7, i9, i10, f4, 0);
    }

    public static final int O(int i, float f, int i2, int i3, int i4, float f2, int i5) {
        float f3 = 1.0f - f;
        return v62.B(k75.m0((((((i4 >> i5) & 255) * f) + (((i3 >> i5) & 255) * f3)) * f2) + ((1.0f - f2) * ((((i2 >> i5) & 255) * f) + (((i >> i5) & 255) * f3)))), 0, 255);
    }

    public static void P(Context context, int i, Object[] objArr) {
        context.getClass();
        String string = context.getString(i, Arrays.copyOf(objArr, objArr.length));
        string.getClass();
        new Handler(Looper.getMainLooper()).post(new vl5(context, context.getApplicationContext(), string));
    }

    public static void Q(Context context, String str) {
        context.getClass();
        new Handler(Looper.getMainLooper()).post(new vl5(context, context.getApplicationContext(), str));
    }

    public static final void R(Object obj) {
        if (obj instanceof tg7) {
            throw ((tg7) obj).X;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void S(ar8 ar8Var, ir8 ir8Var, ui1 ui1Var) {
        int iF;
        boolean z;
        long j = ir8Var.a;
        if (j == -9223372036854775807L) {
            iF = 0;
        } else {
            iF = ar8Var.f(j);
            if (iF == -1) {
                iF = ar8Var.q();
            }
            if (iF > 0 && ar8Var.k(iF - 1) == j) {
                iF--;
            }
        }
        if (j == -9223372036854775807L || iF >= ar8Var.q()) {
            z = false;
        } else {
            List listL = ar8Var.l(j);
            long jK = ar8Var.k(iF);
            if (!listL.isEmpty()) {
                long j2 = ir8Var.a;
                if (j2 < jK) {
                    ui1Var.accept(new nq1(j2, jK - j2, listL));
                    z = true;
                }
            }
        }
        for (int i = iF; i < ar8Var.q(); i++) {
            J(ar8Var, i, ui1Var);
        }
        if (ir8Var.b) {
            if (z) {
                iF--;
            }
            for (int i2 = 0; i2 < iF; i2++) {
                J(ar8Var, i2, ui1Var);
            }
            if (z) {
                ui1Var.accept(new nq1(ar8Var.k(iF), j - ar8Var.k(iF), ar8Var.l(j)));
            }
        }
    }

    public static AbstractList T(r13 r13Var, List list) {
        return list instanceof RandomAccess ? new fl4(r13Var, list) : new gl4(r13Var, list);
    }

    public static final int U(x84 x84Var) {
        q26 q26Var = x84Var.t;
        List list = x84Var.p;
        boolean z = q26Var == q26.X;
        if (list.isEmpty()) {
            return 0;
        }
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < list.size()) {
            y84 y84Var = (y84) list.get(i);
            int i4 = z ? y84Var.x : y84Var.y;
            if (i4 == -1) {
                i++;
            } else {
                int iMax = 0;
                while (i < list.size()) {
                    y84 y84Var2 = (y84) list.get(i);
                    if ((z ? y84Var2.x : y84Var2.y) != i4) {
                        break;
                    }
                    iMax = Math.max(iMax, (int) (z ? ((y84) list.get(i)).v & 4294967295L : ((y84) list.get(i)).v >> 32));
                    i++;
                }
                i2 += iMax;
                i3++;
            }
        }
        return (i2 / i3) + x84Var.v;
    }

    public static final long a(float f, boolean z, boolean z2) {
        return (((z ? 1L : 0L) | (z2 ? 2L : 0L)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    public static final void b(ce1 ce1Var, v13 v13Var, v13 v13Var2, b89 b89Var, long j, long j2, lf1 lf1Var, int i) {
        b89 b89Var2;
        long j3;
        long j4;
        v13 v13Var3;
        nb0 nb0Var;
        boolean z;
        int i2;
        boolean z2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-321841045);
        int i3 = i | (b33Var.i(ce1Var) ? 4 : 2) | (b33Var.i(v13Var) ? 32 : 16) | (b33Var.i(v13Var2) ? 256 : 128) | (b33Var.g(b89Var) ? 2048 : 1024) | (b33Var.f(j) ? 16384 : 8192) | (b33Var.f(j2) ? 131072 : 65536);
        if (b33Var.S(i3 & 1, (74899 & i3) != 74898)) {
            float f = v13Var2 == null ? 8.0f : 0.0f;
            il5 il5Var = il5.b;
            ll5 ll5VarJ0 = rr5.j0(il5Var, 16.0f, 0.0f, f, 0.0f, 10);
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = new th((byte) 12);
                b33Var.k0(objP);
            }
            b85 b85Var = (b85) objP;
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarJ0);
            ff1.l.getClass();
            b33Var.e0();
            boolean z3 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z3) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, b85Var);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            ll5 ll5VarH0 = rr5.h0(rr5.Z(il5Var, "text"), 0.0f, 6.0f, 1);
            nb0 nb0Var2 = t.j0;
            b85 b85VarC = de0.c(nb0Var2, false);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarH0);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, b85VarC);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            um2.p(i3 & 14, ce1Var, b33Var, true);
            if (v13Var != null) {
                b33Var.b0(989211000);
                ll5 ll5VarZ = rr5.Z(il5Var, "action");
                b85 b85VarC2 = de0.c(nb0Var2, false);
                int iHashCode3 = Long.hashCode(b33Var.U);
                sb6 sb6VarM3 = b33Var.m();
                ll5 ll5VarB3 = bi1.B(b33Var, ll5VarZ);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var, b85VarC2);
                nl8.B(b33Var, ne1Var2, sb6VarM3);
                fo0.t(iHashCode3, b33Var, ne1Var3, b33Var);
                nl8.B(b33Var, ne1Var4, ll5VarB3);
                i2 = 8;
                nb0Var = nb0Var2;
                j4 = j;
                b89Var2 = b89Var;
                st3.e(new zz6[]{yi1.a.a(new p81(j4)), z69.a.a(b89Var2)}, v13Var, b33Var, (i3 & 112) | 8);
                b33Var.q(true);
                z = false;
                b33Var.q(false);
            } else {
                b89Var2 = b89Var;
                nb0Var = nb0Var2;
                z = false;
                i2 = 8;
                j4 = j;
                b33Var.b0(989526208);
                b33Var.q(false);
            }
            if (v13Var2 != null) {
                b33Var.b0(989574568);
                ll5 ll5VarZ2 = rr5.Z(il5Var, "dismissAction");
                b85 b85VarC3 = de0.c(nb0Var, z);
                int i4 = i2;
                int iHashCode4 = Long.hashCode(b33Var.U);
                sb6 sb6VarM4 = b33Var.m();
                ll5 ll5VarB4 = bi1.B(b33Var, ll5VarZ2);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var, b85VarC3);
                nl8.B(b33Var, ne1Var2, sb6VarM4);
                fo0.t(iHashCode4, b33Var, ne1Var3, b33Var);
                nl8.B(b33Var, ne1Var4, ll5VarB4);
                j3 = j2;
                v13Var3 = v13Var2;
                st3.d(yi1.a.a(new p81(j3)), v13Var3, b33Var, i4 | ((i3 >> 3) & 112));
                z2 = true;
                b33Var.q(true);
                b33Var.q(false);
            } else {
                v13Var3 = v13Var2;
                j3 = j2;
                boolean z4 = z;
                z2 = true;
                b33Var.b0(989843648);
                b33Var.q(z4);
            }
            b33Var.q(z2);
        } else {
            b89Var2 = b89Var;
            j3 = j2;
            j4 = j;
            v13Var3 = v13Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new l88(ce1Var, v13Var, v13Var3, b89Var2, j4, j3, i);
        }
    }

    public static final void c(final ll5 ll5Var, final v13 v13Var, final v13 v13Var2, final p08 p08Var, final long j, final long j2, final long j3, final long j4, final ce1 ce1Var, lf1 lf1Var, final int i) {
        int i2;
        v13 v13Var3;
        v13 v13Var4;
        p08 p08Var2;
        long j5;
        ce1 ce1Var2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1218779924);
        if ((i & 6) == 0) {
            i2 = (b33Var.g(ll5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            v13Var3 = v13Var;
            i2 |= b33Var.i(v13Var3) ? 32 : 16;
        } else {
            v13Var3 = v13Var;
        }
        if ((i & 384) == 0) {
            v13Var4 = v13Var2;
            i2 |= b33Var.i(v13Var4) ? 256 : 128;
        } else {
            v13Var4 = v13Var2;
        }
        if ((i & 3072) == 0) {
            i2 |= b33Var.h(false) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            p08Var2 = p08Var;
            i2 |= b33Var.g(p08Var2) ? 16384 : 8192;
        } else {
            p08Var2 = p08Var;
        }
        if ((196608 & i) == 0) {
            i2 |= b33Var.f(j) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= b33Var.f(j2) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            j5 = j3;
            i2 |= b33Var.f(j5) ? 8388608 : 4194304;
        } else {
            j5 = j3;
        }
        if ((100663296 & i) == 0) {
            i2 |= b33Var.f(j4) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            ce1Var2 = ce1Var;
            i2 |= b33Var.i(ce1Var2) ? 536870912 : 268435456;
        } else {
            ce1Var2 = ce1Var;
        }
        if (b33Var.S(i2 & 1, (306783379 & i2) != 306783378)) {
            b33Var.X();
            if ((i & 1) != 0 && !b33Var.B()) {
                b33Var.V();
            }
            b33Var.r();
            ce1 ce1VarY = rw.Y(-1343524879, new i03(v13Var3, ce1Var2, v13Var4, j5, j4), b33Var);
            int i3 = (i2 & 14) | 12582912;
            int i4 = i2 >> 9;
            ht8.a(ll5Var, p08Var2, j, j2, 6.0f, ce1VarY, b33Var, (i4 & 7168) | i3 | (i4 & 112) | (i4 & 896), 80);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: k88
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(i | 1);
                    x32.c(ll5Var, v13Var, v13Var2, p08Var, j, j2, j3, j4, ce1Var, (lf1) obj, iT0);
                    return dj9.a;
                }
            };
        }
    }

    public static final void d(final f88 f88Var, ll5 ll5Var, p08 p08Var, long j, long j2, long j3, long j4, long j5, lf1 lf1Var, final int i) {
        int i2;
        b33 b33Var;
        final ll5 ll5Var2;
        final p08 p08Var2;
        final long j6;
        final long j7;
        final long j8;
        final long j9;
        final long j10;
        ll5 ll5Var3;
        int i3;
        long j11;
        long j12;
        long j13;
        p08 p08Var3;
        long j14;
        long j15;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(274621471);
        if ((i & 6) == 0) {
            i2 = (b33Var2.g(f88Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i4 = i2 | 432;
        if ((i & 3072) == 0) {
            i4 = i2 | 1456;
        }
        if ((i & 24576) == 0) {
            i4 |= 8192;
        }
        if ((196608 & i) == 0) {
            i4 |= 65536;
        }
        if ((1572864 & i) == 0) {
            i4 |= 524288;
        }
        if ((12582912 & i) == 0) {
            i4 |= 4194304;
        }
        if ((100663296 & i) == 0) {
            i4 |= 33554432;
        }
        byte b2 = 1;
        if (b33Var2.S(i4 & 1, (38347923 & i4) != 38347922)) {
            b33Var2.X();
            if ((i & 1) == 0 || b33Var2.B()) {
                p08 p08VarB = v08.b(4, b33Var2);
                long jD = f91.d(5, b33Var2);
                long jD2 = f91.d(3, b33Var2);
                long jD3 = f91.d(4, b33Var2);
                long jD4 = f91.d(4, b33Var2);
                long jD5 = f91.d(3, b33Var2);
                int i5 = i4 & (-268434433);
                ll5Var3 = il5.b;
                i3 = i5;
                j11 = jD2;
                j12 = jD4;
                j13 = jD5;
                p08Var3 = p08VarB;
                j14 = jD;
                j15 = jD3;
            } else {
                b33Var2.V();
                int i6 = i4 & (-268434433);
                ll5Var3 = ll5Var;
                p08Var3 = p08Var;
                j14 = j;
                j11 = j2;
                j12 = j4;
                j13 = j5;
                i3 = i6;
                j15 = j3;
            }
            b33Var2.r();
            f88Var.a.getClass();
            b33Var2.b0(-663528921);
            b33Var2.q(false);
            f88Var.a.getClass();
            b33Var2.b0(-662527001);
            b33Var2.q(false);
            b33Var = b33Var2;
            c(rr5.f0(ll5Var3, 12.0f), null, null, p08Var3, j14, j11, j12, j13, rw.Y(-1266389126, new e88(f88Var, b2), b33Var2), b33Var, ((i3 << 3) & 7168) | 805306368);
            j8 = j15;
            ll5Var2 = ll5Var3;
            p08Var2 = p08Var3;
            j6 = j14;
            j7 = j11;
            j9 = j12;
            j10 = j13;
        } else {
            b33Var = b33Var2;
            b33Var.V();
            ll5Var2 = ll5Var;
            p08Var2 = p08Var;
            j6 = j;
            j7 = j2;
            j8 = j3;
            j9 = j4;
            j10 = j5;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: j88
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(i | 1);
                    x32.d(f88Var, ll5Var2, p08Var2, j6, j7, j8, j9, j10, (lf1) obj, iT0);
                    return dj9.a;
                }
            };
        }
    }

    public static void e(Throwable th, Throwable th2) {
        th.getClass();
        th2.getClass();
        if (th != th2) {
            Integer num = m14.a;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(th2);
                return;
            }
            Method method = ee6.a;
            if (method != null) {
                method.invoke(th, th2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object f(gw6 gw6Var, f13 f13Var, fk1 fk1Var) {
        ew6 ew6Var;
        if (fk1Var instanceof ew6) {
            ew6Var = (ew6) fk1Var;
            int i = ew6Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ew6Var.j0 = i - Integer.MIN_VALUE;
            } else {
                ew6Var = new ew6(fk1Var);
            }
        }
        Object obj = ew6Var.i0;
        int i2 = ew6Var.j0;
        try {
            if (i2 == 0) {
                R(obj);
                zl1 zl1Var = ew6Var.Y;
                zl1Var.getClass();
                if (zl1Var.k0(u02.t0) != gw6Var) {
                    qi0.p("awaitClose() can only be invoked from the producer context");
                    return null;
                }
                ew6Var.h0 = f13Var;
                ew6Var.j0 = 1;
                dt0 dt0Var = new dt0(1, a52.N(ew6Var));
                dt0Var.q();
                gw6Var.t0(new kk(dt0Var, (byte) 6));
                Object objO = dt0Var.o();
                jm1 jm1Var = jm1.X;
                if (objO == jm1Var) {
                    return jm1Var;
                }
            } else {
                if (i2 != 1) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                f13Var = ew6Var.h0;
                R(obj);
            }
            f13Var.a();
            return dj9.a;
        } catch (Throwable th) {
            f13Var.a();
            throw th;
        }
    }

    public static final float g(float f) {
        return Math.min(540.0f, (((736.0f - (f * 0.74f)) - 400.0f >= 280.0f ? 1016.0f : 800.0f - ((float) Math.sqrt(78400.0f - (r0 * r0)))) - 24.0f) - 64.0f);
    }

    public static void h(ArrayList arrayList, fe7 fe7Var, dp5 dp5Var, float f, int i, int i2, boolean z) {
        String str = (String) fe7Var.h;
        float f2 = 1016.0f - f;
        j69 j69Var = j69.a;
        kp6 kp6Var = kp6.k0;
        arrayList.add(new aq6(j69.b((String) fe7Var.f, kp6Var, 24.0f, 0.14f, f2 - 130.0f, dp5Var), f, 844.0f, kp6Var, 24.0f, -1, 0.14f, 384));
        arrayList.add(new aq6((String) fe7Var.i, 1016.0f, 844.0f, kp6Var, 24.0f, -1, 0.14f, 256));
        kp6 kp6Var2 = kp6.l0;
        if (z) {
            float f3 = f + 96.0f;
            arrayList.add(new yp6(f3, 972.0f, 96.0f, i));
            arrayList.add(new zp6((c87) fe7Var.g, f3 - 84.479996f, 887.52f, 168.95999f, i2, i));
            float f4 = f + 192.0f + 40.0f;
            i69 i69VarD = j69.d(j69Var, str, kp6Var2, 76.0f, 40.0f, 1016.0f - f4, 2, dp5Var);
            float f5 = i69VarD.a;
            float size = (0.74f * f5) + (972.0f - (((r3.size() * f5) * 0.96f) / 2.0f));
            Iterator it = i69VarD.b.iterator();
            float f6 = size;
            while (it.hasNext()) {
                arrayList.add(new aq6((String) it.next(), f4, f6, kp6Var2, i69VarD.a, -1, 0.0f, 448));
                f6 = (f5 * 0.96f) + f6;
            }
            return;
        }
        float f7 = (f + 1016.0f) / 2.0f;
        i69 i69VarD2 = j69.d(j69Var, str, kp6Var2, 52.0f, 32.0f, f2, 2, dp5Var);
        List list = i69VarD2.b;
        float f8 = i69VarD2.a;
        float f9 = 0.74f * f8;
        float size2 = (1064.0f - (((list.size() - 1) * f8) * 0.96f)) - f9;
        float fA = v62.A(((size2 - 14.0f) - 864.0f) / 2.0f, 36.0f, 90.0f);
        float f10 = 864.0f + fA;
        arrayList.add(new yp6(f7, f10, fA, i));
        float f11 = 0.88f * fA * 2.0f;
        float f12 = f11 / 2.0f;
        arrayList.add(new zp6((c87) fe7Var.g, f7 - f12, f10 - f12, f11, i2, i));
        Iterator it2 = list.iterator();
        float f13 = f9 + size2;
        while (it2.hasNext()) {
            arrayList.add(new aq6((String) it2.next(), f7, f13, kp6Var2, i69VarD2.a, -1, 0.0f, 192));
            f13 = (f8 * 0.96f) + f13;
        }
    }

    public static final tg7 i(Throwable th) {
        th.getClass();
        return new tg7(th);
    }

    public static void j(ap2 ap2Var, v86 v86Var) throws IOException {
        if (ap2Var.w(v86Var)) {
            return;
        }
        try {
            ap2Var.K(v86Var, false).close();
        } catch (RuntimeException e2) {
            throw e2;
        } catch (Exception unused) {
        }
    }

    public static xi k(int i, int i2, int i3, int i4, long j) {
        return new xi((Build.VERSION.SDK_INT < 29 || j == 0) ? ImageReader.newInstance(i, i2, i3, i4) : fq.g(i, i2, i3, i4, j));
    }

    public static final void l(ap2 ap2Var, v86 v86Var) throws IOException {
        try {
            IOException iOException = null;
            for (v86 v86Var2 : ap2Var.y(v86Var)) {
                try {
                    if (ap2Var.B(v86Var2).c) {
                        l(ap2Var, v86Var2);
                    }
                    ap2Var.p(v86Var2);
                } catch (IOException e2) {
                    if (iOException == null) {
                        iOException = e2;
                    }
                }
            }
            if (iOException != null) {
                throw iOException;
            }
        } catch (FileNotFoundException unused) {
        }
    }

    public static final float m(v66 v66Var) {
        return v66Var.m().e == q26.Y ? Float.intBitsToFloat((int) (v66Var.q() >> 32)) : Float.intBitsToFloat((int) (v66Var.q() & 4294967295L));
    }

    public static float n(float f, float f2, float f3, float f4) {
        if (f3 < 1.0f) {
            f3 = 1.0f;
        }
        if (f2 > 0.0f && f >= 1.0f) {
            float fA = v62.A(1.0f - (((f - 1.0f) * f3) / (f4 < 1.0f ? 1.0f : f4)), 0.0f, 1.0f);
            f2 *= fA * fA * 0.55f;
        } else if (f2 > 0.0f && (f2 / f3) + f > 1.0f) {
            return n(1.0f, f2 - ((1.0f - f) * f3), f3, f4);
        }
        return v62.A((f2 / f3) + f, 0.0f, (f4 / f3) + 1.0f);
    }

    public static final float o(float f) {
        float fIntBitsToFloat = Float.intBitsToFloat(((int) ((Float.floatToRawIntBits(f) & 8589934591L) / 3)) + 709952852);
        float f2 = fIntBitsToFloat - ((fIntBitsToFloat - (f / (fIntBitsToFloat * fIntBitsToFloat))) * 0.33333334f);
        return f2 - ((f2 - (f / (f2 * f2))) * 0.33333334f);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0054 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0055 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static double p(double d2, double d3) {
        double dP0 = eh9.p0(d2, d3);
        if (dP0 < 0.0d) {
            dP0 = 100.0d;
        }
        double dMax = Math.max(0.0d, eh9.e0(d2, d3));
        double dU0 = eh9.u0(dP0, d2);
        double dU02 = eh9.u0(dMax, d2);
        if (Math.rint(d2) < 60.0d) {
            return (dU0 >= d3 || dU0 >= dU02 || ((Math.abs(dU0 - dU02) > 0.1d ? 1 : (Math.abs(dU0 - dU02) == 0.1d ? 0 : -1)) < 0 && (dU0 > d3 ? 1 : (dU0 == d3 ? 0 : -1)) < 0 && (dU02 > d3 ? 1 : (dU02 == d3 ? 0 : -1)) < 0)) ? dP0 : dMax;
        }
        if (dU02 >= d3 || dU02 >= dU0) {
        }
    }

    public static final Class q(k21 k21Var) {
        k21Var.getClass();
        Class clsA = k21Var.a();
        clsA.getClass();
        return clsA;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static final Class r(k21 k21Var) {
        Class clsA = k21Var.a();
        if (clsA.isPrimitive()) {
            String name = clsA.getName();
            switch (name.hashCode()) {
                case -1325958191:
                    if (name.equals("double")) {
                        return Double.class;
                    }
                    break;
                case 104431:
                    if (name.equals("int")) {
                        return Integer.class;
                    }
                    break;
                case 3039496:
                    if (name.equals("byte")) {
                        return Byte.class;
                    }
                    break;
                case 3052374:
                    if (name.equals("char")) {
                        return Character.class;
                    }
                    break;
                case 3327612:
                    if (name.equals("long")) {
                        return Long.class;
                    }
                    break;
                case 3625364:
                    if (name.equals("void")) {
                        return Void.class;
                    }
                    break;
                case 64711720:
                    if (name.equals("boolean")) {
                        return Boolean.class;
                    }
                    break;
                case 97526364:
                    if (name.equals("float")) {
                        return Float.class;
                    }
                    break;
                case 109413500:
                    if (name.equals("short")) {
                        return Short.class;
                    }
                    break;
            }
        }
        return clsA;
    }

    public static final hl3 s() {
        hl3 hl3Var = a;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("AutoMirrored.Rounded.Logout", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86Var = new w86();
        w86Var.j(5.0f, 5.0f);
        w86Var.g(6.0f);
        w86Var.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86Var.n(0.0f);
        w86Var.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        w86Var.f(5.0f);
        w86Var.d(3.9f, 3.0f, 3.0f, 3.9f, 3.0f, 5.0f);
        w86Var.n(14.0f);
        w86Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        w86Var.g(6.0f);
        w86Var.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86Var.n(0.0f);
        w86Var.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        w86Var.f(5.0f);
        w86Var.m(5.0f);
        w86Var.c();
        gl3.c(gl3Var, w86Var.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        nb8 nb8Var2 = new nb8(-72057594037927936L);
        w86 w86VarE = um2.e(20.65f, 11.65f, -2.79f, -2.79f);
        w86VarE.d(17.54f, 8.54f, 17.0f, 8.76f, 17.0f, 9.21f);
        w86VarE.m(11.0f);
        w86VarE.g(-7.0f);
        w86VarE.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86VarE.n(0.0f);
        w86VarE.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        w86VarE.g(7.0f);
        w86VarE.n(1.79f);
        w86VarE.e(0.0f, 0.45f, 0.54f, 0.67f, 0.85f, 0.35f);
        w86VarE.i(2.79f, -2.79f);
        w86VarE.d(20.84f, 12.16f, 20.84f, 11.84f, 20.65f, 11.65f);
        w86VarE.c();
        gl3.c(gl3Var, w86VarE.a, 0, nb8Var2, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        a = hl3VarD;
        return hl3VarD;
    }

    public static final Object t(lw7 lw7Var, vw7 vw7Var) {
        Object objG = lw7Var.X.g(vw7Var);
        if (objG == null) {
            return null;
        }
        return objG;
    }

    public static final no6 u(View view) {
        no6 no6Var = (no6) view.getTag(R.id.pooling_container_listener_holder_tag);
        if (no6Var != null) {
            return no6Var;
        }
        no6 no6Var2 = new no6();
        view.setTag(R.id.pooling_container_listener_holder_tag, no6Var2);
        return no6Var2;
    }

    public static ek7 v(Display display, int i) {
        RoundedCorner roundedCorner;
        int i2;
        if (Build.VERSION.SDK_INT < 31 || (roundedCorner = display.getRoundedCorner(i)) == null) {
            return null;
        }
        int position = roundedCorner.getPosition();
        if (position != 0) {
            i2 = 1;
            if (position != 1) {
                i2 = 2;
                if (position != 2) {
                    i2 = 3;
                    if (position != 3) {
                        qi0.n(u06.k(position, "Invalid position: "));
                        return null;
                    }
                }
            }
        } else {
            i2 = 0;
        }
        return new ek7(i2, roundedCorner.getRadius(), roundedCorner.getCenter());
    }

    public static final hl3 w() {
        hl3 hl3Var = e;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Speed", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(19.46f, 10.0f);
        w86VarD.b(1.0f, 1.0f, false, false, -0.07f, 1.0f);
        w86VarD.b(7.55f, 7.55f, false, true, 0.52f, 1.81f);
        w86VarD.b(8.0f, 8.0f, false, true, -0.69f, 4.73f);
        w86VarD.b(1.0f, 1.0f, false, true, -0.89f, 0.53f);
        w86VarD.f(5.68f);
        w86VarD.b(1.0f, 1.0f, false, true, -0.89f, -0.54f);
        w86VarD.a(8.0f, 8.0f, false, true, 13.0f, 6.06f);
        w86VarD.b(7.69f, 7.69f, false, true, 2.11f, 0.56f);
        w86VarD.b(1.0f, 1.0f, false, false, 1.0f, -0.07f);
        w86VarD.b(1.0f, 1.0f, false, false, -0.17f, -1.76f);
        w86VarD.a(10.0f, 10.0f, false, false, 3.35f, 19.0f);
        w86VarD.b(2.0f, 2.0f, false, false, 1.72f, 1.0f);
        w86VarD.g(13.85f);
        w86VarD.b(2.0f, 2.0f, false, false, 1.74f, -1.0f);
        w86VarD.b(10.0f, 10.0f, false, false, 0.55f, -8.89f);
        w86VarD.b(1.0f, 1.0f, false, false, -1.75f, -0.11f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        nb8 nb8Var2 = new nb8(-72057594037927936L);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new d96(10.59f, 12.59f));
        arrayList.add(new h96(2.0f, 2.0f, 0.0f, false, false, 2.83f, 2.83f));
        arrayList.add(new k96(5.66f, -8.49f));
        arrayList.add(z86.c);
        gl3.c(gl3Var, arrayList, 0, nb8Var2, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        e = hl3VarD;
        return hl3VarD;
    }

    public static float x(float f, float f2, float f3, float[] fArr) {
        float f4 = f - 220.0f;
        float f5 = f2 - 330.0f;
        float fAbs = Math.abs(f4) - (220.0f - f3);
        float fAbs2 = Math.abs(f5) - (330.0f - f3);
        float f6 = f4 < 0.0f ? -1.0f : 1.0f;
        float f7 = f5 < 0.0f ? -1.0f : 1.0f;
        if (fAbs > 0.0f && fAbs2 > 0.0f) {
            float fSqrt = (float) Math.sqrt((fAbs2 * fAbs2) + (fAbs * fAbs));
            if (fSqrt < 1.0E-4f) {
                fSqrt = 1.0E-4f;
            }
            fArr[0] = (f6 * fAbs) / fSqrt;
            fArr[1] = (f7 * fAbs2) / fSqrt;
            return f3 - fSqrt;
        }
        if (fAbs > fAbs2) {
            fArr[0] = f6;
            fArr[1] = 0.0f;
            return f3 - fAbs;
        }
        fArr[0] = 0.0f;
        fArr[1] = f7;
        return f3 - fAbs2;
    }

    public static final boolean y(float f, float f2, sj sjVar) {
        float f3 = f - 0.005f;
        float f4 = f2 - 0.005f;
        float f5 = f + 0.005f;
        float f6 = f2 + 0.005f;
        sj sjVarA = vj.a();
        if (Float.isNaN(f3) || Float.isNaN(f4) || Float.isNaN(f5) || Float.isNaN(f6)) {
            vj.b("Invalid rectangle, make sure no value is NaN");
        }
        RectF rectF = sjVarA.b;
        if (rectF == null) {
            rectF = new RectF();
            sjVarA.b = rectF;
        }
        rectF.set(f3, f4, f5, f6);
        Path path = sjVarA.a;
        RectF rectF2 = sjVarA.b;
        rectF2.getClass();
        path.addRect(rectF2, vj.c(u86.X));
        sj sjVarA2 = vj.a();
        sjVarA2.i(sjVar, sjVarA, 1);
        boolean zIsEmpty = sjVarA2.a.isEmpty();
        sjVarA2.j();
        sjVarA.j();
        return !zIsEmpty;
    }

    public static final boolean z(v66 v66Var, float f) {
        v66Var.m().getClass();
        return !(((v66Var.r() ? -f : m(v66Var)) > 0.0f ? 1 : ((v66Var.r() ? -f : m(v66Var)) == 0.0f ? 0 : -1)) > 0);
    }
}
