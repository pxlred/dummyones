package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class i12 extends bk8 {
    public static final Object h = new Object();
    public long c;
    public int d;
    public hq5 e;
    public Object f;
    public int g;

    public i12(long j) {
        super(j);
        hq5 hq5Var = jx5.a;
        hq5Var.getClass();
        this.e = hq5Var;
        this.f = h;
    }

    @Override // defpackage.bk8
    public final void a(bk8 bk8Var) {
        bk8Var.getClass();
        i12 i12Var = (i12) bk8Var;
        this.e = i12Var.e;
        this.f = i12Var.f;
        this.g = i12Var.g;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(j12 j12Var, z88 z88Var) {
        boolean z;
        boolean z2;
        Object obj = g98.c;
        synchronized (obj) {
            z = true;
            if (this.c == z88Var.g()) {
                z2 = this.d != z88Var.h();
            }
        }
        if (this.f == h || (z2 && this.g != d(j12Var, z88Var))) {
            z = false;
        }
        if (!z || !z2) {
            return z;
        }
        synchronized (obj) {
            this.c = z88Var.g();
            this.d = z88Var.h();
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d8 A[PHI: r11
      0x00d8: PHI (r11v1 int) = (r11v0 int), (r11v2 int) binds: [B:30:0x00a9, B:40:0x00d6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r13v10, types: [i12] */
    /* JADX WARN: Type inference failed for: r13v5, types: [bk8] */
    /* JADX WARN: Type inference failed for: r13v6, types: [bk8, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(j12 j12Var, z88 z88Var) {
        hq5 hq5Var;
        int iIdentityHashCode;
        long[] jArr;
        int i;
        Object[] objArr;
        long[] jArr2;
        int i2;
        Object[] objArr2;
        long j;
        long j2;
        int i3;
        ?? F;
        synchronized (g98.c) {
            hq5Var = this.e;
        }
        int i4 = 7;
        if (hq5Var.e == 0) {
            return 7;
        }
        dr5 dr5VarA = o98.a();
        Object[] objArr3 = dr5VarA.X;
        int i5 = dr5VarA.Z;
        boolean z = false;
        for (int i6 = 0; i6 < i5; i6++) {
            ((a33) objArr3[i6]).b();
        }
        try {
            Object[] objArr4 = hq5Var.b;
            int[] iArr = hq5Var.c;
            long[] jArr3 = hq5Var.a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                iIdentityHashCode = 7;
                int i7 = 0;
                while (true) {
                    long j3 = jArr3[i7];
                    long j4 = -9187201950435737472L;
                    if ((((~j3) << i4) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i8 = 8;
                        int i9 = 8 - ((~(i7 - length)) >>> 31);
                        i = i4;
                        int i10 = z ? 1 : 0;
                        while (i10 < i9) {
                            if ((j3 & 255) < 128) {
                                int i11 = (i7 << 3) + i10;
                                j2 = j4;
                                yj8 yj8Var = (yj8) objArr4[i11];
                                int i12 = i8;
                                if (iArr[i11] != 1) {
                                    jArr2 = jArr3;
                                    i2 = i10;
                                    objArr2 = objArr4;
                                    j = j3;
                                } else {
                                    if (yj8Var instanceof j12) {
                                        j12 j12Var2 = (j12) yj8Var;
                                        F = j12Var2.h((i12) g98.f(j12Var2.h0, z88Var), z88Var, z, j12Var2.Y);
                                        hq5 hq5Var2 = F.e;
                                        Object[] objArr5 = hq5Var2.b;
                                        long[] jArr4 = hq5Var2.a;
                                        int length2 = jArr4.length - 2;
                                        jArr2 = jArr3;
                                        i2 = i10;
                                        objArr2 = objArr4;
                                        if (length2 >= 0) {
                                            int i13 = 0;
                                            while (true) {
                                                long j5 = jArr4[i13];
                                                j = j3;
                                                int iIdentityHashCode2 = iIdentityHashCode;
                                                if ((((~j5) << i) & j5 & j2) != j2) {
                                                    int i14 = 8 - ((~(i13 - length2)) >>> 31);
                                                    for (int i15 = 0; i15 < i14; i15++) {
                                                        if ((j5 & 255) < 128) {
                                                            iIdentityHashCode2 = (iIdentityHashCode2 * 31) + System.identityHashCode((yj8) objArr5[(i13 << 3) + i15]);
                                                        }
                                                        j5 >>= i12;
                                                    }
                                                    if (i14 != i12) {
                                                        iIdentityHashCode = iIdentityHashCode2;
                                                        break;
                                                    }
                                                    iIdentityHashCode = iIdentityHashCode2;
                                                    if (i13 == length2) {
                                                        break;
                                                    }
                                                    i13++;
                                                    j3 = j;
                                                    i12 = 8;
                                                }
                                            }
                                        } else {
                                            j = j3;
                                        }
                                    } else {
                                        jArr2 = jArr3;
                                        i2 = i10;
                                        objArr2 = objArr4;
                                        j = j3;
                                        F = g98.f(yj8Var.a(), z88Var);
                                    }
                                    iIdentityHashCode = (((iIdentityHashCode * 31) + System.identityHashCode(F)) * 31) + Long.hashCode(F.a);
                                }
                                i3 = 8;
                            } else {
                                jArr2 = jArr3;
                                i2 = i10;
                                objArr2 = objArr4;
                                j = j3;
                                j2 = j4;
                                i3 = i8;
                            }
                            j3 = j >> i3;
                            i8 = i3;
                            j4 = j2;
                            objArr4 = objArr2;
                            z = false;
                            i10 = i2 + 1;
                            jArr3 = jArr2;
                        }
                        jArr = jArr3;
                        objArr = objArr4;
                        if (i9 != i8) {
                            break;
                        }
                    } else {
                        jArr = jArr3;
                        i = i4;
                        objArr = objArr4;
                    }
                    if (i7 == length) {
                        i4 = iIdentityHashCode;
                        break;
                    }
                    i7++;
                    i4 = i;
                    jArr3 = jArr;
                    objArr4 = objArr;
                    z = false;
                }
            }
            iIdentityHashCode = i4;
            Object[] objArr6 = dr5VarA.X;
            int i16 = dr5VarA.Z;
            for (int i17 = 0; i17 < i16; i17++) {
                ((a33) objArr6[i17]).a();
            }
            return iIdentityHashCode;
        } catch (Throwable th) {
            Object[] objArr7 = dr5VarA.X;
            int i18 = dr5VarA.Z;
            for (int i19 = 0; i19 < i18; i19++) {
                ((a33) objArr7[i19]).a();
            }
            throw th;
        }
    }
}
