package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ng9 implements dn2 {
    public final int a;
    public final List b;
    public final i86 c = new i86(0, new byte[9400]);
    public final SparseIntArray d;
    public final gv0 e;
    public final hr8 f;
    public final SparseArray g;
    public final SparseBooleanArray h;
    public final SparseBooleanArray i;
    public final d07 j;
    public sq2 k;
    public fn2 l;
    public int m;
    public boolean n;
    public boolean o;
    public boolean p;
    public int q;

    public ng9(int i, hr8 hr8Var, ta9 ta9Var, gv0 gv0Var) {
        this.e = gv0Var;
        this.a = i;
        this.f = hr8Var;
        this.b = Collections.singletonList(ta9Var);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.h = sparseBooleanArray;
        this.i = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.g = sparseArray;
        this.d = new SparseIntArray();
        this.j = new d07((byte) 1);
        this.l = fn2.o;
        this.q = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i2 = 0; i2 < size; i2++) {
            sparseArray.put(sparseArray2.keyAt(i2), (qg9) sparseArray2.valueAt(i2));
        }
        ya4 ya4Var = new ya4();
        ya4Var.Y = this;
        ya4Var.X = new bv0(4, new byte[4]);
        sparseArray.put(0, new vs7(ya4Var));
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001e, code lost:
    
        r1 = r1 + 1;
     */
    @Override // defpackage.dn2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(en2 en2Var) throws EOFException, InterruptedIOException {
        byte[] bArr = this.c.a;
        aw1 aw1Var = (aw1) en2Var;
        aw1Var.l(bArr, 0, 940, false);
        int i = 0;
        while (i < 188) {
            for (int i2 = 0; i2 < 5; i2++) {
                if (bArr[(i2 * 188) + i] != 71) {
                    break;
                }
            }
            aw1Var.k(i, false);
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    @Override // defpackage.dn2
    public final int c(en2 en2Var, nk nkVar) {
        en2 en2Var2;
        int i;
        ?? r1;
        boolean z;
        long jN;
        long jF = en2Var.f();
        if (this.n) {
            long j = -9223372036854775807L;
            d07 d07Var = this.j;
            if (jF != -1 && !d07Var.d) {
                int i2 = this.q;
                ta9 ta9Var = d07Var.b;
                i86 i86Var = d07Var.c;
                if (i2 <= 0) {
                    d07Var.a(en2Var);
                    return 0;
                }
                if (d07Var.f) {
                    if (d07Var.h == -9223372036854775807L) {
                        d07Var.a(en2Var);
                        return 0;
                    }
                    if (d07Var.e) {
                        long j2 = d07Var.g;
                        if (j2 == -9223372036854775807L) {
                            d07Var.a(en2Var);
                            return 0;
                        }
                        d07Var.i = ta9Var.c(d07Var.h) - ta9Var.b(j2);
                        d07Var.a(en2Var);
                        return 0;
                    }
                    int iMin = (int) Math.min(112800L, en2Var.f());
                    if (en2Var.getPosition() != 0) {
                        nkVar.a = 0L;
                        return 1;
                    }
                    i86Var.K(iMin);
                    en2Var.v();
                    en2Var.z(i86Var.a, 0, iMin);
                    int i3 = i86Var.b;
                    int i4 = i86Var.c;
                    while (true) {
                        if (i3 >= i4) {
                            jN = -9223372036854775807L;
                            break;
                        }
                        if (i86Var.a[i3] == 71) {
                            jN = c0a.n(i86Var, i3, i2);
                            if (jN != -9223372036854775807L) {
                                break;
                            }
                        }
                        i3++;
                    }
                    d07Var.g = jN;
                    d07Var.e = true;
                    return 0;
                }
                long jF2 = en2Var.f();
                int iMin2 = (int) Math.min(112800L, jF2);
                long j3 = jF2 - iMin2;
                if (en2Var.getPosition() != j3) {
                    nkVar.a = j3;
                    return 1;
                }
                i86Var.K(iMin2);
                en2Var.v();
                en2Var.z(i86Var.a, 0, iMin2);
                int i5 = i86Var.b;
                int i6 = i86Var.c;
                int i7 = i6 - 188;
                while (true) {
                    if (i7 < i5) {
                        break;
                    }
                    byte[] bArr = i86Var.a;
                    int i8 = -4;
                    int i9 = 0;
                    while (true) {
                        if (i8 > 4) {
                            break;
                        }
                        int i10 = (i8 * 188) + i7;
                        if (i10 < i5 || i10 >= i6 || bArr[i10] != 71) {
                            i9 = 0;
                        } else {
                            i9++;
                            if (i9 == 5) {
                                long jN2 = c0a.n(i86Var, i7, i2);
                                if (jN2 != -9223372036854775807L) {
                                    j = jN2;
                                    break;
                                }
                            }
                        }
                        i8++;
                    }
                    i7--;
                }
                d07Var.h = j;
                d07Var.f = true;
                return 0;
            }
            if (this.o) {
                i = 1;
                z = false;
            } else {
                this.o = true;
                long j4 = d07Var.i;
                if (j4 != -9223372036854775807L) {
                    i = 1;
                    z = false;
                    sq2 sq2Var = new sq2(new n69((byte) 27), new yy2(this.q, d07Var.b), j4, j4 + 1, 0L, jF, 188L, 940);
                    this.k = sq2Var;
                    this.l.H(sq2Var.a);
                } else {
                    z = false;
                    i = 1;
                    this.l.H(new h70(j4));
                }
            }
            if (this.p) {
                this.p = z;
                d(0L, 0L);
                if (en2Var.getPosition() != 0) {
                    nkVar.a = 0L;
                    return i;
                }
            }
            sq2 sq2Var2 = this.k;
            if (sq2Var2 != null && sq2Var2.c != null) {
                return sq2Var2.a(en2Var, nkVar);
            }
            en2Var2 = en2Var;
            r1 = z;
        } else {
            en2Var2 = en2Var;
            i = 1;
            r1 = 0;
        }
        i86 i86Var2 = this.c;
        byte[] bArr2 = i86Var2.a;
        if (9400 - i86Var2.b < 188) {
            int iA = i86Var2.a();
            if (iA > 0) {
                System.arraycopy(bArr2, i86Var2.b, bArr2, r1, iA);
            }
            i86Var2.L(iA, bArr2);
        }
        while (true) {
            int iA2 = i86Var2.a();
            SparseArray sparseArray = this.g;
            if (iA2 >= 188) {
                int i11 = i86Var2.b;
                int i12 = i86Var2.c;
                byte[] bArr3 = i86Var2.a;
                while (i11 < i12 && bArr3[i11] != 71) {
                    i11++;
                }
                i86Var2.N(i11);
                int i13 = i11 + 188;
                int i14 = i86Var2.c;
                if (i13 > i14) {
                    return r1;
                }
                int iM = i86Var2.m();
                if ((8388608 & iM) != 0) {
                    i86Var2.N(i13);
                    return r1;
                }
                int i15 = (4194304 & iM) != 0 ? 1 : r1;
                int i16 = (2096896 & iM) >> 8;
                boolean z2 = (iM & 32) != 0 ? true : r1;
                qg9 qg9Var = (iM & 16) != 0 ? (qg9) sparseArray.get(i16) : null;
                if (qg9Var == null) {
                    i86Var2.N(i13);
                    return r1;
                }
                int i17 = iM & 15;
                SparseIntArray sparseIntArray = this.d;
                int i18 = sparseIntArray.get(i16, i17 - 1);
                sparseIntArray.put(i16, i17);
                if (i18 == i17) {
                    i86Var2.N(i13);
                    return r1;
                }
                if (i17 != ((i18 + 1) & 15)) {
                    qg9Var.d();
                }
                if (z2) {
                    int iA3 = i86Var2.A();
                    i15 |= (i86Var2.A() & 64) != 0 ? 2 : r1;
                    i86Var2.O(iA3 - 1);
                }
                boolean z3 = this.n;
                if (z3 || !this.i.get(i16, r1)) {
                    i86Var2.M(i13);
                    qg9Var.a(i15, i86Var2);
                    i86Var2.M(i14);
                }
                if (!z3 && this.n && jF != -1) {
                    this.p = true;
                }
                i86Var2.N(i13);
                return r1;
            }
            int i19 = i86Var2.c;
            int i20 = en2Var2.read(bArr2, i19, 9400 - i19);
            if (i20 == -1) {
                int i21 = r1;
                while (i21 < sparseArray.size()) {
                    qg9 qg9Var2 = (qg9) sparseArray.valueAt(i21);
                    if (qg9Var2 instanceof nc6) {
                        nc6 nc6Var = (nc6) qg9Var2;
                        if (nc6Var.c == 3 && nc6Var.j == -1) {
                            nc6Var.a(i, new i86());
                        }
                    }
                    i21++;
                    i = 1;
                }
                return -1;
            }
            i86Var2.M(i19 + i20);
            i = 1;
        }
    }

    @Override // defpackage.dn2
    public final void d(long j, long j2) {
        sq2 sq2Var;
        long j3;
        SparseArray sparseArray = this.g;
        List list = this.b;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ta9 ta9Var = (ta9) list.get(i);
            synchronized (ta9Var) {
                j3 = ta9Var.b;
            }
            boolean z = j3 == -9223372036854775807L;
            if (!z) {
                long jD = ta9Var.d();
                z = (jD == -9223372036854775807L || jD == 0 || jD == j2) ? false : true;
            }
            if (z) {
                ta9Var.e(j2);
            }
        }
        if (j2 != 0 && (sq2Var = this.k) != null) {
            sq2Var.d(j2);
        }
        this.c.K(0);
        this.d.clear();
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            ((qg9) sparseArray.valueAt(i2)).d();
        }
    }

    @Override // defpackage.dn2
    public final void f(fn2 fn2Var) {
        if ((this.a & 1) == 0) {
            fn2Var = new eq2(fn2Var, this.f);
        }
        this.l = fn2Var;
    }

    @Override // defpackage.dn2
    public final void a() {
    }
}
