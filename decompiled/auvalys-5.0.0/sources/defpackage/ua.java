package defpackage;

import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ua implements jd2 {
    public static final byte[] x = {73, 68, 51};
    public final boolean a;
    public final String d;
    public final int e;
    public final String f;
    public String g;
    public vc9 h;
    public vc9 i;
    public boolean m;
    public boolean n;
    public int q;
    public boolean r;
    public int t;
    public vc9 v;
    public long w;
    public final bv0 b = new bv0(7, new byte[7]);
    public final i86 c = new i86(Arrays.copyOf(x, 10));
    public int o = -1;
    public int p = -1;
    public long s = -9223372036854775807L;
    public long u = -9223372036854775807L;
    public byte j = 0;
    public int k = 0;
    public short l = 256;

    public ua(int i, String str, String str2, boolean z) {
        this.a = z;
        this.d = str;
        this.e = i;
        this.f = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0205  */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33 */
    @Override // defpackage.jd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(i86 i86Var) {
        int i;
        byte b;
        byte b2;
        char c;
        ?? r4;
        byte b3;
        char c2;
        int i2;
        char c3;
        int i3;
        int i4;
        int i5;
        this.h.getClass();
        String str = ao9.a;
        while (i86Var.a() > 0) {
            byte b4 = this.j;
            char c4 = 65535;
            i86 i86Var2 = this.c;
            byte b5 = 3;
            bv0 bv0Var = this.b;
            int i6 = 0;
            int i7 = 4;
            int i8 = 1;
            if (b4 == 0) {
                byte[] bArr = i86Var.a;
                int i9 = i86Var.b;
                int i10 = i86Var.c;
                while (true) {
                    if (i9 >= i10) {
                        i86Var.N(i9);
                        break;
                    }
                    i = i9 + 1;
                    b = b5;
                    b2 = bArr[i9];
                    int i11 = b2 & 255;
                    if (this.l != 512 || (((65280 | ((((byte) i11) & 255) == true ? 1 : 0)) == true ? 1 : 0) & 65526) != 65520) {
                        c = c4;
                        r4 = i8;
                    } else {
                        if (this.n) {
                            break;
                        }
                        int i12 = i9 - 1;
                        i86Var.N(i9);
                        byte[] bArr2 = bv0Var.b;
                        if (i86Var.a() < i8) {
                            c = 65535;
                            r4 = true;
                        } else {
                            i86Var.k(bArr2, i6, i8);
                            bv0Var.m(i7);
                            int iG = bv0Var.g(i8);
                            int i13 = this.o;
                            if (i13 == -1 || iG == i13) {
                                if (this.p != -1) {
                                    byte[] bArr3 = bv0Var.b;
                                    if (i86Var.a() < i8) {
                                        break;
                                    }
                                    i86Var.k(bArr3, i6, i8);
                                    bv0Var.m(2);
                                    i3 = 4;
                                    if (bv0Var.g(4) == this.p) {
                                        i86Var.N(i);
                                    }
                                    c = 65535;
                                } else {
                                    i3 = 4;
                                }
                                byte[] bArr4 = bv0Var.b;
                                if (i86Var.a() >= i3) {
                                    i86Var.k(bArr4, i6, i3);
                                    bv0Var.m(14);
                                    int iG2 = bv0Var.g(13);
                                    if (iG2 >= 7) {
                                        byte[] bArr5 = i86Var.a;
                                        int i14 = i86Var.c;
                                        int i15 = i12 + iG2;
                                        if (i15 < i14) {
                                            byte b6 = bArr5[i15];
                                            c = 65535;
                                            if (b6 != -1) {
                                                if (b6 == 73 && ((i4 = i15 + 1) == i14 || (bArr5[i4] == 68 && ((i5 = i15 + 2) == i14 || bArr5[i5] == 51)))) {
                                                    break;
                                                }
                                            } else {
                                                int i16 = i15 + 1;
                                                if (i16 != i14) {
                                                    byte b7 = bArr5[i16];
                                                    if ((((65280 | ((b7 & 255) == true ? 1 : 0)) == true ? 1 : 0) & 65526) == 65520 && ((b7 & 8) >> 3) == iG) {
                                                        break;
                                                    }
                                                } else {
                                                    break;
                                                }
                                            }
                                        } else {
                                            break;
                                        }
                                    }
                                } else {
                                    break;
                                }
                            } else {
                                c = 65535;
                            }
                            r4 = true;
                        }
                    }
                    short s = this.l;
                    int i17 = i11 | s;
                    if (i17 == 329) {
                        b3 = 3;
                        c2 = 256;
                        i2 = 0;
                        c3 = 2;
                        this.l = (short) 768;
                    } else if (i17 == 511) {
                        b3 = 3;
                        c2 = 256;
                        i2 = 0;
                        c3 = 2;
                        this.l = (short) 512;
                    } else if (i17 == 836) {
                        b3 = 3;
                        c2 = 256;
                        i2 = 0;
                        c3 = 2;
                        this.l = (short) 1024;
                    } else {
                        if (i17 == 1075) {
                            this.j = (byte) 2;
                            this.k = 3;
                            this.t = 0;
                            i86Var2.N(0);
                            i86Var.N(i);
                            break;
                        }
                        c2 = 256;
                        if (s != 256) {
                            this.l = (short) 256;
                            b3 = 3;
                            i2 = 0;
                            c3 = 2;
                            i8 = r4;
                            c4 = c;
                            i7 = 4;
                            i6 = i2;
                            b5 = b3;
                        } else {
                            b3 = 3;
                            i2 = 0;
                            c3 = 2;
                        }
                    }
                    i9 = i;
                    i8 = r4;
                    c4 = c;
                    i7 = 4;
                    i6 = i2;
                    b5 = b3;
                }
                this.q = (b2 & 8) >> 3;
                this.m = (b2 & 1) == 0;
                if (this.n) {
                    this.j = b;
                    this.k = 0;
                } else {
                    this.j = (byte) 1;
                    this.k = 0;
                }
                i86Var.N(i);
            } else if (b4 != 1) {
                if (b4 == 2) {
                    byte[] bArr6 = i86Var2.a;
                    int iMin = Math.min(i86Var.a(), 10 - this.k);
                    i86Var.k(bArr6, this.k, iMin);
                    int i18 = this.k + iMin;
                    this.k = i18;
                    if (i18 == 10) {
                        this.i.e(10, i86Var2);
                        i86Var2.N(6);
                        vc9 vc9Var = this.i;
                        int iZ = i86Var2.z() + 10;
                        this.j = (byte) 4;
                        this.k = 10;
                        this.v = vc9Var;
                        this.w = 0L;
                        this.t = iZ;
                    }
                } else if (b4 == 3) {
                    int i19 = this.m ? 7 : 5;
                    byte[] bArr7 = bv0Var.b;
                    int iMin2 = Math.min(i86Var.a(), i19 - this.k);
                    i86Var.k(bArr7, this.k, iMin2);
                    int i20 = this.k + iMin2;
                    this.k = i20;
                    if (i20 == i19) {
                        bv0Var.m(0);
                        if (this.r) {
                            bv0Var.o(10);
                        } else {
                            int iG3 = bv0Var.g(2) + 1;
                            if (iG3 != 2) {
                                r55.p0("AdtsReader", "Detected audio object type: " + iG3 + ", but assuming AAC LC.");
                                iG3 = 2;
                            }
                            bv0Var.o(5);
                            int iG4 = bv0Var.g(3);
                            int i21 = this.p;
                            byte[] bArr8 = {(byte) (((iG3 << 3) & 248) | ((i21 >> 1) & 7)), (byte) (((iG4 << 3) & 120) | ((i21 << 7) & 128))};
                            f fVarS = rw.S(new bv0(2, bArr8), false);
                            ix2 ix2Var = new ix2();
                            ix2Var.a = this.g;
                            ix2Var.m = tj5.k(this.f);
                            ix2Var.n = tj5.k("audio/mp4a-latm");
                            ix2Var.j = fVarS.a;
                            ix2Var.F = fVarS.c;
                            ix2Var.G = fVarS.b;
                            ix2Var.q = Collections.singletonList(bArr8);
                            ix2Var.d = this.d;
                            ix2Var.f = this.e;
                            jx2 jx2Var = new jx2(ix2Var);
                            this.s = 1024000000 / jx2Var.H;
                            this.h.g(jx2Var);
                            this.r = true;
                        }
                        bv0Var.o(4);
                        int iG5 = bv0Var.g(13);
                        int i22 = iG5 - 7;
                        if (this.m) {
                            i22 = iG5 - 9;
                        }
                        vc9 vc9Var2 = this.h;
                        long j = this.s;
                        this.j = (byte) 4;
                        this.k = 0;
                        this.v = vc9Var2;
                        this.w = j;
                        this.t = i22;
                    }
                } else {
                    if (b4 != 4) {
                        w57.m();
                        return;
                    }
                    int iMin3 = Math.min(i86Var.a(), this.t - this.k);
                    this.v.e(iMin3, i86Var);
                    int i23 = this.k + iMin3;
                    this.k = i23;
                    if (i23 == this.t) {
                        w02.L(this.u != -9223372036854775807L);
                        this.v.a(this.u, 1, this.t, 0, null);
                        this.u += this.w;
                        this.j = (byte) 0;
                        this.k = 0;
                        this.l = (short) 256;
                    }
                }
            } else if (i86Var.a() != 0) {
                bv0Var.b[0] = i86Var.a[i86Var.b];
                bv0Var.m(2);
                int iG6 = bv0Var.g(4);
                int i24 = this.p;
                if (i24 == -1 || iG6 == i24) {
                    if (!this.n) {
                        this.n = true;
                        this.o = this.q;
                        this.p = iG6;
                    }
                    this.j = (byte) 3;
                    this.k = 0;
                } else {
                    this.n = false;
                    this.j = (byte) 0;
                    this.k = 0;
                    this.l = (short) 256;
                }
            }
        }
    }

    @Override // defpackage.jd2
    public final void d() {
        this.u = -9223372036854775807L;
        this.n = false;
        this.j = (byte) 0;
        this.k = 0;
        this.l = (short) 256;
    }

    @Override // defpackage.jd2
    public final void f(int i, long j) {
        this.u = j;
    }

    @Override // defpackage.jd2
    public final void g(fn2 fn2Var, pg9 pg9Var) {
        pg9Var.a();
        pg9Var.b();
        this.g = pg9Var.e;
        pg9Var.b();
        vc9 vc9VarE = fn2Var.E(pg9Var.d, 1);
        this.h = vc9VarE;
        this.v = vc9VarE;
        if (!this.a) {
            this.i = new g32();
            return;
        }
        pg9Var.a();
        pg9Var.b();
        vc9 vc9VarE2 = fn2Var.E(pg9Var.d, 5);
        this.i = vc9VarE2;
        ix2 ix2Var = new ix2();
        pg9Var.b();
        ix2Var.a = pg9Var.e;
        ix2Var.m = tj5.k(this.f);
        ix2Var.n = tj5.k("application/id3");
        fo0.v(ix2Var, vc9VarE2);
    }

    @Override // defpackage.jd2
    public final void e(boolean z) {
    }
}
