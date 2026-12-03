package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sc7 {
    public final ks3 a;
    public final rg b;
    public final yy2 c;
    public final z89 d;
    public final lq5 e;
    public boolean f;
    public boolean g;
    public boolean h;
    public gg i;
    public long j;
    public final vy5 k;
    public final pp2 l;

    public sc7(yp5 yp5Var, rg rgVar) {
        this.a = yp5Var;
        this.b = rgVar;
        yy2 yy2Var = new yy2((byte) 10);
        yy2Var.Z = new long[192];
        yy2Var.h0 = new long[192];
        this.c = yy2Var;
        this.d = new z89();
        this.e = new lq5();
        this.j = -1L;
        this.k = new vy5(this, (byte) 16);
        this.l = new pp2();
    }

    public static boolean c(yv5 yv5Var) {
        o46 o46Var = yv5Var.X0;
        return (o46Var == null || i52.H(((y63) o46Var).b())) ? false : true;
    }

    public static long f(p74 p74Var) {
        go0 go0Var = p74Var.J0;
        yv5 yv5Var = (yv5) go0Var.e;
        long jD = 0;
        for (yv5 yv5Var2 = (lq3) go0Var.d; yv5Var2 != null && yv5Var2 != yv5Var; yv5Var2 = yv5Var2.A0) {
            if (c(yv5Var2)) {
                return 9223372034707292159L;
            }
            jD = ms3.d(jD, yv5Var2.J0);
        }
        return jD;
    }

    public static void i(p74 p74Var) {
        if (!p74Var.Z || c((yv5) p74Var.J0.e)) {
            return;
        }
        p74Var.Z = false;
        if (p74Var.i0) {
            p74Var.h0 = f(p74Var);
            p74Var.i0 = false;
        }
        if (ms3.b(p74Var.h0, 9223372034707292159L)) {
            return;
        }
        dr5 dr5VarZ = p74Var.z();
        Object[] objArr = dr5VarZ.X;
        int i = dr5VarZ.Z;
        for (int i2 = 0; i2 < i; i2++) {
            i((p74) objArr[i2]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0219  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        boolean z;
        long j;
        yy2 yy2Var;
        int i;
        long j2;
        long j3;
        int i2;
        long j4;
        long[] jArr;
        long j5;
        long j6;
        gg ggVar = this.i;
        if (ggVar != null) {
            this.b.removeCallbacks(ggVar);
            this.i = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z2 = this.f;
        boolean z3 = z2 || this.g;
        yy2 yy2Var2 = this.c;
        boolean z4 = true;
        z89 z89Var = this.d;
        if (z2) {
            this.f = false;
            lq5 lq5Var = this.e;
            Object[] objArr = lq5Var.a;
            int i3 = lq5Var.b;
            for (int i4 = 0; i4 < i3; i4++) {
                ((f13) objArr[i4]).a();
            }
            long[] jArr2 = (long[]) yy2Var2.Z;
            int i5 = yy2Var2.Y;
            int i6 = 0;
            while (i6 < jArr2.length - 2 && i6 < i5) {
                long j7 = jArr2[i6 + 2];
                boolean z5 = z4;
                int i7 = i5;
                if ((((int) (j7 >> 60)) & 1) != 0) {
                    long j8 = jArr2[i6];
                    long j9 = jArr2[i6 + 1];
                    y89 y89Var = (y89) z89Var.a.b(((int) j7) & 33554431);
                    while (y89Var != null) {
                        y89 y89Var2 = y89Var.d;
                        boolean z6 = z3;
                        long j10 = y89Var.g;
                        boolean z7 = (jCurrentTimeMillis - j10 >= 0 || j10 == Long.MIN_VALUE) ? z5 : false;
                        y89Var.e = j8;
                        y89Var.f = j9;
                        if (z7) {
                            y89Var.g = jCurrentTimeMillis;
                            j5 = j8;
                            j6 = j9;
                            y89Var.a(j5, j6, z89Var.d, z89Var.e, z89Var.g);
                        } else {
                            j5 = j8;
                            j6 = j9;
                        }
                        y89Var = y89Var2;
                        j8 = j5;
                        j9 = j6;
                        z3 = z6;
                    }
                }
                i6 += 3;
                z4 = z5;
                i5 = i7;
                z3 = z3;
            }
            z = z3;
            j = 0;
            long[] jArr3 = (long[]) yy2Var2.Z;
            int i8 = yy2Var2.Y;
            for (int i9 = 0; i9 < jArr3.length - 2 && i9 < i8; i9 += 3) {
                int i10 = i9 + 2;
                jArr3[i10] = jArr3[i10] & (-1152921504606846977L);
            }
        } else {
            z = z3;
            j = 0;
        }
        if (this.g) {
            this.g = false;
            long j11 = z89Var.d;
            long j12 = z89Var.e;
            float[] fArr = z89Var.g;
            yp5 yp5Var = z89Var.a;
            j2 = 128;
            Object[] objArr2 = yp5Var.c;
            long[] jArr4 = yp5Var.a;
            int length = jArr4.length - 2;
            if (length >= 0) {
                int i11 = 0;
                int i12 = 8;
                j3 = 255;
                while (true) {
                    long j13 = j11;
                    long j14 = jArr4[i11];
                    int i13 = i12;
                    yy2Var = yy2Var2;
                    if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i14 = 8 - ((~(i11 - length)) >>> 31);
                        long j15 = j14;
                        int i15 = 0;
                        while (i15 < i14) {
                            if ((j15 & 255) < 128) {
                                y89 y89Var3 = (y89) objArr2[(i11 << 3) + i15];
                                while (y89Var3 != null) {
                                    z89Var.a(y89Var3, j13, j12, fArr, jCurrentTimeMillis);
                                    y89Var3 = y89Var3.d;
                                    i13 = i13;
                                    jArr4 = jArr4;
                                }
                            }
                            long[] jArr5 = jArr4;
                            int i16 = i13;
                            j15 >>= i16;
                            i15++;
                            j13 = j13;
                            i13 = i16;
                            jArr4 = jArr5;
                        }
                        jArr = jArr4;
                        i = i13;
                        j11 = j13;
                        if (i14 != i) {
                            break;
                        }
                    } else {
                        jArr = jArr4;
                        i = i13;
                        j11 = j13;
                    }
                    if (i11 == length) {
                        break;
                    }
                    i11++;
                    i12 = i;
                    yy2Var2 = yy2Var;
                    jArr4 = jArr;
                }
                if (z) {
                    long j16 = z89Var.d;
                    long j17 = z89Var.e;
                    float[] fArr2 = z89Var.g;
                    y89 y89Var4 = z89Var.b;
                    if (y89Var4 != null) {
                        while (y89Var4 != null) {
                            p74 p74VarA0 = eh9.A0(y89Var4.b);
                            y89Var4.e = ((rg) s74.a(p74VarA0)).getRectManager().b(p74VarA0);
                            a85 a85Var = p74VarA0.K0.p;
                            y89Var4.f = ((a85Var.X + ((int) (r12 >> 32))) << 32) | ((a85Var.Y + ((int) (r12 & 4294967295L))) & 4294967295L);
                            z89Var.a(y89Var4, j16, j17, fArr2, jCurrentTimeMillis);
                            y89Var4 = y89Var4.d;
                        }
                    }
                }
                if (this.h) {
                    i2 = 0;
                } else {
                    i2 = 0;
                    this.h = false;
                    yy2 yy2Var3 = yy2Var;
                    long[] jArr6 = (long[]) yy2Var3.Z;
                    int i17 = yy2Var3.Y;
                    long[] jArr7 = (long[]) yy2Var3.h0;
                    int i18 = 0;
                    for (int i19 = 0; i19 < jArr6.length - 2 && i18 < jArr7.length - 2 && i19 < i17; i19 += 3) {
                        int i20 = i19 + 2;
                        if (jArr6[i20] != rc7.a) {
                            jArr7[i18] = jArr6[i19];
                            jArr7[i18 + 1] = jArr6[i19 + 1];
                            jArr7[i18 + 2] = jArr6[i20];
                            i18 += 3;
                        }
                    }
                    yy2Var3.Y = i18;
                    yy2Var3.Z = jArr7;
                    yy2Var3.h0 = jArr6;
                }
                j4 = z89Var.c;
                if (j4 <= jCurrentTimeMillis) {
                    yp5 yp5Var2 = z89Var.a;
                    Object[] objArr3 = yp5Var2.c;
                    long[] jArr8 = yp5Var2.a;
                    int length2 = jArr8.length - 2;
                    if (length2 >= 0) {
                        int i21 = i2;
                        while (true) {
                            long j18 = jArr8[i21];
                            if ((((~j18) << 7) & j18 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i22 = 8 - ((~(i21 - length2)) >>> 31);
                                long j19 = j18;
                                for (int i23 = i2; i23 < i22; i23++) {
                                    if ((j19 & j3) < j2) {
                                        for (y89 y89Var5 = (y89) objArr3[(i21 << 3) + i23]; y89Var5 != null; y89Var5 = y89Var5.d) {
                                        }
                                    }
                                    j19 >>= i;
                                }
                                if (i22 != i) {
                                    break;
                                } else if (i21 == length2) {
                                    break;
                                } else {
                                    i21++;
                                }
                            }
                        }
                    }
                    y89 y89Var6 = z89Var.b;
                    if (y89Var6 != null) {
                        while (y89Var6 != null) {
                            y89Var6 = y89Var6.d;
                        }
                    }
                    j4 = -1;
                    z89Var.c = -1L;
                }
                if (j4 <= j) {
                    j();
                    return;
                }
                return;
            }
            yy2Var = yy2Var2;
            i = 8;
        } else {
            yy2Var = yy2Var2;
            i = 8;
            j2 = 128;
        }
        j3 = 255;
        if (z) {
        }
        if (this.h) {
        }
        j4 = z89Var.c;
        if (j4 <= jCurrentTimeMillis) {
        }
        if (j4 <= j) {
        }
    }

    public final long b(p74 p74Var) {
        if (p74Var.k0 == -4) {
            return 9223372034707292159L;
        }
        long j = ((long[]) this.c.Z)[d(p74Var)];
        return (((int) (j >> 32)) << 32) | (((int) j) & 4294967295L);
    }

    public final int d(p74 p74Var) {
        int i = p74Var.k0;
        if (i == -4) {
            i = -4;
        } else {
            int i2 = p74Var.Y;
            yy2 yy2Var = this.c;
            long[] jArr = (long[]) yy2Var.Z;
            if (i < 0 || i >= yy2Var.Y - 2 || (((int) jArr[i + 2]) & 33554431) != (i2 & 33554431)) {
                int i3 = i2 & 33554431;
                int i4 = yy2Var.Y;
                for (int i5 = 0; i5 < i4 - 2; i5 += 3) {
                    if ((((int) jArr[i5 + 2]) & 33554431) == i3) {
                        i = i5;
                        break;
                    }
                }
                i = -4;
            }
        }
        if (i == -4) {
            gq3.a("LayoutNode " + p74Var.Y + " not found in RectList");
        }
        p74Var.k0 = i;
        return i;
    }

    public final void e(p74 p74Var) {
        p74Var.Z = true;
        go0 go0Var = p74Var.J0;
        yv5 yv5Var = (yv5) go0Var.e;
        a85 a85Var = p74Var.K0.p;
        int iA0 = a85Var.A0();
        float fX0 = a85Var.x0();
        pp2 pp2Var = this.l;
        pp2Var.b = 0.0f;
        pp2Var.c = 0.0f;
        pp2Var.d = iA0;
        pp2Var.e = fX0;
        while (true) {
            if (yv5Var == null) {
                break;
            }
            p74 p74Var2 = yv5Var.y0;
            if (yv5Var == ((yv5) p74Var2.J0.e) && !p74Var2.Z) {
                if (!ms3.b(b(p74Var2), 9223372034707292159L)) {
                    pp2Var.c((Float.floatToRawIntBits((int) (r9 >> 32)) << 32) | (Float.floatToRawIntBits((int) (r9 & 4294967295L)) & 4294967295L));
                    break;
                }
            }
            o46 o46Var = yv5Var.X0;
            if (o46Var != null) {
                float[] fArrB = ((y63) o46Var).b();
                if (!i52.H(fArrB)) {
                    l75.c(fArrB, pp2Var);
                }
            }
            long j = yv5Var.J0;
            pp2Var.c((4294967295L & Float.floatToRawIntBits((int) (j & 4294967295L))) | (Float.floatToRawIntBits((int) (j >> 32)) << 32));
            yv5Var = yv5Var.A0;
        }
        int i = (int) pp2Var.b;
        int i2 = (int) pp2Var.c;
        int i3 = (int) pp2Var.d;
        int i4 = (int) pp2Var.e;
        int i5 = p74Var.Y;
        int i6 = p74Var.k0;
        yy2 yy2Var = this.c;
        if (i6 != -4) {
            int iD = d(p74Var);
            long[] jArr = (long[]) yy2Var.Z;
            jArr[iD] = (i << 32) | (i2 & 4294967295L);
            jArr[iD + 1] = (4294967295L & i4) | (i3 << 32);
            int i7 = iD + 2;
            long j2 = jArr[i7];
            jArr[i7] = j2 | (((j2 >> 63) & 1) << 60);
        } else {
            p74 p74VarU = p74Var.u();
            p74Var.k0 = yy2Var.t(i5, i, i2, i3, i4, p74VarU != null ? p74VarU.Y : -1, p74VarU != null ? d(p74VarU) : -4, go0Var.g(1024), go0Var.g(16), this.d.a.a(i5));
        }
        p74Var.j0 = false;
        this.f = true;
        dr5 dr5VarZ = p74Var.z();
        Object[] objArr = dr5VarZ.X;
        int i8 = dr5VarZ.Z;
        for (int i9 = 0; i9 < i8; i9++) {
            p74 p74Var3 = (p74) objArr[i9];
            if (p74Var3.I()) {
                e(p74Var3);
            }
        }
    }

    public final void g(p74 p74Var) {
        long j;
        boolean zI = p74Var.I();
        go0 go0Var = p74Var.J0;
        if (zI && p74Var.j0) {
            p74 p74VarU = p74Var.u();
            if (p74VarU == null || p74VarU.Z) {
                j = p74VarU == null ? 0L : 9223372034707292159L;
            } else {
                if (p74VarU.i0) {
                    p74VarU.i0 = false;
                    p74VarU.h0 = f(p74VarU);
                }
                j = p74VarU.h0;
            }
            yv5 yv5Var = (yv5) go0Var.e;
            if (ms3.b(j, 9223372034707292159L) || c(yv5Var)) {
                e(p74Var);
            } else if (p74Var.Z) {
                e(p74Var);
                i(p74Var);
            } else {
                long jD = ms3.d(j, yv5Var.J0);
                a85 a85Var = p74Var.K0.p;
                int iA0 = a85Var.A0();
                int iX0 = a85Var.x0();
                int i = p74Var.k0;
                yy2 yy2Var = this.c;
                if (i != -4) {
                    int iD = d(p74Var);
                    if (p74VarU != null) {
                        int iD2 = d(p74VarU);
                        long[] jArr = (long[]) yy2Var.Z;
                        long j2 = jArr[iD2];
                        int i2 = ((int) (j2 >> 32)) + ((int) (jD >> 32));
                        int i3 = ((int) j2) + ((int) (jD & 4294967295L));
                        long j3 = jArr[iD];
                        int i4 = i2 - ((int) (j3 >> 32));
                        int i5 = i3 - ((int) j3);
                        int i6 = iD + 2;
                        long j4 = jArr[i6];
                        jArr[iD] = (i2 << 32) | (i3 & 4294967295L);
                        jArr[iD + 1] = ((iA0 + i2) << 32) | ((iX0 + i3) & 4294967295L);
                        jArr[i6] = j4 | (((j4 >> 63) & 1) << 60);
                        if (i4 != 0 || i5 != 0) {
                            yy2Var.y(iD, i4, i5, j4);
                        }
                    } else {
                        int iD3 = d(p74Var);
                        int i7 = (int) (jD >> 32);
                        int i8 = (int) (jD & 4294967295L);
                        long[] jArr2 = (long[]) yy2Var.Z;
                        long j5 = jArr2[iD3];
                        jArr2[iD3] = (i8 & 4294967295L) | (i7 << 32);
                        jArr2[iD3 + 1] = ((iX0 + i8) & 4294967295L) | ((iA0 + i7) << 32);
                        int i9 = iD3 + 2;
                        long j6 = jArr2[i9];
                        jArr2[i9] = (((j6 >> 63) & 1) << 60) | j6;
                        int i10 = i7 - ((int) (j5 >> 32));
                        int i11 = i8 - ((int) j5);
                        if (i10 != 0 || i11 != 0) {
                            yy2Var.y(iD3, i10, i11, j6);
                        }
                    }
                } else {
                    int i12 = p74Var.Y;
                    boolean zG = go0Var.g(1024);
                    boolean zG2 = go0Var.g(16);
                    boolean zA = this.d.a.a(i12);
                    if (p74VarU != null) {
                        int i13 = p74VarU.Y;
                        int iD4 = d(p74VarU);
                        int i14 = (int) (jD >> 32);
                        int i15 = (int) (jD & 4294967295L);
                        int i16 = i12 & 33554431;
                        long[] jArr3 = (long[]) yy2Var.Z;
                        if ((((int) jArr3[iD4 + 2]) & 33554431) != (33554431 & i13)) {
                            gq3.a("Inserted child " + i16 + " without valid parent index or parent " + i13 + " not found");
                        }
                        long j7 = jArr3[iD4];
                        int i17 = ((int) (j7 >> 32)) + i14;
                        int i18 = ((int) j7) + i15;
                        p74Var.k0 = yy2Var.t(i16, i17, i18, i17 + iA0, i18 + iX0, i13, iD4, zG, zG2, zA);
                    } else {
                        int i19 = (int) (jD >> 32);
                        int i20 = (int) (jD & 4294967295L);
                        p74Var.k0 = yy2Var.t(i12, i19, i20, i19 + iA0, i20 + iX0, -1, -4, zG, zG2, zA);
                    }
                }
            }
            p74Var.j0 = false;
            this.f = true;
            j();
        }
    }

    public final void h(p74 p74Var) {
        if (p74Var.k0 != -4) {
            int iD = d(p74Var);
            long[] jArr = (long[]) this.c.Z;
            jArr[iD] = -1;
            jArr[iD + 1] = -1;
            jArr[iD + 2] = rc7.a;
            p74Var.k0 = -4;
            p74Var.j0 = true;
            this.f = true;
            this.h = true;
        }
    }

    public final void j() {
        gg ggVar = this.i;
        boolean z = ggVar != null;
        long j = this.d.c;
        if (j >= 0 || !z) {
            if (this.j == j && z) {
                return;
            }
            rg rgVar = this.b;
            if (ggVar != null) {
                rgVar.removeCallbacks(ggVar);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jMax = Math.max(j, 16 + jCurrentTimeMillis);
            this.j = jMax;
            gg ggVar2 = new gg(this.k, (byte) 1);
            rgVar.postDelayed(ggVar2, jMax - jCurrentTimeMillis);
            this.i = ggVar2;
        }
    }
}
