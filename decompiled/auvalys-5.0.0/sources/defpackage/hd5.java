package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.Pair;
import android.view.accessibility.CaptioningManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.TreeMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hd5 {
    public final gd5 a;
    public final Object b;
    public final in7[] c;
    public boolean d;
    public boolean e;
    public boolean f;
    public id5 g;
    public boolean h;
    public final boolean[] i;
    public final ha0[] j;
    public final ty1 k;
    public final hg5 l;
    public hd5 m;
    public tc9 n;
    public cd9 o;
    public long p;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [h31] */
    public hd5(ha0[] ha0VarArr, long j, ty1 ty1Var, be beVar, hg5 hg5Var, id5 id5Var, cd9 cd9Var) {
        this.j = ha0VarArr;
        this.p = j;
        this.k = ty1Var;
        this.l = hg5Var;
        tf5 tf5Var = id5Var.a;
        Object obj = tf5Var.a;
        this.b = obj;
        this.g = id5Var;
        this.n = tc9.d;
        this.o = cd9Var;
        this.c = new in7[ha0VarArr.length];
        this.i = new boolean[ha0VarArr.length];
        long j2 = id5Var.b;
        long j3 = id5Var.e;
        boolean z = id5Var.g;
        hg5Var.getClass();
        int i = rm6.n;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        tf5 tf5VarA = tf5Var.a(pair.second);
        gg5 gg5Var = (gg5) hg5Var.d.get(obj2);
        gg5Var.getClass();
        hg5Var.g.add(gg5Var);
        fg5 fg5Var = (fg5) hg5Var.f.get(gg5Var);
        if (fg5Var != null) {
            fg5Var.a.e(fg5Var.b);
        }
        gg5Var.c.add(tf5VarA);
        x65 x65VarB = gg5Var.a.b(tf5VarA, beVar, j2);
        hg5Var.c.put(x65VarB, gg5Var);
        hg5Var.c();
        this.a = j3 != -9223372036854775807L ? new h31(x65VarB, !z, 0L, j3, 0) : x65VarB;
    }

    public final long a(cd9 cd9Var, long j, boolean z, boolean[] zArr) {
        boolean[] zArr2;
        ha0[] ha0VarArr;
        boolean[] zArr3;
        in7[] in7VarArr;
        rl2[] rl2VarArr = (rl2[]) cd9Var.h0;
        int i = 0;
        while (true) {
            int i2 = cd9Var.Y;
            zArr2 = this.i;
            boolean z2 = true;
            if (i >= i2) {
                break;
            }
            if (z || !cd9Var.o(this.o, i)) {
                z2 = false;
            }
            zArr2[i] = z2;
            i++;
        }
        int i3 = 0;
        while (true) {
            ha0VarArr = this.j;
            int length = ha0VarArr.length;
            zArr3 = zArr2;
            in7VarArr = this.c;
            if (i3 >= length) {
                break;
            }
            if (ha0VarArr[i3].Y == -2) {
                in7VarArr[i3] = null;
            }
            i3++;
            zArr2 = zArr3;
        }
        b();
        this.o = cd9Var;
        c();
        long jB = this.a.b(rl2VarArr, zArr3, in7VarArr, zArr, j);
        for (int i4 = 0; i4 < ha0VarArr.length; i4++) {
            if (ha0VarArr[i4].Y == -2 && this.o.p(i4)) {
                in7VarArr[i4] = new ww1();
            }
        }
        this.f = false;
        for (int i5 = 0; i5 < in7VarArr.length; i5++) {
            if (in7VarArr[i5] != null) {
                w02.L(cd9Var.p(i5));
                if (ha0VarArr[i5].Y != -2) {
                    this.f = true;
                }
            } else {
                w02.L(rl2VarArr[i5] == null);
            }
        }
        return jB;
    }

    public final void b() {
        if (this.m != null) {
            return;
        }
        int i = 0;
        while (true) {
            cd9 cd9Var = this.o;
            if (i >= cd9Var.Y) {
                return;
            }
            boolean zP = cd9Var.p(i);
            rl2 rl2Var = ((rl2[]) this.o.h0)[i];
            if (zP && rl2Var != null) {
                rl2Var.f();
            }
            i++;
        }
    }

    public final void c() {
        if (this.m != null) {
            return;
        }
        int i = 0;
        while (true) {
            cd9 cd9Var = this.o;
            if (i >= cd9Var.Y) {
                return;
            }
            boolean zP = cd9Var.p(i);
            rl2 rl2Var = ((rl2[]) this.o.h0)[i];
            if (zP && rl2Var != null) {
                rl2Var.d();
            }
            i++;
        }
    }

    public final long d() {
        if (!this.e) {
            return this.g.b;
        }
        long jN = this.f ? this.a.n() : Long.MIN_VALUE;
        return jN == Long.MIN_VALUE ? this.g.f : jN;
    }

    public final long e() {
        return this.g.b + this.p;
    }

    public final void f(float f, la9 la9Var, boolean z) {
        this.e = true;
        this.n = this.a.l();
        cd9 cd9VarJ = j(f, la9Var, z);
        id5 id5Var = this.g;
        long jMax = id5Var.b;
        long j = id5Var.f;
        if (j != -9223372036854775807L && jMax >= j) {
            jMax = Math.max(0L, j - 1);
        }
        long jA = a(cd9VarJ, jMax, false, new boolean[this.j.length]);
        long j2 = this.p;
        id5 id5Var2 = this.g;
        this.p = (id5Var2.b - jA) + j2;
        this.g = id5Var2.b(jA, id5Var2.c);
    }

    public final boolean g() {
        if (this.e) {
            return !this.f || this.a.n() == Long.MIN_VALUE;
        }
        return false;
    }

    public final boolean h() {
        if (this.e) {
            return g() || d() - this.g.b >= -9223372036854775807L;
        }
        return false;
    }

    public final void i() {
        b();
        gd5 gd5Var = this.a;
        try {
            boolean z = gd5Var instanceof h31;
            hg5 hg5Var = this.l;
            if (z) {
                hg5Var.f(((h31) gd5Var).X);
            } else {
                hg5Var.f(gd5Var);
            }
        } catch (RuntimeException e) {
            r55.N("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x02f9  */
    /* JADX WARN: Type inference failed for: r12v0, types: [int[], java.lang.Cloneable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final cd9 j(float f, la9 la9Var, boolean z) {
        final oy1 oy1Var;
        String str;
        int[] iArr;
        tc9[] tc9VarArr;
        int[][][] iArr2;
        int[] iArr3;
        tc9[] tc9VarArr2;
        jd7 jd7VarN;
        ma maVar;
        int i;
        int[] iArr4;
        String languageTag;
        Pair pairN;
        CaptioningManager captioningManager;
        Locale locale;
        final boolean z2;
        Context context;
        int[] iArr5;
        final ty1 ty1Var = this.k;
        ha0[] ha0VarArr = this.j;
        tc9 tc9Var = this.n;
        ty1Var.getClass();
        int i2 = 1;
        int[] iArr6 = new int[ha0VarArr.length + 1];
        int length = ha0VarArr.length + 1;
        sc9[][] sc9VarArr = new sc9[length][];
        int[][][] iArr7 = new int[ha0VarArr.length + 1][][];
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = tc9Var.a;
            sc9VarArr[i3] = new sc9[i4];
            iArr7[i3] = new int[i4][];
        }
        int length2 = ha0VarArr.length;
        final ?? r12 = new int[length2];
        for (int i5 = 0; i5 < length2; i5++) {
            r12[i5] = ha0VarArr[i5].E();
        }
        int i6 = 0;
        while (i6 < tc9Var.a) {
            sc9 sc9VarA = tc9Var.a(i6);
            int i7 = sc9VarA.c == 5 ? i2 : 0;
            int length3 = ha0VarArr.length;
            int i8 = i2;
            int i9 = 0;
            int i10 = 0;
            while (i10 < ha0VarArr.length) {
                ha0 ha0Var = ha0VarArr[i10];
                tc9 tc9Var2 = tc9Var;
                int[] iArr8 = iArr6;
                int i11 = i2;
                int iMax = 0;
                for (int i12 = 0; i12 < sc9VarA.a; i12++) {
                    iMax = Math.max(iMax, ha0Var.D(sc9VarA.d[i12]) & 7);
                }
                int i13 = iArr8[i10] == 0 ? i11 : 0;
                if (iMax > i9 || (iMax == i9 && i7 != 0 && i8 == 0 && i13 != 0)) {
                    i9 = iMax;
                    i8 = i13;
                    length3 = i10;
                }
                i10++;
                i2 = i11;
                tc9Var = tc9Var2;
                iArr6 = iArr8;
            }
            tc9 tc9Var3 = tc9Var;
            int[] iArr9 = iArr6;
            int i14 = i2;
            if (length3 == ha0VarArr.length) {
                iArr5 = new int[sc9VarA.a];
            } else {
                ha0 ha0Var2 = ha0VarArr[length3];
                int[] iArr10 = new int[sc9VarA.a];
                for (int i15 = 0; i15 < sc9VarA.a; i15++) {
                    iArr10[i15] = ha0Var2.D(sc9VarA.d[i15]);
                }
                iArr5 = iArr10;
            }
            int i16 = iArr9[length3];
            sc9VarArr[length3][i16] = sc9VarA;
            iArr7[length3][i16] = iArr5;
            iArr9[length3] = i16 + 1;
            i6++;
            i2 = i14;
            tc9Var = tc9Var3;
            iArr6 = iArr9;
        }
        int[] iArr11 = iArr6;
        int i17 = i2;
        tc9[] tc9VarArr3 = new tc9[ha0VarArr.length];
        String[] strArr = new String[ha0VarArr.length];
        int[] iArr12 = new int[ha0VarArr.length];
        for (int i18 = 0; i18 < ha0VarArr.length; i18++) {
            int i19 = iArr11[i18];
            tc9VarArr3[i18] = new tc9((sc9[]) ao9.N(i19, sc9VarArr[i18]));
            iArr7[i18] = (int[][]) ao9.N(i19, iArr7[i18]);
            strArr[i18] = ha0VarArr[i18].i();
            iArr12[i18] = ha0VarArr[i18].Y;
        }
        int[] iArr13 = iArr12;
        j65 j65Var = new j65(iArr13, tc9VarArr3, r12, iArr7, new tc9((sc9[]) ao9.N(iArr11[ha0VarArr.length], sc9VarArr[ha0VarArr.length])));
        synchronized (ty1Var.c) {
            ty1Var.g = Thread.currentThread();
            oy1Var = ty1Var.f;
        }
        Boolean boolValueOf = ty1Var.j;
        if (boolValueOf == null && (context = ty1Var.d) != null) {
            boolValueOf = Boolean.valueOf(ao9.H(context));
            ty1Var.j = boolValueOf;
        }
        if (oy1Var.A0 && Build.VERSION.SDK_INT >= 32 && ty1Var.h == null) {
            ty1Var.h = new eq2(ty1Var.d, new x0((Object) ty1Var, (byte) 21), boolValueOf);
        }
        int i20 = j65Var.a;
        ql2[] ql2VarArr = new ql2[i20];
        ty1.c(j65Var, oy1Var, ql2VarArr);
        ty1.a(j65Var, oy1Var, ql2VarArr);
        ty1.b(j65Var, oy1Var, ql2VarArr);
        Context context2 = ty1Var.d;
        int i21 = j65Var.a;
        Pair pairE = ty1.e(ql2VarArr, i17);
        if (pairE == null) {
            int i22 = 0;
            while (true) {
                if (i22 >= i21) {
                    z2 = false;
                    break;
                }
                if (2 == iArr13[i22] && tc9VarArr3[i22].a > 0) {
                    z2 = true;
                    break;
                }
                i22++;
            }
            pairE = ty1.n(1, j65Var, iArr7, new qy1() { // from class: jy1
                @Override // defpackage.qy1
                public final jd7 c(int i23, sc9 sc9Var, int[] iArr14) {
                    ty1 ty1Var2 = ty1Var;
                    ty1Var2.getClass();
                    oy1 oy1Var2 = oy1Var;
                    gy1 gy1Var = new gy1(ty1Var2, oy1Var2);
                    int i24 = r12[i23];
                    cm3 cm3VarJ = fm3.j();
                    for (int i25 = 0; i25 < sc9Var.a; i25++) {
                        cm3VarJ.c(new ky1(i23, sc9Var, i25, oy1Var2, iArr14[i25], z2, gy1Var, i24));
                    }
                    return cm3VarJ.f();
                }
            }, new tg((byte) 8));
            if (pairE != null) {
                ql2VarArr[((Integer) pairE.second).intValue()] = (ql2) pairE.first;
            }
        }
        if (pairE == null) {
            str = null;
        } else {
            ql2 ql2Var = (ql2) pairE.first;
            str = ql2Var.a.d[ql2Var.b[0]].d;
        }
        Pair pairE2 = ty1.e(ql2VarArr, 2);
        Pair pairE3 = ty1.e(ql2VarArr, 4);
        if (pairE2 == null && pairE3 == null) {
            Pair pairN2 = oy1Var.w.a == 2 ? null : ty1.n(2, j65Var, iArr7, new iy1(oy1Var, str, (Cloneable) r12, (!oy1Var.k || context2 == null) ? null : ao9.s(context2)), new tg((byte) 7));
            Pair pairN3 = ((oy1Var.E || pairN2 == null) && oy1Var.w.a != 2) ? ty1.n(4, j65Var, iArr7, new hy1(oy1Var), new tg((byte) 6)) : null;
            if (pairN3 != null) {
                ql2VarArr[((Integer) pairN3.second).intValue()] = (ql2) pairN3.first;
            } else if (pairN2 != null) {
                ql2VarArr[((Integer) pairN2.second).intValue()] = (ql2) pairN2.first;
            }
        }
        if (ty1.e(ql2VarArr, 3) == null) {
            if (oy1Var.w.a == 2) {
                pairN = null;
            } else {
                if (!oy1Var.B || context2 == null || (captioningManager = (CaptioningManager) context2.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
                    languageTag = null;
                } else {
                    String str2 = ao9.a;
                    languageTag = locale.toLanguageTag();
                }
                pairN = ty1.n(3, j65Var, iArr7, new oo1(oy1Var, str, languageTag), new tg((byte) 9));
            }
            if (pairN != null) {
                ql2VarArr[((Integer) pairN.second).intValue()] = (ql2) pairN.first;
            }
        }
        int iC = ha0.c(0, 0, 0, 0);
        if (oy1Var.w.a == 2) {
            iArr = iArr13;
            tc9VarArr = tc9VarArr3;
            iArr2 = iArr7;
        } else {
            int i23 = qm3.Z;
            pm3 pm3Var = new pm3(4);
            int i24 = 0;
            while (i24 < i20) {
                ql2 ql2Var2 = ql2VarArr[i24];
                if (ql2Var2 != null) {
                    sc9 sc9Var = ql2Var2.a;
                    if (oy1Var.E0.get(i24)) {
                        iArr3 = iArr13;
                    } else {
                        iArr3 = iArr13;
                        if (!oy1Var.I.contains(Integer.valueOf(sc9Var.c))) {
                            pm3Var.f(sc9Var.b);
                            int i25 = 0;
                            while (true) {
                                int[] iArr14 = ql2Var2.b;
                                tc9VarArr2 = tc9VarArr3;
                                if (i25 < iArr14.length) {
                                    String str3 = sc9Var.d[iArr14[i25]].m;
                                    if (str3 != null) {
                                        pm3Var.c(str3);
                                    }
                                    i25++;
                                    tc9VarArr3 = tc9VarArr2;
                                }
                            }
                        }
                    }
                    tc9VarArr2 = tc9VarArr3;
                }
                i24++;
                iArr13 = iArr3;
                tc9VarArr3 = tc9VarArr2;
            }
            iArr = iArr13;
            tc9VarArr = tc9VarArr3;
            qm3 qm3VarH = pm3Var.h();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int i26 = 0;
            while (i26 < i21) {
                if (iArr[i26] == 5) {
                    tc9 tc9Var4 = tc9VarArr[i26];
                    int i27 = 0;
                    while (i27 < tc9Var4.a) {
                        sc9 sc9VarA2 = tc9Var4.a(i27);
                        arrayList.add(sc9VarA2);
                        int i28 = i26;
                        int[] iArr15 = (int[]) iArr7[i26][i27].clone();
                        tc9 tc9Var5 = tc9Var4;
                        int[][][] iArr16 = iArr7;
                        for (int i29 = 0; i29 < iArr15.length; i29++) {
                            String str4 = sc9VarA2.d[i29].m;
                            if (str4 != null && !qm3VarH.contains(str4)) {
                                iArr15[i29] = iC;
                            }
                        }
                        arrayList2.add(iArr15);
                        i27++;
                        tc9Var4 = tc9Var5;
                        i26 = i28;
                        iArr7 = iArr16;
                    }
                }
                i26++;
                iArr7 = iArr7;
            }
            iArr2 = iArr7;
            int size = arrayList.size();
            sc9[] sc9VarArr2 = new sc9[size];
            w02.L(arrayList.size() == size);
            arrayList.toArray(sc9VarArr2);
            tc9 tc9Var6 = new tc9(sc9VarArr2);
            int size2 = arrayList2.size();
            int[][] iArr17 = new int[size2][];
            w02.L(arrayList2.size() == size2);
            arrayList2.toArray(iArr17);
            for (int i30 = 0; i30 < i21; i30++) {
                if (iArr[i30] == 5) {
                    ql2 ql2VarM = ty1.m(tc9Var6, iArr17, oy1Var);
                    ql2VarArr[i30] = ql2VarM;
                    if (ql2VarM == null) {
                        break;
                    }
                    int iIndexOf = tc9Var6.b.indexOf(ql2VarM.a);
                    if (iIndexOf < 0) {
                        iIndexOf = -1;
                    }
                    Arrays.fill(iArr17[iIndexOf], iC);
                }
            }
        }
        for (int i31 = 0; i31 < i21; i31++) {
            int i32 = iArr[i31];
            if (i32 != 2 && i32 != 1) {
                if (i32 != 3 && i32 != 4) {
                    if (i32 != 5 && ql2VarArr[i31] == null) {
                        ql2VarArr[i31] = ty1.m(tc9VarArr[i31], iArr2[i31], oy1Var);
                    }
                }
            }
        }
        ty1.c(j65Var, oy1Var, ql2VarArr);
        ty1.a(j65Var, oy1Var, ql2VarArr);
        ty1.b(j65Var, oy1Var, ql2VarArr);
        n69 n69Var = ty1Var.e;
        ty1Var.b.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (ql2 ql2Var3 : ql2VarArr) {
            if (ql2Var3 == null || ql2Var3.b.length <= 1) {
                arrayList3.add(null);
            } else {
                cm3 cm3VarJ = fm3.j();
                cm3VarJ.c(new la(0L, 0L));
                arrayList3.add(cm3VarJ);
            }
        }
        int length4 = ql2VarArr.length;
        long[][] jArr = new long[length4][];
        for (int i33 = 0; i33 < ql2VarArr.length; i33++) {
            ql2 ql2Var4 = ql2VarArr[i33];
            if (ql2Var4 == null) {
                jArr[i33] = new long[0];
            } else {
                int[] iArr18 = ql2Var4.b;
                jArr[i33] = new long[iArr18.length];
                for (int i34 = 0; i34 < iArr18.length; i34++) {
                    long j = ql2Var4.a.d[iArr18[i34]].j;
                    long[] jArr2 = jArr[i33];
                    if (j == -1) {
                        j = 0;
                    }
                    jArr2[i34] = j;
                }
                Arrays.sort(jArr[i33]);
            }
        }
        int[] iArr19 = new int[length4];
        long[] jArr3 = new long[length4];
        for (int i35 = 0; i35 < length4; i35++) {
            long[] jArr4 = jArr[i35];
            jArr3[i35] = jArr4.length == 0 ? 0L : jArr4[0];
        }
        ma.m(arrayList3, jArr3);
        dt1.J(2, "expectedValuesPerKey");
        TreeMap treeMap = new TreeMap(ls5.Y);
        ap5 ap5Var = new ap5();
        dt1.J(2, "expectedValuesPerKey");
        bp5 bp5Var = new bp5(treeMap);
        bp5Var.k0 = ap5Var;
        int i36 = 0;
        while (i36 < length4) {
            long[] jArr5 = jArr[i36];
            if (jArr5.length <= 1) {
                i = length4;
                iArr4 = iArr19;
            } else {
                int length5 = jArr5.length;
                double[] dArr = new double[length5];
                int i37 = 0;
                while (true) {
                    long[] jArr6 = jArr[i36];
                    i = length4;
                    double dLog = 0.0d;
                    if (i37 >= jArr6.length) {
                        break;
                    }
                    int[] iArr20 = iArr19;
                    long j2 = jArr6[i37];
                    if (j2 != -1) {
                        dLog = Math.log(j2);
                    }
                    dArr[i37] = dLog;
                    i37++;
                    length4 = i;
                    iArr19 = iArr20;
                }
                iArr4 = iArr19;
                int i38 = length5 - 1;
                double d = dArr[i38] - dArr[0];
                int i39 = 0;
                while (i39 < i38) {
                    double d2 = dArr[i39];
                    i39++;
                    bp5Var.o(Double.valueOf(d == 0.0d ? 1.0d : (((d2 + dArr[i39]) * 0.5d) - dArr[0]) / d), Integer.valueOf(i36));
                    d = d;
                }
            }
            i36++;
            length4 = i;
            iArr19 = iArr4;
        }
        int[] iArr21 = iArr19;
        Collection r2Var = bp5Var.Z;
        if (r2Var == null) {
            r2Var = new r2(bp5Var, (byte) 1);
            bp5Var.Z = r2Var;
        }
        fm3 fm3VarK = fm3.k(r2Var);
        for (int i40 = 0; i40 < fm3VarK.size(); i40++) {
            int iIntValue = ((Integer) fm3VarK.get(i40)).intValue();
            int i41 = iArr21[iIntValue] + 1;
            iArr21[iIntValue] = i41;
            jArr3[iIntValue] = jArr[iIntValue][i41];
            ma.m(arrayList3, jArr3);
        }
        for (int i42 = 0; i42 < ql2VarArr.length; i42++) {
            if (arrayList3.get(i42) != null) {
                jArr3[i42] = jArr3[i42] * 2;
            }
        }
        ma.m(arrayList3, jArr3);
        cm3 cm3VarJ2 = fm3.j();
        for (int i43 = 0; i43 < arrayList3.size(); i43++) {
            cm3 cm3Var = (cm3) arrayList3.get(i43);
            cm3VarJ2.c(cm3Var == null ? jd7.i0 : cm3Var.f());
        }
        jd7 jd7VarF = cm3VarJ2.f();
        rl2[] rl2VarArr = new rl2[ql2VarArr.length];
        for (int i44 = 0; i44 < ql2VarArr.length; i44++) {
            ql2 ql2Var5 = ql2VarArr[i44];
            if (ql2Var5 != null) {
                int[] iArr22 = ql2Var5.b;
                if (iArr22.length != 0) {
                    int length6 = iArr22.length;
                    sc9 sc9Var2 = ql2Var5.a;
                    if (length6 == 1) {
                        maVar = new ma(sc9Var2, new int[]{iArr22[0]}, (byte) 1);
                    } else {
                        fm3 fm3Var = (fm3) jd7VarF.get(i44);
                        ma maVar2 = new ma(sc9Var2, iArr22, (byte) 0);
                        fm3.k(fm3Var);
                        maVar = maVar2;
                    }
                    rl2VarArr[i44] = maVar;
                }
            }
        }
        qe7[] qe7VarArr = new qe7[i20];
        for (int i45 = 0; i45 < i20; i45++) {
            qe7VarArr[i45] = (oy1Var.E0.get(i45) || oy1Var.I.contains(Integer.valueOf(j65Var.b[i45])) || (j65Var.b[i45] != -2 && rl2VarArr[i45] == null)) ? null : qe7.c;
        }
        if (oy1Var.w.a != 0) {
            int i46 = 0;
            int i47 = 0;
            int i48 = -1;
            while (true) {
                if (i46 < j65Var.a) {
                    int i49 = j65Var.b[i46];
                    rl2 rl2Var = rl2VarArr[i46];
                    if (i49 != 1 && rl2Var != null) {
                        break;
                    }
                    if (i49 == 1 && rl2Var != null && rl2Var.length() == 1) {
                        int iIndexOf2 = j65Var.c[i46].b.indexOf(rl2Var.a());
                        if (iIndexOf2 < 0) {
                            iIndexOf2 = -1;
                        }
                        if (ty1.l(oy1Var, iArr2[i46][iIndexOf2][rl2Var.e(0)], rl2Var.h())) {
                            i47++;
                            i48 = i46;
                        }
                    }
                    i46++;
                } else if (i47 == 1) {
                    int i50 = oy1Var.w.b ? 1 : 2;
                    qe7 qe7Var = qe7VarArr[i48];
                    qe7VarArr[i48] = new qe7(i50, qe7Var != null && qe7Var.b);
                }
            }
        }
        Pair pairCreate = Pair.create(qe7VarArr, rl2VarArr);
        rl2[] rl2VarArr2 = (rl2[]) pairCreate.second;
        int length7 = rl2VarArr2.length;
        List[] listArr = new List[length7];
        for (int i51 = 0; i51 < rl2VarArr2.length; i51++) {
            rl2 rl2Var2 = rl2VarArr2[i51];
            if (rl2Var2 != null) {
                jd7VarN = fm3.n(rl2Var2);
            } else {
                xt2 xt2Var = fm3.Y;
                jd7VarN = jd7.i0;
            }
            listArr[i51] = jd7VarN;
        }
        cm3 cm3Var2 = new cm3(4);
        int i52 = 0;
        while (true) {
            int i53 = j65Var.a;
            tc9[] tc9VarArr4 = j65Var.c;
            if (i52 >= i53) {
                break;
            }
            tc9 tc9Var7 = tc9VarArr4[i52];
            int i54 = 0;
            while (i54 < tc9Var7.a) {
                sc9 sc9VarA3 = tc9Var7.a(i54);
                int i55 = tc9VarArr4[i52].a(i54).a;
                int[] iArr23 = new int[i55];
                int i56 = 0;
                int i57 = 0;
                while (i56 < i55) {
                    List[] listArr2 = listArr;
                    if ((j65Var.e[i52][i54][i56] & 7) == 4) {
                        iArr23[i57] = i56;
                        i57++;
                    }
                    i56++;
                    listArr = listArr2;
                }
                List[] listArr3 = listArr;
                int[] iArrCopyOf = Arrays.copyOf(iArr23, i57);
                int i58 = i52;
                int iMin = 16;
                String str5 = null;
                int i59 = 0;
                boolean z3 = false;
                int i60 = 0;
                while (i59 < iArrCopyOf.length) {
                    String str6 = tc9VarArr4[i58].a(i54).d[iArrCopyOf[i59]].o;
                    int i61 = i60 + 1;
                    if (i60 == 0) {
                        str5 = str6;
                    } else {
                        z3 = (!Objects.equals(str5, str6)) | z3;
                    }
                    iMin = Math.min(iMin, j65Var.e[i58][i54][i59] & 24);
                    i59++;
                    i60 = i61;
                }
                if (z3) {
                    iMin = Math.min(iMin, j65Var.d[i58]);
                }
                boolean z4 = iMin != 0;
                int i62 = sc9VarA3.a;
                int[] iArr24 = new int[i62];
                boolean[] zArr = new boolean[i62];
                int i63 = 0;
                while (i63 < sc9VarA3.a) {
                    iArr24[i63] = j65Var.e[i58][i54][i63] & 7;
                    int i64 = 0;
                    boolean z5 = false;
                    while (i64 < length7) {
                        List list = listArr3[i64];
                        int i65 = length7;
                        tc9 tc9Var8 = tc9Var7;
                        int i66 = 0;
                        while (true) {
                            if (i66 < list.size()) {
                                rl2 rl2Var3 = (rl2) list.get(i66);
                                int i67 = i66;
                                if (rl2Var3.a().equals(sc9VarA3) && rl2Var3.l(i63) != -1) {
                                    z5 = true;
                                    break;
                                }
                                i66 = i67 + 1;
                            }
                        }
                        i64++;
                        length7 = i65;
                        tc9Var7 = tc9Var8;
                    }
                    zArr[i63] = z5;
                    i63++;
                    tc9Var7 = tc9Var7;
                }
                cm3Var2.c(new hd9(sc9VarA3, z4, iArr24, zArr));
                i54++;
                listArr = listArr3;
                i52 = i58;
                length7 = length7;
                tc9Var7 = tc9Var7;
            }
            i52++;
        }
        tc9 tc9Var9 = j65Var.f;
        for (int i68 = 0; i68 < tc9Var9.a; i68++) {
            sc9 sc9VarA4 = tc9Var9.a(i68);
            int[] iArr25 = new int[sc9VarA4.a];
            Arrays.fill(iArr25, 0);
            cm3Var2.c(new hd9(sc9VarA4, false, iArr25, new boolean[sc9VarA4.a]));
        }
        cd9 cd9Var = new cd9((qe7[]) pairCreate.first, (rl2[]) pairCreate.second, new id9(cm3Var2.f()), j65Var);
        for (int i69 = 0; i69 < cd9Var.Y; i69++) {
            boolean zP = cd9Var.p(i69);
            rl2[] rl2VarArr3 = (rl2[]) cd9Var.h0;
            if (zP) {
                w02.L(rl2VarArr3[i69] != null || this.j[i69].Y == -2);
            } else {
                w02.L(rl2VarArr3[i69] == null);
            }
        }
        for (rl2 rl2Var4 : (rl2[]) cd9Var.h0) {
            if (rl2Var4 != null) {
                rl2Var4.i(f);
                rl2Var4.b(z);
            }
        }
        return cd9Var;
    }

    public final void k() {
        gd5 gd5Var = this.a;
        if (gd5Var instanceof h31) {
            long j = this.g.e;
            if (j == -9223372036854775807L) {
                j = Long.MIN_VALUE;
            }
            h31 h31Var = (h31) gd5Var;
            h31Var.j0 = 0L;
            h31Var.k0 = j;
        }
    }
}
