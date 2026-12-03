package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hv0 {
    public iv0 a = null;
    public boolean b = false;
    public int c = 0;
    public int d = 0;
    public int e = 0;
    public int f = 0;
    public int g = 0;
    public int h = 0;
    public int i = 0;
    public int j = 0;
    public int k = 0;
    public int l = 0;
    public int m = 0;
    public int n = 0;
    public int o = 0;
    public final int[] p = new int[2];
    public int[][] q = null;
    public int[][] r = null;
    public int[] s = null;
    public int[] t = null;
    public int[] u = null;
    public int[] v = null;

    public final void a() {
        this.g = 0;
        this.h = 0;
        this.i = 0;
        this.j = 0;
        this.k = 0;
        this.l = 0;
        this.m = 0;
        this.n = 0;
        this.o = 0;
        Arrays.fill(this.p, 0, 2, 0);
        this.q = null;
        this.r = null;
        this.s = null;
        this.t = null;
        this.u = null;
        this.v = null;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    public final void b() {
        a();
        int i = this.b;
        this.q = new int[i][];
        this.r = new int[i][];
        for (int i2 = 0; i2 < this.b; i2++) {
            this.q[i2] = new int[this.a.a + 2048];
            this.r[i2] = new int[24];
        }
        int i3 = this.a.b * 2;
        this.s = new int[i3];
        this.t = new int[i3];
        this.u = new int[i3];
        this.v = new int[i3];
        for (int i4 = 0; i4 < this.a.b * 2; i4++) {
            int[] iArr = this.t;
            this.u[i4] = -28672;
            iArr[i4] = -28672;
        }
    }

    public final void c(int i) {
        if (i < 0 || i >= this.a.b) {
            qi0.n("Start band above max number of ebands (or negative)");
        } else {
            this.e = i;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0703 A[LOOP:36: B:225:0x06ff->B:227:0x0703, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0728 A[LOOP:12: B:107:0x02d1->B:231:0x0728, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:285:0x07e2 A[EDGE_INSN: B:285:0x07e2->B:265:0x07e2 BREAK  A[LOOP:12: B:107:0x02d1->B:231:0x0728], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x024b  */
    /* JADX WARN: Type inference failed for: r8v0, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(int i, int i2) {
        int[][] iArr;
        int i3;
        int[][] iArr2;
        int[][] iArr3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int[] iArr4;
        int i9;
        int[] iArr5;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int iD;
        int i18 = i;
        ?? r8 = this.b;
        int[][] iArr6 = new int[2][];
        int[] iArr7 = new int[2];
        iv0 iv0Var = this.a;
        int i19 = iv0Var.b;
        int i20 = iv0Var.a;
        short[] sArr = iv0Var.e;
        int i21 = 0;
        while (true) {
            iArr = this.q;
            iArr6[i21] = iArr[i21];
            i3 = 2048 - i18;
            iArr7[i21] = i3;
            i21++;
            if (i21 >= r8) {
                break;
            } else {
                i18 = i;
            }
        }
        int i22 = this.i;
        int i23 = 0;
        if (i22 >= 5 || this.e != 0) {
            int i24 = this.f;
            int i25 = this.e;
            int i26 = iv0Var.c;
            if (i24 < i26) {
                i26 = i24;
            }
            if (i25 <= i26) {
                i25 = i26;
            }
            int[][] iArrW = tt3.w(r8 == true ? 1 : 0, i18);
            int i27 = this.i == 0 ? 1536 : 512;
            int i28 = 0;
            while (true) {
                int i29 = this.e;
                while (i29 < i24) {
                    int[] iArr8 = this.s;
                    int i30 = (i28 * i19) + i29;
                    int[][] iArr9 = iArrW;
                    int i31 = this.v[i30];
                    int[][] iArr10 = iArr6;
                    int i32 = iArr8[i30] - i27;
                    if (i31 <= i32) {
                        i31 = i32;
                    }
                    iArr8[i30] = i31;
                    i29++;
                    iArrW = iArr9;
                    iArr6 = iArr10;
                }
                iArr2 = iArrW;
                iArr3 = iArr6;
                int i33 = i28 + 1;
                if (i33 >= r8) {
                    break;
                }
                i28 = i33;
                iArrW = iArr2;
                iArr6 = iArr3;
                i18 = i;
            }
            int i34 = this.g;
            for (int i35 = 0; i35 < r8; i35++) {
                int i36 = this.e;
                while (i36 < i25) {
                    short s = sArr[i36];
                    int i37 = s << i2;
                    i36++;
                    int i38 = (sArr[i36] - s) << i2;
                    for (int i39 = 0; i39 < i38; i39++) {
                        i34 = (i34 * 1664525) + 1013904223;
                        iArr2[i35][i37 + i39] = i34 >> 20;
                    }
                    y06.d0(iArr2[i35], 0, i38, 32767);
                }
            }
            this.g = i34;
            int i40 = 0;
            while (true) {
                int[] iArr11 = this.q[i40];
                System.arraycopy(iArr11, i18, iArr11, 0, (i20 >> 1) + i3);
                i40++;
                if (i40 >= r8) {
                    break;
                } else {
                    i18 = i;
                }
            }
            mj7.m0(iv0Var, iArr2, iArr3, iArr7, this.s, this.e, i25, r8 == true ? 1 : 0, r8 == true ? 1 : 0, 0, i2, this.d, 0);
        } else {
            if (i22 == 0) {
                int[] iArr12 = new int[1024];
                int[] iArr13 = new int[5];
                int[] iArr14 = new int[4];
                int[] iArr15 = {0, 0, 0, 0, 0};
                int i41 = 12;
                int iD2 = sd0.D(2048, iArr[0]);
                if (r8 == 2 && iD2 <= (iD = sd0.D(2048, iArr[1]))) {
                    iD2 = iD;
                }
                if (iD2 < 1) {
                    iD2 = 1;
                }
                int iC = sd0.C(iD2) - 10;
                if (iC < 0) {
                    iC = 0;
                }
                if (r8 == 2) {
                    iC++;
                }
                for (int i42 = 1; i42 < 1024; i42++) {
                    int[] iArr16 = iArr[0];
                    int i43 = i42 * 2;
                    iArr12[i42] = ((((iArr16[i43 - 1] + iArr16[i43 + 1]) >> 1) + iArr16[i43]) >> 1) >> iC;
                }
                int[] iArr17 = iArr[0];
                iArr12[0] = (((iArr17[1] >> 1) + iArr17[0]) >> 1) >> iC;
                if (r8 == 2) {
                    for (int i44 = 1; i44 < 1024; i44++) {
                        int i45 = iArr12[i44];
                        int[] iArr18 = iArr[1];
                        int i46 = i44 * 2;
                        iArr12[i44] = i45 + (((((iArr18[i46 - 1] + iArr18[i46 + 1]) >> 1) + iArr18[i46]) >> 1) >> iC);
                    }
                    int i47 = iArr12[0];
                    int[] iArr19 = iArr[1];
                    iArr12[0] = i47 + ((((iArr19[1] >> 1) + iArr19[0]) >> 1) >> iC);
                }
                yd5.r(iArr12, iArr13, null, 0, 4, 1024);
                int i48 = iArr13[0];
                iArr13[0] = i48 + (i48 >> 13);
                for (int i49 = 1; i49 <= 4; i49++) {
                    int i50 = iArr13[i49];
                    iArr13[i49] = i50 - sd0.o((i49 * 2) * i49, i50);
                }
                r55.C(iArr14, iArr13, 4);
                int i51 = 0;
                int iN = 32767;
                for (int i52 = 4; i51 < i52; i52 = 4) {
                    iN = sd0.n(29491, iN);
                    iArr14[i51] = sd0.n(iArr14[i51], iN);
                    i51++;
                }
                int i53 = iArr14[0];
                int i54 = 2;
                int[] iArr20 = {i53 + 3277, sd0.n(26214, i53) + iArr14[1], sd0.n(26214, iArr14[1]) + iArr14[2], sd0.n(26214, iArr14[2]) + iArr14[3], sd0.n(26214, iArr14[3])};
                int i55 = iArr20[0];
                int i56 = iArr20[1];
                int i57 = iArr20[2];
                int i58 = iArr20[3];
                int i59 = iArr20[4];
                int i60 = iArr15[0];
                int i61 = iArr15[1];
                int i62 = iArr15[2];
                int i63 = iArr15[3];
                int i64 = iArr15[4];
                int i65 = i63;
                int i66 = i62;
                int i67 = 0;
                for (int i68 = 1024; i67 < i68; i68 = 1024) {
                    int i69 = iArr12[i67];
                    int i70 = i59;
                    int i71 = i55;
                    iArr12[i67] = sd0.t((i70 * i64) + (i58 * i65) + (i57 * i66) + (i56 * i61) + (i71 * i60) + ((int) (i69 << i41)), i41);
                    i67++;
                    i64 = i65;
                    i55 = i71;
                    i59 = i70;
                    i41 = 12;
                    i65 = i66;
                    i66 = i61;
                    i61 = i60;
                    i60 = i69;
                }
                iArr15[0] = i60;
                iArr15[1] = i61;
                iArr15[2] = i66;
                iArr15[3] = i65;
                iArr15[4] = i64;
                int[] iArr21 = {0, 0};
                int[] iArr22 = new int[332];
                int[] iArr23 = new int[487];
                int[] iArr24 = new int[310];
                for (int i72 = 0; i72 < 332; i72++) {
                    iArr22[i72] = iArr12[(i72 * 2) + 360];
                }
                for (int i73 = 0; i73 < 487; i73++) {
                    iArr23[i73] = iArr12[i73 * 2];
                }
                int iD3 = sd0.D(332, iArr22);
                int iD4 = sd0.D(487, iArr23);
                if (iD3 > iD4) {
                    iD4 = iD3;
                }
                if (1 > iD4) {
                    iD4 = 1;
                }
                int iC2 = sd0.C(iD4) - 11;
                if (iC2 > 0) {
                    for (int i74 = 0; i74 < 332; i74++) {
                        iArr22[i74] = iArr22[i74] >> iC2;
                    }
                    for (int i75 = 0; i75 < 487; i75++) {
                        iArr23[i75] = iArr23[i75] >> iC2;
                    }
                    i16 = iC2 * 2;
                } else {
                    i16 = 0;
                }
                s22.E(iArr24, iArr23, 332, 155, iArr21, 0, s55.J(iArr22, iArr23, iArr24, 332, 155));
                int i76 = 0;
                int i77 = 1;
                while (true) {
                    if (i76 >= 310) {
                        break;
                    }
                    iArr24[i76] = 0;
                    int i78 = i76 - (iArr21[0] * 2);
                    if (i78 < 0) {
                        i78 = 0 - i78;
                    }
                    int i79 = i54;
                    if (i78 <= i79) {
                        int i80 = 0;
                        for (int i81 = 0; i81 < 664; i81++) {
                            i80 += (iArr12[360 + i81] * iArr12[i76 + i81]) >> i16;
                        }
                        iArr24[i76] = -1 <= i80 ? i80 : -1;
                        if (i77 <= i80) {
                            i77 = i80;
                        }
                    } else {
                        int i82 = i76 - (iArr21[1] * i79);
                        if (i82 < 0) {
                            i82 = 0 - i82;
                        }
                        if (i82 > i79) {
                        }
                    }
                    i76++;
                    i54 = 2;
                }
                i4 = 1;
                s22.E(iArr24, iArr12, 664, 310, iArr21, i16 + 1, i77);
                int i83 = iArr21[0];
                if (i83 <= 0 || i83 >= 309) {
                    i17 = 0;
                    i23 = 0;
                    i5 = 720 - ((iArr21[0] * 2) - i17);
                    this.h = i5;
                    i6 = 32767;
                } else {
                    int i84 = iArr24[i83 - 1];
                    int i85 = iArr24[i83];
                    int i86 = iArr24[i83 + 1];
                    if (i86 - i84 > sd0.p((short) 22938, i85 - i84)) {
                        i17 = 1;
                    } else if (i84 - i86 > sd0.p((short) 22938, i85 - i86)) {
                        i17 = -1;
                    }
                    i23 = 0;
                    i5 = 720 - ((iArr21[0] * 2) - i17);
                    this.h = i5;
                    i6 = 32767;
                }
            } else {
                i4 = 1;
                i5 = this.h;
                i6 = 26214;
            }
            int[] iArr25 = new int[i20];
            int i87 = 1024;
            int[] iArr26 = new int[1024];
            int[] iArr27 = iv0Var.k;
            int i88 = i23;
            while (true) {
                int[] iArr28 = this.q[i88];
                int i89 = i23;
                while (i89 < i87) {
                    iArr26[i89] = sd0.t(iArr28[i89 + 1024], 12);
                    i89++;
                    i87 = 1024;
                }
                if (this.i == 0) {
                    int[] iArr29 = new int[25];
                    i9 = 24;
                    int i90 = i20;
                    i7 = i3;
                    i8 = i90;
                    i10 = i23;
                    i11 = i4;
                    yd5.r(iArr26, iArr29, iArr27, i8, 24, 1024);
                    iArr4 = iArr26;
                    iArr5 = iArr27;
                    int i91 = iArr29[i10];
                    iArr29[i10] = i91 + (i91 >> 13);
                    for (int i92 = i11; i92 <= 24; i92++) {
                        int i93 = iArr29[i92];
                        iArr29[i92] = i93 - sd0.o((i92 * 2) * i92, i93);
                    }
                    r55.C(this.r[i88], iArr29, 24);
                } else {
                    int i94 = i20;
                    i7 = i3;
                    i8 = i94;
                    iArr4 = iArr26;
                    i9 = 24;
                    iArr5 = iArr27;
                    i10 = i23;
                    i11 = i4;
                }
                int i95 = i5 * 2;
                if (i95 >= 1024) {
                    i95 = 1024;
                }
                int[] iArr30 = new int[i9];
                for (int i96 = i10; i96 < i9; i96++) {
                    iArr30[i96] = sd0.t(iArr28[(2047 - i95) - i96], 12);
                }
                int i97 = 1024 - i95;
                int[] iArr31 = this.r[i88];
                int[] iArr32 = new int[24];
                int[] iArr33 = new int[i95 + 24];
                int[] iArr34 = iArr25;
                int i98 = i88;
                for (int i99 = i10; i99 < 24; i99++) {
                    iArr32[i99] = iArr31[23 - i99];
                }
                int i100 = i10;
                for (int i101 = 24; i100 < i101; i101 = 24) {
                    iArr33[i100] = iArr30[23 - i100];
                    i100++;
                }
                for (int i102 = i10; i102 < i95; i102++) {
                    iArr33[i102 + 24] = iArr4[i97 + i102];
                }
                for (int i103 = i10; i103 < 24; i103++) {
                    iArr30[i103] = iArr4[((i97 + i95) - i103) - 1];
                }
                int i104 = i10;
                bz bzVar = new bz(i104);
                bz bzVar2 = new bz(i104);
                bz bzVar3 = new bz(i104);
                bz bzVar4 = new bz(i104);
                while (true) {
                    i12 = i97;
                    if (i104 >= i95 - 3) {
                        break;
                    }
                    bzVar.a = 0;
                    bzVar2.a = 0;
                    bzVar3.a = 0;
                    bzVar4.a = 0;
                    bz bzVar5 = bzVar;
                    bz bzVar6 = bzVar3;
                    bz bzVar7 = bzVar4;
                    int i105 = i104;
                    bz bzVar8 = bzVar2;
                    int[] iArr35 = iArr33;
                    o42.u0(iArr32, iArr35, i105, bzVar5, bzVar8, bzVar6, bzVar7, 24);
                    int i106 = i12 + i105;
                    iArr4[i106] = sd0.u(sd0.t(bzVar.a, 12) + iArr4[i106]);
                    int i107 = i106 + 1;
                    iArr4[i107] = sd0.u(sd0.t(bzVar8.a, 12) + iArr4[i107]);
                    int i108 = i106 + 2;
                    iArr4[i108] = sd0.u(sd0.t(bzVar6.a, 12) + iArr4[i108]);
                    int i109 = i106 + 3;
                    iArr4[i109] = sd0.u(sd0.t(bzVar7.a, 12) + iArr4[i109]);
                    bzVar3 = bzVar6;
                    bzVar4 = bzVar7;
                    i97 = i12;
                    iArr33 = iArr35;
                    bzVar2 = bzVar8;
                    i104 = i105 + 4;
                    bzVar = bzVar5;
                }
                int[] iArr36 = iArr33;
                while (i104 < i95) {
                    int i110 = 0;
                    for (int i111 = 0; i111 < 24; i111++) {
                        i110 += iArr32[i111] * iArr36[i104 + i111];
                    }
                    int i112 = i12 + i104;
                    iArr4[i112] = sd0.u(sd0.t(i110, 12) + iArr4[i112]);
                    i104++;
                }
                int i113 = 0;
                int i114 = 0;
                for (int i115 = i12; i115 < i95 + i12; i115++) {
                    int i116 = iArr4[i115];
                    if (i113 <= i116) {
                        i113 = i116;
                    }
                    if (i114 >= i116) {
                        i114 = i116;
                    }
                }
                int i117 = -i114;
                if (i113 <= i117) {
                    i113 = i117;
                }
                int iC3 = ((i113 <= 0 ? 0 : sd0.C(i113)) * 2) - 20;
                if (iC3 < 0) {
                    iC3 = 0;
                }
                int i118 = i95 >> 1;
                int i119 = i11;
                int i120 = i119;
                for (int i121 = 0; i121 < i118; i121++) {
                    int i122 = iArr4[(1024 - i118) + i121];
                    i120 += (i122 * i122) >> iC3;
                    int i123 = iArr4[(1024 - (i118 * 2)) + i121];
                    i119 += (i123 * i123) >> iC3;
                }
                if (i120 >= i119) {
                    i120 = i119;
                }
                int iG = sd0.G(sd0.N(i120 >> 1, i119));
                System.arraycopy(iArr28, i18, iArr28, 0, i7);
                int i124 = 1024 - i5;
                int i125 = i18 + i8;
                int iN2 = sd0.n(i6, iG);
                int i126 = 0;
                int i127 = 0;
                int i128 = 0;
                while (i126 < i125) {
                    if (i127 >= i5) {
                        i127 -= i5;
                        iN2 = sd0.n(iN2, iG);
                    }
                    int i129 = i5;
                    iArr28[i7 + i126] = (int) (sd0.n(iN2, iArr4[i124 + i127]) << 12);
                    int iT = sd0.t(iArr28[(1024 - i18) + i124 + i127], 12);
                    i128 += (iT * iT) >> 8;
                    i126++;
                    i127++;
                    i5 = i129;
                    i6 = i6;
                }
                int i130 = i5;
                int i131 = i6;
                int[] iArr37 = new int[24];
                for (int i132 = 0; i132 < 24; i132++) {
                    iArr37[i132] = sd0.t(iArr28[(2047 - i18) - i132], 12);
                }
                int[] iArr38 = this.r[i98];
                int[] iArr39 = new int[24];
                int i133 = i125 + 24;
                int[] iArr40 = new int[i133];
                bz bzVar9 = new bz(0);
                bz bzVar10 = new bz(0);
                bz bzVar11 = new bz(0);
                bz bzVar12 = new bz(0);
                for (int i134 = 0; i134 < 24; i134++) {
                    iArr39[i134] = iArr38[23 - i134];
                }
                int i135 = 0;
                while (i135 < 24) {
                    iArr40[i135] = 0 - iArr37[23 - i135];
                    i135++;
                }
                while (i135 < i133) {
                    iArr40[i135] = 0;
                    i135++;
                }
                int i136 = 0;
                while (i136 < i125 - 3) {
                    int i137 = i7 + i136;
                    bzVar9.a = iArr28[i137];
                    int i138 = i137 + 1;
                    bzVar10.a = iArr28[i138];
                    int i139 = i137 + 2;
                    bz bzVar13 = bzVar10;
                    bzVar11.a = iArr28[i139];
                    int i140 = i137 + 3;
                    bz bzVar14 = bzVar11;
                    bzVar12.a = iArr28[i140];
                    bz bzVar15 = bzVar12;
                    int i141 = i136;
                    int[] iArr41 = iArr40;
                    bz bzVar16 = bzVar9;
                    o42.u0(iArr39, iArr41, i141, bzVar16, bzVar13, bzVar14, bzVar15, 24);
                    int i142 = bzVar16.a;
                    int i143 = bzVar13.a;
                    int i144 = bzVar14.a;
                    int i145 = bzVar15.a;
                    int i146 = i141 + 24;
                    iArr41[i146] = 0 - sd0.t(i142, 12);
                    iArr28[i137] = i142;
                    int i147 = (iArr41[i146] * iArr38[0]) + i143;
                    int i148 = i141 + 25;
                    iArr41[i148] = 0 - sd0.t(i147, 12);
                    iArr28[i138] = i147;
                    int i149 = (iArr41[i146] * iArr38[i11]) + (iArr41[i148] * iArr38[0]) + i144;
                    int i150 = i141 + 26;
                    iArr41[i150] = 0 - sd0.t(i149, 12);
                    iArr28[i139] = i149;
                    int i151 = (iArr41[i146] * iArr38[2]) + (iArr41[i148] * iArr38[i11]) + (iArr41[i150] * iArr38[0]) + i145;
                    iArr41[i141 + 27] = 0 - sd0.t(i151, 12);
                    iArr28[i140] = i151;
                    i136 = i141 + 4;
                    bzVar11 = bzVar14;
                    bzVar10 = bzVar13;
                    bzVar12 = bzVar15;
                    iArr40 = iArr41;
                    bzVar9 = bzVar16;
                }
                int[] iArr42 = iArr40;
                while (i136 < i125) {
                    int i152 = i7 + i136;
                    int i153 = iArr28[i152];
                    for (int i154 = 0; i154 < 24; i154++) {
                        i153 -= iArr39[i154] * iArr42[i136 + i154];
                    }
                    iArr42[i136 + 24] = sd0.t(i153, 12);
                    iArr28[i152] = i153;
                    i136++;
                }
                for (int i155 = 0; i155 < 24; i155++) {
                    iArr37[i155] = iArr28[((i7 + i125) - i155) - 1];
                }
                int i156 = 0;
                for (int i157 = 0; i157 < i125; i157++) {
                    int iT2 = sd0.t(iArr28[i7 + i157], 12);
                    i156 += (iT2 * iT2) >> 8;
                }
                if (i128 <= (i156 >> 2)) {
                    for (int i158 = 0; i158 < i125; i158++) {
                        iArr28[i7 + i158] = 0;
                    }
                    i13 = 0;
                } else {
                    i13 = 0;
                    if (i128 < i156) {
                        int iG2 = sd0.G(sd0.N((i128 >> 1) + 1, i156 + 1));
                        for (int i159 = 0; i159 < i8; i159++) {
                            int i160 = i7 + i159;
                            iArr28[i160] = sd0.o(32767 - sd0.n(iArr5[i159], 32767 - iG2), iArr28[i160]);
                        }
                        for (int i161 = i8; i161 < i125; i161++) {
                            int i162 = i7 + i161;
                            iArr28[i162] = sd0.o(iG2, iArr28[i162]);
                        }
                    }
                    int i163 = this.j;
                    int i164 = -this.l;
                    int i165 = this.n;
                    int i166 = i7;
                    i20 = i8;
                    i87 = 1024;
                    mj7.n0(iArr34, 0, iArr28, 2048, i163, i163, i20, i164, i164, i165, i165, null, 0);
                    for (i14 = i13; i14 < i20 / 2; i14++) {
                        iArr28[i14 + 2048] = sd0.o(iArr5[(i20 - i14) - 1], iArr34[i14]) + sd0.o(iArr5[i14], iArr34[(i20 - 1) - i14]);
                    }
                    i15 = i98 + 1;
                    if (i15 < r8) {
                        break;
                    }
                    i3 = i166;
                    i88 = i15;
                    iArr25 = iArr34;
                    i4 = i11;
                    i23 = i13;
                    iArr26 = iArr4;
                    iArr27 = iArr5;
                    i5 = i130;
                    i6 = i131;
                }
                int i1632 = this.j;
                int i1642 = -this.l;
                int i1652 = this.n;
                int i1662 = i7;
                i20 = i8;
                i87 = 1024;
                mj7.n0(iArr34, 0, iArr28, 2048, i1632, i1632, i20, i1642, i1642, i1652, i1652, null, 0);
                while (i14 < i20 / 2) {
                }
                i15 = i98 + 1;
                if (i15 < r8) {
                }
            }
        }
        this.i++;
    }

    /* JADX WARN: Code restructure failed: missing block: B:215:0x04c7, code lost:
    
        r29 = r8;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0406 A[LOOP:7: B:188:0x0404->B:189:0x0406, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0439 A[LOOP:8: B:195:0x0435->B:197:0x0439, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0481  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x04fb  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0507  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0522  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0525  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x052c  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0532  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0561  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x05c1  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x060c  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0613  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0623  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x068c  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x068f  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x06a1  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x06f4  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x072f  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0785  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0787  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x078e  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x079a  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x079f  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x07a5  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x07b1  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x07d2 A[LOOP:19: B:386:0x07d0->B:387:0x07d2, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:390:0x07ee  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x080c  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x0885  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x089c  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x08a9  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x08b6  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x08b8  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x0926  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x0951  */
    /* JADX WARN: Removed duplicated region for block: B:487:0x09b6  */
    /* JADX WARN: Removed duplicated region for block: B:489:0x09bb  */
    /* JADX WARN: Removed duplicated region for block: B:492:0x09e0  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x09e7  */
    /* JADX WARN: Removed duplicated region for block: B:497:0x09f2  */
    /* JADX WARN: Removed duplicated region for block: B:514:0x0a52  */
    /* JADX WARN: Removed duplicated region for block: B:578:0x0b8d  */
    /* JADX WARN: Removed duplicated region for block: B:585:0x0bca  */
    /* JADX WARN: Removed duplicated region for block: B:589:0x0bd2  */
    /* JADX WARN: Removed duplicated region for block: B:592:0x0bfd  */
    /* JADX WARN: Removed duplicated region for block: B:593:0x0c2a  */
    /* JADX WARN: Removed duplicated region for block: B:598:0x0c48  */
    /* JADX WARN: Removed duplicated region for block: B:601:0x0c52  */
    /* JADX WARN: Removed duplicated region for block: B:603:0x0c57  */
    /* JADX WARN: Removed duplicated region for block: B:614:0x0c80  */
    /* JADX WARN: Removed duplicated region for block: B:625:0x0c9a A[LOOP:37: B:624:0x0c98->B:625:0x0c9a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:629:0x0cae A[LOOP:38: B:627:0x0caa->B:629:0x0cae, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:634:0x0ce0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:636:0x0ce2  */
    /* JADX WARN: Removed duplicated region for block: B:638:0x0ce7 A[LOOP:34: B:582:0x0bc5->B:638:0x0ce7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:639:0x0cf5 A[LOOP:25: B:483:0x0982->B:639:0x0cf5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:651:0x0e2e A[LOOP:12: B:264:0x05b2->B:651:0x0e2e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:662:0x037f A[EDGE_INSN: B:662:0x037f->B:161:0x037f BREAK  A[LOOP:3: B:83:0x01ad->B:159:0x0373], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:670:0x046a A[EDGE_INSN: B:670:0x046a->B:198:0x046a BREAK  A[LOOP:8: B:195:0x0435->B:197:0x0439], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:680:0x061b A[EDGE_INSN: B:680:0x061b->B:290:0x061b BREAK  A[LOOP:12: B:264:0x05b2->B:651:0x0e2e], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:681:0x0608 A[EDGE_INSN: B:681:0x0608->B:285:0x0608 BREAK  A[LOOP:13: B:265:0x05bd->B:284:0x0603], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:695:0x071e A[EDGE_INSN: B:695:0x071e->B:355:0x071e BREAK  A[LOOP:17: B:341:0x06f0->B:354:0x0716], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:698:0x0727 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:715:0x0995 A[EDGE_INSN: B:715:0x0995->B:485:0x0995 BREAK  A[LOOP:25: B:483:0x0982->B:639:0x0cf5], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:729:0x0c34 A[EDGE_INSN: B:729:0x0c34->B:596:0x0c34 BREAK  A[LOOP:34: B:582:0x0bc5->B:638:0x0ce7], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01b3  */
    /* JADX WARN: Type inference failed for: r9v0, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int e(byte[] bArr, int i, int i2, short[] sArr, int i3, int i4, yf2 yf2Var, int i5) {
        byte b;
        int[] iArr;
        int i6;
        int[] iArr2;
        int i7;
        yf2 yf2Var2;
        int i8;
        int i9;
        int iA;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int iJ;
        int iA2;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        char c;
        int[] iArr3;
        int i22;
        int i23;
        int iA3;
        int i24;
        int iC;
        int[] iArr4;
        int i25;
        byte b2;
        int[] iArr5;
        int i26;
        int i27;
        int i28;
        int[] iArr6;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        int i40;
        int i41;
        int i42;
        int i43;
        int i44;
        int i45;
        int i46;
        int i47;
        int i48;
        int i49;
        int i50;
        int i51;
        int i52;
        int i53;
        int i54;
        int iG;
        int i55;
        int i56;
        int[] iArr7;
        int iA4;
        int i57;
        int i58;
        int i59;
        int i60;
        int i61;
        int i62;
        int i63;
        int i64;
        int i65;
        int i66;
        int iB;
        int i67;
        int i68;
        int i69;
        yf2 yf2Var3;
        int i70;
        int i71;
        int[][] iArr8;
        int[] iArr9;
        byte b3;
        int i72;
        int i73;
        int i74;
        int i75;
        int i76;
        int i77;
        int i78;
        int i79;
        int[] iArr10;
        int[] iArr11;
        int i80;
        int i81;
        int i82;
        int i83;
        int i84;
        int i85;
        int i86;
        int i87;
        int i88;
        int i89;
        int i90;
        int i91;
        int i92;
        int i93;
        int i94;
        int i95;
        short s;
        int i96;
        int i97;
        int i98;
        int i99;
        int i100;
        int i101;
        yf2 yf2Var4;
        int i102;
        int i103;
        int[] iArr12;
        int i104;
        int[] iArr13;
        byte b4;
        int i105;
        int i106;
        int i107;
        char c2;
        int i108;
        int i109;
        int i110;
        int[] iArr14;
        int i111;
        int[] iArr15;
        int[] iArr16;
        int i112;
        int[] iArr17;
        int[][] iArr18;
        int i113;
        int i114;
        int i115;
        int i116;
        int i117;
        int i118;
        int i119;
        int i120;
        int iA5;
        yf2 yf2Var5;
        int i121;
        long j;
        long j2;
        long j3;
        int i122;
        int iB2;
        int iC2;
        int i123 = i2;
        int[] iArr19 = new int[2];
        ?? r9 = this.b;
        int i124 = this.c;
        iv0 iv0Var = this.a;
        int i125 = iv0Var.b;
        byte b5 = iv0Var.a;
        short[] sArr2 = iv0Var.e;
        int i126 = this.e;
        int i127 = this.f;
        int i128 = this.d * i4;
        int[] iArr20 = this.s;
        int[] iArr21 = this.t;
        int[] iArr22 = this.u;
        int[] iArr23 = this.v;
        int[][] iArr24 = new int[2][];
        int i129 = 0;
        int i130 = 0;
        while (true) {
            b = iv0Var.f;
            iArr = iArr19;
            if (i129 > b || (iv0Var.g << i129) == i128) {
                break;
            }
            i129++;
            iArr19 = iArr;
        }
        if (i129 <= b) {
            int i131 = 1 << i129;
            if (i123 < 0 || i123 > 1275) {
                return -1;
            }
            int i132 = iv0Var.g * i131;
            byte b6 = b5;
            int i133 = 0;
            while (true) {
                iArr24[i133] = this.q[i133];
                i6 = 2048 - i132;
                iArr[i133] = i6;
                int i134 = i133 + 1;
                if (i134 >= r9) {
                    break;
                }
                i123 = i2;
                i133 = i134;
                iArr20 = iArr20;
            }
            byte b7 = iv0Var.c;
            int i135 = i127 > b7 ? b7 : i127;
            int[] iArr25 = this.p;
            if (bArr == null || i123 <= 1) {
                d(i132, i129);
                mj7.u0(iArr24, iArr, sArr, i3, i132, r9 == true ? 1 : 0, this.d, iv0Var.d, iArr25, i5);
                return i128 / this.d;
            }
            if (yf2Var == null) {
                yf2Var2 = new yf2();
                iArr2 = iArr20;
                yf2Var2.e(bArr, i, i123);
                i7 = 1;
            } else {
                iArr2 = iArr20;
                i7 = 1;
                yf2Var2 = yf2Var;
            }
            if (i124 == i7) {
                int i136 = 0;
                while (i136 < i125) {
                    int i137 = iArr2[i136];
                    int i138 = i136;
                    int i139 = iArr2[i125 + i136];
                    if (i137 <= i139) {
                        i137 = i139;
                    }
                    iArr2[i138] = i137;
                    i136 = i138 + 1;
                }
            }
            int i140 = i123 * 8;
            int iJ2 = yf2Var2.j();
            if (iJ2 >= i140) {
                i8 = iJ2;
                i9 = r9 == true ? 1 : 0;
                iA = 1;
            } else if (iJ2 == 1) {
                i8 = iJ2;
                i9 = r9 == true ? 1 : 0;
                iA = yf2Var2.a(15L);
            } else {
                i8 = iJ2;
                i9 = r9 == true ? 1 : 0;
                iA = 0;
            }
            if (iA != 0) {
                yf2Var2.g = (i140 - yf2Var2.j()) + yf2Var2.g;
                i10 = i140;
            } else {
                i10 = i8;
            }
            int i141 = iA;
            int iJ3 = i10;
            if (i126 != 0 || iJ3 + 16 > i140) {
                i11 = i9;
                i12 = 0;
                i13 = 0;
                i14 = 0;
            } else {
                if (yf2Var2.a(1L) != 0) {
                    int iG2 = (int) yf2Var2.g(6L);
                    iB2 = (yf2Var2.b(iG2 + 4) + (16 << iG2)) - 1;
                    int iB3 = yf2Var2.b(3);
                    if (yf2Var2.j() + 2 <= i140) {
                        i11 = i9;
                        iC2 = yf2Var2.c(jv0.h, 2);
                    } else {
                        i11 = i9;
                        iC2 = 0;
                    }
                    i122 = (iB3 + 1) * 3072;
                } else {
                    i11 = i9;
                    i122 = 0;
                    iB2 = 0;
                    iC2 = 0;
                }
                i13 = i122;
                i12 = iB2;
                i14 = iC2;
                iJ3 = yf2Var2.j();
            }
            if (i129 > 0) {
                i15 = i12;
                if (iJ3 + 3 <= i140) {
                    iA2 = yf2Var2.a(3L);
                    iJ = yf2Var2.j();
                }
                i16 = iA2 == 0 ? i131 : 0;
                i17 = iA2;
                int iA6 = iJ + 3 > i140 ? yf2Var2.a(3L) : 0;
                short[] sArr3 = jv0.d[i129][iA6];
                i18 = iA6;
                int[] iArr26 = new int[2];
                iArr26[0] = 0;
                iArr26[1] = 0;
                if (i18 == 0) {
                    i19 = 4915;
                    i20 = 0;
                } else {
                    i19 = y06.t[i129];
                    i20 = y06.s[i129];
                }
                int i142 = yf2Var2.c * 8;
                i21 = i126;
                while (true) {
                    int i143 = 7;
                    if (i21 < i127) {
                        break;
                    }
                    int i144 = i19;
                    int i145 = 0;
                    while (true) {
                        sd0.s(i145 < 2);
                        int iJ4 = i142 - yf2Var2.j();
                        int i146 = i145;
                        if (iJ4 >= 15) {
                            int i147 = (i21 < 20 ? i21 : 20) * 2;
                            long j4 = sArr3[i147] << 7;
                            i120 = i21;
                            int i148 = sArr3[i147 + 1] << 6;
                            long jB = j4;
                            long j5 = yf2Var2.i >> 15;
                            yf2Var2.k = j5;
                            long jB2 = sd0.b(yf2Var2.j / j5);
                            long jB3 = sd0.b(32768L);
                            long jB4 = sd0.b(jB2 + 1);
                            long j6 = 32768 - jB4;
                            if (32768 < jB4) {
                                yf2Var5 = yf2Var2;
                                i121 = -1;
                            } else {
                                yf2Var5 = yf2Var2;
                                i121 = 0;
                            }
                            long jB5 = sd0.b(jB3 - (jB4 + (j6 & i121)));
                            if (jB5 >= jB) {
                                j = jB5;
                                long j7 = 1;
                                long jB6 = (sd0.b(sd0.b(32736 - jB) * (16384 - i148)) >> 15) + 1;
                                int i149 = 1;
                                while (jB6 > j7) {
                                    long j8 = jB6 * 2;
                                    long j9 = jB + j8;
                                    if (j < j9) {
                                        break;
                                    }
                                    jB = sd0.b(j9);
                                    jB6 = sd0.b(((j8 - 2) * i148) >> 15) + 1;
                                    i149++;
                                    j7 = 1;
                                }
                                iA5 = i149;
                                if (jB6 <= j7) {
                                    j3 = jB6;
                                    iA5 += ((int) (j - jB)) >> 1;
                                    jB = sd0.b(sd0.b(r7 * 2) + jB);
                                } else {
                                    j3 = jB6;
                                }
                                long j10 = jB + j3;
                                if (j < j10) {
                                    iA5 = -iA5;
                                } else {
                                    jB = sd0.b(j10);
                                }
                                j2 = j3;
                            } else {
                                j = jB5;
                                j2 = jB;
                                jB = 0;
                                iA5 = 0;
                            }
                            sd0.s(jB < 32768);
                            sd0.s(j2 > 0);
                            sd0.s(jB <= j);
                            long j11 = jB + j2;
                            sd0.s(j < ((j11 > 32768L ? 1 : (j11 == 32768L ? 0 : -1)) < 0 ? j11 : 32768L));
                            long j12 = jB;
                            yf2 yf2Var6 = yf2Var5;
                            yf2Var6.h(j12, j11 < 32768 ? j11 : 32768L, 32768L);
                            yf2Var2 = yf2Var6;
                        } else {
                            i120 = i21;
                            if (iJ4 >= 2) {
                                int iC3 = yf2Var2.c(y06.u, 2);
                                iA5 = (iC3 >> 1) ^ (-(iC3 & 1));
                            } else {
                                iA5 = iJ4 >= 1 ? 0 - yf2Var2.a(1L) : -1;
                            }
                        }
                        int i150 = (int) (iA5 << 10);
                        int i151 = (iv0Var.b * i146) + i120;
                        int i152 = iArr2[i151];
                        if (-9216 > i152) {
                            i152 = -9216;
                        }
                        iArr2[i151] = i152;
                        int i153 = (int) (i150 << i143);
                        int iT = sd0.t(i152 * i20, 8) + iArr26[i146] + i153;
                        if (-3670016 > iT) {
                            iT = -3670016;
                        }
                        iArr2[(iv0Var.b * i146) + i120] = sd0.t(iT, i143);
                        iArr26[i146] = (iArr26[i146] + i153) - (sd0.t(i150, 8) * i144);
                        i145 = i146 + 1;
                        if (i145 >= i124) {
                            break;
                        }
                        i21 = i120;
                        i143 = 7;
                    }
                    i21 = i120 + 1;
                    i19 = i144;
                }
                c = '\n';
                int[] iArr27 = new int[i125];
                int i154 = yf2Var2.c * 8;
                int iJ5 = yf2Var2.j();
                int i155 = i17 == 0 ? 2 : 4;
                if (i129 <= 0) {
                    iArr3 = iArr27;
                    int i156 = (iJ5 + i155) + 1 <= i154 ? 1 : 0;
                    int i157 = i154 - i156;
                    int i158 = i155;
                    i22 = i156;
                    int i159 = i158;
                    int iJ6 = iJ5;
                    i23 = i126;
                    int i160 = 0;
                    int i161 = 0;
                    while (i23 < i127) {
                        if (iJ6 + i159 <= i157) {
                            i118 = i157;
                            i119 = i23;
                            int iA7 = i161 ^ yf2Var2.a(i159);
                            i161 = iA7;
                            iJ6 = yf2Var2.j();
                            i160 |= iA7;
                        } else {
                            i118 = i157;
                            i119 = i23;
                        }
                        iArr3[i119] = i161;
                        i159 = i17 != 0 ? 4 : 5;
                        i23 = i119 + 1;
                        i157 = i118;
                    }
                    if (i22 != 0) {
                        byte[] bArr2 = jv0.e[i129];
                        int i162 = i17 * 4;
                        iA3 = bArr2[i162 + i160] != bArr2[(i162 + 2) + i160] ? yf2Var2.a(1L) : 0;
                    }
                    for (i24 = i126; i24 < i127; i24++) {
                        iArr3[i24] = jv0.e[i129][(iA3 * 2) + (i17 * 4) + iArr3[i24]];
                    }
                    iC = yf2Var2.j() + 4 <= i140 ? yf2Var2.c(jv0.g, 5) : 2;
                    iArr4 = new int[i125];
                    i25 = 0;
                    while (true) {
                        b2 = iv0Var.b;
                        if (i25 >= b2) {
                            break;
                        }
                        short[] sArr4 = iv0Var.e;
                        int i163 = i25 + 1;
                        int[] iArr28 = iArr4;
                        iArr28[i25] = (((iv0Var.m.c[((((i129 * 2) + i124) - 1) * b2) + i25] + 64) * i124) * ((sArr4[i163] - sArr4[i25]) << i129)) >> 2;
                        i25 = i163;
                        iArr4 = iArr28;
                    }
                    iArr5 = iArr4;
                    i26 = 64;
                    int[] iArr29 = new int[i125];
                    int i164 = i140 << 3;
                    int iK = yf2Var2.k();
                    i27 = i126;
                    int i165 = 6;
                    while (i27 < i127) {
                        int i166 = i27 + 1;
                        int i167 = ((sArr2[i166] - sArr2[i27]) * i124) << i129;
                        int i168 = i27;
                        int i169 = i167 << 3;
                        int i170 = i165;
                        if (48 > i167) {
                            i167 = 48;
                        }
                        if (i169 >= i167) {
                            i169 = i167;
                        }
                        int i171 = i169;
                        int iK2 = iK;
                        int i172 = 0;
                        int i173 = i170;
                        while (true) {
                            i116 = iK2;
                            if (i116 + (i173 << 3) >= i164 || i172 >= iArr5[i168]) {
                                break;
                            }
                            i117 = i164;
                            int iA8 = yf2Var2.a(i173);
                            iK2 = yf2Var2.k();
                            if (iA8 == 0) {
                                i116 = iK2;
                                break;
                            }
                            i172 += i171;
                            i164 = i117 - i171;
                            i173 = 1;
                        }
                        iArr29[i168] = i172;
                        if (i172 > 0) {
                            int i174 = i170 - 1;
                            if (2 > i174) {
                                i174 = 2;
                            }
                            i165 = i174;
                        } else {
                            i165 = i170;
                        }
                        i164 = i117;
                        i27 = i166;
                        iK = i116;
                    }
                    int[] iArr30 = new int[i125];
                    int iC4 = iK + 48 <= i164 ? yf2Var2.c(jv0.f, 7) : 5;
                    int iK3 = (i164 - yf2Var2.k()) - 1;
                    int i175 = (i17 == 0 || i129 < 2 || iK3 < ((i129 + 2) << 3)) ? 0 : 8;
                    i28 = iK3 - i175;
                    iArr6 = new int[i125];
                    int[] iArr31 = new int[i125];
                    byte[] bArr3 = y76.u;
                    if (i28 <= 0) {
                        i28 = 0;
                    }
                    int i176 = iv0Var.b;
                    i29 = i129;
                    int i177 = i28 >= 8 ? 8 : 0;
                    i30 = i28 - i177;
                    if (i124 != 2 || (i115 = bArr3[i127 - i126]) > i30) {
                        i31 = i125;
                        i32 = i30;
                        i33 = 0;
                        i34 = 0;
                    } else {
                        int i178 = i30 - i115;
                        i34 = i115;
                        int i179 = i178 >= 8 ? 8 : 0;
                        int i180 = i178 - i179;
                        i33 = i179;
                        i32 = i180;
                        i31 = i125;
                    }
                    int[] iArr32 = new int[i176];
                    int[] iArr33 = new int[i176];
                    int[] iArr34 = new int[i176];
                    int[] iArr35 = new int[i176];
                    i35 = i126;
                    while (i35 < i127) {
                        int i181 = i35;
                        int i182 = i124 << 3;
                        int[] iArr36 = iArr35;
                        short[] sArr5 = iv0Var.e;
                        int i183 = i181 + 1;
                        int i184 = sArr5[i183] - sArr5[i181];
                        int i185 = (((i184 * 3) << i29) << 3) >> 4;
                        if (i182 > i185) {
                            i185 = i182;
                        }
                        iArr34[i181] = i185;
                        int i186 = ((((i127 - i181) - 1) * (((iC4 - 5) - i29) * (i184 * i124))) * (1 << (i29 + 3))) >> 6;
                        iArr36[i181] = i186;
                        if ((i184 << i29) == 1) {
                            iArr36[i181] = i186 - i182;
                        }
                        iArr35 = iArr36;
                        i35 = i183;
                    }
                    int[] iArr37 = iArr35;
                    i36 = iv0Var.h - 1;
                    i37 = 1;
                    while (true) {
                        int i187 = (i37 + i36) >> 1;
                        int i188 = i36;
                        i38 = i127;
                        i39 = 0;
                        boolean z = false;
                        while (true) {
                            i40 = i38 - 1;
                            if (i38 <= i126) {
                                break;
                            }
                            int i189 = i38;
                            short[] sArr6 = iv0Var.e;
                            int i190 = ((((sArr6[i189] - sArr6[i40]) * i124) * iv0Var.i[(i187 * i176) + i40]) << i29) >> 2;
                            if (i190 > 0 && (i190 = i190 + iArr37[i40]) < 0) {
                                i190 = 0;
                            }
                            int i191 = i190 + iArr29[i40];
                            int i192 = i37;
                            if (i191 >= iArr34[i40] || z) {
                                int i193 = iArr5[i40];
                                if (i191 >= i193) {
                                    i191 = i193;
                                }
                                i39 += i191;
                                z = true;
                            } else {
                                int i194 = i124 << 3;
                                if (i191 >= i194) {
                                    i39 += i194;
                                }
                            }
                            i38 = i40;
                            i37 = i192;
                        }
                        int i195 = i37;
                        if (i39 > i32) {
                            i36 = i187 - 1;
                            i37 = i195;
                        } else {
                            i37 = i187 + 1;
                            i36 = i188;
                        }
                        if (i37 > i36) {
                            break;
                        }
                        i26 = i26;
                        i131 = i131;
                        i11 = i11;
                        i15 = i15;
                        i16 = i16;
                        iArr3 = iArr3;
                        i33 = i33;
                        iArr = iArr;
                        i126 = i126;
                        yf2Var2 = yf2Var2;
                        i132 = i132;
                        i140 = i140;
                        i141 = i141;
                    }
                    int i196 = i37 - 1;
                    i41 = i126;
                    i42 = i41;
                    while (i42 < i127) {
                        int i197 = i42;
                        short[] sArr7 = iv0Var.e;
                        int i198 = i197 + 1;
                        int i199 = (sArr7[i198] - sArr7[i197]) * i124;
                        short[] sArr8 = iv0Var.i;
                        int i200 = ((sArr8[(i196 * i176) + i197] * i199) << i29) >> 2;
                        int i201 = i37 >= iv0Var.h ? iArr5[i197] : ((i199 * sArr8[(i37 * i176) + i197]) << i29) >> 2;
                        if (i200 > 0) {
                            int i202 = i200 + iArr37[i197];
                            if (i202 < 0) {
                                i202 = 0;
                            }
                            i200 = i202;
                        }
                        if (i201 > 0 && (i201 = i201 + iArr37[i197]) < 0) {
                            i201 = 0;
                        }
                        if (i196 > 0) {
                            i200 += iArr29[i197];
                        }
                        int i203 = iArr29[i197];
                        int i204 = i201 + i203;
                        if (i203 > 0) {
                            i41 = i197;
                        }
                        int i205 = i204 - i200;
                        if (i205 < 0) {
                            i205 = 0;
                        }
                        iArr32[i197] = i200;
                        iArr33[i197] = i205;
                        i42 = i198;
                    }
                    int i206 = i124 << 3;
                    int i207 = i124 > 1 ? 1 : 0;
                    int i208 = i29 << 3;
                    i43 = i33;
                    int i209 = i26;
                    i44 = 0;
                    int i210 = 0;
                    for (i45 = 6; i44 < i45; i45 = 6) {
                        int i211 = (i210 + i209) >> 1;
                        int i212 = i44;
                        int i213 = i127;
                        int i214 = 0;
                        boolean z2 = false;
                        while (true) {
                            int i215 = i213 - 1;
                            if (i213 <= i126) {
                                break;
                            }
                            int i216 = iArr32[i215] + ((iArr33[i215] * i211) >> 6);
                            int i217 = i175;
                            if (i216 >= iArr34[i215] || z2) {
                                int i218 = iArr5[i215];
                                if (i216 >= i218) {
                                    i216 = i218;
                                }
                                i214 += i216;
                                z2 = true;
                            } else if (i216 >= i206) {
                                i214 += i206;
                            }
                            i213 = i215;
                            i175 = i217;
                        }
                        int i219 = i175;
                        if (i214 > i32) {
                            i209 = i211;
                        } else {
                            i210 = i211;
                        }
                        i44 = i212 + 1;
                        i175 = i219;
                    }
                    int i220 = i175;
                    i46 = i127;
                    boolean z3 = false;
                    i47 = 0;
                    while (true) {
                        i48 = i46 - 1;
                        if (i46 <= i126) {
                            break;
                        }
                        int i221 = iArr32[i48] + ((iArr33[i48] * i210) >> 6);
                        int i222 = i32;
                        if (i221 >= iArr34[i48] || z3) {
                            z3 = true;
                        } else {
                            i221 = i221 >= i206 ? i206 : 0;
                        }
                        int i223 = iArr5[i48];
                        if (i221 >= i223) {
                            i221 = i223;
                        }
                        iArr6[i48] = i221;
                        i47 += i221;
                        i46 = i48;
                        i32 = i222;
                    }
                    int i224 = i32;
                    i49 = i127;
                    i50 = i34;
                    while (true) {
                        i51 = i49 - 1;
                        if (i51 <= i41) {
                            i52 = i50;
                            i53 = i47;
                            i54 = i224 + i177;
                            break;
                        }
                        int i225 = i41;
                        int i226 = i224 - i47;
                        i52 = i50;
                        short[] sArr9 = iv0Var.e;
                        int iH = sd0.H(i226, sArr9[i49] - sArr9[i126]);
                        short[] sArr10 = iv0Var.e;
                        short s2 = sArr10[i49];
                        short s3 = sArr10[i126];
                        int i227 = i226 - ((s2 - s3) * iH);
                        short s4 = sArr10[i51];
                        int i228 = i227 - (s4 - s3);
                        if (i228 > 0) {
                            s = s4;
                            i96 = i228;
                        } else {
                            s = s4;
                            i96 = i130;
                        }
                        i53 = i47;
                        int iE = fo0.e(iH, s2 - s, iArr6[i51], i96);
                        int i229 = iArr34[i51];
                        int i230 = i206 + 8;
                        if (i229 <= i230) {
                            i229 = i230;
                        }
                        if (iE < i229) {
                            int i231 = i29;
                            i97 = iE;
                            i98 = i231;
                            i99 = i141;
                            i100 = i140;
                            i101 = i132;
                            yf2Var4 = yf2Var2;
                            i102 = i126;
                            i103 = i127;
                            iArr12 = iArr5;
                            i104 = i11;
                            iArr13 = iArr;
                            b4 = b6;
                            i105 = i135;
                            i106 = i13;
                            i107 = i15;
                            c2 = c;
                            i108 = i49;
                            i109 = i26;
                            i110 = iC;
                            iArr14 = iArr3;
                            i111 = i16;
                            iArr15 = iArr2;
                            iArr16 = iArr21;
                            i112 = i131;
                            iArr17 = iArr6;
                            iArr18 = iArr24;
                            i113 = i14;
                            i114 = i17;
                        } else {
                            if (yf2Var2.a(1L) != 0) {
                                i54 = i224;
                                break;
                            }
                            i98 = i29;
                            i99 = i141;
                            i100 = i140;
                            i101 = i132;
                            yf2Var4 = yf2Var2;
                            i102 = i126;
                            i103 = i127;
                            iArr12 = iArr5;
                            i104 = i11;
                            iArr13 = iArr;
                            b4 = b6;
                            i105 = i135;
                            i106 = i13;
                            i107 = i15;
                            c2 = c;
                            i108 = i49;
                            i109 = i26;
                            i110 = iC;
                            iArr14 = iArr3;
                            i111 = i16;
                            iArr15 = iArr2;
                            iArr16 = iArr21;
                            i112 = i131;
                            iArr17 = iArr6;
                            iArr18 = iArr24;
                            i113 = i14;
                            i114 = i17;
                            i97 = iE - 8;
                            i53 += 8;
                        }
                        int i232 = i97;
                        int i233 = i53 - (iArr17[i51] + i52);
                        if (i52 > 0) {
                            i52 = bArr3[i51 - i102];
                        }
                        int i234 = i233 + i52;
                        if (i232 >= i206) {
                            i234 += i206;
                            iArr17[i51] = i206;
                            i130 = 0;
                        } else {
                            i130 = 0;
                            iArr17[i51] = 0;
                        }
                        int i235 = i108 - 1;
                        i29 = i98;
                        iArr2 = iArr15;
                        i15 = i107;
                        i13 = i106;
                        i14 = i113;
                        iArr6 = iArr17;
                        iArr21 = iArr16;
                        i135 = i105;
                        i127 = i103;
                        i26 = i109;
                        i17 = i114;
                        iC = i110;
                        i41 = i225;
                        c = c2;
                        i49 = i235;
                        iArr24 = iArr18;
                        i126 = i102;
                        i11 = i104;
                        iArr5 = iArr12;
                        i50 = i52;
                        b6 = b4;
                        i131 = i112;
                        i47 = i234;
                        yf2Var2 = yf2Var4;
                        i16 = i111;
                        iArr3 = iArr14;
                        iArr = iArr13;
                        i132 = i101;
                        i140 = i100;
                        i141 = i99;
                    }
                    sd0.s(i49 > i126 ? 1 : i130);
                    iG = i52 > 0 ? ((int) yf2Var2.g((i49 + 1) - i126)) + i126 : i130;
                    i55 = iG;
                    if (iG <= i126) {
                        i54 += i43;
                        i43 = i130;
                    }
                    if (i43 > 0) {
                        i56 = i54;
                        iArr7 = iArr5;
                        iA4 = yf2Var2.a(1L);
                    } else {
                        i56 = i54;
                        iArr7 = iArr5;
                        iA4 = i130;
                    }
                    int i236 = i56 - i53;
                    short[] sArr11 = iv0Var.e;
                    int iH2 = sd0.H(i236, sArr11[i49] - sArr11[i126]);
                    short[] sArr12 = iv0Var.e;
                    int i237 = i236 - ((sArr12[i49] - sArr12[i126]) * iH2);
                    i57 = i126;
                    while (i57 < i49) {
                        int i238 = iArr6[i57];
                        int i239 = iH2;
                        short[] sArr13 = iv0Var.e;
                        int i240 = i57 + 1;
                        iArr6[i57] = ((sArr13[i240] - sArr13[i57]) * i239) + i238;
                        iH2 = i239;
                        i57 = i240;
                    }
                    i58 = i126;
                    while (i58 < i49) {
                        short[] sArr14 = iv0Var.e;
                        int i241 = i58 + 1;
                        int i242 = sArr14[i241] - sArr14[i58];
                        if (i237 < i242) {
                            i242 = i237;
                        }
                        iArr6[i58] = iArr6[i58] + i242;
                        i237 -= i242;
                        i58 = i241;
                    }
                    i59 = i126;
                    int[] iArr38 = iArr7;
                    i60 = i130;
                    while (i59 < i49) {
                        sd0.s(iArr6[i59] >= 0 ? 1 : i130);
                        short[] sArr15 = iv0Var.e;
                        int i243 = i59 + 1;
                        int i244 = (sArr15[i243] - sArr15[i59]) << i29;
                        int i245 = iArr6[i59] + i60;
                        int i246 = i49;
                        if (i244 > 1) {
                            int i247 = i245 - iArr38[i59];
                            if (i247 <= 0) {
                                i247 = i130;
                            }
                            int i248 = i245 - i247;
                            iArr6[i59] = i248;
                            int i249 = i247;
                            int i250 = (i124 * i244) + ((i124 != 2 || i244 <= 2 || iA4 != 0 || i59 >= i55) ? i130 : 1);
                            i89 = i59;
                            int i251 = (iv0Var.j[i89] + i208) * i250;
                            int i252 = (i251 >> 1) - (i250 * 21);
                            if (i244 == 2) {
                                i252 += (i250 << 3) >> 2;
                            }
                            int i253 = i248 + i252;
                            if (i253 < ((i250 * 2) << 3)) {
                                i91 = i251 >> 2;
                            } else {
                                if (i253 < ((i250 * 3) << 3)) {
                                    i91 = i251 >> 3;
                                }
                                i92 = i248 + i252 + (i250 << 2);
                                if (i92 < 0) {
                                    i92 = i130;
                                }
                                iArr30[i89] = i92;
                                int iH3 = sd0.H(i92, i250) >> 3;
                                iArr30[i89] = iH3;
                                i93 = iH3 * i124;
                                i94 = iArr6[i89];
                                if (i93 > (i94 >> 3)) {
                                    iArr30[i89] = (i94 >> i207) >> 3;
                                }
                                i95 = iArr30[i89];
                                if (i95 >= 8) {
                                    i95 = 8;
                                }
                                iArr30[i89] = i95;
                                iArr31[i89] = i95 * (i250 << 3) < iArr6[i89] + i252 ? 1 : i130;
                                iArr6[i89] = iArr6[i89] - ((iArr30[i89] * i124) << 3);
                                i90 = i249;
                            }
                            i252 += i91;
                            i92 = i248 + i252 + (i250 << 2);
                            if (i92 < 0) {
                            }
                            iArr30[i89] = i92;
                            int iH32 = sd0.H(i92, i250) >> 3;
                            iArr30[i89] = iH32;
                            i93 = iH32 * i124;
                            i94 = iArr6[i89];
                            if (i93 > (i94 >> 3)) {
                            }
                            i95 = iArr30[i89];
                            if (i95 >= 8) {
                            }
                            iArr30[i89] = i95;
                            iArr31[i89] = i95 * (i250 << 3) < iArr6[i89] + i252 ? 1 : i130;
                            iArr6[i89] = iArr6[i89] - ((iArr30[i89] * i124) << 3);
                            i90 = i249;
                        } else {
                            i89 = i59;
                            int i254 = i245 - i206;
                            if (i254 < 0) {
                                i254 = i130;
                            }
                            iArr6[i89] = i245 - i254;
                            iArr30[i89] = i130;
                            iArr31[i89] = 1;
                            i90 = i254;
                        }
                        if (i90 > 0) {
                            int i255 = i90 >> (i207 + 3);
                            int i256 = iArr30[i89];
                            int i257 = 8 - i256;
                            if (i255 >= i257) {
                                i255 = i257;
                            }
                            iArr30[i89] = i256 + i255;
                            int i258 = (i255 * i124) << 3;
                            iArr31[i89] = i258 >= i90 - i60 ? 1 : i130;
                            i90 -= i258;
                        }
                        i60 = i90;
                        sd0.s(iArr6[i89] >= 0 ? 1 : i130);
                        sd0.s(iArr30[i89] >= 0 ? 1 : i130);
                        i59 = i243;
                        i49 = i246;
                    }
                    i61 = i49;
                    while (i59 < i127) {
                        int i259 = (iArr6[i59] >> i207) >> 3;
                        iArr30[i59] = i259;
                        sd0.s(((i259 * i124) << 3) == iArr6[i59] ? 1 : i130);
                        iArr6[i59] = i130;
                        iArr31[i59] = iArr30[i59] < 1 ? 1 : i130;
                        i59++;
                    }
                    i62 = i126;
                    while (i62 < i127) {
                        if (iArr30[i62] <= 0) {
                            i88 = i62;
                        } else {
                            int i260 = i130;
                            while (true) {
                                i88 = i62;
                                int i261 = i260;
                                int iB4 = ((((int) (yf2Var2.b(iArr30[i62]) << c)) + 512) >> iArr30[i88]) - 512;
                                int i262 = (iv0Var.b * i261) + i88;
                                iArr2[i262] = iArr2[i262] + iB4;
                                i260 = i261 + 1;
                                if (i260 >= i124) {
                                    break;
                                }
                                i62 = i88;
                            }
                        }
                        i62 = i88 + 1;
                    }
                    i63 = i130;
                    while (true) {
                        int[] iArr39 = this.q[i63];
                        i64 = i130;
                        System.arraycopy(iArr39, i132, iArr39, i64, (b6 / 2) + i6);
                        i63++;
                        i65 = i11;
                        if (i63 >= i65) {
                            break;
                        }
                        i13 = i13;
                        i127 = i127;
                        i61 = i61;
                        i135 = i135;
                        iA4 = iA4;
                        i126 = i126;
                        i131 = i131;
                        i60 = i60;
                        yf2Var2 = yf2Var2;
                        i130 = 0;
                        i14 = i14;
                        iArr6 = iArr6;
                        i16 = i16;
                        i26 = i26;
                        iArr3 = iArr3;
                        iArr = iArr;
                        i132 = i132;
                        i11 = i65;
                        i55 = i55;
                        iArr2 = iArr2;
                    }
                    int i263 = i124 * i31;
                    short[] sArr16 = new short[i263];
                    int i264 = i132;
                    int[][] iArrW = tt3.w(i124, i264);
                    bz bzVar = new bz(this.g);
                    int[] iArr40 = iArr6;
                    int i265 = i16;
                    i66 = i29;
                    int i266 = i61;
                    yf2 yf2Var7 = yf2Var2;
                    dt1.g0(iv0Var, i126, i127, iArrW[i64], i124 == 2 ? iArrW[1] : null, sArr16, iArr40, i265, iC, iA4, i55, iArr3, (i2 * 64) - i220, i60, yf2Var7, i66, i266, bzVar);
                    int i267 = i126;
                    int i268 = i127;
                    yf2 yf2Var8 = yf2Var7;
                    this.g = bzVar.a;
                    iB = i220 > 0 ? yf2Var8.b(1) : 0;
                    int iJ7 = i140 - yf2Var8.j();
                    i67 = 0;
                    while (i67 < 2) {
                        int i269 = i267;
                        while (i269 < i268 && iJ7 >= i124) {
                            int i270 = i65;
                            int i271 = iJ7;
                            if (iArr30[i269] >= 8 || iArr31[i269] != i67) {
                                i87 = i264;
                            } else {
                                int i272 = 0;
                                while (true) {
                                    i87 = i264;
                                    int iB5 = (((int) (yf2Var8.b(1) << c)) - 512) >> (iArr30[i269] + 1);
                                    int i273 = (iv0Var.b * i272) + i269;
                                    iArr2[i273] = iArr2[i273] + iB5;
                                    i271--;
                                    int i274 = i272 + 1;
                                    if (i274 >= i124) {
                                        break;
                                    }
                                    i272 = i274;
                                    i264 = i87;
                                }
                            }
                            iJ7 = i271;
                            i269++;
                            i65 = i270;
                            i264 = i87;
                        }
                        i67++;
                        i65 = i65;
                        iJ7 = iJ7;
                        i264 = i264;
                    }
                    i68 = i65;
                    int i275 = i264;
                    if (iB != 0) {
                        int i276 = this.g;
                        int i277 = i267;
                        while (i277 < i268) {
                            short[] sArr17 = iv0Var.e;
                            int i278 = i277 + 1;
                            int i279 = sArr17[i278] - sArr17[i277];
                            sd0.s(iArr40[i277] >= 0);
                            int i280 = iArr40[i277] + 1;
                            short[] sArr18 = iv0Var.e;
                            yf2 yf2Var9 = yf2Var8;
                            int i281 = i276;
                            int iA9 = sd0.A(0 - ((int) ((sd0.H(i280, sArr18[i278] - sArr18[i277]) >> i66) << 7))) >> 1;
                            if (32767 < iA9) {
                                iA9 = 32767;
                            }
                            int iP = sd0.p((short) 16384, iA9);
                            int i282 = i279 << i66;
                            int iC5 = sd0.C(i282) >> 1;
                            int iF = sd0.F((int) (i282 << ((7 - iC5) << 1)));
                            int i283 = i281;
                            int i284 = 0;
                            while (true) {
                                byte b8 = iv0Var.b;
                                int i285 = (i284 * b8) + i277;
                                i83 = i268;
                                int i286 = iArr21[i285];
                                i84 = i283;
                                int i287 = iArr22[i285];
                                i85 = i267;
                                if (i124 == 1) {
                                    int i288 = b8 + i277;
                                    int i289 = iArr21[i288];
                                    if (i286 <= i289) {
                                        i286 = i289;
                                    }
                                    int i290 = iArr22[i288];
                                    if (i287 <= i290) {
                                        i287 = i290;
                                    }
                                }
                                int i291 = iArr2[i285];
                                if (i286 >= i287) {
                                    i286 = i287;
                                }
                                int i292 = i291 - i286;
                                if (i292 < 0) {
                                    i292 = 0;
                                }
                                if (i292 < 16384) {
                                    int iA10 = sd0.A((short) (0 - ((short) i292))) >> 1;
                                    if (16383 < iA10) {
                                        iA10 = 16383;
                                    }
                                    i86 = iA10 * 2;
                                } else {
                                    i86 = 0;
                                }
                                if (i66 == 3) {
                                    if (23169 < i86) {
                                        i86 = 23169;
                                    }
                                    i86 = (23170 * i86) >> 14;
                                }
                                if (iP < i86) {
                                    i86 = iP;
                                }
                                int iN = sd0.n(iF, i86 >> 1) >> iC5;
                                int i293 = iv0Var.e[i277] << i66;
                                boolean z4 = false;
                                for (int i294 = 0; i294 < i131; i294++) {
                                    if ((sArr16[(i277 * i124) + i284] & (1 << i294)) == 0) {
                                        int i295 = i293 + i294;
                                        for (int i296 = 0; i296 < i279; i296++) {
                                            i84 = (i84 * 1664525) + 1013904223;
                                            iArrW[i284][i295 + (i296 << i66)] = (i84 & 32768) != 0 ? iN : 0 - iN;
                                        }
                                        z4 = true;
                                    }
                                }
                                if (z4) {
                                    y06.d0(iArrW[i284], i293, i282, 32767);
                                }
                                int i297 = i284 + 1;
                                if (i297 >= i124) {
                                    break;
                                }
                                i284 = i297;
                                i268 = i83;
                                i283 = i84;
                                i267 = i85;
                            }
                            i277 = i278;
                            yf2Var8 = yf2Var9;
                            i268 = i83;
                            i276 = i84;
                            i267 = i85;
                        }
                    }
                    i69 = i268;
                    yf2Var3 = yf2Var8;
                    i70 = i267;
                    if (i141 != 0) {
                        for (int i298 = 0; i298 < i263; i298++) {
                            iArr2[i298] = -28672;
                        }
                    }
                    i71 = i17;
                    iArr8 = iArr24;
                    iArr9 = iArr;
                    b3 = b6;
                    int[] iArr41 = iArr2;
                    i72 = 15;
                    int i299 = i131;
                    i73 = i31;
                    mj7.m0(iv0Var, iArrW, iArr8, iArr9, iArr41, i70, i135, i124, i68, i71, i66, this.d, i141);
                    i74 = 0;
                    while (true) {
                        i75 = this.j;
                        if (i75 <= i72) {
                            i75 = i72;
                        }
                        this.j = i75;
                        i76 = this.k;
                        if (i76 <= i72) {
                            i76 = i72;
                        }
                        this.k = i76;
                        int i300 = i76;
                        int[] iArr42 = iArr8[i74];
                        int i301 = iArr9[i74];
                        mj7.n0(iArr42, i301, iArr42, i301, i300, i75, iv0Var.g, this.m, this.l, this.o, this.n, iv0Var.k, b3);
                        if (i66 != 0) {
                            int[] iArr43 = iArr8[i74];
                            int i302 = iArr9[i74];
                            byte b9 = iv0Var.g;
                            int i303 = i302 + b9;
                            int i304 = i13;
                            int i305 = i14;
                            int i306 = i15;
                            mj7.n0(iArr43, i303, iArr43, i303, this.j, i306, i275 - b9, this.l, i304, this.n, i305, iv0Var.k, b3);
                            i79 = i306;
                            i77 = i304;
                            i78 = i305;
                        } else {
                            i77 = i13;
                            i78 = i14;
                            i79 = i15;
                        }
                        i74++;
                        if (i74 >= i68) {
                            break;
                        }
                        i15 = i79;
                        i13 = i77;
                        i14 = i78;
                        i72 = 15;
                    }
                    this.k = this.j;
                    this.m = this.l;
                    this.o = this.n;
                    this.j = i79;
                    this.l = i77;
                    this.n = i78;
                    if (i66 != 0) {
                        this.k = i79;
                        this.m = i77;
                        this.o = i78;
                    }
                    if (i124 == 1) {
                        System.arraycopy(iArr41, 0, iArr41, i73, i73);
                    }
                    if (i71 == 0) {
                        int i307 = i73 * 2;
                        iArr10 = iArr21;
                        iArr11 = iArr22;
                        System.arraycopy(iArr10, 0, iArr11, 0, i307);
                        System.arraycopy(iArr41, 0, iArr10, 0, i307);
                        if (this.i >= 10) {
                            i299 = 1024;
                        }
                        for (int i308 = 0; i308 < i307; i308++) {
                            int i309 = iArr23[i308] + i299;
                            int i310 = iArr41[i308];
                            if (i309 >= i310) {
                                i309 = i310;
                            }
                            iArr23[i308] = i309;
                        }
                    } else {
                        iArr10 = iArr21;
                        iArr11 = iArr22;
                        for (int i311 = 0; i311 < i73 * 2; i311++) {
                            int i312 = iArr10[i311];
                            int i313 = iArr41[i311];
                            if (i312 >= i313) {
                                i312 = i313;
                            }
                            iArr10[i311] = i312;
                        }
                    }
                    i80 = 0;
                    do {
                        for (i81 = 0; i81 < i70; i81++) {
                            int i314 = (i80 * i73) + i81;
                            iArr41[i314] = 0;
                            iArr11[i314] = -28672;
                            iArr10[i314] = -28672;
                        }
                        for (i82 = i69; i82 < i73; i82++) {
                            int i315 = (i80 * i73) + i82;
                            iArr41[i315] = 0;
                            iArr11[i315] = -28672;
                            iArr10[i315] = -28672;
                        }
                        i80++;
                    } while (i80 < 2);
                    this.g = (int) yf2Var3.i;
                    mj7.u0(iArr8, iArr9, sArr, i3, i275, i68, this.d, iv0Var.d, iArr25, i5);
                    this.i = 0;
                    if (yf2Var3.j() > i140) {
                        return -3;
                    }
                    return i128 / this.d;
                }
                iArr3 = iArr27;
                int i1572 = i154 - i156;
                int i1582 = i155;
                i22 = i156;
                int i1592 = i1582;
                int iJ62 = iJ5;
                i23 = i126;
                int i1602 = 0;
                int i1612 = 0;
                while (i23 < i127) {
                }
                if (i22 != 0) {
                }
                while (i24 < i127) {
                }
                if (yf2Var2.j() + 4 <= i140) {
                }
                iArr4 = new int[i125];
                i25 = 0;
                while (true) {
                    b2 = iv0Var.b;
                    if (i25 >= b2) {
                    }
                    short[] sArr42 = iv0Var.e;
                    int i1632 = i25 + 1;
                    int[] iArr282 = iArr4;
                    iArr282[i25] = (((iv0Var.m.c[((((i129 * 2) + i124) - 1) * b2) + i25] + 64) * i124) * ((sArr42[i1632] - sArr42[i25]) << i129)) >> 2;
                    i25 = i1632;
                    iArr4 = iArr282;
                }
                iArr5 = iArr4;
                i26 = 64;
                int[] iArr292 = new int[i125];
                int i1642 = i140 << 3;
                int iK4 = yf2Var2.k();
                i27 = i126;
                int i1652 = 6;
                while (i27 < i127) {
                }
                int[] iArr302 = new int[i125];
                if (iK4 + 48 <= i1642) {
                }
                int iK32 = (i1642 - yf2Var2.k()) - 1;
                if (i17 == 0) {
                }
                i28 = iK32 - i175;
                iArr6 = new int[i125];
                int[] iArr312 = new int[i125];
                byte[] bArr32 = y76.u;
                if (i28 <= 0) {
                }
                int i1762 = iv0Var.b;
                i29 = i129;
                if (i28 >= 8) {
                }
                i30 = i28 - i177;
                if (i124 != 2) {
                    i31 = i125;
                    i32 = i30;
                    i33 = 0;
                    i34 = 0;
                }
                int[] iArr322 = new int[i1762];
                int[] iArr332 = new int[i1762];
                int[] iArr342 = new int[i1762];
                int[] iArr352 = new int[i1762];
                i35 = i126;
                while (i35 < i127) {
                }
                int[] iArr372 = iArr352;
                i36 = iv0Var.h - 1;
                i37 = 1;
                while (true) {
                    int i1872 = (i37 + i36) >> 1;
                    int i1882 = i36;
                    i38 = i127;
                    i39 = 0;
                    boolean z5 = false;
                    while (true) {
                        i40 = i38 - 1;
                        if (i38 <= i126) {
                        }
                        i38 = i40;
                        i37 = i192;
                    }
                    int i1952 = i37;
                    if (i39 > i32) {
                    }
                    if (i37 > i36) {
                    }
                    i26 = i26;
                    i131 = i131;
                    i11 = i11;
                    i15 = i15;
                    i16 = i16;
                    iArr3 = iArr3;
                    i33 = i33;
                    iArr = iArr;
                    i126 = i126;
                    yf2Var2 = yf2Var2;
                    i132 = i132;
                    i140 = i140;
                    i141 = i141;
                }
                int i1962 = i37 - 1;
                i41 = i126;
                i42 = i41;
                while (i42 < i127) {
                }
                int i2062 = i124 << 3;
                if (i124 > 1) {
                }
                int i2082 = i29 << 3;
                i43 = i33;
                int i2092 = i26;
                i44 = 0;
                int i2102 = 0;
                while (i44 < i45) {
                }
                int i2202 = i175;
                i46 = i127;
                boolean z32 = false;
                i47 = 0;
                while (true) {
                    i48 = i46 - 1;
                    if (i46 <= i126) {
                    }
                    iArr6[i48] = i221;
                    i47 += i221;
                    i46 = i48;
                    i32 = i222;
                }
                int i2242 = i32;
                i49 = i127;
                i50 = i34;
                while (true) {
                    i51 = i49 - 1;
                    if (i51 <= i41) {
                    }
                    int i2352 = i108 - 1;
                    i29 = i98;
                    iArr2 = iArr15;
                    i15 = i107;
                    i13 = i106;
                    i14 = i113;
                    iArr6 = iArr17;
                    iArr21 = iArr16;
                    i135 = i105;
                    i127 = i103;
                    i26 = i109;
                    i17 = i114;
                    iC = i110;
                    i41 = i225;
                    c = c2;
                    i49 = i2352;
                    iArr24 = iArr18;
                    i126 = i102;
                    i11 = i104;
                    iArr5 = iArr12;
                    i50 = i52;
                    b6 = b4;
                    i131 = i112;
                    i47 = i234;
                    yf2Var2 = yf2Var4;
                    i16 = i111;
                    iArr3 = iArr14;
                    iArr = iArr13;
                    i132 = i101;
                    i140 = i100;
                    i141 = i99;
                }
                sd0.s(i49 > i126 ? 1 : i130);
                if (i52 > 0) {
                }
                i55 = iG;
                if (iG <= i126) {
                }
                if (i43 > 0) {
                }
                int i2362 = i56 - i53;
                short[] sArr112 = iv0Var.e;
                int iH22 = sd0.H(i2362, sArr112[i49] - sArr112[i126]);
                short[] sArr122 = iv0Var.e;
                int i2372 = i2362 - ((sArr122[i49] - sArr122[i126]) * iH22);
                i57 = i126;
                while (i57 < i49) {
                }
                i58 = i126;
                while (i58 < i49) {
                }
                i59 = i126;
                int[] iArr382 = iArr7;
                i60 = i130;
                while (i59 < i49) {
                }
                i61 = i49;
                while (i59 < i127) {
                }
                i62 = i126;
                while (i62 < i127) {
                }
                i63 = i130;
                while (true) {
                    int[] iArr392 = this.q[i63];
                    i64 = i130;
                    System.arraycopy(iArr392, i132, iArr392, i64, (b6 / 2) + i6);
                    i63++;
                    i65 = i11;
                    if (i63 >= i65) {
                    }
                    i13 = i13;
                    i127 = i127;
                    i61 = i61;
                    i135 = i135;
                    iA4 = iA4;
                    i126 = i126;
                    i131 = i131;
                    i60 = i60;
                    yf2Var2 = yf2Var2;
                    i130 = 0;
                    i14 = i14;
                    iArr6 = iArr6;
                    i16 = i16;
                    i26 = i26;
                    iArr3 = iArr3;
                    iArr = iArr;
                    i132 = i132;
                    i11 = i65;
                    i55 = i55;
                    iArr2 = iArr2;
                }
                int i2632 = i124 * i31;
                short[] sArr162 = new short[i2632];
                int i2642 = i132;
                int[][] iArrW2 = tt3.w(i124, i2642);
                bz bzVar2 = new bz(this.g);
                int[] iArr402 = iArr6;
                int i2652 = i16;
                i66 = i29;
                int i2662 = i61;
                yf2 yf2Var72 = yf2Var2;
                dt1.g0(iv0Var, i126, i127, iArrW2[i64], i124 == 2 ? iArrW2[1] : null, sArr162, iArr402, i2652, iC, iA4, i55, iArr3, (i2 * 64) - i2202, i60, yf2Var72, i66, i2662, bzVar2);
                int i2672 = i126;
                int i2682 = i127;
                yf2 yf2Var82 = yf2Var72;
                this.g = bzVar2.a;
                if (i2202 > 0) {
                }
                int iJ72 = i140 - yf2Var82.j();
                i67 = 0;
                while (i67 < 2) {
                }
                i68 = i65;
                int i2752 = i2642;
                if (iB != 0) {
                }
                i69 = i2682;
                yf2Var3 = yf2Var82;
                i70 = i2672;
                if (i141 != 0) {
                }
                i71 = i17;
                iArr8 = iArr24;
                iArr9 = iArr;
                b3 = b6;
                int[] iArr412 = iArr2;
                i72 = 15;
                int i2992 = i131;
                i73 = i31;
                mj7.m0(iv0Var, iArrW2, iArr8, iArr9, iArr412, i70, i135, i124, i68, i71, i66, this.d, i141);
                i74 = 0;
                while (true) {
                    i75 = this.j;
                    if (i75 <= i72) {
                    }
                    this.j = i75;
                    i76 = this.k;
                    if (i76 <= i72) {
                    }
                    this.k = i76;
                    int i3002 = i76;
                    int[] iArr422 = iArr8[i74];
                    int i3012 = iArr9[i74];
                    mj7.n0(iArr422, i3012, iArr422, i3012, i3002, i75, iv0Var.g, this.m, this.l, this.o, this.n, iv0Var.k, b3);
                    if (i66 != 0) {
                    }
                    i74++;
                    if (i74 >= i68) {
                    }
                    i15 = i79;
                    i13 = i77;
                    i14 = i78;
                    i72 = 15;
                }
                this.k = this.j;
                this.m = this.l;
                this.o = this.n;
                this.j = i79;
                this.l = i77;
                this.n = i78;
                if (i66 != 0) {
                }
                if (i124 == 1) {
                }
                if (i71 == 0) {
                }
                i80 = 0;
                do {
                    while (i81 < i70) {
                    }
                    while (i82 < i73) {
                    }
                    i80++;
                } while (i80 < 2);
                this.g = (int) yf2Var3.i;
                mj7.u0(iArr8, iArr9, sArr, i3, i2752, i68, this.d, iv0Var.d, iArr25, i5);
                this.i = 0;
                if (yf2Var3.j() > i140) {
                }
            } else {
                i15 = i12;
            }
            iJ = iJ3;
            iA2 = 0;
            if (iA2 == 0) {
            }
            i17 = iA2;
            if (iJ + 3 > i140) {
            }
            short[] sArr32 = jv0.d[i129][iA6];
            i18 = iA6;
            int[] iArr262 = new int[2];
            iArr262[0] = 0;
            iArr262[1] = 0;
            if (i18 == 0) {
            }
            int i1422 = yf2Var2.c * 8;
            i21 = i126;
            while (true) {
                int i1432 = 7;
                if (i21 < i127) {
                }
                i21 = i120 + 1;
                i19 = i144;
            }
            c = '\n';
            int[] iArr272 = new int[i125];
            int i1542 = yf2Var2.c * 8;
            int iJ52 = yf2Var2.j();
            if (i17 == 0) {
            }
            if (i129 <= 0) {
            }
            int i15722 = i1542 - i156;
            int i15822 = i155;
            i22 = i156;
            int i15922 = i15822;
            int iJ622 = iJ52;
            i23 = i126;
            int i16022 = 0;
            int i16122 = 0;
            while (i23 < i127) {
            }
            if (i22 != 0) {
            }
            while (i24 < i127) {
            }
            if (yf2Var2.j() + 4 <= i140) {
            }
            iArr4 = new int[i125];
            i25 = 0;
            while (true) {
                b2 = iv0Var.b;
                if (i25 >= b2) {
                }
                short[] sArr422 = iv0Var.e;
                int i16322 = i25 + 1;
                int[] iArr2822 = iArr4;
                iArr2822[i25] = (((iv0Var.m.c[((((i129 * 2) + i124) - 1) * b2) + i25] + 64) * i124) * ((sArr422[i16322] - sArr422[i25]) << i129)) >> 2;
                i25 = i16322;
                iArr4 = iArr2822;
            }
            iArr5 = iArr4;
            i26 = 64;
            int[] iArr2922 = new int[i125];
            int i16422 = i140 << 3;
            int iK42 = yf2Var2.k();
            i27 = i126;
            int i16522 = 6;
            while (i27 < i127) {
            }
            int[] iArr3022 = new int[i125];
            if (iK42 + 48 <= i16422) {
            }
            int iK322 = (i16422 - yf2Var2.k()) - 1;
            if (i17 == 0) {
            }
            i28 = iK322 - i175;
            iArr6 = new int[i125];
            int[] iArr3122 = new int[i125];
            byte[] bArr322 = y76.u;
            if (i28 <= 0) {
            }
            int i17622 = iv0Var.b;
            i29 = i129;
            if (i28 >= 8) {
            }
            i30 = i28 - i177;
            if (i124 != 2) {
            }
            int[] iArr3222 = new int[i17622];
            int[] iArr3322 = new int[i17622];
            int[] iArr3422 = new int[i17622];
            int[] iArr3522 = new int[i17622];
            i35 = i126;
            while (i35 < i127) {
            }
            int[] iArr3722 = iArr3522;
            i36 = iv0Var.h - 1;
            i37 = 1;
            while (true) {
                int i18722 = (i37 + i36) >> 1;
                int i18822 = i36;
                i38 = i127;
                i39 = 0;
                boolean z52 = false;
                while (true) {
                    i40 = i38 - 1;
                    if (i38 <= i126) {
                    }
                    i38 = i40;
                    i37 = i192;
                }
                int i19522 = i37;
                if (i39 > i32) {
                }
                if (i37 > i36) {
                }
                i26 = i26;
                i131 = i131;
                i11 = i11;
                i15 = i15;
                i16 = i16;
                iArr3 = iArr3;
                i33 = i33;
                iArr = iArr;
                i126 = i126;
                yf2Var2 = yf2Var2;
                i132 = i132;
                i140 = i140;
                i141 = i141;
            }
            int i19622 = i37 - 1;
            i41 = i126;
            i42 = i41;
            while (i42 < i127) {
            }
            int i20622 = i124 << 3;
            if (i124 > 1) {
            }
            int i20822 = i29 << 3;
            i43 = i33;
            int i20922 = i26;
            i44 = 0;
            int i21022 = 0;
            while (i44 < i45) {
            }
            int i22022 = i175;
            i46 = i127;
            boolean z322 = false;
            i47 = 0;
            while (true) {
                i48 = i46 - 1;
                if (i46 <= i126) {
                }
                iArr6[i48] = i221;
                i47 += i221;
                i46 = i48;
                i32 = i222;
            }
            int i22422 = i32;
            i49 = i127;
            i50 = i34;
            while (true) {
                i51 = i49 - 1;
                if (i51 <= i41) {
                }
                int i23522 = i108 - 1;
                i29 = i98;
                iArr2 = iArr15;
                i15 = i107;
                i13 = i106;
                i14 = i113;
                iArr6 = iArr17;
                iArr21 = iArr16;
                i135 = i105;
                i127 = i103;
                i26 = i109;
                i17 = i114;
                iC = i110;
                i41 = i225;
                c = c2;
                i49 = i23522;
                iArr24 = iArr18;
                i126 = i102;
                i11 = i104;
                iArr5 = iArr12;
                i50 = i52;
                b6 = b4;
                i131 = i112;
                i47 = i234;
                yf2Var2 = yf2Var4;
                i16 = i111;
                iArr3 = iArr14;
                iArr = iArr13;
                i132 = i101;
                i140 = i100;
                i141 = i99;
            }
            sd0.s(i49 > i126 ? 1 : i130);
            if (i52 > 0) {
            }
            i55 = iG;
            if (iG <= i126) {
            }
            if (i43 > 0) {
            }
            int i23622 = i56 - i53;
            short[] sArr1122 = iv0Var.e;
            int iH222 = sd0.H(i23622, sArr1122[i49] - sArr1122[i126]);
            short[] sArr1222 = iv0Var.e;
            int i23722 = i23622 - ((sArr1222[i49] - sArr1222[i126]) * iH222);
            i57 = i126;
            while (i57 < i49) {
            }
            i58 = i126;
            while (i58 < i49) {
            }
            i59 = i126;
            int[] iArr3822 = iArr7;
            i60 = i130;
            while (i59 < i49) {
            }
            i61 = i49;
            while (i59 < i127) {
            }
            i62 = i126;
            while (i62 < i127) {
            }
            i63 = i130;
            while (true) {
                int[] iArr3922 = this.q[i63];
                i64 = i130;
                System.arraycopy(iArr3922, i132, iArr3922, i64, (b6 / 2) + i6);
                i63++;
                i65 = i11;
                if (i63 >= i65) {
                }
                i13 = i13;
                i127 = i127;
                i61 = i61;
                i135 = i135;
                iA4 = iA4;
                i126 = i126;
                i131 = i131;
                i60 = i60;
                yf2Var2 = yf2Var2;
                i130 = 0;
                i14 = i14;
                iArr6 = iArr6;
                i16 = i16;
                i26 = i26;
                iArr3 = iArr3;
                iArr = iArr;
                i132 = i132;
                i11 = i65;
                i55 = i55;
                iArr2 = iArr2;
            }
            int i26322 = i124 * i31;
            short[] sArr1622 = new short[i26322];
            int i26422 = i132;
            int[][] iArrW22 = tt3.w(i124, i26422);
            bz bzVar22 = new bz(this.g);
            int[] iArr4022 = iArr6;
            int i26522 = i16;
            i66 = i29;
            int i26622 = i61;
            yf2 yf2Var722 = yf2Var2;
            dt1.g0(iv0Var, i126, i127, iArrW22[i64], i124 == 2 ? iArrW22[1] : null, sArr1622, iArr4022, i26522, iC, iA4, i55, iArr3, (i2 * 64) - i22022, i60, yf2Var722, i66, i26622, bzVar22);
            int i26722 = i126;
            int i26822 = i127;
            yf2 yf2Var822 = yf2Var722;
            this.g = bzVar22.a;
            if (i22022 > 0) {
            }
            int iJ722 = i140 - yf2Var822.j();
            i67 = 0;
            while (i67 < 2) {
            }
            i68 = i65;
            int i27522 = i26422;
            if (iB != 0) {
            }
            i69 = i26822;
            yf2Var3 = yf2Var822;
            i70 = i26722;
            if (i141 != 0) {
            }
            i71 = i17;
            iArr8 = iArr24;
            iArr9 = iArr;
            b3 = b6;
            int[] iArr4122 = iArr2;
            i72 = 15;
            int i29922 = i131;
            i73 = i31;
            mj7.m0(iv0Var, iArrW22, iArr8, iArr9, iArr4122, i70, i135, i124, i68, i71, i66, this.d, i141);
            i74 = 0;
            while (true) {
                i75 = this.j;
                if (i75 <= i72) {
                }
                this.j = i75;
                i76 = this.k;
                if (i76 <= i72) {
                }
                this.k = i76;
                int i30022 = i76;
                int[] iArr4222 = iArr8[i74];
                int i30122 = iArr9[i74];
                mj7.n0(iArr4222, i30122, iArr4222, i30122, i30022, i75, iv0Var.g, this.m, this.l, this.o, this.n, iv0Var.k, b3);
                if (i66 != 0) {
                }
                i74++;
                if (i74 >= i68) {
                }
                i15 = i79;
                i13 = i77;
                i14 = i78;
                i72 = 15;
            }
            this.k = this.j;
            this.m = this.l;
            this.o = this.n;
            this.j = i79;
            this.l = i77;
            this.n = i78;
            if (i66 != 0) {
            }
            if (i124 == 1) {
            }
            if (i71 == 0) {
            }
            i80 = 0;
            do {
                while (i81 < i70) {
                }
                while (i82 < i73) {
                }
                i80++;
            } while (i80 < 2);
            this.g = (int) yf2Var3.i;
            mj7.u0(iArr8, iArr9, sArr, i3, i27522, i68, this.d, iv0Var.d, iArr25, i5);
            this.i = 0;
            if (yf2Var3.j() > i140) {
            }
        }
        return -1;
    }
}
