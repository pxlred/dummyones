package defpackage;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yn5 implements dn2 {
    public long A;
    public fn2 B;
    public xn5[] C;
    public long[][] D;
    public int E;
    public vm5 F;
    public final hr8 a;
    public final int b;
    public final boolean c;
    public final i86 d;
    public final i86 e;
    public final i86 f;
    public final i86 g;
    public final ArrayDeque h;
    public final nt7 i;
    public final ArrayList j;
    public jd7 k;
    public int l;
    public int m;
    public long n;
    public int o;
    public i86 p;
    public int q;
    public int r;
    public int s;
    public int t;
    public boolean u;
    public boolean v;
    public boolean w;
    public long x;
    public boolean y;
    public boolean z;

    public yn5(hr8 hr8Var, int i) {
        this.a = hr8Var;
        this.b = i;
        this.c = (i & 256) != 0;
        xt2 xt2Var = fm3.Y;
        this.k = jd7.i0;
        this.l = (i & 4) != 0 ? 3 : 0;
        this.i = new nt7();
        this.j = new ArrayList();
        this.g = new i86(16);
        this.h = new ArrayDeque();
        this.d = new i86(oz.u);
        this.e = new i86(6);
        this.f = new i86();
        this.q = -1;
        this.B = fn2.o;
        this.C = new xn5[0];
    }

    @Override // defpackage.dn2
    public final boolean b(en2 en2Var) {
        jd7 jd7VarN;
        x98 x98VarL = bi1.L(en2Var, false, (this.b & 2) != 0);
        if (x98VarL != null) {
            jd7VarN = fm3.n(x98VarL);
        } else {
            xt2 xt2Var = fm3.Y;
            jd7VarN = jd7.i0;
        }
        this.k = jd7VarN;
        return x98VarL == null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:121:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x056b  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0577  */
    @Override // defpackage.dn2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int c(en2 en2Var, nk nkVar) throws m86 {
        char c;
        char c2;
        int i;
        int i2;
        int i3;
        int iV0;
        int i4;
        long j;
        long j2;
        long position;
        long j3;
        i86 i86Var;
        int i5;
        char c3;
        boolean z;
        boolean z2;
        un5 un5Var;
        if (!this.c || !this.z) {
            while (true) {
                int i6 = this.l;
                ArrayDeque arrayDeque = this.h;
                int i7 = this.b;
                i86 i86Var2 = this.f;
                int i8 = 4;
                int i9 = 0;
                char c4 = 2;
                if (i6 == 0) {
                    int i10 = this.o;
                    i86 i86Var3 = this.g;
                    if (i10 == 0) {
                        if (en2Var.i(i86Var3.a, 0, 8, true)) {
                            this.o = 8;
                            i86Var3.N(0);
                            this.n = i86Var3.C();
                            this.m = i86Var3.m();
                        } else if (this.E == 2 && (i7 & 2) != 0) {
                            vc9 vc9VarE = this.B.E(0, 4);
                            vm5 vm5Var = this.F;
                            li5 li5Var = vm5Var == null ? null : new li5(vm5Var);
                            ix2 ix2Var = new ix2();
                            ix2Var.k = li5Var;
                            fo0.v(ix2Var, vc9VarE);
                            this.B.r();
                            this.B.H(new h70(-9223372036854775807L));
                            return -1;
                        }
                    }
                    long j4 = this.n;
                    if (j4 == 1) {
                        en2Var.readFully(i86Var3.a, 8, 8);
                        this.o += 8;
                        this.n = i86Var3.G();
                    } else if (j4 == 0) {
                        long jF = en2Var.f();
                        if (jF == -1 && (un5Var = (un5) arrayDeque.peek()) != null) {
                            jF = un5Var.Z;
                        }
                        if (jF != -1) {
                            this.n = (jF - en2Var.getPosition()) + this.o;
                        }
                    }
                    long j5 = this.n;
                    int i11 = this.o;
                    long j6 = i11;
                    if (j5 < j6) {
                        if (this.m != 1718773093 || i11 != 8) {
                            break;
                        }
                        this.n = j6;
                    }
                    int i12 = this.m;
                    if (i12 == 1836019574 || i12 == 1953653099 || i12 == 1835297121 || i12 == 1835626086 || i12 == 1937007212 || i12 == 1701082227 || i12 == 1835365473 || i12 == 1635284069) {
                        long position2 = en2Var.getPosition();
                        long j7 = this.n;
                        long j8 = this.o;
                        long j9 = (position2 + j7) - j8;
                        if (j7 != j8 && this.m == 1835365473) {
                            i86Var2.K(8);
                            en2Var.z(i86Var2.a, 0, 8);
                            ne0.a(i86Var2);
                            en2Var.w(i86Var2.b);
                            en2Var.v();
                        }
                        arrayDeque.push(new un5(this.m, j9));
                        if (this.n == this.o) {
                            g(j9);
                        } else {
                            this.l = 0;
                            this.o = 0;
                        }
                    } else if (i12 == 1835296868 || i12 == 1836476516 || i12 == 1751411826 || i12 == 1937011556 || i12 == 1937011827 || i12 == 1937011571 || i12 == 1668576371 || i12 == 1701606260 || i12 == 1937011555 || i12 == 1937011578 || i12 == 1937013298 || i12 == 1937007471 || i12 == 1668232756 || i12 == 1953196132 || i12 == 1718909296 || i12 == 1969517665 || i12 == 1801812339 || i12 == 1768715124) {
                        w02.L(i11 == 8);
                        w02.L(this.n <= 2147483647L);
                        i86 i86Var4 = new i86((int) this.n);
                        System.arraycopy(i86Var3.a, 0, i86Var4.a, 0, 8);
                        this.p = i86Var4;
                        this.l = 1;
                    } else {
                        long position3 = en2Var.getPosition();
                        long j10 = this.o;
                        long j11 = position3 - j10;
                        if (this.m == 1836086884) {
                            this.F = new vm5(0L, j11, -9223372036854775807L, j11 + j10, this.n - j10);
                        }
                        this.p = null;
                        this.l = 1;
                    }
                } else if (i6 == 1) {
                    long j12 = this.n - this.o;
                    long position4 = en2Var.getPosition() + j12;
                    i86 i86Var5 = this.p;
                    if (i86Var5 != null) {
                        en2Var.readFully(i86Var5.a, this.o, (int) j12);
                        if (this.m == 1718909296) {
                            this.v = true;
                            i86Var5.N(8);
                            int iM = i86Var5.m();
                            int i13 = iM != 1751476579 ? iM != 1903435808 ? 0 : 1 : 2;
                            if (i13 == 0) {
                                i86Var5.O(4);
                                while (true) {
                                    if (i86Var5.a() <= 0) {
                                        i13 = 0;
                                        break;
                                    }
                                    int iM2 = i86Var5.m();
                                    i13 = iM2 != 1751476579 ? iM2 != 1903435808 ? 0 : 1 : 2;
                                    if (i13 != 0) {
                                        break;
                                    }
                                }
                            }
                            this.E = i13;
                        } else if (!arrayDeque.isEmpty()) {
                            ((un5) arrayDeque.peek()).h0.add(new vn5(this.m, i86Var5));
                        }
                    } else {
                        if (!this.v && this.m == 1835295092) {
                            this.E = 1;
                        }
                        if (j12 < 262144) {
                            en2Var.w((int) j12);
                        } else {
                            nkVar.a = en2Var.getPosition() + j12;
                            z = true;
                            g(position4);
                            if (this.w) {
                                z2 = z;
                            } else {
                                this.y = true;
                                nkVar.a = this.x;
                                this.w = false;
                                z2 = true;
                            }
                            if (z2 && this.l != 2) {
                                return 1;
                            }
                        }
                    }
                    z = false;
                    g(position4);
                    if (this.w) {
                    }
                    if (z2) {
                        continue;
                    }
                } else {
                    if (i6 == 2) {
                        long position5 = en2Var.getPosition();
                        int i14 = this.q;
                        if (i14 == -1) {
                            boolean z3 = true;
                            int i15 = 0;
                            int i16 = -1;
                            int i17 = -1;
                            boolean z4 = true;
                            long j13 = Long.MAX_VALUE;
                            long j14 = Long.MAX_VALUE;
                            long j15 = Long.MAX_VALUE;
                            while (true) {
                                xn5[] xn5VarArr = this.C;
                                if (i15 >= xn5VarArr.length) {
                                    break;
                                }
                                xn5 xn5Var = xn5VarArr[i15];
                                int i18 = xn5Var.e;
                                wc9 wc9Var = xn5Var.b;
                                char c5 = c4;
                                if (i18 != wc9Var.b) {
                                    long j16 = wc9Var.c[i18];
                                    long[][] jArr = this.D;
                                    jArr.getClass();
                                    long j17 = jArr[i15][i18];
                                    long j18 = j16 - position5;
                                    boolean z5 = j18 < 0 || j18 >= 262144;
                                    if ((!z5 && z3) || (z5 == z3 && j18 < j15)) {
                                        z3 = z5;
                                        i17 = i15;
                                        j15 = j18;
                                        j14 = j17;
                                    }
                                    if (j17 < j13) {
                                        z4 = z5;
                                        i16 = i15;
                                        j13 = j17;
                                    }
                                }
                                i15++;
                                c4 = c5;
                            }
                            c = c4;
                            i14 = (j13 == Long.MAX_VALUE || !z4 || j14 < j13 + 10485760) ? i17 : i16;
                            this.q = i14;
                            if (i14 == -1) {
                                return -1;
                            }
                        } else {
                            c = 2;
                        }
                        xn5 xn5Var2 = this.C[i14];
                        vc9 vc9Var = xn5Var2.c;
                        wc9 wc9Var2 = xn5Var2.b;
                        pc9 pc9Var = xn5Var2.a;
                        int i19 = xn5Var2.e;
                        long[] jArr2 = wc9Var2.c;
                        int[] iArr = wc9Var2.d;
                        long j19 = jArr2[i19] + this.A;
                        int i20 = iArr[i19];
                        ig9 ig9Var = xn5Var2.d;
                        long j20 = (j19 - position5) + this.r;
                        if (j20 < 0 || j20 >= 262144) {
                            nkVar.a = j19;
                            return 1;
                        }
                        boolean z6 = pc9Var.h;
                        int i21 = pc9Var.k;
                        jx2 jx2Var = pc9Var.g;
                        if (z6) {
                            j20 += 8;
                            i20 -= 8;
                        }
                        int i22 = i20;
                        en2Var.w((int) j20);
                        String str = jx2Var.o;
                        String str2 = jx2Var.o;
                        if (!Objects.equals(str, "video/avc") ? !(!Objects.equals(str2, "video/hevc") || (i7 & 128) == 0) : (i7 & 32) != 0) {
                            c2 = 1;
                            this.u = true;
                        } else {
                            c2 = 1;
                        }
                        if (i21 != 0) {
                            i86 i86Var6 = this.e;
                            byte[] bArr = i86Var6.a;
                            bArr[0] = 0;
                            bArr[c2] = 0;
                            bArr[c] = 0;
                            int i23 = 4 - i21;
                            int i24 = i22 + i23;
                            while (this.s < i24) {
                                int i25 = this.t;
                                if (i25 == 0) {
                                    if (this.u || oz.v0(jx2Var) + i21 > iArr[i19] - this.r) {
                                        i3 = i21;
                                        iV0 = 0;
                                    } else {
                                        iV0 = oz.v0(jx2Var);
                                        i3 = i21 + iV0;
                                    }
                                    en2Var.readFully(bArr, i23, i3);
                                    i2 = i24;
                                    this.r += i3;
                                    i86Var6.N(0);
                                    int iM3 = i86Var6.m();
                                    if (iM3 < 0) {
                                        throw m86.a(null, "Invalid NAL length");
                                    }
                                    this.t = iM3 - iV0;
                                    i86 i86Var7 = this.d;
                                    i86Var7.N(0);
                                    int i26 = iV0;
                                    vc9Var.e(4, i86Var7);
                                    this.s += 4;
                                    if (i26 > 0) {
                                        vc9Var.e(i26, i86Var6);
                                        this.s += i26;
                                        if (oz.r0(bArr, i26, jx2Var)) {
                                            this.u = true;
                                        }
                                    }
                                } else {
                                    i2 = i24;
                                    int iC = vc9Var.c(en2Var, i25, false);
                                    this.r += iC;
                                    this.s += iC;
                                    this.t -= iC;
                                }
                                i24 = i2;
                            }
                            i = i24;
                        } else {
                            if ("audio/ac4".equals(str2)) {
                                if (this.s == 0) {
                                    bi1.s(i22, i86Var2);
                                    vc9Var.e(7, i86Var2);
                                    this.s += 7;
                                }
                                i22 += 7;
                            } else if (xn5Var2.f != null && Objects.equals(str2, "audio/mpeg")) {
                                jx2 jx2Var2 = xn5Var2.f;
                                i86Var2.K(4);
                                en2Var.z(i86Var2.a, 0, 4);
                                en2Var.v();
                                fo5 fo5Var = new fo5();
                                vc9 vc9Var2 = xn5Var2.c;
                                if (fo5Var.a(i86Var2.m()) && !Objects.equals(jx2Var2.o, fo5Var.b)) {
                                    ix2 ix2VarA = jx2Var2.a();
                                    String str3 = fo5Var.b;
                                    str3.getClass();
                                    ix2VarA.n = tj5.k(str3);
                                    jx2Var2 = new jx2(ix2VarA);
                                }
                                vc9Var2.g(jx2Var2);
                                xn5Var2.f = null;
                            } else if (ig9Var != null) {
                                ig9Var.c(en2Var);
                            }
                            while (true) {
                                int i27 = this.s;
                                if (i27 >= i22) {
                                    break;
                                }
                                int iC2 = vc9Var.c(en2Var, i22 - i27, false);
                                this.r += iC2;
                                this.s += iC2;
                                this.t -= iC2;
                            }
                            i = i22;
                        }
                        long j21 = wc9Var2.f[i19];
                        int i28 = wc9Var2.g[i19];
                        if (!this.u) {
                            i28 |= 67108864;
                        }
                        int i29 = i28;
                        if (ig9Var != null) {
                            ig9Var.b(vc9Var, j21, i29, i, 0, null);
                            if (i19 + 1 == wc9Var2.b) {
                                ig9Var.a(vc9Var, null);
                            }
                        } else {
                            vc9Var.a(j21, i29, i, 0, null);
                        }
                        xn5Var2.e++;
                        this.q = -1;
                        this.r = 0;
                        this.s = 0;
                        this.t = 0;
                        this.u = false;
                        return 0;
                    }
                    if (i6 != 3) {
                        w57.m();
                        return 0;
                    }
                    nt7 nt7Var = this.i;
                    ArrayList arrayList = nt7Var.a;
                    byte b = nt7Var.b;
                    if (b != 0) {
                        if (b != 1) {
                            short s = 2817;
                            short s2 = 2816;
                            short s3 = 2192;
                            if (b != 2) {
                                if (b != 3) {
                                    w57.m();
                                    return 0;
                                }
                                long position6 = en2Var.getPosition();
                                int iF = (int) ((en2Var.f() - en2Var.getPosition()) - nt7Var.c);
                                i86 i86Var8 = new i86(iF);
                                en2Var.readFully(i86Var8.a, 0, iF);
                                int i30 = 0;
                                while (i30 < arrayList.size()) {
                                    mt7 mt7Var = (mt7) arrayList.get(i30);
                                    int i31 = i9;
                                    i86Var8.N((int) (mt7Var.a - position6));
                                    i86Var8.O(i8);
                                    int iO = i86Var8.o();
                                    Charset charset = StandardCharsets.UTF_8;
                                    int i32 = i31;
                                    String strY = i86Var8.y(iO, charset);
                                    switch (strY.hashCode()) {
                                        case -1711564334:
                                            if (!strY.equals("SlowMotion_Data")) {
                                                i5 = -1;
                                                break;
                                            } else {
                                                i5 = i32;
                                                break;
                                            }
                                        case -1332107749:
                                            if (strY.equals("Super_SlowMotion_Edit_Data")) {
                                                i5 = 1;
                                                break;
                                            }
                                            break;
                                        case -1251387154:
                                            if (strY.equals("Super_SlowMotion_Data")) {
                                                i5 = 2;
                                                break;
                                            }
                                            break;
                                        case -830665521:
                                            if (strY.equals("Super_SlowMotion_Deflickering_On")) {
                                                i5 = 3;
                                                break;
                                            }
                                            break;
                                        case 1760745220:
                                            if (strY.equals("Super_SlowMotion_BGM")) {
                                                i5 = 4;
                                                break;
                                            }
                                            break;
                                    }
                                    switch (i5) {
                                        case 0:
                                            c3 = 2192;
                                            break;
                                        case 1:
                                            c3 = 2819;
                                            break;
                                        case 2:
                                            c3 = 2816;
                                            break;
                                        case 3:
                                            c3 = 2820;
                                            break;
                                        case 4:
                                            c3 = 2817;
                                            break;
                                        default:
                                            throw m86.a(null, "Invalid SEF name");
                                    }
                                    int i33 = mt7Var.b - (iO + 8);
                                    if (c3 == 2192) {
                                        ArrayList arrayList2 = new ArrayList();
                                        List listQ = nt7.e.Q(i86Var8.y(i33, charset));
                                        int i34 = i32;
                                        while (i34 < listQ.size()) {
                                            List listQ2 = nt7.d.Q((CharSequence) listQ.get(i34));
                                            if (listQ2.size() != 3) {
                                                throw m86.a(null, null);
                                            }
                                            try {
                                                arrayList2.add(new s78(Long.parseLong((String) listQ2.get(i32)), Long.parseLong((String) listQ2.get(1)), 1 << (Integer.parseInt((String) listQ2.get(2)) - 1)));
                                                i34++;
                                                i32 = 0;
                                            } catch (NumberFormatException e) {
                                                throw m86.a(e, null);
                                            }
                                        }
                                        this.j.add(new t78(arrayList2));
                                    } else if (c3 != 2816 && c3 != 2817 && c3 != 2819 && c3 != 2820) {
                                        w57.m();
                                        return i32;
                                    }
                                    i30++;
                                    i9 = 0;
                                    i8 = 4;
                                }
                                nkVar.a = 0L;
                                i4 = 1;
                                j2 = 0;
                                j = 0;
                                if (j == j2) {
                                    return i4;
                                }
                                this.l = 0;
                                this.o = 0;
                                return i4;
                            }
                            long jF2 = en2Var.f();
                            int i35 = nt7Var.c - 20;
                            i86 i86Var9 = new i86(i35);
                            en2Var.readFully(i86Var9.a, 0, i35);
                            int i36 = 0;
                            while (i36 < i35 / 12) {
                                i86Var9.O(2);
                                short sQ = i86Var9.q();
                                if (sQ != s3 && sQ != s2 && sQ != s && sQ != 2819) {
                                    if (sQ != 2820) {
                                        i86Var9.O(8);
                                        i86Var = i86Var9;
                                    }
                                    i36++;
                                    i86Var9 = i86Var;
                                    s = 2817;
                                    s3 = 2192;
                                    s2 = 2816;
                                }
                                i86Var = i86Var9;
                                arrayList.add(new mt7((jF2 - nt7Var.c) - i86Var9.o(), i86Var.o()));
                                i36++;
                                i86Var9 = i86Var;
                                s = 2817;
                                s3 = 2192;
                                s2 = 2816;
                            }
                            if (arrayList.isEmpty()) {
                                nkVar.a = 0L;
                                j3 = 0;
                            } else {
                                nt7Var.b = (byte) 3;
                                j3 = ((mt7) arrayList.get(0)).a;
                                nkVar.a = j3;
                            }
                            j = j3;
                        } else {
                            i86 i86Var10 = new i86(8);
                            en2Var.readFully(i86Var10.a, 0, 8);
                            nt7Var.c = i86Var10.o() + 8;
                            if (i86Var10.m() != 1397048916) {
                                nkVar.a = 0L;
                                position = 0;
                            } else {
                                position = en2Var.getPosition() - (nt7Var.c - 12);
                                nkVar.a = position;
                                nt7Var.b = (byte) 2;
                            }
                            j = position;
                        }
                        i4 = 1;
                    } else {
                        long jF3 = en2Var.f();
                        long j22 = (jF3 == -1 || jF3 < 8) ? 0L : jF3 - 8;
                        nkVar.a = j22;
                        i4 = 1;
                        nt7Var.b = (byte) 1;
                        j = j22;
                    }
                    j2 = 0;
                    if (j == j2) {
                    }
                }
            }
            throw m86.b("Atom size less than header length (unsupported).");
        }
        return -1;
    }

    @Override // defpackage.dn2
    public final void d(long j, long j2) {
        this.h.clear();
        this.o = 0;
        this.q = -1;
        this.r = 0;
        this.s = 0;
        this.t = 0;
        this.u = false;
        this.z = false;
        if (j == 0) {
            if (this.l != 3) {
                this.l = 0;
                this.o = 0;
                return;
            } else {
                nt7 nt7Var = this.i;
                nt7Var.a.clear();
                nt7Var.b = (byte) 0;
                this.j.clear();
                return;
            }
        }
        for (xn5 xn5Var : this.C) {
            wc9 wc9Var = xn5Var.b;
            int iA = wc9Var.a(j2);
            if (iA == -1) {
                iA = wc9Var.b(j2);
            }
            xn5Var.e = iA;
            ig9 ig9Var = xn5Var.d;
            if (ig9Var != null) {
                ig9Var.b = false;
                ig9Var.c = 0;
            }
        }
    }

    @Override // defpackage.dn2
    public final List e() {
        return this.k;
    }

    @Override // defpackage.dn2
    public final void f(fn2 fn2Var) {
        if ((this.b & 16) == 0) {
            fn2Var = new eq2(fn2Var, this.a);
        }
        this.B = fn2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0134 A[EDGE_INSN: B:264:0x0134->B:74:0x0134 BREAK  A[LOOP:9: B:62:0x0102->B:72:0x012c], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x012c A[LOOP:9: B:62:0x0102->B:72:0x012c, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(long j) {
        int i;
        ArrayList arrayList;
        li5 li5VarF;
        boolean z;
        ArrayDeque arrayDeque;
        boolean z2;
        li5 li5VarK;
        li5 li5Var;
        boolean z3;
        long[][] jArr;
        ArrayList arrayList2;
        String str;
        boolean z4;
        ArrayList arrayList3;
        int i2;
        long j2;
        int i3;
        li5 li5Var2;
        li5 li5Var3;
        li5 li5Var4;
        ArrayList arrayList4;
        int i4;
        int i5;
        int i6;
        int i7;
        ji5 ji5Var;
        ji5 ji5Var2;
        ji5 ji5Var3;
        int i8;
        while (true) {
            ArrayDeque arrayDeque2 = this.h;
            int i9 = 0;
            if (arrayDeque2.isEmpty() || ((un5) arrayDeque2.peek()).Z != j) {
                break;
            }
            un5 un5Var = (un5) arrayDeque2.pop();
            if (un5Var.Y == 1836019574) {
                un5 un5VarD = un5Var.d(1835365473);
                ArrayList arrayList5 = new ArrayList();
                boolean z5 = this.c;
                long j3 = 0;
                int i10 = this.b;
                if (un5VarD != null) {
                    li5VarF = ne0.f(un5VarD);
                    if (this.y) {
                        li5VarF.getClass();
                        ji5[] ji5VarArr = li5VarF.a;
                        int length = ji5VarArr.length;
                        int i11 = 0;
                        while (true) {
                            if (i11 >= length) {
                                ji5Var2 = null;
                                break;
                            }
                            ji5 ji5Var4 = ji5VarArr[i11];
                            if (w75.class.isAssignableFrom(ji5Var4.getClass())) {
                                ji5Var2 = (ji5) w75.class.cast(ji5Var4);
                                if (!((w75) ji5Var2).a.equals("auxiliary.tracks.interleaved")) {
                                    ji5Var2 = null;
                                }
                                if (ji5Var2 != null) {
                                    break;
                                } else {
                                    i11++;
                                }
                            }
                        }
                        w75 w75Var = (w75) ji5Var2;
                        if (w75Var != null && w75Var.b[0] == 0) {
                            this.A = this.x + 16;
                        }
                        int length2 = ji5VarArr.length;
                        int i12 = 0;
                        while (true) {
                            if (i12 >= length2) {
                                ji5Var3 = null;
                                break;
                            }
                            ji5 ji5Var5 = ji5VarArr[i12];
                            if (w75.class.isAssignableFrom(ji5Var5.getClass())) {
                                ji5Var3 = (ji5) w75.class.cast(ji5Var5);
                                if (!((w75) ji5Var3).a.equals("auxiliary.tracks.map")) {
                                    ji5Var3 = null;
                                }
                                if (ji5Var3 != null) {
                                    break;
                                } else {
                                    i12++;
                                }
                            }
                        }
                        w75 w75Var2 = (w75) ji5Var3;
                        w75Var2.getClass();
                        ArrayList arrayListD = w75Var2.d();
                        ArrayList arrayList6 = new ArrayList(arrayListD.size());
                        for (int i13 = 0; i13 < arrayListD.size(); i13++) {
                            int iIntValue = ((Integer) arrayListD.get(i13)).intValue();
                            if (iIntValue == 0) {
                                i8 = 1;
                            } else if (iIntValue != 1) {
                                i8 = 3;
                                if (iIntValue != 2) {
                                    i8 = iIntValue != 3 ? 0 : 4;
                                }
                            } else {
                                i8 = 2;
                            }
                            arrayList6.add(Integer.valueOf(i8));
                        }
                        i = 0;
                        arrayList = arrayList6;
                    } else {
                        if (li5VarF == null || (i10 & 64) == 0) {
                            i = 0;
                        } else {
                            ji5[] ji5VarArr2 = li5VarF.a;
                            int length3 = ji5VarArr2.length;
                            int i14 = 0;
                            while (true) {
                                if (i14 >= length3) {
                                    i = i9;
                                    ji5Var = null;
                                    break;
                                }
                                ji5 ji5Var6 = ji5VarArr2[i14];
                                if (w75.class.isAssignableFrom(ji5Var6.getClass())) {
                                    ji5Var = (ji5) w75.class.cast(ji5Var6);
                                    i = i9;
                                    if (!((w75) ji5Var).a.equals("auxiliary.tracks.offset")) {
                                    }
                                    if (ji5Var == null) {
                                        break;
                                    }
                                    i14++;
                                    i9 = i;
                                } else {
                                    i = i9;
                                }
                                ji5Var = null;
                                if (ji5Var == null) {
                                }
                            }
                            w75 w75Var3 = (w75) ji5Var;
                            if (w75Var3 != null) {
                                long jG = new i86(w75Var3.b).G();
                                if (jG > 0) {
                                    this.x = jG;
                                    this.w = true;
                                    arrayDeque = arrayDeque2;
                                    z2 = true;
                                    z = z5;
                                    arrayDeque.clear();
                                    this.z = z2;
                                    if (this.w && !z) {
                                        this.l = 2;
                                    }
                                }
                            }
                        }
                        arrayList = arrayList5;
                    }
                } else {
                    i = 0;
                    arrayList = arrayList5;
                    li5VarF = null;
                }
                ArrayList arrayList7 = new ArrayList();
                boolean z6 = this.E == 1 ? 1 : i;
                g33 g33Var = new g33();
                vn5 vn5VarE = un5Var.e(1969517665);
                if (vn5VarE != null) {
                    li5VarK = ne0.k(vn5VarE);
                    g33Var.b(li5VarK);
                } else {
                    li5VarK = null;
                }
                vn5 vn5VarE2 = un5Var.e(1836476516);
                vn5VarE2.getClass();
                ji5[] ji5VarArr3 = new ji5[1];
                ji5VarArr3[i] = ne0.g(vn5VarE2.Z);
                li5 li5Var5 = new li5(ji5VarArr3);
                if ((i10 & 1) != 0) {
                    li5Var = li5Var5;
                    z3 = 1;
                } else {
                    li5Var = li5Var5;
                    z3 = i;
                }
                li5 li5Var6 = li5Var;
                li5 li5Var7 = li5VarK;
                ArrayList arrayListJ = ne0.j(un5Var, g33Var, -9223372036854775807L, null, z3, z6, new xg0((byte) 18), this.c);
                if (this.y) {
                    boolean z7 = arrayList.size() == arrayListJ.size() ? 1 : i;
                    Locale locale = Locale.US;
                    w02.K(wl1.l("The number of auxiliary track types from metadata (", arrayList.size(), ") is not same as the number of auxiliary tracks (", arrayListJ.size(), ")"), z7);
                }
                String strK = o32.K(arrayListJ);
                int i15 = i;
                int i16 = i15;
                long j4 = -9223372036854775807L;
                int size = -1;
                while (i15 < arrayListJ.size()) {
                    wc9 wc9Var = (wc9) arrayListJ.get(i15);
                    int i17 = wc9Var.b;
                    ArrayDeque arrayDeque3 = arrayDeque2;
                    long[] jArr2 = wc9Var.f;
                    pc9 pc9Var = wc9Var.a;
                    if (i17 == 0) {
                        arrayList3 = arrayList;
                        arrayList2 = arrayListJ;
                        str = strK;
                        i2 = i15;
                        arrayList4 = arrayList7;
                        z4 = z5;
                        li5Var3 = li5Var7;
                        li5Var4 = li5Var6;
                    } else {
                        arrayList2 = arrayListJ;
                        str = strK;
                        fn2 fn2Var = this.B;
                        int i18 = i16 + 1;
                        z4 = z5;
                        int i19 = pc9Var.b;
                        ArrayList arrayList8 = arrayList7;
                        jx2 jx2Var = pc9Var.g;
                        vc9 vc9VarE = fn2Var.E(i16, i19);
                        xn5 xn5Var = new xn5(pc9Var, wc9Var, vc9VarE);
                        long j5 = pc9Var.e;
                        if (j5 == -9223372036854775807L) {
                            j5 = wc9Var.i;
                        }
                        vc9VarE.d(j5);
                        long jMax = Math.max(j4, j5);
                        String str2 = jx2Var.o;
                        String str3 = jx2Var.o;
                        boolean zEquals = "audio/true-hd".equals(str2);
                        int i20 = wc9Var.e;
                        int i21 = zEquals ? i20 * 16 : i20 + 30;
                        ix2 ix2VarA = jx2Var.a();
                        ix2VarA.o = i21;
                        if (i19 == 2) {
                            int i22 = jx2Var.f;
                            if ((i10 & 8) != 0) {
                                i22 |= size == -1 ? 1 : 2;
                            }
                            int i23 = i22;
                            if (this.y) {
                                i7 = i23 | 32768;
                                arrayList3 = arrayList;
                                ix2VarA.g = ((Integer) arrayList.get(i15)).intValue();
                            } else {
                                arrayList3 = arrayList;
                                i7 = i23;
                            }
                            ix2VarA.f = i7;
                        } else {
                            arrayList3 = arrayList;
                        }
                        int[] iArr = wc9Var.h;
                        boolean z8 = wc9Var.j;
                        if (!tj5.j(str3) || jArr2.length <= 0) {
                            i2 = i15;
                        } else {
                            int iMin = Math.min(z8 ? wc9Var.b : iArr.length, 20);
                            w02.L(j5 != -9223372036854775807L ? 1 : i);
                            i2 = i15;
                            long jMin = Math.min(j5, 10000000L);
                            int i24 = i;
                            int i25 = i24;
                            int i26 = -1;
                            while (i24 < iMin) {
                                int i27 = z8 ? i24 : iArr[i24];
                                long j6 = jArr2[i27];
                                if (j6 > jMin) {
                                    break;
                                }
                                if (j6 >= 0) {
                                    i6 = iMin;
                                    int i28 = wc9Var.d[i27];
                                    if (i28 > i25) {
                                        i25 = i28;
                                        i26 = i27;
                                    }
                                } else {
                                    i6 = iMin;
                                }
                                i24++;
                                iMin = i6;
                            }
                            if (i26 != -1) {
                                j2 = jArr2[i26];
                            }
                            if (j2 == -9223372036854775807L) {
                                f99 f99Var = new f99(j2);
                                i3 = 1;
                                ji5[] ji5VarArr4 = new ji5[1];
                                ji5VarArr4[i] = f99Var;
                                li5Var2 = new li5(ji5VarArr4);
                            } else {
                                i3 = 1;
                                li5Var2 = null;
                            }
                            if (i19 == i3 && (i4 = g33Var.a) != -1 && (i5 = g33Var.b) != -1) {
                                ix2VarA.I = i4;
                                ix2VarA.J = i5;
                            }
                            li5 li5Var8 = jx2Var.l;
                            ArrayList arrayList9 = this.j;
                            li5 li5Var9 = !arrayList9.isEmpty() ? null : new li5(arrayList9);
                            li5Var3 = li5Var7;
                            li5Var4 = li5Var6;
                            s22.k0(i19, li5VarF, ix2VarA, li5Var8, li5Var9, li5Var3, li5Var4, li5Var2);
                            ix2VarA.m = tj5.k(str);
                            if (Objects.equals(str3, "audio/mpeg")) {
                                fo0.v(ix2VarA, xn5Var.c);
                            } else {
                                xn5Var.f = new jx2(ix2VarA);
                            }
                            if (i19 == 2 && size == -1) {
                                size = arrayList8.size();
                            }
                            arrayList4 = arrayList8;
                            arrayList4.add(xn5Var);
                            i16 = i18;
                            j4 = jMax;
                        }
                        j2 = -9223372036854775807L;
                        if (j2 == -9223372036854775807L) {
                        }
                        if (i19 == i3) {
                            ix2VarA.I = i4;
                            ix2VarA.J = i5;
                        }
                        li5 li5Var82 = jx2Var.l;
                        ArrayList arrayList92 = this.j;
                        if (!arrayList92.isEmpty()) {
                        }
                        li5Var3 = li5Var7;
                        li5Var4 = li5Var6;
                        s22.k0(i19, li5VarF, ix2VarA, li5Var82, li5Var9, li5Var3, li5Var4, li5Var2);
                        ix2VarA.m = tj5.k(str);
                        if (Objects.equals(str3, "audio/mpeg")) {
                        }
                        if (i19 == 2) {
                            size = arrayList8.size();
                        }
                        arrayList4 = arrayList8;
                        arrayList4.add(xn5Var);
                        i16 = i18;
                        j4 = jMax;
                    }
                    arrayList7 = arrayList4;
                    li5Var7 = li5Var3;
                    li5Var6 = li5Var4;
                    arrayDeque2 = arrayDeque3;
                    arrayListJ = arrayList2;
                    z5 = z4;
                    arrayList = arrayList3;
                    i15 = i2 + 1;
                    strK = str;
                }
                arrayDeque = arrayDeque2;
                z = z5;
                int i29 = -1;
                boolean z9 = true;
                xn5[] xn5VarArr = (xn5[]) arrayList7.toArray(new xn5[i]);
                this.C = xn5VarArr;
                if (z) {
                    jArr = null;
                } else {
                    jArr = new long[xn5VarArr.length][];
                    int[] iArr2 = new int[xn5VarArr.length];
                    long[] jArr3 = new long[xn5VarArr.length];
                    boolean[] zArr = new boolean[xn5VarArr.length];
                    for (int i30 = 0; i30 < xn5VarArr.length; i30++) {
                        jArr[i30] = new long[xn5VarArr[i30].b.b];
                        jArr3[i30] = xn5VarArr[i30].b.f[0];
                    }
                    int i31 = 0;
                    while (i31 < xn5VarArr.length) {
                        long j7 = Long.MAX_VALUE;
                        int i32 = i29;
                        for (int i33 = 0; i33 < xn5VarArr.length; i33++) {
                            if (!zArr[i33]) {
                                long j8 = jArr3[i33];
                                if (j8 <= j7) {
                                    i32 = i33;
                                    j7 = j8;
                                }
                            }
                        }
                        int i34 = iArr2[i32];
                        long[] jArr4 = jArr[i32];
                        jArr4[i34] = j3;
                        wc9 wc9Var2 = xn5VarArr[i32].b;
                        boolean z10 = z9;
                        int[] iArr3 = iArr2;
                        j3 += wc9Var2.d[i34];
                        int i35 = i34 + 1;
                        iArr3[i32] = i35;
                        if (i35 < jArr4.length) {
                            jArr3[i32] = wc9Var2.f[i35];
                        } else {
                            zArr[i32] = z10;
                            i31++;
                        }
                        iArr2 = iArr3;
                        z9 = z10;
                        i29 = -1;
                    }
                }
                z2 = z9;
                this.D = jArr;
                this.B.r();
                this.B.H(new wn5(j4, this.C, size));
                arrayDeque.clear();
                this.z = z2;
                if (this.w) {
                }
            } else if (!arrayDeque2.isEmpty()) {
                ((un5) arrayDeque2.peek()).i0.add(un5Var);
            }
        }
        if (this.l != 2) {
            this.l = 0;
            this.o = 0;
        }
    }

    @Override // defpackage.dn2
    public final void a() {
    }
}
