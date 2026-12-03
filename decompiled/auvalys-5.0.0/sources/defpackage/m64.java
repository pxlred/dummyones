package defpackage;

import java.util.Collections;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class m64 implements jd2 {
    public final String a;
    public final int b;
    public final i86 c;
    public final bv0 d;
    public vc9 e;
    public String f;
    public jx2 g;
    public byte h;
    public int i;
    public int j;
    public short k;
    public long l;
    public boolean m;
    public int n;
    public int o;
    public int p;
    public boolean q;
    public long r;
    public int s;
    public long t;
    public int u;
    public String v;

    public m64(String str, int i) {
        this.a = str;
        this.b = i;
        i86 i86Var = new i86(1024);
        this.c = i86Var;
        byte[] bArr = i86Var.a;
        this.d = new bv0(bArr.length, bArr);
        this.l = -9223372036854775807L;
    }

    /* JADX WARN: Type inference failed for: r1v31, types: [int, short] */
    @Override // defpackage.jd2
    public final void b(i86 i86Var) throws m86 {
        int iG;
        boolean zF;
        this.e.getClass();
        while (i86Var.a() > 0) {
            byte b = this.h;
            if (b != 0) {
                if (b != 1) {
                    i86 i86Var2 = this.c;
                    bv0 bv0Var = this.d;
                    if (b == 2) {
                        int iA = ((this.k & (-225)) << 8) | i86Var.A();
                        this.j = iA;
                        if (iA > i86Var2.a.length) {
                            i86Var2.K(iA);
                            byte[] bArr = i86Var2.a;
                            bv0Var.k(bArr.length, bArr);
                        }
                        this.i = 0;
                        this.h = (byte) 3;
                    } else {
                        if (b != 3) {
                            w57.m();
                            return;
                        }
                        int iMin = Math.min(i86Var.a(), this.j - this.i);
                        i86Var.k(bv0Var.b, this.i, iMin);
                        int i = this.i + iMin;
                        this.i = i;
                        if (i == this.j) {
                            bv0Var.m(0);
                            if (bv0Var.f()) {
                                if (this.m) {
                                }
                                this.h = (byte) 0;
                            } else {
                                this.m = true;
                                int iG2 = bv0Var.g(1);
                                int iG3 = iG2 == 1 ? bv0Var.g(1) : 0;
                                this.n = iG3;
                                if (iG3 != 0) {
                                    throw m86.a(null, null);
                                }
                                if (iG2 == 1) {
                                    bv0Var.g((bv0Var.g(2) + 1) * 8);
                                }
                                if (!bv0Var.f()) {
                                    throw m86.a(null, null);
                                }
                                this.o = bv0Var.g(6);
                                int iG4 = bv0Var.g(4);
                                int iG5 = bv0Var.g(3);
                                if (iG4 != 0 || iG5 != 0) {
                                    throw m86.a(null, null);
                                }
                                if (iG2 == 0) {
                                    int iE = bv0Var.e();
                                    int iB = bv0Var.b();
                                    f fVarS = rw.S(bv0Var, true);
                                    this.v = fVarS.a;
                                    this.s = fVarS.b;
                                    this.u = fVarS.c;
                                    int iB2 = iB - bv0Var.b();
                                    bv0Var.m(iE);
                                    byte[] bArr2 = new byte[(iB2 + 7) / 8];
                                    bv0Var.h(iB2, bArr2);
                                    ix2 ix2Var = new ix2();
                                    ix2Var.a = this.f;
                                    ix2Var.m = tj5.k("video/mp2t");
                                    ix2Var.n = tj5.k("audio/mp4a-latm");
                                    ix2Var.j = this.v;
                                    ix2Var.F = this.u;
                                    ix2Var.G = this.s;
                                    ix2Var.q = Collections.singletonList(bArr2);
                                    ix2Var.d = this.a;
                                    ix2Var.f = this.b;
                                    jx2 jx2Var = new jx2(ix2Var);
                                    if (!jx2Var.equals(this.g)) {
                                        this.g = jx2Var;
                                        this.t = 1024000000 / jx2Var.H;
                                        this.e.g(jx2Var);
                                    }
                                } else {
                                    int iB3 = bv0Var.b();
                                    f fVarS2 = rw.S(bv0Var, true);
                                    this.v = fVarS2.a;
                                    this.s = fVarS2.b;
                                    this.u = fVarS2.c;
                                    bv0Var.o(bv0Var.g((bv0Var.g(2) + 1) * 8) - (iB3 - bv0Var.b()));
                                }
                                int iG6 = bv0Var.g(3);
                                this.p = iG6;
                                if (iG6 == 0) {
                                    bv0Var.o(8);
                                } else if (iG6 == 1) {
                                    bv0Var.o(9);
                                } else if (iG6 == 3 || iG6 == 4 || iG6 == 5) {
                                    bv0Var.o(6);
                                } else {
                                    if (iG6 != 6 && iG6 != 7) {
                                        w57.m();
                                        return;
                                    }
                                    bv0Var.o(1);
                                }
                                boolean zF2 = bv0Var.f();
                                this.q = zF2;
                                this.r = 0L;
                                if (zF2) {
                                    if (iG2 == 1) {
                                        this.r = bv0Var.g((bv0Var.g(2) + 1) * 8);
                                    } else {
                                        do {
                                            zF = bv0Var.f();
                                            this.r = (this.r << 8) + bv0Var.g(8);
                                        } while (zF);
                                    }
                                }
                                if (bv0Var.f()) {
                                    bv0Var.o(8);
                                }
                            }
                            if (this.n != 0) {
                                throw m86.a(null, null);
                            }
                            if (this.o != 0) {
                                throw m86.a(null, null);
                            }
                            if (this.p != 0) {
                                throw m86.a(null, null);
                            }
                            int i2 = 0;
                            do {
                                iG = bv0Var.g(8);
                                i2 += iG;
                            } while (iG == 255);
                            int iE2 = bv0Var.e();
                            if ((iE2 & 7) == 0) {
                                i86Var2.N(iE2 >> 3);
                            } else {
                                bv0Var.h(i2 * 8, i86Var2.a);
                                i86Var2.N(0);
                            }
                            this.e.e(i2, i86Var2);
                            w02.L(this.l != -9223372036854775807L);
                            this.e.a(this.l, 1, i2, 0, null);
                            this.l += this.t;
                            if (this.q) {
                                bv0Var.o((int) this.r);
                            }
                            this.h = (byte) 0;
                        } else {
                            continue;
                        }
                    }
                } else {
                    ?? A = i86Var.A();
                    if ((A & 224) == 224) {
                        this.k = A;
                        this.h = (byte) 2;
                    } else if (A != 86) {
                        this.h = (byte) 0;
                    }
                }
            } else if (i86Var.A() == 86) {
                this.h = (byte) 1;
            }
        }
    }

    @Override // defpackage.jd2
    public final void d() {
        this.h = (byte) 0;
        this.l = -9223372036854775807L;
        this.m = false;
    }

    @Override // defpackage.jd2
    public final void f(int i, long j) {
        this.l = j;
    }

    @Override // defpackage.jd2
    public final void g(fn2 fn2Var, pg9 pg9Var) {
        pg9Var.a();
        pg9Var.b();
        this.e = fn2Var.E(pg9Var.d, 1);
        pg9Var.b();
        this.f = pg9Var.e;
    }

    @Override // defpackage.jd2
    public final void e(boolean z) {
    }
}
