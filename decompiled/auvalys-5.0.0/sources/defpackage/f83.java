package defpackage;

import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class f83 implements jd2 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final ut7 a;
    public final i86 b;
    public final boolean[] c = new boolean[4];
    public final d83 d;
    public final as5 e;
    public e83 f;
    public long g;
    public String h;
    public vc9 i;
    public boolean j;
    public long k;

    public f83(ut7 ut7Var) {
        this.a = ut7Var;
        d83 d83Var = new d83();
        d83Var.e = new byte[128];
        this.d = d83Var;
        this.k = -9223372036854775807L;
        this.e = new as5(178);
        this.b = new i86();
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0230  */
    @Override // defpackage.jd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(i86 i86Var) {
        int i;
        int i2;
        boolean z;
        int i3;
        int i4;
        float f;
        this.f.getClass();
        this.i.getClass();
        int i5 = i86Var.b;
        int i6 = i86Var.c;
        byte[] bArr = i86Var.a;
        this.g += i86Var.a();
        this.i.e(i86Var.a(), i86Var);
        while (true) {
            int iI0 = oz.i0(bArr, i5, i6, this.c);
            d83 d83Var = this.d;
            as5 as5Var = this.e;
            if (iI0 == i6) {
                if (!this.j) {
                    d83Var.a(bArr, i5, i6);
                }
                this.f.a(bArr, i5, i6);
                if (as5Var != null) {
                    as5Var.a(bArr, i5, i6);
                    return;
                }
                return;
            }
            int i7 = iI0 + 3;
            byte b = i86Var.a[i7];
            int i8 = b & 255;
            int i9 = iI0 - i5;
            if (this.j) {
                i = i6;
                i2 = i7;
            } else {
                if (i9 > 0) {
                    d83Var.a(bArr, i5, iI0);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                byte b2 = d83Var.b;
                if (b2 != 0) {
                    i = i6;
                    if (b2 == 1) {
                        i2 = i7;
                        i4 = 0;
                        if (i8 != 181) {
                            r55.p0("H263Reader", "Unexpected start code value");
                            d83Var.a = false;
                            d83Var.c = 0;
                            d83Var.b = (byte) 0;
                        } else {
                            d83Var.b = (byte) 2;
                        }
                    } else if (b2 != 2) {
                        i2 = i7;
                        if (b2 != 3) {
                            if (b2 != 4) {
                                w57.m();
                                return;
                            }
                            if (i8 == 179 || i8 == 181) {
                                d83Var.c -= i10;
                                d83Var.a = false;
                                vc9 vc9Var = this.i;
                                int i11 = d83Var.d;
                                String str = this.h;
                                str.getClass();
                                byte[] bArrCopyOf = Arrays.copyOf(d83Var.e, d83Var.c);
                                bv0 bv0Var = new bv0(bArrCopyOf.length, bArrCopyOf);
                                bv0Var.p(i11);
                                bv0Var.p(4);
                                bv0Var.n();
                                bv0Var.o(8);
                                if (bv0Var.f()) {
                                    bv0Var.o(4);
                                    bv0Var.o(3);
                                }
                                int iG = bv0Var.g(4);
                                if (iG == 15) {
                                    int iG2 = bv0Var.g(8);
                                    int iG3 = bv0Var.g(8);
                                    if (iG3 == 0) {
                                        r55.p0("H263Reader", "Invalid aspect ratio");
                                        f = 1.0f;
                                        if (bv0Var.f()) {
                                            bv0Var.o(2);
                                            bv0Var.o(1);
                                            if (bv0Var.f()) {
                                                bv0Var.o(15);
                                                bv0Var.n();
                                                bv0Var.o(15);
                                                bv0Var.n();
                                                bv0Var.o(15);
                                                bv0Var.n();
                                                bv0Var.o(3);
                                                bv0Var.o(11);
                                                bv0Var.n();
                                                bv0Var.o(15);
                                                bv0Var.n();
                                            }
                                        }
                                        if (bv0Var.g(2) != 0) {
                                            r55.p0("H263Reader", "Unhandled video object layer shape");
                                        }
                                        bv0Var.n();
                                        int iG4 = bv0Var.g(16);
                                        bv0Var.n();
                                        if (bv0Var.f()) {
                                            if (iG4 == 0) {
                                                r55.p0("H263Reader", "Invalid vop_increment_time_resolution");
                                            } else {
                                                int i12 = 0;
                                                for (int i13 = iG4 - 1; i13 > 0; i13 >>= 1) {
                                                    i12++;
                                                }
                                                bv0Var.o(i12);
                                            }
                                        }
                                        bv0Var.n();
                                        int iG5 = bv0Var.g(13);
                                        bv0Var.n();
                                        int iG6 = bv0Var.g(13);
                                        bv0Var.n();
                                        bv0Var.n();
                                        ix2 ix2Var = new ix2();
                                        ix2Var.a = str;
                                        ix2Var.m = tj5.k("video/mp2t");
                                        ix2Var.n = tj5.k("video/mp4v-es");
                                        ix2Var.u = iG5;
                                        ix2Var.v = iG6;
                                        ix2Var.A = f;
                                        ix2Var.q = Collections.singletonList(bArrCopyOf);
                                        fo0.v(ix2Var, vc9Var);
                                        this.j = true;
                                    } else {
                                        f = iG2 / iG3;
                                        if (bv0Var.f()) {
                                        }
                                        if (bv0Var.g(2) != 0) {
                                        }
                                        bv0Var.n();
                                        int iG42 = bv0Var.g(16);
                                        bv0Var.n();
                                        if (bv0Var.f()) {
                                        }
                                        bv0Var.n();
                                        int iG52 = bv0Var.g(13);
                                        bv0Var.n();
                                        int iG62 = bv0Var.g(13);
                                        bv0Var.n();
                                        bv0Var.n();
                                        ix2 ix2Var2 = new ix2();
                                        ix2Var2.a = str;
                                        ix2Var2.m = tj5.k("video/mp2t");
                                        ix2Var2.n = tj5.k("video/mp4v-es");
                                        ix2Var2.u = iG52;
                                        ix2Var2.v = iG62;
                                        ix2Var2.A = f;
                                        ix2Var2.q = Collections.singletonList(bArrCopyOf);
                                        fo0.v(ix2Var2, vc9Var);
                                        this.j = true;
                                    }
                                } else if (iG < 7) {
                                    f = l[iG];
                                    if (bv0Var.f()) {
                                    }
                                    if (bv0Var.g(2) != 0) {
                                    }
                                    bv0Var.n();
                                    int iG422 = bv0Var.g(16);
                                    bv0Var.n();
                                    if (bv0Var.f()) {
                                    }
                                    bv0Var.n();
                                    int iG522 = bv0Var.g(13);
                                    bv0Var.n();
                                    int iG622 = bv0Var.g(13);
                                    bv0Var.n();
                                    bv0Var.n();
                                    ix2 ix2Var22 = new ix2();
                                    ix2Var22.a = str;
                                    ix2Var22.m = tj5.k("video/mp2t");
                                    ix2Var22.n = tj5.k("video/mp4v-es");
                                    ix2Var22.u = iG522;
                                    ix2Var22.v = iG622;
                                    ix2Var22.A = f;
                                    ix2Var22.q = Collections.singletonList(bArrCopyOf);
                                    fo0.v(ix2Var22, vc9Var);
                                    this.j = true;
                                } else {
                                    r55.p0("H263Reader", "Invalid aspect ratio");
                                    f = 1.0f;
                                    if (bv0Var.f()) {
                                    }
                                    if (bv0Var.g(2) != 0) {
                                    }
                                    bv0Var.n();
                                    int iG4222 = bv0Var.g(16);
                                    bv0Var.n();
                                    if (bv0Var.f()) {
                                    }
                                    bv0Var.n();
                                    int iG5222 = bv0Var.g(13);
                                    bv0Var.n();
                                    int iG6222 = bv0Var.g(13);
                                    bv0Var.n();
                                    bv0Var.n();
                                    ix2 ix2Var222 = new ix2();
                                    ix2Var222.a = str;
                                    ix2Var222.m = tj5.k("video/mp2t");
                                    ix2Var222.n = tj5.k("video/mp4v-es");
                                    ix2Var222.u = iG5222;
                                    ix2Var222.v = iG6222;
                                    ix2Var222.A = f;
                                    ix2Var222.q = Collections.singletonList(bArrCopyOf);
                                    fo0.v(ix2Var222, vc9Var);
                                    this.j = true;
                                }
                            } else {
                                i4 = 0;
                            }
                        } else if ((b & 240) != 32) {
                            r55.p0("H263Reader", "Unexpected start code value");
                            i4 = 0;
                            d83Var.a = false;
                            d83Var.c = 0;
                            d83Var.b = (byte) 0;
                        } else {
                            i4 = 0;
                            d83Var.d = d83Var.c;
                            d83Var.b = (byte) 4;
                        }
                    } else {
                        i2 = i7;
                        i4 = 0;
                        if (i8 > 31) {
                            r55.p0("H263Reader", "Unexpected start code value");
                            d83Var.a = false;
                            d83Var.c = 0;
                            d83Var.b = (byte) 0;
                        } else {
                            d83Var.b = (byte) 3;
                        }
                    }
                } else {
                    i = i6;
                    i2 = i7;
                    i4 = 0;
                    if (i8 == 176) {
                        d83Var.b = (byte) 1;
                        d83Var.a = true;
                    }
                }
                d83Var.a(d83.f, i4, 3);
            }
            this.f.a(bArr, i5, iI0);
            if (as5Var == null) {
                z = true;
            } else {
                if (i9 > 0) {
                    as5Var.a(bArr, i5, iI0);
                    i3 = 0;
                } else {
                    i3 = -i9;
                }
                if (as5Var.b(i3)) {
                    int iQ0 = oz.Q0(as5Var.e, as5Var.d);
                    String str2 = ao9.a;
                    byte[] bArr2 = as5Var.d;
                    i86 i86Var2 = this.b;
                    i86Var2.L(iQ0, bArr2);
                    this.a.a(this.k, i86Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (i86Var.a[iI0 + 2] == 1) {
                        as5Var.d(i8);
                    }
                }
            }
            int i14 = i - iI0;
            this.f.b(i14, this.g - i14, this.j);
            e83 e83Var = this.f;
            long j = this.k;
            e83Var.e = i8;
            e83Var.d = false;
            e83Var.b = (i8 == 182 || i8 == 179) ? z : false;
            e83Var.c = i8 == 182 ? z : false;
            e83Var.f = 0;
            e83Var.h = j;
            i6 = i;
            i5 = i2;
        }
    }

    @Override // defpackage.jd2
    public final void d() {
        oz.c0(this.c);
        d83 d83Var = this.d;
        d83Var.a = false;
        d83Var.c = 0;
        d83Var.b = (byte) 0;
        e83 e83Var = this.f;
        if (e83Var != null) {
            e83Var.b = false;
            e83Var.c = false;
            e83Var.d = false;
            e83Var.e = -1;
        }
        as5 as5Var = this.e;
        if (as5Var != null) {
            as5Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override // defpackage.jd2
    public final void e(boolean z) {
        this.f.getClass();
        if (z) {
            this.f.b(0, this.g, this.j);
            e83 e83Var = this.f;
            e83Var.b = false;
            e83Var.c = false;
            e83Var.d = false;
            e83Var.e = -1;
        }
    }

    @Override // defpackage.jd2
    public final void f(int i, long j) {
        this.k = j;
    }

    @Override // defpackage.jd2
    public final void g(fn2 fn2Var, pg9 pg9Var) {
        pg9Var.a();
        pg9Var.b();
        this.h = pg9Var.e;
        pg9Var.b();
        vc9 vc9VarE = fn2Var.E(pg9Var.d, 2);
        this.i = vc9VarE;
        this.f = new e83(vc9VarE);
        this.a.b(fn2Var, pg9Var);
    }
}
