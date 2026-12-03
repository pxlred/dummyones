package defpackage;

import java.io.EOFException;
import java.math.RoundingMode;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qn5 implements dn2 {
    public final g32 e;
    public fn2 f;
    public vc9 g;
    public vc9 h;
    public int i;
    public li5 j;
    public li5 k;
    public long m;
    public long n;
    public long o;
    public int p;
    public lt7 q;
    public boolean r;
    public boolean s;
    public long t;
    public final i86 a = new i86(10);
    public final fo5 b = new fo5();
    public final g33 c = new g33();
    public long l = -9223372036854775807L;
    public final pi3 d = new pi3((byte) 0);

    public qn5() {
        g32 g32Var = new g32();
        this.e = g32Var;
        this.h = g32Var;
        this.o = -1L;
    }

    @Override // defpackage.dn2
    public final boolean b(en2 en2Var) {
        return i(en2Var, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x045f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x04dd  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0544  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0552  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /* JADX WARN: Type inference failed for: r4v44 */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r4v46 */
    /* JADX WARN: Type inference failed for: r4v47 */
    /* JADX WARN: Type inference failed for: r4v5, types: [boolean, int] */
    @Override // defpackage.dn2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int c(en2 en2Var, nk nkVar) throws Throwable {
        fo5 fo5Var;
        Throwable th;
        int i;
        long j;
        lt7 lt7Var;
        i86 i86Var;
        long j2;
        ?? r4;
        int iC;
        int i2;
        fo5 fo5Var2;
        int i3;
        long[] jArr;
        sn5 sn5Var;
        int i4;
        int i5;
        long j3;
        long jQ;
        long j4;
        long j5;
        lt7 li1Var;
        li5 li5Var;
        ji5 ji5Var;
        ji5 ji5Var2;
        char c;
        long jL;
        cl5 cl5Var;
        g33 g33Var;
        boolean z;
        lt7 kt7Var;
        boolean z2;
        li5 li5VarB;
        long j6;
        long jMax;
        int iA;
        this.g.getClass();
        String str = ao9.a;
        int i6 = this.i;
        int i7 = 0;
        fo5 fo5Var3 = this.b;
        if (i6 == 0) {
            try {
                i(en2Var, false);
                lt7Var = this.q;
                i86 i86Var2 = this.a;
                if (lt7Var != null) {
                    i86 i86Var3 = new i86(fo5Var3.c);
                    th = null;
                    en2Var.z(i86Var3.a, 0, fo5Var3.c);
                    int i8 = fo5Var3.a & 1;
                    int i9 = fo5Var3.e;
                    int i10 = 21;
                    j = 1000000;
                    if (i8 != 0) {
                        if (i9 != 1) {
                            i2 = 36;
                        }
                        long j7 = 0;
                        j2 = -9223372036854775807L;
                        if (i86Var3.c < i2 + 4) {
                            i86Var3.N(i2);
                            int iM = i86Var3.m();
                            if (iM != 1483304551 && iM != 1231971951) {
                                if (i86Var3.c >= 40) {
                                    i86Var3.N(36);
                                    iM = i86Var3.m() == 1447187017 ? 1447187017 : 0;
                                }
                            }
                            g33 g33Var2 = this.c;
                            if (iM == 1231971951) {
                                fo5Var2 = fo5Var3;
                                i3 = 0;
                                int iM2 = i86Var3.m();
                                int iE = (iM2 & 1) != 0 ? i86Var3.E() : -1;
                                long jC = (iM2 & 2) != 0 ? i86Var3.C() : -1L;
                                if ((iM2 & 4) == 4) {
                                    long[] jArr2 = new long[100];
                                    int i11 = 0;
                                    for (int i12 = 100; i11 < i12; i12 = 100) {
                                        jArr2[i11] = i86Var3.A();
                                        i11++;
                                    }
                                    jArr = jArr2;
                                } else {
                                    jArr = null;
                                }
                                if ((iM2 & 8) != 0) {
                                    i86Var3.O(4);
                                }
                                if (i86Var3.a() >= 24) {
                                    i86Var3.O(11);
                                    float fIntBitsToFloat = Float.intBitsToFloat(i86Var3.m());
                                    int iH = i86Var3.H();
                                    int iH2 = i86Var3.H();
                                    rn5 rn5VarA = rn5.a(iH);
                                    rn5 rn5VarA2 = rn5.a(iH2);
                                    sn5Var = (fIntBitsToFloat <= 0.0f && rn5VarA == null && rn5VarA2 == null) ? null : new sn5(fIntBitsToFloat, rn5VarA, rn5VarA2);
                                    i86Var3.O(2);
                                    int iD = i86Var3.D();
                                    i5 = (16773120 & iD) >> 12;
                                    i4 = iD & 4095;
                                } else {
                                    sn5Var = null;
                                    i4 = -1;
                                    i5 = -1;
                                }
                                long j8 = iE;
                                int i13 = fo5Var2.c;
                                int i14 = fo5Var2.d;
                                int i15 = fo5Var2.f;
                                int i16 = fo5Var2.g;
                                sn5 sn5Var2 = sn5Var;
                                if ((g33Var2.a == -1 || g33Var2.b == -1) && i5 != -1 && i4 != -1) {
                                    g33Var2.a = i5;
                                    g33Var2.b = i4;
                                }
                                this.k = sn5Var2 != null ? new li5(sn5Var2) : null;
                                long position = en2Var.getPosition();
                                en2Var.w(fo5Var2.c);
                                if (iM == 1483304551) {
                                    long jF = en2Var.f();
                                    long jQ2 = (j8 == -1 || j8 == 0) ? -9223372036854775807L : ao9.Q(i14, (j8 * i16) - 1);
                                    if (jQ2 == -9223372036854775807L) {
                                        li1Var = null;
                                    } else {
                                        if (jC != -1 && jF != -1 && position + jC != jF) {
                                            long j9 = jF - position;
                                            StringBuilder sbM = um2.m(j9, "Data size mismatch between stream (", ") and Xing frame (");
                                            sbM.append(jC);
                                            sbM.append("), using smaller value.");
                                            r55.V("XingSeeker", sbM.toString());
                                            jC = Math.min(jC, j9);
                                        }
                                        li1Var = new c2a(position, i13, jQ2, i15, jC, jArr);
                                    }
                                    li5Var = this.j;
                                    long position2 = en2Var.getPosition();
                                    if (li5Var != null) {
                                        cl5Var = null;
                                        if (this.r) {
                                            if (cl5Var != null) {
                                                li1Var = cl5Var;
                                            } else if (li1Var == null) {
                                                li1Var = null;
                                            }
                                            if (li1Var == null) {
                                                int i17 = i3;
                                                en2Var.z(i86Var2.a, i17, 4);
                                                i86Var2.N(i17);
                                                fo5Var2.a(i86Var2.m());
                                                i86Var = i86Var2;
                                                g33Var = g33Var2;
                                                j2 = -9223372036854775807L;
                                                fo5Var = fo5Var2;
                                                z = true;
                                                i7 = 0;
                                                li1Var = new li1(en2Var.f(), en2Var.getPosition(), fo5Var2.f, fo5Var2.c, false, true);
                                            } else {
                                                j2 = -9223372036854775807L;
                                                i86Var = i86Var2;
                                                g33Var = g33Var2;
                                                fo5Var = fo5Var2;
                                                z = true;
                                                i7 = 0;
                                            }
                                            li1Var.b();
                                            li1Var.b();
                                            this.g.d(li1Var.g());
                                            kt7Var = li1Var;
                                            z2 = z;
                                        } else {
                                            kt7Var = new kt7(-9223372036854775807L);
                                            i86Var = i86Var2;
                                            g33Var = g33Var2;
                                            fo5Var = fo5Var2;
                                            z2 = true;
                                            i7 = 0;
                                        }
                                        this.q = kt7Var;
                                        this.f.H(kt7Var);
                                        li5VarB = this.j;
                                        li5 li5Var2 = this.k;
                                        if (li5VarB != null) {
                                            if (li5Var2 != null) {
                                                li5VarB = li5VarB.b(li5Var2);
                                            }
                                            li5Var2 = li5VarB;
                                        }
                                        ix2 ix2Var = new ix2();
                                        ix2Var.m = tj5.k("audio/mpeg");
                                        ix2Var.n = tj5.k(fo5Var.b);
                                        ix2Var.o = 4096;
                                        ix2Var.F = fo5Var.e;
                                        ix2Var.G = fo5Var.d;
                                        ix2Var.I = g33Var.a;
                                        ix2Var.J = g33Var.b;
                                        ix2Var.k = li5Var2;
                                        if (this.q.f() != -2147483647) {
                                            ix2Var.h = this.q.f();
                                        }
                                        this.h.g(new jx2(ix2Var));
                                        this.n = en2Var.getPosition();
                                        r4 = z2;
                                    } else {
                                        ji5[] ji5VarArr = li5Var.a;
                                        int length = ji5VarArr.length;
                                        int i18 = i3;
                                        while (true) {
                                            if (i18 >= length) {
                                                ji5Var = null;
                                                break;
                                            }
                                            ji5 ji5Var3 = ji5VarArr[i18];
                                            if (bl5.class.isAssignableFrom(ji5Var3.getClass())) {
                                                ji5Var = (ji5) bl5.class.cast(ji5Var3);
                                                if (!zt6.X.apply(ji5Var)) {
                                                    ji5Var = null;
                                                }
                                                if (ji5Var != null) {
                                                    break;
                                                }
                                                i18++;
                                            }
                                        }
                                        bl5 bl5Var = (bl5) ji5Var;
                                        if (bl5Var != null) {
                                            int[] iArr = bl5Var.e;
                                            ji5[] ji5VarArr2 = li5Var.a;
                                            int length2 = ji5VarArr2.length;
                                            int i19 = 0;
                                            while (true) {
                                                if (i19 >= length2) {
                                                    ji5Var2 = null;
                                                    break;
                                                }
                                                ji5 ji5Var4 = ji5VarArr2[i19];
                                                if (p69.class.isAssignableFrom(ji5Var4.getClass())) {
                                                    ji5Var2 = (ji5) p69.class.cast(ji5Var4);
                                                    if (!((p69) ji5Var2).a.equals("TLEN")) {
                                                        ji5Var2 = null;
                                                    }
                                                    if (ji5Var2 != null) {
                                                        break;
                                                    }
                                                    i19++;
                                                }
                                            }
                                            p69 p69Var = (p69) ji5Var2;
                                            if (p69Var == null) {
                                                jL = -9223372036854775807L;
                                                c = 0;
                                            } else {
                                                c = 0;
                                                jL = ao9.L(Long.parseLong((String) p69Var.c.get(0)));
                                            }
                                            int length3 = iArr.length;
                                            int i20 = length3 + 1;
                                            long[] jArr3 = new long[i20];
                                            long[] jArr4 = new long[i20];
                                            jArr3[c] = position2;
                                            jArr4[c] = 0;
                                            int i21 = 1;
                                            while (i21 <= length3) {
                                                int i22 = i21 - 1;
                                                long j10 = position2 + bl5Var.c + iArr[i22];
                                                j7 += bl5Var.d + bl5Var.f[i22];
                                                jArr3[i21] = j10;
                                                jArr4[i21] = j7;
                                                i21++;
                                                length3 = length3;
                                                position2 = j10;
                                            }
                                            cl5Var = new cl5(jL, jArr3, jArr4);
                                        }
                                        if (this.r) {
                                        }
                                        this.q = kt7Var;
                                        this.f.H(kt7Var);
                                        li5VarB = this.j;
                                        li5 li5Var22 = this.k;
                                        if (li5VarB != null) {
                                        }
                                        ix2 ix2Var2 = new ix2();
                                        ix2Var2.m = tj5.k("audio/mpeg");
                                        ix2Var2.n = tj5.k(fo5Var.b);
                                        ix2Var2.o = 4096;
                                        ix2Var2.F = fo5Var.e;
                                        ix2Var2.G = fo5Var.d;
                                        ix2Var2.I = g33Var.a;
                                        ix2Var2.J = g33Var.b;
                                        ix2Var2.k = li5Var22;
                                        if (this.q.f() != -2147483647) {
                                        }
                                        this.h.g(new jx2(ix2Var2));
                                        this.n = en2Var.getPosition();
                                        r4 = z2;
                                    }
                                } else {
                                    long jF2 = en2Var.f();
                                    if (j8 == -1 || j8 == 0) {
                                        j3 = jF2;
                                        jQ = -9223372036854775807L;
                                    } else {
                                        j3 = jF2;
                                        jQ = ao9.Q(i14, (i16 * j8) - 1);
                                    }
                                    if (jQ != -9223372036854775807L) {
                                        if (jC != -1) {
                                            long j11 = position + jC;
                                            j4 = jC - i13;
                                            j5 = j11;
                                        } else {
                                            if (j3 != -1) {
                                                j4 = (j3 - position) - i13;
                                                j5 = j3;
                                            }
                                            li1Var = null;
                                            li5Var = this.j;
                                            long position22 = en2Var.getPosition();
                                            if (li5Var != null) {
                                            }
                                        }
                                        long j12 = j4;
                                        RoundingMode roundingMode = RoundingMode.HALF_UP;
                                        li1Var = new li1(j5, position + i13, i52.n(ao9.S(j12, 8000000L, jQ, roundingMode)), i52.n(y32.x(j12, j8, roundingMode)), false, true);
                                        li5Var = this.j;
                                        long position222 = en2Var.getPosition();
                                        if (li5Var != null) {
                                        }
                                    }
                                }
                            } else {
                                if (iM == 1447187017) {
                                    long jF3 = en2Var.f();
                                    long position3 = en2Var.getPosition();
                                    i86Var3.O(6);
                                    i3 = 0;
                                    long j13 = position3 + fo5Var3.c;
                                    long jM = j13 + i86Var3.m();
                                    int iM3 = i86Var3.m();
                                    if (iM3 <= 0) {
                                        li1Var = null;
                                        fo5Var2 = fo5Var3;
                                    } else {
                                        long jQ3 = ao9.Q(fo5Var3.d, (iM3 * fo5Var3.g) - 1);
                                        int iH3 = i86Var3.H();
                                        int iH4 = i86Var3.H();
                                        int iH5 = i86Var3.H();
                                        i86Var3.O(2);
                                        long[] jArr5 = new long[iH3];
                                        long[] jArr6 = new long[iH3];
                                        fo5 fo5Var4 = fo5Var3;
                                        long j14 = position3 + fo5Var3.c;
                                        int i23 = 0;
                                        while (true) {
                                            if (i23 < iH3) {
                                                long[] jArr7 = jArr6;
                                                fo5 fo5Var5 = fo5Var4;
                                                int i24 = i23;
                                                long[] jArr8 = jArr5;
                                                jArr8[i24] = (i23 * jQ3) / iH3;
                                                jArr7[i24] = j14;
                                                if (iH5 == 1) {
                                                    iA = i86Var3.A();
                                                } else if (iH5 == 2) {
                                                    iA = i86Var3.H();
                                                } else if (iH5 == 3) {
                                                    iA = i86Var3.D();
                                                } else {
                                                    if (iH5 != 4) {
                                                        li1Var = null;
                                                        fo5Var2 = fo5Var5;
                                                        break;
                                                    }
                                                    iA = i86Var3.E();
                                                }
                                                j14 += iA * iH4;
                                                i23 = i24 + 1;
                                                jArr6 = jArr7;
                                                fo5Var4 = fo5Var5;
                                                jArr5 = jArr8;
                                            } else {
                                                long[] jArr9 = jArr5;
                                                long[] jArr10 = jArr6;
                                                fo5 fo5Var6 = fo5Var4;
                                                if (jF3 == -1 || jF3 == jM) {
                                                    j6 = jM;
                                                } else {
                                                    StringBuilder sbM2 = um2.m(jF3, "VBRI data size mismatch: ", ", ");
                                                    j6 = jM;
                                                    sbM2.append(j6);
                                                    r55.p0("VbriSeeker", sbM2.toString());
                                                }
                                                if (j6 != j14) {
                                                    StringBuilder sbM3 = um2.m(j6, "VBRI bytes and ToC mismatch (using max): ", ", ");
                                                    sbM3.append(j14);
                                                    sbM3.append("\nSeeking will be inaccurate.");
                                                    r55.p0("VbriSeeker", sbM3.toString());
                                                    jMax = Math.max(j6, j14);
                                                } else {
                                                    jMax = j6;
                                                }
                                                fo5Var2 = fo5Var6;
                                                li1Var = new no9(jArr9, jArr10, jQ3, j13, jMax, fo5Var2.f);
                                            }
                                        }
                                    }
                                    en2Var.w(fo5Var2.c);
                                } else if (iM != 1483304551) {
                                    en2Var.v();
                                    li1Var = null;
                                    fo5Var2 = fo5Var3;
                                    i3 = 0;
                                }
                                li5Var = this.j;
                                long position2222 = en2Var.getPosition();
                                if (li5Var != null) {
                                }
                            }
                        }
                    } else if (i9 == 1) {
                        i10 = 13;
                    }
                    i2 = i10;
                    long j72 = 0;
                    j2 = -9223372036854775807L;
                    if (i86Var3.c < i2 + 4) {
                    }
                } else {
                    fo5Var = fo5Var3;
                    i86Var = i86Var2;
                    boolean z3 = true;
                    th = null;
                    j = 1000000;
                    j2 = -9223372036854775807L;
                    r4 = z3;
                    if (this.n != 0) {
                        long position4 = en2Var.getPosition();
                        long j15 = this.n;
                        r4 = z3;
                        if (position4 < j15) {
                            en2Var.w((int) (j15 - position4));
                            r4 = z3;
                        }
                    }
                }
                if (this.p != 0) {
                    en2Var.v();
                    if (!h(en2Var)) {
                        i86Var.N(i7);
                        int iM4 = i86Var.m();
                        if (((-128000) & iM4) != (this.i & (-128000)) || l6a.w(iM4) == -1) {
                            en2Var.w(r4);
                            this.i = i7;
                            i = -1;
                        } else {
                            fo5Var.a(iM4);
                            if (this.l == j2) {
                                this.l = this.q.c(en2Var.getPosition());
                            }
                            this.p = fo5Var.c;
                            this.o = en2Var.getPosition() + fo5Var.c;
                            if (this.q instanceof vo3) {
                                long j16 = ((this.m + fo5Var.g) * j) / fo5Var.d;
                                throw th;
                            }
                            iC = this.h.c(en2Var, this.p, r4);
                            if (iC != -1) {
                                int i25 = this.p - iC;
                                this.p = i25;
                                if (i25 <= 0) {
                                    this.h.a(this.l + ((this.m * j) / fo5Var.d), 1, fo5Var.c, 0, null);
                                    this.m += fo5Var.g;
                                    this.p = i7;
                                }
                                i = -1;
                            }
                        }
                    }
                    i = -1;
                    i7 = -1;
                } else {
                    iC = this.h.c(en2Var, this.p, r4);
                    if (iC != -1) {
                    }
                    i = -1;
                    i7 = -1;
                }
            } catch (EOFException unused) {
                fo5Var = fo5Var3;
                th = null;
                i = -1;
                i7 = -1;
                j = 1000000;
            }
        } else {
            lt7Var = this.q;
            i86 i86Var22 = this.a;
            if (lt7Var != null) {
            }
            if (this.p != 0) {
            }
        }
        if (i7 == i) {
            lt7 lt7Var2 = this.q;
            if (lt7Var2 instanceof vo3) {
                if (lt7Var2.g() != ((this.m * j) / fo5Var.d) + this.l) {
                    ((vo3) this.q).getClass();
                    throw th;
                }
            }
        }
        return i7;
    }

    @Override // defpackage.dn2
    public final void d(long j, long j2) {
        this.i = 0;
        this.l = -9223372036854775807L;
        this.m = 0L;
        this.p = 0;
        this.o = -1L;
        this.t = j2;
        if (this.q instanceof vo3) {
            throw null;
        }
    }

    @Override // defpackage.dn2
    public final void f(fn2 fn2Var) {
        this.f = fn2Var;
        vc9 vc9VarE = fn2Var.E(0, 1);
        this.g = vc9VarE;
        this.h = vc9VarE;
        this.f.r();
    }

    public final void g() {
        lt7 lt7Var = this.q;
        if ((lt7Var instanceof li1) && ((li1) lt7Var).b()) {
            long j = this.o;
            if (j == -1 || j == this.q.a()) {
                return;
            }
            li1 li1Var = (li1) this.q;
            this.q = new li1(this.o, li1Var.i, li1Var.j, li1Var.k, li1Var.l, false);
            fn2 fn2Var = this.f;
            fn2Var.getClass();
            fn2Var.H(this.q);
            vc9 vc9Var = this.g;
            vc9Var.getClass();
            vc9Var.d(this.q.g());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(en2 en2Var) {
        lt7 lt7Var = this.q;
        if (lt7Var != null) {
            long jA = lt7Var.a();
            if (jA == -1 || en2Var.m() <= jA - 4) {
                try {
                    return !en2Var.l(this.a.a, 0, 4, true);
                } catch (EOFException unused) {
                }
            }
        }
        return true;
    }

    public final boolean i(en2 en2Var, boolean z) throws EOFException {
        int iM;
        int i;
        int iW;
        en2Var.v();
        if (en2Var.getPosition() == 0) {
            li5 li5VarA = this.d.a(en2Var, null, 131072);
            this.j = li5VarA;
            if (li5VarA != null) {
                this.c.b(li5VarA);
            }
            iM = (int) en2Var.m();
            if (!z) {
                en2Var.w(iM);
            }
            i = 0;
        } else {
            iM = 0;
            i = 0;
        }
        int i2 = i;
        int i3 = i2;
        while (true) {
            if (!h(en2Var)) {
                i86 i86Var = this.a;
                i86Var.N(0);
                int iM2 = i86Var.m();
                if ((i == 0 || ((-128000) & iM2) == (i & (-128000))) && (iW = l6a.w(iM2)) != -1) {
                    i2++;
                    if (i2 != 1) {
                        if (i2 == 4) {
                            break;
                        }
                    } else {
                        this.b.a(iM2);
                        i = iM2;
                    }
                    en2Var.n(iW - 4);
                } else {
                    int i4 = i3 + 1;
                    if (i3 == 131072) {
                        if (z) {
                            return false;
                        }
                        g();
                        throw new EOFException();
                    }
                    if (z) {
                        en2Var.v();
                        en2Var.n(iM + i4);
                    } else {
                        en2Var.w(1);
                    }
                    i2 = 0;
                    i3 = i4;
                    i = 0;
                }
            } else if (i2 <= 0) {
                g();
                throw new EOFException();
            }
        }
        if (z) {
            en2Var.w(iM + i3);
        } else {
            en2Var.v();
        }
        this.i = i;
        return true;
    }

    @Override // defpackage.dn2
    public final void a() {
    }
}
