package defpackage;

import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class u98 {
    public final h13 a;
    public Object b;
    public hq5 c;
    public int d = -1;
    public tq5 e;
    public tq5 f;
    public final uq5 g;
    public final uq5 h;
    public dr5 i;
    public final a33 j;
    public boolean k;
    public int l;
    public final tq5 m;
    public final tq5 n;
    public final tq5 o;
    public final tq5 p;

    public u98(h13 h13Var) {
        this.a = h13Var;
        uq5 uq5Var = this.g;
        if (uq5Var == null) {
            uq5Var = new uq5();
            this.g = uq5Var;
        }
        this.h = uq5Var;
        this.j = new a33(this, (byte) 1);
        tq5 tq5VarQ = this.m;
        if (tq5VarQ == null) {
            tq5VarQ = q42.q();
            this.m = tq5VarQ;
        }
        this.n = tq5VarQ;
        tq5 tq5Var = this.o;
        if (tq5Var == null) {
            tq5Var = new tq5();
            this.o = tq5Var;
        }
        this.p = tq5Var;
    }

    public final tq5 a() {
        tq5 tq5Var = this.f;
        if (tq5Var != null) {
            return tq5Var;
        }
        tq5 tq5Var2 = new tq5();
        this.f = tq5Var2;
        return tq5Var2;
    }

    public final dr5 b() {
        dr5 dr5Var = this.i;
        if (dr5Var != null) {
            return dr5Var;
        }
        dr5 dr5Var2 = new dr5(new j12[16]);
        this.i = dr5Var2;
        return dr5Var2;
    }

    public final tq5 c() {
        tq5 tq5Var = this.e;
        if (tq5Var != null) {
            return tq5Var;
        }
        tq5 tq5VarQ = q42.q();
        this.e = tq5VarQ;
        return tq5VarQ;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0234 A[PHI: r21
      0x0234: PHI (r21v25 boolean) = (r21v24 boolean), (r21v26 boolean) binds: [B:93:0x020c, B:101:0x0232] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02bb A[PHI: r21
      0x02bb: PHI (r21v18 boolean) = (r21v17 boolean), (r21v19 boolean) binds: [B:121:0x0292, B:129:0x02b9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:246:0x050c A[EDGE_INSN: B:244:0x0505->B:246:0x050c BREAK  A[LOOP:20: B:230:0x04cb->B:243:0x0502], PHI: r2
      0x050c: PHI (r2v9 boolean) = (r2v2 boolean), (r2v2 boolean), (r2v13 boolean) binds: [B:224:0x04b6, B:228:0x04c7, B:244:0x0505] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0518  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0575 A[PHI: r0
      0x0575: PHI (r0v8 boolean) = (r0v7 boolean), (r0v9 boolean) binds: [B:265:0x054d, B:273:0x0573] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(Set set) {
        char c;
        long j;
        boolean z;
        Iterator it;
        int i;
        Object objG;
        boolean z2;
        Object[] objArr;
        long[] jArr;
        Iterator it2;
        tq5 tq5Var;
        int i2;
        Object[] objArr2;
        long j2;
        long[] jArr2;
        boolean z3;
        int i3;
        long[] jArr3;
        s57 s57Var;
        Object[] objArr3;
        tq5 tq5Var2;
        int i4;
        long[] jArr4;
        s57 s57Var2;
        Object[] objArr4;
        tq5 tq5Var3;
        int i5;
        int i6;
        long j3;
        int i7;
        int i8;
        Object[] objArr5;
        int i9;
        int i10;
        int i11;
        long j4;
        Object[] objArr6;
        int i12;
        int i13;
        long[] jArr5;
        long[] jArr6;
        s57 s57Var3 = s57.J0;
        tq5 tq5VarC = c();
        boolean z4 = set instanceof mp7;
        tq5 tq5Var4 = this.n;
        tq5 tq5Var5 = this.p;
        uq5 uq5Var = this.h;
        if (z4) {
            uq5 uq5Var2 = ((mp7) set).X;
            Object[] objArr7 = uq5Var2.b;
            long[] jArr7 = uq5Var2.a;
            int length = jArr7.length - 2;
            if (length >= 0) {
                int i14 = 0;
                c = 7;
                z = false;
                j = -9187201950435737472L;
                while (true) {
                    long j5 = jArr7[i14];
                    int i15 = 8;
                    if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i16 = 8 - ((~(i14 - length)) >>> 31);
                        int i17 = 0;
                        while (i17 < i16) {
                            if ((j5 & 255) < 128) {
                                Object obj = objArr7[(i14 << 3) + i17];
                                if (obj instanceof zj8) {
                                    jArr4 = jArr7;
                                    if (!((zj8) obj).f(2)) {
                                    }
                                    j5 = j3 >> 8;
                                    i17 = i8 + 1;
                                    jArr7 = jArr4;
                                    i15 = 8;
                                    s57Var3 = s57Var2;
                                    tq5Var4 = tq5Var3;
                                    objArr7 = objArr4;
                                    length = i5;
                                    i14 = i6;
                                    i16 = i7;
                                } else {
                                    jArr4 = jArr7;
                                }
                                if (this.k || !tq5Var4.c(obj)) {
                                    s57Var2 = s57Var3;
                                    objArr4 = objArr7;
                                    tq5Var3 = tq5Var4;
                                    i5 = length;
                                    i6 = i14;
                                    j3 = j5;
                                    i7 = i16;
                                    i8 = i17;
                                } else {
                                    this.k = true;
                                    try {
                                        Object objG2 = tq5Var4.g(obj);
                                        if (objG2 != null) {
                                            if (objG2 instanceof uq5) {
                                                uq5 uq5Var3 = (uq5) objG2;
                                                Object[] objArr8 = uq5Var3.b;
                                                long[] jArr8 = uq5Var3.a;
                                                s57Var2 = s57Var3;
                                                int length2 = jArr8.length - 2;
                                                if (length2 >= 0) {
                                                    j3 = j5;
                                                    int i18 = 0;
                                                    Object[] objArr9 = objArr8;
                                                    while (true) {
                                                        long j6 = jArr8[i18];
                                                        objArr4 = objArr7;
                                                        tq5Var3 = tq5Var4;
                                                        if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                            int i19 = 8 - ((~(i18 - length2)) >>> 31);
                                                            int i20 = 0;
                                                            while (i20 < i19) {
                                                                if ((j6 & 255) < 128) {
                                                                    i9 = i20;
                                                                    j12 j12Var = (j12) objArr9[(i18 << 3) + i20];
                                                                    j12Var.getClass();
                                                                    j4 = j6;
                                                                    Object objG3 = tq5Var5.g(j12Var);
                                                                    n98 n98Var = j12Var.Z;
                                                                    if (n98Var == null) {
                                                                        n98Var = s57Var2;
                                                                    }
                                                                    objArr6 = objArr9;
                                                                    if (n98Var.e(j12Var.i().f, objG3)) {
                                                                        i10 = length;
                                                                        i11 = i14;
                                                                        i12 = i16;
                                                                        i13 = i17;
                                                                        b().b(j12Var);
                                                                    } else {
                                                                        Object objG4 = tq5VarC.g(j12Var);
                                                                        if (objG4 != null) {
                                                                            if (objG4 instanceof uq5) {
                                                                                uq5 uq5Var4 = (uq5) objG4;
                                                                                Object[] objArr10 = uq5Var4.b;
                                                                                long[] jArr9 = uq5Var4.a;
                                                                                int length3 = jArr9.length - 2;
                                                                                if (length3 >= 0) {
                                                                                    i10 = length;
                                                                                    i11 = i14;
                                                                                    int i21 = 0;
                                                                                    while (true) {
                                                                                        long j7 = jArr9[i21];
                                                                                        i12 = i16;
                                                                                        i13 = i17;
                                                                                        if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                                            int i22 = 8 - ((~(i21 - length3)) >>> 31);
                                                                                            int i23 = 0;
                                                                                            while (i23 < i22) {
                                                                                                if ((j7 & 255) < 128) {
                                                                                                    jArr6 = jArr9;
                                                                                                    uq5Var.a(objArr10[(i21 << 3) + i23]);
                                                                                                    z = true;
                                                                                                } else {
                                                                                                    jArr6 = jArr9;
                                                                                                }
                                                                                                j7 >>= i15;
                                                                                                i23++;
                                                                                                jArr9 = jArr6;
                                                                                            }
                                                                                            jArr5 = jArr9;
                                                                                            if (i22 != i15) {
                                                                                                break;
                                                                                            }
                                                                                        } else {
                                                                                            jArr5 = jArr9;
                                                                                        }
                                                                                        if (i21 == length3) {
                                                                                            break;
                                                                                        }
                                                                                        i21++;
                                                                                        i16 = i12;
                                                                                        i17 = i13;
                                                                                        jArr9 = jArr5;
                                                                                        i15 = 8;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                i10 = length;
                                                                                i11 = i14;
                                                                                i12 = i16;
                                                                                i13 = i17;
                                                                                uq5Var.a(objG4);
                                                                                z = true;
                                                                            }
                                                                        }
                                                                        i10 = length;
                                                                        i11 = i14;
                                                                    }
                                                                    j6 = j4 >> 8;
                                                                    i15 = 8;
                                                                    i20 = i9 + 1;
                                                                    objArr9 = objArr6;
                                                                    length = i10;
                                                                    i14 = i11;
                                                                    i16 = i12;
                                                                    i17 = i13;
                                                                } else {
                                                                    i9 = i20;
                                                                    i10 = length;
                                                                    i11 = i14;
                                                                    j4 = j6;
                                                                    objArr6 = objArr9;
                                                                }
                                                                i12 = i16;
                                                                i13 = i17;
                                                                j6 = j4 >> 8;
                                                                i15 = 8;
                                                                i20 = i9 + 1;
                                                                objArr9 = objArr6;
                                                                length = i10;
                                                                i14 = i11;
                                                                i16 = i12;
                                                                i17 = i13;
                                                            }
                                                            i5 = length;
                                                            i6 = i14;
                                                            objArr5 = objArr9;
                                                            i7 = i16;
                                                            i8 = i17;
                                                            if (i19 != i15) {
                                                                break;
                                                            }
                                                        } else {
                                                            i5 = length;
                                                            i6 = i14;
                                                            objArr5 = objArr9;
                                                            i7 = i16;
                                                            i8 = i17;
                                                        }
                                                        if (i18 == length2) {
                                                            break;
                                                        }
                                                        i18++;
                                                        tq5Var4 = tq5Var3;
                                                        objArr7 = objArr4;
                                                        objArr9 = objArr5;
                                                        length = i5;
                                                        i14 = i6;
                                                        i16 = i7;
                                                        i17 = i8;
                                                        i15 = 8;
                                                    }
                                                }
                                            } else {
                                                s57Var2 = s57Var3;
                                                objArr4 = objArr7;
                                                tq5Var3 = tq5Var4;
                                                i5 = length;
                                                i6 = i14;
                                                j3 = j5;
                                                i7 = i16;
                                                i8 = i17;
                                                j12 j12Var2 = (j12) objG2;
                                                Object objG5 = tq5Var5.g(j12Var2);
                                                n98 n98Var2 = j12Var2.Z;
                                                if (n98Var2 == null) {
                                                    n98Var2 = s57Var2;
                                                }
                                                if (n98Var2.e(j12Var2.i().f, objG5)) {
                                                    b().b(j12Var2);
                                                } else {
                                                    Object objG6 = tq5VarC.g(j12Var2);
                                                    if (objG6 != null) {
                                                        if (objG6 instanceof uq5) {
                                                            uq5 uq5Var5 = (uq5) objG6;
                                                            Object[] objArr11 = uq5Var5.b;
                                                            long[] jArr10 = uq5Var5.a;
                                                            int length4 = jArr10.length - 2;
                                                            if (length4 >= 0) {
                                                                int i24 = 0;
                                                                while (true) {
                                                                    long j8 = jArr10[i24];
                                                                    if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                        int i25 = 8 - ((~(i24 - length4)) >>> 31);
                                                                        for (int i26 = 0; i26 < i25; i26++) {
                                                                            if ((j8 & 255) < 128) {
                                                                                uq5Var.a(objArr11[(i24 << 3) + i26]);
                                                                                z = true;
                                                                            }
                                                                            j8 >>= 8;
                                                                        }
                                                                        if (i25 != 8) {
                                                                            break;
                                                                        }
                                                                        if (i24 == length4) {
                                                                            break;
                                                                        }
                                                                        i24++;
                                                                    }
                                                                    j5 = j3 >> 8;
                                                                    i17 = i8 + 1;
                                                                    jArr7 = jArr4;
                                                                    i15 = 8;
                                                                    s57Var3 = s57Var2;
                                                                    tq5Var4 = tq5Var3;
                                                                    objArr7 = objArr4;
                                                                    length = i5;
                                                                    i14 = i6;
                                                                    i16 = i7;
                                                                }
                                                            }
                                                        } else {
                                                            uq5Var.a(objG6);
                                                            z = true;
                                                        }
                                                    }
                                                }
                                            }
                                            this.k = false;
                                        } else {
                                            s57Var2 = s57Var3;
                                        }
                                        objArr4 = objArr7;
                                        tq5Var3 = tq5Var4;
                                        i5 = length;
                                        i6 = i14;
                                        j3 = j5;
                                        i7 = i16;
                                        i8 = i17;
                                        this.k = false;
                                    } finally {
                                    }
                                }
                                Object objG7 = tq5VarC.g(obj);
                                if (objG7 != null) {
                                    if (objG7 instanceof uq5) {
                                        uq5 uq5Var6 = (uq5) objG7;
                                        Object[] objArr12 = uq5Var6.b;
                                        long[] jArr11 = uq5Var6.a;
                                        int length5 = jArr11.length - 2;
                                        if (length5 >= 0) {
                                            int i27 = 0;
                                            while (true) {
                                                long j9 = jArr11[i27];
                                                if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i28 = 8 - ((~(i27 - length5)) >>> 31);
                                                    long j10 = j9;
                                                    for (int i29 = 0; i29 < i28; i29++) {
                                                        if ((j10 & 255) < 128) {
                                                            uq5Var.a(objArr12[(i27 << 3) + i29]);
                                                            z = true;
                                                        }
                                                        j10 >>= 8;
                                                    }
                                                    if (i28 != 8) {
                                                        break;
                                                    }
                                                    if (i27 == length5) {
                                                        break;
                                                    }
                                                    i27++;
                                                }
                                            }
                                        }
                                    } else {
                                        uq5Var.a(objG7);
                                        z = true;
                                    }
                                }
                                j5 = j3 >> 8;
                                i17 = i8 + 1;
                                jArr7 = jArr4;
                                i15 = 8;
                                s57Var3 = s57Var2;
                                tq5Var4 = tq5Var3;
                                objArr7 = objArr4;
                                length = i5;
                                i14 = i6;
                                i16 = i7;
                            } else {
                                jArr4 = jArr7;
                            }
                            s57Var2 = s57Var3;
                            objArr4 = objArr7;
                            tq5Var3 = tq5Var4;
                            i5 = length;
                            i6 = i14;
                            j3 = j5;
                            i7 = i16;
                            i8 = i17;
                            j5 = j3 >> 8;
                            i17 = i8 + 1;
                            jArr7 = jArr4;
                            i15 = 8;
                            s57Var3 = s57Var2;
                            tq5Var4 = tq5Var3;
                            objArr7 = objArr4;
                            length = i5;
                            i14 = i6;
                            i16 = i7;
                        }
                        jArr3 = jArr7;
                        s57Var = s57Var3;
                        objArr3 = objArr7;
                        tq5Var2 = tq5Var4;
                        int i30 = length;
                        int i31 = i14;
                        if (i16 != i15) {
                            break;
                        }
                        length = i30;
                        i4 = i31;
                    } else {
                        jArr3 = jArr7;
                        s57Var = s57Var3;
                        objArr3 = objArr7;
                        tq5Var2 = tq5Var4;
                        i4 = i14;
                    }
                    if (i4 == length) {
                        break;
                    }
                    i14 = i4 + 1;
                    jArr7 = jArr3;
                    s57Var3 = s57Var;
                    tq5Var4 = tq5Var2;
                    objArr7 = objArr3;
                }
            } else {
                c = 7;
                j = -9187201950435737472L;
                z = false;
            }
        } else {
            tq5 tq5Var6 = tq5Var4;
            c = 7;
            j = -9187201950435737472L;
            Iterator it3 = set.iterator();
            boolean z5 = false;
            while (it3.hasNext()) {
                Object next = it3.next();
                if ((next instanceof zj8) && !((zj8) next).f(2)) {
                    it = it3;
                } else if (this.k) {
                    it = it3;
                    i = 0;
                    boolean z6 = z5;
                    objG = tq5VarC.g(next);
                    if (objG != null) {
                    }
                    z5 = z6;
                } else {
                    tq5 tq5Var7 = tq5Var6;
                    if (tq5Var7.c(next)) {
                        this.k = true;
                        try {
                            Object objG8 = tq5Var7.g(next);
                            if (objG8 == null) {
                                it = it3;
                                tq5Var6 = tq5Var7;
                                i = 0;
                                this.k = false;
                                boolean z62 = z5;
                                objG = tq5VarC.g(next);
                                if (objG != null) {
                                    if (objG instanceof uq5) {
                                        uq5 uq5Var7 = (uq5) objG;
                                        Object[] objArr13 = uq5Var7.b;
                                        long[] jArr12 = uq5Var7.a;
                                        int length6 = jArr12.length - 2;
                                        if (length6 >= 0) {
                                            int i32 = i;
                                            while (true) {
                                                long j11 = jArr12[i32];
                                                if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i33 = 8 - ((~(i32 - length6)) >>> 31);
                                                    long j12 = j11;
                                                    for (int i34 = i; i34 < i33; i34++) {
                                                        if ((j12 & 255) < 128) {
                                                            uq5Var.a(objArr13[(i32 << 3) + i34]);
                                                            z62 = true;
                                                        }
                                                        j12 >>= 8;
                                                    }
                                                    if (i33 != 8) {
                                                        break;
                                                    }
                                                    if (i32 == length6) {
                                                        break;
                                                    }
                                                    i32++;
                                                }
                                            }
                                        }
                                    } else {
                                        uq5Var.a(objG);
                                        z62 = true;
                                    }
                                }
                                z5 = z62;
                            } else {
                                if (objG8 instanceof uq5) {
                                    uq5 uq5Var8 = (uq5) objG8;
                                    Object[] objArr14 = uq5Var8.b;
                                    long[] jArr13 = uq5Var8.a;
                                    int length7 = jArr13.length - 2;
                                    if (length7 >= 0) {
                                        boolean z7 = z5;
                                        int i35 = 0;
                                        while (true) {
                                            long j13 = jArr13[i35];
                                            long[] jArr14 = jArr13;
                                            if ((((~j13) << 7) & j13 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                int i36 = 8 - ((~(i35 - length7)) >>> 31);
                                                int i37 = 0;
                                                while (i37 < i36) {
                                                    if ((j13 & 255) < 128) {
                                                        it2 = it3;
                                                        j12 j12Var3 = (j12) objArr14[(i35 << 3) + i37];
                                                        j12Var3.getClass();
                                                        tq5Var = tq5Var7;
                                                        Object objG9 = tq5Var5.g(j12Var3);
                                                        i2 = i37;
                                                        n98 n98Var3 = j12Var3.Z;
                                                        if (n98Var3 == null) {
                                                            n98Var3 = s57Var3;
                                                        }
                                                        objArr2 = objArr14;
                                                        if (n98Var3.e(j12Var3.i().f, objG9)) {
                                                            j2 = j13;
                                                            jArr2 = jArr14;
                                                            b().b(j12Var3);
                                                        } else {
                                                            Object objG10 = tq5VarC.g(j12Var3);
                                                            if (objG10 != null) {
                                                                if (objG10 instanceof uq5) {
                                                                    uq5 uq5Var9 = (uq5) objG10;
                                                                    Object[] objArr15 = uq5Var9.b;
                                                                    long[] jArr15 = uq5Var9.a;
                                                                    int length8 = jArr15.length - 2;
                                                                    j2 = j13;
                                                                    if (length8 >= 0) {
                                                                        int i38 = 0;
                                                                        boolean z8 = z7;
                                                                        while (true) {
                                                                            long j14 = jArr15[i38];
                                                                            boolean z9 = z8;
                                                                            jArr2 = jArr14;
                                                                            if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                                int i39 = 8 - ((~(i38 - length8)) >>> 31);
                                                                                long j15 = j14;
                                                                                for (int i40 = 0; i40 < i39; i40++) {
                                                                                    if ((j15 & 255) < 128) {
                                                                                        uq5Var.a(objArr15[(i38 << 3) + i40]);
                                                                                        z9 = true;
                                                                                    }
                                                                                    j15 >>= 8;
                                                                                }
                                                                                if (i39 != 8) {
                                                                                    z3 = z9;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            z8 = z9;
                                                                            if (i38 == length8) {
                                                                                z7 = z8;
                                                                                break;
                                                                            }
                                                                            i38++;
                                                                            jArr14 = jArr2;
                                                                        }
                                                                    }
                                                                    z3 = z7;
                                                                } else {
                                                                    j2 = j13;
                                                                    jArr2 = jArr14;
                                                                    uq5Var.a(objG10);
                                                                    z3 = true;
                                                                }
                                                                z7 = z3;
                                                            } else {
                                                                j2 = j13;
                                                            }
                                                            jArr2 = jArr14;
                                                            z3 = z7;
                                                            z7 = z3;
                                                        }
                                                    } else {
                                                        it2 = it3;
                                                        tq5Var = tq5Var7;
                                                        i2 = i37;
                                                        objArr2 = objArr14;
                                                        j2 = j13;
                                                        jArr2 = jArr14;
                                                    }
                                                    j13 = j2 >> 8;
                                                    i37 = i2 + 1;
                                                    it3 = it2;
                                                    objArr14 = objArr2;
                                                    tq5Var7 = tq5Var;
                                                    jArr14 = jArr2;
                                                }
                                                it = it3;
                                                tq5Var6 = tq5Var7;
                                                objArr = objArr14;
                                                jArr = jArr14;
                                                if (i36 != 8) {
                                                    break;
                                                }
                                            } else {
                                                it = it3;
                                                tq5Var6 = tq5Var7;
                                                objArr = objArr14;
                                                jArr = jArr14;
                                            }
                                            if (i35 == length7) {
                                                break;
                                            }
                                            i35++;
                                            it3 = it;
                                            objArr14 = objArr;
                                            tq5Var7 = tq5Var6;
                                            jArr13 = jArr;
                                        }
                                        z5 = z7;
                                    }
                                } else {
                                    it = it3;
                                    tq5Var6 = tq5Var7;
                                    j12 j12Var4 = (j12) objG8;
                                    Object objG11 = tq5Var5.g(j12Var4);
                                    n98 n98Var4 = j12Var4.Z;
                                    if (n98Var4 == null) {
                                        n98Var4 = s57Var3;
                                    }
                                    if (n98Var4.e(j12Var4.i().f, objG11)) {
                                        b().b(j12Var4);
                                    } else {
                                        Object objG12 = tq5VarC.g(j12Var4);
                                        if (objG12 == null) {
                                            z2 = z5;
                                            z5 = z2;
                                        } else {
                                            if (objG12 instanceof uq5) {
                                                uq5 uq5Var10 = (uq5) objG12;
                                                Object[] objArr16 = uq5Var10.b;
                                                long[] jArr16 = uq5Var10.a;
                                                int length9 = jArr16.length - 2;
                                                if (length9 >= 0) {
                                                    boolean z10 = z5;
                                                    int i41 = 0;
                                                    while (true) {
                                                        long j16 = jArr16[i41];
                                                        if ((((~j16) << 7) & j16 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                            int i42 = 8 - ((~(i41 - length9)) >>> 31);
                                                            long j17 = j16;
                                                            for (int i43 = 0; i43 < i42; i43++) {
                                                                if ((j17 & 255) < 128) {
                                                                    uq5Var.a(objArr16[(i41 << 3) + i43]);
                                                                    z10 = true;
                                                                }
                                                                j17 >>= 8;
                                                            }
                                                            if (i42 != 8) {
                                                                z2 = z10;
                                                                break;
                                                            }
                                                        }
                                                        if (i41 == length9) {
                                                            z5 = z10;
                                                            break;
                                                        }
                                                        i41++;
                                                    }
                                                    z2 = z5;
                                                }
                                            } else {
                                                uq5Var.a(objG12);
                                                z2 = true;
                                            }
                                            z5 = z2;
                                        }
                                    }
                                }
                                i = 0;
                                this.k = false;
                                boolean z622 = z5;
                                objG = tq5VarC.g(next);
                                if (objG != null) {
                                }
                                z5 = z622;
                            }
                        } finally {
                        }
                    } else {
                        tq5Var6 = tq5Var7;
                        it = it3;
                        i = 0;
                        boolean z6222 = z5;
                        objG = tq5VarC.g(next);
                        if (objG != null) {
                        }
                        z5 = z6222;
                    }
                }
                it3 = it;
            }
            z = z5;
        }
        if (!this.k && b().Z != 0) {
            dr5 dr5VarB = b();
            Object[] objArr17 = dr5VarB.X;
            int i44 = dr5VarB.Z;
            for (int i45 = 0; i45 < i44; i45++) {
                j12 j12Var5 = (j12) objArr17[i45];
                tq5 tq5VarA = a();
                int iHashCode = Long.hashCode(g98.h().g());
                Object objG13 = c().g(j12Var5);
                if (objG13 != null) {
                    if (objG13 instanceof uq5) {
                        uq5 uq5Var11 = (uq5) objG13;
                        Object[] objArr18 = uq5Var11.b;
                        long[] jArr17 = uq5Var11.a;
                        int length10 = jArr17.length - 2;
                        if (length10 >= 0) {
                            while (true) {
                                long j18 = jArr17[i3];
                                if ((((~j18) << c) & j18 & j) != j) {
                                    int i46 = 8 - ((~(i3 - length10)) >>> 31);
                                    long j19 = j18;
                                    for (int i47 = 0; i47 < i46; i47++) {
                                        if ((j19 & 255) < 128) {
                                            Object obj2 = objArr18[(i3 << 3) + i47];
                                            hq5 hq5Var = (hq5) tq5VarA.g(obj2);
                                            if (hq5Var == null) {
                                                hq5Var = new hq5();
                                                tq5VarA.m(obj2, hq5Var);
                                            }
                                            e(j12Var5, iHashCode, obj2, hq5Var);
                                        }
                                        j19 >>= 8;
                                    }
                                    if (i46 == 8) {
                                        break;
                                    }
                                }
                                i3 = i3 != length10 ? i3 + 1 : 0;
                            }
                        }
                    } else {
                        hq5 hq5Var2 = (hq5) tq5VarA.g(objG13);
                        if (hq5Var2 == null) {
                            hq5Var2 = new hq5();
                            tq5VarA.m(objG13, hq5Var2);
                        }
                        e(j12Var5, iHashCode, objG13, hq5Var2);
                    }
                }
            }
            b().g();
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(Object obj, int i, Object obj2, hq5 hq5Var) {
        int i2;
        if (this.l > 0) {
            return;
        }
        int iC = hq5Var.c(obj);
        if (iC < 0) {
            iC = ~iC;
            i2 = -1;
        } else {
            i2 = hq5Var.c[iC];
        }
        hq5Var.b[iC] = obj;
        hq5Var.c[iC] = i;
        if ((obj instanceof j12) && i2 != i) {
            i12 i12VarI = ((j12) obj).i();
            this.p.m(obj, i12VarI.f);
            hq5 hq5Var2 = i12VarI.e;
            tq5 tq5Var = this.n;
            q42.U(tq5Var, obj);
            Object[] objArr = hq5Var2.b;
            long[] jArr = hq5Var2.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i3 = 0;
                while (true) {
                    long j = jArr[i3];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i4 = 8 - ((~(i3 - length)) >>> 31);
                        for (int i5 = 0; i5 < i4; i5++) {
                            if ((j & 255) < 128) {
                                yj8 yj8Var = (yj8) objArr[(i3 << 3) + i5];
                                if (yj8Var instanceof zj8) {
                                    ((zj8) yj8Var).g(2);
                                }
                                q42.j(tq5Var, yj8Var, obj);
                            }
                            j >>= 8;
                        }
                        if (i4 != 8) {
                            break;
                        } else if (i3 == length) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                }
            }
        }
        if (i2 == -1) {
            if (obj instanceof zj8) {
                ((zj8) obj).g(2);
            }
            q42.j(c(), obj, obj2);
        }
    }

    public final void f(Object obj, Object obj2) {
        q42.T(c(), obj2, obj);
        if (!(obj2 instanceof j12) || c().c(obj2)) {
            return;
        }
        q42.U(this.n, obj2);
        this.p.k(obj2);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(r46 r46Var) {
        long[] jArr;
        long[] jArr2;
        long j;
        char c;
        long j2;
        int i;
        long j3;
        tq5 tq5VarA = a();
        long[] jArr3 = tq5VarA.a;
        int length = jArr3.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j4 = jArr3[i2];
            char c2 = 7;
            long j5 = -9187201950435737472L;
            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8;
                int i4 = 8 - ((~(i2 - length)) >>> 31);
                int i5 = 0;
                while (i5 < i4) {
                    if ((j4 & 255) < 128) {
                        int i6 = (i2 << 3) + i5;
                        Object obj = tq5VarA.b[i6];
                        c = c2;
                        hq5 hq5Var = (hq5) tq5VarA.c[i6];
                        j2 = j5;
                        Boolean bool = (Boolean) r46Var.b(obj);
                        if (bool.booleanValue()) {
                            Object[] objArr = hq5Var.b;
                            int[] iArr = hq5Var.c;
                            long[] jArr4 = hq5Var.a;
                            int i7 = i3;
                            int length2 = jArr4.length - 2;
                            if (length2 >= 0) {
                                jArr2 = jArr3;
                                j = j4;
                                int i8 = 0;
                                while (true) {
                                    long j6 = jArr4[i8];
                                    long[] jArr5 = jArr4;
                                    if ((((~j6) << c) & j6 & j2) != j2) {
                                        int i9 = 8 - ((~(i8 - length2)) >>> 31);
                                        int i10 = 0;
                                        while (i10 < i9) {
                                            if ((j6 & 255) < 128) {
                                                int i11 = (i8 << 3) + i10;
                                                j3 = j6;
                                                Object obj2 = objArr[i11];
                                                int i12 = iArr[i11];
                                                f(obj, obj2);
                                            } else {
                                                j3 = j6;
                                            }
                                            i10++;
                                            j6 = j3 >> i7;
                                        }
                                        if (i9 != i7) {
                                            break;
                                        }
                                    }
                                    if (i8 == length2) {
                                        break;
                                    }
                                    i8++;
                                    jArr4 = jArr5;
                                    i7 = 8;
                                }
                            } else {
                                jArr2 = jArr3;
                                j = j4;
                            }
                            if (bool.booleanValue()) {
                                tq5VarA.l(i6);
                            }
                            i = 8;
                        }
                    } else {
                        jArr2 = jArr3;
                        j = j4;
                        c = c2;
                        j2 = j5;
                        i = i3;
                    }
                    i5++;
                    i3 = i;
                    j4 = j >> i;
                    c2 = c;
                    j5 = j2;
                    jArr3 = jArr2;
                }
                jArr = jArr3;
                if (i4 != i3) {
                    return;
                }
            } else {
                jArr = jArr3;
            }
            if (i2 == length) {
                return;
            }
            i2++;
            jArr3 = jArr;
        }
    }
}
