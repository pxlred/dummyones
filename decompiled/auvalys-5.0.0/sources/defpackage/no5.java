package defpackage;

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class no5 implements wi0 {
    public final x94 a;
    public boolean b;
    public final yp5 c;
    public final zp5 d;
    public final wp5 e;
    public final yp5 f;
    public float g;
    public int h;
    public boolean i;
    public int j;
    public int[] k;
    public int[] l;
    public int[] m;
    public int[] n;
    public int[] o;
    public int[] p;
    public int[] q;
    public int[] r;
    public boolean s;
    public int t;

    public no5(x94 x94Var, v40 v40Var) {
        this.a = x94Var;
        yp5 yp5Var = ls3.a;
        this.c = new yp5();
        this.d = new zp5();
        int i = fs3.a;
        this.e = new wp5();
        this.f = new yp5();
        this.h = -1;
        Integer num = 1;
        int iMax = Math.max(1, num.intValue());
        this.j = iMax;
        int[] iArr = new int[iMax];
        for (int i2 = 0; i2 < iMax; i2++) {
            iArr[i2] = Integer.MAX_VALUE;
        }
        this.k = iArr;
        int i3 = this.j;
        int[] iArr2 = new int[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            iArr2[i4] = Integer.MIN_VALUE;
        }
        this.l = iArr2;
        int i5 = this.j;
        this.m = new int[i5];
        this.n = new int[i5];
        this.o = new int[i5];
        this.p = new int[i5];
        this.q = new int[i5];
        this.r = new int[i5];
    }

    @Override // defpackage.wi0
    public final void a() {
        this.b = true;
    }

    @Override // defpackage.wi0
    public final int[] b() {
        return this.l;
    }

    @Override // defpackage.wi0
    public final int[] c() {
        return this.k;
    }

    @Override // defpackage.wi0
    public final boolean d() {
        g();
        int length = this.k.length;
        for (int i = 0; i < length; i++) {
            if (this.k[i] == Integer.MAX_VALUE || this.l[i] == Integer.MIN_VALUE) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.wi0
    public final void e() {
        Integer num = 1;
        int iMax = Math.max(1, num.intValue());
        this.j = iMax;
        int[] iArr = this.k;
        if (iArr.length != iMax) {
            int[] iArr2 = new int[iMax];
            for (int i = 0; i < iMax; i++) {
                iArr2[i] = Integer.MAX_VALUE;
            }
            this.k = iArr2;
            int[] iArr3 = new int[iMax];
            for (int i2 = 0; i2 < iMax; i2++) {
                iArr3[i2] = Integer.MIN_VALUE;
            }
            this.l = iArr3;
            this.m = new int[iMax];
            this.n = new int[iMax];
            this.o = new int[iMax];
            this.p = new int[iMax];
            this.q = new int[iMax];
            this.r = new int[iMax];
        } else {
            Arrays.fill(iArr, 0, iArr.length, Integer.MAX_VALUE);
            int[] iArr4 = this.l;
            Arrays.fill(iArr4, 0, iArr4.length, Integer.MIN_VALUE);
            int[] iArr5 = this.m;
            Arrays.fill(iArr5, 0, iArr5.length, 0);
            int[] iArr6 = this.n;
            Arrays.fill(iArr6, 0, iArr6.length, 0);
        }
        this.s = false;
        this.e.a();
        this.f.c();
        yp5 yp5Var = this.c;
        long[] jArr = yp5Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            long j = jArr[i3];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i4 = 8 - ((~(i3 - length)) >>> 31);
                for (int i5 = 0; i5 < i4; i5++) {
                    if ((255 & j) < 128) {
                        int i6 = (i3 << 3) + i5;
                        int i7 = yp5Var.b[i6];
                        List list = (List) yp5Var.c[i6];
                        int size = list.size();
                        for (int i8 = 0; i8 < size; i8++) {
                            ((wa4) list.get(i8)).cancel();
                        }
                        yp5Var.h(i6);
                    }
                    j >>= 8;
                }
                if (i4 != 8) {
                    return;
                }
            }
            if (i3 == length) {
                return;
            } else {
                i3++;
            }
        }
    }

    public final int f(xi0 xi0Var, int i, boolean z, int i2) {
        List list;
        List list2;
        yp5 yp5Var = this.f;
        if (yp5Var.a(i2)) {
            Object objB = yp5Var.b(i2);
            objB.getClass();
            return ((cj0) objB).b;
        }
        yp5 yp5Var2 = this.c;
        int i3 = 0;
        if (yp5Var2.a(i2)) {
            if (!z || (list2 = (List) yp5Var2.b(i2)) == null) {
                return -1;
            }
            int size = list2.size();
            while (i3 < size) {
                ((wa4) list2.get(i3)).a();
                i3++;
            }
            return -1;
        }
        yp5Var2.i(i2, xi0Var.p(i2, new ey3(this, xi0Var, i, i2)));
        if (!z || (list = (List) yp5Var2.b(i2)) == null) {
            return -1;
        }
        int size2 = list.size();
        while (i3 < size2) {
            ((wa4) list.get(i3)).a();
            i3++;
        }
        return -1;
    }

    public final void g() {
        Integer num = 1;
        if (this.j != Math.max(1, num.intValue())) {
            e();
            this.s = true;
        }
    }

    public final void h(xi0 xi0Var, int i, int i2, int i3) {
        int i4;
        no5 no5Var;
        yp5 yp5Var = this.f;
        cj0 cj0Var = (cj0) yp5Var.b(i2);
        zh0 zh0Var = cj0.c;
        if (cj0Var != null) {
            cj0Var.b = i3;
            cj0Var.a = zh0Var;
        } else {
            cj0Var = new cj0();
            cj0Var.a = zh0Var;
            cj0Var.b = i3;
        }
        yp5Var.i(i2, cj0Var);
        if (i2 > this.l[i]) {
            n(xi0Var, i, i2, i3);
        } else if (i2 < this.k[i]) {
            o(xi0Var, i, i2, i3);
        }
        yc7 yc7Var = new yc7();
        yc7Var.X = -1;
        if (Math.signum(this.g) <= 0.0f) {
            while (true) {
                int iA0 = l80.a0(this.n);
                yc7Var.X = iA0;
                if (iA0 != -1 && this.n[iA0] > 0) {
                    int i5 = this.l[iA0] + 1;
                    int iU = xi0Var.u(i5);
                    if (iU != -1 && iU < this.t) {
                        i4 = i5;
                        break;
                    }
                    this.n[yc7Var.X] = 0;
                } else {
                    break;
                }
            }
            i4 = -1;
        } else {
            while (true) {
                int iA02 = l80.a0(this.m);
                yc7Var.X = iA02;
                if (iA02 == -1) {
                    break;
                }
                int[] iArr = this.m;
                if (iArr[iA02] <= 0) {
                    break;
                }
                int i6 = this.k[iA02];
                if (i6 > 0) {
                    int i7 = i6 - 1;
                    if (xi0Var.u(i7) != -1) {
                        i4 = i7;
                        break;
                    }
                    this.m[yc7Var.X] = 0;
                } else {
                    iArr[iA02] = 0;
                }
            }
            i4 = -1;
        }
        if (i4 >= 0) {
            no5Var = this;
            no5Var.c.i(i4, xi0Var.p(i4, new h12((byte) 2, i4, no5Var, xi0Var, yc7Var)));
        } else {
            no5Var = this;
        }
        no5Var.m();
    }

    public final void i(xi0 xi0Var, int i, float f, boolean z) {
        boolean z2 = Math.signum(f) == Math.signum(this.g);
        if (z) {
            xi0Var.C(this.p);
            xi0Var.w(this.r);
            int length = this.k.length;
            for (int i2 = 0; i2 < length; i2++) {
                int i3 = i - this.r[i2];
                if (!z2 || this.s) {
                    this.l[i2] = this.p[i2];
                    this.n[i2] = i3;
                } else {
                    int[] iArr = this.n;
                    int iM0 = k75.m0(Math.abs(f)) + iArr[i2];
                    if (iM0 <= i3) {
                        i3 = iM0;
                    }
                    iArr[i2] = i3;
                }
            }
            while (true) {
                int iA0 = l80.a0(this.n);
                if (iA0 == -1 || this.n[iA0] <= 0) {
                    return;
                }
                int iU = xi0Var.u(this.l[iA0]);
                if (iU == -1 || iU >= this.t - 1) {
                    this.n[iA0] = 0;
                } else {
                    int i4 = this.l[iA0] + 1;
                    int iF = f(xi0Var, iA0, i4 == this.p[iA0] + 1 && f != 0.0f && Math.abs(f) >= ((float) this.r[iA0]), i4);
                    if (iF == -1) {
                        return;
                    } else {
                        n(xi0Var, iA0, i4, iF);
                    }
                }
            }
        } else {
            xi0Var.m(this.o);
            xi0Var.E(this.q);
            int length2 = this.k.length;
            for (int i5 = 0; i5 < length2; i5++) {
                int i6 = i - this.q[i5];
                if (!z2 || this.s) {
                    this.m[i5] = i6;
                    this.k[i5] = this.o[i5];
                } else {
                    int[] iArr2 = this.m;
                    int iM02 = k75.m0(Math.abs(f)) + iArr2[i5];
                    if (iM02 <= i6) {
                        i6 = iM02;
                    }
                    iArr2[i5] = i6;
                }
            }
            while (true) {
                int iA02 = l80.a0(this.m);
                if (iA02 == -1) {
                    return;
                }
                int[] iArr3 = this.m;
                if (iArr3[iA02] <= 0) {
                    return;
                }
                int i7 = this.k[iA02];
                if (i7 <= 0) {
                    iArr3[iA02] = 0;
                } else {
                    int i8 = i7 - 1;
                    int iF2 = f(xi0Var, iA02, i8 == this.o[iA02] - 1 && f != 0.0f && Math.abs(f) >= ((float) this.q[iA02]), i8);
                    if (iF2 == -1) {
                        return;
                    } else {
                        o(xi0Var, iA02, i8, iF2);
                    }
                }
            }
        }
    }

    public final void j(xi0 xi0Var, float f) {
        g();
        m();
        boolean zD = xi0Var.d();
        x94 x94Var = this.a;
        if (zD) {
            int iJ = xi0Var.j();
            r02 r02VarA = xi0Var.a();
            int iL = r02VarA != null ? x94Var.l(r02VarA, iJ) : 0;
            this.t = xi0Var.o();
            int iO = xi0Var.o();
            yp5 yp5Var = this.f;
            if (f <= 0.0f) {
                xi0Var.m(this.o);
                xi0Var.E(this.q);
                int length = this.k.length;
                for (int i = 0; i < length; i++) {
                    this.m[i] = iL - this.q[i];
                    this.k[i] = this.o[i];
                }
                while (true) {
                    int iA0 = l80.a0(this.m);
                    if (iA0 == -1) {
                        break;
                    }
                    int[] iArr = this.m;
                    if (iArr[iA0] <= 0) {
                        break;
                    }
                    int i2 = this.k[iA0] - 1;
                    if (i2 == -1) {
                        iArr[iA0] = 0;
                    } else if (yp5Var.a(i2)) {
                        Object objB = yp5Var.b(i2);
                        objB.getClass();
                        o(xi0Var, iA0, i2, ((cj0) objB).b);
                    } else {
                        this.m[iA0] = 0;
                    }
                }
                l(0, rt.U0(this.k) - 1);
            } else {
                xi0Var.C(this.p);
                xi0Var.w(this.r);
                int length2 = this.k.length;
                for (int i3 = 0; i3 < length2; i3++) {
                    this.n[i3] = iL - this.r[i3];
                    this.l[i3] = this.p[i3];
                }
                while (true) {
                    int iA02 = l80.a0(this.n);
                    if (iA02 == -1 || this.n[iA02] <= 0) {
                        break;
                    }
                    int i4 = this.l[iA02];
                    int i5 = i4 + 1;
                    if (i5 == -1 || xi0Var.u(i4) >= iO - 1) {
                        this.n[iA02] = 0;
                    } else if (yp5Var.a(i5)) {
                        Object objB2 = yp5Var.b(i5);
                        objB2.getClass();
                        n(xi0Var, iA02, i5, ((cj0) objB2).b);
                    } else {
                        this.n[iA02] = 0;
                    }
                }
                int[] iArr2 = this.l;
                if (iArr2.length == 0) {
                    ju1.p();
                    return;
                }
                int i6 = iArr2[0];
                int length3 = iArr2.length - 1;
                if (1 <= length3) {
                    int i7 = 1;
                    while (true) {
                        int i8 = iArr2[i7];
                        if (i6 < i8) {
                            i6 = i8;
                        }
                        if (i7 == length3) {
                            break;
                        } else {
                            i7++;
                        }
                    }
                }
                l(i6 + 1, iO - 1);
            }
        }
        if (xi0Var.d()) {
            int iJ2 = xi0Var.j();
            r02 r02VarA2 = xi0Var.a();
            i(xi0Var, r02VarA2 != null ? x94Var.n(r02VarA2, iJ2) : 0, f, f <= 0.0f);
        }
        this.g = f;
        m();
    }

    public final void k(xi0 xi0Var) {
        r02 r02VarA;
        g();
        if (!this.i) {
            this.s = true;
            this.i = true;
        }
        int i = this.h;
        if (i != -1 && i != xi0Var.o()) {
            this.s = true;
            if (xi0Var.d()) {
                int iG = xi0Var.g();
                int length = this.k.length;
                for (int i2 = 0; i2 < length; i2++) {
                    int[] iArr = this.k;
                    int i3 = iArr[i2];
                    if (i3 < 0) {
                        i3 = 0;
                    }
                    iArr[i2] = i3;
                    if (iG != -1) {
                        int[] iArr2 = this.l;
                        int i4 = iArr2[i2];
                        if (i4 > iG) {
                            i4 = iG;
                        }
                        iArr2[i2] = i4;
                    }
                }
                if (this.g <= 0.0f) {
                    l(xi0Var.n() + 1, this.t - 1);
                } else {
                    l(0, xi0Var.K() - 1);
                }
            }
        }
        this.t = xi0Var.o();
        if (xi0Var.d()) {
            int iD = xi0Var.D();
            for (int i5 = 0; i5 < iD; i5++) {
                int iT = xi0Var.t(i5);
                Object objG = xi0Var.G(i5);
                int iH = xi0Var.h(i5);
                if (iT != -1) {
                    yp5 yp5Var = this.f;
                    if (yp5Var.a(iT)) {
                        Object objB = yp5Var.b(iT);
                        objB.getClass();
                        int i6 = ((cj0) objB).b;
                        Object objB2 = yp5Var.b(iT);
                        objB2.getClass();
                        Object obj = ((cj0) objB2).a;
                        if (i6 != iH || !tt3.o0(obj, objG)) {
                            this.s = true;
                        }
                    }
                    cj0 cj0Var = (cj0) yp5Var.b(iT);
                    if (cj0Var != null) {
                        cj0Var.b = iH;
                        cj0Var.a = objG;
                    } else {
                        cj0Var = new cj0();
                        cj0Var.a = objG;
                        cj0Var.b = iH;
                    }
                    yp5Var.i(iT, cj0Var);
                    int[] iArr3 = this.k;
                    iArr3[0] = Math.min(iArr3[0], iT);
                    int[] iArr4 = this.l;
                    iArr4[0] = Math.max(iArr4[0], iT);
                    List list = (List) this.c.g(iT);
                    if (list != null) {
                        int size = list.size();
                        for (int i7 = 0; i7 < size; i7++) {
                            ((wa4) list.get(i7)).cancel();
                        }
                    }
                }
            }
            if (this.b) {
                this.s = true;
                this.b = false;
            }
            if (this.s) {
                int iJ = xi0Var.j();
                x94 x94Var = this.a;
                i(xi0Var, (!x94Var.e() || (r02VarA = xi0Var.a()) == null) ? 0 : x94Var.n(r02VarA, iJ), 0.0f, this.g <= 0.0f);
                this.s = false;
            }
        } else {
            e();
        }
        this.h = xi0Var.o();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(int i, int i2) {
        char c;
        long j;
        long j2;
        long j3;
        char c2;
        int[] iArr;
        long[] jArr;
        int[] iArr2;
        long[] jArr2;
        int i3;
        char c3;
        int i4;
        zp5 zp5Var = this.d;
        zp5Var.b();
        yp5 yp5Var = this.c;
        int[] iArr3 = yp5Var.b;
        long[] jArr3 = yp5Var.a;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i5 = 0;
            j = 128;
            j2 = 255;
            while (true) {
                long j4 = jArr3[i5];
                c = 7;
                j3 = -9187201950435737472L;
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i6 = 8 - ((~(i5 - length)) >>> 31);
                    for (int i7 = 0; i7 < i6; i7++) {
                        if ((j4 & 255) < 128 && i <= (i4 = iArr3[(i5 << 3) + i7]) && i4 <= i2) {
                            zp5Var.a(i4);
                        }
                        j4 >>= 8;
                    }
                    if (i6 != 8) {
                        break;
                    } else if (i5 == length) {
                        break;
                    } else {
                        i5++;
                    }
                }
            }
        } else {
            c = 7;
            j = 128;
            j2 = 255;
            j3 = -9187201950435737472L;
        }
        wp5 wp5Var = this.e;
        int[] iArr4 = wp5Var.b;
        long[] jArr4 = wp5Var.a;
        int length2 = jArr4.length - 2;
        if (length2 >= 0) {
            int i8 = 0;
            while (true) {
                long j5 = jArr4[i8];
                if ((((~j5) << c) & j5 & j3) != j3) {
                    int i9 = 8 - ((~(i8 - length2)) >>> 31);
                    int i10 = 0;
                    while (i10 < i9) {
                        if ((j5 & j2) < j) {
                            c3 = c;
                            int i11 = iArr4[(i8 << 3) + i10];
                            if (i <= i11 && i11 <= i2) {
                                zp5Var.a(i11);
                            }
                        } else {
                            c3 = c;
                        }
                        j5 >>= 8;
                        i10++;
                        c = c3;
                    }
                    c2 = c;
                    if (i9 != 8) {
                        break;
                    }
                } else {
                    c2 = c;
                }
                if (i8 == length2) {
                    break;
                }
                i8++;
                c = c2;
            }
        } else {
            c2 = c;
        }
        yp5 yp5Var2 = this.f;
        int[] iArr5 = yp5Var2.b;
        long[] jArr5 = yp5Var2.a;
        int length3 = jArr5.length - 2;
        if (length3 >= 0) {
            int i12 = 0;
            while (true) {
                long j6 = jArr5[i12];
                if ((((~j6) << c2) & j6 & j3) != j3) {
                    int i13 = 8 - ((~(i12 - length3)) >>> 31);
                    for (int i14 = 0; i14 < i13; i14++) {
                        if ((j6 & j2) < j && i <= (i3 = iArr5[(i12 << 3) + i14]) && i3 <= i2) {
                            zp5Var.a(i3);
                        }
                        j6 >>= 8;
                    }
                    if (i13 != 8) {
                        break;
                    } else if (i12 == length3) {
                        break;
                    } else {
                        i12++;
                    }
                }
            }
        }
        int[] iArr6 = zp5Var.b;
        long[] jArr6 = zp5Var.a;
        int length4 = jArr6.length - 2;
        if (length4 < 0) {
            return;
        }
        int i15 = 0;
        while (true) {
            long j7 = jArr6[i15];
            if ((((~j7) << c2) & j7 & j3) != j3) {
                int i16 = 8 - ((~(i15 - length4)) >>> 31);
                int i17 = 0;
                while (i17 < i16) {
                    if ((j7 & j2) < j) {
                        int i18 = iArr6[(i15 << 3) + i17];
                        List list = (List) yp5Var.g(i18);
                        if (list != null) {
                            int size = list.size();
                            for (int i19 = 0; i19 < size; i19++) {
                                ((wa4) list.get(i19)).cancel();
                            }
                        }
                        int iC = wp5Var.c(i18);
                        if (iC >= 0) {
                            wp5Var.e--;
                            long[] jArr7 = wp5Var.a;
                            int i20 = wp5Var.d;
                            int i21 = iC >> 3;
                            int i22 = (iC & 7) << 3;
                            iArr2 = iArr6;
                            jArr2 = jArr6;
                            long j8 = (jArr7[i21] & (~(j2 << i22))) | (254 << i22);
                            jArr7[i21] = j8;
                            jArr7[(((iC - 7) & i20) + (i20 & 7)) >> 3] = j8;
                        } else {
                            iArr2 = iArr6;
                            jArr2 = jArr6;
                        }
                        yp5Var2.g(i18);
                    } else {
                        iArr2 = iArr6;
                        jArr2 = jArr6;
                    }
                    j7 >>= 8;
                    i17++;
                    iArr6 = iArr2;
                    jArr6 = jArr2;
                }
                iArr = iArr6;
                jArr = jArr6;
                if (i16 != 8) {
                    return;
                }
            } else {
                iArr = iArr6;
                jArr = jArr6;
            }
            if (i15 == length4) {
                return;
            }
            i15++;
            iArr6 = iArr;
            jArr6 = jArr;
        }
    }

    public final void m() {
        int length = this.k.length;
        for (int i = 0; i < length; i++) {
            eh9.J0(u06.k(i, "perLaneCacheWindowStartSpace lane="), this.m[i]);
            eh9.J0("perLaneCacheWindowEndSpace lane=" + i, this.n[i]);
            eh9.J0("perLaneCacheWindowStartIndex lane=" + i, this.k[i]);
            eh9.J0("perLaneCacheWindowEndItemIndex lane=" + i, this.l[i]);
        }
    }

    public final void n(xi0 xi0Var, int i, int i2, int i3) {
        this.l[i] = i2;
        int[] iArr = this.n;
        iArr[i] = iArr[i] - i3;
    }

    public final void o(xi0 xi0Var, int i, int i2, int i3) {
        this.k[i] = i2;
        int[] iArr = this.m;
        iArr[i] = iArr[i] - i3;
    }
}
