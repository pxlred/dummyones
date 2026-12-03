package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.time.Instant;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uq7 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 0;
    public final /* synthetic */ long j0;
    public /* synthetic */ Object k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uq7(p09 p09Var, long j, ek1 ek1Var) {
        super(2, ek1Var);
        this.k0 = p09Var;
        this.j0 = j;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                ((uq7) o((ek1) obj2, (cr7) obj)).q(dj9Var);
                return dj9Var;
            default:
                return ((uq7) o((ek1) obj2, (im1) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                uq7 uq7Var = new uq7(this.j0, ek1Var);
                uq7Var.k0 = obj;
                return uq7Var;
            default:
                return new uq7((p09) this.k0, this.j0, ek1Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x056d  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x06a0  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0855 A[LOOP:19: B:206:0x0853->B:207:0x0855, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0865  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x08d8  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0903  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x09b4  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0a13  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0a17  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        o29 o29Var;
        String str;
        String str2;
        o29 o29Var2;
        g76 g76Var;
        qz8 qz8VarA;
        i19 i19Var;
        i19 i19Var2;
        int i;
        int size;
        int i2;
        Iterator it;
        float[] fArr;
        w30 w30Var;
        lw6 lw6Var;
        ArrayList arrayList;
        long j;
        ArrayList arrayList2;
        HashSet hashSet;
        int i3;
        int i4;
        g76 g76Var2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        w30 w30Var2;
        g76 g76Var3;
        int i5;
        lw6 lw6Var2;
        ArrayList arrayList5;
        j19 j19Var;
        int i6;
        ArrayList arrayList6;
        ArrayList arrayList7;
        int i7;
        double dZ;
        double d;
        double[] dArr;
        double d2;
        w30 w30Var3;
        g76 g76Var4;
        ArrayList arrayList8;
        j19 j19Var2;
        int i8;
        int i9;
        double dMax;
        int i10;
        String str3;
        int i11;
        switch (this.i0) {
            case 0:
                x32.R(obj);
                cr7 cr7Var = (cr7) this.k0;
                long j2 = this.j0;
                er7 er7Var = cr7Var.a;
                er7Var.d(er7Var.k, j2, 1);
                return dj9.a;
            default:
                x32.R(obj);
                String str4 = ((p09) this.k0).a.a;
                ZoneId zoneId = m19.a;
                String string = Instant.ofEpochMilli(this.j0).atZone(m19.a).toLocalDate().toString();
                string.getClass();
                p34 p34Var = z09.a;
                String strO = u06.o(string, "|", z09.e(((p09) this.k0).a), "|", i81.Q0(i81.j1(((p09) this.k0).b.keySet()), ",", null, null, null, 62));
                HashMap map = n29.h;
                synchronized (map) {
                    g76 g76Var5 = (g76) map.get(str4);
                    if (g76Var5 == null) {
                        o29Var = null;
                    } else {
                        if (!tt3.o0(g76Var5.X, strO)) {
                            g76Var5 = null;
                        }
                        if (g76Var5 != null) {
                            o29Var = (o29) g76Var5.Y;
                        }
                    }
                }
                if (o29Var == null) {
                    ArrayList arrayListA = ((p09) this.k0).a();
                    str4.getClass();
                    byte[] bytes = (str4 + "|" + string).getBytes(cx0.a);
                    bytes.getClass();
                    int i12 = 0;
                    long j3 = -3750763034362895579L;
                    while (true) {
                        long j4 = 1099511628211L;
                        long j5 = 255;
                        if (i12 < bytes.length) {
                            j3 = ((bytes[i12] & 255) ^ j3) * 1099511628211L;
                            i12++;
                        } else {
                            z44 z44Var = new z44((byte) 0);
                            ArrayList arrayList9 = new ArrayList();
                            int size2 = arrayListA.size();
                            int i13 = 0;
                            while (i13 < size2) {
                                Object obj2 = arrayListA.get(i13);
                                i13++;
                                long j6 = j4;
                                if (((e19) obj2).b != null) {
                                    arrayList9.add(obj2);
                                }
                                j4 = j6;
                            }
                            long j7 = j4;
                            List<e19> listK1 = i81.k1(arrayList9, new l19(new l19(new sp7((byte) 17), (byte) 0), (byte) 1));
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = new ArrayList();
                            for (e19 e19Var : listK1) {
                                if (!tt3.o0(i81.S0(arrayList10), e19Var.a)) {
                                    nz8 nz8Var = e19Var.b;
                                    nz8Var.getClass();
                                    lw6 lw6Var3 = new lw6(nz8Var, z44Var);
                                    if (!lw6Var3.u) {
                                        arrayList10.add(e19Var.a);
                                        arrayList11.add(lw6Var3);
                                    }
                                }
                            }
                            int size3 = arrayList11.size();
                            Integer numI = aq8.i(arrayList11);
                            if (size3 != 0) {
                                HashMap map2 = new HashMap();
                                ArrayList arrayList12 = new ArrayList();
                                Iterator it2 = arrayList11.iterator();
                                int i14 = 0;
                                while (true) {
                                    long j8 = j5;
                                    if (it2.hasNext()) {
                                        int i15 = i14 + 1;
                                        lw6 lw6Var4 = (lw6) it2.next();
                                        int size4 = lw6Var4.a.size();
                                        int i16 = 0;
                                        while (i16 < size4) {
                                            String str5 = (String) lw6Var4.c.get(i16);
                                            Object obj3 = map2.get(str5);
                                            if (obj3 == null) {
                                                i10 = size4;
                                                j19 j19Var3 = new j19(str5);
                                                arrayList12.add(j19Var3);
                                                map2.put(str5, j19Var3);
                                                obj3 = j19Var3;
                                            } else {
                                                i10 = size4;
                                            }
                                            j19 j19Var4 = (j19) obj3;
                                            ArrayList arrayList13 = j19Var4.b;
                                            Integer num = (Integer) i81.S0(arrayList13);
                                            Iterator it3 = it2;
                                            if (num != null && num.intValue() == i14) {
                                                str3 = str4;
                                                i11 = i14;
                                            } else {
                                                qz8 qz8Var = (qz8) lw6Var4.a.get(i16);
                                                if (arrayList13.isEmpty()) {
                                                    str3 = str4;
                                                    i11 = i14;
                                                } else {
                                                    i11 = i14;
                                                    str3 = str4;
                                                    if (qz8Var.f > j19Var4.a().f) {
                                                    }
                                                    arrayList13.add(Integer.valueOf(i11));
                                                    j19Var4.c.add(Integer.valueOf(v62.B(qz8Var.f, 1, 1000)));
                                                }
                                                qz8Var.getClass();
                                                j19Var4.d = qz8Var;
                                                List list = (List) lw6Var4.b.get(i16);
                                                list.getClass();
                                                j19Var4.e = list;
                                                arrayList13.add(Integer.valueOf(i11));
                                                j19Var4.c.add(Integer.valueOf(v62.B(qz8Var.f, 1, 1000)));
                                            }
                                            i16++;
                                            i14 = i11;
                                            size4 = i10;
                                            it2 = it3;
                                            str4 = str3;
                                        }
                                        i14 = i15;
                                        j5 = j8;
                                    } else {
                                        str = str4;
                                        Iterator it4 = arrayList12.iterator();
                                        it4.getClass();
                                        while (it4.hasNext()) {
                                            Object next = it4.next();
                                            next.getClass();
                                            j19 j19Var5 = (j19) next;
                                            Integer num2 = (Integer) i81.W0(j19Var5.c);
                                            j19Var5.f = num2 != null ? num2.intValue() : 0;
                                            String str6 = j19Var5.a;
                                            str6.getClass();
                                            int length = str6.length();
                                            int i17 = 0;
                                            long j9 = -3750763034362895579L;
                                            while (i17 < length) {
                                                long jCharAt = str6.charAt(i17);
                                                j9 = (((j9 ^ (jCharAt & j8)) * j7) ^ (jCharAt >>> 8)) * j7;
                                                i17++;
                                                str6 = str6;
                                            }
                                            long j10 = (j3 ^ j9) - 7046029254386353131L;
                                            long j11 = (j10 ^ (j10 >>> 30)) * (-4658895280553007687L);
                                            long j12 = (j11 ^ (j11 >>> 27)) * (-7723592293110705685L);
                                            long j13 = j12 ^ (j12 >>> 31);
                                            j19Var5.g = (new d2a((int) j13, (int) (j13 >> 32)).b() * 2.0d) - 1.0d;
                                        }
                                        byte b = 27;
                                        r81 r81Var = new r81(v62.Y(arrayList11), arrayList11);
                                        w30 w30Var4 = new w30();
                                        w30Var4.a = r81Var;
                                        w30Var4.b = arrayList11;
                                        w30Var4.c = new hs3(((List) ((xd5) r81Var.Z).Y).size(), (byte) 3);
                                        w30Var4.d = new double[arrayList11.size()][];
                                        w30Var4.e = new double[arrayList11.size()][];
                                        ArrayList arrayList14 = new ArrayList(j81.r0(arrayList11, 10));
                                        int size5 = arrayList11.size();
                                        int i18 = 0;
                                        while (i18 < size5) {
                                            Object obj4 = arrayList11.get(i18);
                                            i18++;
                                            lw6 lw6Var5 = (lw6) obj4;
                                            ArrayList arrayList15 = lw6Var5.a;
                                            ArrayList arrayList16 = lw6Var5.b;
                                            int size6 = arrayList15.size();
                                            ArrayList arrayList17 = arrayList11;
                                            int[][] iArr = new int[size6][];
                                            int i19 = size5;
                                            int i20 = 0;
                                            while (i20 < size6) {
                                                int i21 = size6;
                                                int size7 = ((List) arrayList16.get(i20)).size();
                                                int i22 = i18;
                                                int[] iArr2 = new int[size7];
                                                int i23 = 0;
                                                while (i23 < size7) {
                                                    int i24 = size7;
                                                    r81 r81Var2 = (r81) w30Var4.a;
                                                    ArrayList arrayList18 = arrayList16;
                                                    String str7 = (String) ((List) arrayList16.get(i20)).get(i23);
                                                    str7.getClass();
                                                    iArr2[i23] = ((xd5) r81Var2.Z).u(str7);
                                                    i23++;
                                                    size7 = i24;
                                                    arrayList16 = arrayList18;
                                                }
                                                iArr[i20] = iArr2;
                                                i20++;
                                                i18 = i22;
                                                size6 = i21;
                                            }
                                            arrayList14.add(iArr);
                                            arrayList11 = arrayList17;
                                            size5 = i19;
                                        }
                                        w30Var4.f = arrayList14;
                                        double dSqrt = Math.sqrt(2.0d / Math.max(size3, 2)) * 0.35d;
                                        ArrayList arrayList19 = new ArrayList(size3);
                                        Iterator it5 = arrayList11.iterator();
                                        int i25 = 0;
                                        g76 g76Var6 = null;
                                        while (it5.hasNext()) {
                                            int i26 = i25 + 1;
                                            lw6 lw6Var6 = (lw6) it5.next();
                                            double d3 = dSqrt;
                                            ArrayList arrayList20 = lw6Var6.a;
                                            Iterator it6 = it5;
                                            ArrayList arrayList21 = new ArrayList(arrayList20.size());
                                            HashSet hashSet2 = new HashSet();
                                            String str8 = strO;
                                            int size8 = arrayList20.size();
                                            Integer num3 = numI;
                                            ArrayList arrayList22 = arrayList10;
                                            g76 g76Var7 = g76Var6;
                                            int i27 = 0;
                                            while (i27 < size8) {
                                                int i28 = size8;
                                                qz8 qz8Var2 = (qz8) arrayList20.get(i27);
                                                ArrayList arrayList23 = arrayList20;
                                                j19 j19Var6 = (j19) q65.h0(lw6Var6.c.get(i27), map2);
                                                HashMap map3 = map2;
                                                String str9 = j19Var6.a;
                                                r81 r81Var3 = r81Var;
                                                ArrayList arrayList24 = j19Var6.b;
                                                if (hashSet2.add(str9)) {
                                                    j = j3;
                                                    hashSet = hashSet2;
                                                    double dSqrt2 = Math.sqrt(v62.B(qz8Var2.f, 1, 1000) / 1000.0d);
                                                    double d4 = dSqrt2;
                                                    double d5 = 0.0d;
                                                    int i29 = 0;
                                                    while (i29 < size3) {
                                                        if (i29 != i25) {
                                                            if (arrayList24.contains(Integer.valueOf(i29))) {
                                                                arrayList4 = arrayList24;
                                                                w30Var2 = w30Var4;
                                                                g76Var3 = g76Var7;
                                                                i5 = i27;
                                                                lw6Var2 = lw6Var6;
                                                                arrayList5 = arrayList21;
                                                                j19Var = j19Var6;
                                                                i6 = i29;
                                                                arrayList6 = arrayList12;
                                                                arrayList7 = arrayList19;
                                                                i7 = i25;
                                                                d2 = 1.0d;
                                                            } else {
                                                                ArrayList arrayList25 = (ArrayList) w30Var4.b;
                                                                arrayList4 = arrayList24;
                                                                lw6 lw6Var7 = (lw6) arrayList25.get(i29);
                                                                arrayList6 = arrayList12;
                                                                lw6 lw6Var8 = (lw6) arrayList25.get(i25);
                                                                arrayList7 = arrayList19;
                                                                int[] iArr3 = ((int[][]) ((ArrayList) w30Var4.f).get(i25))[i27];
                                                                i7 = i25;
                                                                int length2 = iArr3.length;
                                                                i5 = i27;
                                                                lw6Var2 = lw6Var6;
                                                                double dMax2 = 0.0d;
                                                                int i30 = 0;
                                                                while (true) {
                                                                    double dZ2 = 0.5d;
                                                                    if (i30 < length2) {
                                                                        int i31 = i30;
                                                                        int i32 = iArr3[i31];
                                                                        if (i32 >= 0) {
                                                                            i9 = length2;
                                                                            r81 r81Var4 = (r81) w30Var4.a;
                                                                            g76Var4 = g76Var7;
                                                                            double[][] dArr2 = (double[][]) w30Var4.e;
                                                                            double[] dArr3 = dArr2[i29];
                                                                            if (dArr3 == null) {
                                                                                int size9 = ((List) ((xd5) r81Var4.Z).Y).size();
                                                                                arrayList8 = arrayList21;
                                                                                dArr3 = new double[size9];
                                                                                for (int i33 = 0; i33 < size9; i33++) {
                                                                                    dArr3[i33] = -1.0d;
                                                                                }
                                                                                dArr2[i29] = dArr3;
                                                                            } else {
                                                                                arrayList8 = arrayList21;
                                                                            }
                                                                            double d6 = dArr3[i32];
                                                                            if (d6 >= 0.0d) {
                                                                                w30Var3 = w30Var4;
                                                                                dMax = d6;
                                                                                j19Var2 = j19Var6;
                                                                                i8 = i29;
                                                                            } else {
                                                                                double[][] dArr4 = (double[][]) w30Var4.d;
                                                                                double[] dArr5 = dArr4[i29];
                                                                                if (dArr5 == null) {
                                                                                    double[] dArr6 = new double[((List) ((xd5) r81Var4.Z).Y).size()];
                                                                                    lw6 lw6Var9 = (lw6) arrayList25.get(i29);
                                                                                    int[] iArr4 = lw6Var9.w;
                                                                                    i8 = i29;
                                                                                    int i34 = 0;
                                                                                    for (int length3 = iArr4.length; i34 < length3; length3 = length3) {
                                                                                        int i35 = i34;
                                                                                        dArr6[iArr4[i34]] = (Math.sqrt(((Number) q65.h0(lw6Var9.i[i35], lw6Var9.k)).doubleValue()) * 0.5d) + 0.5d;
                                                                                        i34 = i35 + 1;
                                                                                    }
                                                                                    dArr4[i8] = dArr6;
                                                                                    dArr5 = dArr6;
                                                                                } else {
                                                                                    i8 = i29;
                                                                                }
                                                                                j19Var2 = j19Var6;
                                                                                w30Var3 = w30Var4;
                                                                                dMax = Math.max(dArr5[i32], r81Var4.j(i32, dArr5, (hs3) w30Var4.c));
                                                                                dArr3[i32] = dMax;
                                                                            }
                                                                            dMax2 = Math.max(dMax2, dMax * (i31 == 0 ? 1.0d : 0.8d));
                                                                        } else {
                                                                            w30Var3 = w30Var4;
                                                                            g76Var4 = g76Var7;
                                                                            arrayList8 = arrayList21;
                                                                            j19Var2 = j19Var6;
                                                                            i8 = i29;
                                                                            i9 = length2;
                                                                        }
                                                                        i30 = i31 + 1;
                                                                        length2 = i9;
                                                                        g76Var7 = g76Var4;
                                                                        j19Var6 = j19Var2;
                                                                        arrayList21 = arrayList8;
                                                                        w30Var4 = w30Var3;
                                                                        i29 = i8;
                                                                    } else {
                                                                        w30Var2 = w30Var4;
                                                                        g76Var3 = g76Var7;
                                                                        arrayList5 = arrayList21;
                                                                        j19Var = j19Var6;
                                                                        i6 = i29;
                                                                        int i36 = lw6Var8.d[i5];
                                                                        double[] dArr7 = lw6Var7.q;
                                                                        double d7 = lw6Var7.t;
                                                                        if (i36 < 0 || dArr7 == null) {
                                                                            dZ = 0.5d;
                                                                            d = lw6Var8.e[i5];
                                                                            dArr = lw6Var7.s;
                                                                            if (!Double.isNaN(d) && dArr != null && d7 > 0.0d) {
                                                                                double dZ3 = v62.z(d, 0.0d, 1.0d) * 4.0d;
                                                                                int iMin = Math.min((int) dZ3, 3);
                                                                                double d8 = dZ3 - iMin;
                                                                                dZ2 = v62.z(((dArr[iMin + 1] * d8) + ((1.0d - d8) * dArr[iMin])) / d7, 0.0d, 1.0d);
                                                                            }
                                                                            d2 = (dZ2 * 0.15d) + (dZ * 0.3d) + (dMax2 * 0.55d);
                                                                        } else {
                                                                            double d9 = lw6Var7.r;
                                                                            if (d9 > 0.0d) {
                                                                                dZ = v62.z(dArr7[i36] / d9, 0.0d, 1.0d);
                                                                            }
                                                                            d = lw6Var8.e[i5];
                                                                            dArr = lw6Var7.s;
                                                                            if (!Double.isNaN(d)) {
                                                                                double dZ32 = v62.z(d, 0.0d, 1.0d) * 4.0d;
                                                                                int iMin2 = Math.min((int) dZ32, 3);
                                                                                double d82 = dZ32 - iMin2;
                                                                                dZ2 = v62.z(((dArr[iMin2 + 1] * d82) + ((1.0d - d82) * dArr[iMin2])) / d7, 0.0d, 1.0d);
                                                                            }
                                                                            d2 = (dZ2 * 0.15d) + (dZ * 0.3d) + (dMax2 * 0.55d);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            d5 += d2;
                                                            d4 += d2;
                                                            dSqrt2 = Math.min(dSqrt2, d2);
                                                        } else {
                                                            arrayList4 = arrayList24;
                                                            w30Var2 = w30Var4;
                                                            g76Var3 = g76Var7;
                                                            i5 = i27;
                                                            lw6Var2 = lw6Var6;
                                                            arrayList5 = arrayList21;
                                                            j19Var = j19Var6;
                                                            i6 = i29;
                                                            arrayList6 = arrayList12;
                                                            arrayList7 = arrayList19;
                                                            i7 = i25;
                                                        }
                                                        i29 = i6 + 1;
                                                        i25 = i7;
                                                        arrayList24 = arrayList4;
                                                        arrayList12 = arrayList6;
                                                        arrayList19 = arrayList7;
                                                        lw6Var6 = lw6Var2;
                                                        i27 = i5;
                                                        g76Var7 = g76Var3;
                                                        j19Var6 = j19Var;
                                                        arrayList21 = arrayList5;
                                                        w30Var4 = w30Var2;
                                                    }
                                                    ArrayList arrayList26 = arrayList24;
                                                    w30Var = w30Var4;
                                                    g76 g76Var8 = g76Var7;
                                                    ArrayList arrayList27 = arrayList21;
                                                    j19 j19Var7 = j19Var6;
                                                    arrayList = arrayList12;
                                                    arrayList2 = arrayList19;
                                                    lw6Var = lw6Var6;
                                                    i4 = i27;
                                                    i3 = i25;
                                                    i19 i19Var3 = new i19(i3, j19Var7, qz8Var2, (List) lw6Var.b.get(i4), StrictMath.exp(j19Var7.g * d3) * StrictMath.pow(v62.B(qz8Var2.f, 1, 1000) / 1000.0d, 0.6d) * (((size3 > 1 ? d5 / (size3 - 1) : 1.0d) * 0.75d) + 0.25d));
                                                    arrayList3 = arrayList27;
                                                    arrayList3.add(i19Var3);
                                                    if (size3 <= 1 || arrayList26.size() != 1) {
                                                        g76Var2 = g76Var8;
                                                    } else {
                                                        double d10 = ((d4 * 0.3d) / size3) + (dSqrt2 * 0.7d);
                                                        if (g76Var8 != null) {
                                                            g76Var2 = g76Var8;
                                                            Number number = (Number) g76Var2.X;
                                                            if (d10 > number.doubleValue() || (d10 == number.doubleValue() && j19Var7.a.compareTo(((i19) g76Var2.Y).b.a) < 0)) {
                                                                g76Var2 = new g76(Double.valueOf(d10), i19Var3);
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    w30Var = w30Var4;
                                                    lw6Var = lw6Var6;
                                                    arrayList = arrayList12;
                                                    j = j3;
                                                    arrayList2 = arrayList19;
                                                    hashSet = hashSet2;
                                                    i3 = i25;
                                                    i4 = i27;
                                                    g76Var2 = g76Var7;
                                                    arrayList3 = arrayList21;
                                                }
                                                int i37 = i4 + 1;
                                                lw6Var6 = lw6Var;
                                                arrayList21 = arrayList3;
                                                g76Var7 = g76Var2;
                                                i25 = i3;
                                                arrayList20 = arrayList23;
                                                map2 = map3;
                                                r81Var = r81Var3;
                                                hashSet2 = hashSet;
                                                j3 = j;
                                                arrayList12 = arrayList;
                                                arrayList19 = arrayList2;
                                                w30Var4 = w30Var;
                                                i27 = i37;
                                                size8 = i28;
                                            }
                                            g76 g76Var9 = g76Var7;
                                            ArrayList arrayList28 = arrayList21;
                                            ArrayList arrayList29 = arrayList19;
                                            m81.u0(arrayList28, new iu(new sp7((byte) 18), b));
                                            arrayList29.add(arrayList28);
                                            arrayList19 = arrayList29;
                                            g76Var6 = g76Var9;
                                            i25 = i26;
                                            it5 = it6;
                                            strO = str8;
                                            dSqrt = d3;
                                            numI = num3;
                                            arrayList10 = arrayList22;
                                            r81Var = r81Var;
                                            w30Var4 = w30Var4;
                                        }
                                        r81 r81Var5 = r81Var;
                                        Integer num4 = numI;
                                        str2 = strO;
                                        ArrayList arrayList30 = arrayList10;
                                        ArrayList arrayList31 = arrayList12;
                                        long j14 = j3;
                                        ArrayList arrayList32 = arrayList19;
                                        ArrayList arrayList33 = new ArrayList();
                                        int size10 = arrayList31.size();
                                        int i38 = 0;
                                        while (i38 < size10) {
                                            ArrayList arrayList34 = arrayList31;
                                            Object obj5 = arrayList34.get(i38);
                                            i38++;
                                            if (((j19) obj5).b.size() >= 2) {
                                                arrayList33.add(obj5);
                                            }
                                            arrayList31 = arrayList34;
                                        }
                                        j19 j19Var8 = size3 < 2 ? null : (j19) i81.Y0(arrayList33, new iu(new l19(new sp7((byte) 19), (byte) 2), (byte) 28));
                                        if (j19Var8 != null) {
                                            qz8VarA = j19Var8.a();
                                            g76Var = g76Var6;
                                        } else {
                                            g76Var = g76Var6;
                                            qz8VarA = (g76Var == null || (i19Var = (i19) g76Var.Y) == null) ? null : i19Var.c;
                                        }
                                        ArrayList arrayList35 = new ArrayList(50);
                                        HashSet hashSet3 = new HashSet();
                                        HashMap map4 = new HashMap();
                                        int[] iArr5 = new int[size3];
                                        if (j19Var8 != null) {
                                            m19.a(arrayList35, hashSet3, map4, j19Var8, j19Var8.a(), j19Var8.e);
                                            arrayList35 = arrayList35;
                                            hashSet3 = hashSet3;
                                        } else if (g76Var != null && (i19Var2 = (i19) g76Var.Y) != null && m19.a(arrayList35, hashSet3, map4, i19Var2.b, i19Var2.c, i19Var2.d)) {
                                            int i39 = i19Var2.a;
                                            iArr5[i39] = iArr5[i39] + 1;
                                        }
                                        HashMap map5 = new HashMap();
                                        int size11 = arrayList33.size();
                                        int i40 = 0;
                                        while (i40 < size11) {
                                            Object obj6 = arrayList33.get(i40);
                                            i40++;
                                            j19 j19Var9 = (j19) obj6;
                                            map5.put(j19Var9, Double.valueOf(StrictMath.exp(j19Var9.g * 0.1d) * Math.sqrt(j19Var9.f / 1000.0d) * Math.sqrt(j19Var9.b.size() / size3)));
                                            iArr5 = iArr5;
                                        }
                                        int[] iArr6 = iArr5;
                                        List<j19> listK12 = i81.k1(arrayList33, new iu(new iu(map5, (byte) 26), (byte) 29));
                                        int iFloor = (int) Math.floor(20.0d);
                                        for (j19 j19Var10 : listK12) {
                                            if (arrayList35.size() < iFloor) {
                                                m19.a(arrayList35, hashSet3, map4, j19Var10, j19Var10.a(), j19Var10.e);
                                            } else {
                                                int[] iArr7 = new int[size3];
                                                int iFloorMod = (int) Math.floorMod(j14, size3);
                                                int[] iArr8 = new int[size3];
                                                for (i = 0; i < size3; i++) {
                                                    iArr8[i] = (iFloorMod + i) % size3;
                                                }
                                                while (arrayList35.size() < 50) {
                                                    int i41 = -1;
                                                    for (int i42 = 0; i42 < size3; i42++) {
                                                        int i43 = iArr8[i42];
                                                        if (iArr7[i43] < ((List) arrayList32.get(i43)).size() && (i41 < 0 || iArr6[i43] < iArr6[i41])) {
                                                            i41 = i43;
                                                        }
                                                    }
                                                    if (i41 >= 0) {
                                                        Object obj7 = arrayList32.get(i41);
                                                        obj7.getClass();
                                                        List list2 = (List) obj7;
                                                        while (true) {
                                                            if (iArr7[i41] < list2.size()) {
                                                                int i44 = iArr7[i41];
                                                                iArr7[i41] = i44 + 1;
                                                                i19 i19Var4 = (i19) list2.get(i44);
                                                                if (i19Var4.b.b.size() < 2 && m19.a(arrayList35, hashSet3, map4, i19Var4.b, i19Var4.c, i19Var4.d)) {
                                                                    iArr6[i41] = iArr6[i41] + 1;
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        for (j19 j19Var11 : listK12) {
                                                            if (arrayList35.size() < 50) {
                                                                m19.a(arrayList35, hashSet3, map4, j19Var11, j19Var11.a(), j19Var11.e);
                                                            } else {
                                                                ArrayList arrayList36 = new ArrayList(j81.r0(arrayList35, 10));
                                                                size = arrayList35.size();
                                                                i2 = 0;
                                                                while (i2 < size) {
                                                                    Object obj8 = arrayList35.get(i2);
                                                                    i2++;
                                                                    qz8 qz8Var3 = (qz8) ((g76) obj8).Y;
                                                                    ArrayList arrayList37 = g71.a;
                                                                    d64 d64VarC = g71.c(qz8Var3.g);
                                                                    bm5 bm5VarA = g71.a(qz8Var3.h);
                                                                    if (d64VarC != null) {
                                                                        float[] fArr2 = new float[d64.r0.a()];
                                                                        fArr2[d64VarC.ordinal()] = 1.0f;
                                                                        fArr = fArr2;
                                                                    } else {
                                                                        fArr = null;
                                                                    }
                                                                    Double d11 = qp8.d(qz8Var3);
                                                                    arrayList36.add(new al5(qz8Var3.c, d64VarC, d11 != null ? (float) d11.doubleValue() : 0.35f, bm5VarA, qz8Var3.j, fArr));
                                                                }
                                                                List listI = x32.I(i81.s1(r55.Q(arrayList35)), new sh(arrayList36, (byte) 12), null, new bm0(2, new k19(r81Var5), k19.class, "of", "of(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Float;", 0, (byte) 10), new d2a((int) j14, (int) (j14 >> 32)), new lj5((byte) 6));
                                                                ArrayList arrayList38 = new ArrayList(j81.r0(listI, 10));
                                                                it = listI.iterator();
                                                                while (it.hasNext()) {
                                                                    int iIntValue = ((Number) it.next()).intValue();
                                                                    qz8 qz8Var4 = (qz8) ((g76) arrayList35.get(iIntValue)).Y;
                                                                    ArrayList arrayList39 = ((j19) ((g76) arrayList35.get(iIntValue)).X).b;
                                                                    ArrayList arrayList40 = new ArrayList(j81.r0(arrayList39, 10));
                                                                    int size12 = arrayList39.size();
                                                                    int i45 = 0;
                                                                    while (i45 < size12) {
                                                                        Object obj9 = arrayList39.get(i45);
                                                                        i45++;
                                                                        arrayList40.add((String) arrayList30.get(((Number) obj9).intValue()));
                                                                    }
                                                                    arrayList38.add(new v29(qz8Var4, arrayList40));
                                                                }
                                                                o29Var2 = new o29(arrayList38, num4, qz8VarA, arrayList38.size() < 10);
                                                            }
                                                        }
                                                        ArrayList arrayList362 = new ArrayList(j81.r0(arrayList35, 10));
                                                        size = arrayList35.size();
                                                        i2 = 0;
                                                        while (i2 < size) {
                                                        }
                                                        List listI2 = x32.I(i81.s1(r55.Q(arrayList35)), new sh(arrayList362, (byte) 12), null, new bm0(2, new k19(r81Var5), k19.class, "of", "of(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Float;", 0, (byte) 10), new d2a((int) j14, (int) (j14 >> 32)), new lj5((byte) 6));
                                                        ArrayList arrayList382 = new ArrayList(j81.r0(listI2, 10));
                                                        it = listI2.iterator();
                                                        while (it.hasNext()) {
                                                        }
                                                        o29Var2 = new o29(arrayList382, num4, qz8VarA, arrayList382.size() < 10);
                                                    }
                                                }
                                                while (r0.hasNext()) {
                                                }
                                                ArrayList arrayList3622 = new ArrayList(j81.r0(arrayList35, 10));
                                                size = arrayList35.size();
                                                i2 = 0;
                                                while (i2 < size) {
                                                }
                                                List listI22 = x32.I(i81.s1(r55.Q(arrayList35)), new sh(arrayList3622, (byte) 12), null, new bm0(2, new k19(r81Var5), k19.class, "of", "of(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Float;", 0, (byte) 10), new d2a((int) j14, (int) (j14 >> 32)), new lj5((byte) 6));
                                                ArrayList arrayList3822 = new ArrayList(j81.r0(listI22, 10));
                                                it = listI22.iterator();
                                                while (it.hasNext()) {
                                                }
                                                o29Var2 = new o29(arrayList3822, num4, qz8VarA, arrayList3822.size() < 10);
                                            }
                                        }
                                        int[] iArr72 = new int[size3];
                                        int iFloorMod2 = (int) Math.floorMod(j14, size3);
                                        int[] iArr82 = new int[size3];
                                        while (i < size3) {
                                        }
                                        while (arrayList35.size() < 50) {
                                        }
                                        while (r0.hasNext()) {
                                        }
                                        ArrayList arrayList36222 = new ArrayList(j81.r0(arrayList35, 10));
                                        size = arrayList35.size();
                                        i2 = 0;
                                        while (i2 < size) {
                                        }
                                        List listI222 = x32.I(i81.s1(r55.Q(arrayList35)), new sh(arrayList36222, (byte) 12), null, new bm0(2, new k19(r81Var5), k19.class, "of", "of(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Float;", 0, (byte) 10), new d2a((int) j14, (int) (j14 >> 32)), new lj5((byte) 6));
                                        ArrayList arrayList38222 = new ArrayList(j81.r0(listI222, 10));
                                        it = listI222.iterator();
                                        while (it.hasNext()) {
                                        }
                                        o29Var2 = new o29(arrayList38222, num4, qz8VarA, arrayList38222.size() < 10);
                                    }
                                }
                            } else {
                                str = str4;
                                str2 = strO;
                                o29Var2 = new o29(ge2.X, numI, null, false);
                            }
                            o29Var = o29Var2;
                            HashMap map6 = n29.h;
                            synchronized (map6) {
                                map6.put(str, new g76(str2, o29Var));
                            }
                        }
                    }
                }
                return o29Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uq7(long j, ek1 ek1Var) {
        super(2, ek1Var);
        this.j0 = j;
    }
}
