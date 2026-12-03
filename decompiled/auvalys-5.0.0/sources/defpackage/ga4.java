package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ga4 {
    public final tq5 a;
    public yy2 b;
    public int c;
    public final uq5 d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList g;
    public final ArrayList h;
    public final ArrayList i;
    public g42 j;

    public ga4() {
        long[] jArr = jp7.a;
        this.a = new tq5();
        uq5 uq5Var = lp7.a;
        this.d = new uq5();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.i = new ArrayList();
    }

    public static void c(oa4 oa4Var, int i, ea4 ea4Var, boolean z) {
        int i2 = 0;
        long jG = oa4Var.g(0);
        long jA = z ? ms3.a(0, i, 1, jG) : ms3.a(i, 0, 2, jG);
        ca4[] ca4VarArr = ea4Var.a;
        int length = ca4VarArr.length;
        int i3 = 0;
        while (i2 < length) {
            ca4 ca4Var = ca4VarArr[i2];
            int i4 = i3 + 1;
            if (ca4Var != null) {
                ca4Var.l = ms3.d(jA, ms3.c(oa4Var.g(i3), jG));
            }
            i2++;
            i3 = i4;
        }
    }

    public static int h(int[] iArr, oa4 oa4Var, boolean z) {
        int iH = oa4Var.h();
        int iB = oa4Var.b() + iH;
        int iMax = 0;
        while (iH < iB) {
            int iY = l6a.y(oa4Var, z) + iArr[iH];
            iArr[iH] = iY;
            iMax = Math.max(iMax, iY);
            iH++;
        }
        return iMax;
    }

    public final ca4 a(int i, Object obj) {
        ea4 ea4Var = (ea4) this.a.g(obj);
        if (ea4Var != null) {
            return ea4Var.a[i];
        }
        return null;
    }

    public final long b() {
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        long jMax = 0;
        for (int i = 0; i < size; i++) {
            ca4 ca4Var = (ca4) arrayList.get(i);
            v63 v63Var = ca4Var.o;
            if (v63Var != null) {
                jMax = (Math.max((int) (jMax & 4294967295L), ((int) (ca4Var.l & 4294967295L)) + ((int) (v63Var.u & 4294967295L))) & 4294967295L) | (Math.max((int) (jMax >> 32), ((int) (ca4Var.l >> 32)) + ((int) (v63Var.u >> 32))) << 32);
            }
        }
        return jMax;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:177:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ce  */
    /* JADX WARN: Type inference failed for: r13v22, types: [lm1, zl1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(int i, int i2, int i3, ArrayList arrayList, yy2 yy2Var, df1 df1Var, boolean z, boolean z2, int i4, boolean z3, int i5, int i6, im1 im1Var, t63 t63Var, boolean z4) {
        ek1 ek1Var;
        tq5 tq5Var;
        long j;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        uq5 uq5Var;
        ArrayList arrayList5;
        int[] iArr;
        ArrayList arrayList6;
        ArrayList arrayList7;
        ArrayList arrayList8;
        yy2 yy2Var2;
        int i7;
        int i8;
        boolean z5;
        int[] iArr2;
        int i9;
        yy2 yy2Var3;
        ArrayList arrayList9;
        int i10;
        uq5 uq5Var2;
        ArrayList arrayList10;
        int[] iArr3;
        int i11;
        ArrayList arrayList11;
        ArrayList arrayList12;
        yy2 yy2Var4;
        ArrayList arrayList13;
        int i12;
        int i13;
        int i14;
        oa4 oa4Var;
        ca4[] ca4VarArr;
        int i15;
        int i16;
        int i17;
        ek1 ek1Var2;
        byte b;
        int i18;
        int i19;
        tq5 tq5Var2;
        long j2;
        int i20;
        boolean z6;
        long j3;
        int i21;
        int i22;
        long j4;
        long j5;
        ArrayList arrayList14 = arrayList;
        int i23 = i4;
        yy2 yy2Var5 = this.b;
        this.b = yy2Var;
        int size = arrayList14.size();
        int i24 = 0;
        loop0: while (true) {
            ek1Var = null;
            tq5Var = this.a;
            if (i24 < size) {
                oa4 oa4Var2 = (oa4) arrayList14.get(i24);
                int size2 = oa4Var2.e().size();
                for (int i25 = 0; i25 < size2; i25++) {
                    Object objZ = ((ud6) oa4Var2.e().get(i25)).Z();
                    if ((objZ instanceof q94 ? (q94) objZ : null) != null) {
                        break loop0;
                    }
                }
                i24++;
            } else if (tq5Var.i()) {
                e();
                return;
            }
        }
        int i26 = this.c;
        oa4 oa4Var3 = (oa4) i81.L0(arrayList14);
        this.c = oa4Var3 != null ? oa4Var3.getIndex() : 0;
        long j6 = z ? i & 4294967295L : i << 32;
        boolean z7 = z2 || !z3;
        Object[] objArr = tq5Var.b;
        long[] jArr = tq5Var.a;
        int length = jArr.length - 2;
        uq5 uq5Var3 = this.d;
        if (length >= 0) {
            int i27 = 0;
            while (true) {
                long j7 = jArr[i27];
                j = j6;
                if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i28 = 8 - ((~(i27 - length)) >>> 31);
                    for (int i29 = 0; i29 < i28; i29++) {
                        if ((j7 & 255) < 128) {
                            j5 = j7;
                            uq5Var3.a(objArr[(i27 << 3) + i29]);
                        } else {
                            j5 = j7;
                        }
                        j7 = j5 >> 8;
                    }
                    if (i28 != 8) {
                        break;
                    }
                    if (i27 == length) {
                        break;
                    }
                    i27++;
                    j6 = j;
                }
            }
        } else {
            j = j6;
        }
        int size3 = arrayList14.size();
        int i30 = 0;
        while (true) {
            arrayList2 = this.i;
            arrayList3 = this.f;
            arrayList4 = this.e;
            if (i30 >= size3) {
                break;
            }
            oa4 oa4Var4 = (oa4) arrayList14.get(i30);
            uq5Var3.l(oa4Var4.getKey());
            int size4 = oa4Var4.e().size();
            int i31 = 0;
            while (true) {
                if (i31 >= size4) {
                    i18 = size3;
                    i19 = i30;
                    tq5Var2 = tq5Var;
                    j2 = j;
                    i20 = i26;
                    f(oa4Var4.getKey());
                    break;
                }
                i18 = size3;
                Object objZ2 = ((ud6) oa4Var4.e().get(i31)).Z();
                i19 = i30;
                if ((objZ2 instanceof q94 ? (q94) objZ2 : null) != null) {
                    ea4 ea4Var = (ea4) tq5Var.g(oa4Var4.getKey());
                    int iM = yy2Var5 != null ? yy2Var5.m(oa4Var4.getKey()) : -1;
                    boolean z8 = iM == -1 && yy2Var5 != null && z4;
                    if (ea4Var == null) {
                        ea4 ea4Var2 = new ea4(this);
                        z6 = z;
                        tq5Var2 = tq5Var;
                        ArrayList arrayList15 = arrayList3;
                        ArrayList arrayList16 = arrayList4;
                        j3 = j;
                        ea4.b(ea4Var2, oa4Var4, im1Var, t63Var, i5, i6, z6);
                        tq5Var2.m(oa4Var4.getKey(), ea4Var2);
                        if (oa4Var4.getIndex() == iM || iM == -1) {
                            long jG = oa4Var4.g(0);
                            c(oa4Var4, (int) (z6 ? jG & 4294967295L : jG >> 32), ea4Var2, z6);
                            if (z8) {
                                for (ca4 ca4Var : ea4Var2.a) {
                                    if (ca4Var != null) {
                                        ca4Var.a();
                                    }
                                }
                            }
                        } else if (iM < i26) {
                            arrayList16.add(oa4Var4);
                        } else {
                            arrayList15.add(oa4Var4);
                        }
                    } else {
                        z6 = z;
                        tq5Var2 = tq5Var;
                        j3 = j;
                        if (z7) {
                            i20 = i26;
                            ArrayList arrayList17 = arrayList2;
                            ea4.b(ea4Var, oa4Var4, im1Var, t63Var, i5, i6, z6);
                            ca4[] ca4VarArr2 = ea4Var.a;
                            int length2 = ca4VarArr2.length;
                            int i32 = 0;
                            while (i32 < length2) {
                                ca4 ca4Var2 = ca4VarArr2[i32];
                                if (ca4Var2 != null) {
                                    long j8 = j3;
                                    i22 = length2;
                                    i21 = i32;
                                    if (ms3.b(ca4Var2.l, 9223372034707292159L)) {
                                        j4 = j8;
                                    } else {
                                        j4 = j8;
                                        ca4Var2.l = ms3.d(ca4Var2.l, j4);
                                    }
                                } else {
                                    i21 = i32;
                                    i22 = length2;
                                    j4 = j3;
                                }
                                long j9 = j4;
                                length2 = i22;
                                j3 = j9;
                                i32 = i21 + 1;
                            }
                            j2 = j3;
                            if (z8) {
                                for (ca4 ca4Var3 : ea4Var.a) {
                                    if (ca4Var3 != null) {
                                        if (ca4Var3.b()) {
                                            arrayList17.remove(ca4Var3);
                                            g42 g42Var = this.j;
                                            if (g42Var != null) {
                                                y12.i0(g42Var);
                                            }
                                        }
                                        ca4Var3.a();
                                    }
                                }
                            }
                            g(oa4Var4, false);
                        }
                    }
                    j2 = j3;
                    i20 = i26;
                } else {
                    i31++;
                    arrayList3 = arrayList3;
                    arrayList2 = arrayList2;
                    i26 = i26;
                    j = j;
                    tq5Var = tq5Var;
                    arrayList4 = arrayList4;
                    size3 = i18;
                    i30 = i19;
                }
            }
            i30 = i19 + 1;
            arrayList14 = arrayList;
            tq5Var = tq5Var2;
            i26 = i20;
            size3 = i18;
            j = j2;
        }
        ArrayList arrayList18 = arrayList2;
        tq5 tq5Var3 = tq5Var;
        ArrayList arrayList19 = arrayList4;
        byte b2 = 2;
        int[] iArr4 = new int[i23];
        if (z7 && yy2Var5 != null && z4) {
            if (arrayList19.isEmpty()) {
                b = 0;
            } else {
                if (arrayList19.size() > 1) {
                    m81.u0(arrayList19, new fa4(yy2Var5, b2));
                }
                int size5 = arrayList19.size();
                for (int i33 = 0; i33 < size5; i33++) {
                    oa4 oa4Var5 = (oa4) arrayList19.get(i33);
                    int iH = i5 - h(iArr4, oa4Var5, z);
                    Object objG = tq5Var3.g(oa4Var5.getKey());
                    objG.getClass();
                    c(oa4Var5, iH, (ea4) objG, z);
                    g(oa4Var5, false);
                }
                b = 0;
                Arrays.fill(iArr4, 0, i23, 0);
            }
            if (!arrayList3.isEmpty()) {
                if (arrayList3.size() > 1) {
                    m81.u0(arrayList3, new fa4(yy2Var5, b));
                }
                int size6 = arrayList3.size();
                for (int i34 = 0; i34 < size6; i34++) {
                    oa4 oa4Var6 = (oa4) arrayList3.get(i34);
                    int iH2 = (h(iArr4, oa4Var6, z) + i6) - l6a.y(oa4Var6, z);
                    Object objG2 = tq5Var3.g(oa4Var6.getKey());
                    objG2.getClass();
                    c(oa4Var6, iH2, (ea4) objG2, z);
                    g(oa4Var6, false);
                }
                Arrays.fill(iArr4, 0, i23, 0);
            }
        }
        Object[] objArr2 = uq5Var3.b;
        long[] jArr2 = uq5Var3.a;
        int length3 = jArr2.length - 2;
        ArrayList arrayList20 = this.h;
        ArrayList arrayList21 = this.g;
        if (length3 >= 0) {
            arrayList6 = arrayList3;
            int i35 = 0;
            while (true) {
                long j10 = jArr2[i35];
                long[] jArr3 = jArr2;
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i36 = 8 - ((~(i35 - length3)) >>> 31);
                    long j11 = j10;
                    int i37 = 0;
                    while (i37 < i36) {
                        if ((j11 & 255) < 128) {
                            Object obj = objArr2[(i35 << 3) + i37];
                            ea4 ea4Var3 = (ea4) tq5Var3.g(obj);
                            if (ea4Var3 == null) {
                                uq5Var2 = uq5Var3;
                                arrayList10 = arrayList19;
                                iArr3 = iArr4;
                                i11 = i37;
                                arrayList11 = arrayList20;
                                arrayList12 = arrayList21;
                                yy2Var4 = yy2Var5;
                                arrayList13 = arrayList18;
                                i12 = i36;
                                i13 = i35;
                            } else {
                                uq5Var2 = uq5Var3;
                                arrayList10 = arrayList19;
                                int iM2 = yy2Var.m(obj);
                                int i38 = i37;
                                int iMin = Math.min(i23, ea4Var3.e);
                                ea4Var3.e = iMin;
                                int i39 = i36;
                                ea4Var3.d = Math.min(i23 - iMin, ea4Var3.d);
                                if (iM2 == -1) {
                                    ca4[] ca4VarArr3 = ea4Var3.a;
                                    int i40 = 0;
                                    boolean z9 = false;
                                    int i41 = 0;
                                    for (int length4 = ca4VarArr3.length; i40 < length4; length4 = i16) {
                                        ca4[] ca4VarArr4 = ca4VarArr3;
                                        ca4 ca4Var4 = ca4VarArr4[i40];
                                        int i42 = i41 + 1;
                                        if (ca4Var4 != null) {
                                            if (ca4Var4.b()) {
                                                i15 = i40;
                                                i16 = length4;
                                                i17 = i35;
                                                ek1Var2 = ek1Var;
                                            } else {
                                                i15 = i40;
                                                if (((Boolean) ca4Var4.k.getValue()).booleanValue()) {
                                                    ca4Var4.c();
                                                    ea4Var3.a[i41] = ek1Var;
                                                    arrayList18.remove(ca4Var4);
                                                    g42 g42Var2 = this.j;
                                                    if (g42Var2 != null) {
                                                        y12.i0(g42Var2);
                                                    }
                                                } else {
                                                    v63 v63Var = ca4Var4.o;
                                                    if (v63Var != null) {
                                                        hq2 hq2Var = ca4Var4.f;
                                                        if (ca4Var4.b() || hq2Var == null) {
                                                            i16 = length4;
                                                            i17 = i35;
                                                            ek1Var2 = ek1Var;
                                                        } else {
                                                            i16 = length4;
                                                            ca4Var4.j.setValue(Boolean.TRUE);
                                                            i17 = i35;
                                                            ?? r13 = ek1Var;
                                                            rr5.Y(ca4Var4.a, r13, r13, new i53((Object) ca4Var4, (Object) hq2Var, (Object) v63Var, ek1Var, (byte) 10), 3);
                                                            ek1Var2 = r13;
                                                        }
                                                        if (ca4Var4.b()) {
                                                            arrayList18.add(ca4Var4);
                                                            g42 g42Var3 = this.j;
                                                            ek1Var2 = ek1Var2;
                                                            if (g42Var3 != null) {
                                                                y12.i0(g42Var3);
                                                                ek1Var2 = ek1Var2;
                                                            }
                                                        } else {
                                                            ca4Var4.c();
                                                            ea4Var3.a[i41] = ek1Var2;
                                                        }
                                                    }
                                                    i40 = i15 + 1;
                                                    i35 = i17;
                                                    ek1Var = ek1Var2;
                                                    ca4VarArr3 = ca4VarArr4;
                                                    i41 = i42;
                                                }
                                            }
                                            z9 = true;
                                            i40 = i15 + 1;
                                            i35 = i17;
                                            ek1Var = ek1Var2;
                                            ca4VarArr3 = ca4VarArr4;
                                            i41 = i42;
                                        } else {
                                            i15 = i40;
                                        }
                                        i16 = length4;
                                        i17 = i35;
                                        ek1Var2 = ek1Var;
                                        i40 = i15 + 1;
                                        i35 = i17;
                                        ek1Var = ek1Var2;
                                        ca4VarArr3 = ca4VarArr4;
                                        i41 = i42;
                                    }
                                    i14 = i35;
                                    if (!z9) {
                                        f(obj);
                                    }
                                    i11 = i38;
                                    iArr3 = iArr4;
                                    arrayList11 = arrayList20;
                                } else {
                                    i14 = i35;
                                    qi1 qi1Var = ea4Var3.b;
                                    qi1Var.getClass();
                                    ArrayList arrayList22 = arrayList20;
                                    oa4 oa4VarF = df1Var.f(iM2, ea4Var3.d, ea4Var3.e, qi1Var.a);
                                    oa4VarF.j();
                                    ca4[] ca4VarArr5 = ea4Var3.a;
                                    int length5 = ca4VarArr5.length;
                                    int i43 = 0;
                                    while (true) {
                                        if (i43 < length5) {
                                            oa4Var = oa4VarF;
                                            ca4 ca4Var5 = ca4VarArr5[i43];
                                            if (ca4Var5 != null) {
                                                ca4VarArr = ca4VarArr5;
                                                if (((Boolean) ca4Var5.h.getValue()).booleanValue()) {
                                                    break;
                                                }
                                            } else {
                                                ca4VarArr = ca4VarArr5;
                                            }
                                            i43++;
                                            oa4VarF = oa4Var;
                                            ca4VarArr5 = ca4VarArr;
                                        } else {
                                            oa4Var = oa4VarF;
                                            if (yy2Var5 != null && iM2 == yy2Var5.m(obj)) {
                                                f(obj);
                                                i11 = i38;
                                                iArr3 = iArr4;
                                                arrayList11 = arrayList22;
                                            }
                                        }
                                    }
                                    i11 = i38;
                                    iArr3 = iArr4;
                                    yy2Var4 = yy2Var5;
                                    oa4 oa4Var7 = oa4Var;
                                    i13 = i14;
                                    arrayList12 = arrayList21;
                                    arrayList11 = arrayList22;
                                    arrayList13 = arrayList18;
                                    i12 = i39;
                                    ea4Var3.a(oa4Var7, im1Var, t63Var, i5, i6, ea4Var3.c);
                                    if (iM2 < this.c) {
                                        arrayList12.add(oa4Var7);
                                    } else {
                                        arrayList11.add(oa4Var7);
                                    }
                                }
                                arrayList12 = arrayList21;
                                yy2Var4 = yy2Var5;
                                arrayList13 = arrayList18;
                                i12 = i39;
                                i13 = i14;
                            }
                        }
                        j11 >>= 8;
                        i23 = i4;
                        arrayList20 = arrayList11;
                        arrayList21 = arrayList12;
                        i37 = i11 + 1;
                        i35 = i13;
                        i36 = i12;
                        yy2Var5 = yy2Var4;
                        arrayList18 = arrayList13;
                        iArr4 = iArr3;
                        uq5Var3 = uq5Var2;
                        arrayList19 = arrayList10;
                        ek1Var = null;
                    }
                    uq5Var = uq5Var3;
                    arrayList5 = arrayList19;
                    iArr = iArr4;
                    arrayList7 = arrayList20;
                    arrayList8 = arrayList21;
                    yy2Var3 = yy2Var5;
                    arrayList9 = arrayList18;
                    yy2Var2 = yy2Var;
                    i10 = i35;
                    if (i36 != 8) {
                        break;
                    }
                } else {
                    uq5Var = uq5Var3;
                    arrayList5 = arrayList19;
                    iArr = iArr4;
                    arrayList7 = arrayList20;
                    arrayList8 = arrayList21;
                    yy2Var3 = yy2Var5;
                    arrayList9 = arrayList18;
                    yy2Var2 = yy2Var;
                    i10 = i35;
                }
                if (i10 == length3) {
                    break;
                }
                i35 = i10 + 1;
                i23 = i4;
                arrayList20 = arrayList7;
                arrayList21 = arrayList8;
                yy2Var5 = yy2Var3;
                arrayList18 = arrayList9;
                iArr4 = iArr;
                jArr2 = jArr3;
                uq5Var3 = uq5Var;
                arrayList19 = arrayList5;
                ek1Var = null;
            }
        } else {
            uq5Var = uq5Var3;
            arrayList5 = arrayList19;
            iArr = iArr4;
            arrayList6 = arrayList3;
            arrayList7 = arrayList20;
            arrayList8 = arrayList21;
            yy2Var2 = yy2Var;
        }
        if (arrayList8.isEmpty()) {
            i7 = i2;
            i8 = i3;
            z5 = z;
            iArr2 = iArr;
        } else {
            if (arrayList8.size() > 1) {
                m81.u0(arrayList8, new fa4(yy2Var2, (byte) 3));
            }
            int size7 = arrayList8.size();
            int i44 = 0;
            while (i44 < size7) {
                oa4 oa4Var8 = (oa4) arrayList8.get(i44);
                Object objG3 = tq5Var3.g(oa4Var8.getKey());
                objG3.getClass();
                ea4 ea4Var4 = (ea4) objG3;
                int[] iArr5 = iArr;
                int iH3 = h(iArr5, oa4Var8, z);
                if (z2) {
                    long jG2 = ((oa4) i81.J0(arrayList)).g(0);
                    i9 = (int) (z ? jG2 & 4294967295L : jG2 >> 32);
                } else {
                    i9 = ea4Var4.f;
                }
                oa4Var8.k(i9 - iH3, ea4Var4.c, i2, i3);
                if (z7) {
                    g(oa4Var8, true);
                }
                i44++;
                iArr = iArr5;
            }
            i7 = i2;
            i8 = i3;
            z5 = z;
            iArr2 = iArr;
            Arrays.fill(iArr2, 0, i4, 0);
        }
        if (!arrayList7.isEmpty()) {
            byte b3 = 1;
            if (arrayList7.size() > 1) {
                m81.u0(arrayList7, new fa4(yy2Var2, b3));
            }
            int size8 = arrayList7.size();
            for (int i45 = 0; i45 < size8; i45++) {
                oa4 oa4Var9 = (oa4) arrayList7.get(i45);
                Object objG4 = tq5Var3.g(oa4Var9.getKey());
                objG4.getClass();
                ea4 ea4Var5 = (ea4) objG4;
                oa4Var9.k((ea4Var5.g - l6a.y(oa4Var9, z5)) + h(iArr2, oa4Var9, z5), ea4Var5.c, i7, i8);
                if (z7) {
                    g(oa4Var9, true);
                }
            }
        }
        Collections.reverse(arrayList8);
        arrayList.addAll(0, arrayList8);
        arrayList.addAll(arrayList7);
        arrayList5.clear();
        arrayList6.clear();
        arrayList8.clear();
        arrayList7.clear();
        uq5Var.b();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e() {
        tq5 tq5Var = this.a;
        if (tq5Var.e != 0) {
            Object[] objArr = tq5Var.c;
            long[] jArr = tq5Var.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                for (ca4 ca4Var : ((ea4) objArr[(i << 3) + i3]).a) {
                                    if (ca4Var != null) {
                                        ca4Var.c();
                                    }
                                }
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        } else if (i == length) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            }
            tq5Var.a();
        }
    }

    public final void f(Object obj) {
        ea4 ea4Var = (ea4) this.a.k(obj);
        if (ea4Var != null) {
            for (ca4 ca4Var : ea4Var.a) {
                if (ca4Var != null) {
                    ca4Var.c();
                }
            }
        }
    }

    public final void g(oa4 oa4Var, boolean z) {
        Object objG = this.a.g(oa4Var.getKey());
        objG.getClass();
        ca4[] ca4VarArr = ((ea4) objG).a;
        int length = ca4VarArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            ca4 ca4Var = ca4VarArr[i];
            int i3 = i2 + 1;
            if (ca4Var != null) {
                long jG = oa4Var.g(i2);
                long j = ca4Var.l;
                if (!ms3.b(j, 9223372034707292159L) && !ms3.b(j, jG)) {
                    long jC = ms3.c(jG, j);
                    hq2 hq2Var = ca4Var.e;
                    if (hq2Var != null) {
                        long jC2 = ms3.c(((ms3) ca4Var.r.getValue()).a, jC);
                        ca4Var.d(jC2);
                        ca4Var.h.setValue(Boolean.TRUE);
                        ca4Var.g = z;
                        rr5.Y(ca4Var.a, null, null, new n0(ca4Var, hq2Var, jC2, null), 3);
                    }
                }
                ca4Var.l = jG;
            }
            i++;
            i2 = i3;
        }
    }
}
