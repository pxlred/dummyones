package defpackage;

import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class au2 implements dn2 {
    public final i86 a = new i86(4);
    public final i86 b = new i86(9);
    public final i86 c = new i86(11);
    public final i86 d = new i86();
    public final xp7 e;
    public fn2 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public p00 o;
    public qt9 p;

    public au2() {
        xp7 xp7Var = new xp7(new g32());
        xp7Var.b = -9223372036854775807L;
        xp7Var.c = new long[0];
        xp7Var.d = new long[0];
        this.e = xp7Var;
        this.g = (byte) 1;
    }

    @Override // defpackage.dn2
    public final boolean b(en2 en2Var) throws EOFException, InterruptedIOException {
        i86 i86Var = this.a;
        aw1 aw1Var = (aw1) en2Var;
        aw1Var.l(i86Var.a, 0, 3, false);
        i86Var.N(0);
        if (i86Var.D() == 4607062) {
            aw1Var.l(i86Var.a, 0, 2, false);
            i86Var.N(0);
            if ((i86Var.H() & 250) == 0) {
                aw1Var.l(i86Var.a, 0, 4, false);
                i86Var.N(0);
                int iM = i86Var.m();
                aw1Var.j0 = 0;
                aw1Var.a(iM, false);
                aw1Var.l(i86Var.a, 0, 4, false);
                i86Var.N(0);
                if (i86Var.m() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x03bd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0009 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02b2  */
    /* JADX WARN: Type inference failed for: r3v45, types: [int, short] */
    @Override // defpackage.dn2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int c(en2 en2Var, nk nkVar) throws m86 {
        long j;
        long j2;
        short s;
        boolean z;
        boolean z2;
        byte b;
        this.f.getClass();
        while (true) {
            byte b2 = this.g;
            boolean z3 = true;
            if (b2 == 1) {
                i86 i86Var = this.b;
                if (!en2Var.i(i86Var.a, 0, 9, true)) {
                    return -1;
                }
                i86Var.N(0);
                i86Var.O(4);
                int iA = i86Var.A();
                boolean z4 = (iA & 4) != 0;
                boolean z5 = (iA & 1) != 0;
                if (z4 && this.o == null) {
                    this.o = new p00(this.f.E(8, 1));
                }
                if (z5 && this.p == null) {
                    b = 2;
                    this.p = new qt9(this.f.E(9, 2));
                } else {
                    b = 2;
                }
                this.f.r();
                this.j = i86Var.m() - 5;
                this.g = b;
            } else if (b2 == 2) {
                en2Var.w(this.j);
                this.j = 0;
                this.g = (byte) 3;
            } else if (b2 == 3) {
                i86 i86Var2 = this.c;
                if (!en2Var.i(i86Var2.a, 0, 11, true)) {
                    return -1;
                }
                i86Var2.N(0);
                this.k = i86Var2.A();
                this.l = i86Var2.D();
                this.m = i86Var2.D();
                this.m = ((i86Var2.A() << 24) | this.m) * 1000;
                i86Var2.O(3);
                this.g = (byte) 4;
            } else {
                if (b2 != 4) {
                    w57.m();
                    return 0;
                }
                boolean z6 = this.h;
                xp7 xp7Var = this.e;
                if (z6) {
                    j = this.i + this.m;
                } else if (xp7Var.b == -9223372036854775807L) {
                    j2 = 0;
                    s = this.k;
                    if (s == 8 || this.o == null) {
                        int i = 4;
                        if (s != 9 && this.p != null) {
                            if (!this.n) {
                                this.f.H(new h70(-9223372036854775807L));
                                this.n = true;
                            }
                            qt9 qt9Var = this.p;
                            i86 i86VarG = g(en2Var);
                            qt9Var.getClass();
                            int iA2 = i86VarG.A();
                            int i2 = (iA2 >> 4) & 15;
                            int i3 = iA2 & 15;
                            if (i3 != 7) {
                                throw new sx8(u06.k(i3, "Video format not supported: "));
                            }
                            qt9Var.g = i2;
                            if (i2 != 5) {
                                i86 i86Var3 = qt9Var.b;
                                vc9 vc9Var = (vc9) qt9Var.a;
                                i86 i86Var4 = qt9Var.c;
                                int iA3 = i86VarG.A();
                                i86VarG.f(3);
                                byte[] bArr = i86VarG.a;
                                int i4 = i86VarG.b;
                                int i5 = i4 + 1;
                                i86VarG.b = i5;
                                int i6 = ((bArr[i4] & 255) << 24) >> 8;
                                i86VarG.b = i4 + 2;
                                int i7 = ((bArr[i5] & 255) << 8) | i6;
                                i86VarG.b = i4 + 3;
                                long j3 = ((i7 | (bArr[r8] & 255)) * 1000) + j2;
                                if (iA3 == 0 && !qt9Var.e) {
                                    byte[] bArr2 = new byte[i86VarG.a()];
                                    i86 i86Var5 = new i86(bArr2);
                                    i86VarG.k(bArr2, 0, i86VarG.a());
                                    e70 e70VarA = e70.a(i86Var5);
                                    qt9Var.d = e70VarA.b;
                                    ix2 ix2Var = new ix2();
                                    ix2Var.m = tj5.k("video/x-flv");
                                    ix2Var.n = tj5.k("video/avc");
                                    ix2Var.j = e70VarA.l;
                                    ix2Var.u = e70VarA.c;
                                    ix2Var.v = e70VarA.d;
                                    ix2Var.A = e70VarA.k;
                                    ix2Var.q = e70VarA.a;
                                    fo0.v(ix2Var, vc9Var);
                                    qt9Var.e = true;
                                } else if (iA3 == 1 && qt9Var.e) {
                                    int i8 = qt9Var.g == 1 ? 1 : 0;
                                    if (qt9Var.f || i8 != 0) {
                                        byte[] bArr3 = i86Var4.a;
                                        bArr3[0] = 0;
                                        bArr3[1] = 0;
                                        bArr3[2] = 0;
                                        int i9 = 4 - qt9Var.d;
                                        int i10 = 0;
                                        while (i86VarG.a() > 0) {
                                            i86VarG.k(i86Var4.a, i9, qt9Var.d);
                                            i86Var4.N(0);
                                            int iE = i86Var4.E();
                                            i86Var3.N(0);
                                            vc9Var.e(i, i86Var3);
                                            vc9Var.e(iE, i86VarG);
                                            i10 = i10 + 4 + iE;
                                            i = 4;
                                        }
                                        ((vc9) qt9Var.a).a(j3, i8, i10, 0, null);
                                        qt9Var.f = true;
                                        z2 = true;
                                    }
                                    z = z2 ? false : true;
                                    z3 = true;
                                }
                                z2 = false;
                                if (z2) {
                                }
                                z3 = true;
                            }
                        } else if (s == 18 || this.n) {
                            en2Var.w(this.l);
                            z = false;
                            z3 = false;
                        } else {
                            i86 i86VarG2 = g(en2Var);
                            if (i86VarG2.A() == 2 && "onMetaData".equals(xp7.y(i86VarG2)) && i86VarG2.a() != 0 && i86VarG2.A() == 8) {
                                HashMap mapX = xp7.x(i86VarG2);
                                Object obj = mapX.get("duration");
                                if (obj instanceof Double) {
                                    double dDoubleValue = ((Double) obj).doubleValue();
                                    if (dDoubleValue > 0.0d) {
                                        xp7Var.b = (long) (dDoubleValue * 1000000.0d);
                                    }
                                }
                                Object obj2 = mapX.get("keyframes");
                                if (obj2 instanceof Map) {
                                    Map map = (Map) obj2;
                                    Object obj3 = map.get("filepositions");
                                    Object obj4 = map.get("times");
                                    if ((obj3 instanceof List) && (obj4 instanceof List)) {
                                        List list = (List) obj3;
                                        List list2 = (List) obj4;
                                        int size = list2.size();
                                        xp7Var.c = new long[size];
                                        xp7Var.d = new long[size];
                                        for (int i11 = 0; i11 < size; i11++) {
                                            Object obj5 = list.get(i11);
                                            Object obj6 = list2.get(i11);
                                            if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                                                xp7Var.c = new long[0];
                                                xp7Var.d = new long[0];
                                                break;
                                            }
                                            xp7Var.c[i11] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                                            xp7Var.d[i11] = ((Double) obj5).longValue();
                                        }
                                    }
                                }
                            }
                            long j4 = xp7Var.b;
                            if (j4 != -9223372036854775807L) {
                                this.f.H(new uo3(j4, xp7Var.d, xp7Var.c));
                                this.n = true;
                            }
                        }
                        z3 = true;
                    } else {
                        if (!this.n) {
                            this.f.H(new h70(-9223372036854775807L));
                            this.n = true;
                        }
                        p00 p00Var = this.o;
                        i86 i86VarG3 = g(en2Var);
                        vc9 vc9Var2 = (vc9) p00Var.a;
                        if (p00Var.b) {
                            i86VarG3.O(1);
                        } else {
                            int iA4 = i86VarG3.A();
                            int i12 = (iA4 >> 4) & 15;
                            p00Var.d = i12;
                            if (i12 == 2) {
                                int i13 = p00.e[(iA4 >> 2) & 3];
                                ix2 ix2Var2 = new ix2();
                                ix2Var2.m = tj5.k("video/x-flv");
                                ix2Var2.n = tj5.k("audio/mpeg");
                                ix2Var2.F = 1;
                                ix2Var2.G = i13;
                                fo0.v(ix2Var2, vc9Var2);
                                p00Var.c = true;
                            } else if (i12 == 7 || i12 == 8) {
                                String str = i12 == 7 ? "audio/g711-alaw" : "audio/g711-mlaw";
                                ix2 ix2Var3 = new ix2();
                                ix2Var3.m = tj5.k("video/x-flv");
                                ix2Var3.n = tj5.k(str);
                                ix2Var3.F = 1;
                                ix2Var3.G = 8000;
                                fo0.v(ix2Var3, vc9Var2);
                                p00Var.c = true;
                            } else if (i12 != 10) {
                                throw new sx8("Audio format not supported: " + p00Var.d);
                            }
                            p00Var.b = true;
                        }
                        vc9 vc9Var3 = (vc9) p00Var.a;
                        if (p00Var.d == 2) {
                            int iA5 = i86VarG3.a();
                            vc9Var3.e(iA5, i86VarG3);
                            ((vc9) p00Var.a).a(j2, 1, iA5, 0, null);
                        } else {
                            int iA6 = i86VarG3.A();
                            if (iA6 == 0 && !p00Var.c) {
                                int iA7 = i86VarG3.a();
                                byte[] bArr4 = new byte[iA7];
                                i86VarG3.k(bArr4, 0, iA7);
                                f fVarS = rw.S(new bv0(iA7, bArr4), false);
                                ix2 ix2Var4 = new ix2();
                                ix2Var4.m = tj5.k("video/x-flv");
                                ix2Var4.n = tj5.k("audio/mp4a-latm");
                                ix2Var4.j = fVarS.a;
                                ix2Var4.F = fVarS.c;
                                ix2Var4.G = fVarS.b;
                                ix2Var4.q = Collections.singletonList(bArr4);
                                fo0.v(ix2Var4, vc9Var3);
                                p00Var.c = true;
                            } else if (p00Var.d != 10 || iA6 == 1) {
                                int iA8 = i86VarG3.a();
                                vc9Var3.e(iA8, i86VarG3);
                                ((vc9) p00Var.a).a(j2, 1, iA8, 0, null);
                            }
                            z = false;
                        }
                        z = true;
                    }
                    if (!this.h && z) {
                        this.h = true;
                        this.i = xp7Var.b != -9223372036854775807L ? -this.m : 0L;
                    }
                    this.j = 4;
                    this.g = (byte) 2;
                    if (!z3) {
                        return 0;
                    }
                } else {
                    j = this.m;
                }
                j2 = j;
                s = this.k;
                if (s == 8) {
                    int i14 = 4;
                    if (s != 9) {
                        if (s == 18) {
                        }
                        en2Var.w(this.l);
                        z = false;
                        z3 = false;
                        if (!this.h) {
                            this.h = true;
                            this.i = xp7Var.b != -9223372036854775807L ? -this.m : 0L;
                        }
                        this.j = 4;
                        this.g = (byte) 2;
                        if (!z3) {
                        }
                    }
                }
            }
        }
    }

    @Override // defpackage.dn2
    public final void d(long j, long j2) {
        if (j == 0) {
            this.g = (byte) 1;
            this.h = false;
        } else {
            this.g = (byte) 3;
        }
        this.j = 0;
    }

    @Override // defpackage.dn2
    public final void f(fn2 fn2Var) {
        this.f = fn2Var;
    }

    public final i86 g(en2 en2Var) {
        int i = this.l;
        i86 i86Var = this.d;
        byte[] bArr = i86Var.a;
        if (i > bArr.length) {
            i86Var.L(0, new byte[Math.max(bArr.length * 2, i)]);
        } else {
            i86Var.N(0);
        }
        i86Var.M(this.l);
        en2Var.readFully(i86Var.a, 0, this.l);
        return i86Var;
    }

    @Override // defpackage.dn2
    public final void a() {
    }
}
