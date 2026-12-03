package defpackage;

import android.util.Pair;
import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class c83 implements jd2 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public vc9 b;
    public final ut7 c;
    public final String d;
    public final i86 e;
    public final as5 f;
    public final boolean[] g = new boolean[4];
    public final b83 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    /* JADX WARN: Type inference failed for: r0v1, types: [byte[], java.io.Serializable] */
    public c83(ut7 ut7Var, String str) {
        this.c = ut7Var;
        this.d = str;
        b83 b83Var = new b83();
        b83Var.d = new byte[128];
        this.h = b83Var;
        if (ut7Var != null) {
            this.f = new as5(178);
            this.e = new i86();
        } else {
            this.f = null;
            this.e = null;
        }
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0203  */
    @Override // defpackage.jd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(i86 i86Var) {
        b83 b83Var;
        as5 as5Var;
        int i;
        boolean z;
        long j;
        long j2;
        boolean z2;
        boolean z3;
        int i2;
        float f;
        int i3;
        float f2;
        int i4;
        long j3;
        this.b.getClass();
        int i5 = i86Var.b;
        int i6 = i86Var.c;
        byte[] bArr = i86Var.a;
        this.i += i86Var.a();
        this.b.e(i86Var.a(), i86Var);
        while (true) {
            int iI0 = oz.i0(bArr, i5, i6, this.g);
            b83Var = this.h;
            as5Var = this.f;
            if (iI0 == i6) {
                break;
            }
            int i7 = iI0 + 3;
            int i8 = i86Var.a[i7] & 255;
            int i9 = iI0 - i5;
            if (this.k) {
                i = i6;
            } else {
                if (i9 > 0) {
                    b83Var.b(bArr, i5, iI0);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                if (b83Var.c) {
                    int i11 = b83Var.a - i10;
                    b83Var.a = i11;
                    if (b83Var.b == 0 && i8 == 181) {
                        b83Var.b = i11;
                        i = i6;
                    } else {
                        b83Var.c = false;
                        String str = this.a;
                        str.getClass();
                        byte[] bArrCopyOf = Arrays.copyOf((byte[]) b83Var.d, b83Var.a);
                        int i12 = bArrCopyOf[4] & 255;
                        byte b = bArrCopyOf[5];
                        i = i6;
                        int i13 = ((b & 255) >> 4) | (i12 << 4);
                        int i14 = (bArrCopyOf[6] & 255) | ((b & 15) << 8);
                        int i15 = (bArrCopyOf[7] & 240) >> 4;
                        if (i15 == 2) {
                            f = i14 * 4;
                            i3 = i13 * 3;
                        } else if (i15 == 3) {
                            f = i14 * 16;
                            i3 = i13 * 9;
                        } else if (i15 != 4) {
                            f2 = 1.0f;
                            ix2 ix2Var = new ix2();
                            ix2Var.a = str;
                            ix2Var.m = tj5.k(this.d);
                            ix2Var.n = tj5.k("video/mpeg2");
                            ix2Var.u = i13;
                            ix2Var.v = i14;
                            ix2Var.A = f2;
                            ix2Var.q = Collections.singletonList(bArrCopyOf);
                            jx2 jx2Var = new jx2(ix2Var);
                            i4 = (bArrCopyOf[7] & 15) - 1;
                            if (i4 >= 0 || i4 >= 8) {
                                j3 = 0;
                            } else {
                                double d = r[i4];
                                byte b2 = bArrCopyOf[b83Var.b + 9];
                                int i16 = (b2 & 96) >> 5;
                                if (i16 != (b2 & 31)) {
                                    d = ((i16 + 1.0d) / (r6 + 1)) * d;
                                }
                                j3 = (long) (1000000.0d / d);
                            }
                            Pair pairCreate = Pair.create(jx2Var, Long.valueOf(j3));
                            this.b.g((jx2) pairCreate.first);
                            this.l = ((Long) pairCreate.second).longValue();
                            this.k = true;
                        } else {
                            f = i14 * 121;
                            i3 = i13 * 100;
                        }
                        f2 = f / i3;
                        ix2 ix2Var2 = new ix2();
                        ix2Var2.a = str;
                        ix2Var2.m = tj5.k(this.d);
                        ix2Var2.n = tj5.k("video/mpeg2");
                        ix2Var2.u = i13;
                        ix2Var2.v = i14;
                        ix2Var2.A = f2;
                        ix2Var2.q = Collections.singletonList(bArrCopyOf);
                        jx2 jx2Var2 = new jx2(ix2Var2);
                        i4 = (bArrCopyOf[7] & 15) - 1;
                        if (i4 >= 0) {
                            j3 = 0;
                            Pair pairCreate2 = Pair.create(jx2Var2, Long.valueOf(j3));
                            this.b.g((jx2) pairCreate2.first);
                            this.l = ((Long) pairCreate2.second).longValue();
                            this.k = true;
                        }
                    }
                } else {
                    i = i6;
                    if (i8 == 179) {
                        b83Var.c = true;
                    }
                }
                b83Var.b(b83.e, 0, 3);
            }
            if (as5Var == null) {
                z = true;
            } else {
                if (i9 > 0) {
                    as5Var.a(bArr, i5, iI0);
                    i2 = 0;
                } else {
                    i2 = -i9;
                }
                if (as5Var.b(i2)) {
                    int iQ0 = oz.Q0(as5Var.e, as5Var.d);
                    String str2 = ao9.a;
                    byte[] bArr2 = as5Var.d;
                    i86 i86Var2 = this.e;
                    i86Var2.L(iQ0, bArr2);
                    this.c.a(this.o, i86Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (i86Var.a[iI0 + 2] == 1) {
                        as5Var.d(i8);
                    }
                }
            }
            if (i8 == 0 || i8 == 179) {
                int i17 = i - iI0;
                if (this.q && this.k) {
                    long j4 = this.o;
                    if (j4 != -9223372036854775807L) {
                        j = -9223372036854775807L;
                        this.b.a(j4, this.p ? 1 : 0, ((int) (this.i - this.n)) - i17, i17, null);
                    }
                    if (this.j) {
                        this.n = this.i - i17;
                        j2 = this.m;
                        if (j2 == j) {
                        }
                        this.o = j2;
                        z2 = false;
                        this.p = false;
                        this.m = j;
                        z3 = true;
                        this.j = true;
                        this.q = i8 != 0 ? z3 : z2;
                    }
                } else {
                    j = -9223372036854775807L;
                    if (this.j || this.q) {
                        this.n = this.i - i17;
                        j2 = this.m;
                        if (j2 == j) {
                            long j5 = this.o;
                            j2 = j5 != j ? j5 + this.l : j;
                        }
                        this.o = j2;
                        z2 = false;
                        this.p = false;
                        this.m = j;
                        z3 = true;
                        this.j = true;
                    } else {
                        z3 = true;
                        z2 = false;
                    }
                    this.q = i8 != 0 ? z3 : z2;
                }
            } else if (i8 == 184) {
                this.p = z;
            }
            i5 = i7;
            i6 = i;
        }
        if (!this.k) {
            b83Var.b(bArr, i5, i6);
        }
        if (as5Var != null) {
            as5Var.a(bArr, i5, i6);
        }
    }

    @Override // defpackage.jd2
    public final void d() {
        oz.c0(this.g);
        b83 b83Var = this.h;
        b83Var.c = false;
        b83Var.a = 0;
        b83Var.b = 0;
        as5 as5Var = this.f;
        if (as5Var != null) {
            as5Var.c();
        }
        this.i = 0L;
        this.j = false;
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override // defpackage.jd2
    public final void e(boolean z) {
        this.b.getClass();
        if (z) {
            boolean z2 = this.p;
            this.b.a(this.o, z2 ? 1 : 0, (int) (this.i - this.n), 0, null);
        }
    }

    @Override // defpackage.jd2
    public final void f(int i, long j) {
        this.m = j;
    }

    @Override // defpackage.jd2
    public final void g(fn2 fn2Var, pg9 pg9Var) {
        pg9Var.a();
        pg9Var.b();
        this.a = pg9Var.e;
        pg9Var.b();
        this.b = fn2Var.E(pg9Var.d, 2);
        ut7 ut7Var = this.c;
        if (ut7Var != null) {
            ut7Var.b(fn2Var, pg9Var);
        }
    }
}
