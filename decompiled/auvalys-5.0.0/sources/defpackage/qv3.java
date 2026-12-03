package defpackage;

import android.os.SystemClock;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class qv3 {
    public static final rb2 a = new rb2(new do3((byte) 7), (byte) 1);
    public static final rb2 b = new rb2(new do3((byte) 8), (byte) 1);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x05b9  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x05cf  */
    /* JADX WARN: Removed duplicated region for block: B:259:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0117  */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v35, types: [int] */
    /* JADX WARN: Type inference failed for: r3v68 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final String str, final f13 f13Var, hl3 hl3Var, String str2, Boolean bool, boolean z, boolean z2, boolean z3, long j, aw2 aw2Var, v13 v13Var, x13 x13Var, lf1 lf1Var, final int i, final int i2, final int i3) {
        int i4;
        hl3 hl3Var2;
        int i5;
        String str3;
        int i6;
        Boolean bool2;
        int i7;
        boolean z4;
        int i8;
        final boolean z5;
        int i9;
        final boolean z6;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        final v13 v13Var2;
        final boolean z7;
        final hl3 hl3Var3;
        final String str4;
        final Boolean bool3;
        final long j2;
        final aw2 aw2Var2;
        final x13 x13Var2;
        b33 b33Var;
        zb7 zb7VarU;
        boolean z8;
        boolean z9;
        long j3;
        k76 k76Var;
        long j4;
        boolean z10;
        ll5 ll5VarY;
        il5 il5Var;
        aq5 aq5Var;
        boolean z11;
        Boolean bool4;
        boolean z12;
        ?? r3;
        ne1 ne1Var;
        b33 b33Var2;
        il5 il5Var2;
        String str5;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        b33 b33Var3;
        str.getClass();
        f13Var.getClass();
        b33 b33Var4 = (b33) lf1Var;
        b33Var4.c0(-503958311);
        if ((i & 6) == 0) {
            i4 = (b33Var4.g(str) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= b33Var4.i(f13Var) ? 32 : 16;
        }
        int i20 = i3 & 4;
        if (i20 != 0) {
            i4 |= 384;
        } else {
            if ((i & 384) == 0) {
                hl3Var2 = hl3Var;
                i4 |= b33Var4.g(hl3Var2) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 == 0) {
                i4 |= 3072;
            } else {
                if ((i & 3072) == 0) {
                    str3 = str2;
                    i4 |= b33Var4.g(str3) ? 2048 : 1024;
                }
                i6 = i3 & 16;
                if (i6 != 0) {
                    i4 |= 24576;
                } else {
                    if ((i & 24576) == 0) {
                        bool2 = bool;
                        i4 |= b33Var4.g(bool2) ? 16384 : 8192;
                    }
                    i7 = i3 & 32;
                    if (i7 == 0) {
                        i4 |= 196608;
                        z4 = z;
                    } else {
                        z4 = z;
                        if ((i & 196608) == 0) {
                            i4 |= b33Var4.h(z4) ? 131072 : 65536;
                        }
                    }
                    i8 = i3 & 64;
                    if (i8 == 0) {
                        i4 |= 1572864;
                        z5 = z2;
                    } else {
                        z5 = z2;
                        if ((i & 1572864) == 0) {
                            i4 |= b33Var4.h(z5) ? 1048576 : 524288;
                        }
                    }
                    i9 = i3 & 128;
                    if (i9 == 0) {
                        i4 |= 12582912;
                        z6 = z3;
                    } else {
                        z6 = z3;
                        if ((i & 12582912) == 0) {
                            i4 |= b33Var4.h(z6) ? 8388608 : 4194304;
                        }
                    }
                    i10 = i3 & 256;
                    if (i10 == 0) {
                        i4 |= 100663296;
                    } else {
                        if ((i & 100663296) == 0) {
                            i11 = i10;
                            i12 = i4 | (b33Var4.f(j) ? 67108864 : 33554432);
                        }
                        i13 = i3 & 512;
                        if (i13 == 0) {
                            if ((805306368 & i) == 0) {
                                i12 |= b33Var4.g(aw2Var) ? 536870912 : 268435456;
                            }
                            i14 = i12;
                            i15 = i3 & 1024;
                            if (i15 == 0) {
                                i17 = i2 | 6;
                                i16 = i15;
                            } else if ((i2 & 6) == 0) {
                                i16 = i15;
                                i17 = i2 | (b33Var4.i(v13Var) ? 4 : 2);
                            } else {
                                i16 = i15;
                                i17 = i2;
                            }
                            i18 = i3 & 2048;
                            if (i18 == 0) {
                                i17 |= 48;
                            } else if ((i2 & 48) == 0) {
                                i17 |= b33Var4.i(x13Var) ? 32 : 16;
                            }
                            i19 = i17;
                            if (b33Var4.S(i14 & 1, (i14 & 306783379) == 306783378 || (i19 & 19) != 18)) {
                                b33 b33Var5 = b33Var4;
                                b33Var5.V();
                                v13Var2 = v13Var;
                                z7 = z4;
                                hl3Var3 = hl3Var2;
                                str4 = str3;
                                bool3 = bool2;
                                j2 = j;
                                aw2Var2 = aw2Var;
                                x13Var2 = x13Var;
                                b33Var = b33Var5;
                            } else {
                                if (i20 != 0) {
                                    hl3Var2 = null;
                                }
                                if (i5 != 0) {
                                    str3 = null;
                                }
                                if (i6 != 0) {
                                    bool2 = null;
                                }
                                if (i7 != 0) {
                                    z4 = true;
                                }
                                if (i8 != 0) {
                                    z5 = false;
                                }
                                if (i9 != 0) {
                                    z6 = true;
                                }
                                long jD = i11 != 0 ? k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u) : j;
                                aw2 aw2Var3 = i13 != 0 ? null : aw2Var;
                                v13 v13Var3 = i16 != 0 ? null : v13Var;
                                x13 x13Var3 = i18 != 0 ? null : x13Var;
                                k76 k76Var2 = (k76) b33Var4.k(i89.a);
                                if (z5) {
                                    j3 = k76Var2.n ? -205359566290944L : -216397632241664L;
                                    z8 = z5;
                                    z9 = z6;
                                } else {
                                    z8 = z5;
                                    z9 = z6;
                                    j3 = !di9.a(jD, k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u)) ? jD : k76Var2.e;
                                }
                                Object objP = b33Var4.P();
                                zh0 zh0Var = kf1.a;
                                if (objP == zh0Var) {
                                    objP = fo0.h(b33Var4);
                                }
                                aq5 aq5Var2 = (aq5) objP;
                                il5 il5Var3 = il5.b;
                                if (bool2 == null || !z4) {
                                    k76Var = k76Var2;
                                    boolean z17 = z9;
                                    if (bool2 != null) {
                                        b33Var4.b0(1784551306);
                                        boolean zBooleanValue = bool2.booleanValue();
                                        j4 = jD;
                                        zi7 zi7Var = new zi7(1);
                                        boolean z18 = (i14 & 112) == 32;
                                        Object objP2 = b33Var4.P();
                                        if (z18 || objP2 == zh0Var) {
                                            objP2 = new m60(f13Var, (byte) 5);
                                            b33Var4.k0(objP2);
                                        }
                                        ll5VarY = k75.w0(il5Var3, zBooleanValue, aq5Var2, null, z17, zi7Var, (h13) objP2);
                                        z10 = z17;
                                        b33Var4.q(false);
                                        aq5Var = aq5Var2;
                                        il5Var = il5Var3;
                                    } else {
                                        j4 = jD;
                                        z10 = z17;
                                        b33Var4.b0(1027402480);
                                        b33Var4.q(false);
                                        ll5VarY = eh9.Y(il5Var3, aq5Var2, null, z10, null, new zi7(0), f13Var, 8);
                                        il5Var = il5Var3;
                                        aq5Var = aq5Var2;
                                    }
                                } else {
                                    b33Var4.b0(1784376962);
                                    b33Var4.q(false);
                                    k76Var = k76Var2;
                                    ll5VarY = k75.q0(il5Var3, bool2.booleanValue(), aq5Var2, null, z9, new zi7(3), f13Var);
                                    il5Var = il5Var3;
                                    j4 = jD;
                                    aq5Var = aq5Var2;
                                    z10 = z9;
                                }
                                boolean z19 = z4;
                                hl3 hl3Var4 = hl3Var2;
                                String str6 = str3;
                                ll5 ll5VarC = cw3.e(l68.j(l68.f(il5Var, 1.0f), 44.0f, 0.0f, 2), aq5Var, b33Var4, 48).c(ll5VarY);
                                boolean z20 = (i14 & 29360128) == 8388608;
                                Object objP3 = b33Var4.P();
                                byte b2 = 9;
                                if (z20 || objP3 == zh0Var) {
                                    objP3 = new x10(b2, z10);
                                    b33Var4.k0(objP3);
                                }
                                ll5 ll5VarI0 = rr5.i0(yd5.C(ll5VarC, (h13) objP3), bool2 != null ? 10.0f : 16.0f, 10.0f, 16.0f, 10.0f);
                                el7 el7VarA = cl7.a(rw.c, t.t0, b33Var4, 48);
                                int iHashCode = Long.hashCode(b33Var4.U);
                                sb6 sb6VarM = b33Var4.m();
                                ll5 ll5VarB = bi1.B(b33Var4, ll5VarI0);
                                ff1.l.getClass();
                                b33Var4.e0();
                                boolean z21 = b33Var4.T;
                                do3 do3Var = p74.W0;
                                if (z21) {
                                    b33Var4.l(do3Var);
                                } else {
                                    b33Var4.n0();
                                }
                                ne1 ne1Var2 = t.O0;
                                nl8.B(b33Var4, ne1Var2, el7VarA);
                                ne1 ne1Var3 = t.N0;
                                nl8.B(b33Var4, ne1Var3, sb6VarM);
                                Integer numValueOf = Integer.valueOf(iHashCode);
                                ne1 ne1Var4 = t.P0;
                                nl8.B(b33Var4, ne1Var4, numValueOf);
                                nl8.y(b33Var4);
                                ne1 ne1Var5 = t.M0;
                                nl8.B(b33Var4, ne1Var5, ll5VarB);
                                if (bool2 != null) {
                                    b33Var4.b0(1821989365);
                                    ll5 ll5VarO = l68.o(il5Var, 26.0f);
                                    z11 = z10;
                                    b85 b85VarC = de0.c(t.m0, false);
                                    int iHashCode2 = Long.hashCode(b33Var4.U);
                                    sb6 sb6VarM2 = b33Var4.m();
                                    ll5 ll5VarB2 = bi1.B(b33Var4, ll5VarO);
                                    b33Var4.e0();
                                    bool4 = bool2;
                                    if (b33Var4.T) {
                                        b33Var4.l(do3Var);
                                    } else {
                                        b33Var4.n0();
                                    }
                                    nl8.B(b33Var4, ne1Var2, b85VarC);
                                    ne1Var = ne1Var3;
                                    nl8.B(b33Var4, ne1Var, sb6VarM2);
                                    fo0.t(iHashCode2, b33Var4, ne1Var4, b33Var4);
                                    nl8.B(b33Var4, ne1Var5, ll5VarB2);
                                    if (bool4.booleanValue()) {
                                        b33Var4.b0(-1517852738);
                                        e86 e86Var = di3.a;
                                        fi3.a(wl1.f(null, "check"), null, l68.m(il5Var, 18.0f), j3, b33Var4, 432, 0);
                                        b33Var3 = b33Var4;
                                        z16 = false;
                                    } else {
                                        b33 b33Var6 = b33Var4;
                                        z16 = false;
                                        b33Var6.b0(-1517785468);
                                        b33Var3 = b33Var6;
                                    }
                                    b33Var3.q(z16);
                                    z12 = true;
                                    b33Var3.q(true);
                                    b33Var3.q(z16);
                                    b33Var2 = b33Var3;
                                    r3 = z16;
                                } else {
                                    b33 b33Var7 = b33Var4;
                                    z11 = z10;
                                    bool4 = bool2;
                                    z12 = true;
                                    r3 = 0;
                                    ne1Var = ne1Var3;
                                    b33Var7.b0(1822189253);
                                    b33Var7.q(false);
                                    b33Var2 = b33Var7;
                                }
                                gl7 gl7Var = gl7.a;
                                ll5 ll5VarA = gl7Var.a(il5Var, 1.0f, z12);
                                ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var2, r3);
                                int iHashCode3 = Long.hashCode(b33Var2.U);
                                sb6 sb6VarM3 = b33Var2.m();
                                ll5 ll5VarB3 = bi1.B(b33Var2, ll5VarA);
                                b33Var2.e0();
                                il5 il5Var4 = il5Var;
                                if (b33Var2.T) {
                                    b33Var2.l(do3Var);
                                } else {
                                    b33Var2.n0();
                                }
                                nl8.B(b33Var2, ne1Var2, ka1VarA);
                                nl8.B(b33Var2, ne1Var, sb6VarM3);
                                fo0.t(iHashCode3, b33Var2, ne1Var4, b33Var2);
                                nl8.B(b33Var2, ne1Var5, ll5VarB3);
                                b89 b89VarN = y32.N(b33Var2);
                                if (aw2Var3 != null) {
                                    b89VarN = b89.a(b89VarN, 0L, 0L, null, null, aw2Var3, null, 0L, null, 0, 0L, null, 0, 16777183);
                                }
                                z69.b(str, null, j3, 0L, null, 0L, null, 0L, 2, false, 2, 0, b89VarN, b33Var2, i14 & 14, 24960, 110586);
                                long j5 = j3;
                                if (str6 == null || str6.length() == 0) {
                                    il5Var2 = il5Var4;
                                    str5 = str6;
                                    z13 = false;
                                    b33Var2.b0(-371720241);
                                } else {
                                    b33Var2.b0(-371861508);
                                    il5Var2 = il5Var4;
                                    str5 = str6;
                                    z69.b(str5, rr5.j0(il5Var4, 0.0f, 1.0f, 0.0f, 0.0f, 13), k76Var.f, 0L, null, 0L, null, 0L, 2, false, 2, 0, y32.O(b33Var2), b33Var2, ((i14 >> 9) & 14) | 48, 24960, 110584);
                                    z13 = false;
                                }
                                b33Var2.q(z13);
                                b33Var2.q(true);
                                if (x13Var3 == null) {
                                    b33Var2.b0(1822625112);
                                } else {
                                    b33Var2.b0(-1465226295);
                                    x13Var3.d(gl7Var, b33Var2, Integer.valueOf((i19 & 112) | 6));
                                }
                                b33Var2.q(z13);
                                if (hl3Var4 == null && v13Var3 == null) {
                                    b33Var2.b0(1822952101);
                                    b33Var2.q(z13);
                                    z15 = true;
                                } else {
                                    fo0.s(12.0f, 1822694553, b33Var2, b33Var2, il5Var2);
                                    ll5 ll5VarM = l68.m(il5Var2, 22.0f);
                                    b85 b85VarC2 = de0.c(t.n0, z13);
                                    il5 il5Var5 = il5Var2;
                                    int iHashCode4 = Long.hashCode(b33Var2.U);
                                    sb6 sb6VarM4 = b33Var2.m();
                                    ll5 ll5VarB4 = bi1.B(b33Var2, ll5VarM);
                                    b33Var2.e0();
                                    if (b33Var2.T) {
                                        b33Var2.l(do3Var);
                                    } else {
                                        b33Var2.n0();
                                    }
                                    nl8.B(b33Var2, ne1Var2, b85VarC2);
                                    nl8.B(b33Var2, ne1Var, sb6VarM4);
                                    fo0.t(iHashCode4, b33Var2, ne1Var4, b33Var2);
                                    nl8.B(b33Var2, ne1Var5, ll5VarB4);
                                    if (v13Var3 != null) {
                                        b33Var2.b0(991853378);
                                        v13Var3.l(b33Var2, Integer.valueOf(i19 & 14));
                                        z14 = false;
                                    } else {
                                        z14 = false;
                                        b33Var2.b0(682704046);
                                        hl3Var4.getClass();
                                        fi3.a(hl3Var4, null, l68.m(il5Var5, 21.0f), j5, b33Var2, 432, 0);
                                    }
                                    b33Var2.q(z14);
                                    z15 = true;
                                    b33Var2.q(true);
                                    b33Var2.q(z14);
                                }
                                b33Var2.q(z15);
                                x13Var2 = x13Var3;
                                str4 = str5;
                                aw2Var2 = aw2Var3;
                                z5 = z8;
                                z7 = z19;
                                hl3Var3 = hl3Var4;
                                z6 = z11;
                                bool3 = bool4;
                                v13Var2 = v13Var3;
                                j2 = j4;
                                b33Var = b33Var2;
                            }
                            zb7VarU = b33Var.u();
                            if (zb7VarU == null) {
                                zb7VarU.d = new v13() { // from class: ev3
                                    @Override // defpackage.v13
                                    public final Object l(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        int iT0 = o42.t0(i | 1);
                                        int iT02 = o42.t0(i2);
                                        qv3.a(str, f13Var, hl3Var3, str4, bool3, z7, z5, z6, j2, aw2Var2, v13Var2, x13Var2, (lf1) obj, iT0, iT02, i3);
                                        return dj9.a;
                                    }
                                };
                                return;
                            }
                            return;
                        }
                        i12 |= 805306368;
                        i14 = i12;
                        i15 = i3 & 1024;
                        if (i15 == 0) {
                        }
                        i18 = i3 & 2048;
                        if (i18 == 0) {
                        }
                        i19 = i17;
                        if (b33Var4.S(i14 & 1, (i14 & 306783379) == 306783378 || (i19 & 19) != 18)) {
                        }
                        zb7VarU = b33Var.u();
                        if (zb7VarU == null) {
                        }
                    }
                    i11 = i10;
                    i12 = i4;
                    i13 = i3 & 512;
                    if (i13 == 0) {
                    }
                    i14 = i12;
                    i15 = i3 & 1024;
                    if (i15 == 0) {
                    }
                    i18 = i3 & 2048;
                    if (i18 == 0) {
                    }
                    i19 = i17;
                    if (b33Var4.S(i14 & 1, (i14 & 306783379) == 306783378 || (i19 & 19) != 18)) {
                    }
                    zb7VarU = b33Var.u();
                    if (zb7VarU == null) {
                    }
                }
                bool2 = bool;
                i7 = i3 & 32;
                if (i7 == 0) {
                }
                i8 = i3 & 64;
                if (i8 == 0) {
                }
                i9 = i3 & 128;
                if (i9 == 0) {
                }
                i10 = i3 & 256;
                if (i10 == 0) {
                }
                i11 = i10;
                i12 = i4;
                i13 = i3 & 512;
                if (i13 == 0) {
                }
                i14 = i12;
                i15 = i3 & 1024;
                if (i15 == 0) {
                }
                i18 = i3 & 2048;
                if (i18 == 0) {
                }
                i19 = i17;
                if (b33Var4.S(i14 & 1, (i14 & 306783379) == 306783378 || (i19 & 19) != 18)) {
                }
                zb7VarU = b33Var.u();
                if (zb7VarU == null) {
                }
            }
            str3 = str2;
            i6 = i3 & 16;
            if (i6 != 0) {
            }
            bool2 = bool;
            i7 = i3 & 32;
            if (i7 == 0) {
            }
            i8 = i3 & 64;
            if (i8 == 0) {
            }
            i9 = i3 & 128;
            if (i9 == 0) {
            }
            i10 = i3 & 256;
            if (i10 == 0) {
            }
            i11 = i10;
            i12 = i4;
            i13 = i3 & 512;
            if (i13 == 0) {
            }
            i14 = i12;
            i15 = i3 & 1024;
            if (i15 == 0) {
            }
            i18 = i3 & 2048;
            if (i18 == 0) {
            }
            i19 = i17;
            if (b33Var4.S(i14 & 1, (i14 & 306783379) == 306783378 || (i19 & 19) != 18)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
            }
        }
        hl3Var2 = hl3Var;
        i5 = i3 & 8;
        if (i5 == 0) {
        }
        str3 = str2;
        i6 = i3 & 16;
        if (i6 != 0) {
        }
        bool2 = bool;
        i7 = i3 & 32;
        if (i7 == 0) {
        }
        i8 = i3 & 64;
        if (i8 == 0) {
        }
        i9 = i3 & 128;
        if (i9 == 0) {
        }
        i10 = i3 & 256;
        if (i10 == 0) {
        }
        i11 = i10;
        i12 = i4;
        i13 = i3 & 512;
        if (i13 == 0) {
        }
        i14 = i12;
        i15 = i3 & 1024;
        if (i15 == 0) {
        }
        i18 = i3 & 2048;
        if (i18 == 0) {
        }
        i19 = i17;
        if (b33Var4.S(i14 & 1, (i14 & 306783379) == 306783378 || (i19 & 19) != 18)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final void b(String str, lf1 lf1Var, int i) {
        b33 b33Var;
        str.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1685750210);
        int i2 = i | (b33Var2.g(str) ? 4 : 2);
        if (b33Var2.S(i2 & 1, (i2 & 3) != 2)) {
            b33Var = b33Var2;
            z69.b(str, rr5.g0(l68.f(il5.b, 1.0f), 16.0f, 9.0f), ((k76) b33Var2.k(i89.a)).f, 0L, null, 0L, new k39(3), 0L, 2, false, 2, 0, b89.a(((dh9) b33Var2.k(i89.b)).d, 0L, hk8.h(13), null, null, null, null, hk8.h(0), null, 0, hk8.h(18), null, 0, 16646013), b33Var, (i2 & 14) | 48, 24960, 109560);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new s01((byte) 9, i, str);
        }
    }

    public static final void c(final List list, int i, lf1 lf1Var, final int i2, final int i3) {
        int i4;
        final int i5;
        zb7 zb7VarU;
        v13 v13Var;
        int i6;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-413674549);
        if ((i2 & 6) == 0) {
            i4 = ((i2 & 8) == 0 ? b33Var.g(list) : b33Var.i(list) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if (b33Var.S(i4 & 1, (i4 & 3) != 2)) {
            if ((i3 & 2) != 0) {
                i6 = i4;
                i5 = 4;
            } else {
                i6 = i4;
                i5 = i;
            }
            if (list.isEmpty()) {
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    final byte b2 = 0;
                    v13Var = new v13() { // from class: kv3
                        @Override // defpackage.v13
                        public final Object l(Object obj, Object obj2) {
                            byte b3 = b2;
                            dj9 dj9Var = dj9.a;
                            byte b4 = i3;
                            int i7 = i2;
                            int i8 = i5;
                            List list2 = list;
                            lf1 lf1Var2 = (lf1) obj;
                            ((Integer) obj2).getClass();
                            switch (b3) {
                                case 0:
                                    qv3.c(list2, i8, lf1Var2, o42.t0(i7 | 1), b4);
                                    break;
                                default:
                                    qv3.c(list2, i8, lf1Var2, o42.t0(i7 | 1), b4);
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    zb7VarU.d = v13Var;
                }
                return;
            }
            g(0, b33Var);
            f(list, null, b33Var, i6 & 14);
            g(0, b33Var);
        } else {
            b33Var.V();
            i5 = i;
        }
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            final byte b3 = 1;
            v13Var = new v13() { // from class: kv3
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    byte b32 = b3;
                    dj9 dj9Var = dj9.a;
                    byte b4 = i3;
                    int i7 = i2;
                    int i8 = i5;
                    List list2 = list;
                    lf1 lf1Var2 = (lf1) obj;
                    ((Integer) obj2).getClass();
                    switch (b32) {
                        case 0:
                            qv3.c(list2, i8, lf1Var2, o42.t0(i7 | 1), b4);
                            break;
                        default:
                            qv3.c(list2, i8, lf1Var2, o42.t0(i7 | 1), b4);
                            break;
                    }
                    return dj9Var;
                }
            };
            zb7VarU.d = v13Var;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:157:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(final f13 f13Var, ah5 ah5Var, float f, boolean z, v13 v13Var, f13 f13Var2, p08 p08Var, final ce1 ce1Var, lf1 lf1Var, final int i, final int i2) {
        int i3;
        ah5 ah5Var2;
        float f2;
        int i4;
        boolean zBooleanValue;
        int i5;
        v13 v13Var2;
        int i6;
        f13 f13Var3;
        int i7;
        p08 p08Var2;
        int i8;
        final float f3;
        final boolean z2;
        v13 v13Var3;
        final f13 f13Var4;
        final p08 p08Var3;
        zb7 zb7VarU;
        float f4;
        boolean z3;
        f13 f13Var5;
        p08 p08Var4;
        boolean z4;
        Object objP;
        im1 im1Var;
        Object objP2;
        um umVar;
        Object objP3;
        um umVar2;
        Object objP4;
        zq5 zq5Var;
        zq5 zq5VarT;
        Object objP5;
        boolean zI;
        Object objP6;
        boolean zI2;
        Object objP7;
        Object obj = kf1.a;
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-97507031);
        if ((i & 6) == 0) {
            i3 = (b33Var.i(f13Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i9 = i2 & 2;
        if (i9 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                ah5Var2 = ah5Var;
                i3 |= b33Var.g(ah5Var2) ? 32 : 16;
            }
            if ((i & 384) != 0) {
                if ((i2 & 4) == 0) {
                    f2 = f;
                    int i10 = b33Var.d(f2) ? 256 : 128;
                    i3 |= i10;
                } else {
                    f2 = f;
                }
                i3 |= i10;
            } else {
                f2 = f;
            }
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else {
                if ((i & 3072) == 0) {
                    zBooleanValue = z;
                    i3 |= b33Var.h(zBooleanValue) ? 2048 : 1024;
                }
                i5 = i2 & 16;
                if (i5 != 0) {
                    i3 |= 24576;
                } else {
                    if ((i & 24576) == 0) {
                        v13Var2 = v13Var;
                        i3 |= b33Var.i(v13Var2) ? 16384 : 8192;
                    }
                    i6 = i2 & 32;
                    if (i6 == 0) {
                        i3 |= 196608;
                    } else {
                        if ((196608 & i) == 0) {
                            f13Var3 = f13Var2;
                            i3 |= b33Var.i(f13Var3) ? 131072 : 65536;
                        }
                        i7 = i2 & 64;
                        if (i7 == 0) {
                            if ((1572864 & i) == 0) {
                                p08Var2 = p08Var;
                                i3 |= b33Var.g(p08Var2) ? 1048576 : 524288;
                            }
                            int i11 = i3;
                            if ((i & 12582912) != 0) {
                                i8 = i11 | (b33Var.i(ce1Var) ? 8388608 : 4194304);
                            } else {
                                i8 = i11;
                            }
                            boolean z5 = false;
                            if (b33Var.S(i8 & 1, (i8 & 4793491) == 4793490)) {
                                b33Var.V();
                                f3 = f2;
                                z2 = zBooleanValue;
                                v13Var3 = v13Var2;
                                f13Var4 = f13Var3;
                                p08Var3 = p08Var2;
                            } else {
                                b33Var.X();
                                if ((i & 1) == 0 || b33Var.B()) {
                                    if (i9 != 0) {
                                        ah5Var2 = null;
                                    }
                                    if ((i2 & 4) != 0) {
                                        f2 = 250.0f;
                                    }
                                    if (i4 != 0) {
                                        Object objP8 = b33Var.P();
                                        if (objP8 == obj) {
                                            if (ah5Var2 == null && e32.j && SystemClock.uptimeMillis() - e32.i >= 300) {
                                                z5 = true;
                                            }
                                            objP8 = Boolean.valueOf(z5);
                                            b33Var.k0(objP8);
                                        }
                                        zBooleanValue = ((Boolean) objP8).booleanValue();
                                    }
                                    if (i5 != 0) {
                                        v13Var2 = null;
                                    }
                                    if (i6 != 0) {
                                        f13Var3 = null;
                                    }
                                    f4 = f2;
                                    z3 = zBooleanValue;
                                    v13Var3 = v13Var2;
                                    f13Var5 = f13Var3;
                                    if (i7 != 0) {
                                        p08Var4 = null;
                                    }
                                    b33Var.r();
                                    boolean z6 = ((k76) b33Var.k(i89.a)).n;
                                    z4 = ((ez4) b33Var.k(i89.c)).b;
                                    objP = b33Var.P();
                                    if (objP == obj) {
                                        objP = mj7.s0(b33Var);
                                        b33Var.k0(objP);
                                    }
                                    im1Var = (im1) objP;
                                    objP2 = b33Var.P();
                                    if (objP2 == obj) {
                                        objP2 = rr5.a(0.0f);
                                        b33Var.k0(objP2);
                                    }
                                    umVar = (um) objP2;
                                    objP3 = b33Var.P();
                                    if (objP3 == obj) {
                                        objP3 = rr5.a(0.0f);
                                        b33Var.k0(objP3);
                                    }
                                    umVar2 = (um) objP3;
                                    objP4 = b33Var.P();
                                    if (objP4 == obj) {
                                        objP4 = n62.N(Boolean.FALSE);
                                        b33Var.k0(objP4);
                                    }
                                    zq5Var = (zq5) objP4;
                                    zq5VarT = n62.T(f13Var, b33Var);
                                    objP5 = b33Var.P();
                                    if (objP5 == obj) {
                                        objP5 = ah5Var2 == null ? (Float.isNaN(e32.g) || SystemClock.uptimeMillis() - e32.i >= 2000) ? null : new ah5(e32.g, e32.h, e32.g, e32.h) : ah5Var2;
                                        b33Var.k0(objP5);
                                    }
                                    ah5 ah5Var3 = (ah5) objP5;
                                    dj9 dj9Var = dj9.a;
                                    zI = b33Var.i(umVar2) | b33Var.i(umVar) | b33Var.h(z4);
                                    objP6 = b33Var.P();
                                    if (!zI || objP6 == obj) {
                                        objP6 = new tu3(umVar, z4, umVar2, null, (byte) 2);
                                        b33Var.k0(objP6);
                                    }
                                    mj7.W(b33Var, (v13) objP6, dj9Var);
                                    zI2 = b33Var.i(im1Var) | b33Var.i(umVar) | b33Var.i(umVar2) | b33Var.g(zq5VarT);
                                    objP7 = b33Var.P();
                                    if (!zI2 || objP7 == obj) {
                                        Object su3Var = new su3(im1Var, zq5Var, umVar2, umVar, zq5VarT, (byte) 1);
                                        b33Var.k0(su3Var);
                                        objP7 = su3Var;
                                    }
                                    f13 f13Var6 = (f13) objP7;
                                    bi1.a(f13Var6, new h22(false, false, false, false, 4071), rw.Y(-83403392, new lv3(f13Var6, umVar2, z3, z6, v13Var3, f13Var5, f4, umVar, p08Var4, ce1Var, ah5Var3), b33Var), b33Var, 432);
                                    z2 = z3;
                                    f13Var4 = f13Var5;
                                    f3 = f4;
                                    p08Var3 = p08Var4;
                                } else {
                                    b33Var.V();
                                    f4 = f2;
                                    z3 = zBooleanValue;
                                    v13Var3 = v13Var2;
                                    f13Var5 = f13Var3;
                                }
                                p08Var4 = p08Var2;
                                b33Var.r();
                                boolean z62 = ((k76) b33Var.k(i89.a)).n;
                                z4 = ((ez4) b33Var.k(i89.c)).b;
                                objP = b33Var.P();
                                if (objP == obj) {
                                }
                                im1Var = (im1) objP;
                                objP2 = b33Var.P();
                                if (objP2 == obj) {
                                }
                                umVar = (um) objP2;
                                objP3 = b33Var.P();
                                if (objP3 == obj) {
                                }
                                umVar2 = (um) objP3;
                                objP4 = b33Var.P();
                                if (objP4 == obj) {
                                }
                                zq5Var = (zq5) objP4;
                                zq5VarT = n62.T(f13Var, b33Var);
                                objP5 = b33Var.P();
                                if (objP5 == obj) {
                                }
                                ah5 ah5Var32 = (ah5) objP5;
                                dj9 dj9Var2 = dj9.a;
                                zI = b33Var.i(umVar2) | b33Var.i(umVar) | b33Var.h(z4);
                                objP6 = b33Var.P();
                                if (!zI) {
                                    objP6 = new tu3(umVar, z4, umVar2, null, (byte) 2);
                                    b33Var.k0(objP6);
                                    mj7.W(b33Var, (v13) objP6, dj9Var2);
                                    zI2 = b33Var.i(im1Var) | b33Var.i(umVar) | b33Var.i(umVar2) | b33Var.g(zq5VarT);
                                    objP7 = b33Var.P();
                                    if (!zI2) {
                                        Object su3Var2 = new su3(im1Var, zq5Var, umVar2, umVar, zq5VarT, (byte) 1);
                                        b33Var.k0(su3Var2);
                                        objP7 = su3Var2;
                                        f13 f13Var62 = (f13) objP7;
                                        bi1.a(f13Var62, new h22(false, false, false, false, 4071), rw.Y(-83403392, new lv3(f13Var62, umVar2, z3, z62, v13Var3, f13Var5, f4, umVar, p08Var4, ce1Var, ah5Var32), b33Var), b33Var, 432);
                                        z2 = z3;
                                        f13Var4 = f13Var5;
                                        f3 = f4;
                                        p08Var3 = p08Var4;
                                    }
                                }
                            }
                            zb7VarU = b33Var.u();
                            if (zb7VarU == null) {
                                final ah5 ah5Var4 = ah5Var2;
                                final v13 v13Var4 = v13Var3;
                                zb7VarU.d = new v13() { // from class: jv3
                                    @Override // defpackage.v13
                                    public final Object l(Object obj2, Object obj3) {
                                        ((Integer) obj3).getClass();
                                        qv3.d(f13Var, ah5Var4, f3, z2, v13Var4, f13Var4, p08Var3, ce1Var, (lf1) obj2, o42.t0(i | 1), i2);
                                        return dj9.a;
                                    }
                                };
                                return;
                            }
                            return;
                        }
                        i3 |= 1572864;
                        p08Var2 = p08Var;
                        int i112 = i3;
                        if ((i & 12582912) != 0) {
                        }
                        boolean z52 = false;
                        if (b33Var.S(i8 & 1, (i8 & 4793491) == 4793490)) {
                        }
                        zb7VarU = b33Var.u();
                        if (zb7VarU == null) {
                        }
                    }
                    f13Var3 = f13Var2;
                    i7 = i2 & 64;
                    if (i7 == 0) {
                    }
                    p08Var2 = p08Var;
                    int i1122 = i3;
                    if ((i & 12582912) != 0) {
                    }
                    boolean z522 = false;
                    if (b33Var.S(i8 & 1, (i8 & 4793491) == 4793490)) {
                    }
                    zb7VarU = b33Var.u();
                    if (zb7VarU == null) {
                    }
                }
                v13Var2 = v13Var;
                i6 = i2 & 32;
                if (i6 == 0) {
                }
                f13Var3 = f13Var2;
                i7 = i2 & 64;
                if (i7 == 0) {
                }
                p08Var2 = p08Var;
                int i11222 = i3;
                if ((i & 12582912) != 0) {
                }
                boolean z5222 = false;
                if (b33Var.S(i8 & 1, (i8 & 4793491) == 4793490)) {
                }
                zb7VarU = b33Var.u();
                if (zb7VarU == null) {
                }
            }
            zBooleanValue = z;
            i5 = i2 & 16;
            if (i5 != 0) {
            }
            v13Var2 = v13Var;
            i6 = i2 & 32;
            if (i6 == 0) {
            }
            f13Var3 = f13Var2;
            i7 = i2 & 64;
            if (i7 == 0) {
            }
            p08Var2 = p08Var;
            int i112222 = i3;
            if ((i & 12582912) != 0) {
            }
            boolean z52222 = false;
            if (b33Var.S(i8 & 1, (i8 & 4793491) == 4793490)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
            }
        }
        ah5Var2 = ah5Var;
        if ((i & 384) != 0) {
        }
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        zBooleanValue = z;
        i5 = i2 & 16;
        if (i5 != 0) {
        }
        v13Var2 = v13Var;
        i6 = i2 & 32;
        if (i6 == 0) {
        }
        f13Var3 = f13Var2;
        i7 = i2 & 64;
        if (i7 == 0) {
        }
        p08Var2 = p08Var;
        int i1122222 = i3;
        if ((i & 12582912) != 0) {
        }
        boolean z522222 = false;
        if (b33Var.S(i8 & 1, (i8 & 4793491) == 4793490)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final void e(boolean z, f13 f13Var, float f, ce1 ce1Var, lf1 lf1Var, int i) {
        int i2;
        f13 f13Var2;
        float f2;
        int i3;
        float f3;
        boolean z2;
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1986343903);
        if ((i & 6) == 0) {
            i2 = (b33Var.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            f13Var2 = f13Var;
            i2 |= b33Var.i(f13Var2) ? 32 : 16;
        } else {
            f13Var2 = f13Var;
        }
        if ((i & 384) == 0) {
            i2 |= 128;
        }
        if ((i & 3072) == 0) {
            i2 |= b33Var.i(ce1Var) ? 2048 : 1024;
        }
        if (b33Var.S(i2 & 1, (i2 & 1171) != 1170)) {
            b33Var.X();
            if ((i & 1) == 0 || b33Var.B()) {
                i3 = i2 & (-897);
                f3 = 250.0f;
            } else {
                b33Var.V();
                i3 = i2 & (-897);
                f3 = f;
            }
            b33Var.r();
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = new af();
                b33Var.k0(objP);
            }
            af afVar = (af) objP;
            boolean zI = b33Var.i(afVar);
            Object objP2 = b33Var.P();
            if (zI || objP2 == zh0Var) {
                objP2 = new x41(afVar, (byte) 27);
                b33Var.k0(objP2);
            }
            ll5 ll5VarF0 = dt1.f0(il5.b, (h13) objP2);
            Object objP3 = b33Var.P();
            if (objP3 == zh0Var) {
                objP3 = th.i;
                b33Var.k0(objP3);
            }
            b85 b85Var = (b85) objP3;
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarF0);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, b85Var);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            b33Var.q(true);
            if (z) {
                b33Var.b0(1911029806);
                int i4 = ((i3 >> 3) & 14) | 3072 | ((i3 << 12) & 29360128);
                z2 = false;
                d(f13Var2, afVar.a, f3, false, null, null, null, ce1Var, b33Var, i4, 112);
            } else {
                z2 = false;
                b33Var.b0(-887511485);
            }
            b33Var.q(z2);
            f2 = f3;
        } else {
            b33Var.V();
            f2 = f;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new dv3(z, f13Var, f2, ce1Var, i);
        }
    }

    public static final void f(List list, ll5 ll5Var, lf1 lf1Var, int i) {
        int i2;
        byte b2;
        ll5 ll5Var2;
        boolean z;
        ll5 ll5VarA;
        ne1 ne1Var = t.M0;
        ne1 ne1Var2 = t.P0;
        ne1 ne1Var3 = t.N0;
        ne1 ne1Var4 = t.O0;
        list.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1353094195);
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? b33Var.g(list) : b33Var.i(list) ? 4 : 2);
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        boolean z2 = true;
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            il5 il5Var = il5.b;
            float f = 1.0f;
            ll5 ll5VarG0 = rr5.g0(l68.f(il5Var, 1.0f), 6.0f, 10.0f);
            el7 el7VarA = cl7.a(rw.h, t.s0, b33Var, 6);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarG0);
            ff1.l.getClass();
            b33Var.e0();
            boolean z3 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z3) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var4, el7VarA);
            nl8.B(b33Var, ne1Var3, sb6VarM);
            fo0.t(iHashCode, b33Var, ne1Var2, b33Var);
            nl8.B(b33Var, ne1Var, ll5VarB);
            b33Var.b0(761495640);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                final l76 l76Var = (l76) it.next();
                Object objP = b33Var.P();
                zh0 zh0Var = kf1.a;
                Object objH = objP;
                if (objP == zh0Var) {
                    objH = fo0.h(b33Var);
                }
                aq5 aq5Var = (aq5) objH;
                e84 e84Var = new e84(f, z2);
                boolean z4 = l76Var.c;
                boolean z5 = l76Var.d;
                k76 k76Var2 = k76Var;
                ll5 ll5VarY = eh9.Y(e84Var, aq5Var, null, z4, null, new zi7(0), l76Var.e, 8);
                boolean zG = b33Var.g(l76Var);
                Object objP2 = b33Var.P();
                if (zG || objP2 == zh0Var) {
                    z = false;
                    final boolean z6 = false ? 1 : 0;
                    objP2 = new h13() { // from class: fv3
                        @Override // defpackage.h13
                        public final Object b(Object obj) {
                            byte b3 = z6;
                            dj9 dj9Var = dj9.a;
                            l76 l76Var2 = l76Var;
                            switch (b3) {
                                case 0:
                                    ww7 ww7Var = (ww7) obj;
                                    ww7Var.getClass();
                                    uw7.m(ww7Var, l76Var2.d);
                                    break;
                                default:
                                    z63 z63Var = (z63) obj;
                                    z63Var.getClass();
                                    z63Var.m(l76Var2.c ? 1.0f : 0.35f);
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    b33Var.k0(objP2);
                } else {
                    z = false;
                }
                ll5 ll5VarB2 = nw7.b(ll5VarY, z, (h13) objP2);
                boolean zG2 = b33Var.g(l76Var);
                Object objP3 = b33Var.P();
                if (zG2 || objP3 == zh0Var) {
                    final byte b3 = 1;
                    objP3 = new h13() { // from class: fv3
                        @Override // defpackage.h13
                        public final Object b(Object obj) {
                            byte b32 = b3;
                            dj9 dj9Var = dj9.a;
                            l76 l76Var2 = l76Var;
                            switch (b32) {
                                case 0:
                                    ww7 ww7Var = (ww7) obj;
                                    ww7Var.getClass();
                                    uw7.m(ww7Var, l76Var2.d);
                                    break;
                                default:
                                    z63 z63Var = (z63) obj;
                                    z63Var.getClass();
                                    z63Var.m(l76Var2.c ? 1.0f : 0.35f);
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    b33Var.k0(objP3);
                }
                ll5 ll5VarH0 = rr5.h0(yd5.C(ll5VarB2, (h13) objP3), 2.0f, 0.0f, 2);
                ka1 ka1VarA = ia1.a(rw.e, t.w0, b33Var, 48);
                int iHashCode2 = Long.hashCode(b33Var.U);
                sb6 sb6VarM2 = b33Var.m();
                ll5 ll5VarB3 = bi1.B(b33Var, ll5VarH0);
                ff1.l.getClass();
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var4, ka1VarA);
                nl8.B(b33Var, ne1Var3, sb6VarM2);
                fo0.t(iHashCode2, b33Var, ne1Var2, b33Var);
                nl8.B(b33Var, ne1Var, ll5VarB3);
                il5 il5Var2 = il5Var;
                ll5 ll5VarN = k02.N(l68.m(il5Var, 46.0f), aq5Var, 0.9f, 0.84f, b33Var, 3510, 0);
                if (z5) {
                    ll5VarA = bi1.h(il5Var2, k76Var2.h, hk7.a);
                } else {
                    ll5VarA = w43.a(k76Var2.n ? il5Var2 : bi1.h(il5Var2, p81.c(k76Var2.e, 0.07f), hk7.a), hk7.a, k76Var2, true, true);
                }
                ll5 ll5VarE = cw3.e(ll5VarN.c(ll5VarA), aq5Var, b33Var, 48);
                b85 b85VarC = de0.c(t.n0, false);
                int iHashCode3 = Long.hashCode(b33Var.U);
                sb6 sb6VarM3 = b33Var.m();
                ll5 ll5VarB4 = bi1.B(b33Var, ll5VarE);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var4, b85VarC);
                nl8.B(b33Var, ne1Var3, sb6VarM3);
                fo0.t(iHashCode3, b33Var, ne1Var2, b33Var);
                nl8.B(b33Var, ne1Var, ll5VarB4);
                b33 b33Var2 = b33Var;
                fi3.a(l76Var.a, null, l68.m(il5Var2, 21.0f), z5 ? k76Var2.j : k76Var2.e, b33Var2, 432, 0);
                wl1.v(b33Var2, true, il5Var2, 6.0f, b33Var2);
                z69.b(l76Var.b, null, k76Var2.e, 0L, null, 0L, new k39(3), 0L, 2, false, 2, 0, b89.a(b89.a(((dh9) b33Var2.k(i89.b)).d, 0L, hk8.h(12), null, null, null, null, hk8.h(0), null, 0, hk8.h(15), null, 0, 16646013), 0L, hk8.h(11), null, null, null, null, 0L, null, 0, hk8.h(13), null, 0, 16646141), b33Var2, 0, 24960, 109562);
                b33Var = b33Var2;
                b33Var.q(true);
                k76Var = k76Var2;
                z2 = true;
                f = 1.0f;
                do3Var = do3Var;
                il5Var = il5Var2;
            }
            boolean z7 = z2;
            b2 = 0;
            b33Var.q(false);
            b33Var.q(z7);
            ll5Var2 = il5Var;
        } else {
            b2 = 0;
            b33Var.V();
            ll5Var2 = ll5Var;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new gv3(list, ll5Var2, i, b2);
        }
    }

    public static final void g(int i, lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1763867933);
        if (b33Var.S(i & 1, i != 0)) {
            de0.a(rr5.Z(il5.b, t.E0), b33Var, 6);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ne1(i, (byte) 28);
        }
    }

    public static final void h(ll5 ll5Var, ce1 ce1Var, lf1 lf1Var, int i, int i2) {
        int i3;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-30837537);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = i | (b33Var.g(ll5Var) ? 4 : 2);
        } else {
            i3 = i;
        }
        byte b2 = 0;
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            if (i4 != 0) {
                ll5Var = il5.b;
            }
            boolean z = ((k76) b33Var.k(i89.a)).n;
            long j = z ? -9199635401877225472L : 5565389497983565824L;
            long j2 = z ? 5908722711110090752L : 1441151880758558720L;
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            Object obj = objP;
            if (objP == zh0Var) {
                ri8 ri8Var = new ri8();
                ri8Var.a = new int[0];
                ri8Var.b = new int[0];
                b33Var.k0(ri8Var);
                obj = ri8Var;
            }
            ri8 ri8Var2 = (ri8) obj;
            boolean zI = b33Var.i(ri8Var2) | b33Var.f(j) | b33Var.f(j2);
            Object objP2 = b33Var.P();
            if (zI || objP2 == zh0Var) {
                pk1 pk1Var = new pk1(ri8Var2, j, j2);
                b33Var.k0(pk1Var);
                objP2 = pk1Var;
            }
            ll5 ll5VarM = y06.M(ll5Var, (h13) objP2);
            boolean zI2 = b33Var.i(ri8Var2);
            Object objP3 = b33Var.P();
            if (zI2 || objP3 == zh0Var) {
                objP3 = new pv3(ri8Var2, b2);
                b33Var.k0(objP3);
            }
            b85 b85Var = (b85) objP3;
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarM);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, b85Var);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            um2.p(6, ce1Var, b33Var, true);
        } else {
            b33Var.V();
        }
        ll5 ll5Var2 = ll5Var;
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new iv3(ll5Var2, ce1Var, i, i2, (byte) 0);
        }
    }
}
