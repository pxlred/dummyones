package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class iz4 extends ud6 implements bn5, q46, e85 {
    public static final wr4 w0 = new wr4(28);
    public static final wr4 x0 = new wr4(29);
    public gz4 j0;
    public h13 k0;
    public v13 l0;
    public h13 m0;
    public vd6 n0;
    public tq5 o0;
    public boolean p0;
    public tq5 q0;
    public boolean r0;
    public boolean s0;
    public final jz4 t0 = new jz4(this, 0);
    public o80 u0;
    public tq5 v0;

    public static void k1(yv5 yv5Var) {
        q74 q74Var;
        yv5 yv5Var2 = yv5Var.z0;
        p74 p74Var = yv5Var.y0;
        if (!tt3.o0(yv5Var2 != null ? yv5Var2.y0 : null, p74Var)) {
            p74Var.K0.p.C0.f();
            return;
        }
        vd vdVarY = p74Var.K0.p.y();
        if (vdVarY == null || (q74Var = ((a85) vdVarY).C0) == null) {
            return;
        }
        q74Var.f();
    }

    @Override // defpackage.q46
    public boolean K() {
        return f1().H();
    }

    @Override // defpackage.e85
    public final c85 L0(int i, int i2, Map map, h13 h13Var, h13 h13Var2) {
        if ((i & (-16777216)) != 0 || ((-16777216) & i2) != 0) {
            gq3.b("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new hz4(i, i2, map, h13Var, h13Var2, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Q0(p74 p74Var, ze3 ze3Var) {
        char c;
        long j;
        long j2;
        long j3;
        long[] jArr;
        long[] jArr2;
        long j4;
        int i;
        char c2;
        long j5;
        long j6;
        int i2;
        int i3;
        int i4;
        tq5 tq5Var = this.v0;
        char c3 = 7;
        long j7 = -9187201950435737472L;
        int i5 = 8;
        if (tq5Var != null) {
            Object[] objArr = tq5Var.c;
            long[] jArr3 = tq5Var.a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i6 = 0;
                long j8 = 128;
                while (true) {
                    long j9 = jArr3[i6];
                    j2 = 255;
                    if ((((~j9) << c3) & j9 & j7) != j7) {
                        int i7 = 8 - ((~(i6 - length)) >>> 31);
                        int i8 = 0;
                        while (i8 < i7) {
                            if ((j9 & 255) < j8) {
                                c2 = c3;
                                uq5 uq5Var = (uq5) objArr[(i6 << 3) + i8];
                                j5 = j7;
                                Object[] objArr2 = uq5Var.b;
                                long[] jArr4 = uq5Var.a;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    j6 = j8;
                                    int i9 = 0;
                                    int i10 = i5;
                                    while (true) {
                                        int i11 = length2;
                                        long j10 = jArr4[i9];
                                        jArr2 = jArr3;
                                        j4 = j9;
                                        if ((((~j10) << c2) & j10 & j5) != j5) {
                                            int i12 = 8 - ((~(i9 - i11)) >>> 31);
                                            int i13 = 0;
                                            while (i13 < i12) {
                                                if ((j10 & 255) < j6) {
                                                    int i14 = (i9 << 3) + i13;
                                                    p74 p74Var2 = (p74) ((yw9) objArr2[i14]).get();
                                                    i3 = i13;
                                                    if (p74Var2 != null) {
                                                        boolean zH = p74Var2.H();
                                                        i4 = i8;
                                                        if (zH) {
                                                        }
                                                    } else {
                                                        i4 = i8;
                                                    }
                                                    uq5Var.m(i14);
                                                } else {
                                                    i3 = i13;
                                                    i4 = i8;
                                                }
                                                j10 >>= i10;
                                                i13 = i3 + 1;
                                                i8 = i4;
                                            }
                                            i = i8;
                                            if (i12 != i10) {
                                                break;
                                            }
                                        } else {
                                            i = i8;
                                        }
                                        length2 = i11;
                                        if (i9 == length2) {
                                            break;
                                        }
                                        i9++;
                                        jArr3 = jArr2;
                                        j9 = j4;
                                        i8 = i;
                                        i10 = 8;
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    j4 = j9;
                                    i = i8;
                                    j6 = j8;
                                }
                                i2 = 8;
                            } else {
                                jArr2 = jArr3;
                                j4 = j9;
                                i = i8;
                                c2 = c3;
                                j5 = j7;
                                j6 = j8;
                                i2 = i5;
                            }
                            i5 = i2;
                            j9 = j4 >> i2;
                            c3 = c2;
                            j7 = j5;
                            j8 = j6;
                            i8 = i + 1;
                            jArr3 = jArr2;
                        }
                        jArr = jArr3;
                        c = c3;
                        j = j7;
                        j3 = j8;
                        if (i7 != i5) {
                            break;
                        }
                    } else {
                        jArr = jArr3;
                        c = c3;
                        j = j7;
                        j3 = j8;
                    }
                    if (i6 == length) {
                        break;
                    }
                    i6++;
                    c3 = c;
                    j7 = j;
                    j8 = j3;
                    jArr3 = jArr;
                    i5 = 8;
                }
            } else {
                c = 7;
                j = -9187201950435737472L;
                j2 = 255;
                j3 = 128;
            }
        }
        tq5 tq5Var2 = this.v0;
        if (tq5Var2 != null) {
            long[] jArr5 = tq5Var2.a;
            int length3 = jArr5.length - 2;
            if (length3 >= 0) {
                int i15 = 0;
                while (true) {
                    long j11 = jArr5[i15];
                    if ((((~j11) << c) & j11 & j) != j) {
                        int i16 = 8 - ((~(i15 - length3)) >>> 31);
                        for (int i17 = 0; i17 < i16; i17++) {
                            if ((j11 & j2) < j3) {
                                int i18 = (i15 << 3) + i17;
                                if (((uq5) tq5Var2.c[i18]).g()) {
                                    tq5Var2.l(i18);
                                }
                            }
                            j11 >>= 8;
                        }
                        if (i16 != 8) {
                            break;
                        }
                    }
                    if (i15 == length3) {
                        break;
                    } else {
                        i15++;
                    }
                }
            }
        }
        tq5 tq5Var3 = this.v0;
        if (tq5Var3 == null) {
            tq5Var3 = new tq5();
            this.v0 = tq5Var3;
        }
        Object objG = tq5Var3.g(ze3Var);
        if (objG == null) {
            objG = new uq5();
            tq5Var3.m(ze3Var, objG);
        }
        ((uq5) objG).k(new yw9(p74Var));
    }

    public abstract int U0(rd rdVar);

    /* JADX WARN: Multi-variable type inference failed */
    public final void V0(final vd6 vd6Var, final long j, final long j2) {
        boolean z;
        char c;
        long j3;
        long j4;
        long j5;
        p74 p74Var;
        boolean z2;
        int i;
        char c2;
        long j6;
        s46 snapshotObserver;
        tq5 tq5Var = this.v0;
        o80 o80Var = this.u0;
        if (o80Var == null) {
            o80Var = new o80();
            this.u0 = o80Var;
        }
        o80 o80Var2 = o80Var;
        p46 p46Var = f1().r0;
        if (p46Var != null && (snapshotObserver = ((rg) p46Var).getSnapshotObserver()) != null) {
            snapshotObserver.a.c(vd6Var, w0, new f13() { // from class: fz4
                @Override // defpackage.f13
                public final Object a() {
                    iz4 iz4Var = this.X;
                    iz4Var.j1().Y = false;
                    iz4Var.j1().Z = j;
                    iz4Var.j1().h0 = j2;
                    h13 h13VarG = vd6Var.X.g();
                    if (h13VarG != null) {
                        h13VarG.b(iz4Var.j1());
                    }
                    return dj9.a;
                }
            });
        }
        boolean zY0 = y0();
        uq5 uq5Var = (uq5) o80Var2.e;
        uq5 uq5Var2 = (uq5) o80Var2.f;
        int i2 = o80Var2.a;
        for (int i3 = 0; i3 < i2; i3++) {
            byte b = ((byte[]) o80Var2.d)[i3];
            if (b == 3) {
                ze3 ze3Var = ((ze3[]) o80Var2.b)[i3];
                ze3Var.getClass();
                uq5Var2.k(ze3Var);
            } else if (b != 0 && tq5Var != null) {
                ze3 ze3Var2 = ((ze3[]) o80Var2.b)[i3];
                ze3Var2.getClass();
                uq5 uq5Var3 = (uq5) tq5Var.k(ze3Var2);
                if (uq5Var3 != null) {
                    uq5Var.j(uq5Var3);
                }
            }
        }
        int i4 = o80Var2.a;
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            byte[] bArr = (byte[]) o80Var2.d;
            if (bArr[i6] == 2) {
                i5++;
            } else if (i5 > 0) {
                ze3[] ze3VarArr = (ze3[]) o80Var2.b;
                ze3VarArr[i6 - i5] = ze3VarArr[i6];
            }
            bArr[i6] = 2;
        }
        int i7 = o80Var2.a;
        for (int i8 = i7 - i5; i8 < i7; i8++) {
            ((ze3[]) o80Var2.b)[i8] = null;
        }
        o80Var2.a -= i5;
        iz4 iz4VarH1 = h1();
        Object[] objArr = uq5Var2.b;
        long[] jArr = uq5Var2.a;
        int length = jArr.length - 2;
        char c3 = 7;
        long j7 = -9187201950435737472L;
        int i9 = 8;
        if (length >= 0) {
            j4 = 128;
            int i10 = 0;
            while (true) {
                long j8 = jArr[i10];
                j5 = 255;
                if ((((~j8) << c3) & j8 & j7) != j7) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    int i12 = 0;
                    while (i12 < i11) {
                        if ((j8 & 255) < 128) {
                            c2 = c3;
                            ze3 ze3Var3 = (ze3) objArr[(i10 << 3) + i12];
                            j6 = j7;
                            iz4 iz4Var = iz4VarH1 == null ? this : iz4VarH1;
                            i = i9;
                            iz4 iz4Var2 = iz4Var;
                            while (true) {
                                o80 o80Var3 = iz4Var2.u0;
                                if (o80Var3 != null) {
                                    z2 = zY0;
                                    if (!rt.v0((ze3[]) o80Var3.b, ze3Var3)) {
                                        break;
                                        break;
                                    }
                                    break;
                                }
                                z2 = zY0;
                                iz4 iz4VarH12 = iz4Var2.h1();
                                if (iz4VarH12 == null) {
                                    break;
                                }
                                iz4Var2 = iz4VarH12;
                                zY0 = z2;
                            }
                            tq5 tq5Var2 = iz4Var2.v0;
                            uq5 uq5Var4 = tq5Var2 != null ? (uq5) tq5Var2.k(ze3Var3) : null;
                            if (uq5Var4 != null) {
                                iz4Var.l1(uq5Var4);
                            }
                        } else {
                            z2 = zY0;
                            i = i9;
                            c2 = c3;
                            j6 = j7;
                        }
                        j8 >>= i;
                        i12++;
                        c3 = c2;
                        j7 = j6;
                        i9 = i;
                        zY0 = z2;
                    }
                    z = zY0;
                    c = c3;
                    j3 = j7;
                    if (i11 != i9) {
                        break;
                    }
                } else {
                    z = zY0;
                    c = c3;
                    j3 = j7;
                }
                if (i10 == length) {
                    break;
                }
                i10++;
                c3 = c;
                j7 = j3;
                zY0 = z;
                i9 = 8;
            }
        } else {
            z = zY0;
            c = 7;
            j3 = -9187201950435737472L;
            j4 = 128;
            j5 = 255;
        }
        uq5Var2.b();
        Object[] objArr2 = uq5Var.b;
        long[] jArr2 = uq5Var.a;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i13 = 0;
            while (true) {
                long j9 = jArr2[i13];
                if ((((~j9) << c) & j9 & j3) != j3) {
                    int i14 = 8 - ((~(i13 - length2)) >>> 31);
                    for (int i15 = 0; i15 < i14; i15++) {
                        if ((j9 & j5) < j4 && (p74Var = (p74) ((yw9) objArr2[(i13 << 3) + i15]).get()) != null) {
                            if (z) {
                                p74Var.T(false);
                            } else {
                                p74Var.V(false);
                            }
                        }
                        j9 >>= 8;
                    }
                    if (i14 != 8) {
                        break;
                    }
                }
                if (i13 == length2) {
                    break;
                } else {
                    i13++;
                }
            }
        }
        uq5Var.b();
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0124 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Y0(c85 c85Var) {
        long j;
        char c;
        long j2;
        long j3;
        tq5 tq5Var;
        long[] jArr;
        Object[] objArr;
        Object[] objArr2;
        long[] jArr2;
        Object[] objArr3;
        Object[] objArr4;
        int i;
        boolean z;
        long j4;
        if (this.s0) {
            return;
        }
        h13 h13VarG = c85Var.g();
        v13 v13VarF = c85Var.f();
        h13 h13VarE = c85Var.e();
        long jD = 0;
        gz4 gz4Var = null;
        if (v13VarF == null) {
            long jI = 9223372034707292159L;
            if (h13VarG == null) {
                n1();
                this.k0 = null;
                this.l0 = null;
                this.m0 = null;
                gz4 gz4Var2 = this.j0;
                if (gz4Var2 != null) {
                    gz4Var2.Y = false;
                }
                if (gz4Var2 != null) {
                    gz4Var2.Z = 9223372034707292159L;
                    return;
                }
                return;
            }
            this.l0 = null;
            this.m0 = null;
            boolean z2 = this.k0 != h13VarG;
            if (!z2 && j1().Y) {
                x64 x64VarA1 = a1();
                jI = t32.I(x64VarA1.R(0L));
                jD = x64VarA1.D();
                z2 = (ms3.b(jI, j1().Z) && us3.a(jD, j1().h0)) ? false : true;
            }
            if (z2) {
                vd6 vd6Var = this.n0;
                if (vd6Var != null) {
                    vd6Var.X = c85Var;
                } else {
                    vd6Var = new vd6(c85Var, this, null);
                    this.n0 = vd6Var;
                }
                V0(vd6Var, jI, jD);
                this.k0 = c85Var.g();
                return;
            }
            return;
        }
        if (v13VarF != this.l0 || h13VarE != this.m0) {
            this.l0 = v13VarF;
            this.m0 = h13VarE;
            n1();
            return;
        }
        tq5 tq5Var2 = this.q0;
        long j5 = -9187201950435737472L;
        int i2 = 8;
        if (tq5Var2 != null) {
            Object[] objArr5 = tq5Var2.c;
            long[] jArr3 = tq5Var2.a;
            j2 = 128;
            int length = jArr3.length - 2;
            if (length >= 0) {
                c = 7;
                int i3 = 0;
                while (true) {
                    long j6 = jArr3[i3];
                    j3 = 255;
                    if ((((~j6) << 7) & j6 & j5) != j5) {
                        int i4 = 8 - ((~(i3 - length)) >>> 31);
                        int i5 = 0;
                        while (i5 < i4) {
                            if ((j6 & 255) < 128) {
                                j4 = j5;
                                gz4 gz4Var3 = (gz4) objArr5[(i3 << 3) + i5];
                                if (gz4Var3.Y) {
                                    gz4Var = gz4Var3;
                                }
                            } else {
                                j4 = j5;
                            }
                            j6 >>= 8;
                            i5++;
                            j5 = j4;
                        }
                        j = j5;
                        if (i4 != 8) {
                            break;
                        }
                    } else {
                        j = j5;
                    }
                    if (i3 == length) {
                        break;
                    }
                    i3++;
                    j5 = j;
                }
                if (gz4Var != null) {
                    return;
                }
                x64 x64VarA12 = a1();
                long jI2 = t32.I(x64VarA12.R(0L));
                long jD2 = x64VarA12.D();
                if ((ms3.b(jI2, gz4Var.Z) && us3.a(jD2, gz4Var.h0)) || (tq5Var = this.q0) == null) {
                    return;
                }
                Object[] objArr6 = tq5Var.b;
                Object[] objArr7 = tq5Var.c;
                long[] jArr4 = tq5Var.a;
                int length2 = jArr4.length - 2;
                if (length2 < 0) {
                    return;
                }
                int i6 = 0;
                while (true) {
                    long j7 = jArr4[i6];
                    int i7 = i2;
                    if ((((~j7) << c) & j7 & j) != j) {
                        int i8 = 8 - ((~(i6 - length2)) >>> 31);
                        int i9 = 0;
                        while (i9 < i8) {
                            if ((j7 & j3) < j2) {
                                int i10 = (i6 << 3) + i9;
                                Object obj = objArr6[i10];
                                i = i7;
                                gz4 gz4Var4 = (gz4) objArr7[i10];
                                ze3 ze3Var = (ze3) obj;
                                jArr2 = jArr4;
                                if (gz4Var4.Y) {
                                    objArr3 = objArr6;
                                    objArr4 = objArr7;
                                    z = (us3.a(gz4Var4.h0, jD2) && ms3.b(gz4Var4.Z, jI2)) ? false : true;
                                    gz4Var4.h0 = jD2;
                                    gz4Var4.Z = jI2;
                                    gz4Var4.Y = false;
                                    if (!z) {
                                        o1(ze3Var);
                                    }
                                } else {
                                    objArr3 = objArr6;
                                    objArr4 = objArr7;
                                }
                                gz4Var4.h0 = jD2;
                                gz4Var4.Z = jI2;
                                gz4Var4.Y = false;
                                if (!z) {
                                }
                            } else {
                                jArr2 = jArr4;
                                objArr3 = objArr6;
                                objArr4 = objArr7;
                                i = i7;
                            }
                            j7 >>= i;
                            i9++;
                            objArr6 = objArr3;
                            jArr4 = jArr2;
                            i7 = i;
                            objArr7 = objArr4;
                        }
                        jArr = jArr4;
                        objArr = objArr6;
                        objArr2 = objArr7;
                        if (i8 != i7) {
                            return;
                        }
                    } else {
                        jArr = jArr4;
                        objArr = objArr6;
                        objArr2 = objArr7;
                    }
                    if (i6 == length2) {
                        return;
                    }
                    i6++;
                    objArr6 = objArr;
                    i2 = i7;
                    jArr4 = jArr;
                    objArr7 = objArr2;
                }
            } else {
                j = -9187201950435737472L;
                c = 7;
            }
        } else {
            j = -9187201950435737472L;
            c = 7;
            j2 = 128;
        }
        j3 = 255;
        if (gz4Var != null) {
        }
    }

    public abstract iz4 Z0();

    public abstract x64 a1();

    @Override // defpackage.bn5
    public final void e0(boolean z) {
        iz4 iz4VarH1 = h1();
        p74 p74VarF1 = iz4VarH1 != null ? iz4VarH1.f1() : null;
        if (tt3.o0(p74VarF1, f1())) {
            this.p0 = z;
            return;
        }
        if ((p74VarF1 != null ? p74VarF1.K0.d : null) != l74.Z) {
            if ((p74VarF1 != null ? p74VarF1.K0.d : null) != l74.h0) {
                return;
            }
        }
        this.p0 = z;
    }

    public abstract boolean e1();

    public abstract p74 f1();

    public abstract c85 g1();

    public abstract iz4 h1();

    public abstract long i1();

    public final gz4 j1() {
        gz4 gz4Var = this.j0;
        if (gz4Var != null) {
            return gz4Var;
        }
        gz4 gz4Var2 = new gz4(this, null);
        this.j0 = gz4Var2;
        return gz4Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l1(uq5 uq5Var) {
        p74 p74Var;
        Object[] objArr = uq5Var.b;
        long[] jArr = uq5Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128 && (p74Var = (p74) ((yw9) objArr[(i << 3) + i3]).get()) != null) {
                        if (y0()) {
                            p74Var.T(false);
                        } else {
                            p74Var.V(false);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public abstract void m1();

    /* JADX WARN: Removed duplicated region for block: B:24:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n1() {
        long j;
        lq5 lq5Var;
        o80 o80Var = this.u0;
        if (o80Var != null) {
            int i = o80Var.a;
            for (int i2 = 0; i2 < i; i2++) {
                ((ze3[]) o80Var.b)[i2] = null;
                ((float[]) o80Var.c)[i2] = Float.NaN;
                ((byte[]) o80Var.d)[i2] = 0;
            }
            o80Var.a = 0;
        }
        tq5 tq5Var = this.q0;
        long j2 = 255;
        if (tq5Var != null) {
            Object[] objArr = tq5Var.c;
            long[] jArr = tq5Var.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i3 = 0;
                while (true) {
                    long j3 = jArr[i3];
                    j = 128;
                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i4 = 8 - ((~(i3 - length)) >>> 31);
                        for (int i5 = 0; i5 < i4; i5++) {
                            if ((j3 & 255) < 128 && (lq5Var = ((gz4) objArr[(i3 << 3) + i5]).i0) != null) {
                                lq5Var.d();
                            }
                            j3 >>= 8;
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
            } else {
                j = 128;
            }
        }
        tq5 tq5Var2 = this.v0;
        if (tq5Var2 == null) {
            return;
        }
        Object[] objArr2 = tq5Var2.c;
        long[] jArr2 = tq5Var2.a;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i6 = 0;
            while (true) {
                long j4 = jArr2[i6];
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i7 = 8 - ((~(i6 - length2)) >>> 31);
                    int i8 = 0;
                    while (i8 < i7) {
                        if ((j4 & j2) < j) {
                            l1((uq5) objArr2[(i6 << 3) + i8]);
                        }
                        j4 >>= 8;
                        i8++;
                        j2 = 255;
                    }
                    if (i7 != 8) {
                        break;
                    }
                    if (i6 == length2) {
                        break;
                    }
                    i6++;
                    j2 = 255;
                }
            }
        }
        tq5Var2.a();
    }

    public final void o1(ze3 ze3Var) {
        int iQ0;
        o80 o80Var = this.u0;
        if (o80Var != null && (iQ0 = rt.Q0((ze3[]) o80Var.b, ze3Var)) >= 0) {
            ze3[] ze3VarArr = (ze3[]) o80Var.b;
            int i = iQ0 + 1;
            rt.y0(iQ0, i, o80Var.a, ze3VarArr, ze3VarArr);
            ze3[] ze3VarArr2 = (ze3[]) o80Var.b;
            int i2 = o80Var.a;
            ze3VarArr2[i2 - 1] = null;
            float[] fArr = (float[]) o80Var.c;
            System.arraycopy(fArr, i, fArr, iQ0, i2 - i);
            byte[] bArr = (byte[]) o80Var.d;
            rt.w0(iQ0, i, o80Var.a, bArr, bArr);
            o80Var.a--;
        }
        tq5 tq5Var = this.v0;
        uq5 uq5Var = tq5Var != null ? (uq5) tq5Var.g(ze3Var) : null;
        if (uq5Var != null) {
            l1(uq5Var);
            uq5Var.b();
        }
        tq5 tq5Var2 = this.q0;
        gz4 gz4Var = tq5Var2 != null ? (gz4) tq5Var2.g(ze3Var) : null;
        lq5 lq5Var = gz4Var != null ? gz4Var.i0 : null;
        if (lq5Var != null) {
            while (lq5Var.j()) {
                o1((ze3) lq5Var.l(lq5Var.b - 1));
            }
        }
    }

    @Override // defpackage.ud6
    public final int u0(rd rdVar) {
        int iU0;
        if (!e1() || (iU0 = U0(rdVar)) == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        boolean z = rdVar instanceof sp9;
        long j = this.i0;
        return iU0 + ((int) (z ? j >> 32 : 4294967295L & j));
    }

    @Override // defpackage.kt3
    public boolean y0() {
        return false;
    }
}
