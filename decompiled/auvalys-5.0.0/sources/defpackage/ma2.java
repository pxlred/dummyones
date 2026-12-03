package defpackage;

import java.math.RoundingMode;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ma2 implements jd2 {
    public final i86 a;
    public final String c;
    public final int d;
    public String e;
    public vc9 f;
    public int h;
    public int i;
    public long j;
    public jx2 k;
    public int l;
    public int m;
    public byte g = 0;
    public long p = -9223372036854775807L;
    public final AtomicInteger b = new AtomicInteger();
    public int n = -1;
    public int o = -1;

    public ma2(String str, int i, int i2) {
        this.a = new i86(new byte[i2]);
        this.c = str;
        this.d = i;
    }

    public final boolean a(i86 i86Var, byte[] bArr, int i) {
        int iMin = Math.min(i86Var.a(), i - this.h);
        i86Var.k(bArr, this.h, iMin);
        int i2 = this.h + iMin;
        this.h = i2;
        return i2 == i;
    }

    @Override // defpackage.jd2
    public final void b(i86 i86Var) throws m86 {
        int i;
        byte b;
        int i2;
        byte b2;
        int i3;
        int i4;
        int iG;
        int iG2;
        int iG3;
        int i5;
        long jS;
        int i6;
        long jS2;
        int i7;
        int i8;
        int i9;
        int i10;
        this.f.getClass();
        while (i86Var.a() > 0) {
            byte b3 = this.g;
            i86 i86Var2 = this.a;
            switch (b3) {
                case 0:
                    while (true) {
                        if (i86Var.a() > 0) {
                            int i11 = this.i << 8;
                            this.i = i11;
                            int iA = i11 | i86Var.A();
                            this.i = iA;
                            int iC = y76.C(iA);
                            this.m = iC;
                            if (iC != 0) {
                                byte[] bArr = i86Var2.a;
                                int i12 = this.i;
                                bArr[0] = (byte) ((i12 >> 24) & 255);
                                bArr[1] = (byte) ((i12 >> 16) & 255);
                                bArr[2] = (byte) ((i12 >> 8) & 255);
                                bArr[3] = (byte) (i12 & 255);
                                this.h = 4;
                                this.i = 0;
                                if (iC != 3 && iC != 4) {
                                    if (iC == 1) {
                                        this.g = (byte) 1;
                                        break;
                                    } else {
                                        this.g = (byte) 2;
                                        break;
                                    }
                                } else {
                                    this.g = (byte) 4;
                                    break;
                                }
                            }
                        }
                    }
                    break;
                case 1:
                    if (!a(i86Var, i86Var2.a, 18)) {
                        break;
                    } else {
                        byte[] bArr2 = i86Var2.a;
                        if (this.k == null) {
                            String str = this.e;
                            bv0 bv0VarE = y76.E(bArr2);
                            bv0VarE.o(60);
                            int i13 = y76.h[bv0VarE.g(6)];
                            int i14 = y76.i[bv0VarE.g(4)];
                            int iG4 = bv0VarE.g(5);
                            int i15 = iG4 >= 29 ? -1 : (y76.j[iG4] * 1000) / 2;
                            bv0VarE.o(10);
                            int i16 = i13 + (bv0VarE.g(2) > 0 ? 1 : 0);
                            ix2 ix2Var = new ix2();
                            ix2Var.a = str;
                            ix2Var.m = tj5.k("video/mp2t");
                            ix2Var.n = tj5.k("audio/vnd.dts");
                            ix2Var.h = i15;
                            ix2Var.F = i16;
                            ix2Var.G = i14;
                            ix2Var.r = null;
                            ix2Var.d = this.c;
                            ix2Var.f = this.d;
                            jx2 jx2Var = new jx2(ix2Var);
                            this.k = jx2Var;
                            this.f.g(jx2Var);
                        }
                        this.l = y76.B(bArr2);
                        byte b4 = bArr2[0];
                        if (b4 != -2) {
                            if (b4 == -1) {
                                i = (bArr2[4] & 7) << 4;
                                b2 = bArr2[7];
                            } else if (b4 != 31) {
                                i = (bArr2[4] & 1) << 6;
                                b = bArr2[5];
                            } else {
                                i = (bArr2[5] & 7) << 4;
                                b2 = bArr2[6];
                            }
                            i2 = b2 & 60;
                            this.j = i52.n(ao9.Q(this.k.H, (((i2 >> 2) | i) + 1) * 32));
                            i86Var2.N(0);
                            this.f.e(18, i86Var2);
                            this.g = (byte) 6;
                            break;
                        } else {
                            i = (bArr2[5] & 1) << 6;
                            b = bArr2[4];
                        }
                        i2 = b & 252;
                        this.j = i52.n(ao9.Q(this.k.H, (((i2 >> 2) | i) + 1) * 32));
                        i86Var2.N(0);
                        this.f.e(18, i86Var2);
                        this.g = (byte) 6;
                    }
                case 2:
                    if (a(i86Var, i86Var2.a, 7)) {
                        bv0 bv0VarE2 = y76.E(i86Var2.a);
                        bv0VarE2.o(42);
                        this.n = bv0VarE2.g(bv0VarE2.f() ? 12 : 8) + 1;
                        this.g = (byte) 3;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    int i17 = 8;
                    if (a(i86Var, i86Var2.a, this.n)) {
                        bv0 bv0VarE3 = y76.E(i86Var2.a);
                        bv0VarE3.o(40);
                        int iG5 = bv0VarE3.g(2);
                        if (bv0VarE3.f()) {
                            i3 = 20;
                            i4 = 12;
                        } else {
                            i3 = 16;
                            i4 = 8;
                        }
                        bv0VarE3.o(i4);
                        int iG6 = bv0VarE3.g(i3) + 1;
                        boolean zF = bv0VarE3.f();
                        if (zF) {
                            iG = bv0VarE3.g(2);
                            iG2 = (bv0VarE3.g(3) + 1) * 512;
                            if (bv0VarE3.f()) {
                                bv0VarE3.o(36);
                            }
                            int iG7 = bv0VarE3.g(3) + 1;
                            int iG8 = bv0VarE3.g(3) + 1;
                            if (iG7 != 1 || iG8 != 1) {
                                throw m86.b("Multiple audio presentations or assets not supported");
                            }
                            int i18 = iG5 + 1;
                            int iG9 = bv0VarE3.g(i18);
                            int i19 = 0;
                            while (i19 < i18) {
                                if (((iG9 >> i19) & 1) == 1) {
                                    bv0VarE3.o(i17);
                                }
                                i19++;
                                i17 = 8;
                            }
                            if (bv0VarE3.f()) {
                                bv0VarE3.o(2);
                                int iG10 = (bv0VarE3.g(2) + 1) << 2;
                                int iG11 = bv0VarE3.g(2) + 1;
                                for (int i20 = 0; i20 < iG11; i20++) {
                                    bv0VarE3.o(iG10);
                                }
                            }
                        } else {
                            iG = -1;
                            iG2 = 0;
                        }
                        bv0VarE3.o(i3);
                        bv0VarE3.o(12);
                        if (zF) {
                            if (bv0VarE3.f()) {
                                bv0VarE3.o(4);
                            }
                            if (bv0VarE3.f()) {
                                bv0VarE3.o(24);
                            }
                            if (bv0VarE3.f()) {
                                bv0VarE3.p(bv0VarE3.g(10) + 1);
                            }
                            bv0VarE3.o(5);
                            i5 = y76.k[bv0VarE3.g(4)];
                            iG3 = bv0VarE3.g(8) + 1;
                        } else {
                            iG3 = -1;
                            i5 = -2147483647;
                        }
                        if (zF) {
                            if (iG == 0) {
                                i6 = 32000;
                            } else if (iG == 1) {
                                i6 = 44100;
                            } else {
                                if (iG != 2) {
                                    throw m86.a(null, "Unsupported reference clock code in DTS HD header: " + iG);
                                }
                                i6 = 48000;
                            }
                            String str2 = ao9.a;
                            jS = ao9.S(iG2, 1000000L, i6, RoundingMode.DOWN);
                        } else {
                            jS = -9223372036854775807L;
                        }
                        c(new f("audio/vnd.dts.hd;profile=lbr", iG3, i5, iG6, jS));
                        this.l = iG6;
                        this.j = jS == -9223372036854775807L ? 0L : jS;
                        i86Var2.N(0);
                        this.f.e(this.n, i86Var2);
                        this.g = (byte) 6;
                        break;
                    } else {
                        continue;
                    }
                    break;
                case 4:
                    if (a(i86Var, i86Var2.a, 6)) {
                        bv0 bv0VarE4 = y76.E(i86Var2.a);
                        bv0VarE4.o(32);
                        int iQ = y76.Q(bv0VarE4, y76.p) + 1;
                        this.o = iQ;
                        int i21 = this.h;
                        if (i21 > iQ) {
                            int i22 = i21 - iQ;
                            this.h = i21 - i22;
                            i86Var.N(i86Var.b - i22);
                        }
                        this.g = (byte) 5;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (a(i86Var, i86Var2.a, this.o)) {
                        byte[] bArr3 = i86Var2.a;
                        bv0 bv0VarE5 = y76.E(bArr3);
                        int i23 = bv0VarE5.g(32) == 1078008818 ? 1 : 0;
                        int iQ2 = y76.Q(bv0VarE5, y76.l);
                        int i24 = iQ2 + 1;
                        if (i23 == 0) {
                            jS2 = -9223372036854775807L;
                            i7 = -2147483647;
                        } else {
                            if (!bv0VarE5.f()) {
                                throw m86.b("Only supports full channel mask-based audio presentation");
                            }
                            int i25 = iQ2 - 1;
                            int i26 = ((bArr3[i25] << 8) & 65535) | (bArr3[iQ2] & 255);
                            String str3 = ao9.a;
                            int i27 = 65535;
                            for (int i28 = 0; i28 < i25; i28++) {
                                byte b5 = bArr3[i28];
                                int[] iArr = ao9.j;
                                int i29 = (iArr[(((b5 & 255) >> 4) ^ ((i27 >> 12) & 255)) & 255] ^ ((i27 << 4) & 65535)) & 65535;
                                i27 = (iArr[((b5 & 15) ^ ((i29 >> 12) & 255)) & 255] ^ ((i29 << 4) & 65535)) & 65535;
                            }
                            if (i26 != i27) {
                                throw m86.a(null, "CRC check failed");
                            }
                            int iG12 = bv0VarE5.g(2);
                            if (iG12 != 0) {
                                if (iG12 == 1) {
                                    i9 = 480;
                                } else {
                                    if (iG12 != 2) {
                                        throw m86.a(null, "Unsupported base duration index in DTS UHD header: " + iG12);
                                    }
                                    i9 = 384;
                                }
                                i8 = 3;
                            } else {
                                i8 = 3;
                                i9 = 512;
                            }
                            int iG13 = (bv0VarE5.g(i8) + 1) * i9;
                            int iG14 = bv0VarE5.g(2);
                            if (iG14 == 0) {
                                i10 = 32000;
                            } else if (iG14 == 1) {
                                i10 = 44100;
                            } else {
                                if (iG14 != 2) {
                                    throw m86.a(null, "Unsupported clock rate index in DTS UHD header: " + iG14);
                                }
                                i10 = 48000;
                            }
                            if (bv0VarE5.f()) {
                                bv0VarE5.o(36);
                            }
                            int iG15 = i10 * (1 << bv0VarE5.g(2));
                            jS2 = ao9.S(iG13, 1000000L, i10, RoundingMode.DOWN);
                            i7 = iG15;
                        }
                        int iQ3 = 0;
                        for (int i30 = 0; i30 < i23; i30++) {
                            iQ3 += y76.Q(bv0VarE5, y76.m);
                        }
                        AtomicInteger atomicInteger = this.b;
                        if (i23 != 0) {
                            atomicInteger.set(y76.Q(bv0VarE5, y76.n));
                        }
                        int iQ4 = iQ3 + (atomicInteger.get() != 0 ? y76.Q(bv0VarE5, y76.o) : 0) + i24;
                        f fVar = new f("audio/vnd.dts.uhd;profile=p2", 2, i7, iQ4, jS2);
                        if (this.m == 3) {
                            c(fVar);
                        }
                        this.l = iQ4;
                        this.j = jS2 == -9223372036854775807L ? 0L : jS2;
                        i86Var2.N(0);
                        this.f.e(this.o, i86Var2);
                        this.g = (byte) 6;
                        break;
                    } else {
                        continue;
                    }
                case 6:
                    int iMin = Math.min(i86Var.a(), this.l - this.h);
                    this.f.e(iMin, i86Var);
                    int i31 = this.h + iMin;
                    this.h = i31;
                    if (i31 != this.l) {
                        break;
                    } else {
                        w02.L(this.p != -9223372036854775807L);
                        this.f.a(this.p, this.m == 4 ? 0 : 1, this.l, 0, null);
                        this.p += this.j;
                        this.g = (byte) 0;
                        break;
                    }
                default:
                    w57.m();
                    return;
            }
        }
    }

    public final void c(f fVar) {
        int i = fVar.b;
        String str = fVar.a;
        int i2 = fVar.c;
        if (i == -2147483647 || i2 == -1) {
            return;
        }
        jx2 jx2Var = this.k;
        if (jx2Var != null && i2 == jx2Var.G && i == jx2Var.H && str.equals(jx2Var.o)) {
            return;
        }
        jx2 jx2Var2 = this.k;
        ix2 ix2Var = jx2Var2 == null ? new ix2() : jx2Var2.a();
        ix2Var.a = this.e;
        ix2Var.m = tj5.k("video/mp2t");
        ix2Var.n = tj5.k(str);
        ix2Var.F = i2;
        ix2Var.G = i;
        ix2Var.d = this.c;
        ix2Var.f = this.d;
        jx2 jx2Var3 = new jx2(ix2Var);
        this.k = jx2Var3;
        this.f.g(jx2Var3);
    }

    @Override // defpackage.jd2
    public final void d() {
        this.g = (byte) 0;
        this.h = 0;
        this.i = 0;
        this.p = -9223372036854775807L;
        this.b.set(0);
    }

    @Override // defpackage.jd2
    public final void f(int i, long j) {
        this.p = j;
    }

    @Override // defpackage.jd2
    public final void g(fn2 fn2Var, pg9 pg9Var) {
        pg9Var.a();
        pg9Var.b();
        this.e = pg9Var.e;
        pg9Var.b();
        this.f = fn2Var.E(pg9Var.d, 1);
    }

    @Override // defpackage.jd2
    public final void e(boolean z) {
    }
}
