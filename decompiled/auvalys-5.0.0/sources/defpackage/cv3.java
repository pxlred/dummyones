package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class cv3 {
    public static final sw8 a = new sw8(new do3((byte) 6));

    /* JADX WARN: Removed duplicated region for block: B:157:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:162:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final List list, final Object obj, final h13 h13Var, final x13 x13Var, ll5 ll5Var, h13 h13Var2, boolean z, boolean z2, x13 x13Var2, lf1 lf1Var, int i, int i2) {
        int i3;
        h13 h13Var3;
        boolean z3;
        int i4;
        boolean z4;
        x13 x13Var3;
        b33 b33Var;
        ll5 ll5Var2;
        h13 h13Var4;
        boolean z5;
        boolean z6;
        x13 x13Var4;
        zb7 zb7VarU;
        final h13 h13Var5;
        int i5;
        boolean z7;
        boolean z8;
        final x13 oe1Var;
        ll5 ll5Var3;
        boolean z9;
        zh0 zh0Var;
        long j;
        b33 b33Var2;
        list.getClass();
        h13Var.getClass();
        b33 b33Var3 = (b33) lf1Var;
        b33Var3.c0(1137828230);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? b33Var3.g(list) : b33Var3.i(list) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? b33Var3.g(obj) : b33Var3.i(obj) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= b33Var3.i(h13Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= b33Var3.i(x13Var) ? 2048 : 1024;
        }
        int i6 = i3 | 24576;
        int i7 = i2 & 32;
        if (i7 != 0) {
            i6 = 221184 | i3;
        } else {
            if ((196608 & i) == 0) {
                h13Var3 = h13Var2;
                i6 |= b33Var3.i(h13Var3) ? 131072 : 65536;
            }
            if ((1572864 & i) != 0) {
                if ((i2 & 64) == 0) {
                    z3 = z;
                    int i8 = b33Var3.h(z3) ? 1048576 : 524288;
                    i6 |= i8;
                } else {
                    z3 = z;
                }
                i6 |= i8;
            } else {
                z3 = z;
            }
            i4 = i2 & 128;
            if (i4 != 0) {
                if ((12582912 & i) == 0) {
                    z4 = z2;
                    i6 |= b33Var3.h(z4) ? 8388608 : 4194304;
                }
                if ((100663296 & i) == 0) {
                    if ((i2 & 256) == 0) {
                        x13Var3 = x13Var2;
                        int i9 = b33Var3.i(x13Var3) ? 67108864 : 33554432;
                        i6 |= i9;
                    } else {
                        x13Var3 = x13Var2;
                    }
                    i6 |= i9;
                } else {
                    x13Var3 = x13Var2;
                }
                if (b33Var3.S(i6 & 1, (i6 & 38347923) != 38347922)) {
                    b33Var3.X();
                    int i10 = i & 1;
                    il5 il5Var = il5.b;
                    zh0 zh0Var2 = kf1.a;
                    if (i10 == 0 || b33Var3.B()) {
                        if (i7 != 0) {
                            Object objP = b33Var3.P();
                            if (objP == zh0Var2) {
                                objP = new sc3((byte) 29);
                                b33Var3.k0(objP);
                            }
                            h13Var3 = (h13) objP;
                        }
                        if ((i2 & 64) != 0) {
                            i6 &= -3670017;
                            z3 = ((k76) b33Var3.k(i89.a)).n;
                        }
                        if (i4 != 0) {
                            z4 = true;
                        }
                        if ((i2 & 256) != 0) {
                            int i11 = i6 & (-234881025);
                            oe1Var = new oe1((byte) 8);
                            i5 = i11;
                            h13Var5 = h13Var3;
                            z7 = z3;
                            z8 = z4;
                        } else {
                            h13Var5 = h13Var3;
                            i5 = i6;
                            z7 = z3;
                            z8 = z4;
                            oe1Var = x13Var3;
                        }
                        ll5Var3 = il5Var;
                    } else {
                        b33Var3.V();
                        if ((i2 & 64) != 0) {
                            i6 &= -3670017;
                        }
                        if ((i2 & 256) != 0) {
                            i6 &= -234881025;
                        }
                        h13Var5 = h13Var3;
                        i5 = i6;
                        z7 = z3;
                        z8 = z4;
                        oe1Var = x13Var3;
                        ll5Var3 = ll5Var;
                    }
                    b33Var3.r();
                    Object objP2 = b33Var3.P();
                    if (objP2 == zh0Var2) {
                        objP2 = n62.N(Boolean.FALSE);
                        b33Var3.k0(objP2);
                    }
                    final zq5 zq5Var = (zq5) objP2;
                    long j2 = z7 ? -4294967296L : -68098158177026048L;
                    b85 b85VarC = de0.c(t.j0, false);
                    int iHashCode = Long.hashCode(b33Var3.U);
                    sb6 sb6VarM = b33Var3.m();
                    ll5 ll5VarB = bi1.B(b33Var3, ll5Var3);
                    ff1.l.getClass();
                    b33Var3.e0();
                    final int i12 = i5;
                    boolean z10 = b33Var3.T;
                    do3 do3Var = p74.W0;
                    if (z10) {
                        b33Var3.l(do3Var);
                    } else {
                        b33Var3.n0();
                    }
                    ll5 ll5Var4 = ll5Var3;
                    ne1 ne1Var = t.O0;
                    nl8.B(b33Var3, ne1Var, b85VarC);
                    ne1 ne1Var2 = t.N0;
                    nl8.B(b33Var3, ne1Var2, sb6VarM);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    ne1 ne1Var3 = t.P0;
                    nl8.B(b33Var3, ne1Var3, numValueOf);
                    nl8.y(b33Var3);
                    ne1 ne1Var4 = t.M0;
                    nl8.B(b33Var3, ne1Var4, ll5VarB);
                    long j3 = j2;
                    ll5 ll5VarH = bi1.h(rr5.B(l68.q(l68.j(il5Var, 34.0f, 0.0f, 2), 64.0f, 0.0f, 2), hk7.a(50)), z7 ? 6663208139845795840L : 2988270843911471104L, oz.z);
                    zi7 zi7Var = new zi7(6);
                    Object objP3 = b33Var3.P();
                    if (objP3 == zh0Var2) {
                        objP3 = new yh2(zq5Var, (byte) 21);
                        b33Var3.k0(objP3);
                    }
                    ll5 ll5VarZ = eh9.Z(ll5VarH, z8, null, zi7Var, (f13) objP3, 10);
                    boolean z11 = z8;
                    boolean z12 = (i12 & 29360128) == 8388608;
                    Object objP4 = b33Var3.P();
                    if (z12 || objP4 == zh0Var2) {
                        objP4 = new x10((byte) 8, z11);
                        b33Var3.k0(objP4);
                    }
                    ll5 ll5VarI0 = rr5.i0(yd5.C(ll5VarZ, (h13) objP4), 14.0f, 7.0f, 10.0f, 7.0f);
                    el7 el7VarA = cl7.a(rw.c, t.t0, b33Var3, 48);
                    int iHashCode2 = Long.hashCode(b33Var3.U);
                    sb6 sb6VarM2 = b33Var3.m();
                    ll5 ll5VarB2 = bi1.B(b33Var3, ll5VarI0);
                    b33Var3.e0();
                    if (b33Var3.T) {
                        b33Var3.l(do3Var);
                    } else {
                        b33Var3.n0();
                    }
                    nl8.B(b33Var3, ne1Var, el7VarA);
                    nl8.B(b33Var3, ne1Var2, sb6VarM2);
                    fo0.t(iHashCode2, b33Var3, ne1Var3, b33Var3);
                    nl8.B(b33Var3, ne1Var4, ll5VarB2);
                    hl3 hl3Var = (hl3) h13Var5.b(obj);
                    if (hl3Var == null) {
                        b33Var3.b0(462408517);
                        b33Var3.q(false);
                        j = j3;
                        b33Var2 = b33Var3;
                        z9 = z11;
                        zh0Var = zh0Var2;
                    } else {
                        b33Var3.b0(462408518);
                        z9 = z11;
                        zh0Var = zh0Var2;
                        fi3.a(hl3Var, null, l68.m(il5Var, 17.0f), j3, b33Var3, 432, 0);
                        j = j3;
                        b33Var2 = b33Var3;
                        d6.j(b33Var2, l68.o(il5Var, 6.0f));
                        b33Var2.q(false);
                    }
                    int i13 = (i12 >> 3) & 14;
                    aw2 aw2Var = (aw2) oe1Var.d(obj, b33Var2, Integer.valueOf(((i12 >> 21) & 112) | i13));
                    String str = (String) x13Var.d(obj, b33Var2, Integer.valueOf(i13 | ((i12 >> 6) & 112)));
                    b89 b89VarA = b89.a(((dh9) b33Var2.k(i89.b)).c, 0L, hk8.h(15), null, null, null, null, 0L, null, 0, hk8.h(20), null, 0, 16646141);
                    if (aw2Var != null) {
                        b89VarA = b89.a(b89VarA, 0L, 0L, null, null, aw2Var, null, 0L, null, 0, 0L, null, 0, 16777183);
                    }
                    z69.b(str, new e84(1.0f, false), j, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89VarA, b33Var2, 0, 24960, 110584);
                    d6.j(b33Var2, l68.o(il5Var, 4.0f));
                    b33 b33Var4 = b33Var2;
                    fi3.a((hl3) a.getValue(), null, l68.m(il5Var, 15.0f), p81.c(j, 0.6f), b33Var4, 432, 0);
                    b33Var = b33Var4;
                    b33Var.q(true);
                    boolean zBooleanValue = ((Boolean) zq5Var.getValue()).booleanValue();
                    Object objP5 = b33Var.P();
                    if (objP5 == zh0Var) {
                        objP5 = new yh2(zq5Var, (byte) 20);
                        b33Var.k0(objP5);
                    }
                    qv3.e(zBooleanValue, (f13) objP5, 0.0f, rw.Y(-178171769, new x13() { // from class: xu3
                        @Override // defpackage.x13
                        public final Object d(Object obj2, Object obj3, Object obj4) {
                            lf1 lf1Var2 = (lf1) obj3;
                            int iIntValue = ((Integer) obj4).intValue();
                            ((la1) obj2).getClass();
                            b33 b33Var5 = (b33) lf1Var2;
                            if (b33Var5.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                                for (Object obj5 : list) {
                                    int i14 = (i12 >> 3) & 8;
                                    String str2 = (String) x13Var.d(obj5, b33Var5, Integer.valueOf(i14));
                                    h13 h13Var6 = h13Var;
                                    boolean zG = b33Var5.g(h13Var6) | b33Var5.i(obj5);
                                    Object objP6 = b33Var5.P();
                                    if (zG || objP6 == kf1.a) {
                                        objP6 = new zu3(h13Var6, obj5, zq5Var, (byte) 0);
                                        b33Var5.k0(objP6);
                                    }
                                    qv3.a(str2, (f13) objP6, (hl3) h13Var5.b(obj5), null, Boolean.valueOf(tt3.o0(obj5, obj)), false, false, false, 0L, (aw2) oe1Var.d(obj5, b33Var5, Integer.valueOf(i14)), null, null, b33Var5, 0, 0, 3560);
                                }
                            } else {
                                b33Var5.V();
                            }
                            return dj9.a;
                        }
                    }, b33Var), b33Var, 3120);
                    b33Var.q(true);
                    h13Var4 = h13Var5;
                    z6 = z9;
                    ll5Var2 = ll5Var4;
                    x13Var4 = oe1Var;
                    z5 = z7;
                } else {
                    b33Var = b33Var3;
                    b33Var.V();
                    ll5Var2 = ll5Var;
                    h13Var4 = h13Var3;
                    z5 = z3;
                    z6 = z4;
                    x13Var4 = x13Var3;
                }
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    zb7VarU.d = new yu3(list, obj, h13Var, x13Var, ll5Var2, h13Var4, z5, z6, x13Var4, i, i2);
                    return;
                }
                return;
            }
            i6 |= 12582912;
            z4 = z2;
            if ((100663296 & i) == 0) {
            }
            if (b33Var3.S(i6 & 1, (i6 & 38347923) != 38347922)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU != null) {
            }
        }
        h13Var3 = h13Var2;
        if ((1572864 & i) != 0) {
        }
        i4 = i2 & 128;
        if (i4 != 0) {
        }
        z4 = z2;
        if ((100663296 & i) == 0) {
        }
        if (b33Var3.S(i6 & 1, (i6 & 38347923) != 38347922)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x04a9  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:178:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x011b  */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v15, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v17 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(List list, Object obj, h13 h13Var, ll5 ll5Var, boolean z, x13 x13Var, lf1 lf1Var, int i, int i2) {
        ll5 ll5Var2;
        boolean z2;
        ll5 ll5Var3;
        b33 b33Var;
        zb7 zb7VarU;
        wu3 wu3Var;
        ne1 ne1Var;
        boolean z3;
        Object obj2;
        int i3;
        il5 il5Var;
        ?? r15;
        b89 b89Var;
        x13 x13Var2 = x13Var;
        ne1 ne1Var2 = t.M0;
        ne1 ne1Var3 = t.P0;
        ne1 ne1Var4 = t.N0;
        ne1 ne1Var5 = t.O0;
        list.getClass();
        h13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-726620398);
        int i4 = (i & 6) == 0 ? ((i & 8) == 0 ? b33Var2.g(list) : b33Var2.i(list) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i4 |= (i & 64) == 0 ? b33Var2.g(obj) : b33Var2.i(obj) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= b33Var2.i(h13Var) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 == 0) {
            if ((i & 3072) == 0) {
                ll5Var2 = ll5Var;
                i4 |= b33Var2.g(ll5Var2) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                i4 |= ((i2 & 16) == 0 && b33Var2.h(z)) ? 16384 : 8192;
            }
            if ((i & 196608) == 0) {
                i4 |= b33Var2.i(x13Var2) ? 131072 : 65536;
            }
            if (b33Var2.S(i4 & 1, (i4 & 74899) == 74898)) {
                b33Var2.V();
                z2 = z;
                ll5Var3 = ll5Var2;
                b33Var = b33Var2;
            } else {
                b33Var2.X();
                int i6 = i & 1;
                il5 il5Var2 = il5.b;
                if (i6 == 0 || b33Var2.B()) {
                    if (i5 != 0) {
                        ll5Var2 = il5Var2;
                    }
                    if ((i2 & 16) != 0) {
                        i4 &= -57345;
                        ne1Var = ne1Var4;
                        z3 = ((k76) b33Var2.k(i89.a)).n;
                    }
                    b33Var2.r();
                    if (!list.isEmpty()) {
                        zb7VarU = b33Var2.u();
                        if (zb7VarU != null) {
                            wu3Var = new wu3(list, obj, h13Var, ll5Var2, z3, x13Var2, i, i2, (byte) 0);
                            zb7VarU.d = wu3Var;
                            return;
                        }
                        return;
                    }
                    ll5 ll5Var4 = ll5Var2;
                    boolean z4 = ((ez4) b33Var2.k(i89.c)).b;
                    int iIndexOf = list.indexOf(obj);
                    Object objP = b33Var2.P();
                    Object obj3 = kf1.a;
                    if (objP == obj3) {
                        objP = rr5.a(iIndexOf < 0 ? 0 : iIndexOf);
                        b33Var2.k0(objP);
                    }
                    final um umVar = (um) objP;
                    Integer numValueOf = Integer.valueOf(iIndexOf);
                    boolean zE = b33Var2.e(iIndexOf) | b33Var2.i(umVar) | b33Var2.h(z4);
                    boolean z5 = z3;
                    Object objP2 = b33Var2.P();
                    if (zE || objP2 == obj3) {
                        objP2 = new bv3(iIndexOf, umVar, null, z4);
                        b33Var2.k0(objP2);
                    }
                    mj7.W(b33Var2, (v13) objP2, numValueOf);
                    long j = z5 ? 6663208139845795840L : 2988270843911471104L;
                    long j2 = z5 ? -44082281605758976L : -4294967296L;
                    long j3 = z5 ? -4294967296L : -68098158177026048L;
                    long j4 = j2;
                    final long j5 = z5 ? 5620492330663411712L : 3691892052997439488L;
                    fk7 fk7VarB = hk7.b(9.0f);
                    final int size = list.size();
                    int i7 = i4;
                    ll5 ll5VarB = rr5.B(l68.j(bi1.w(l68.f(ll5Var4, 1.0f), mt3.X), 32.0f, 0.0f, 2), fk7VarB);
                    bf3 bf3Var = oz.z;
                    ll5 ll5VarF0 = rr5.f0(bi1.h(ll5VarB, j, bf3Var), 2.0f);
                    b85 b85VarC = de0.c(t.j0, false);
                    int iHashCode = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM = b33Var2.m();
                    ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarF0);
                    ff1.l.getClass();
                    b33Var2.e0();
                    boolean z6 = b33Var2.T;
                    do3 do3Var = p74.W0;
                    if (z6) {
                        b33Var2.l(do3Var);
                    } else {
                        b33Var2.n0();
                    }
                    nl8.B(b33Var2, ne1Var5, b85VarC);
                    nl8.B(b33Var2, ne1Var, sb6VarM);
                    fo0.t(iHashCode, b33Var2, ne1Var3, b33Var2);
                    nl8.B(b33Var2, ne1Var2, ll5VarB2);
                    ll5 ll5VarB3 = pe0.a.b();
                    final int i8 = iIndexOf;
                    boolean zE2 = b33Var2.e(size) | b33Var2.e(i8) | b33Var2.i(umVar) | b33Var2.f(j5);
                    Object objP3 = b33Var2.P();
                    if (zE2) {
                        obj2 = obj3;
                    } else {
                        obj2 = obj3;
                        if (objP3 != obj2) {
                            i3 = size;
                        }
                        de0.a(y06.K(ll5VarB3, (h13) objP3), b33Var2, 0);
                        if (i8 < 0) {
                            b33Var2.b0(184767484);
                            il5Var = il5Var2;
                            ll5 ll5VarC = l68.c(l68.f(il5Var, 1.0f / i3), 1.0f);
                            boolean zI = b33Var2.i(umVar);
                            Object objP4 = b33Var2.P();
                            if (zI || objP4 == obj2) {
                                objP4 = new yf0(umVar, (byte) 9);
                                b33Var2.k0(objP4);
                            }
                            de0.a(bi1.h(rr5.B(t32.N(y76.O(ll5VarC, (x13) objP4), 2.0f, hk7.b(7.0f), p81.c(-72057594037927936L, 0.12f), p81.c(-72057594037927936L, 0.12f), 4), hk7.b(7.0f)), j4, bf3Var), b33Var2, 0);
                            b33Var2.q(false);
                        } else {
                            il5Var = il5Var2;
                            b33Var2.b0(1433332118);
                            b33Var2.q(false);
                        }
                        ll5 ll5VarZ = d6.Z(l68.f(il5Var, 1.0f));
                        el7 el7VarA = cl7.a(rw.c, t.t0, b33Var2, 48);
                        int iHashCode2 = Long.hashCode(b33Var2.U);
                        sb6 sb6VarM2 = b33Var2.m();
                        ll5 ll5VarB4 = bi1.B(b33Var2, ll5VarZ);
                        b33Var2.e0();
                        if (b33Var2.T) {
                            b33Var2.n0();
                        } else {
                            b33Var2.l(do3Var);
                        }
                        nl8.B(b33Var2, ne1Var5, el7VarA);
                        nl8.B(b33Var2, ne1Var, sb6VarM2);
                        fo0.t(iHashCode2, b33Var2, ne1Var3, b33Var2);
                        nl8.B(b33Var2, ne1Var2, ll5VarB4);
                        b33Var2.b0(-707289971);
                        int i9 = 0;
                        b33 b33Var3 = b33Var2;
                        for (Object obj4 : list) {
                            int i10 = i9 + 1;
                            if (i9 < 0) {
                                r55.l0();
                                throw null;
                            }
                            boolean z7 = i9 == i8;
                            ll5 ll5VarJ = l68.j(new e84(1.0f, true), 28.0f, 0.0f, 2);
                            Object objP5 = b33Var3.P();
                            if (objP5 == obj2) {
                                objP5 = fo0.h(b33Var3);
                            }
                            aq5 aq5Var = (aq5) objP5;
                            zi7 zi7Var = new zi7(4);
                            int i11 = i7;
                            boolean zI2 = ((i11 & 896) == 256) | b33Var3.i(obj4);
                            Object objP6 = b33Var3.P();
                            if (zI2 || objP6 == obj2) {
                                objP6 = new p22((byte) 1, h13Var, obj4);
                                b33Var3.k0(objP6);
                            }
                            ll5 ll5VarQ0 = k75.q0(ll5VarJ, z7, aq5Var, null, true, zi7Var, (f13) objP6);
                            b85 b85VarC2 = de0.c(t.n0, false);
                            Object obj5 = obj2;
                            int i12 = i8;
                            int iHashCode3 = Long.hashCode(b33Var3.U);
                            sb6 sb6VarM3 = b33Var3.m();
                            ll5 ll5VarB5 = bi1.B(b33Var3, ll5VarQ0);
                            ff1.l.getClass();
                            b33Var3.e0();
                            if (b33Var3.T) {
                                b33Var3.l(do3Var);
                            } else {
                                b33Var3.n0();
                            }
                            nl8.B(b33Var3, ne1Var5, b85VarC2);
                            nl8.B(b33Var3, ne1Var, sb6VarM3);
                            fo0.t(iHashCode3, b33Var3, ne1Var3, b33Var3);
                            nl8.B(b33Var3, ne1Var2, ll5VarB5);
                            String str = (String) x13Var.d(obj4, b33Var3, Integer.valueOf(((i11 >> 3) & 8) | ((i11 >> 12) & 112)));
                            if (z7) {
                                b33Var3.b0(-2104077665);
                                b89Var = ((dh9) b33Var3.k(i89.b)).c;
                                r15 = 0;
                            } else {
                                r15 = 0;
                                b33Var3.b0(-2104077088);
                                b89Var = ((dh9) b33Var3.k(i89.b)).e;
                            }
                            b33Var3.q(r15);
                            long j6 = j3;
                            b33 b33Var4 = b33Var3;
                            z69.b(str, rr5.g0(il5Var, 6.0f, 4.0f), j6, 0L, null, 0L, new k39(3), 0L, 2, false, 2, 0, b89.a(b89Var, 0L, hk8.h(13), null, null, null, null, hk8.h(r15), null, 0, hk8.h(16), null, 0, 16646013), b33Var4, 48, 24960, 109560);
                            b33 b33Var5 = b33Var4;
                            b33Var5.q(true);
                            j3 = j6;
                            i8 = i12;
                            obj2 = obj5;
                            ne1Var2 = ne1Var2;
                            i7 = i11;
                            ne1Var = ne1Var;
                            il5Var = il5Var;
                            i9 = i10;
                            b33Var3 = b33Var5;
                        }
                        x13Var2 = x13Var;
                        u06.w(b33Var3, false, true, true);
                        z2 = z5;
                        ll5Var3 = ll5Var4;
                        b33Var = b33Var3;
                    }
                    objP3 = new h13() { // from class: av3
                        @Override // defpackage.h13
                        public final Object b(Object obj6) {
                            int i13;
                            n92 n92Var = (n92) obj6;
                            n92Var.getClass();
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (n92Var.b() >> 32));
                            int i14 = size;
                            float f = fIntBitsToFloat / i14;
                            float fFloatValue = i8 >= 0 ? ((Number) umVar.e()).floatValue() : -9.0f;
                            int i15 = 1;
                            while (i15 < i14) {
                                if (Math.abs((i15 - 0.5f) - fFloatValue) < 1.0f) {
                                    i13 = i15;
                                } else {
                                    long jFloatToRawIntBits = (Float.floatToRawIntBits((r3 * f) - 0.5f) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (n92Var.b() & 4294967295L)) * 0.22f) & 4294967295L);
                                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (n92Var.b() & 4294967295L)) * 0.56f;
                                    i13 = i15;
                                    n92.I0(n92Var, j5, jFloatToRawIntBits, (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(1.0f) << 32), 0.0f, null, 0, 120);
                                }
                                i15 = i13 + 1;
                            }
                            return dj9.a;
                        }
                    };
                    i3 = size;
                    b33Var2.k0(objP3);
                    de0.a(y06.K(ll5VarB3, (h13) objP3), b33Var2, 0);
                    if (i8 < 0) {
                    }
                    ll5 ll5VarZ2 = d6.Z(l68.f(il5Var, 1.0f));
                    el7 el7VarA2 = cl7.a(rw.c, t.t0, b33Var2, 48);
                    int iHashCode22 = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM22 = b33Var2.m();
                    ll5 ll5VarB42 = bi1.B(b33Var2, ll5VarZ2);
                    b33Var2.e0();
                    if (b33Var2.T) {
                    }
                    nl8.B(b33Var2, ne1Var5, el7VarA2);
                    nl8.B(b33Var2, ne1Var, sb6VarM22);
                    fo0.t(iHashCode22, b33Var2, ne1Var3, b33Var2);
                    nl8.B(b33Var2, ne1Var2, ll5VarB42);
                    b33Var2.b0(-707289971);
                    int i92 = 0;
                    b33 b33Var32 = b33Var2;
                    while (r2.hasNext()) {
                    }
                    x13Var2 = x13Var;
                    u06.w(b33Var32, false, true, true);
                    z2 = z5;
                    ll5Var3 = ll5Var4;
                    b33Var = b33Var32;
                } else {
                    b33Var2.V();
                    if ((i2 & 16) != 0) {
                        i4 &= -57345;
                    }
                }
                ne1Var = ne1Var4;
                z3 = z;
                b33Var2.r();
                if (!list.isEmpty()) {
                }
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                wu3Var = new wu3(list, obj, h13Var, ll5Var3, z2, x13Var2, i, i2, (byte) 1);
                zb7VarU.d = wu3Var;
                return;
            }
            return;
        }
        i4 |= 3072;
        ll5Var2 = ll5Var;
        if ((i & 24576) == 0) {
        }
        if ((i & 196608) == 0) {
        }
        if (b33Var2.S(i4 & 1, (i4 & 74899) == 74898)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }
}
