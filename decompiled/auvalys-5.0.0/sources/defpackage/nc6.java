package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nc6 implements qg9 {
    public final jd2 a;
    public final bv0 b = new bv0(10, new byte[10]);
    public int c = 0;
    public int d;
    public ta9 e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public int j;
    public boolean k;

    public nc6(jd2 jd2Var) {
        this.a = jd2Var;
    }

    @Override // defpackage.qg9
    public final void a(int i, i86 i86Var) {
        int i2;
        int i3;
        long jB;
        this.e.getClass();
        int i4 = i & 1;
        int i5 = -1;
        int i6 = 2;
        jd2 jd2Var = this.a;
        if (i4 != 0) {
            int i7 = this.c;
            if (i7 != 0 && i7 != 1) {
                if (i7 == 2) {
                    r55.p0("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (i7 != 3) {
                        w57.m();
                        return;
                    }
                    if (this.j != -1) {
                        r55.p0("PesReader", "Unexpected start indicator: expected " + this.j + " more bytes");
                    }
                    jd2Var.e(i86Var.c == 0);
                }
            }
            this.c = 1;
            this.d = 0;
        }
        int i8 = i;
        while (i86Var.a() > 0) {
            int i9 = this.c;
            if (i9 != 0) {
                bv0 bv0Var = this.b;
                if (i9 != 1) {
                    if (i9 == i6) {
                        if (b(i86Var, bv0Var.b, Math.min(10, this.i)) && b(i86Var, null, this.i)) {
                            bv0Var.m(0);
                            if (this.f) {
                                bv0Var.o(4);
                                bv0Var.o(1);
                                bv0Var.o(1);
                                long jG = (bv0Var.g(15) << 15) | (bv0Var.g(3) << 30) | bv0Var.g(15);
                                bv0Var.o(1);
                                if (!this.h && this.g) {
                                    bv0Var.o(4);
                                    bv0Var.o(1);
                                    bv0Var.o(1);
                                    bv0Var.o(1);
                                    this.e.b((bv0Var.g(3) << 30) | (bv0Var.g(15) << 15) | bv0Var.g(15));
                                    this.h = true;
                                }
                                jB = this.e.b(jG);
                            } else {
                                jB = -9223372036854775807L;
                            }
                            i8 |= this.k ? 4 : 0;
                            jd2Var.f(i8, jB);
                            this.c = 3;
                            this.d = 0;
                            i5 = -1;
                            i6 = 2;
                        }
                    } else {
                        if (i9 != 3) {
                            w57.m();
                            return;
                        }
                        int iA = i86Var.a();
                        int i10 = this.j;
                        int i11 = i10 == i5 ? 0 : iA - i10;
                        if (i11 > 0) {
                            iA -= i11;
                            i86Var.M(i86Var.b + iA);
                        }
                        jd2Var.b(i86Var);
                        int i12 = this.j;
                        if (i12 != i5) {
                            int i13 = i12 - iA;
                            this.j = i13;
                            if (i13 == 0) {
                                jd2Var.e(false);
                                this.c = 1;
                                this.d = 0;
                            }
                        }
                    }
                    i2 = i6;
                } else if (b(i86Var, bv0Var.b, 9)) {
                    bv0Var.m(0);
                    int iG = bv0Var.g(24);
                    if (iG != 1) {
                        wl1.z("Unexpected start code prefix: ", iG, "PesReader");
                        i5 = -1;
                        this.j = -1;
                        i3 = 0;
                        i2 = 2;
                    } else {
                        bv0Var.o(8);
                        int iG2 = bv0Var.g(16);
                        bv0Var.o(5);
                        this.k = bv0Var.f();
                        i2 = 2;
                        bv0Var.o(2);
                        this.f = bv0Var.f();
                        this.g = bv0Var.f();
                        bv0Var.o(6);
                        int iG3 = bv0Var.g(8);
                        this.i = iG3;
                        if (iG2 == 0) {
                            this.j = -1;
                            i5 = -1;
                        } else {
                            int i14 = (iG2 - 3) - iG3;
                            this.j = i14;
                            if (i14 < 0) {
                                r55.p0("PesReader", "Found negative packet payload size: " + this.j);
                                i5 = -1;
                                this.j = -1;
                            } else {
                                i5 = -1;
                            }
                        }
                        i3 = 2;
                    }
                    this.c = i3;
                    this.d = 0;
                } else {
                    i5 = -1;
                    i2 = 2;
                }
            } else {
                i2 = i6;
                i86Var.O(i86Var.a());
            }
            i6 = i2;
        }
    }

    public final boolean b(i86 i86Var, byte[] bArr, int i) {
        int iMin = Math.min(i86Var.a(), i - this.d);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            i86Var.O(iMin);
        } else {
            i86Var.k(bArr, this.d, iMin);
        }
        int i2 = this.d + iMin;
        this.d = i2;
        return i2 == i;
    }

    @Override // defpackage.qg9
    public final void c(ta9 ta9Var, fn2 fn2Var, pg9 pg9Var) {
        this.e = ta9Var;
        this.a.g(fn2Var, pg9Var);
    }

    @Override // defpackage.qg9
    public final void d() {
        this.c = 0;
        this.d = 0;
        this.h = false;
        this.a.d();
    }
}
