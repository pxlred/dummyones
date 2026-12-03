package defpackage;

import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class g98 {
    public static final fs7 a = new fs7((byte) 26);
    public static final z44 b = new z44((byte) 16);
    public static final Object c = new Object();
    public static d98 d;
    public static long e;
    public static final y01 f;
    public static final yy2 g;
    public static List h;
    public static List i;
    public static final h53 j;
    public static final ny k;

    static {
        d98 d98Var = d98.i0;
        d = d98Var;
        e = 2L;
        y01 y01Var = new y01();
        y01Var.c = new long[16];
        y01Var.d = new int[16];
        int[] iArr = new int[16];
        int i2 = 0;
        while (i2 < 16) {
            int i3 = i2 + 1;
            iArr[i2] = i3;
            i2 = i3;
        }
        y01Var.e = iArr;
        f = y01Var;
        yy2 yy2Var = new yy2((byte) 11);
        yy2Var.Z = new int[16];
        yy2Var.h0 = new zw9[16];
        g = yy2Var;
        ge2 ge2Var = ge2.X;
        h = ge2Var;
        i = ge2Var;
        long j2 = e;
        e = 1 + j2;
        h53 h53Var = new h53(j2, d98Var, null, new ah2((byte) 23));
        d = d.f(h53Var.b);
        j = h53Var;
        k = new ny(0);
    }

    public static final d98 a(d98 d98Var, long j2, long j3) {
        while (tt3.t0(j2, j3) < 0) {
            d98Var = d98Var.f(j2);
            j2++;
        }
        return d98Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(h13 h13Var) {
        uq5 uq5Var;
        Object objU;
        h53 h53Var = j;
        synchronized (c) {
            try {
                uq5Var = h53Var.h;
                if (uq5Var != null) {
                    k.addAndGet(1);
                }
                objU = u(h53Var, h13Var);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (uq5Var != null) {
            try {
                List list = h;
                mp7 mp7Var = new mp7(uq5Var);
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((v13) list.get(i2)).l(mp7Var, h53Var);
                }
            } finally {
                k.addAndGet(-1);
            }
        }
        synchronized (c) {
            d();
            if (uq5Var != null) {
                Object[] objArr = uq5Var.b;
                long[] jArr = uq5Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    while (true) {
                        long j2 = jArr[i3];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i4 = 8 - ((~(i3 - length)) >>> 31);
                            for (int i5 = 0; i5 < i4; i5++) {
                                if ((255 & j2) < 128) {
                                    p((yj8) objArr[(i3 << 3) + i5]);
                                }
                                j2 >>= 8;
                            }
                            if (i4 != 8) {
                                break;
                            }
                            if (i3 == length) {
                                break;
                            }
                            i3++;
                        }
                    }
                }
            }
        }
        return objU;
    }

    public static final void c() {
        b(a);
    }

    public static final void d() {
        yy2 yy2Var = g;
        int i2 = yy2Var.Y;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i3 >= i2) {
                break;
            }
            zw9 zw9Var = ((zw9[]) yy2Var.h0)[i3];
            Object obj = zw9Var != null ? zw9Var.get() : null;
            if (obj != null && o((yj8) obj)) {
                if (i4 != i3) {
                    ((zw9[]) yy2Var.h0)[i4] = zw9Var;
                    int[] iArr = (int[]) yy2Var.Z;
                    iArr[i4] = iArr[i3];
                }
                i4++;
            }
            i3++;
        }
        for (int i5 = i4; i5 < i2; i5++) {
            ((zw9[]) yy2Var.h0)[i5] = null;
            ((int[]) yy2Var.Z)[i5] = 0;
        }
        if (i4 != i2) {
            yy2Var.Y = i4;
        }
    }

    public static final z88 e(z88 z88Var, h13 h13Var, boolean z) {
        boolean z2 = z88Var instanceof yq5;
        if (z2 || z88Var == null) {
            return new lf9(z2 ? (yq5) z88Var : null, h13Var, null, false, z);
        }
        return new mf9(z88Var, h13Var, false, z);
    }

    public static final bk8 f(bk8 bk8Var, z88 z88Var) {
        bk8 bk8VarR;
        bk8 bk8VarR2 = r(bk8Var, z88Var.g(), z88Var.d());
        if (bk8VarR2 != null) {
            return bk8VarR2;
        }
        synchronized (c) {
            bk8VarR = r(bk8Var, z88Var.g(), z88Var.d());
        }
        if (bk8VarR != null) {
            return bk8VarR;
        }
        q();
        throw null;
    }

    public static final bk8 g(bk8 bk8Var, yj8 yj8Var) {
        bk8 bk8VarR;
        z88 z88VarH = h();
        bk8 bk8VarR2 = r(bk8Var, z88VarH.g(), z88VarH.d());
        if (bk8VarR2 != null) {
            return bk8VarR2;
        }
        synchronized (c) {
            z88 z88VarH2 = h();
            bk8 bk8VarA = yj8Var.a();
            bk8VarA.getClass();
            bk8VarR = r(bk8VarA, z88VarH2.g(), z88VarH2.d());
        }
        if (bk8VarR != null) {
            return bk8VarR;
        }
        q();
        throw null;
    }

    public static final z88 h() {
        z88 z88Var = (z88) b.s();
        return z88Var == null ? j : z88Var;
    }

    public static final h13 i(h13 h13Var, h13 h13Var2, boolean z) {
        if (!z) {
            h13Var2 = null;
        }
        return (h13Var == null || h13Var2 == null || h13Var == h13Var2) ? h13Var == null ? h13Var2 : h13Var : new f98(h13Var, h13Var2, (byte) 0);
    }

    public static final h13 j(h13 h13Var, h13 h13Var2) {
        return (h13Var == null || h13Var2 == null || h13Var == h13Var2) ? h13Var == null ? h13Var2 : h13Var : new f98(h13Var, h13Var2, (byte) 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0044, code lost:
    
        r3 = r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final bk8 k(bk8 bk8Var, yj8 yj8Var) {
        bk8 bk8VarA = yj8Var.a();
        long j2 = e;
        y01 y01Var = f;
        if (y01Var.a > 0) {
            j2 = ((long[]) y01Var.c)[0];
        }
        long j3 = j2 - 1;
        bk8 bk8Var2 = null;
        bk8 bk8Var3 = null;
        while (true) {
            if (bk8VarA == null) {
                break;
            }
            long j4 = bk8VarA.a;
            if (j4 == 0) {
                break;
            }
            if (j4 != 0 && tt3.t0(j4, j3) <= 0 && !d98.i0.c(j4)) {
                if (bk8Var3 == null) {
                    bk8Var3 = bk8VarA;
                } else {
                    if (tt3.t0(bk8VarA.a, bk8Var3.a) < 0) {
                        break;
                    }
                    bk8Var2 = bk8Var3;
                }
            }
            bk8VarA = bk8VarA.b;
        }
        if (bk8Var2 != null) {
            bk8Var2.a = Long.MAX_VALUE;
            return bk8Var2;
        }
        bk8 bk8VarB = bk8Var.b(Long.MAX_VALUE);
        bk8VarB.b = yj8Var.a();
        yj8Var.e(bk8VarB);
        return bk8VarB;
    }

    public static final void l(z88 z88Var, yj8 yj8Var) {
        z88Var.t(z88Var.h() + 1);
        h13 h13VarI = z88Var.i();
        if (h13VarI != null) {
            h13VarI.b(yj8Var);
        }
    }

    public static final HashMap m(long j2, yq5 yq5Var, d98 d98Var) {
        long[] jArr;
        d98 d98Var2;
        long[] jArr2;
        d98 d98Var3;
        int i2;
        int i3;
        bk8 bk8VarR;
        uq5 uq5VarX = yq5Var.x();
        if (uq5VarX != null) {
            long jG = yq5Var.g();
            d98 d98VarE = yq5Var.d().f(jG).e(yq5Var.j);
            Object[] objArr = uq5VarX.b;
            long[] jArr3 = uq5VarX.a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i4 = 0;
                HashMap map = null;
                while (true) {
                    long j3 = jArr3[i4];
                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i5 = 8;
                        int i6 = 8 - ((~(i4 - length)) >>> 31);
                        int i7 = 0;
                        while (i7 < i6) {
                            if ((j3 & 255) < 128) {
                                yj8 yj8Var = (yj8) objArr[(i4 << 3) + i7];
                                bk8 bk8VarA = yj8Var.a();
                                jArr2 = jArr3;
                                i2 = i5;
                                i3 = i7;
                                bk8 bk8VarR2 = r(bk8VarA, j2, d98Var);
                                if (bk8VarR2 == null || (bk8VarR = r(bk8VarA, jG, d98VarE)) == null || bk8VarR2.equals(bk8VarR)) {
                                    d98Var3 = d98VarE;
                                } else {
                                    d98Var3 = d98VarE;
                                    bk8 bk8VarR3 = r(bk8VarA, jG, yq5Var.d());
                                    if (bk8VarR3 == null) {
                                        q();
                                        throw null;
                                    }
                                    bk8 bk8VarB = yj8Var.b(bk8VarR, bk8VarR2, bk8VarR3);
                                    if (bk8VarB == null) {
                                        return null;
                                    }
                                    if (map == null) {
                                        map = new HashMap();
                                    }
                                    map.put(bk8VarR2, bk8VarB);
                                    map = map;
                                }
                            } else {
                                jArr2 = jArr3;
                                d98Var3 = d98VarE;
                                i2 = i5;
                                i3 = i7;
                            }
                            j3 >>= i2;
                            i7 = i3 + 1;
                            i5 = i2;
                            jArr3 = jArr2;
                            d98VarE = d98Var3;
                        }
                        jArr = jArr3;
                        d98Var2 = d98VarE;
                        if (i6 != i5) {
                            return map;
                        }
                    } else {
                        jArr = jArr3;
                        d98Var2 = d98VarE;
                    }
                    if (i4 == length) {
                        return map;
                    }
                    i4++;
                    jArr3 = jArr;
                    d98VarE = d98Var2;
                }
            }
        }
        return null;
    }

    public static final bk8 n(bk8 bk8Var, zj8 zj8Var, z88 z88Var, bk8 bk8Var2) {
        bk8 bk8VarK;
        if (z88Var.f()) {
            z88Var.n(zj8Var);
        }
        long jG = z88Var.g();
        if (bk8Var2.a == jG) {
            return bk8Var2;
        }
        synchronized (c) {
            bk8VarK = k(bk8Var, zj8Var);
        }
        bk8VarK.a = jG;
        z88Var.n(zj8Var);
        return bk8VarK;
    }

    public static final boolean o(yj8 yj8Var) {
        bk8 bk8Var;
        long j2 = e;
        y01 y01Var = f;
        if (y01Var.a > 0) {
            j2 = ((long[]) y01Var.c)[0];
        }
        bk8 bk8Var2 = null;
        bk8 bk8VarA = null;
        int i2 = 0;
        for (bk8 bk8VarA2 = yj8Var.a(); bk8VarA2 != null; bk8VarA2 = bk8VarA2.b) {
            long j3 = bk8VarA2.a;
            if (j3 != 0) {
                if (tt3.t0(j3, j2) >= 0) {
                    i2++;
                } else if (bk8Var2 == null) {
                    i2++;
                    bk8Var2 = bk8VarA2;
                } else {
                    if (tt3.t0(bk8VarA2.a, bk8Var2.a) < 0) {
                        bk8Var = bk8Var2;
                        bk8Var2 = bk8VarA2;
                    } else {
                        bk8Var = bk8VarA2;
                    }
                    if (bk8VarA == null) {
                        bk8VarA = yj8Var.a();
                        bk8 bk8Var3 = bk8VarA;
                        while (true) {
                            if (bk8VarA == null) {
                                bk8VarA = bk8Var3;
                                break;
                            }
                            if (tt3.t0(bk8VarA.a, j2) >= 0) {
                                break;
                            }
                            if (tt3.t0(bk8Var3.a, bk8VarA.a) < 0) {
                                bk8Var3 = bk8VarA;
                            }
                            bk8VarA = bk8VarA.b;
                        }
                    }
                    bk8Var2.a = 0L;
                    bk8Var2.a(bk8VarA);
                    bk8Var2 = bk8Var;
                }
            }
        }
        return i2 > 1;
    }

    public static final void p(yj8 yj8Var) {
        if (o(yj8Var)) {
            yy2 yy2Var = g;
            int i2 = yy2Var.Y;
            int iIdentityHashCode = System.identityHashCode(yj8Var);
            int i3 = -1;
            if (i2 > 0) {
                int i4 = yy2Var.Y - 1;
                int i5 = 0;
                while (true) {
                    if (i5 > i4) {
                        i3 = -(i5 + 1);
                        break;
                    }
                    int i6 = (i5 + i4) >>> 1;
                    int i7 = ((int[]) yy2Var.Z)[i6];
                    if (i7 < iIdentityHashCode) {
                        i5 = i6 + 1;
                    } else if (i7 > iIdentityHashCode) {
                        i4 = i6 - 1;
                    } else {
                        zw9 zw9Var = ((zw9[]) yy2Var.h0)[i6];
                        if (yj8Var == (zw9Var != null ? zw9Var.get() : null)) {
                            i3 = i6;
                        } else {
                            for (int i8 = i6 - 1; -1 < i8 && ((int[]) yy2Var.Z)[i8] == iIdentityHashCode; i8--) {
                                zw9 zw9Var2 = ((zw9[]) yy2Var.h0)[i8];
                                if ((zw9Var2 != null ? zw9Var2.get() : null) == yj8Var) {
                                    i3 = i8;
                                    break;
                                }
                            }
                            i6++;
                            int i9 = yy2Var.Y;
                            while (true) {
                                if (i6 >= i9) {
                                    i3 = -(yy2Var.Y + 1);
                                    break;
                                } else {
                                    if (((int[]) yy2Var.Z)[i6] != iIdentityHashCode) {
                                        i3 = -(i6 + 1);
                                        break;
                                    }
                                    zw9 zw9Var3 = ((zw9[]) yy2Var.h0)[i6];
                                    if ((zw9Var3 != null ? zw9Var3.get() : null) == yj8Var) {
                                        break;
                                    } else {
                                        i6++;
                                    }
                                }
                            }
                            i3 = i6;
                        }
                    }
                }
                if (i3 >= 0) {
                    return;
                }
            }
            int i10 = -(i3 + 1);
            zw9[] zw9VarArr = (zw9[]) yy2Var.h0;
            int length = zw9VarArr.length;
            if (i2 == length) {
                int i11 = length * 2;
                zw9[] zw9VarArr2 = new zw9[i11];
                int[] iArr = new int[i11];
                int i12 = i10 + 1;
                System.arraycopy(zw9VarArr, i10, zw9VarArr2, i12, i2 - i10);
                System.arraycopy((zw9[]) yy2Var.h0, 0, zw9VarArr2, 0, i10);
                rt.x0(i12, i10, i2, (int[]) yy2Var.Z, iArr);
                rt.A0(0, i10, 6, (int[]) yy2Var.Z, iArr);
                yy2Var.h0 = zw9VarArr2;
                yy2Var.Z = iArr;
            } else {
                int i13 = i10 + 1;
                System.arraycopy(zw9VarArr, i10, zw9VarArr, i13, i2 - i10);
                int[] iArr2 = (int[]) yy2Var.Z;
                rt.x0(i13, i10, i2, iArr2, iArr2);
            }
            ((zw9[]) yy2Var.h0)[i10] = new zw9(yj8Var);
            ((int[]) yy2Var.Z)[i10] = iIdentityHashCode;
            yy2Var.Y++;
        }
    }

    public static final void q() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
    }

    public static final bk8 r(bk8 bk8Var, long j2, d98 d98Var) {
        bk8 bk8Var2 = null;
        while (bk8Var != null) {
            long j3 = bk8Var.a;
            if (j3 != 0 && tt3.t0(j3, j2) <= 0 && !d98Var.c(j3) && (bk8Var2 == null || tt3.t0(bk8Var2.a, bk8Var.a) < 0)) {
                bk8Var2 = bk8Var;
            }
            bk8Var = bk8Var.b;
        }
        if (bk8Var2 != null) {
            return bk8Var2;
        }
        return null;
    }

    public static final bk8 s(bk8 bk8Var, yj8 yj8Var) {
        bk8 bk8VarR;
        z88 z88VarH = h();
        h13 h13VarE = z88VarH.e();
        if (h13VarE != null) {
            h13VarE.b(yj8Var);
        }
        bk8 bk8VarR2 = r(bk8Var, z88VarH.g(), z88VarH.d());
        if (bk8VarR2 != null) {
            return bk8VarR2;
        }
        synchronized (c) {
            z88 z88VarH2 = h();
            bk8 bk8VarA = yj8Var.a();
            bk8VarA.getClass();
            bk8VarR = r(bk8VarA, z88VarH2.g(), z88VarH2.d());
            if (bk8VarR == null) {
                q();
                throw null;
            }
        }
        return bk8VarR;
    }

    public static final void t(int i2) {
        y01 y01Var = f;
        int i3 = ((int[]) y01Var.e)[i2];
        y01Var.m(i3, y01Var.a - 1);
        y01Var.a--;
        long[] jArr = (long[]) y01Var.c;
        long j2 = jArr[i3];
        int i4 = i3;
        while (i4 > 0) {
            int i5 = ((i4 + 1) >> 1) - 1;
            if (tt3.t0(jArr[i5], j2) <= 0) {
                break;
            }
            y01Var.m(i5, i4);
            i4 = i5;
        }
        long[] jArr2 = (long[]) y01Var.c;
        int i6 = y01Var.a >> 1;
        while (i3 < i6) {
            int i7 = (i3 + 1) << 1;
            int i8 = i7 - 1;
            if (i7 < y01Var.a && tt3.t0(jArr2[i7], jArr2[i8]) < 0) {
                if (tt3.t0(jArr2[i7], jArr2[i3]) >= 0) {
                    break;
                }
                y01Var.m(i7, i3);
                i3 = i7;
            } else {
                if (tt3.t0(jArr2[i8], jArr2[i3]) >= 0) {
                    break;
                }
                y01Var.m(i8, i3);
                i3 = i8;
            }
        }
        ((int[]) y01Var.e)[i2] = y01Var.b;
        y01Var.b = i2;
    }

    public static final Object u(h53 h53Var, h13 h13Var) {
        long j2 = h53Var.b;
        Object objB = h13Var.b(d.b(j2));
        long j3 = e;
        e = 1 + j3;
        d98 d98VarB = d.b(j2);
        d = d98VarB;
        h53Var.b = j3;
        h53Var.a = d98VarB;
        h53Var.g = 0;
        h53Var.h = null;
        h53Var.o();
        d = d.f(j3);
        return objB;
    }

    public static final void v(z88 z88Var) {
        Long lValueOf;
        if (d.c(z88Var.g())) {
            return;
        }
        long jG = z88Var.g();
        boolean z = z88Var.c;
        yq5 yq5Var = z88Var instanceof yq5 ? (yq5) z88Var : null;
        String strValueOf = yq5Var != null ? Boolean.valueOf(yq5Var.m) : "read-only";
        synchronized (c) {
            y01 y01Var = f;
            lValueOf = Long.valueOf(y01Var.a > 0 ? ((long[]) y01Var.c)[0] : -1L);
        }
        throw new IllegalStateException(("Snapshot is not open: snapshotId=" + jG + ", disposed=" + z + ", applied=" + strValueOf + ", lowestPin=" + lValueOf).toString());
    }

    public static final bk8 w(bk8 bk8Var, yj8 yj8Var, z88 z88Var) {
        bk8 bk8VarR;
        bk8 bk8VarR2;
        if (z88Var.f()) {
            z88Var.n(yj8Var);
        }
        long jG = z88Var.g();
        bk8 bk8VarR3 = r(bk8Var, jG, z88Var.d());
        if (bk8VarR3 == null) {
            synchronized (c) {
                z88 z88VarH = h();
                bk8 bk8VarA = yj8Var.a();
                bk8VarA.getClass();
                bk8VarR2 = r(bk8VarA, z88VarH.g(), z88VarH.d());
                if (bk8VarR2 == null) {
                    q();
                    throw null;
                }
            }
            bk8VarR3 = bk8VarR2;
        }
        if (bk8VarR3.a == z88Var.g()) {
            return bk8VarR3;
        }
        synchronized (c) {
            bk8VarR = r(yj8Var.a(), jG, z88Var.d());
            if (bk8VarR == null) {
                q();
                throw null;
            }
            if (bk8VarR.a != jG) {
                bk8 bk8VarK = k(bk8VarR, yj8Var);
                bk8VarK.a(bk8VarR);
                bk8VarK.a = z88Var.g();
                bk8VarR = bk8VarK;
            }
        }
        z88Var.n(yj8Var);
        return bk8VarR;
    }
}
