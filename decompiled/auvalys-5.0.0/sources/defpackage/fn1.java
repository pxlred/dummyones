package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.util.LruCache;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.PriorityQueue;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fn1 {
    public static final fn1 a = new fn1();
    public static final e86 b = n62.N(null);
    public static final LruCache c = new LruCache(512);
    public static final LruCache d = new LruCache(64);

    public static LinkedHashMap d(Bitmap bitmap, Integer num) {
        boolean z;
        char c2;
        q81 q81Var;
        ArrayList arrayList;
        ArrayList arrayList2;
        Bitmap bitmapCopy = bitmap.getConfig() == Bitmap.Config.HARDWARE ? bitmap.copy(Bitmap.Config.ARGB_8888, false) : bitmap;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        if (bitmapCopy == null || bitmapCopy.isRecycled()) {
            qi0.n("Bitmap is not valid");
            return null;
        }
        arrayList4.add(mj7.j);
        arrayList3.add(ry8.d);
        arrayList3.add(ry8.e);
        arrayList3.add(ry8.f);
        arrayList3.add(ry8.g);
        arrayList3.add(ry8.h);
        arrayList3.add(ry8.i);
        int iIntValue = num != null ? num.intValue() : 16;
        int height = bitmapCopy.getHeight() * bitmapCopy.getWidth();
        double dSqrt = height > 12544 ? Math.sqrt(12544.0d / height) : -1.0d;
        Bitmap bitmapCreateScaledBitmap = dSqrt <= 0.0d ? bitmapCopy : Bitmap.createScaledBitmap(bitmapCopy, (int) Math.ceil(bitmapCopy.getWidth() * dSqrt), (int) Math.ceil(bitmapCopy.getHeight() * dSqrt), false);
        int width = bitmapCreateScaledBitmap.getWidth();
        int height2 = bitmapCreateScaledBitmap.getHeight();
        int[] iArr = new int[width * height2];
        bitmapCreateScaledBitmap.getPixels(iArr, 0, width, 0, 0, width, height2);
        i76[] i76VarArr = arrayList4.isEmpty() ? null : (i76[]) arrayList4.toArray(new i76[arrayList4.size()]);
        r81 r81Var = new r81();
        r81Var.i0 = new float[3];
        r81Var.h0 = i76VarArr;
        int[] iArr2 = new int[32768];
        r81Var.Y = iArr2;
        int i = 0;
        while (true) {
            z = true;
            if (i >= iArr.length) {
                break;
            }
            int i2 = iArr[i];
            int iE = (r81.E(Color.green(i2), 8, 5) << 5) | (r81.E(Color.red(i2), 8, 5) << 10) | r81.E(Color.blue(i2), 8, 5);
            iArr[i] = iE;
            iArr2[iE] = iArr2[iE] + 1;
            i++;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < 32768; i4++) {
            if (iArr2[i4] > 0) {
                int iRgb = Color.rgb(r81.E((i4 >> 10) & 31, 5, 8), r81.E((i4 >> 5) & 31, 5, 8), r81.E(i4 & 31, 5, 8));
                float[] fArr = (float[]) r81Var.i0;
                ea1.g(iRgb, fArr);
                if (r81Var.N(fArr)) {
                    iArr2[i4] = 0;
                }
            }
            if (iArr2[i4] > 0) {
                i3++;
            }
        }
        int[] iArr3 = new int[i3];
        r81Var.X = iArr3;
        int i5 = 0;
        for (int i6 = 0; i6 < 32768; i6++) {
            if (iArr2[i6] > 0) {
                iArr3[i5] = i6;
                i5++;
            }
        }
        if (i3 <= iIntValue) {
            r81Var.Z = new ArrayList();
            int i7 = 0;
            while (i7 < i3) {
                int i8 = iArr3[i7];
                ((ArrayList) r81Var.Z).add(new j76(Color.rgb(r81.E((i8 >> 10) & 31, 5, 8), r81.E((i8 >> 5) & 31, 5, 8), r81.E(i8 & 31, 5, 8)), iArr2[i8]));
                i7++;
                z = z;
            }
            c2 = 2;
        } else {
            int i9 = 1;
            c2 = 2;
            PriorityQueue priorityQueue = new PriorityQueue(iIntValue, r81.j0);
            priorityQueue.offer(new q81(r81Var, 0, ((int[]) r81Var.X).length - 1));
            while (priorityQueue.size() < iIntValue && (q81Var = (q81) priorityQueue.poll()) != null) {
                int i10 = q81Var.b;
                int iMin = q81Var.a;
                int i11 = i9;
                if ((i10 + 1) - iMin <= i11) {
                    break;
                }
                r81 r81Var2 = q81Var.j;
                if ((i10 + 1) - iMin <= i11) {
                    qi0.p("Can not split a box with only 1 color");
                    throw null;
                }
                int i12 = q81Var.e - q81Var.d;
                int i13 = q81Var.g - q81Var.f;
                int i14 = q81Var.i - q81Var.h;
                int i15 = (i12 < i13 || i12 < i14) ? (i13 < i12 || i13 < i14) ? -1 : -2 : -3;
                int[] iArr4 = (int[]) r81Var2.X;
                int[] iArr5 = (int[]) r81Var2.Y;
                r81.D(iArr4, i15, iMin, i10);
                Arrays.sort(iArr4, iMin, q81Var.b + 1);
                r81.D(iArr4, i15, iMin, q81Var.b);
                int i16 = q81Var.c / 2;
                int i17 = iMin;
                int i18 = 0;
                while (true) {
                    int i19 = q81Var.b;
                    if (i17 > i19) {
                        break;
                    }
                    i18 += iArr5[iArr4[i17]];
                    if (i18 >= i16) {
                        iMin = Math.min(i19 - 1, i17);
                        break;
                    }
                    i17++;
                }
                q81 q81Var2 = new q81(r81Var2, iMin + 1, q81Var.b);
                q81Var.b = iMin;
                q81Var.a();
                priorityQueue.offer(q81Var2);
                priorityQueue.offer(q81Var);
                i9 = 1;
            }
            ArrayList arrayList5 = new ArrayList(priorityQueue.size());
            Iterator it = priorityQueue.iterator();
            while (it.hasNext()) {
                q81 q81Var3 = (q81) it.next();
                r81 r81Var3 = q81Var3.j;
                int[] iArr6 = (int[]) r81Var3.X;
                int[] iArr7 = (int[]) r81Var3.Y;
                int i20 = 0;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                for (int i24 = q81Var3.a; i24 <= q81Var3.b; i24++) {
                    int i25 = iArr6[i24];
                    int i26 = iArr7[i25];
                    i21 += i26;
                    i20 = (((i25 >> 10) & 31) * i26) + i20;
                    i22 = (((i25 >> 5) & 31) * i26) + i22;
                    i23 = (i26 * (i25 & 31)) + i23;
                }
                float f = i21;
                j76 j76Var = new j76(Color.rgb(r81.E(Math.round(i20 / f), 5, 8), r81.E(Math.round(i22 / f), 5, 8), r81.E(Math.round(i23 / f), 5, 8)), i21);
                if (!r81Var.N(j76Var.b())) {
                    arrayList5.add(j76Var);
                }
            }
            r81Var.Z = arrayList5;
        }
        if (bitmapCreateScaledBitmap != bitmapCopy) {
            bitmapCreateScaledBitmap.recycle();
        }
        ArrayList arrayList6 = (ArrayList) r81Var.Z;
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        ot otVar = new ot();
        int size = arrayList6.size();
        int i27 = Integer.MIN_VALUE;
        j76 j76Var2 = null;
        for (int i28 = 0; i28 < size; i28++) {
            j76 j76Var3 = (j76) arrayList6.get(i28);
            int i29 = j76Var3.e;
            if (i29 > i27) {
                j76Var2 = j76Var3;
                i27 = i29;
            }
        }
        int size2 = arrayList3.size();
        int i30 = 0;
        while (i30 < size2) {
            ry8 ry8Var = (ry8) arrayList3.get(i30);
            float[] fArr2 = ry8Var.c;
            float[] fArr3 = ry8Var.a;
            float f2 = 0.0f;
            float f3 = 0.0f;
            for (float f4 : fArr2) {
                if (f4 > 0.0f) {
                    f3 += f4;
                }
            }
            if (f3 != 0.0f) {
                int length = fArr2.length;
                for (int i31 = 0; i31 < length; i31++) {
                    float f5 = fArr2[i31];
                    if (f5 > 0.0f) {
                        fArr2[i31] = f5 / f3;
                    }
                }
            }
            int size3 = arrayList6.size();
            j76 j76Var4 = null;
            float f6 = 0.0f;
            int i32 = 0;
            while (i32 < size3) {
                j76 j76Var5 = (j76) arrayList6.get(i32);
                float[] fArrB = j76Var5.b();
                float f7 = fArrB[1];
                float f8 = f2;
                float[] fArr4 = ry8Var.b;
                if (f7 < fArr3[0] || f7 > fArr3[c2]) {
                    arrayList = arrayList6;
                    arrayList2 = arrayList3;
                } else {
                    float f9 = fArrB[c2];
                    if (f9 < fArr4[0] || f9 > fArr4[c2] || sparseBooleanArray.get(j76Var5.d)) {
                        arrayList = arrayList6;
                        arrayList2 = arrayList3;
                    } else {
                        float[] fArrB2 = j76Var5.b();
                        arrayList = arrayList6;
                        int i33 = j76Var2 != null ? j76Var2.e : 1;
                        arrayList2 = arrayList3;
                        float[] fArr5 = ry8Var.c;
                        float f10 = fArr5[0];
                        float fAbs = f10 > f8 ? (1.0f - Math.abs(fArrB2[1] - fArr3[1])) * f10 : f8;
                        float f11 = fArr5[1];
                        float fAbs2 = f11 > f8 ? (1.0f - Math.abs(fArrB2[c2] - fArr4[1])) * f11 : f8;
                        float f12 = fArr5[c2];
                        float f13 = fAbs + fAbs2 + (f12 > f8 ? (j76Var5.e / i33) * f12 : f8);
                        if (j76Var4 == null || f13 > f6) {
                            j76Var4 = j76Var5;
                            f6 = f13;
                        }
                    }
                }
                i32++;
                arrayList6 = arrayList;
                f2 = f8;
                arrayList3 = arrayList2;
            }
            ArrayList arrayList7 = arrayList6;
            ArrayList arrayList8 = arrayList3;
            if (j76Var4 != null) {
                sparseBooleanArray.append(j76Var4.d, true);
            }
            otVar.put(ry8Var, j76Var4);
            i30++;
            arrayList6 = arrayList7;
            arrayList3 = arrayList8;
        }
        sparseBooleanArray.clear();
        List<j76> listUnmodifiableList = Collections.unmodifiableList(arrayList6);
        listUnmodifiableList.getClass();
        int iG0 = r65.g0(j81.r0(listUnmodifiableList, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iG0 < 16 ? 16 : iG0);
        for (j76 j76Var6 : listUnmodifiableList) {
            linkedHashMap.put(Integer.valueOf(j76Var6.d | (-16777216)), Integer.valueOf(j76Var6.e));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Context context, String str, fk1 fk1Var) {
        bn1 bn1Var;
        String str2;
        if (fk1Var instanceof bn1) {
            bn1Var = (bn1) fk1Var;
            int i = bn1Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                bn1Var.k0 = i - Integer.MIN_VALUE;
            } else {
                bn1Var = new bn1(this, fk1Var);
            }
        }
        Object objB = bn1Var.i0;
        int i2 = bn1Var.k0;
        LruCache lruCache = d;
        ek1 ek1Var = null;
        Object obj = jm1.X;
        if (i2 == 0) {
            x32.R(objB);
            if (str != null && str.length() != 0) {
                if (((Integer) lruCache.get(str)) != null) {
                    return new p81(r11.intValue() << 32);
                }
                bn1Var.h0 = str;
                bn1Var.k0 = 1;
                objB = b(context, str, 64, bn1Var);
                if (objB != obj) {
                }
                return obj;
            }
            return null;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str2 = bn1Var.h0;
            x32.R(objB);
            int iIntValue = ((Number) objB).intValue();
            lruCache.put(str2, new Integer(iIntValue));
            return new p81(iIntValue << 32);
        }
        str = bn1Var.h0;
        x32.R(objB);
        Bitmap bitmap = (Bitmap) objB;
        if (bitmap != null) {
            px1 px1Var = w32.a;
            cn1 cn1Var = new cn1(bitmap, ek1Var, (byte) 0);
            bn1Var.h0 = str;
            bn1Var.k0 = 2;
            objB = rr5.x0(px1Var, cn1Var, bn1Var);
            if (objB != obj) {
                str2 = str;
                int iIntValue2 = ((Number) objB).intValue();
                lruCache.put(str2, new Integer(iIntValue2));
                return new p81(iIntValue2 << 32);
            }
            return obj;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Context context, String str, int i, fk1 fk1Var) {
        dn1 dn1Var;
        ti3 ti3Var;
        if (fk1Var instanceof dn1) {
            dn1Var = (dn1) fk1Var;
            int i2 = dn1Var.j0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dn1Var.j0 = i2 - Integer.MIN_VALUE;
            } else {
                dn1Var = new dn1(this, fk1Var);
            }
        }
        Object objB = dn1Var.h0;
        int i3 = dn1Var.j0;
        try {
            if (i3 == 0) {
                x32.R(objB);
                vk3 vk3Var = new vk3(context);
                vk3Var.c = str;
                vk3Var.c(i);
                bl3.a(vk3Var);
                ri0 ri0Var = ri0.ENABLED;
                vk3Var.i = ri0Var;
                vk3Var.j = ri0Var;
                vk3Var.k = ri0Var;
                yk3 yk3VarA = vk3Var.a();
                p77 p77VarA = y58.a(context);
                dn1Var.j0 = 1;
                objB = p77VarA.b(yk3VarA, dn1Var);
                jm1 jm1Var = jm1.X;
                if (objB == jm1Var) {
                    return jm1Var;
                }
            } else {
                if (i3 != 1) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(objB);
            }
            lr8 lr8Var = objB instanceof lr8 ? (lr8) objB : null;
            if (lr8Var != null && (ti3Var = lr8Var.a) != null) {
                return q42.b0(ti3Var);
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable unused) {
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Context context, String str, fk1 fk1Var) {
        en1 en1Var;
        String str2;
        int iIntValue;
        if (fk1Var instanceof en1) {
            en1Var = (en1) fk1Var;
            int i = en1Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                en1Var.k0 = i - Integer.MIN_VALUE;
            } else {
                en1Var = new en1(this, fk1Var);
            }
        }
        Object objB = en1Var.i0;
        int i2 = en1Var.k0;
        LruCache lruCache = c;
        byte b2 = 1;
        ek1 ek1Var = null;
        Object obj = jm1.X;
        if (i2 == 0) {
            x32.R(objB);
            if (str != null && str.length() != 0) {
                Integer num = (Integer) lruCache.get(str);
                if (num == null) {
                    en1Var.h0 = str;
                    en1Var.k0 = 1;
                    objB = b(context, str, 128, en1Var);
                    if (objB != obj) {
                    }
                    return obj;
                }
                int iIntValue2 = num.intValue();
                if (iIntValue2 != 1) {
                    return new p81(iIntValue2 << 32);
                }
            }
            return null;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str2 = en1Var.h0;
            x32.R(objB);
            iIntValue = ((Number) objB).intValue();
            lruCache.put(str2, new Integer(iIntValue));
            if (iIntValue != 1) {
                return new p81(iIntValue << 32);
            }
            return null;
        }
        str = en1Var.h0;
        x32.R(objB);
        Bitmap bitmap = (Bitmap) objB;
        if (bitmap != null) {
            px1 px1Var = w32.a;
            cn1 cn1Var = new cn1(bitmap, ek1Var, b2);
            en1Var.h0 = str;
            en1Var.k0 = 2;
            objB = rr5.x0(px1Var, cn1Var, en1Var);
            if (objB != obj) {
                str2 = str;
                iIntValue = ((Number) objB).intValue();
                lruCache.put(str2, new Integer(iIntValue));
                if (iIntValue != 1) {
                }
            }
            return obj;
        }
        return null;
    }
}
