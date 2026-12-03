package defpackage;

import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class i70 implements dn2 {
    public final i86 a;
    public final t3 b;
    public final boolean c;
    public final ww1 d;
    public byte e;
    public fn2 f;
    public j70 g;
    public long h;
    public f21[] i;
    public long j;
    public f21 k;
    public int l;
    public long m;
    public long n;
    public int o;
    public boolean p;

    public i70(int i, ww1 ww1Var) {
        this.d = ww1Var;
        this.c = (i & 1) == 0;
        this.a = new i86(12);
        this.b = new t3();
        this.f = new r24((byte) 16);
        this.i = new f21[0];
        this.m = -1L;
        this.n = -1L;
        this.l = -1;
        this.h = -9223372036854775807L;
    }

    @Override // defpackage.dn2
    public final boolean b(en2 en2Var) {
        i86 i86Var = this.a;
        en2Var.z(i86Var.a, 0, 12);
        i86Var.N(0);
        if (i86Var.o() == 1179011410) {
            i86Var.O(4);
            if (i86Var.o() == 541677121) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:178:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0117  */
    @Override // defpackage.dn2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int c(en2 en2Var, nk nkVar) throws m86 {
        boolean z;
        int i;
        f21 f21Var;
        long j;
        int i2;
        f21 f21Var2;
        int i3 = 0;
        if (this.j != -1) {
            long position = en2Var.getPosition();
            long j2 = this.j;
            if (j2 < position || j2 > 262144 + position) {
                nkVar.a = j2;
                z = true;
            } else {
                en2Var.w((int) (j2 - position));
                z = false;
            }
        } else {
            z = false;
        }
        this.j = -1L;
        if (z) {
            return 1;
        }
        byte b = this.e;
        int i4 = 4;
        f21 f21Var3 = null;
        t3 t3Var = this.b;
        int i5 = 2;
        i86 i86Var = this.a;
        switch (b) {
            case 0:
                if (!b(en2Var)) {
                    throw m86.a(null, "AVI Header List not found");
                }
                en2Var.w(12);
                this.e = (byte) 1;
                return 0;
            case 1:
                en2Var.readFully(i86Var.a, 0, 12);
                i86Var.N(0);
                t3Var.a = i86Var.o();
                t3Var.b = i86Var.o();
                t3Var.c = 0;
                if (t3Var.a != 1414744396) {
                    throw m86.a(null, "LIST expected, found: " + t3Var.a);
                }
                int iO = i86Var.o();
                t3Var.c = iO;
                if (iO == 1819436136) {
                    this.l = t3Var.b;
                    this.e = (byte) 2;
                    return 0;
                }
                throw m86.a(null, "hdrl expected, found: " + t3Var.c);
            case 2:
                int i6 = this.l - 4;
                i86 i86Var2 = new i86(i6);
                en2Var.readFully(i86Var2.a, 0, i6);
                kk4 kk4VarB = kk4.b(1819436136, i86Var2);
                int i7 = kk4VarB.b;
                if (i7 != 1819436136) {
                    throw m86.a(null, "Unexpected header list type " + i7);
                }
                j70 j70Var = (j70) kk4VarB.a(j70.class);
                if (j70Var == null) {
                    throw m86.a(null, "AviHeader not found");
                }
                this.g = j70Var;
                this.h = j70Var.c * j70Var.a;
                ArrayList arrayList = new ArrayList();
                xt2 xt2VarListIterator = kk4VarB.a.listIterator(0);
                int i8 = 0;
                while (xt2VarListIterator.hasNext()) {
                    g70 g70Var = (g70) xt2VarListIterator.next();
                    if (g70Var.getType() == 1819440243) {
                        kk4 kk4Var = (kk4) g70Var;
                        int i9 = i8 + 1;
                        k70 k70Var = (k70) kk4Var.a(k70.class);
                        on8 on8Var = (on8) kk4Var.a(on8.class);
                        if (k70Var == null) {
                            r55.p0("AviExtractor", "Missing Stream Header");
                        } else if (on8Var == null) {
                            r55.p0("AviExtractor", "Missing Stream Format");
                        } else {
                            i = i9;
                            long j3 = k70Var.c;
                            String str = ao9.a;
                            long jS = ao9.S(k70Var.d, k70Var.b * 1000000, j3, RoundingMode.DOWN);
                            jx2 jx2Var = on8Var.a;
                            ix2 ix2VarA = jx2Var.a();
                            ix2VarA.a = Integer.toString(i8);
                            int i10 = k70Var.e;
                            if (i10 != 0) {
                                ix2VarA.o = i10;
                            }
                            wn8 wn8Var = (wn8) kk4Var.a(wn8.class);
                            if (wn8Var != null) {
                                ix2VarA.b = wn8Var.a;
                            }
                            int iF = tj5.f(jx2Var.o);
                            if (iF == 1 || iF == i5) {
                                vc9 vc9VarE = this.f.E(i8, iF);
                                vc9VarE.g(new jx2(ix2VarA));
                                vc9VarE.d(jS);
                                this.h = Math.max(this.h, jS);
                                f21Var = new f21(i8, k70Var, vc9VarE);
                            } else {
                                f21Var = null;
                            }
                            if (f21Var != null) {
                                arrayList.add(f21Var);
                            }
                            i8 = i;
                        }
                        i = i9;
                        f21Var = null;
                        if (f21Var != null) {
                        }
                        i8 = i;
                    }
                    i3 = 0;
                    i5 = 2;
                }
                int i11 = i3;
                this.i = (f21[]) arrayList.toArray(new f21[i11]);
                this.f.r();
                this.e = (byte) 3;
                return i11;
            case 3:
                if (this.m != -1) {
                    long position2 = en2Var.getPosition();
                    long j4 = this.m;
                    if (position2 != j4) {
                        this.j = j4;
                        return 0;
                    }
                }
                en2Var.z(i86Var.a, 0, 12);
                en2Var.v();
                i86Var.N(0);
                t3Var.a = i86Var.o();
                t3Var.b = i86Var.o();
                t3Var.c = 0;
                int iO2 = i86Var.o();
                int i12 = t3Var.a;
                if (i12 == 1179011410) {
                    en2Var.w(12);
                    return 0;
                }
                if (i12 != 1414744396 || iO2 != 1769369453) {
                    this.j = en2Var.getPosition() + t3Var.b + 8;
                    return 0;
                }
                long position3 = en2Var.getPosition();
                this.m = position3;
                this.n = position3 + t3Var.b + 8;
                if (!this.p) {
                    j70 j70Var2 = this.g;
                    j70Var2.getClass();
                    if ((j70Var2.b & 16) == 16) {
                        this.e = (byte) 4;
                        this.j = this.n;
                        return 0;
                    }
                    this.f.H(new h70(this.h));
                    this.p = true;
                }
                this.j = en2Var.getPosition() + 12;
                this.e = (byte) 6;
                return 0;
            case 4:
                en2Var.readFully(i86Var.a, 0, 8);
                i86Var.N(0);
                int iO3 = i86Var.o();
                int iO4 = i86Var.o();
                if (iO3 != 829973609) {
                    this.j = en2Var.getPosition() + iO4;
                    return 0;
                }
                this.e = (byte) 5;
                this.o = iO4;
                return 0;
            case 5:
                i86 i86Var3 = new i86(this.o);
                en2Var.readFully(i86Var3.a, 0, this.o);
                if (i86Var3.a() < 16) {
                    j = 0;
                } else {
                    int i13 = i86Var3.b;
                    i86Var3.O(8);
                    long jO = i86Var3.o();
                    long j5 = this.m;
                    j = jO > j5 ? 0L : j5 + 8;
                    i86Var3.N(i13);
                }
                while (i86Var3.a() >= 16) {
                    int iO5 = i86Var3.o();
                    int iO6 = i86Var3.o();
                    long jO2 = i86Var3.o() + j;
                    i86Var3.O(i4);
                    f21[] f21VarArr = this.i;
                    int length = f21VarArr.length;
                    int i14 = 0;
                    while (true) {
                        if (i14 < length) {
                            f21Var2 = f21VarArr[i14];
                            if (f21Var2.c != iO5 && f21Var2.d != iO5) {
                                i14++;
                            }
                        } else {
                            f21Var2 = null;
                        }
                    }
                    if (f21Var2 != null) {
                        boolean z2 = (iO6 & 16) == 16;
                        if (f21Var2.l == -1) {
                            f21Var2.l = jO2;
                        }
                        if (z2) {
                            int i15 = f21Var2.k;
                            int[] iArrCopyOf = f21Var2.n;
                            if (i15 == iArrCopyOf.length) {
                                long[] jArr = f21Var2.m;
                                f21Var2.m = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                                int[] iArr = f21Var2.n;
                                iArrCopyOf = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
                                f21Var2.n = iArrCopyOf;
                            }
                            long[] jArr2 = f21Var2.m;
                            int i16 = f21Var2.k;
                            jArr2[i16] = jO2;
                            iArrCopyOf[i16] = f21Var2.j;
                            f21Var2.k = i16 + 1;
                        }
                        f21Var2.j++;
                    }
                    i4 = 4;
                }
                for (f21 f21Var4 : this.i) {
                    f21Var4.m = Arrays.copyOf(f21Var4.m, f21Var4.k);
                    f21Var4.n = Arrays.copyOf(f21Var4.n, f21Var4.k);
                    if ((f21Var4.c & 1651965952) == 1651965952 && f21Var4.a.f != 0 && (i2 = f21Var4.k) > 0) {
                        f21Var4.f = i2;
                    }
                }
                this.p = true;
                int length2 = this.i.length;
                fn2 fn2Var = this.f;
                long j6 = this.h;
                if (length2 == 0) {
                    fn2Var.H(new h70(j6));
                } else {
                    fn2Var.H(new h70((byte) 0, j6, this));
                }
                this.e = (byte) 6;
                this.j = this.m;
                return 0;
            case 6:
                if (en2Var.getPosition() >= this.n) {
                    return -1;
                }
                f21 f21Var5 = this.k;
                if (f21Var5 != null) {
                    vc9 vc9Var = f21Var5.b;
                    int i17 = f21Var5.h;
                    int iC = i17 - vc9Var.c(en2Var, i17, false);
                    f21Var5.h = iC;
                    boolean z3 = iC == 0;
                    if (z3) {
                        if (f21Var5.g > 0) {
                            int i18 = f21Var5.i;
                            vc9Var.a((f21Var5.e * i18) / f21Var5.f, Arrays.binarySearch(f21Var5.n, i18) >= 0 ? 1 : 0, f21Var5.g, 0, null);
                        }
                        f21Var5.i++;
                    }
                    if (z3) {
                        this.k = null;
                    }
                    return 0;
                }
                if ((en2Var.getPosition() & 1) == 1) {
                    en2Var.w(1);
                }
                en2Var.z(i86Var.a, 0, 12);
                i86Var.N(0);
                int iO7 = i86Var.o();
                if (iO7 == 1414744396) {
                    i86Var.N(8);
                    en2Var.w(i86Var.o() == 1769369453 ? 12 : 8);
                    en2Var.v();
                    return 0;
                }
                int iO8 = i86Var.o();
                if (iO7 == 1263424842) {
                    this.j = en2Var.getPosition() + iO8 + 8;
                    return 0;
                }
                en2Var.w(8);
                en2Var.v();
                for (f21 f21Var6 : this.i) {
                    if (f21Var6.c == iO7 || f21Var6.d == iO7) {
                        f21Var3 = f21Var6;
                        if (f21Var3 != null) {
                            this.j = en2Var.getPosition() + iO8;
                            return 0;
                        }
                        f21Var3.g = iO8;
                        f21Var3.h = iO8;
                        this.k = f21Var3;
                        return 0;
                    }
                }
                if (f21Var3 != null) {
                }
                break;
            default:
                throw new AssertionError();
        }
    }

    @Override // defpackage.dn2
    public final void d(long j, long j2) {
        this.j = -1L;
        this.k = null;
        for (f21 f21Var : this.i) {
            if (f21Var.k == 0) {
                f21Var.i = 0;
            } else {
                f21Var.i = f21Var.n[ao9.d(f21Var.m, j, true)];
            }
        }
        if (j != 0) {
            this.e = (byte) 6;
        } else if (this.i.length == 0) {
            this.e = (byte) 0;
        } else {
            this.e = (byte) 3;
        }
    }

    @Override // defpackage.dn2
    public final void f(fn2 fn2Var) {
        this.e = (byte) 0;
        if (this.c) {
            fn2Var = new eq2(fn2Var, this.d);
        }
        this.f = fn2Var;
        this.j = -1L;
    }

    @Override // defpackage.dn2
    public final void a() {
    }
}
