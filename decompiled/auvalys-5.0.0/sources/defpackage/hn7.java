package defpackage;

import android.util.SparseArray;
import java.io.EOFException;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hn7 implements vc9 {
    public jx2 B;
    public boolean D;
    public final mk2 a;
    public final ia2 d;
    public final ea2 e;
    public lz6 f;
    public jx2 g;
    public ba2 h;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean y;
    public final s41 b = new s41();
    public int i = 1000;
    public long[] j = new long[1000];
    public long[] k = new long[1000];
    public long[] n = new long[1000];
    public int[] m = new int[1000];
    public int[] l = new int[1000];
    public uc9[] o = new uc9[1000];
    public final yy2 c = new yy2(new w57((byte) 5));
    public long t = Long.MIN_VALUE;
    public long v = Long.MIN_VALUE;
    public long w = Long.MIN_VALUE;
    public boolean A = true;
    public boolean z = true;
    public boolean C = true;
    public long u = Long.MIN_VALUE;
    public int x = -1;

    public hn7(be beVar, ia2 ia2Var, ea2 ea2Var) {
        this.d = ia2Var;
        this.e = ea2Var;
        this.a = new mk2(beVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00dc A[Catch: all -> 0x0063, TryCatch #0 {all -> 0x0063, blocks: (B:23:0x0045, B:25:0x0049, B:29:0x005f, B:32:0x0066, B:36:0x006e, B:38:0x0081, B:42:0x0089, B:43:0x0090, B:48:0x00c1, B:67:0x0137, B:69:0x0140, B:50:0x00dc, B:52:0x00fd, B:56:0x0106, B:57:0x010b, B:59:0x0111, B:63:0x011f, B:65:0x0124, B:66:0x0134), top: B:74:0x0045 }] */
    @Override // defpackage.vc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, int i, int i2, int i3, uc9 uc9Var) {
        int i4 = i & 1;
        boolean z = i4 != 0;
        if (this.z) {
            if (!z) {
                return;
            } else {
                this.z = false;
            }
        }
        if (this.C) {
            if (j < this.t) {
                return;
            }
            if (i4 == 0) {
                if (!this.D) {
                    r55.p0("SampleQueue", "Overriding unexpected non-sync sample for format: " + this.B);
                    this.D = true;
                }
                i |= 1;
            }
        }
        long j2 = (this.a.b - i2) - i3;
        synchronized (this) {
            try {
                int i5 = this.p;
                if (i5 > 0) {
                    int iL = l(i5 - 1);
                    w02.A(this.k[iL] + ((long) this.l[iL]) <= j2);
                }
                this.y = (536870912 & i) != 0;
                this.w = Math.max(this.w, j);
                long j3 = this.u;
                if (j3 != Long.MIN_VALUE && this.x == -1 && j >= j3) {
                    this.x = this.q + this.p;
                }
                int iL2 = l(this.p);
                this.n[iL2] = j;
                this.k[iL2] = j2;
                this.l[iL2] = i2;
                this.m[iL2] = i;
                this.o[iL2] = uc9Var;
                this.j[iL2] = 0;
                if (!(((SparseArray) this.c.Z).size() == 0)) {
                    SparseArray sparseArray = (SparseArray) this.c.Z;
                    if (!((gn7) sparseArray.valueAt(sparseArray.size() - 1)).a.equals(this.B)) {
                        jx2 jx2Var = this.B;
                        jx2Var.getClass();
                        ha2 ha2VarE = this.d.e(this.e, jx2Var);
                        yy2 yy2Var = this.c;
                        int i6 = this.q + this.p;
                        gn7 gn7Var = new gn7(jx2Var, ha2VarE);
                        SparseArray sparseArray2 = (SparseArray) yy2Var.Z;
                        if (yy2Var.Y == -1) {
                            w02.L(sparseArray2.size() == 0);
                            yy2Var.Y = 0;
                        }
                        if (sparseArray2.size() > 0) {
                            int iKeyAt = sparseArray2.keyAt(sparseArray2.size() - 1);
                            w02.A(i6 >= iKeyAt);
                            if (iKeyAt == i6) {
                                ((w57) yy2Var.h0).accept(sparseArray2.valueAt(sparseArray2.size() - 1));
                            }
                        }
                        sparseArray2.append(i6, gn7Var);
                    }
                }
                int i7 = this.p + 1;
                this.p = i7;
                int i8 = this.i;
                if (i7 == i8) {
                    int i9 = i8 + 1000;
                    long[] jArr = new long[i9];
                    long[] jArr2 = new long[i9];
                    long[] jArr3 = new long[i9];
                    int[] iArr = new int[i9];
                    int[] iArr2 = new int[i9];
                    uc9[] uc9VarArr = new uc9[i9];
                    int i10 = this.r;
                    int i11 = i8 - i10;
                    System.arraycopy(this.k, i10, jArr2, 0, i11);
                    System.arraycopy(this.n, this.r, jArr3, 0, i11);
                    System.arraycopy(this.m, this.r, iArr, 0, i11);
                    System.arraycopy(this.l, this.r, iArr2, 0, i11);
                    System.arraycopy(this.o, this.r, uc9VarArr, 0, i11);
                    System.arraycopy(this.j, this.r, jArr, 0, i11);
                    int i12 = this.r;
                    System.arraycopy(this.k, 0, jArr2, i11, i12);
                    System.arraycopy(this.n, 0, jArr3, i11, i12);
                    System.arraycopy(this.m, 0, iArr, i11, i12);
                    System.arraycopy(this.l, 0, iArr2, i11, i12);
                    System.arraycopy(this.o, 0, uc9VarArr, i11, i12);
                    System.arraycopy(this.j, 0, jArr, i11, i12);
                    this.k = jArr2;
                    this.n = jArr3;
                    this.m = iArr;
                    this.l = iArr2;
                    this.o = uc9VarArr;
                    this.j = jArr;
                    this.r = 0;
                    this.i = i9;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.vc9
    public final void b(i86 i86Var, int i, int i2) {
        while (i > 0) {
            mk2 mk2Var = this.a;
            int iC = mk2Var.c(i);
            ie0 ie0Var = (ie0) mk2Var.g;
            ae aeVar = (ae) ie0Var.Z;
            i86Var.k(aeVar.a, ((int) (mk2Var.b - ie0Var.X)) + aeVar.b, iC);
            i -= iC;
            long j = mk2Var.b + iC;
            mk2Var.b = j;
            ie0 ie0Var2 = (ie0) mk2Var.g;
            if (j == ie0Var2.Y) {
                mk2Var.g = (ie0) ie0Var2.h0;
            }
        }
    }

    @Override // defpackage.vc9
    public final int f(wr1 wr1Var, int i, boolean z) throws EOFException {
        mk2 mk2Var = this.a;
        int iC = mk2Var.c(i);
        ie0 ie0Var = (ie0) mk2Var.g;
        ae aeVar = (ae) ie0Var.Z;
        int i2 = wr1Var.read(aeVar.a, ((int) (mk2Var.b - ie0Var.X)) + aeVar.b, iC);
        if (i2 == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        long j = mk2Var.b + i2;
        mk2Var.b = j;
        ie0 ie0Var2 = (ie0) mk2Var.g;
        if (j == ie0Var2.Y) {
            mk2Var.g = (ie0) ie0Var2.h0;
        }
        return i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0051 A[Catch: all -> 0x004f, TryCatch #0 {all -> 0x004f, blocks: (B:4:0x0002, B:8:0x000e, B:13:0x0020, B:15:0x0039, B:19:0x0053, B:21:0x005f, B:25:0x0068, B:18:0x0051), top: B:35:0x0002 }] */
    @Override // defpackage.vc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(jx2 jx2Var) {
        boolean z;
        synchronized (this) {
            z = false;
            try {
                this.A = false;
                if (!Objects.equals(jx2Var, this.B)) {
                    if (!(((SparseArray) this.c.Z).size() == 0)) {
                        SparseArray sparseArray = (SparseArray) this.c.Z;
                        if (((gn7) sparseArray.valueAt(sparseArray.size() - 1)).a.equals(jx2Var)) {
                            SparseArray sparseArray2 = (SparseArray) this.c.Z;
                            jx2Var = ((gn7) sparseArray2.valueAt(sparseArray2.size() - 1)).a;
                            this.B = jx2Var;
                        } else {
                            this.B = jx2Var;
                        }
                        boolean z2 = this.C;
                        String str = jx2Var.o;
                        this.C = (tj5.f(str) == 1 && tj5.a(str, jx2Var.k)) & z2;
                        this.D = false;
                        z = true;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        lz6 lz6Var = this.f;
        if (lz6Var == null || !z) {
            return;
        }
        lz6Var.v0.post(lz6Var.t0);
    }

    public final long h(int i) {
        long j = this.v;
        int i2 = 0;
        long jMax = Long.MIN_VALUE;
        if (i != 0) {
            int iL = l(i - 1);
            for (int i3 = 0; i3 < i; i3++) {
                jMax = Math.max(jMax, this.n[iL]);
                if ((this.m[iL] & 1) != 0) {
                    break;
                }
                iL--;
                if (iL == -1) {
                    iL = this.i - 1;
                }
            }
        }
        this.v = Math.max(j, jMax);
        this.p -= i;
        int i4 = this.q + i;
        this.q = i4;
        int i5 = this.r + i;
        this.r = i5;
        int i6 = this.i;
        if (i5 >= i6) {
            this.r = i5 - i6;
        }
        int i7 = this.s - i;
        this.s = i7;
        if (i7 < 0) {
            this.s = 0;
        }
        yy2 yy2Var = this.c;
        SparseArray sparseArray = (SparseArray) yy2Var.Z;
        while (i2 < sparseArray.size() - 1) {
            int i8 = i2 + 1;
            if (i4 < sparseArray.keyAt(i8)) {
                break;
            }
            ((w57) yy2Var.h0).accept(sparseArray.valueAt(i2));
            sparseArray.removeAt(i2);
            int i9 = yy2Var.Y;
            if (i9 > 0) {
                yy2Var.Y = i9 - 1;
            }
            i2 = i8;
        }
        if (this.p != 0) {
            return this.k[this.r];
        }
        int i10 = this.r;
        if (i10 == 0) {
            i10 = this.i;
        }
        return this.k[i10 - 1] + this.l[r11];
    }

    public final void i() {
        long jH;
        mk2 mk2Var = this.a;
        synchronized (this) {
            int i = this.p;
            jH = i == 0 ? -1L : h(i);
        }
        mk2Var.b(jH);
    }

    public final int j(int i, int i2, long j, boolean z) {
        for (int i3 = 0; i3 < i2; i3++) {
            if (this.n[i] >= j) {
                return i3;
            }
            i++;
            if (i == this.i) {
                i = 0;
            }
        }
        if (z) {
            return i2;
        }
        return -1;
    }

    public final int k(int i, int i2, long j, boolean z) {
        int i3 = -1;
        for (int i4 = 0; i4 < i2; i4++) {
            long j2 = this.n[i];
            if (j2 > j) {
                break;
            }
            if (!z || (this.m[i] & 1) != 0) {
                if (j2 == j) {
                    return i4;
                }
                i3 = i4;
            }
            i++;
            if (i == this.i) {
                i = 0;
            }
        }
        return i3;
    }

    public final int l(int i) {
        int i2 = this.r + i;
        int i3 = this.i;
        return i2 < i3 ? i2 : i2 - i3;
    }

    public final synchronized jx2 m() {
        return this.A ? null : this.B;
    }

    public final synchronized boolean n(boolean z) {
        jx2 jx2Var;
        int i = this.q;
        int i2 = this.s;
        int i3 = i + i2;
        int i4 = this.x;
        boolean z2 = true;
        if (i4 != -1 && i3 >= i4) {
            return true;
        }
        if (i2 != this.p) {
            if (((gn7) this.c.l(i3)).a != this.g) {
                return true;
            }
            return o(l(this.s));
        }
        if (!z && !this.y && ((jx2Var = this.B) == null || jx2Var == this.g)) {
            z2 = false;
        }
        return z2;
    }

    public final boolean o(int i) {
        ba2 ba2Var = this.h;
        if (ba2Var == null || ba2Var.e() == 4) {
            return true;
        }
        return (this.m[i] & 1073741824) == 0 && this.h.b();
    }

    public final void p(jx2 jx2Var, yq3 yq3Var) {
        jx2 jx2Var2 = this.g;
        boolean z = jx2Var2 == null;
        z92 z92Var = jx2Var2 == null ? null : jx2Var2.s;
        this.g = jx2Var;
        z92 z92Var2 = jx2Var.s;
        ia2 ia2Var = this.d;
        int iG = ia2Var.g(jx2Var);
        ix2 ix2VarA = jx2Var.a();
        ix2VarA.O = iG;
        yq3Var.Z = new jx2(ix2VarA);
        yq3Var.Y = this.h;
        if (z || !Objects.equals(z92Var, z92Var2)) {
            ba2 ba2Var = this.h;
            ea2 ea2Var = this.e;
            ba2 ba2VarD = ia2Var.d(ea2Var, jx2Var);
            this.h = ba2VarD;
            yq3Var.Y = ba2VarD;
            if (ba2Var != null) {
                ba2Var.c(ea2Var);
            }
        }
    }

    public final void q(boolean z) {
        mk2 mk2Var = this.a;
        be beVar = (be) mk2Var.c;
        ie0 ie0Var = (ie0) mk2Var.e;
        if (((ae) ie0Var.Z) != null) {
            beVar.a(ie0Var);
            ie0Var.Z = null;
            ie0Var.h0 = null;
        }
        ie0 ie0Var2 = (ie0) mk2Var.e;
        int i = mk2Var.a;
        w02.L(((ae) ie0Var2.Z) == null);
        ie0Var2.X = 0L;
        ie0Var2.Y = i;
        ie0 ie0Var3 = (ie0) mk2Var.e;
        mk2Var.f = ie0Var3;
        mk2Var.g = ie0Var3;
        mk2Var.b = 0L;
        beVar.h();
        this.p = 0;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.x = -1;
        this.z = true;
        this.t = Long.MIN_VALUE;
        this.v = Long.MIN_VALUE;
        this.w = Long.MIN_VALUE;
        this.y = false;
        yy2 yy2Var = this.c;
        SparseArray sparseArray = (SparseArray) yy2Var.Z;
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            ((w57) yy2Var.h0).accept(sparseArray.valueAt(i2));
        }
        yy2Var.Y = -1;
        sparseArray.clear();
        if (z) {
            this.B = null;
            this.A = true;
            this.C = true;
        }
    }

    public final synchronized boolean r(long j, boolean z) throws Throwable {
        hn7 hn7Var;
        Throwable th;
        hn7 hn7Var2;
        long j2;
        int iK;
        try {
            synchronized (this) {
                try {
                    try {
                        synchronized (this) {
                            try {
                                this.s = 0;
                                mk2 mk2Var = this.a;
                                mk2Var.f = (ie0) mk2Var.e;
                                try {
                                } catch (Throwable th2) {
                                    th = th2;
                                    hn7Var = this;
                                    th = th;
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                hn7Var = this;
                                while (true) {
                                    try {
                                        try {
                                            throw th;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            th = th;
                                            throw th;
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                    }
                                }
                            }
                        }
                        return false;
                    } catch (Throwable th6) {
                        th = th6;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    hn7Var = this;
                }
            }
            int iL = l(0);
            long j3 = this.u;
            long jMin = this.w;
            if (j3 != Long.MIN_VALUE) {
                try {
                    jMin = Math.min(jMin, j3);
                } catch (Throwable th8) {
                    th = th8;
                    hn7Var = this;
                    throw th;
                }
            }
            int i = this.s;
            int i2 = this.p;
            if (!(i != i2) || j < this.n[iL] || (j > jMin && !z)) {
                return false;
            }
            if (this.C) {
                hn7Var2 = this;
                j2 = j;
                iK = hn7Var2.j(iL, i2 - i, j2, z);
            } else {
                hn7Var2 = this;
                j2 = j;
                iK = hn7Var2.k(iL, i2 - i, j2, true);
            }
            if (iK == -1) {
                return false;
            }
            hn7Var2.t = j2;
            hn7Var2.s += iK;
            return true;
        } catch (Throwable th9) {
            th = th9;
            hn7Var = this;
            th = th;
            throw th;
        }
    }
}
