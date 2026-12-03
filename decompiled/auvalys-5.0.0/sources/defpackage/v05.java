package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class v05 {
    public final float A;
    public final float B;
    public final float C;
    public final b89 D;
    public final e86 E;
    public final b89 F;
    public final b89 G;
    public final b89 H;
    public final e86 I;
    public final e86 J;
    public final e86 K;
    public final e86 L;
    public boolean M;
    public boolean N;
    public int[] O;
    public int[] P;
    public int Q;
    public final b86 R;
    public int S;
    public final b86 T;
    public int U;
    public final j12 V;
    public long W;
    public final c86 X;
    public long Y;
    public final HashMap Z;
    public final rc8 a;
    public final q15 b;
    public final u45 c;
    public final l79 d;
    public final boolean e;
    public final v45 f;
    public final List g;
    public final boolean h;
    public final boolean i;
    public final ArrayList j;
    public final int[] k;
    public final float l;
    public final float m;
    public final int n;
    public final gq7 o;
    public final du8 p;
    public final float q;
    public final int r;
    public final int s;
    public final float t;
    public final float u;
    public final int v;
    public final int w;
    public final int x;
    public final float y;
    public final float z;

    /* JADX WARN: Removed duplicated region for block: B:146:0x01ca A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01fa A[LOOP:3: B:94:0x01f4->B:96:0x01fa, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public v05(rc8 rc8Var, q15 q15Var, u45 u45Var, l79 l79Var, r02 r02Var, boolean z) {
        int i;
        boolean z2;
        int i2;
        int i3;
        Iterator it;
        Object obj;
        Long lValueOf;
        q15 q15Var2 = q15Var;
        rc8Var.getClass();
        q15Var2.getClass();
        u45Var.getClass();
        l79Var.getClass();
        r02Var.getClass();
        this.a = rc8Var;
        this.b = q15Var2;
        this.c = u45Var;
        this.d = l79Var;
        this.e = z;
        v45 v45Var = rc8Var.c;
        this.f = v45Var;
        b15 b15Var = rc8Var.b;
        List<k05> list = b15Var.a;
        this.g = list;
        su8 su8Var = b15Var.b;
        su8 su8Var2 = su8.Z;
        this.h = su8Var != su8Var2;
        this.i = su8Var == su8.Y;
        v45Var.getClass();
        boolean z3 = q15Var2.o;
        int iOrdinal = q15Var2.a.ordinal();
        if (iOrdinal == 0) {
            i = 5;
        } else if (iOrdinal == 1) {
            i = 3;
        } else {
            if (iOrdinal != 2) {
                k91.d();
                throw null;
            }
            i = 6;
        }
        if (!q15Var2.b || list.isEmpty()) {
            z2 = false;
        } else {
            for (k05 k05Var : list) {
                if (!k05Var.f && !rp8.e0(k05Var.a) && k05Var.e != null) {
                    z2 = true;
                    break;
                }
            }
            z2 = false;
        }
        ArrayList arrayList = new ArrayList();
        boolean z4 = v45Var.a.b != su8Var2;
        int size = list.size();
        int i4 = -1;
        int i5 = 0;
        int i6 = 0;
        while (i5 < size) {
            k05 k05Var2 = (k05) list.get(i5);
            boolean z5 = k05Var2.f;
            long j = k05Var2.b;
            boolean z6 = z3;
            if (z5 || rp8.e0(k05Var2.a)) {
                i2 = i5;
            } else if (!z4 || (!(q15Var2.d || z6) || j < 0)) {
                i2 = i5;
                ArrayList arrayList2 = new ArrayList();
                for (i3 = i2 + 1; i3 < list.size() && ((k05) list.get(i3)).f; i3++) {
                    if (rp8.e0(((k05) list.get(i3)).a)) {
                        arrayList2.add(Integer.valueOf(i3));
                    }
                }
                arrayList.add(new wk7(i6, false, i2, i81.r1(arrayList2), 0L, 0L, v62.y(i, k05Var2, z2), 0, 0, 896));
                it = arrayList2.iterator();
                it.getClass();
                i6++;
                while (it.hasNext()) {
                    Object next = it.next();
                    next.getClass();
                    int i7 = i2;
                    i2 = i7;
                    arrayList.add(new wk7(i6, false, ((Number) next).intValue(), new int[0], 0L, 0L, v62.y(i, k05Var2, z2), i7, 0, 512));
                    i6++;
                }
                i4 = i2;
            } else {
                if (i4 < 0) {
                    lValueOf = 0L;
                } else {
                    k05 k05Var3 = (k05) list.get(i4);
                    if (k05Var3.b()) {
                        lValueOf = Long.valueOf(k05Var3.c);
                    } else {
                        Iterator it2 = v62.n0(i4 + 1, i5).iterator();
                        while (true) {
                            os3 os3Var = (os3) it2;
                            Iterator it3 = it2;
                            if (!os3Var.Z) {
                                obj = null;
                                break;
                            }
                            Object next2 = os3Var.next();
                            int iIntValue = ((Number) next2).intValue();
                            if (!((k05) list.get(iIntValue)).f && rp8.e0(((k05) list.get(iIntValue)).a) && ((k05) list.get(iIntValue)).b >= 0) {
                                obj = next2;
                                break;
                            }
                            it2 = it3;
                        }
                        Integer num = (Integer) obj;
                        lValueOf = num != null ? Long.valueOf(((k05) list.get(num.intValue())).b) : null;
                    }
                }
                if (lValueOf != null && j - lValueOf.longValue() > 4000) {
                    i2 = i5;
                    int i8 = i6 + 1;
                    arrayList.add(new wk7(i6, true, i2, new int[0], lValueOf.longValue(), j - 650, v62.y(i, k05Var2, z2), 0, i4 < 0 ? 1 : 0, 384));
                    i6 = i8;
                }
                ArrayList arrayList22 = new ArrayList();
                while (i3 < list.size()) {
                    if (rp8.e0(((k05) list.get(i3)).a)) {
                    }
                }
                arrayList.add(new wk7(i6, false, i2, i81.r1(arrayList22), 0L, 0L, v62.y(i, k05Var2, z2), 0, 0, 896));
                it = arrayList22.iterator();
                it.getClass();
                i6++;
                while (it.hasNext()) {
                }
                i4 = i2;
            }
            i5 = i2 + 1;
            q15Var2 = q15Var;
            z3 = z6;
        }
        boolean z7 = z3;
        if (z4 && z7 && i4 >= 0) {
            k05 k05Var4 = (k05) list.get(i4);
            arrayList.add(new wk7(i6, true, i4, new int[0], k05Var4.b() ? k05Var4.c : v45Var.e[i4], 2305843009213693951L, v62.y(i, k05Var4, z2), 0, 2, 384));
        }
        this.j = arrayList;
        int size2 = this.g.size();
        int[] iArr = new int[size2];
        for (int i9 = 0; i9 < size2; i9++) {
            iArr[i9] = -1;
        }
        ArrayList arrayList3 = this.j;
        int size3 = arrayList3.size();
        int i10 = 0;
        int i11 = 0;
        while (i11 < size3) {
            Object obj2 = arrayList3.get(i11);
            i11++;
            int i12 = i10 + 1;
            if (i10 < 0) {
                r55.l0();
                throw null;
            }
            wk7 wk7Var = (wk7) obj2;
            if (!wk7Var.b) {
                iArr[wk7Var.c] = i10;
            }
            i10 = i12;
        }
        this.k = iArr;
        this.l = r02Var.D0(14.0f);
        this.m = r02Var.D0(7.0f);
        this.n = k75.m0(r02Var.D0(2.0f));
        this.o = new gq7();
        this.p = new du8(r02Var.D0(14.0f));
        this.q = r02Var.D0(this.b.a == o79.Y ? 24.0f : 20.0f);
        this.r = k75.m0(r02Var.D0(10.0f));
        this.s = k75.m0(r02Var.D0(6.0f));
        this.t = r02Var.D0(12.0f);
        this.u = r02Var.D0(9.0f);
        this.v = k75.m0(r02Var.D0(44.0f));
        this.w = k75.m0(r02Var.D0(2.0f));
        this.x = k75.m0(r02Var.D0(4.0f));
        this.y = r02Var.D0(68.0f);
        this.z = r02Var.D0(100.0f);
        this.A = r02Var.D0(150.0f);
        this.B = r02Var.D0(0.8f);
        this.C = r02Var.D0(18.0f);
        xi4.a(0.5f);
        aj4 aj4Var = new aj4(0.5f, 17, 0);
        xi4.a(1.0f);
        aj4 aj4Var2 = new aj4(1.0f, 16, 0);
        q15 q15Var3 = this.b;
        aw2 aw2Var = q15Var3.l;
        long jM = hk8.m(4294967296L, q15Var3.g * 36.0f);
        ax2 ax2Var = ax2.l0;
        long jG = hk8.g(-0.3d);
        q15 q15Var4 = this.b;
        b89 b89Var = new b89(0L, jM, ax2Var, aw2Var, jG, null, 0, hk8.m(4294967296L, (36.0f * q15Var4.g * 1.25f * q15Var4.h) + q15Var4.n), this.b.n > 0.0f ? aj4Var2 : aj4Var, 15597401);
        this.D = b89Var;
        this.E = n62.N(null);
        long jM2 = hk8.m(4294967296L, this.b.g * 25.199999f);
        q15 q15Var5 = this.b;
        this.F = b89.a(b89Var, 0L, jM2, ax2.k0, new ww2(1), null, null, 0L, null, 0, hk8.m(4294967296L, q15Var5.g * 25.199999f * 1.25f * q15Var5.h), aj4Var, 0, 15597553);
        aw2 aw2Var2 = this.b.l;
        long jH = hk8.h(18);
        ax2 ax2Var2 = ax2.i0;
        this.G = new b89(0L, jH, ax2Var2, aw2Var2, 0L, null, 0, hk8.h(20), null, 16646105);
        this.H = new b89(0L, hk8.h(16), ax2Var2, this.b.l, 0L, null, 0, hk8.h(20), null, 16646105);
        this.I = n62.N(null);
        this.J = n62.N(this.a.h);
        this.K = n62.N(ge2.X);
        this.L = n62.N(Boolean.FALSE);
        this.O = new int[this.j.size()];
        this.P = new int[this.j.size()];
        this.R = new b86(0);
        this.S = -2;
        this.T = new b86(0);
        this.U = 1;
        this.V = o98.b(new u05(this, (byte) 0));
        this.X = new c86(0L);
        this.Z = new HashMap();
    }

    public static final float c(List list, float f, k05 k05Var, c79 c79Var, v05 v05Var, int i) {
        String str = k05Var.a;
        if (i == r55.R(list)) {
            return f;
        }
        int iB = v62.B(((kd6) list.get(i)).b, 0, str.length());
        while (iB > ((kd6) list.get(i)).a && y76.L(str.charAt(iB - 1))) {
            iB--;
        }
        return n72.h(c79Var, iB, v05Var.l) + v05Var.m;
    }

    public final void a(long j, boolean z) {
        if (this.h) {
            boolean z2 = this.i;
            long j2 = (z2 ? 250L : 0L) + j;
            v45 v45Var = this.f;
            int iC = v45Var.c(j2);
            int i = this.S;
            if (i == -2 || z) {
                int iJ = j(j);
                Integer numValueOf = Integer.valueOf(iJ);
                if (iJ < 0) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    iC = numValueOf.intValue();
                }
                this.S = iC;
            } else if (i >= 0) {
                long j3 = v45Var.d[i];
                if (j3 == Long.MAX_VALUE) {
                    j3 = -1;
                }
                if (!z2 ? j < v45Var.e[i] : j3 < 0 || j2 < j3) {
                    int iJ2 = j(j);
                    int i2 = i + 1;
                    List list = this.g;
                    int size = list.size();
                    while (true) {
                        if (i2 >= size) {
                            i2 = -1;
                            break;
                        } else if (!((k05) list.get(i2)).f && !rp8.e0(((k05) list.get(i2)).a) && ((k05) list.get(i2)).b >= 0) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                    if (iJ2 <= i) {
                        iJ2 = i2 >= 0 ? i2 : i;
                    }
                    this.S = iJ2;
                } else if (!v45Var.b(i, j) && iC > i) {
                    this.S = iC;
                }
            } else if (iC >= 0) {
                this.S = iC;
            }
            int i3 = this.S;
            if (i3 != i && i >= -1) {
                this.U = i3 >= i ? 1 : -1;
            }
            ArrayList arrayList = this.j;
            if (!arrayList.isEmpty() && i3 >= 0) {
                int i4 = this.k[i3];
                i = i4 >= 0 ? i4 : 0;
                int i5 = i + 1;
                if (z2 && i5 < arrayList.size() && ((wk7) arrayList.get(i5)).b && j >= ((wk7) arrayList.get(i5)).e && j < ((wk7) arrayList.get(i5)).f) {
                    i = i5;
                }
            }
            this.T.i(i);
        }
    }

    public final float b(wk7 wk7Var, yk7 yk7Var, long j) {
        float f;
        v05 v05Var = this;
        int i = wk7Var.c;
        yk7Var.getClass();
        c79 c79Var = yk7Var.b;
        if (c79Var != null) {
            int i2 = c79Var.b.f;
            int i3 = 0;
            float fH = 0.0f;
            while (true) {
                f = v05Var.l;
                if (i3 >= i2) {
                    break;
                }
                fH += (c79Var.h(i3) - c79Var.g(i3)) + f;
                i3++;
            }
            k05 k05Var = (k05) v05Var.g.get(i);
            if (!k05Var.b() || !tt3.o0(yk7Var.g, k05Var.a)) {
                return v05Var.f.d(i, j) * fH;
            }
            List list = k05Var.d;
            if (j > ((kd6) i81.J0(list)).c) {
                if (j < ((kd6) i81.R0(list)).d) {
                    int size = list.size();
                    int i4 = 0;
                    while (i4 < size) {
                        kd6 kd6Var = (kd6) list.get(i4);
                        long j2 = kd6Var.c;
                        float f2 = v05Var.m;
                        if (j < j2) {
                            int i5 = i4 - 1;
                            float fC = c(list, fH, k05Var, c79Var, v05Var, i5);
                            float fH2 = i4 == 0 ? 0.0f : n72.h(c79Var, ((kd6) list.get(i4)).a, f) + f2;
                            long j3 = ((kd6) list.get(i5)).d;
                            float f3 = j - j3;
                            long j4 = kd6Var.c - j3;
                            if (j4 < 1) {
                                j4 = 1;
                            }
                            return v62.A(wl1.b(fH2, fC, v62.A(f3 / j4, 0.0f, 1.0f), fC), 0.0f, fH);
                        }
                        long j5 = kd6Var.d;
                        if (j < j5) {
                            float f4 = j - j2;
                            long j6 = j5 - j2;
                            if (j6 < 1) {
                                j6 = 1;
                            }
                            float fA = v62.A(f4 / j6, 0.0f, 1.0f);
                            float fH3 = i4 == 0 ? 0.0f : n72.h(c79Var, ((kd6) list.get(i4)).a, f) + f2;
                            float f5 = fH;
                            return v62.A(wl1.b(c(list, f5, k05Var, c79Var, this, i4), fH3, fA, fH3), 0.0f, f5);
                        }
                        v05Var = this;
                        i4++;
                    }
                }
                return fH;
            }
        }
        return 0.0f;
    }

    public final le7 d(float f) {
        int iM0;
        if (!this.e || !this.b.c || f < (this.B * 0.05f) / 0.8f || (iM0 = k75.m0(f * 2.0f)) <= 0) {
            return null;
        }
        Integer numValueOf = Integer.valueOf(iM0);
        HashMap map = this.Z;
        Object gd0Var = map.get(numValueOf);
        if (gd0Var == null) {
            float f2 = iM0 / 2.0f;
            gd0Var = new gd0(null, f2, f2, 3);
            map.put(numValueOf, gd0Var);
        }
        return (le7) gd0Var;
    }

    public final boolean e(long j) {
        gq7 gq7Var = this.o;
        if ((gq7Var.g != null || gq7Var.f < 0 || j - gq7Var.h >= 1000000000) && !this.N) {
            return !this.h && j - this.W < 1200000000;
        }
        return true;
    }

    public final boolean f() {
        return ((Boolean) this.L.getValue()).booleanValue();
    }

    public final float g() {
        int[] iArr = this.O;
        iArr.getClass();
        Integer numValueOf = iArr.length == 0 ? null : Integer.valueOf(iArr[iArr.length - 1]);
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
        int[] iArr2 = this.P;
        iArr2.getClass();
        return (iIntValue + ((iArr2.length != 0 ? Integer.valueOf(iArr2[iArr2.length - 1]) : null) != null ? r2.intValue() : 0)) - this.z;
    }

    public final float h() {
        int[] iArr = this.O;
        iArr.getClass();
        float fIntValue = (((iArr.length == 0 ? null : Integer.valueOf(iArr[0])) != null ? r0.intValue() : 0) - this.Q) + this.A;
        float fG = g();
        return fIntValue > fG ? fG : fIntValue;
    }

    public final List i() {
        return (List) this.K.getValue();
    }

    public final int j(long j) {
        v45 v45Var = this.f;
        int iC = v45Var.c(j);
        if (iC < 0) {
            return -1;
        }
        if (this.i) {
            if (j < v45Var.e[iC]) {
                return iC;
            }
            return -1;
        }
        int i = 0;
        while (iC >= 0 && i < 6) {
            k05 k05Var = (k05) this.g.get(iC);
            if (!k05Var.f && !rp8.e0(k05Var.a)) {
                i++;
                if (v45Var.b(iC, j)) {
                    return iC;
                }
            }
            iC--;
        }
        return -1;
    }

    public final void k(boolean z) {
        this.L.setValue(Boolean.valueOf(z));
    }

    public final float l() {
        if (this.j.isEmpty() || this.Q == 0) {
            return 0.0f;
        }
        return this.O[v62.B(this.T.h(), 0, r55.R(r0))] - (this.Q * 0.32f);
    }
}
