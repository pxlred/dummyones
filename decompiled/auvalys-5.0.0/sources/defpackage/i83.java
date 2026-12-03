package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class i83 implements jd2 {
    public final ut7 a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public vc9 j;
    public h83 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final as5 d = new as5(7);
    public final as5 e = new as5(8);
    public final as5 f = new as5(6);
    public long m = -9223372036854775807L;
    public final i86 o = new i86();

    public i83(ut7 ut7Var, boolean z, boolean z2) {
        this.a = ut7Var;
        this.b = z;
        this.c = z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x023d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(int i, int i2, long j, long j2) {
        boolean z;
        boolean z2;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z3;
        o80 o80Var = this.a.d;
        if (!this.l || this.k.c) {
            as5 as5Var = this.d;
            as5Var.b(i2);
            as5 as5Var2 = this.e;
            as5Var2.b(i2);
            boolean z4 = this.l;
            boolean z5 = as5Var.c;
            if (z4) {
                if (z5) {
                    is5 is5VarF0 = oz.F0(as5Var.d, 3, as5Var.e);
                    o80Var.f(is5VarF0.s);
                    this.k.d.append(is5VarF0.d, is5VarF0);
                    as5Var.c();
                } else if (as5Var2.c) {
                    j86 j86Var = new j86(as5Var2.d, 4, as5Var2.e);
                    int iF = j86Var.f();
                    int iF2 = j86Var.f();
                    j86Var.i();
                    this.k.e.append(iF, new hs5(iF, iF2, j86Var.d()));
                    as5Var2.c();
                }
            } else if (z5 && as5Var2.c) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Arrays.copyOf(as5Var.d, as5Var.e));
                arrayList.add(Arrays.copyOf(as5Var2.d, as5Var2.e));
                is5 is5VarF02 = oz.F0(as5Var.d, 3, as5Var.e);
                int i7 = is5VarF02.s;
                j86 j86Var2 = new j86(as5Var2.d, 4, as5Var2.e);
                int iF3 = j86Var2.f();
                int iF4 = j86Var2.f();
                j86Var2.i();
                hs5 hs5Var = new hs5(iF3, iF4, j86Var2.d());
                int i8 = is5VarF02.a;
                int i9 = is5VarF02.b;
                int i10 = is5VarF02.c;
                byte[] bArr = a71.a;
                String str = String.format("avc1.%02X%02X%02X", Integer.valueOf(i8), Integer.valueOf(i9), Integer.valueOf(i10));
                vc9 vc9Var = this.j;
                ix2 ix2Var = new ix2();
                ix2Var.a = this.i;
                ix2Var.m = tj5.k("video/mp2t");
                ix2Var.n = tj5.k("video/avc");
                ix2Var.j = str;
                ix2Var.u = is5VarF02.e;
                ix2Var.v = is5VarF02.f;
                ix2Var.D = new v81(is5VarF02.p, is5VarF02.q, is5VarF02.r, null, is5VarF02.h + 8, is5VarF02.i + 8);
                ix2Var.A = is5VarF02.g;
                ix2Var.q = arrayList;
                ix2Var.p = i7;
                fo0.v(ix2Var, vc9Var);
                this.l = true;
                o80Var.f(i7);
                this.k.d.append(is5VarF02.d, is5VarF02);
                this.k.e.append(iF3, hs5Var);
                as5Var.c();
                as5Var2.c();
            }
        }
        as5 as5Var3 = this.f;
        if (as5Var3.b(i2)) {
            int iQ0 = oz.Q0(as5Var3.e, as5Var3.d);
            byte[] bArr2 = as5Var3.d;
            i86 i86Var = this.o;
            i86Var.L(iQ0, bArr2);
            i86Var.N(4);
            o80Var.a(j2, i86Var);
        }
        h83 h83Var = this.k;
        boolean z6 = this.l;
        if (h83Var.i == 9) {
            if (z6 && h83Var.o) {
                long j3 = h83Var.j;
                int i11 = i + ((int) (j - j3));
                long j4 = h83Var.q;
                if (j4 != -9223372036854775807L) {
                    long j5 = h83Var.p;
                    if (j3 != j5) {
                        h83Var.a.a(j4, h83Var.r ? 1 : 0, (int) (j3 - j5), i11, null);
                    }
                }
            }
            h83Var.p = h83Var.j;
            h83Var.q = h83Var.l;
            h83Var.r = false;
            h83Var.o = true;
        } else if (h83Var.c) {
            g83 g83Var = h83Var.n;
            g83 g83Var2 = h83Var.m;
            if (g83Var.a) {
                if (g83Var2.a) {
                    is5 is5Var = g83Var.c;
                    is5Var.getClass();
                    is5 is5Var2 = g83Var2.c;
                    is5Var2.getClass();
                    int i12 = is5Var2.m;
                    if (g83Var.f != g83Var2.f || g83Var.g != g83Var2.g || g83Var.h != g83Var2.h || ((g83Var.i && g83Var2.i && g83Var.j != g83Var2.j) || (((i4 = g83Var.d) != (i5 = g83Var2.d) && (i4 == 0 || i5 == 0)) || (((i6 = is5Var.m) == 0 && i12 == 0 && (g83Var.m != g83Var2.m || g83Var.n != g83Var2.n)) || ((i6 == 1 && i12 == 1 && (g83Var.o != g83Var2.o || g83Var.p != g83Var2.p)) || (z3 = g83Var.k) != g83Var2.k || (z3 && g83Var.l != g83Var2.l)))))) {
                    }
                }
            }
        }
        if (h83Var.b) {
            g83 g83Var3 = h83Var.n;
            z = g83Var3.b && ((i3 = g83Var3.e) == 7 || i3 == 2);
        } else {
            z = h83Var.s;
        }
        boolean z7 = h83Var.r;
        int i13 = h83Var.i;
        if (i13 == 5) {
            z2 = true;
        } else if (z) {
            z2 = true;
            if (i13 != 1) {
                z2 = false;
            }
        }
        boolean z8 = z7 | z2;
        h83Var.r = z8;
        h83Var.i = 24;
        if (z8) {
            this.n = false;
        }
    }

    @Override // defpackage.jd2
    public final void b(i86 i86Var) {
        int i;
        this.j.getClass();
        String str = ao9.a;
        int i2 = i86Var.b;
        int i3 = i86Var.c;
        byte[] bArr = i86Var.a;
        this.g += i86Var.a();
        this.j.e(i86Var.a(), i86Var);
        while (true) {
            int iI0 = oz.i0(bArr, i2, i3, this.h);
            if (iI0 == i3) {
                c(bArr, i2, i3);
                return;
            }
            int i4 = bArr[iI0 + 3] & 31;
            if (iI0 <= 0 || bArr[iI0 - 1] != 0) {
                i = 3;
            } else {
                iI0--;
                i = 4;
            }
            int i5 = iI0;
            int i6 = i;
            int i7 = i5 - i2;
            if (i7 > 0) {
                c(bArr, i2, i5);
            }
            int i8 = i3 - i5;
            long j = this.g - i8;
            a(i8, i7 < 0 ? -i7 : 0, j, this.m);
            h(j, this.m, i4);
            i2 = i5 + i6;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0139  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(byte[] bArr, int i, int i2) {
        boolean zD;
        boolean zD2;
        boolean z;
        boolean z2;
        int iF;
        int i3;
        int iE;
        int i4;
        int iG;
        int iG2;
        if (!this.l || this.k.c) {
            this.d.a(bArr, i, i2);
            this.e.a(bArr, i, i2);
        }
        this.f.a(bArr, i, i2);
        h83 h83Var = this.k;
        SparseArray sparseArray = h83Var.e;
        j86 j86Var = h83Var.f;
        if (h83Var.k) {
            int i5 = i2 - i;
            byte[] bArrCopyOf = h83Var.g;
            int length = bArrCopyOf.length;
            int i6 = h83Var.h + i5;
            if (length < i6) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i6 * 2);
                h83Var.g = bArrCopyOf;
            }
            System.arraycopy(bArr, i, bArrCopyOf, h83Var.h, i5);
            int i7 = h83Var.h + i5;
            h83Var.h = i7;
            j86Var.e = h83Var.g;
            j86Var.b = 0;
            j86Var.c = 0;
            j86Var.a = i7;
            j86Var.d = 0;
            j86Var.a();
            if (j86Var.b(8)) {
                j86Var.i();
                int iE2 = j86Var.e(2);
                j86Var.j(5);
                if (j86Var.c()) {
                    j86Var.f();
                    if (j86Var.c()) {
                        int iF2 = j86Var.f();
                        if (!h83Var.c) {
                            h83Var.k = false;
                            g83 g83Var = h83Var.n;
                            g83Var.e = iF2;
                            g83Var.b = true;
                            return;
                        }
                        if (j86Var.c()) {
                            int iF3 = j86Var.f();
                            if (sparseArray.indexOfKey(iF3) < 0) {
                                h83Var.k = false;
                                return;
                            }
                            hs5 hs5Var = (hs5) sparseArray.get(iF3);
                            SparseArray sparseArray2 = h83Var.d;
                            int i8 = hs5Var.a;
                            boolean z3 = hs5Var.b;
                            is5 is5Var = (is5) sparseArray2.get(i8);
                            boolean z4 = is5Var.j;
                            int i9 = is5Var.n;
                            int i10 = is5Var.l;
                            if (z4) {
                                if (!j86Var.b(2)) {
                                    return;
                                } else {
                                    j86Var.j(2);
                                }
                            }
                            if (j86Var.b(i10)) {
                                int iE3 = j86Var.e(i10);
                                if (is5Var.k) {
                                    zD = false;
                                    zD2 = false;
                                } else {
                                    if (!j86Var.b(1)) {
                                        return;
                                    }
                                    zD = j86Var.d();
                                    if (zD) {
                                        if (j86Var.b(1)) {
                                            zD2 = j86Var.d();
                                            z = true;
                                            z2 = h83Var.i != 5;
                                            if (z2) {
                                                iF = 0;
                                            } else if (!j86Var.c()) {
                                                return;
                                            } else {
                                                iF = j86Var.f();
                                            }
                                            i3 = is5Var.m;
                                            if (i3 != 0) {
                                                if (!j86Var.b(i9)) {
                                                    return;
                                                }
                                                iE = j86Var.e(i9);
                                                if (z3 && !zD) {
                                                    if (j86Var.c()) {
                                                        iG2 = j86Var.g();
                                                        i4 = 0;
                                                        iG = 0;
                                                        g83 g83Var2 = h83Var.n;
                                                        g83Var2.c = is5Var;
                                                        g83Var2.d = iE2;
                                                        g83Var2.e = iF2;
                                                        g83Var2.f = iE3;
                                                        g83Var2.g = iF3;
                                                        g83Var2.h = zD;
                                                        g83Var2.i = z;
                                                        g83Var2.j = zD2;
                                                        g83Var2.k = z2;
                                                        g83Var2.l = iF;
                                                        g83Var2.m = iE;
                                                        g83Var2.n = iG2;
                                                        g83Var2.o = i4;
                                                        g83Var2.p = iG;
                                                        g83Var2.a = true;
                                                        g83Var2.b = true;
                                                        h83Var.k = false;
                                                    }
                                                    return;
                                                }
                                            } else {
                                                if (i3 == 1 && !is5Var.o) {
                                                    if (j86Var.c()) {
                                                        int iG3 = j86Var.g();
                                                        if (!z3 || zD) {
                                                            i4 = iG3;
                                                            iE = 0;
                                                            iG2 = 0;
                                                            iG = 0;
                                                            g83 g83Var22 = h83Var.n;
                                                            g83Var22.c = is5Var;
                                                            g83Var22.d = iE2;
                                                            g83Var22.e = iF2;
                                                            g83Var22.f = iE3;
                                                            g83Var22.g = iF3;
                                                            g83Var22.h = zD;
                                                            g83Var22.i = z;
                                                            g83Var22.j = zD2;
                                                            g83Var22.k = z2;
                                                            g83Var22.l = iF;
                                                            g83Var22.m = iE;
                                                            g83Var22.n = iG2;
                                                            g83Var22.o = i4;
                                                            g83Var22.p = iG;
                                                            g83Var22.a = true;
                                                            g83Var22.b = true;
                                                            h83Var.k = false;
                                                        }
                                                        if (j86Var.c()) {
                                                            iG = j86Var.g();
                                                            iG2 = 0;
                                                            i4 = iG3;
                                                            iE = 0;
                                                            g83 g83Var222 = h83Var.n;
                                                            g83Var222.c = is5Var;
                                                            g83Var222.d = iE2;
                                                            g83Var222.e = iF2;
                                                            g83Var222.f = iE3;
                                                            g83Var222.g = iF3;
                                                            g83Var222.h = zD;
                                                            g83Var222.i = z;
                                                            g83Var222.j = zD2;
                                                            g83Var222.k = z2;
                                                            g83Var222.l = iF;
                                                            g83Var222.m = iE;
                                                            g83Var222.n = iG2;
                                                            g83Var222.o = i4;
                                                            g83Var222.p = iG;
                                                            g83Var222.a = true;
                                                            g83Var222.b = true;
                                                            h83Var.k = false;
                                                        }
                                                        return;
                                                    }
                                                    return;
                                                }
                                                iE = 0;
                                            }
                                            i4 = 0;
                                            iG2 = 0;
                                            iG = 0;
                                            g83 g83Var2222 = h83Var.n;
                                            g83Var2222.c = is5Var;
                                            g83Var2222.d = iE2;
                                            g83Var2222.e = iF2;
                                            g83Var2222.f = iE3;
                                            g83Var2222.g = iF3;
                                            g83Var2222.h = zD;
                                            g83Var2222.i = z;
                                            g83Var2222.j = zD2;
                                            g83Var2222.k = z2;
                                            g83Var2222.l = iF;
                                            g83Var2222.m = iE;
                                            g83Var2222.n = iG2;
                                            g83Var2222.o = i4;
                                            g83Var2222.p = iG;
                                            g83Var2222.a = true;
                                            g83Var2222.b = true;
                                            h83Var.k = false;
                                        }
                                        return;
                                    }
                                    zD2 = false;
                                }
                                z = zD2;
                                if (h83Var.i != 5) {
                                }
                                if (z2) {
                                }
                                i3 = is5Var.m;
                                if (i3 != 0) {
                                }
                                i4 = 0;
                                iG2 = 0;
                                iG = 0;
                                g83 g83Var22222 = h83Var.n;
                                g83Var22222.c = is5Var;
                                g83Var22222.d = iE2;
                                g83Var22222.e = iF2;
                                g83Var22222.f = iE3;
                                g83Var22222.g = iF3;
                                g83Var22222.h = zD;
                                g83Var22222.i = z;
                                g83Var22222.j = zD2;
                                g83Var22222.k = z2;
                                g83Var22222.l = iF;
                                g83Var22222.m = iE;
                                g83Var22222.n = iG2;
                                g83Var22222.o = i4;
                                g83Var22222.p = iG;
                                g83Var22222.a = true;
                                g83Var22222.b = true;
                                h83Var.k = false;
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // defpackage.jd2
    public final void d() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        oz.c0(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.b(0);
        h83 h83Var = this.k;
        if (h83Var != null) {
            h83Var.k = false;
            h83Var.o = false;
            g83 g83Var = h83Var.n;
            g83Var.b = false;
            g83Var.a = false;
        }
    }

    @Override // defpackage.jd2
    public final void e(boolean z) {
        this.j.getClass();
        String str = ao9.a;
        if (z) {
            this.a.d.b(0);
            a(0, 0, this.g, this.m);
            h(this.g, this.m, 9);
            a(0, 0, this.g, this.m);
        }
    }

    @Override // defpackage.jd2
    public final void f(int i, long j) {
        this.m = j;
        this.n = ((i & 2) != 0) | this.n;
    }

    @Override // defpackage.jd2
    public final void g(fn2 fn2Var, pg9 pg9Var) {
        pg9Var.a();
        pg9Var.b();
        this.i = pg9Var.e;
        pg9Var.b();
        vc9 vc9VarE = fn2Var.E(pg9Var.d, 2);
        this.j = vc9VarE;
        this.k = new h83(vc9VarE, this.b, this.c);
        this.a.b(fn2Var, pg9Var);
    }

    public final void h(long j, long j2, int i) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        h83 h83Var = this.k;
        boolean z = this.n;
        h83Var.i = i;
        h83Var.l = j2;
        h83Var.j = j;
        h83Var.s = z;
        if (!h83Var.b || i != 1) {
            if (!h83Var.c) {
                return;
            }
            if (i != 5 && i != 1 && i != 2) {
                return;
            }
        }
        g83 g83Var = h83Var.m;
        h83Var.m = h83Var.n;
        h83Var.n = g83Var;
        g83Var.b = false;
        g83Var.a = false;
        h83Var.h = 0;
        h83Var.k = true;
    }
}
