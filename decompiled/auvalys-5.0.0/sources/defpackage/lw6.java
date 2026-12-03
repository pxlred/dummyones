package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lw6 {
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public final int[] d;
    public final double[] e;
    public final HashMap f;
    public final String[] g;
    public final double[] h;
    public final String[] i;
    public final double[] j;
    public final HashMap k;
    public final String[] l;
    public final String[] m;
    public final int[] n;
    public final List o;
    public final double[] p;
    public final double[] q;
    public final double r;
    public final double[] s;
    public final double t;
    public final boolean u;
    public xd5 v;
    public int[] w;
    public int[] x;
    public int[] y;

    /* JADX WARN: Multi-variable type inference failed */
    public lw6(nz8 nz8Var, z44 z44Var) {
        HashMap map;
        int i;
        int i2;
        double d;
        double d2;
        double[] dArr;
        double[] dArr2;
        double[] dArr3;
        Double dT0;
        Double dT02;
        double d3;
        Double dValueOf;
        String strN;
        nz8Var.getClass();
        this.w = new int[0];
        this.x = new int[0];
        this.y = new int[0];
        List list = nz8Var.c;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!rp8.e0(((qz8) obj).a)) {
                arrayList.add(obj);
            }
        }
        List listK1 = i81.k1(arrayList, new iu(new iu(new iu(new iu(new iu(new iu(new iu(new sg5((byte) 12), (byte) 5), (byte) 6), (byte) 7), (byte) 8), (byte) 9), (byte) 10), (byte) 11));
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listK1) {
            if (hashSet.add(((qz8) obj2).a)) {
                arrayList2.add(obj2);
            }
        }
        this.a = arrayList2;
        ArrayList arrayList3 = new ArrayList(j81.r0(arrayList2, 10));
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj3 = arrayList2.get(i3);
            i3++;
            List list2 = ((qz8) obj3).c;
            ArrayList arrayList4 = new ArrayList(j81.r0(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList4.add(z44Var.J((String) it.next()));
            }
            ArrayList arrayList5 = new ArrayList();
            int size2 = arrayList4.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj4 = arrayList4.get(i4);
                i4++;
                if (((String) obj4).length() > 0) {
                    arrayList5.add(obj4);
                }
            }
            arrayList3.add(i81.m1(i81.s1(i81.w1(arrayList5)), 3));
        }
        this.b = arrayList3;
        ps3 ps3VarQ = r55.Q(this.a);
        ArrayList arrayList6 = new ArrayList(j81.r0(ps3VarQ, 10));
        Iterator it2 = ps3VarQ.iterator();
        while (true) {
            os3 os3Var = (os3) it2;
            if (!os3Var.Z) {
                break;
            }
            int iNextInt = os3Var.nextInt();
            qz8 qz8Var = (qz8) this.a.get(iNextInt);
            String str = (String) i81.L0((List) this.b.get(iNextInt));
            qz8Var.getClass();
            String str2 = qz8Var.b;
            str2.getClass();
            HashMap map2 = (HashMap) z44Var.Z;
            Object objH = map2.get(str2);
            if (objH == null) {
                objH = ab9.h(ab9.a(str2));
                map2.put(str2, objH);
            }
            String strSubstring = (String) objH;
            if (strSubstring.length() == 0) {
                strN = u06.m("#", qz8Var.a);
            } else {
                str = str == null ? "" : str;
                HashMap map3 = (HashMap) z44Var.h0;
                Object objH2 = map3.get(str);
                if (objH2 == null) {
                    objH2 = ab9.h(str);
                    map3.put(str, objH2);
                }
                String str3 = (String) objH2;
                if (str3.length() >= 3 && strSubstring.length() > str3.length() + 2) {
                    if (zp8.N(strSubstring, str3, false)) {
                        strSubstring = strSubstring.substring(str3.length());
                    } else if (zp8.F(strSubstring, str3, false)) {
                        strSubstring = strSubstring.substring(0, strSubstring.length() - str3.length());
                    }
                }
                strN = u06.n(strSubstring, "|", str);
            }
            arrayList6.add(strN);
        }
        this.c = arrayList6;
        int size3 = this.a.size();
        int[] iArr = new int[size3];
        for (int i5 = 0; i5 < size3; i5++) {
            ArrayList arrayList7 = g71.a;
            d64 d64VarC = g71.c(((qz8) this.a.get(i5)).g);
            iArr[i5] = d64VarC != null ? d64VarC.ordinal() : -1;
        }
        this.d = iArr;
        int size4 = this.a.size();
        double[] dArr4 = new double[size4];
        for (int i6 = 0; i6 < size4; i6++) {
            Double d4 = qp8.d((qz8) this.a.get(i6));
            dArr4[i6] = d4 != null ? d4.doubleValue() : Double.NaN;
        }
        this.e = dArr4;
        this.f = new HashMap();
        int size5 = this.a.size();
        int i7 = 0;
        while (true) {
            map = this.f;
            i = 1000;
            i2 = 1;
            if (i7 >= size5) {
                break;
            }
            Object obj5 = this.c.get(i7);
            Integer numValueOf = Integer.valueOf(v62.B(((qz8) this.a.get(i7)).f, 1, 1000));
            jw6 jw6Var = jw6.l0;
            map.merge(obj5, numValueOf, new fu((byte) 14));
            i7++;
        }
        Set setKeySet = map.keySet();
        setKeySet.getClass();
        String[] strArr = (String[]) i81.j1(setKeySet).toArray(new String[0]);
        this.g = strArr;
        int length = strArr.length;
        double[] dArr5 = new double[length];
        for (int i8 = 0; i8 < length; i8++) {
            dArr5[i8] = Math.sqrt(((Number) q65.h0(this.g[i8], this.f)).doubleValue() / 1000.0d);
        }
        double dA1 = rt.a1(dArr5);
        double d5 = 0.0d;
        if (dA1 > 0.0d) {
            double[] dArr6 = new double[length];
            d = 1000.0d;
            for (int i9 = 0; i9 < length; i9++) {
                dArr6[i9] = dArr5[i9] / dA1;
            }
            dArr5 = dArr6;
        } else {
            d = 1000.0d;
        }
        this.h = dArr5;
        HashMap map4 = new HashMap();
        HashMap map5 = new HashMap();
        for (cz8 cz8Var : nz8Var.d) {
            String strJ = z44Var.J(cz8Var.a);
            if (strJ.length() != 0) {
                Double dValueOf2 = Double.valueOf(v62.B(cz8Var.b, 1, i));
                kw6 kw6Var = kw6.l0;
                double d6 = d5;
                map4.merge(strJ, dValueOf2, new fu((byte) 15));
                for (hz8 hz8Var : cz8Var.c) {
                    String strJ2 = z44Var.J(hz8Var.a);
                    if (strJ2.length() != 0 && !strJ2.equals(strJ)) {
                        Object map6 = map5.get(strJ);
                        if (map6 == null) {
                            map6 = new HashMap();
                            map5.put(strJ, map6);
                        }
                        Integer numValueOf2 = Integer.valueOf(v62.B(hz8Var.b, 1, 100));
                        hw6 hw6Var = hw6.l0;
                        ((HashMap) map6).merge(strJ2, numValueOf2, new fu((byte) 16));
                        i = 1000;
                    }
                }
                d5 = d6;
            }
        }
        double d7 = d5;
        if (map4.isEmpty()) {
            HashMap map7 = new HashMap();
            int size6 = this.a.size();
            for (int i10 = 0; i10 < size6; i10++) {
                int i11 = 0;
                for (String str4 : (Iterable) this.b.get(i10)) {
                    int i12 = i11 + 1;
                    Double dValueOf3 = Double.valueOf(((qz8) this.a.get(i10)).f * (i11 == 0 ? 1.0d : 0.4d));
                    iw6 iw6Var = iw6.l0;
                    map7.merge(str4, dValueOf3, new fu((byte) 17));
                    i11 = i12;
                }
            }
            d2 = 1.0d;
            Collection collectionValues = map7.values();
            collectionValues.getClass();
            Iterator it3 = collectionValues.iterator();
            if (it3.hasNext()) {
                double dDoubleValue = ((Number) it3.next()).doubleValue();
                while (it3.hasNext()) {
                    dDoubleValue = Math.max(dDoubleValue, ((Number) it3.next()).doubleValue());
                }
                dValueOf = Double.valueOf(dDoubleValue);
            } else {
                dValueOf = null;
            }
            double dDoubleValue2 = dValueOf != null ? dValueOf.doubleValue() : d7;
            if (dDoubleValue2 > d7) {
                for (Map.Entry entry : map7.entrySet()) {
                    map4.put((String) entry.getKey(), Double.valueOf(v62.z((((Number) entry.getValue()).doubleValue() * d) / dDoubleValue2, 1.0d, 1000.0d)));
                }
            }
        } else {
            d2 = 1.0d;
        }
        Set setKeySet2 = map4.keySet();
        setKeySet2.getClass();
        String[] strArr2 = (String[]) i81.j1(setKeySet2).toArray(new String[0]);
        this.i = strArr2;
        int length2 = strArr2.length;
        double[] dArr7 = new double[length2];
        for (int i13 = 0; i13 < length2; i13++) {
            dArr7[i13] = Math.sqrt(((Number) q65.h0(this.i[i13], map4)).doubleValue() / d);
        }
        double dA12 = rt.a1(dArr7);
        if (dA12 > d7) {
            double[] dArr8 = new double[length2];
            for (int i14 = 0; i14 < length2; i14++) {
                dArr8[i14] = dArr7[i14] / dA12;
            }
            dArr7 = dArr8;
        }
        this.j = dArr7;
        HashMap map8 = new HashMap();
        for (Map.Entry entry2 : map4.entrySet()) {
            map8.put((String) entry2.getKey(), Double.valueOf(((Number) entry2.getValue()).doubleValue() / d));
        }
        this.k = map8;
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        ArrayList arrayList10 = new ArrayList();
        Set setKeySet3 = map5.keySet();
        setKeySet3.getClass();
        for (Object obj6 : i81.j1(setKeySet3)) {
            obj6.getClass();
            String str5 = (String) obj6;
            HashMap map9 = (HashMap) q65.h0(str5, map5);
            Set setKeySet4 = map9.keySet();
            setKeySet4.getClass();
            for (Object obj7 : i81.j1(setKeySet4)) {
                obj7.getClass();
                String str6 = (String) obj7;
                arrayList8.add(str5);
                arrayList9.add(str6);
                arrayList10.add(q65.h0(str6, map9));
            }
        }
        this.l = (String[]) arrayList8.toArray(new String[0]);
        this.m = (String[]) arrayList9.toArray(new String[0]);
        this.n = i81.r1(arrayList10);
        ArrayList arrayList11 = new ArrayList(this.a.size() + arrayList9.size() + this.i.length);
        n81.w0(this.i, arrayList11);
        arrayList11.addAll(arrayList9);
        ArrayList arrayList12 = this.b;
        int size7 = arrayList12.size();
        int i15 = 0;
        while (i15 < size7) {
            Object obj8 = arrayList12.get(i15);
            i15++;
            arrayList11.addAll((List) obj8);
        }
        this.o = i81.s1(i81.w1(i81.j1(arrayList11)));
        int iA = d64.r0.a();
        double[] dArr9 = new double[iA];
        ArrayList arrayList13 = g71.a;
        int size8 = arrayList13.size();
        int i16 = 0;
        while (i16 < size8) {
            Object obj9 = arrayList13.get(i16);
            i16++;
            String str7 = (String) obj9;
            Float f = (Float) nz8Var.e.get(str7);
            if (f != null) {
                float fFloatValue = f.floatValue();
                if (Math.abs(fFloatValue) <= Float.MAX_VALUE && fFloatValue > 0.0f) {
                    d64 d64VarC2 = g71.c(str7);
                    d64VarC2.getClass();
                    int iOrdinal = d64VarC2.ordinal();
                    double d8 = fFloatValue;
                    dArr9[iOrdinal] = dArr9[iOrdinal] + (d8 > d2 ? d2 : d8);
                }
            }
        }
        if (rt.a1(dArr9) <= d7) {
            ArrayList arrayList14 = this.a;
            int size9 = arrayList14.size();
            int i17 = 0;
            while (i17 < size9) {
                Object obj10 = arrayList14.get(i17);
                i17++;
                ArrayList arrayList15 = g71.a;
                d64 d64VarC3 = g71.c(((qz8) obj10).g);
                if (d64VarC3 != null) {
                    int iOrdinal2 = d64VarC3.ordinal();
                    dArr9[iOrdinal2] = Math.sqrt(r8.f / d) + dArr9[iOrdinal2];
                }
            }
        }
        double dA13 = rt.a1(dArr9);
        if (dA13 > d7) {
            dArr = new double[iA];
            for (int i18 = 0; i18 < iA; i18++) {
                dArr[i18] = dArr9[i18] / dA13;
            }
        } else {
            dArr = null;
        }
        this.p = dArr;
        if (dArr != null) {
            boolean[] zArr = l64.a;
            int length3 = dArr.length;
            dArr2 = new double[length3];
            for (int i19 = 0; i19 < length3; i19++) {
                int length4 = dArr.length;
                double d9 = d7;
                for (int i20 = 0; i20 < length4; i20++) {
                    boolean[] zArr2 = l64.a;
                    if (i19 == i20) {
                        d3 = d2;
                    } else {
                        boolean[] zArr3 = l64.a;
                        d3 = (zArr3[i19] && zArr3[i20]) ? 0.5d : d7;
                    }
                    d9 += d3 * dArr[i20];
                }
                dArr2[i19] = d9;
            }
        } else {
            dArr2 = null;
        }
        this.q = dArr2;
        this.r = (dArr2 == null || (dT02 = rt.T0(dArr2)) == null) ? d7 : dT02.doubleValue();
        double[] dArr10 = new double[5];
        ArrayList arrayList16 = this.a;
        int size10 = arrayList16.size();
        int i21 = 0;
        int i22 = 0;
        double d10 = d7;
        double d11 = d10;
        while (i22 < size10) {
            Object obj11 = arrayList16.get(i22);
            i22++;
            int i23 = size10;
            double dSqrt = Math.sqrt(v62.B(r8.f, i2, 1000) / d);
            d10 += dSqrt;
            Double d12 = qp8.d((qz8) obj11);
            if (d12 != null) {
                double dZ = v62.z(d12.doubleValue(), 0.0d, 1.0d);
                int i24 = i2;
                double d13 = dZ * 4.0d;
                int iMin = Math.min((int) d13, 3);
                double d14 = d13 - iMin;
                dArr10[iMin] = ((d2 - d14) * dSqrt) + dArr10[iMin];
                int i25 = iMin + 1;
                dArr10[i25] = (d14 * dSqrt) + dArr10[i25];
                d11 += dSqrt;
                i21++;
                size10 = i23;
                i2 = i24;
                d10 = d10;
            } else {
                size10 = i23;
            }
        }
        int i26 = i2;
        if (i21 < 5 || d11 < d10 * 0.25d || d11 <= d7) {
            dArr3 = null;
        } else {
            dArr3 = new double[5];
            for (int i27 = 0; i27 < 5; i27++) {
                dArr3[i27] = dArr10[i27] / d11;
            }
        }
        this.s = dArr3;
        this.t = (dArr3 == null || (dT0 = rt.T0(dArr3)) == null) ? d7 : dT0.doubleValue();
        this.u = (this.a.isEmpty() && this.i.length == 0) ? i26 : 0;
    }
}
