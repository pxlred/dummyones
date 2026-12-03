package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class go5 implements jd2 {
    public String e;
    public vc9 f;
    public boolean i;
    public int k;
    public int l;
    public int n;
    public int o;
    public int s;
    public boolean u;
    public byte d = 0;
    public final i86 a = new i86(2, new byte[15]);
    public final bv0 b = new bv0();
    public final i86 c = new i86();
    public final jy p = new jy();
    public int q = -2147483647;
    public int r = -1;
    public long t = -1;
    public boolean j = true;
    public boolean m = true;
    public double g = -9.223372036854776E18d;
    public double h = -9.223372036854776E18d;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x041b  */
    @Override // defpackage.jd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(i86 i86Var) throws m86 {
        int i;
        byte b;
        int iG;
        int iG2;
        int i2;
        char c;
        byte[] bArr;
        long j;
        long j2;
        int iG3;
        long j3;
        int i3;
        this.f.getClass();
        while (i86Var.a() > 0) {
            byte b2 = this.d;
            int i4 = 8;
            int i5 = 3;
            int i6 = 1;
            if (b2 != 0) {
                i86 i86Var2 = this.c;
                jy jyVar = this.p;
                if (b2 == 1) {
                    int iA = i86Var.a();
                    i86 i86Var3 = this.a;
                    int iMin = Math.min(iA, i86Var3.a());
                    i86Var.k(i86Var3.a, i86Var3.b, iMin);
                    i86Var3.O(iMin);
                    if (i86Var3.a() == 0) {
                        int i7 = i86Var3.c;
                        byte[] bArr2 = i86Var3.a;
                        bv0 bv0Var = this.b;
                        bv0Var.k(i7, bArr2);
                        bv0Var.d();
                        int iS0 = y12.s0(bv0Var, 3, 8, 8);
                        jyVar.Y = iS0;
                        if (iS0 != -1) {
                            w02.A(Math.max(Math.max(2, 8), 32) <= 63);
                            y32.s(y32.s(3L, 255L), 4294967296L);
                            if (bv0Var.b() < 2) {
                                j3 = -1;
                                jyVar.Z = j3;
                                if (j3 != -1) {
                                    if (j3 > 16) {
                                        throw m86.b("Contains sub-stream with an invalid packet label " + jyVar.Z);
                                    }
                                    if (j3 == 0) {
                                        int i8 = jyVar.Y;
                                        if (i8 == 1) {
                                            throw m86.a(null, "Mpegh3daConfig packet with invalid packet label 0");
                                        }
                                        if (i8 == 2) {
                                            throw m86.a(null, "Mpegh3daFrame packet with invalid packet label 0");
                                        }
                                        if (i8 == 17) {
                                            throw m86.a(null, "AudioTruncation packet with invalid packet label 0");
                                        }
                                    }
                                    int iS02 = y12.s0(bv0Var, 11, 24, 24);
                                    jyVar.h0 = iS02;
                                    boolean z = iS02 != -1;
                                    if (z) {
                                        i3 = 0;
                                        this.n = 0;
                                        this.o = jyVar.h0 + i7 + this.o;
                                    } else {
                                        i3 = 0;
                                    }
                                    if (z) {
                                        i86Var3.N(i3);
                                        this.f.e(i86Var3.c, i86Var3);
                                        i86Var3.K(2);
                                        i86Var2.K(jyVar.h0);
                                        this.m = true;
                                        this.d = (byte) 2;
                                    } else {
                                        int i9 = i86Var3.c;
                                        if (i9 < 15) {
                                            i86Var3.M(i9 + 1);
                                            this.m = false;
                                        }
                                    }
                                }
                            } else {
                                long jI = bv0Var.i(2);
                                if (jI == 3) {
                                    if (bv0Var.b() >= 8) {
                                        long jI2 = bv0Var.i(8);
                                        jI += jI2;
                                        if (jI2 == 255) {
                                            if (bv0Var.b() >= 32) {
                                                jI = bv0Var.i(32) + jI;
                                            }
                                        }
                                    }
                                    j3 = -1;
                                    jyVar.Z = j3;
                                    if (j3 != -1) {
                                    }
                                }
                                j3 = jI;
                                jyVar.Z = j3;
                                if (j3 != -1) {
                                }
                            }
                        }
                    } else {
                        this.m = false;
                    }
                } else {
                    if (b2 != 2) {
                        w57.m();
                        return;
                    }
                    int i10 = jyVar.Y;
                    if (i10 == 1 || i10 == 17) {
                        int i11 = i86Var.b;
                        int iMin2 = Math.min(i86Var.a(), i86Var2.a());
                        i86Var.k(i86Var2.a, i86Var2.b, iMin2);
                        i86Var2.O(iMin2);
                        i86Var.N(i11);
                    }
                    int iMin3 = Math.min(i86Var.a(), jyVar.h0 - this.n);
                    this.f.e(iMin3, i86Var);
                    int i12 = this.n + iMin3;
                    this.n = i12;
                    if (i12 != jyVar.h0) {
                        continue;
                    } else {
                        int i13 = jyVar.Y;
                        if (i13 == 1) {
                            byte[] bArr3 = i86Var2.a;
                            bv0 bv0Var2 = new bv0(bArr3.length, bArr3);
                            int iG4 = bv0Var2.g(8);
                            int iG5 = bv0Var2.g(5);
                            if (iG5 != 31) {
                                switch (iG5) {
                                    case 0:
                                        iG2 = 96000;
                                        break;
                                    case 1:
                                        iG2 = 88200;
                                        break;
                                    case 2:
                                        iG2 = 64000;
                                        break;
                                    case 3:
                                        iG2 = 48000;
                                        break;
                                    case 4:
                                        iG2 = 44100;
                                        break;
                                    case 5:
                                        iG2 = 32000;
                                        break;
                                    case 6:
                                        iG2 = 24000;
                                        break;
                                    case 7:
                                        iG2 = 22050;
                                        break;
                                    case 8:
                                        iG2 = 16000;
                                        break;
                                    case 9:
                                        iG2 = 12000;
                                        break;
                                    case DictionaryEntry.BASE_FORM /* 10 */:
                                        iG2 = 11025;
                                        break;
                                    case DictionaryEntry.READING /* 11 */:
                                        iG2 = 8000;
                                        break;
                                    case DictionaryEntry.PRONUNCIATION /* 12 */:
                                        iG2 = 7350;
                                        break;
                                    case 13:
                                    case 14:
                                    default:
                                        throw m86.b("Unsupported sampling rate index " + iG5);
                                    case 15:
                                        iG2 = 57600;
                                        break;
                                    case 16:
                                        iG2 = 51200;
                                        break;
                                    case 17:
                                        iG2 = 40000;
                                        break;
                                    case 18:
                                        iG2 = 38400;
                                        break;
                                    case 19:
                                        iG2 = 34150;
                                        break;
                                    case 20:
                                        iG2 = 28800;
                                        break;
                                    case 21:
                                        iG2 = 25600;
                                        break;
                                    case 22:
                                        iG2 = 20000;
                                        break;
                                    case 23:
                                        iG2 = 19200;
                                        break;
                                    case 24:
                                        iG2 = 17075;
                                        break;
                                    case 25:
                                        iG2 = 14400;
                                        break;
                                    case 26:
                                        iG2 = 12800;
                                        break;
                                    case 27:
                                        iG2 = 9600;
                                        break;
                                }
                            } else {
                                iG2 = bv0Var2.g(24);
                            }
                            int iG6 = bv0Var2.g(3);
                            if (iG6 == 0) {
                                i2 = 768;
                            } else if (iG6 == 1) {
                                i2 = 1024;
                            } else if (iG6 == 2 || iG6 == 3) {
                                i2 = 2048;
                            } else {
                                if (iG6 != 4) {
                                    throw m86.b("Unsupported coreSbrFrameLengthIndex " + iG6);
                                }
                                i2 = 4096;
                            }
                            int i14 = i2;
                            if (iG6 == 0 || iG6 == 1) {
                                c = 0;
                            } else if (iG6 == 2) {
                                c = 2;
                            } else if (iG6 == 3) {
                                c = 3;
                            } else {
                                if (iG6 != 4) {
                                    throw m86.b("Unsupported coreSbrFrameLengthIndex " + iG6);
                                }
                                c = 1;
                            }
                            bv0Var2.o(2);
                            y12.u0(bv0Var2);
                            int iG7 = bv0Var2.g(5);
                            int i15 = 0;
                            int iS03 = 0;
                            while (true) {
                                int i16 = i6;
                                int i17 = 16;
                                if (i15 < iG7 + 1) {
                                    int iG8 = bv0Var2.g(3);
                                    iS03 = y12.s0(bv0Var2, 5, 8, 16) + 1 + iS03;
                                    if ((iG8 == 0 || iG8 == 2) && bv0Var2.f()) {
                                        y12.u0(bv0Var2);
                                    }
                                    i15++;
                                    i6 = i16;
                                } else {
                                    int iS04 = y12.s0(bv0Var2, 4, 8, 16) + 1;
                                    bv0Var2.n();
                                    int i18 = 0;
                                    while (true) {
                                        double d = 2.0d;
                                        if (i18 < iS04) {
                                            int iG9 = bv0Var2.g(2);
                                            if (iG9 == 0) {
                                                bv0Var2.o(i5);
                                                if (bv0Var2.f()) {
                                                    bv0Var2.o(13);
                                                }
                                                if (c > 0) {
                                                    y12.t0(bv0Var2);
                                                }
                                            } else if (iG9 == i16) {
                                                bv0Var2.o(i5);
                                                boolean zF = bv0Var2.f();
                                                if (zF) {
                                                    bv0Var2.o(13);
                                                }
                                                if (zF) {
                                                    bv0Var2.n();
                                                }
                                                if (c > 0) {
                                                    y12.t0(bv0Var2);
                                                    iG3 = bv0Var2.g(2);
                                                } else {
                                                    iG3 = 0;
                                                }
                                                if (iG3 > 0) {
                                                    bv0Var2.o(6);
                                                    int iG10 = bv0Var2.g(2);
                                                    bv0Var2.o(4);
                                                    if (bv0Var2.f()) {
                                                        bv0Var2.o(5);
                                                    }
                                                    if (iG3 == 2 || iG3 == i5) {
                                                        bv0Var2.o(6);
                                                    }
                                                    if (iG10 == 2) {
                                                        bv0Var2.n();
                                                    }
                                                }
                                                int iFloor = ((int) Math.floor(Math.log(iS03 - 1) / Math.log(2.0d))) + 1;
                                                int iG11 = bv0Var2.g(2);
                                                if (iG11 > 0 && bv0Var2.f()) {
                                                    bv0Var2.o(iFloor);
                                                }
                                                if (bv0Var2.f()) {
                                                    bv0Var2.o(iFloor);
                                                }
                                                if (c == 0 && iG11 == 0) {
                                                    bv0Var2.n();
                                                }
                                            } else if (iG9 == i5) {
                                                y12.s0(bv0Var2, 4, i4, i17);
                                                int iS05 = y12.s0(bv0Var2, 4, i4, i17);
                                                if (bv0Var2.f()) {
                                                    y12.s0(bv0Var2, i4, i17, 0);
                                                }
                                                bv0Var2.n();
                                                if (iS05 > 0) {
                                                    bv0Var2.o(iS05 * 8);
                                                }
                                            }
                                            i18++;
                                            i4 = 8;
                                            i5 = 3;
                                            i17 = 16;
                                            i16 = 1;
                                        } else {
                                            if (bv0Var2.f()) {
                                                int i19 = 8;
                                                int iS06 = y12.s0(bv0Var2, 2, 4, 8) + 1;
                                                int i20 = 0;
                                                bArr = null;
                                                while (i20 < iS06) {
                                                    int iS07 = y12.s0(bv0Var2, 4, i19, 16);
                                                    int iS08 = y12.s0(bv0Var2, 4, i19, 16);
                                                    if (iS07 == 7) {
                                                        int iG12 = bv0Var2.g(4) + 1;
                                                        bv0Var2.o(4);
                                                        byte[] bArr4 = new byte[iG12];
                                                        for (int i21 = 0; i21 < iG12; i21++) {
                                                            bArr4[i21] = (byte) bv0Var2.g(i19);
                                                        }
                                                        bArr = bArr4;
                                                    } else {
                                                        bv0Var2.o(iS08 * i19);
                                                    }
                                                    i20++;
                                                    i19 = 8;
                                                }
                                            } else {
                                                bArr = null;
                                            }
                                            switch (iG2) {
                                                case 14700:
                                                case 16000:
                                                    d = 3.0d;
                                                    this.q = (int) (iG2 * d);
                                                    this.r = (int) (i14 * d);
                                                    j = this.t;
                                                    j2 = jyVar.Z;
                                                    if (j != j2) {
                                                        this.t = j2;
                                                        String strConcat = iG4 != -1 ? "mhm1".concat(String.format(".%02X", Integer.valueOf(iG4))) : "mhm1";
                                                        jd7 jd7VarO = (bArr == null || bArr.length <= 0) ? null : fm3.o(ao9.b, bArr);
                                                        ix2 ix2Var = new ix2();
                                                        ix2Var.a = this.e;
                                                        ix2Var.m = tj5.k("video/mp2t");
                                                        ix2Var.n = tj5.k("audio/mhm1");
                                                        ix2Var.G = this.q;
                                                        ix2Var.j = strConcat;
                                                        ix2Var.q = jd7VarO;
                                                        this.f.g(new jx2(ix2Var));
                                                    }
                                                    b = 1;
                                                    this.u = true;
                                                    break;
                                                case 22050:
                                                case 24000:
                                                    this.q = (int) (iG2 * d);
                                                    this.r = (int) (i14 * d);
                                                    j = this.t;
                                                    j2 = jyVar.Z;
                                                    if (j != j2) {
                                                    }
                                                    b = 1;
                                                    this.u = true;
                                                    break;
                                                case 29400:
                                                case 32000:
                                                case 58800:
                                                case 64000:
                                                    d = 1.5d;
                                                    this.q = (int) (iG2 * d);
                                                    this.r = (int) (i14 * d);
                                                    j = this.t;
                                                    j2 = jyVar.Z;
                                                    if (j != j2) {
                                                    }
                                                    b = 1;
                                                    this.u = true;
                                                    break;
                                                case 44100:
                                                case 48000:
                                                case 88200:
                                                case 96000:
                                                    d = 1.0d;
                                                    this.q = (int) (iG2 * d);
                                                    this.r = (int) (i14 * d);
                                                    j = this.t;
                                                    j2 = jyVar.Z;
                                                    if (j != j2) {
                                                    }
                                                    b = 1;
                                                    this.u = true;
                                                    break;
                                                default:
                                                    throw m86.b("Unsupported sampling rate " + iG2);
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            if (i13 == 17) {
                                byte[] bArr5 = i86Var2.a;
                                bv0 bv0Var3 = new bv0(bArr5.length, bArr5);
                                if (bv0Var3.f()) {
                                    bv0Var3.o(2);
                                    iG = bv0Var3.g(13);
                                } else {
                                    iG = 0;
                                }
                                this.s = iG;
                            } else if (i13 == 2) {
                                if (this.u) {
                                    this.j = false;
                                    i = 1;
                                } else {
                                    i = 0;
                                }
                                double d2 = ((this.r - this.s) * 1000000.0d) / this.q;
                                long jRound = Math.round(this.g);
                                if (this.i) {
                                    this.i = false;
                                    this.g = this.h;
                                } else {
                                    this.g += d2;
                                }
                                this.f.a(jRound, i, this.o, 0, null);
                                this.u = false;
                                this.s = 0;
                                this.o = 0;
                            }
                            b = 1;
                        }
                        this.d = b;
                    }
                }
            } else {
                int i22 = this.k;
                if ((i22 & 2) == 0) {
                    i86Var.N(i86Var.c);
                } else {
                    if ((i22 & 4) == 0) {
                        while (i86Var.a() > 0) {
                            int i23 = this.l << 8;
                            this.l = i23;
                            int iA2 = i23 | i86Var.A();
                            this.l = iA2;
                            if ((iA2 & 16777215) == 12583333) {
                                i86Var.N(i86Var.b - 3);
                                this.l = 0;
                            }
                        }
                    }
                    this.d = (byte) 1;
                }
            }
        }
    }

    @Override // defpackage.jd2
    public final void d() {
        this.d = (byte) 0;
        this.l = 0;
        this.a.K(2);
        this.n = 0;
        this.o = 0;
        this.q = -2147483647;
        this.r = -1;
        this.s = 0;
        this.t = -1L;
        this.u = false;
        this.i = false;
        this.m = true;
        this.j = true;
        this.g = -9.223372036854776E18d;
        this.h = -9.223372036854776E18d;
    }

    @Override // defpackage.jd2
    public final void f(int i, long j) {
        this.k = i;
        if (!this.j && (this.o != 0 || !this.m)) {
            this.i = true;
        }
        if (j != -9223372036854775807L) {
            if (this.i) {
                this.h = j;
            } else {
                this.g = j;
            }
        }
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
