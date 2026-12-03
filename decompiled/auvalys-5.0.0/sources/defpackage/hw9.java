package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hw9 extends yn8 {
    public cd9 n;
    public int o;
    public boolean p;
    public iw9 q;
    public ru9 r;

    @Override // defpackage.yn8
    public final void a(long j) {
        this.g = j;
        this.p = j != 0;
        iw9 iw9Var = this.q;
        this.o = iw9Var != null ? iw9Var.e : 0;
    }

    @Override // defpackage.yn8
    public final long b(i86 i86Var) {
        byte b = i86Var.a[0];
        if ((b & 1) == 1) {
            return -1L;
        }
        cd9 cd9Var = this.n;
        cd9Var.getClass();
        boolean z = ((no3[]) cd9Var.j0)[(b >> 1) & (255 >>> (8 - cd9Var.Y))].Y;
        iw9 iw9Var = (iw9) cd9Var.Z;
        int i = !z ? iw9Var.e : iw9Var.f;
        long j = this.p ? (this.o + i) / 4 : 0;
        byte[] bArr = i86Var.a;
        int length = bArr.length;
        int i2 = i86Var.c + 4;
        if (length < i2) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i2);
            i86Var.L(bArrCopyOf.length, bArrCopyOf);
        } else {
            i86Var.M(i2);
        }
        byte[] bArr2 = i86Var.a;
        int i3 = i86Var.c;
        bArr2[i3 - 4] = (byte) (j & 255);
        bArr2[i3 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i3 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i3 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i;
        return j;
    }

    @Override // defpackage.yn8
    public final boolean c(i86 i86Var, long j, ya4 ya4Var) throws m86 {
        cd9 cd9Var;
        if (this.n != null) {
            ((jx2) ya4Var.X).getClass();
            return false;
        }
        iw9 iw9Var = this.q;
        int i = 4;
        if (iw9Var == null) {
            ut8.r(1, i86Var, false);
            i86Var.s();
            int iA = i86Var.A();
            int iS = i86Var.s();
            int iO = i86Var.o();
            int i2 = iO <= 0 ? -1 : iO;
            int iO2 = i86Var.o();
            int i3 = iO2 <= 0 ? -1 : iO2;
            i86Var.o();
            int iA2 = i86Var.A();
            int iPow = (int) Math.pow(2.0d, iA2 & 15);
            int iPow2 = (int) Math.pow(2.0d, (iA2 & 240) >> 4);
            i86Var.A();
            this.q = new iw9(iA, iS, i2, i3, iPow, iPow2, Arrays.copyOf(i86Var.a, i86Var.c));
        } else {
            ru9 ru9Var = this.r;
            if (ru9Var == null) {
                this.r = ut8.o(i86Var, true, true);
            } else {
                int i4 = i86Var.c;
                byte[] bArr = new byte[i4];
                System.arraycopy(i86Var.a, 0, bArr, 0, i4);
                short s = iw9Var.a;
                int i5 = 5;
                ut8.r(5, i86Var, false);
                int iA3 = i86Var.A() + 1;
                bv0 bv0Var = new bv0(i86Var.a);
                int i6 = 8;
                bv0Var.o(i86Var.b * 8);
                int i7 = 0;
                while (true) {
                    int i8 = i6;
                    int i9 = 16;
                    if (i7 >= iA3) {
                        int i10 = 6;
                        int iG = bv0Var.g(6) + 1;
                        for (int i11 = 0; i11 < iG; i11++) {
                            if (bv0Var.g(16) != 0) {
                                throw m86.a(null, "placeholder of time domain transforms not zeroed out");
                            }
                        }
                        int i12 = 1;
                        int iG2 = bv0Var.g(6) + 1;
                        int i13 = 0;
                        while (true) {
                            int i14 = 3;
                            if (i13 < iG2) {
                                int iG3 = bv0Var.g(i9);
                                if (iG3 == 0) {
                                    int i15 = i8;
                                    bv0Var.o(i15);
                                    bv0Var.o(16);
                                    bv0Var.o(16);
                                    bv0Var.o(6);
                                    bv0Var.o(i15);
                                    int iG4 = bv0Var.g(4) + 1;
                                    int i16 = 0;
                                    while (i16 < iG4) {
                                        bv0Var.o(i15);
                                        i16++;
                                        i15 = 8;
                                    }
                                } else {
                                    if (iG3 != i12) {
                                        throw m86.a(null, "floor type greater than 1 not decodable: " + iG3);
                                    }
                                    int iG5 = bv0Var.g(5);
                                    int[] iArr = new int[iG5];
                                    int i17 = -1;
                                    for (int i18 = 0; i18 < iG5; i18++) {
                                        int iG6 = bv0Var.g(4);
                                        iArr[i18] = iG6;
                                        if (iG6 > i17) {
                                            i17 = iG6;
                                        }
                                    }
                                    int i19 = i17 + 1;
                                    int[] iArr2 = new int[i19];
                                    int i20 = 0;
                                    while (i20 < i19) {
                                        iArr2[i20] = bv0Var.g(i14) + 1;
                                        int iG7 = bv0Var.g(2);
                                        int i21 = i8;
                                        if (iG7 > 0) {
                                            bv0Var.o(i21);
                                        }
                                        int i22 = i19;
                                        int i23 = 0;
                                        for (int i24 = 1; i23 < (i24 << iG7); i24 = 1) {
                                            bv0Var.o(i21);
                                            i23++;
                                            i21 = 8;
                                        }
                                        i20++;
                                        i19 = i22;
                                        i8 = 8;
                                        i14 = 3;
                                    }
                                    bv0Var.o(2);
                                    int iG8 = bv0Var.g(4);
                                    int i25 = 0;
                                    int i26 = 0;
                                    for (int i27 = 0; i27 < iG5; i27++) {
                                        i25 += iArr2[iArr[i27]];
                                        while (i26 < i25) {
                                            bv0Var.o(iG8);
                                            i26++;
                                        }
                                    }
                                }
                                i13++;
                                i8 = 8;
                                i10 = 6;
                                i12 = 1;
                                i9 = 16;
                            } else {
                                int iG9 = bv0Var.g(i10) + 1;
                                int i28 = 0;
                                while (i28 < iG9) {
                                    if (bv0Var.g(16) > 2) {
                                        throw m86.a(null, "residueType greater than 2 is not decodable");
                                    }
                                    bv0Var.o(24);
                                    bv0Var.o(24);
                                    bv0Var.o(24);
                                    int iG10 = bv0Var.g(i10) + 1;
                                    int i29 = 8;
                                    bv0Var.o(8);
                                    int[] iArr3 = new int[iG10];
                                    for (int i30 = 0; i30 < iG10; i30++) {
                                        iArr3[i30] = ((bv0Var.f() ? bv0Var.g(5) : 0) * 8) + bv0Var.g(3);
                                    }
                                    int i31 = 0;
                                    while (i31 < iG10) {
                                        int i32 = 0;
                                        while (i32 < i29) {
                                            if ((iArr3[i31] & (1 << i32)) != 0) {
                                                bv0Var.o(i29);
                                            }
                                            i32++;
                                            i29 = 8;
                                        }
                                        i31++;
                                        i29 = 8;
                                    }
                                    i28++;
                                    i10 = 6;
                                }
                                int iG11 = bv0Var.g(i10) + 1;
                                for (int i33 = 0; i33 < iG11; i33++) {
                                    int iG12 = bv0Var.g(16);
                                    if (iG12 != 0) {
                                        r55.M("VorbisUtil", "mapping type other than 0 not supported: " + iG12);
                                    } else {
                                        int iG13 = bv0Var.f() ? bv0Var.g(4) + 1 : 1;
                                        if (bv0Var.f()) {
                                            int iG14 = bv0Var.g(8) + 1;
                                            for (int i34 = 0; i34 < iG14; i34++) {
                                                int i35 = s - 1;
                                                int i36 = 0;
                                                for (int i37 = i35; i37 > 0; i37 >>>= 1) {
                                                    i36++;
                                                }
                                                bv0Var.o(i36);
                                                int i38 = 0;
                                                while (i35 > 0) {
                                                    i38++;
                                                    i35 >>>= 1;
                                                }
                                                bv0Var.o(i38);
                                            }
                                        }
                                        if (bv0Var.g(2) != 0) {
                                            throw m86.a(null, "to reserved bits must be zero after mapping coupling steps");
                                        }
                                        if (iG13 > 1) {
                                            for (int i39 = 0; i39 < s; i39++) {
                                                bv0Var.o(4);
                                            }
                                        }
                                        for (int i40 = 0; i40 < iG13; i40++) {
                                            bv0Var.o(8);
                                            bv0Var.o(8);
                                            bv0Var.o(8);
                                        }
                                    }
                                }
                                int iG15 = bv0Var.g(6);
                                int i41 = iG15 + 1;
                                no3[] no3VarArr = new no3[i41];
                                for (int i42 = 0; i42 < i41; i42++) {
                                    boolean zF = bv0Var.f();
                                    bv0Var.g(16);
                                    bv0Var.g(16);
                                    bv0Var.g(8);
                                    no3VarArr[i42] = new no3((byte) 4, zF);
                                }
                                if (!bv0Var.f()) {
                                    throw m86.a(null, "framing bit after modes not set as expected");
                                }
                                int i43 = 0;
                                while (iG15 > 0) {
                                    i43++;
                                    iG15 >>>= 1;
                                }
                                cd9Var = new cd9(iw9Var, ru9Var, bArr, no3VarArr, i43);
                            }
                        }
                    } else {
                        if (bv0Var.g(24) != 5653314) {
                            throw m86.a(null, "expected code book to start with [0x56, 0x43, 0x42] at " + ((bv0Var.d * 8) + bv0Var.e));
                        }
                        int iG16 = bv0Var.g(16);
                        int iG17 = bv0Var.g(24);
                        if (bv0Var.f()) {
                            bv0Var.o(i5);
                            int iG18 = 0;
                            while (iG18 < iG17) {
                                int i44 = 0;
                                for (int i45 = iG17 - iG18; i45 > 0; i45 >>>= 1) {
                                    i44++;
                                }
                                iG18 += bv0Var.g(i44);
                            }
                        } else {
                            boolean zF2 = bv0Var.f();
                            for (int i46 = 0; i46 < iG17; i46++) {
                                if (!zF2) {
                                    bv0Var.o(i5);
                                } else if (bv0Var.f()) {
                                    bv0Var.o(i5);
                                }
                            }
                        }
                        int iG19 = bv0Var.g(i);
                        if (iG19 > 2) {
                            throw m86.a(null, "lookup type greater than 2 not decodable: " + iG19);
                        }
                        if (iG19 == 1 || iG19 == 2) {
                            bv0Var.o(32);
                            bv0Var.o(32);
                            int iG20 = bv0Var.g(i) + 1;
                            bv0Var.o(1);
                            bv0Var.o((int) ((iG19 == 1 ? iG16 != 0 ? (long) Math.floor(Math.pow(iG17, 1.0d / iG16)) : 0L : iG17 * iG16) * iG20));
                        }
                        i7++;
                        i6 = i8;
                        i = 4;
                        i5 = 5;
                    }
                }
            }
        }
        cd9Var = null;
        this.n = cd9Var;
        if (cd9Var == null) {
            return true;
        }
        iw9 iw9Var2 = (iw9) cd9Var.Z;
        ArrayList arrayList = new ArrayList();
        arrayList.add(iw9Var2.g);
        arrayList.add((byte[]) cd9Var.i0);
        li5 li5VarM = ut8.m(fm3.l((String[]) ((ru9) cd9Var.h0).a));
        ix2 ix2Var = new ix2();
        ix2Var.m = tj5.k("audio/ogg");
        ix2Var.n = tj5.k("audio/vorbis");
        ix2Var.h = iw9Var2.d;
        ix2Var.i = iw9Var2.c;
        ix2Var.F = iw9Var2.a;
        ix2Var.G = iw9Var2.b;
        ix2Var.q = arrayList;
        ix2Var.k = li5VarM;
        ya4Var.X = new jx2(ix2Var);
        return true;
    }

    @Override // defpackage.yn8
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = null;
            this.q = null;
            this.r = null;
        }
        this.o = 0;
        this.p = false;
    }
}
