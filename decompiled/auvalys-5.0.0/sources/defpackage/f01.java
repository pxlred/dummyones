package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class f01 {
    public final v05 a;
    public final c21 b;
    public final long c;
    public final long d;
    public final String[] e;
    public final q8 f;
    public final ArrayList g;
    public final String[] h;
    public final b89 i;
    public final float j;
    public final float k;
    public final float l;
    public final float m;
    public final HashMap n;
    public final HashMap o;
    public final Set p;
    public final sw8 q;
    public final b89 r;
    public final float s;
    public final float t;
    public final HashMap u;
    public final float v;
    public final float w;
    public final float x;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x044b A[LOOP:6: B:128:0x03ed->B:151:0x044b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x044e A[EDGE_INSN: B:184:0x044e->B:152:0x044e BREAK  A[LOOP:6: B:128:0x03ed->B:151:0x044b], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public f01(v05 v05Var, c21 c21Var, long j, long j2, r02 r02Var, String[] strArr, q8 q8Var) {
        boolean z;
        long j3;
        long j4;
        List list;
        long j5;
        int i;
        int i2;
        boolean z2;
        int i3;
        int i4;
        v05Var.getClass();
        r02Var.getClass();
        this.a = v05Var;
        this.b = c21Var;
        this.c = j;
        this.d = j2;
        this.e = strArr;
        this.f = q8Var;
        ArrayList arrayList = v05Var.j;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i5 = 0;
        while (true) {
            z = true;
            if (i5 >= size) {
                break;
            }
            Object obj = arrayList.get(i5);
            i5++;
            wk7 wk7Var = (wk7) obj;
            if (wk7Var.b && wk7Var.j != 1) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(j81.r0(arrayList2, 10));
        int size2 = arrayList2.size();
        int i6 = 0;
        while (i6 < size2) {
            Object obj2 = arrayList2.get(i6);
            i6++;
            arrayList3.add(Long.valueOf(((wk7) obj2).e));
        }
        long[] jArrT1 = i81.t1(arrayList3);
        v05 v05Var2 = this.a;
        b15 b15Var = v05Var2.a.b;
        v45 v45Var = v05Var2.f;
        List list2 = this.b.i;
        long j6 = this.c;
        b15Var.getClass();
        v45Var.getClass();
        list2.getClass();
        List list3 = b15Var.a;
        int size3 = list3.size();
        ArrayList arrayList4 = new ArrayList(size3);
        for (int i7 = 0; i7 < size3; i7++) {
            arrayList4.add(new ArrayList());
        }
        int[] iArr = v45Var.g;
        if (iArr.length != 0 && !list2.isEmpty()) {
            int length = iArr.length;
            int i8 = 0;
            while (i8 < length) {
                int i9 = iArr[i8];
                k05 k05Var = (k05) list3.get(i9);
                boolean z3 = z;
                List list4 = list2;
                long j7 = k05Var.b;
                i8++;
                if (i8 < iArr.length) {
                    j3 = j7;
                    j4 = ((k05) list3.get(iArr[i8])).b;
                } else {
                    j3 = j7;
                    j4 = Long.MAX_VALUE;
                }
                long j8 = j4;
                for (long j9 : jArrT1) {
                    if (j9 > j3 + 150 && j9 < j8) {
                        j8 = j9;
                    }
                }
                Iterator it = list4.iterator();
                int i10 = 0;
                int i11 = 0;
                while (it.hasNext()) {
                    int i12 = i10 + 1;
                    long[] jArr = jArrT1;
                    z01 z01Var = (z01) it.next();
                    Iterator it2 = it;
                    if (z01Var.c != null) {
                        j5 = j6;
                        long j10 = z01Var.a + j5;
                        long j11 = j3 + 150;
                        if (z01Var.b + j5 <= j11 || (j8 != Long.MAX_VALUE && j10 >= j8 - 150)) {
                            z2 = z3;
                            list = list3;
                            i = length;
                            i2 = i8;
                        } else if (j10 <= j11) {
                            ((Collection) arrayList4.get(i9)).add(new j05(i9, 0, i10, false));
                            z2 = z3;
                            list = list3;
                            i = length;
                            i2 = i8;
                        } else {
                            k05 k05Var2 = (k05) list3.get(i9);
                            String str = k05Var2.a;
                            long j12 = k05Var2.b;
                            if (k05Var2.b()) {
                                List list5 = k05Var2.d;
                                if (j10 >= ((kd6) i81.R0(list5)).d + 250) {
                                    list = list3;
                                    i = length;
                                    i2 = i8;
                                    i3 = -1;
                                    if (i3 >= 0) {
                                        if (i11 < 4) {
                                            z2 = z3;
                                            ((Collection) arrayList4.get(i9)).add(new j05(i9, k05Var.a.length(), i10, z2));
                                        } else {
                                            z2 = z3;
                                        }
                                        i11++;
                                    } else {
                                        z2 = z3;
                                        ((Collection) arrayList4.get(i9)).add(new j05(i9, i3, i10, false));
                                    }
                                } else {
                                    Iterator it3 = list5.iterator();
                                    int i13 = 0;
                                    while (true) {
                                        if (!it3.hasNext()) {
                                            list = list3;
                                            i3 = ((kd6) i81.R0(list5)).a;
                                            break;
                                        }
                                        i13++;
                                        kd6 kd6Var = (kd6) it3.next();
                                        Iterator it4 = it3;
                                        list = list3;
                                        long j13 = kd6Var.d;
                                        int i14 = kd6Var.a;
                                        if (j13 > j10) {
                                            if (j10 >= kd6Var.c && j10 - r5 > (j13 - r5) * 0.6d && i13 < list5.size()) {
                                                i3 = ((kd6) list5.get(i13)).a;
                                            } else {
                                                i = length;
                                                i2 = i8;
                                                i3 = i14;
                                            }
                                        } else {
                                            it3 = it4;
                                            list3 = list;
                                        }
                                    }
                                    i = length;
                                    i2 = i8;
                                    if (i3 >= 0) {
                                    }
                                }
                            } else {
                                list = list3;
                                long j14 = v45Var.d[i9];
                                j14 = j14 == Long.MAX_VALUE ? -1L : j14;
                                int i15 = length;
                                i2 = i8;
                                long jMin = Math.min(j14 <= j12 ? j12 + 6000 : j14, j12 + 8000);
                                if (j10 >= jMin) {
                                    i = i15;
                                    i3 = -1;
                                    if (i3 >= 0) {
                                    }
                                } else {
                                    int iZ = (int) (v62.z((j10 - j12) / (jMin - j12 < 1 ? 1L : r9), 0.0d, 1.0d) * str.length());
                                    int length2 = str.length();
                                    int i16 = 0;
                                    int i17 = 0;
                                    while (i16 < length2) {
                                        if (i16 == 0 || (y76.L(str.charAt(i16 - 1)) && !y76.L(str.charAt(i16)))) {
                                            i4 = i15;
                                            if (Math.abs(i16 - iZ) < Math.abs(i17 - iZ)) {
                                                i17 = i16;
                                            }
                                        } else {
                                            i4 = i15;
                                        }
                                        i16++;
                                        i15 = i4;
                                    }
                                    i = i15;
                                    i3 = i17;
                                    if (i3 >= 0) {
                                    }
                                }
                            }
                        }
                    } else {
                        list = list3;
                        j5 = j6;
                        i = length;
                        i2 = i8;
                        z2 = z3;
                    }
                    jArrT1 = jArr;
                    it = it2;
                    i8 = i2;
                    z3 = z2;
                    i10 = i12;
                    list3 = list;
                    j6 = j5;
                    length = i;
                }
                z = z3;
                list2 = list4;
            }
        }
        this.g = arrayList4;
        this.h = this.b.m;
        this.i = new b89(0L, hk8.h(17), ax2.l0, this.a.b.l, 0L, null, 0, hk8.h(20), null, 16646105);
        this.j = r02Var.D0(16.0f);
        this.k = r02Var.D0(12.0f);
        this.l = r02Var.D0(1.0f);
        this.m = r02Var.D0(10.0f);
        this.n = new HashMap();
        this.o = new HashMap();
        b15 b15Var2 = this.a.a.b;
        b15Var2.getClass();
        List list6 = b15Var2.a;
        ps3 ps3VarQ = r55.Q(list6);
        ArrayList arrayList5 = new ArrayList();
        Iterator it5 = ps3VarQ.iterator();
        while (true) {
            os3 os3Var = (os3) it5;
            if (!os3Var.Z) {
                break;
            }
            Object next = os3Var.next();
            int iIntValue = ((Number) next).intValue();
            if (!((k05) list6.get(iIntValue)).f && !rp8.e0(((k05) list6.get(iIntValue)).a)) {
                arrayList5.add(next);
            }
        }
        ArrayList arrayList6 = new ArrayList(j81.r0(arrayList5, 10));
        int size4 = arrayList5.size();
        int i18 = 0;
        while (i18 < size4) {
            Object obj3 = arrayList5.get(i18);
            i18++;
            String lowerCase = ((k05) list6.get(((Number) obj3).intValue())).a.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            Pattern patternCompile = Pattern.compile("[^\\p{L}\\p{N} ]");
            patternCompile.getClass();
            String strReplaceAll = patternCompile.matcher(lowerCase).replaceAll("");
            strReplaceAll.getClass();
            Pattern patternCompile2 = Pattern.compile(" +");
            patternCompile2.getClass();
            String strReplaceAll2 = patternCompile2.matcher(strReplaceAll).replaceAll(" ");
            strReplaceAll2.getClass();
            arrayList6.add(rp8.D0(strReplaceAll2).toString());
        }
        ge2 ge2Var = ge2.X;
        int i19 = 0;
        for (int i20 = 6; 2 < i20; i20--) {
            HashMap map = new HashMap();
            int size5 = arrayList6.size() - i20;
            if (size5 >= 0) {
                int i21 = 0;
                while (true) {
                    List listSubList = arrayList6.subList(i21, i21 + i20);
                    if (listSubList == null || !listSubList.isEmpty()) {
                        Iterator it6 = listSubList.iterator();
                        while (it6.hasNext()) {
                            if (((String) it6.next()).length() == 0) {
                                break;
                            }
                        }
                        if (i81.x1(listSubList).size() >= 2) {
                            Object arrayList7 = map.get(listSubList);
                            if (arrayList7 == null) {
                                arrayList7 = new ArrayList();
                                map.put(listSubList, arrayList7);
                            }
                            ArrayList arrayList8 = (ArrayList) arrayList7;
                            if (arrayList8.isEmpty() || i21 - ((Number) i81.R0(arrayList8)).intValue() >= i20) {
                                arrayList8.add(Integer.valueOf(i21));
                            }
                        }
                        if (i21 != size5) {
                            break;
                        } else {
                            i21++;
                        }
                    } else {
                        if (i81.x1(listSubList).size() >= 2) {
                        }
                        if (i21 != size5) {
                        }
                    }
                }
            }
            for (Object obj4 : map.values()) {
                obj4.getClass();
                ArrayList arrayList9 = (ArrayList) obj4;
                int size6 = arrayList9.size() * i20;
                if (arrayList9.size() >= 2 && size6 > i19) {
                    ge2Var = arrayList9;
                    i19 = size6;
                }
            }
        }
        ArrayList arrayList10 = new ArrayList(j81.r0(ge2Var, 10));
        Iterator<E> it7 = ge2Var.iterator();
        while (it7.hasNext()) {
            arrayList10.add(Integer.valueOf(((Number) arrayList5.get(((Number) it7.next()).intValue())).intValue()));
        }
        this.p = i81.x1(arrayList10);
        this.q = new sw8(new x6(this, (byte) 21));
        this.r = new b89(0L, hk8.h(12), ax2.l0, this.a.b.l, hk8.g(1.2d), null, 0, hk8.h(16), null, 16645977);
        this.s = r02Var.D0(8.0f);
        this.t = r02Var.D0(6.0f);
        this.u = new HashMap();
        this.v = r02Var.D0(7.0f);
        this.w = r02Var.D0(1.0f);
        this.x = r02Var.D0(1.0f);
    }

    public final void a(n92 n92Var, long j, long j2, int i, float f, boolean z) {
        long j3;
        float[] fArr;
        float[] fArr2;
        long j4;
        int[] iArr;
        char c;
        c21 c21Var;
        float fExp;
        f01 f01Var = this;
        d01 d01VarC = f01Var.c(f, i, j, j2);
        if (d01VarC == null) {
            return;
        }
        int[] iArr2 = d01VarC.c;
        float[] fArr3 = d01VarC.e;
        float[] fArr4 = d01VarC.d;
        c79 c79Var = d01VarC.a;
        v05 v05Var = f01Var.a;
        char c2 = ' ';
        if (c79Var != null) {
            long j5 = v05Var.b.i;
            j3 = 4294967295L;
            aq8.d(n92Var, c79Var, p81.c(j5, p81.d(j5) * 0.55f), (Float.floatToRawIntBits(d01VarC.b) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L), 248);
        } else {
            j3 = 4294967295L;
        }
        long jH = z ? v05Var.c.a.h() - f01Var.c : Long.MIN_VALUE;
        c21 c21Var2 = f01Var.b;
        int iA = z ? c21Var2.a(jH) : -2;
        int length = iArr2.length;
        int i2 = 0;
        while (i2 < length) {
            c79 c79Var2 = d01VarC.f[i2];
            int i3 = iArr2[i2];
            d01 d01Var = d01VarC;
            int[] iArr3 = iArr2;
            long j6 = f01Var.d;
            if (i3 == iA) {
                fArr = fArr3;
                fArr2 = fArr4;
                long j7 = jH - ((z01) c21Var2.i.get(iA)).a;
                if (j7 < 0) {
                    j7 = 0;
                }
                float f2 = j7;
                if (!v05Var.b.j || f2 >= 700.0f) {
                    iArr = iArr3;
                    fExp = 1.0f;
                } else {
                    iArr = iArr3;
                    fExp = (((float) Math.exp((-f2) / 120.0f)) * 0.16f * ((float) Math.cos(f2 / 38.0f))) + 1.0f;
                }
                float f3 = fArr2[i2];
                long j8 = c79Var2.c;
                float f4 = (((int) (j8 >> c2)) / 2.0f) + f3;
                j4 = jH;
                float f5 = (((int) (j8 & j3)) / 2.0f) + fArr[i2];
                long jFloatToRawIntBits = (Float.floatToRawIntBits(f5) & j3) | (Float.floatToRawIntBits(f4) << c2);
                eq eqVarH0 = n92Var.H0();
                c21Var = c21Var2;
                long jF = eqVarH0.F();
                eqVarH0.z().i();
                c = c2;
                try {
                    ((n85) eqVarH0.Y).I(fExp, fExp, jFloatToRawIntBits);
                    long j9 = c79Var2.c;
                    float f6 = (f01Var.v * 2.0f) + ((int) (j9 >> c));
                    float f7 = ((f01Var.w * 2.0f) + ((int) (j9 & j3))) / 2.0f;
                    long jFloatToRawIntBits2 = (Float.floatToRawIntBits(f4 - (f6 / 2.0f)) << c) | (Float.floatToRawIntBits(f5 - f7) & j3);
                    n92.M(n92Var, p81.c(j6, 0.2f), jFloatToRawIntBits2, (Float.floatToRawIntBits(f6) << c) | (Float.floatToRawIntBits(r4) & j3), (Float.floatToRawIntBits(f7) << c) | (Float.floatToRawIntBits(f7) & j3), null, 0.0f, 240);
                    n92.M(n92Var, p81.c(j6, 0.5f), jFloatToRawIntBits2, (Float.floatToRawIntBits(f6) << c) | (Float.floatToRawIntBits(r4) & j3), (Float.floatToRawIntBits(f7) << c) | (Float.floatToRawIntBits(f7) & j3), new bq8(f01Var.x, 0.0f, 0, 0, null, 30), 0.0f, 224);
                    aq8.d(n92Var, c79Var2, f01Var.d, (Float.floatToRawIntBits(fArr2[i2]) << c) | (Float.floatToRawIntBits(fArr[i2]) & j3), 248);
                } finally {
                    wl1.t(eqVarH0, jF);
                }
            } else {
                fArr = fArr3;
                fArr2 = fArr4;
                j4 = jH;
                iArr = iArr3;
                c = c2;
                c21Var = c21Var2;
                aq8.d(n92Var, c79Var2, p81.c(j6, 0.85f), (Float.floatToRawIntBits(fArr2[i2]) << c) | (Float.floatToRawIntBits(fArr[i2]) & j3), 248);
            }
            i2++;
            f01Var = this;
            d01VarC = d01Var;
            fArr3 = fArr;
            fArr4 = fArr2;
            iArr2 = iArr;
            c21Var2 = c21Var;
            jH = j4;
            c2 = c;
        }
    }

    public final void b(n92 n92Var, int i, c79 c79Var, boolean z) {
        float f;
        long j;
        float f2;
        float[] fArr;
        float[] fArr2;
        float f3;
        v05 v05Var;
        int i2;
        c21 c21Var;
        float fExp;
        c79Var.getClass();
        boolean zContains = this.p.contains(Integer.valueOf(i));
        float f4 = this.w;
        float f5 = this.v;
        v05 v05Var2 = this.a;
        char c = ' ';
        if (zContains) {
            c79 c79Var2 = (c79) this.q.getValue();
            long j2 = c79Var2.c;
            j = 4294967295L;
            float f6 = (2.0f * f4) + ((int) (j2 & 4294967295L));
            float f7 = ((int) (c79Var.c >> 32)) - ((2.0f * f5) + ((int) (j2 >> 32)));
            if (f7 < 0.0f) {
                f7 = 0.0f;
            }
            long j3 = v05Var2.b.i;
            long jC = p81.c(j3, p81.d(j3) * 0.12f);
            long jFloatToRawIntBits = Float.floatToRawIntBits(f7);
            float f8 = this.l;
            f2 = 2.0f;
            f = f4;
            long jFloatToRawIntBits2 = (Float.floatToRawIntBits(r8) << 32) | (Float.floatToRawIntBits(f6) & 4294967295L);
            float f9 = f6 / 2.0f;
            n92.M(n92Var, jC, (jFloatToRawIntBits << 32) | (Float.floatToRawIntBits(f8) & 4294967295L), jFloatToRawIntBits2, (Float.floatToRawIntBits(f9) << 32) | (Float.floatToRawIntBits(f9) & 4294967295L), null, 0.0f, 240);
            long j4 = v05Var2.b.i;
            aq8.d(n92Var, c79Var2, p81.c(j4, p81.d(j4) * 0.7f), (Float.floatToRawIntBits(f7 + f5) << 32) | (Float.floatToRawIntBits(f8 + f) & 4294967295L), 248);
        } else {
            f = f4;
            j = 4294967295L;
            f2 = 2.0f;
        }
        e01 e01VarD = d(i, c79Var);
        if (e01VarD == null) {
            return;
        }
        float[] fArr3 = e01VarD.c;
        float[] fArr4 = e01VarD.b;
        List list = (List) this.g.get(i);
        long jH = z ? v05Var2.c.a.h() - this.c : 0L;
        c21 c21Var2 = this.b;
        int iA = z ? c21Var2.a(jH) : -2;
        int size = list.size();
        int i3 = 0;
        while (i3 < size) {
            boolean z2 = z && ((j05) list.get(i3)).d == iA;
            char c2 = c;
            c79 c79Var3 = e01VarD.d[i3];
            List list2 = list;
            e01 e01Var = e01VarD;
            long jC2 = this.d;
            if (z2) {
                fArr = fArr3;
                fArr2 = fArr4;
                long j5 = jH - ((z01) c21Var2.i.get(iA)).a;
                if (j5 < 0) {
                    j5 = 0;
                }
                float f10 = j5;
                if (!v05Var2.b.j || f10 >= 700.0f) {
                    c21Var = c21Var2;
                    fExp = 1.0f;
                } else {
                    c21Var = c21Var2;
                    fExp = (((float) Math.exp((-f10) / 120.0f)) * 0.16f * ((float) Math.cos(f10 / 38.0f))) + 1.0f;
                }
                float f11 = fArr2[i3];
                long j6 = c79Var3.c;
                float f12 = (((int) (j6 >> c2)) / f2) + f11;
                float f13 = (((int) (j6 & j)) / f2) + fArr[i3];
                long jFloatToRawIntBits3 = (Float.floatToRawIntBits(f12) << c2) | (Float.floatToRawIntBits(f13) & j);
                eq eqVarH0 = n92Var.H0();
                f3 = f5;
                v05Var = v05Var2;
                long jF = eqVarH0.F();
                eqVarH0.z().i();
                i2 = i3;
                try {
                    ((n85) eqVarH0.Y).I(fExp, fExp, jFloatToRawIntBits3);
                    long j7 = c79Var3.c;
                    float f14 = (f2 * f3) + ((int) (j7 >> c2));
                    float f15 = ((f2 * f) + ((int) (j7 & j))) / f2;
                    long jFloatToRawIntBits4 = (Float.floatToRawIntBits(f12 - (f14 / f2)) << c2) | (Float.floatToRawIntBits(f13 - f15) & j);
                    n92.M(n92Var, p81.c(jC2, 0.2f), jFloatToRawIntBits4, (Float.floatToRawIntBits(f14) << c2) | (Float.floatToRawIntBits(r7) & j), (Float.floatToRawIntBits(f15) << c2) | (Float.floatToRawIntBits(f15) & j), null, 0.0f, 240);
                    n92.M(n92Var, p81.c(jC2, 0.5f), jFloatToRawIntBits4, (Float.floatToRawIntBits(f14) << c2) | (Float.floatToRawIntBits(r7) & j), (Float.floatToRawIntBits(f15) << c2) | (Float.floatToRawIntBits(f15) & j), new bq8(this.x, 0.0f, 0, 0, null, 30), 0.0f, 224);
                    aq8.d(n92Var, c79Var3, this.d, (Float.floatToRawIntBits(fArr2[i2]) << c2) | (Float.floatToRawIntBits(fArr[i2]) & j), 248);
                } finally {
                    wl1.t(eqVarH0, jF);
                }
            } else {
                fArr = fArr3;
                fArr2 = fArr4;
                f3 = f5;
                v05Var = v05Var2;
                i2 = i3;
                c21Var = c21Var2;
                if (z) {
                    jC2 = p81.c(jC2, 0.72f);
                }
                aq8.d(n92Var, c79Var3, jC2, (Float.floatToRawIntBits(fArr2[i2]) << c2) | (Float.floatToRawIntBits(fArr[i2]) & j), 248);
            }
            i3 = i2 + 1;
            c = c2;
            e01VarD = e01Var;
            list = list2;
            fArr3 = fArr;
            fArr4 = fArr2;
            c21Var2 = c21Var;
            f5 = f3;
            v05Var2 = v05Var;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x00b2 A[EDGE_INSN: B:139:0x00b2->B:38:0x00b2 BREAK  A[LOOP:0: B:7:0x0046->B:36:0x00ab], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x00ab A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00fb A[LOOP:1: B:57:0x00f9->B:58:0x00fb, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0135  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final d01 c(float f, int i, long j, long j2) {
        int i2;
        String str;
        String str2;
        int size;
        int i3;
        c79[] c79VarArr;
        float[] fArr;
        Object obj;
        d01 d01Var;
        boolean z;
        String str3 = j + ":" + j2 + ":" + ((int) f);
        HashMap map = this.u;
        if (map.containsKey(str3)) {
            return (d01) map.get(str3);
        }
        long j3 = this.c;
        long j4 = j - j3;
        long j5 = j2 - j3;
        ArrayList arrayList = new ArrayList();
        Iterator it = this.b.i.iterator();
        int i4 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = 1;
                break;
            }
            int i5 = i4 + 1;
            i2 = 1;
            z01 z01Var = (z01) it.next();
            py0 py0Var = z01Var.c;
            long j6 = z01Var.b;
            if (py0Var != null) {
                long j7 = z01Var.a;
                if (j7 >= j5) {
                    break;
                }
                boolean z2 = j7 >= j4 || j6 > j4 + 1500;
                if (j6 > j5) {
                    long j8 = j5 - j7;
                    if (j8 < 2500 && j8 < j6 - j5) {
                        z = true;
                    }
                    if (z2 && j6 > j4 && !z) {
                        arrayList.add(Integer.valueOf(i4));
                    }
                    if (arrayList.size() < 24) {
                        break;
                    }
                }
                z = false;
                if (z2) {
                    arrayList.add(Integer.valueOf(i4));
                }
                if (arrayList.size() < 24) {
                }
            }
            i4 = i5;
        }
        if (arrayList.isEmpty()) {
            d01Var = null;
        } else {
            String[] strArr = this.e;
            if (i != 0) {
                str2 = strArr[i];
            } else {
                long j9 = j2 - j;
                if (j9 >= 16000) {
                    str2 = strArr[3];
                } else if (j9 >= 8000) {
                    str2 = strArr[0];
                } else {
                    str = null;
                    v05 v05Var = this.a;
                    c79 c79VarA = str == null ? l79.a(v05Var.d, str, this.r, 0L, 1020) : null;
                    size = arrayList.size();
                    c79[] c79VarArr2 = new c79[size];
                    for (i3 = 0; i3 < size; i3++) {
                        Object obj2 = arrayList.get(i3);
                        obj2.getClass();
                        c79VarArr2[i3] = e(this.h[((Number) obj2).intValue()]);
                    }
                    float[] fArr2 = new float[arrayList.size()];
                    float[] fArr3 = new float[arrayList.size()];
                    float f2 = c79VarA == null ? ((int) (c79VarA.c & 4294967295L)) + this.t : 0.0f;
                    if (size != 0) {
                        ju1.p();
                        return null;
                    }
                    int i6 = (int) (c79VarArr2[0].c & 4294967295L);
                    int i7 = size - 1;
                    if (i2 <= i7) {
                        int i8 = 1;
                        while (true) {
                            c79VarArr = c79VarArr2;
                            fArr = fArr2;
                            int i9 = (int) (c79VarArr2[i8].c & 4294967295L);
                            if (i6 < i9) {
                                i6 = i9;
                            }
                            if (i8 == i7) {
                                break;
                            }
                            i8++;
                            fArr2 = fArr;
                            c79VarArr2 = c79VarArr;
                        }
                    } else {
                        c79VarArr = c79VarArr2;
                        fArr = fArr2;
                    }
                    float f3 = this.s;
                    float f4 = i6 + f3;
                    int[] iArr = new int[arrayList.size()];
                    int size2 = arrayList.size();
                    int i10 = 0;
                    int i11 = 0;
                    float f5 = 0.0f;
                    while (i10 < size2) {
                        float f6 = f4;
                        float f7 = f3;
                        int i12 = (int) (c79VarArr[i10].c >> 32);
                        if (f5 > 0.0f && i12 + f5 > f) {
                            i11++;
                            f5 = 0.0f;
                        }
                        fArr[i10] = f5;
                        iArr[i10] = i11;
                        f5 += i12 + this.j;
                        i10++;
                        f4 = f6;
                        f3 = f7;
                    }
                    float f8 = f4;
                    float f9 = f3;
                    ArrayList arrayList2 = v05Var.j;
                    int size3 = arrayList2.size();
                    int i13 = 0;
                    while (true) {
                        if (i13 >= size3) {
                            obj = null;
                            break;
                        }
                        obj = arrayList2.get(i13);
                        i13++;
                        if (!((wk7) obj).b) {
                            break;
                        }
                    }
                    wk7 wk7Var = (wk7) obj;
                    k39 k39Var = wk7Var != null ? new k39(wk7Var.g) : null;
                    float f10 = (k39Var != null && k39Var.a == 3) ? 0.5f : ((k39Var != null && k39Var.a == 6) || (k39Var != null && k39Var.a == 2)) ? 1.0f : 0.0f;
                    if (i11 >= 0) {
                        int i14 = 0;
                        while (true) {
                            ps3 ps3VarQ = r55.Q(arrayList);
                            ArrayList arrayList3 = new ArrayList();
                            Iterator it2 = ps3VarQ.iterator();
                            while (true) {
                                os3 os3Var = (os3) it2;
                                if (!os3Var.Z) {
                                    break;
                                }
                                Object next = os3Var.next();
                                if (iArr[((Number) next).intValue()] == i14) {
                                    arrayList3.add(next);
                                }
                            }
                            Iterator it3 = arrayList3.iterator();
                            if (!it3.hasNext()) {
                                ju1.p();
                                return null;
                            }
                            int[] iArr2 = iArr;
                            float fMax = fArr[((Number) it3.next()).intValue()] + ((int) (c79VarArr[r9].c >> 32));
                            while (it3.hasNext()) {
                                fMax = Math.max(fMax, fArr[((Number) it3.next()).intValue()] + ((int) (c79VarArr[r8].c >> 32)));
                            }
                            int i15 = 0;
                            for (int size4 = arrayList3.size(); i15 < size4; size4 = size4) {
                                Object obj3 = arrayList3.get(i15);
                                i15++;
                                int iIntValue = ((Number) obj3).intValue();
                                fArr[iIntValue] = wl1.b(f, fMax, f10, fArr[iIntValue]);
                                fArr3[iIntValue] = (i14 * f8) + f2;
                            }
                            if (i14 == i11) {
                                break;
                            }
                            i14++;
                            iArr = iArr2;
                        }
                    }
                    d01Var = new d01(c79VarA, c79VarA != null ? f10 * (f - ((int) (c79VarA.c >> 32))) : 0.0f, i81.r1(arrayList), fArr, fArr3, c79VarArr, (int) ((((i11 + 1) * f8) + f2) - f9));
                }
            }
            str = str2;
            v05 v05Var2 = this.a;
            if (str == null) {
            }
            size = arrayList.size();
            c79[] c79VarArr22 = new c79[size];
            while (i3 < size) {
            }
            float[] fArr22 = new float[arrayList.size()];
            float[] fArr32 = new float[arrayList.size()];
            if (c79VarA == null) {
            }
            if (size != 0) {
            }
        }
        map.put(str3, d01Var);
        return d01Var;
    }

    public final e01 d(int i, c79 c79Var) {
        boolean z;
        float f;
        List list = (List) i81.M0(i, this.g);
        if (list == null || list.isEmpty()) {
            return null;
        }
        Integer numValueOf = Integer.valueOf(i);
        HashMap map = this.o;
        e01 e01Var = (e01) map.get(numValueOf);
        if (e01Var != null && e01Var.a == c79Var) {
            return e01Var;
        }
        int size = list.size();
        float[] fArr = new float[size];
        float[] fArr2 = new float[size];
        c79[] c79VarArr = new c79[size];
        for (int i2 = 0; i2 < size; i2++) {
            c79VarArr[i2] = e(this.h[((j05) list.get(i2)).d]);
        }
        b79 b79Var = c79Var.a;
        oo5 oo5Var = c79Var.b;
        boolean z2 = b79Var.a.Y.length() > 0 && c79Var.j(0) == bg7.Y;
        int i3 = oo5Var.f - 1;
        int length = c79Var.a.a.Y.length();
        int i4 = 0;
        int i5 = -1;
        float f2 = 0.0f;
        while (i4 < size) {
            j05 j05Var = (j05) list.get(i4);
            List list2 = list;
            int i6 = j05Var.b;
            boolean z3 = j05Var.c;
            int iB = v62.B(i6, 0, length);
            int iD = (z3 || iB >= length) ? i3 : oo5Var.d(iB);
            if (z3) {
                float f3 = this.k;
                if (z2) {
                    z = z2;
                    f = (c79Var.g(iD) - f3) - ((int) (c79VarArr[i4].c >> 32));
                } else {
                    z = z2;
                    f = c79Var.h(iD) + f3;
                }
            } else {
                z = z2;
                f = c79Var.f(iB, true) - (z ? (int) (c79VarArr[i4].c >> 32) : 0.0f);
            }
            if (!z && iD == i5) {
                float f4 = f2 + this.j;
                if (f < f4) {
                    f = f4;
                }
            }
            if (f < 0.0f) {
                f = 0.0f;
            }
            fArr[i4] = f;
            fArr2[i4] = oo5Var.f(iD) + this.l;
            f2 = f + ((int) (c79VarArr[i4].c >> 32));
            i4++;
            i5 = iD;
            list = list2;
            z2 = z;
        }
        e01 e01Var2 = new e01(c79Var, fArr, fArr2, c79VarArr);
        map.put(Integer.valueOf(i), e01Var2);
        return e01Var2;
    }

    public final c79 e(String str) {
        HashMap map = this.n;
        Object objA = map.get(str);
        if (objA == null) {
            objA = l79.a(this.a.d, str, this.i, 0L, 1020);
            map.put(str, objA);
        }
        return (c79) objA;
    }
}
