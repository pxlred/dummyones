package defpackage;

import android.util.SparseArray;
import java.io.EOFException;
import java.io.InterruptedIOException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class f07 implements dn2 {
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public sq2 i;
    public fn2 j;
    public boolean k;
    public final ta9 a = new ta9(0);
    public final i86 c = new i86(4096);
    public final SparseArray b = new SparseArray();
    public final d07 d = new d07((byte) 0);

    @Override // defpackage.dn2
    public final boolean b(en2 en2Var) throws EOFException, InterruptedIOException {
        byte[] bArr = new byte[14];
        aw1 aw1Var = (aw1) en2Var;
        aw1Var.l(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            aw1Var.a(bArr[13] & 7, false);
            aw1Var.l(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    @Override // defpackage.dn2
    public final int c(en2 en2Var, nk nkVar) {
        char c;
        int i;
        long j;
        int i2;
        ?? r4;
        ?? r5;
        long jB;
        jd2 c83Var;
        long j2;
        long j3;
        d07 d07Var = this.d;
        ta9 ta9Var = d07Var.b;
        this.j.getClass();
        long jF = en2Var.f();
        int i3 = (jF > (-1L) ? 1 : (jF == (-1L) ? 0 : -1));
        if (i3 != 0) {
            c = 3;
            if (!d07Var.d) {
                i86 i86Var = d07Var.c;
                if (!d07Var.f) {
                    long jF2 = en2Var.f();
                    int iMin = (int) Math.min(20000L, jF2);
                    long j4 = jF2 - iMin;
                    if (en2Var.getPosition() != j4) {
                        nkVar.a = j4;
                        return 1;
                    }
                    i86Var.K(iMin);
                    en2Var.v();
                    en2Var.z(i86Var.a, 0, iMin);
                    int i4 = i86Var.b;
                    int i5 = i86Var.c - 4;
                    while (true) {
                        if (i5 < i4) {
                            j3 = -9223372036854775807L;
                            break;
                        }
                        if (d07.b(i5, i86Var.a) == 442) {
                            i86Var.N(i5 + 4);
                            long jC = d07.c(i86Var);
                            if (jC != -9223372036854775807L) {
                                j3 = jC;
                                break;
                            }
                        }
                        i5--;
                    }
                    d07Var.h = j3;
                    d07Var.f = true;
                    return 0;
                }
                if (d07Var.h == -9223372036854775807L) {
                    d07Var.a(en2Var);
                    return 0;
                }
                if (d07Var.e) {
                    long j5 = d07Var.g;
                    if (j5 == -9223372036854775807L) {
                        d07Var.a(en2Var);
                        return 0;
                    }
                    d07Var.i = ta9Var.c(d07Var.h) - ta9Var.b(j5);
                    d07Var.a(en2Var);
                    return 0;
                }
                int iMin2 = (int) Math.min(20000L, en2Var.f());
                if (en2Var.getPosition() != 0) {
                    nkVar.a = 0L;
                    return 1;
                }
                i86Var.K(iMin2);
                en2Var.v();
                en2Var.z(i86Var.a, 0, iMin2);
                int i6 = i86Var.b;
                int i7 = i86Var.c;
                while (true) {
                    if (i6 >= i7 - 3) {
                        j2 = -9223372036854775807L;
                        break;
                    }
                    if (d07.b(i6, i86Var.a) == 442) {
                        i86Var.N(i6 + 4);
                        long jC2 = d07.c(i86Var);
                        if (jC2 != -9223372036854775807L) {
                            j2 = jC2;
                            break;
                        }
                    }
                    i6++;
                }
                d07Var.g = j2;
                d07Var.e = true;
                return 0;
            }
        } else {
            c = 3;
        }
        if (this.k) {
            i = i3;
            j = 0;
            i2 = 4;
            r4 = 1;
            r5 = 0;
        } else {
            this.k = true;
            long j6 = d07Var.i;
            if (j6 != -9223372036854775807L) {
                j = 0;
                i2 = 4;
                i = i3;
                r5 = 0;
                r4 = 1;
                sq2 sq2Var = new sq2(new n69((byte) 27), new ka4(ta9Var), j6, 1 + j6, 0L, jF, 188L, 1000);
                this.i = sq2Var;
                this.j.H(sq2Var.a);
            } else {
                i = i3;
                j = 0;
                i2 = 4;
                r4 = 1;
                r5 = 0;
                this.j.H(new h70(j6));
            }
        }
        sq2 sq2Var2 = this.i;
        if (sq2Var2 != null && sq2Var2.c != null) {
            return sq2Var2.a(en2Var, nkVar);
        }
        en2Var.v();
        long jM = i != 0 ? jF - en2Var.m() : -1L;
        if (jM != -1 && jM < 4) {
            return -1;
        }
        i86 i86Var2 = this.c;
        if (!en2Var.l(i86Var2.a, r5, i2, r4)) {
            return -1;
        }
        i86Var2.N(r5);
        int iM = i86Var2.m();
        if (iM == 441) {
            return -1;
        }
        if (iM == 442) {
            en2Var.z(i86Var2.a, r5, 10);
            i86Var2.N(9);
            en2Var.w((i86Var2.A() & 7) + 14);
            return r5;
        }
        if (iM == 443) {
            en2Var.z(i86Var2.a, r5, 2);
            i86Var2.N(r5);
            en2Var.w(i86Var2.H() + 6);
            return r5;
        }
        if (((iM & (-256)) >> 8) != r4) {
            en2Var.w(r4);
            return r5;
        }
        int i8 = iM & 255;
        SparseArray sparseArray = this.b;
        e07 e07Var = (e07) sparseArray.get(i8);
        if (!this.e) {
            if (e07Var == null) {
                if (i8 == 189) {
                    c83Var = new q3("video/mp2p");
                    this.f = r4;
                    this.h = en2Var.getPosition();
                } else if ((iM & 224) == 192) {
                    c83Var = new eo5(null, r5, "video/mp2p");
                    this.f = r4;
                    this.h = en2Var.getPosition();
                } else if ((iM & 240) == 224) {
                    c83Var = new c83(null, "video/mp2p");
                    this.g = r4;
                    this.h = en2Var.getPosition();
                } else {
                    c83Var = null;
                }
                if (c83Var != null) {
                    c83Var.g(this.j, new pg9(i8, 256));
                    e07Var = new e07(c83Var, this.a);
                    sparseArray.put(i8, e07Var);
                }
            }
            if (en2Var.getPosition() > ((this.f && this.g) ? this.h + 8192 : 1048576L)) {
                this.e = r4;
                this.j.r();
            }
        }
        en2Var.z(i86Var2.a, r5, 2);
        i86Var2.N(r5);
        int iH = i86Var2.H() + 6;
        if (e07Var == null) {
            en2Var.w(iH);
            return r5;
        }
        i86Var2.K(iH);
        en2Var.readFully(i86Var2.a, r5, iH);
        i86Var2.N(6);
        jd2 jd2Var = e07Var.a;
        bv0 bv0Var = e07Var.c;
        i86Var2.k(bv0Var.b, r5, 3);
        bv0Var.m(r5);
        bv0Var.o(8);
        e07Var.d = bv0Var.f();
        e07Var.e = bv0Var.f();
        bv0Var.o(6);
        i86Var2.k(bv0Var.b, r5, bv0Var.g(8));
        bv0Var.m(r5);
        ta9 ta9Var2 = e07Var.b;
        if (e07Var.d) {
            bv0Var.o(4);
            bv0Var.o(r4);
            bv0Var.o(r4);
            long jG = (bv0Var.g(3) << 30) | (bv0Var.g(15) << 15) | bv0Var.g(15);
            bv0Var.o(r4);
            if (!e07Var.f && e07Var.e) {
                bv0Var.o(4);
                bv0Var.o(r4);
                bv0Var.o(r4);
                bv0Var.o(r4);
                ta9Var2.b(bv0Var.g(15) | (bv0Var.g(3) << 30) | (bv0Var.g(15) << 15));
                e07Var.f = r4;
            }
            jB = ta9Var2.b(jG);
        } else {
            jB = j;
        }
        jd2Var.f(4, jB);
        jd2Var.b(i86Var2);
        jd2Var.e(r5);
        i86Var2.M(i86Var2.a.length);
        return r5;
    }

    @Override // defpackage.dn2
    public final void d(long j, long j2) {
        long j3;
        SparseArray sparseArray = this.b;
        ta9 ta9Var = this.a;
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
        sq2 sq2Var = this.i;
        if (sq2Var != null) {
            sq2Var.d(j2);
        }
        for (int i = 0; i < sparseArray.size(); i++) {
            e07 e07Var = (e07) sparseArray.valueAt(i);
            e07Var.f = false;
            e07Var.a.d();
        }
    }

    @Override // defpackage.dn2
    public final void f(fn2 fn2Var) {
        this.j = fn2Var;
    }

    @Override // defpackage.dn2
    public final void a() {
    }
}
