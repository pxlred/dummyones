package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ap9 implements wo9 {
    public final xp5 X;
    public final yp5 Y;
    public final short Z;
    public final dc2 h0;
    public int[] i0 = vo9.a;
    public float[] j0;
    public wo k0;
    public wo l0;
    public wo m0;
    public wo n0;
    public float[] o0;
    public float[] p0;
    public n85 q0;

    /* JADX WARN: Multi-variable type inference failed */
    public ap9(xp5 xp5Var, yp5 yp5Var, int i, dc2 dc2Var) {
        this.X = xp5Var;
        this.Y = yp5Var;
        this.Z = i;
        this.h0 = dc2Var;
        float[] fArr = vo9.b;
        this.j0 = fArr;
        this.o0 = fArr;
        this.p0 = fArr;
        this.q0 = vo9.c;
    }

    @Override // defpackage.uo9
    public final wo A(long j, wo woVar, wo woVar2, wo woVar3) {
        wo woVar4;
        wo woVar5;
        rs[][] rsVarArr;
        wo woVar6 = woVar;
        long j2 = j / 1000000;
        int[] iArr = vo9.a;
        short s = this.Z;
        long j3 = s;
        if (j2 < 0) {
            j2 = 0;
        }
        if (j2 <= j3) {
            j3 = j2;
        }
        int i = (int) j3;
        yp5 yp5Var = this.Y;
        zo9 zo9Var = (zo9) yp5Var.b(i);
        if (zo9Var != null) {
            return zo9Var.a;
        }
        if (i >= s) {
            return woVar2;
        }
        if (i <= 0) {
            return woVar6;
        }
        e(woVar6, woVar2, woVar3);
        wo woVar7 = this.k0;
        woVar7.getClass();
        int i2 = 0;
        if (this.q0 != vo9.c) {
            float fD = d(a(i), i, false);
            float[] fArr = this.o0;
            rs[][] rsVarArr2 = (rs[][]) this.q0.Y;
            int length = rsVarArr2.length - 1;
            float f = rsVarArr2[0][0].a;
            float f2 = rsVarArr2[length][0].b;
            int length2 = fArr.length;
            if (fD < f || fD > f2) {
                if (fD > f2) {
                    f = f2;
                } else {
                    length = 0;
                }
                float f3 = fD - f;
                int i3 = 0;
                int i4 = 0;
                while (i3 < length2 - 1) {
                    rs rsVar = rsVarArr2[length][i4];
                    boolean z = rsVar.p;
                    float f4 = rsVar.r;
                    float f5 = rsVar.q;
                    if (z) {
                        float f6 = rsVar.a;
                        float f7 = rsVar.k;
                        float f8 = rsVar.c;
                        rsVarArr = rsVarArr2;
                        fArr[i3] = (f5 * f3) + wl1.b(rsVar.e, f8, (f - f6) * f7, f8);
                        float f9 = (f - f6) * f7;
                        float f10 = rsVar.d;
                        fArr[i3 + 1] = (f4 * f3) + wl1.b(rsVar.f, f10, f9, f10);
                    } else {
                        rsVarArr = rsVarArr2;
                        rsVar.c(f);
                        fArr[i3] = (rsVar.a() * f3) + (rsVar.n * rsVar.h) + f5;
                        fArr[i3 + 1] = (rsVar.b() * f3) + (rsVar.o * rsVar.i) + f4;
                    }
                    i3 += 2;
                    i4++;
                    rsVarArr2 = rsVarArr;
                }
            } else {
                int length3 = rsVarArr2.length;
                int i5 = 0;
                boolean z2 = false;
                while (i5 < length3) {
                    int i6 = i2;
                    int i7 = i6;
                    while (i6 < length2 - 1) {
                        rs rsVar2 = rsVarArr2[i5][i7];
                        if (fD <= rsVar2.b) {
                            if (rsVar2.p) {
                                float f11 = rsVar2.a;
                                float f12 = rsVar2.k;
                                float f13 = rsVar2.c;
                                fArr[i6] = wl1.b(rsVar2.e, f13, (fD - f11) * f12, f13);
                                float f14 = rsVar2.d;
                                fArr[i6 + 1] = wl1.b(rsVar2.f, f14, (fD - f11) * f12, f14);
                            } else {
                                rsVar2.c(fD);
                                fArr[i6] = (rsVar2.n * rsVar2.h) + rsVar2.q;
                                fArr[i6 + 1] = (rsVar2.o * rsVar2.i) + rsVar2.r;
                            }
                            z2 = true;
                        }
                        i6 += 2;
                        i7++;
                    }
                    if (z2) {
                        break;
                    }
                    i5++;
                    i2 = 0;
                }
            }
            int length4 = fArr.length;
            for (int i8 = 0; i8 < length4; i8++) {
                woVar7.e(fArr[i8], i8);
            }
        } else {
            int iA = a(i);
            float fD2 = d(iA, i, true);
            xp5 xp5Var = this.X;
            zo9 zo9Var2 = (zo9) yp5Var.b(xp5Var.c(iA));
            if (zo9Var2 != null && (woVar5 = zo9Var2.a) != null) {
                woVar6 = woVar5;
            }
            zo9 zo9Var3 = (zo9) yp5Var.b(xp5Var.c(iA + 1));
            if (zo9Var3 == null || (woVar4 = zo9Var3.a) == null) {
                woVar4 = woVar2;
            }
            int iB = woVar7.b();
            for (int i9 = 0; i9 < iB; i9++) {
                woVar7.e((woVar4.a(i9) * fD2) + ((1.0f - fD2) * woVar6.a(i9)), i9);
            }
        }
        return woVar7;
    }

    public final int a(int i) {
        int i2;
        xp5 xp5Var = this.X;
        int i3 = xp5Var.b;
        int i4 = 0;
        if (i3 <= 0) {
            ju1.m("");
            return 0;
        }
        int i5 = i3 - 1;
        while (true) {
            if (i4 <= i5) {
                i2 = (i4 + i5) >>> 1;
                int i6 = xp5Var.a[i2];
                if (i6 >= i) {
                    if (i6 <= i) {
                        break;
                    }
                    i5 = i2 - 1;
                } else {
                    i4 = i2 + 1;
                }
            } else {
                i2 = -(i4 + 1);
                break;
            }
        }
        return i2 < -1 ? -(i2 + 2) : i2;
    }

    public final float d(int i, int i2, boolean z) {
        dc2 dc2Var;
        float f;
        xp5 xp5Var = this.X;
        if (i >= xp5Var.b - 1) {
            f = i2;
        } else {
            int iC = xp5Var.c(i);
            int iC2 = xp5Var.c(i + 1);
            if (i2 != iC) {
                int i3 = iC2 - iC;
                zo9 zo9Var = (zo9) this.Y.b(iC);
                if (zo9Var == null || (dc2Var = zo9Var.b) == null) {
                    dc2Var = this.h0;
                }
                float f2 = i3;
                float fE = dc2Var.e((i2 - iC) / f2);
                return z ? fE : ((f2 * fE) + iC) / 1000.0f;
            }
            f = iC;
        }
        return f / 1000.0f;
    }

    public final void e(wo woVar, wo woVar2, wo woVar3) {
        float[] fArr;
        boolean z = this.q0 != vo9.c;
        wo woVar4 = this.k0;
        yp5 yp5Var = this.Y;
        xp5 xp5Var = this.X;
        if (woVar4 == null) {
            this.k0 = woVar.c();
            this.l0 = woVar3.c();
            int i = xp5Var.b;
            float[] fArr2 = new float[i];
            for (int i2 = 0; i2 < i; i2++) {
                fArr2[i2] = xp5Var.c(i2) / 1000.0f;
            }
            this.j0 = fArr2;
            int i3 = xp5Var.b;
            int[] iArr = new int[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                iArr[i4] = 0;
            }
            this.i0 = iArr;
        }
        if (z) {
            if (this.q0 != vo9.c && tt3.o0(this.m0, woVar) && tt3.o0(this.n0, woVar2)) {
                return;
            }
            this.m0 = woVar;
            this.n0 = woVar2;
            int iB = woVar.b() + (woVar.b() % 2);
            this.o0 = new float[iB];
            this.p0 = new float[iB];
            int i5 = xp5Var.b;
            float[][] fArr3 = new float[i5][];
            for (int i6 = 0; i6 < i5; i6++) {
                int iC = xp5Var.c(i6);
                zo9 zo9Var = (zo9) yp5Var.b(iC);
                if (iC == 0 && zo9Var == null) {
                    fArr = new float[iB];
                    for (int i7 = 0; i7 < iB; i7++) {
                        fArr[i7] = woVar.a(i7);
                    }
                } else if (iC == this.Z && zo9Var == null) {
                    fArr = new float[iB];
                    for (int i8 = 0; i8 < iB; i8++) {
                        fArr[i8] = woVar2.a(i8);
                    }
                } else {
                    zo9Var.getClass();
                    wo woVar5 = zo9Var.a;
                    float[] fArr4 = new float[iB];
                    for (int i9 = 0; i9 < iB; i9++) {
                        fArr4[i9] = woVar5.a(i9);
                    }
                    fArr = fArr4;
                }
                fArr3[i6] = fArr;
            }
            this.q0 = new n85(this.i0, this.j0, fArr3);
        }
    }

    @Override // defpackage.uo9
    public final wo k(long j, wo woVar, wo woVar2, wo woVar3) {
        long j2 = j / 1000000;
        int[] iArr = vo9.a;
        long j3 = this.Z;
        if (j2 < 0) {
            j2 = 0;
        }
        long j4 = j2 > j3 ? j3 : j2;
        if (j4 < 0) {
            return woVar3;
        }
        e(woVar, woVar2, woVar3);
        wo woVar4 = this.l0;
        woVar4.getClass();
        int i = 0;
        if (this.q0 != vo9.c) {
            int i2 = (int) j4;
            float fD = d(a(i2), i2, false);
            float[] fArr = this.p0;
            rs[][] rsVarArr = (rs[][]) this.q0.Y;
            float f = rsVarArr[0][0].a;
            float f2 = rsVarArr[rsVarArr.length - 1][0].b;
            if (fD < f) {
                fD = f;
            }
            if (fD <= f2) {
                f2 = fD;
            }
            int length = fArr.length;
            boolean z = false;
            for (rs[] rsVarArr2 : rsVarArr) {
                int i3 = 0;
                int i4 = 0;
                while (i3 < length - 1) {
                    rs rsVar = rsVarArr2[i4];
                    if (f2 <= rsVar.b) {
                        if (rsVar.p) {
                            fArr[i3] = rsVar.q;
                            fArr[i3 + 1] = rsVar.r;
                        } else {
                            rsVar.c(f2);
                            fArr[i3] = rsVar.a();
                            fArr[i3 + 1] = rsVar.b();
                        }
                        z = true;
                    }
                    i3 += 2;
                    i4++;
                }
                if (z) {
                    break;
                }
            }
            int length2 = fArr.length;
            while (i < length2) {
                woVar4.e(fArr[i], i);
                i++;
            }
        } else {
            wo woVarA = A((j4 - 1) * 1000000, woVar, woVar2, woVar3);
            wo woVarA2 = A(j4 * 1000000, woVar, woVar2, woVar3);
            int iB = woVarA.b();
            while (i < iB) {
                woVar4.e((woVarA.a(i) - woVarA2.a(i)) * 1000.0f, i);
                i++;
            }
        }
        return woVar4;
    }

    @Override // defpackage.wo9
    public final int x() {
        return 0;
    }

    @Override // defpackage.wo9
    public final int z() {
        return this.Z;
    }
}
