package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tq2 implements dn2 {
    public fn2 e;
    public vc9 f;
    public li5 h;
    public vq2 i;
    public int j;
    public int k;
    public sq2 l;
    public int m;
    public long n;
    public final byte[] a = new byte[42];
    public final i86 b = new i86(0, new byte[32768]);
    public final boolean c = false;
    public final nk d = new nk();
    public byte g = 0;

    @Override // defpackage.dn2
    public final boolean b(en2 en2Var) {
        li5 li5VarA = new pi3((byte) 0).a(en2Var, ni3.h, 0);
        if (li5VarA != null) {
            int length = li5VarA.a.length;
        }
        i86 i86Var = new i86(4);
        ((aw1) en2Var).l(i86Var.a, 0, 4, false);
        return i86Var.C() == 1716281667;
    }

    @Override // defpackage.dn2
    public final int c(en2 en2Var, nk nkVar) throws m86 {
        vq2 vq2Var;
        int i;
        ht7 h70Var;
        rq2 rq2Var;
        long j;
        long j2;
        boolean zM;
        long jI;
        long j3;
        byte b = this.g;
        li5 li5Var = null;
        if (b == 0) {
            en2Var.v();
            long jM = en2Var.m();
            li5 li5VarA = new pi3((byte) 0).a(en2Var, !this.c ? null : ni3.h, 0);
            if (li5VarA != null && li5VarA.a.length != 0) {
                li5Var = li5VarA;
            }
            en2Var.w((int) (en2Var.m() - jM));
            this.h = li5Var;
            this.g = (byte) 1;
            return 0;
        }
        byte[] bArr = this.a;
        if (b == 1) {
            en2Var.z(bArr, 0, bArr.length);
            en2Var.v();
            this.g = (byte) 2;
            return 0;
        }
        int i2 = 4;
        int i3 = 3;
        if (b == 2) {
            i86 i86Var = new i86(4);
            en2Var.readFully(i86Var.a, 0, 4);
            if (i86Var.C() != 1716281667) {
                throw m86.a(null, "Failed to read FLAC stream marker.");
            }
            this.g = (byte) 3;
            return 0;
        }
        int i4 = 6;
        if (b == 3) {
            int i5 = 0;
            vq2 vq2Var2 = this.i;
            boolean z = false;
            while (!z) {
                en2Var.v();
                byte[] bArr2 = new byte[i2];
                bv0 bv0Var = new bv0(i2, bArr2);
                int i6 = i5;
                en2Var.z(bArr2, i6, i2);
                boolean zF = bv0Var.f();
                int iG = bv0Var.g(i);
                int iG2 = bv0Var.g(24) + i2;
                if (iG == 0) {
                    byte[] bArr3 = new byte[38];
                    en2Var.readFully(bArr3, i6, 38);
                    vq2Var2 = new vq2(i2, bArr3);
                } else {
                    if (vq2Var2 == null) {
                        w57.a();
                        return 0;
                    }
                    li5 li5Var2 = vq2Var2.l;
                    if (iG == i3) {
                        i86 i86Var2 = new i86(iG2);
                        en2Var.readFully(i86Var2.a, i6, iG2);
                        vq2Var2 = new vq2(vq2Var2.a, vq2Var2.b, vq2Var2.c, vq2Var2.d, vq2Var2.e, vq2Var2.g, vq2Var2.h, vq2Var2.j, m52.L(i86Var2), vq2Var2.l);
                    } else {
                        if (iG == i2) {
                            i86 i86Var3 = new i86(iG2);
                            en2Var.readFully(i86Var3.a, 0, iG2);
                            i86Var3.O(i2);
                            li5 li5VarM = ut8.m(Arrays.asList((String[]) ut8.o(i86Var3, false, false).a));
                            if (li5Var2 != null) {
                                li5VarM = li5Var2.b(li5VarM);
                            }
                            vq2Var = new vq2(vq2Var2.a, vq2Var2.b, vq2Var2.c, vq2Var2.d, vq2Var2.e, vq2Var2.g, vq2Var2.h, vq2Var2.j, vq2Var2.k, li5VarM);
                        } else if (iG == i4) {
                            i86 i86Var4 = new i86(iG2);
                            en2Var.readFully(i86Var4.a, 0, iG2);
                            i86Var4.O(4);
                            li5 li5Var3 = new li5(fm3.n(jd6.d(i86Var4)));
                            if (li5Var2 != null) {
                                li5Var3 = li5Var2.b(li5Var3);
                            }
                            vq2Var = new vq2(vq2Var2.a, vq2Var2.b, vq2Var2.c, vq2Var2.d, vq2Var2.e, vq2Var2.g, vq2Var2.h, vq2Var2.j, vq2Var2.k, li5Var3);
                        } else {
                            en2Var.w(iG2);
                        }
                        vq2Var2 = vq2Var;
                    }
                }
                String str = ao9.a;
                this.i = vq2Var2;
                z = zF;
                i2 = 4;
                i3 = 3;
                i = 7;
                i4 = 6;
                i5 = 0;
            }
            this.i.getClass();
            this.j = Math.max(this.i.c, 6);
            jx2 jx2VarC = this.i.c(bArr, this.h);
            vc9 vc9Var = this.f;
            String str2 = ao9.a;
            ix2 ix2VarA = jx2VarC.a();
            ix2VarA.m = tj5.k("audio/flac");
            fo0.v(ix2VarA, vc9Var);
            this.f.d(this.i.b());
            this.g = (byte) 4;
            return 0;
        }
        byte b2 = 16;
        long j4 = 0;
        if (b == 4) {
            en2Var.v();
            i86 i86Var5 = new i86(2);
            en2Var.z(i86Var5.a, 0, 2);
            int iH = i86Var5.H();
            if ((iH >> 2) != 16382) {
                en2Var.v();
                throw m86.a(null, "First frame does not start with sync code.");
            }
            en2Var.v();
            this.k = iH;
            fn2 fn2Var = this.e;
            String str3 = ao9.a;
            long position = en2Var.getPosition();
            long jF = en2Var.f();
            this.i.getClass();
            vq2 vq2Var3 = this.i;
            xd5 xd5Var = vq2Var3.k;
            if (xd5Var != null && ((long[]) xd5Var.Y).length > 0) {
                h70Var = new h70((byte) 1, position, vq2Var3);
                i = 0;
            } else if (jF == -1 || vq2Var3.j <= 0) {
                i = 0;
                h70Var = new h70(vq2Var3.b());
            } else {
                int i7 = this.k;
                int i8 = vq2Var3.c;
                vl1 vl1Var = new vl1(vq2Var3, b2);
                rq2 rq2Var2 = new rq2(vq2Var3, i7);
                long jB = vq2Var3.b();
                long j5 = vq2Var3.j;
                int i9 = vq2Var3.d;
                if (i9 > 0) {
                    i = 0;
                    rq2Var = rq2Var2;
                    j = ((i9 + i8) / 2) + 1;
                } else {
                    i = 0;
                    rq2Var = rq2Var2;
                    int i10 = vq2Var3.a;
                    j = 64 + (((((i10 != vq2Var3.b || i10 <= 0) ? 4096L : i10) * vq2Var3.g) * vq2Var3.h) / 8);
                }
                sq2 sq2Var = new sq2(vl1Var, rq2Var, jB, j5, position, jF, j, Math.max(6, i8));
                this.l = sq2Var;
                h70Var = sq2Var.a;
            }
            fn2Var.H(h70Var);
            this.g = (byte) 5;
            return i;
        }
        if (b != 5) {
            w57.m();
            return 0;
        }
        this.f.getClass();
        this.i.getClass();
        sq2 sq2Var2 = this.l;
        if (sq2Var2 != null && sq2Var2.c != null) {
            return sq2Var2.a(en2Var, nkVar);
        }
        if (this.n == -1) {
            vq2 vq2Var4 = this.i;
            en2Var.v();
            en2Var.n(1);
            byte[] bArr4 = new byte[1];
            en2Var.z(bArr4, 0, 1);
            boolean z2 = (bArr4[0] & 1) == 1;
            en2Var.n(2);
            i = z2 ? 7 : 6;
            i86 i86Var6 = new i86(i);
            byte[] bArr5 = i86Var6.a;
            int i11 = 0;
            while (i11 < i) {
                int iT = en2Var.t(bArr5, i11, i - i11);
                if (iT == -1) {
                    break;
                }
                i11 += iT;
            }
            i86Var6.M(i11);
            en2Var.v();
            try {
                jI = i86Var6.I();
                if (!z2) {
                    jI *= vq2Var4.b;
                }
                j3 = vq2Var4.j;
            } catch (NumberFormatException unused) {
            }
            if (j3 == 0 || jI <= j3) {
                j4 = jI;
            } else {
                z = false;
            }
            if (!z) {
                throw m86.a(null, null);
            }
            this.n = j4;
        } else {
            i86 i86Var7 = this.b;
            int i12 = i86Var7.c;
            if (i12 < 32768) {
                int i13 = en2Var.read(i86Var7.a, i12, 32768 - i12);
                z = i13 == -1;
                if (!z) {
                    i86Var7.M(i12 + i13);
                } else if (i86Var7.a() == 0) {
                    long j6 = this.n * 1000000;
                    vq2 vq2Var5 = this.i;
                    String str4 = ao9.a;
                    this.f.a(j6 / vq2Var5.e, 1, this.m, 0, null);
                    return -1;
                }
            } else {
                z = false;
            }
            int i14 = i86Var7.b;
            int i15 = this.m;
            int i16 = this.j;
            if (i15 < i16) {
                i86Var7.O(Math.min(i16 - i15, i86Var7.a()));
            }
            this.i.getClass();
            int i17 = i86Var7.b;
            while (true) {
                int i18 = i86Var7.c - 16;
                nk nkVar2 = this.d;
                if (i17 <= i18) {
                    i86Var7.N(i17);
                    if (i52.m(i86Var7, this.i, this.k, nkVar2)) {
                        i86Var7.N(i17);
                        j2 = nkVar2.a;
                        break;
                    }
                    i17++;
                } else {
                    if (z) {
                        while (true) {
                            int i19 = i86Var7.c;
                            if (i17 > i19 - this.j) {
                                i86Var7.N(i19);
                                break;
                            }
                            i86Var7.N(i17);
                            try {
                                zM = i52.m(i86Var7, this.i, this.k, nkVar2);
                            } catch (IndexOutOfBoundsException unused2) {
                                zM = false;
                            }
                            if (i86Var7.b > i86Var7.c) {
                                zM = false;
                            }
                            if (zM) {
                                i86Var7.N(i17);
                                j2 = nkVar2.a;
                                break;
                            }
                            i17++;
                        }
                    } else {
                        i86Var7.N(i17);
                    }
                    j2 = -1;
                }
            }
            int i20 = i86Var7.b - i14;
            i86Var7.N(i14);
            this.f.e(i20, i86Var7);
            int i21 = this.m + i20;
            this.m = i21;
            if (j2 != -1) {
                long j7 = this.n * 1000000;
                vq2 vq2Var6 = this.i;
                String str5 = ao9.a;
                this.f.a(j7 / vq2Var6.e, 1, i21, 0, null);
                this.m = 0;
                this.n = j2;
            }
            int length = i86Var7.a.length - i86Var7.c;
            if (i86Var7.a() < 16 && length < 16) {
                int iA = i86Var7.a();
                byte[] bArr6 = i86Var7.a;
                System.arraycopy(bArr6, i86Var7.b, bArr6, 0, iA);
                i86Var7.N(0);
                i86Var7.M(iA);
            }
        }
        return 0;
    }

    @Override // defpackage.dn2
    public final void d(long j, long j2) {
        if (j == 0) {
            this.g = (byte) 0;
        } else {
            sq2 sq2Var = this.l;
            if (sq2Var != null) {
                sq2Var.d(j2);
            }
        }
        this.n = j2 != 0 ? -1L : 0L;
        this.m = 0;
        this.b.K(0);
    }

    @Override // defpackage.dn2
    public final void f(fn2 fn2Var) {
        this.e = fn2Var;
        this.f = fn2Var.E(0, 1);
        fn2Var.r();
    }

    @Override // defpackage.dn2
    public final void a() {
    }
}
