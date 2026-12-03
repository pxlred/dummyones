package defpackage;

import ai.onnxruntime.R;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class am7 {
    public static final rb2 a = new rb2(new e87((byte) 20), (byte) 1);
    public static final rb2 b = new rb2(new e87((byte) 21), (byte) 1);
    public static final fk7 c;

    static {
        fk7 fk7Var = sy.a;
        c = hk7.b(16.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final int i, String str, final hl3 hl3Var, boolean z, String str2, v13 v13Var, final f13 f13Var, lf1 lf1Var, final int i2, final int i3) {
        int i4;
        String str3;
        int i5;
        boolean z2;
        int i6;
        String str4;
        int i7;
        int i8;
        f13 f13Var2;
        b33 b33Var;
        final String str5;
        final boolean z3;
        final String str6;
        final v13 v13Var2;
        zb7 zb7VarU;
        f13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(194541586);
        if ((i2 & 6) == 0) {
            i4 = (b33Var2.e(i) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i9 = i3 & 2;
        if (i9 != 0) {
            i4 |= 48;
        } else {
            if ((i2 & 48) == 0) {
                str3 = str;
                i4 |= b33Var2.g(str3) ? 32 : 16;
            }
            if ((i2 & 384) == 0) {
                i4 |= b33Var2.g(hl3Var) ? 256 : 128;
            }
            i5 = i3 & 16;
            if (i5 == 0) {
                i4 |= 24576;
            } else {
                if ((i2 & 24576) == 0) {
                    z2 = z;
                    i4 |= b33Var2.h(z2) ? 16384 : 8192;
                }
                i6 = i3 & 32;
                if (i6 != 0) {
                    i4 |= 196608;
                } else {
                    if ((196608 & i2) == 0) {
                        str4 = str2;
                        i4 |= b33Var2.g(str4) ? 131072 : 65536;
                    }
                    i7 = 1572864 | i4;
                    i8 = i3 & 128;
                    if (i8 != 0) {
                        if ((12582912 & i2) == 0) {
                            i7 |= b33Var2.i(v13Var) ? 8388608 : 4194304;
                        }
                        if ((100663296 & i2) == 0) {
                            f13Var2 = f13Var;
                            i7 |= b33Var2.i(f13Var2) ? 67108864 : 33554432;
                        } else {
                            f13Var2 = f13Var;
                        }
                        if (b33Var2.S(i7 & 1, (38346899 & i7) != 38346898)) {
                            if (i9 != 0) {
                                str3 = null;
                            }
                            boolean z4 = i5 != 0 ? true : z2;
                            String str7 = i6 != 0 ? null : str4;
                            v13 v13Var3 = i8 != 0 ? null : v13Var;
                            int i10 = (i7 & 1008) | ((i7 >> 3) & 7168) | ((i7 >> 12) & 57344) | (3670016 & (i7 << 3)) | (29360128 & i7) | (234881024 & (i7 << 6));
                            b33Var = b33Var2;
                            String str8 = str3;
                            i(un9.i(i, b33Var2), str8, hl3Var, z4, f13Var2, str7, v13Var3, null, 0, 0, 0L, false, null, b33Var, i10, 0, 65056);
                            str5 = str8;
                            z3 = z4;
                            str6 = str7;
                            v13Var2 = v13Var3;
                        } else {
                            b33Var = b33Var2;
                            b33Var.V();
                            str5 = str3;
                            z3 = z2;
                            str6 = str4;
                            v13Var2 = v13Var;
                        }
                        zb7VarU = b33Var.u();
                        if (zb7VarU != null) {
                            zb7VarU.d = new v13() { // from class: sl7
                                @Override // defpackage.v13
                                public final Object l(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    am7.a(i, str5, hl3Var, z3, str6, v13Var2, f13Var, (lf1) obj, o42.t0(i2 | 1), i3);
                                    return dj9.a;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    i7 = 14155776 | i4;
                    if ((100663296 & i2) == 0) {
                    }
                    if (b33Var2.S(i7 & 1, (38346899 & i7) != 38346898)) {
                    }
                    zb7VarU = b33Var.u();
                    if (zb7VarU != null) {
                    }
                }
                str4 = str2;
                i7 = 1572864 | i4;
                i8 = i3 & 128;
                if (i8 != 0) {
                }
                if ((100663296 & i2) == 0) {
                }
                if (b33Var2.S(i7 & 1, (38346899 & i7) != 38346898)) {
                }
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                }
            }
            z2 = z;
            i6 = i3 & 32;
            if (i6 != 0) {
            }
            str4 = str2;
            i7 = 1572864 | i4;
            i8 = i3 & 128;
            if (i8 != 0) {
            }
            if ((100663296 & i2) == 0) {
            }
            if (b33Var2.S(i7 & 1, (38346899 & i7) != 38346898)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU != null) {
            }
        }
        str3 = str;
        if ((i2 & 384) == 0) {
        }
        i5 = i3 & 16;
        if (i5 == 0) {
        }
        z2 = z;
        i6 = i3 & 32;
        if (i6 != 0) {
        }
        str4 = str2;
        i7 = 1572864 | i4;
        i8 = i3 & 128;
        if (i8 != 0) {
        }
        if ((100663296 & i2) == 0) {
        }
        if (b33Var2.S(i7 & 1, (38346899 & i7) != 38346898)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
        }
    }

    public static final void b(int i, lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1657105826);
        if (b33Var.S(i & 1, i != 0)) {
            e86 e86Var = di3.a;
            fi3.a(wl1.f(null, "chevron_right"), null, l68.m(rr5.j0(il5.b, 8.0f, 0.0f, 0.0f, 0.0f, 14), 20.0f), ((k76) b33Var.k(i89.a)).g, b33Var, 432, 0);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new i07(i, (byte) 11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(aj0 aj0Var, du6 du6Var, int i, List list, x13 x13Var, hl3 hl3Var, boolean z, boolean z2, x13 x13Var2, h13 h13Var, lf1 lf1Var, int i2, int i3) {
        hl3 hl3Var2;
        int i4;
        int i5;
        x13 x13Var3;
        int i6;
        int i7;
        h13 h13Var2;
        int i8;
        int i9;
        int i10;
        h13 h13Var3;
        x13 x13Var4;
        boolean z3;
        zb7 zb7VarU;
        h13 h13Var4;
        boolean z4;
        aj0Var.getClass();
        du6Var.getClass();
        list.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(761546673);
        int i11 = (b33Var.g(aj0Var) ? 4 : 2) | i2 | (b33Var.g(du6Var) ? 32 : 16) | (b33Var.e(i) ? 256 : 128);
        if ((i2 & 3072) == 0) {
            i11 |= b33Var.g(list) ? 2048 : 1024;
        }
        int i12 = i11 | (b33Var.i(x13Var) ? 16384 : 8192);
        if ((i2 & 196608) == 0) {
            hl3Var2 = hl3Var;
            i12 |= b33Var.g(hl3Var2) ? 131072 : 65536;
        } else {
            hl3Var2 = hl3Var;
        }
        int i13 = 12582912 | i12;
        int i14 = i3 & 256;
        if (i14 == 0) {
            if ((100663296 & i2) == 0) {
                i13 |= b33Var.h(z2) ? 67108864 : 33554432;
            }
            i4 = i3 & 512;
            if (i4 == 0) {
                i6 = i13 | 805306368;
                i5 = 196608;
                x13Var3 = x13Var2;
            } else {
                i5 = 196608;
                x13Var3 = x13Var2;
                i6 = i13 | (b33Var.i(x13Var3) ? 536870912 : 268435456);
            }
            i7 = i3 & 2048;
            if (i7 == 0) {
                i8 = 54;
                h13Var2 = h13Var;
            } else {
                h13Var2 = h13Var;
                i8 = 6 | (b33Var.i(h13Var2) ? ' ' : (char) 16);
            }
            i9 = i8;
            i10 = i6;
            if (b33Var.S(i10 & 1, (i6 & 306259091) == 306259090 || (i9 & 19) != 18)) {
                b33Var.V();
                x13 x13Var5 = x13Var3;
                h13Var3 = h13Var2;
                x13Var4 = x13Var5;
                z3 = z;
            } else {
                boolean z5 = i14 != 0 ? false : z2;
                if (i4 != 0) {
                    x13Var3 = null;
                }
                h13 h13Var5 = i7 != 0 ? null : h13Var2;
                int i15 = i10 >> 3;
                pj8 pj8VarV1 = aj0Var.v1(du6Var, b33Var, (i15 & 14) | ((i10 << 3) & 112));
                Object objP = b33Var.P();
                zh0 zh0Var = kf1.a;
                if (objP == zh0Var) {
                    objP = n62.N(Boolean.FALSE);
                    b33Var.k0(objP);
                }
                zq5 zq5Var = (zq5) objP;
                z2 = z5;
                int i16 = i10 >> 9;
                String str = (String) x13Var.d(pj8VarV1.getValue(), b33Var, Integer.valueOf(i16 & 112));
                int i17 = i10 >> 6;
                String strI = un9.i(i, b33Var);
                String str2 = z2 ? str : null;
                Object objP2 = b33Var.P();
                if (objP2 == zh0Var) {
                    objP2 = new f37(zq5Var, (byte) 18);
                    b33Var.k0(objP2);
                }
                i(strI, str2, hl3Var2, true, (f13) objP2, z2 ? null : str, null, null, 0, 0, 0L, false, null, b33Var, (i16 & 896) | 27648, 0, 65440);
                if (((Boolean) zq5Var.getValue()).booleanValue()) {
                    b33Var.b0(1220458980);
                    String strI2 = un9.i(i, b33Var);
                    Object value = pj8VarV1.getValue();
                    boolean z6 = ((i10 & 14) == 4) | ((i9 & 112) == 32) | ((i10 & 112) == 32);
                    Object objP3 = b33Var.P();
                    if (z6 || objP3 == zh0Var) {
                        z4 = false;
                        objP3 = new tl7(h13Var5, aj0Var, du6Var, 0 == true ? 1 : 0);
                        b33Var.k0(objP3);
                    } else {
                        z4 = false;
                    }
                    h13 h13Var6 = (h13) objP3;
                    Object objP4 = b33Var.P();
                    if (objP4 == zh0Var) {
                        objP4 = new f37(zq5Var, (byte) 19);
                        b33Var.k0(objP4);
                    }
                    f13 f13Var = (f13) objP4;
                    int i18 = (i17 & 112) | i5 | (i15 & 7168) | (i16 & 3670016);
                    boolean z7 = z4;
                    h13Var4 = h13Var5;
                    s22.c(strI2, list, value, x13Var, h13Var6, f13Var, x13Var3, b33Var, i18, 0);
                    b33Var.q(z7);
                } else {
                    h13Var4 = h13Var5;
                    b33Var.b0(1220655985);
                    b33Var.q(false);
                }
                x13Var4 = x13Var3;
                z3 = true;
                h13Var3 = h13Var4;
            }
            boolean z8 = z2;
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new m37(aj0Var, du6Var, i, list, x13Var, hl3Var, z3, z8, x13Var4, h13Var3, i2, i3);
                return;
            }
            return;
        }
        i13 = 113246208 | i12;
        i4 = i3 & 512;
        if (i4 == 0) {
        }
        i7 = i3 & 2048;
        if (i7 == 0) {
        }
        i9 = i8;
        i10 = i6;
        if (b33Var.S(i10 & 1, (i6 & 306259091) == 306259090 || (i9 & 19) != 18)) {
        }
        boolean z82 = z2;
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final void d(String str, lf1 lf1Var, int i) {
        int i2;
        b33 b33Var;
        str.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(574268625);
        if ((i & 6) == 0) {
            i2 = i | (b33Var2.g(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (b33Var2.S(i2 & 1, (i2 & 3) != 2)) {
            rb2 rb2Var = i89.b;
            b33Var = b33Var2;
            z69.b(str, rr5.i0(il5.b, 16.0f, 8.0f, 16.0f, 8.0f), ((k76) b33Var2.k(i89.a)).f, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(((dh9) b33Var2.k(rb2Var)).e, 0L, hk8.h(13), ((dh9) b33Var2.k(rb2Var)).c.a.c, null, null, null, 0L, null, 0, hk8.h(16), null, 0, 16646137), b33Var, i2 & 14, 0, 131064);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new s93((byte) 1, i, str);
        }
    }

    public static final void e(String str, String str2, hl3 hl3Var, String str3, boolean z, lf1 lf1Var, int i, int i2) {
        String str4;
        int i3;
        String str5;
        int i4;
        String str6;
        boolean z2;
        str.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1519580828);
        int i5 = i | (b33Var.g(str) ? 4 : 2);
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 = i5 | 48;
            str4 = str2;
        } else {
            str4 = str2;
            i3 = i5 | (b33Var.g(str4) ? 32 : 16);
        }
        int i7 = i3 | (b33Var.g(hl3Var) ? 256 : 128);
        int i8 = i2 & 8;
        if (i8 != 0) {
            i4 = i7 | 3072;
            str5 = str3;
        } else {
            str5 = str3;
            i4 = i7 | (b33Var.g(str5) ? 2048 : 1024);
        }
        int i9 = i4 | 24576;
        if (b33Var.S(i9 & 1, (i9 & 9363) != 9362)) {
            if (i6 != 0) {
                str4 = null;
            }
            str6 = i8 != 0 ? null : str5;
            int i10 = (i9 & 14) | 24576 | (i9 & 112) | (i9 & 896) | 3072 | ((i9 << 9) & 3670016);
            String str7 = str4;
            i(str, str7, hl3Var, true, null, str6, null, null, 0, 0, 0L, false, null, b33Var, i10, 0, 65440);
            z2 = true;
            str4 = str7;
        } else {
            b33Var.V();
            str6 = str5;
            z2 = z;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new s56(str, str4, hl3Var, str6, z2, i, i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(final String str, final float f, final ce1 ce1Var, lf1 lf1Var, final int i) {
        int i2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1111949708);
        if ((i & 6) == 0) {
            i2 = (b33Var.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var.d(f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var.i(ce1Var) ? 256 : 128;
        }
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            iq2 iq2Var = (iq2) b33Var.k(a);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = new Object();
                b33Var.k0(objP);
            }
            if (iq2Var != null) {
                b33Var.b0(863193043);
                boolean zI = b33Var.i(iq2Var) | b33Var.i(objP);
                Object objP2 = b33Var.P();
                if (zI || objP2 == zh0Var) {
                    objP2 = new y97(iq2Var, objP, (byte) 8);
                    b33Var.k0(objP2);
                }
                mj7.R(iq2Var, (h13) objP2, b33Var);
            } else {
                b33Var.b0(989241102);
            }
            b33Var.q(false);
            if (iq2Var != null) {
                objP.getClass();
                if (iq2Var.a == null) {
                    iq2Var.a = objP;
                    iq2Var.b.setValue(Boolean.TRUE);
                }
                boolean z = iq2Var.a == objP;
                float f2 = ((d72) b33Var.k(b)).X;
                il5 il5Var = il5.b;
                ll5 ll5VarH0 = rr5.h0(l68.f(il5Var, 1.0f), 16.0f, 0.0f, 2);
                ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
                int iHashCode = Long.hashCode(b33Var.U);
                sb6 sb6VarM = b33Var.m();
                ll5 ll5VarB = bi1.B(b33Var, ll5VarH0);
                ff1.l.getClass();
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(p74.W0);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, t.O0, ka1VarA);
                nl8.B(b33Var, t.N0, sb6VarM);
                nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                nl8.y(b33Var);
                nl8.B(b33Var, t.M0, ll5VarB);
                if (z) {
                    if (d72.a(f2, 0.0f) > 0) {
                        fo0.C(f2, 2067000682, b33Var, b33Var, il5Var);
                    } else {
                        b33Var.b0(-347457544);
                    }
                    b33Var.q(false);
                } else {
                    b33Var.b0(2066997865);
                    u06.x(il5Var, str != null ? f : 2.0f + f + 0.0f, b33Var, false);
                }
                if (str != null) {
                    b33Var.b0(2067002587);
                    d(str, b33Var, i2 & 14);
                } else {
                    b33Var.b0(-347412904);
                }
                b33Var.q(false);
                g(null, ce1Var, b33Var, (i2 >> 3) & 112);
                b33Var.q(true);
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: zl7
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(i | 1);
                    am7.f(str, f, ce1Var, (lf1) obj, iT0);
                    return dj9.a;
                }
            };
        }
    }

    public static final void g(ll5 ll5Var, ce1 ce1Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1321282524);
        int i2 = i | 6;
        if ((i & 48) == 0) {
            i2 |= b33Var.i(ce1Var) ? 32 : 16;
        }
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            il5 il5Var = il5.b;
            n62.d(bi1.h(rr5.B(l68.f(il5Var, 1.0f), c), ((k76) b33Var.k(i89.a)).b, oz.z), 0.0f, 0L, 1.0f, 0.0f, 0.0f, true, ce1Var, b33Var, ((i2 << 18) & 29360128) | 1575936, 54);
            ll5Var = il5Var;
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new nl(ll5Var, ce1Var, i, (byte) 5);
        }
    }

    public static final void h(int i, lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1079910795);
        if (b33Var.S(i & 1, i != 0)) {
            iq2 iq2Var = (iq2) b33Var.k(a);
            if (iq2Var != null && iq2Var.a == null) {
                iq2Var.a = iq2Var;
                iq2Var.b.setValue(Boolean.TRUE);
            }
            float f = ((d72) b33Var.k(b)).X;
            if (d72.a(f, 0.0f) > 0) {
                b33Var.b0(1587816785);
                u06.x(il5.b, f, b33Var, false);
            } else {
                b33Var.b0(1977706989);
                b33Var.q(false);
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new i07(i, (byte) 12);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x05d7  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x05f3  */
    /* JADX WARN: Removed duplicated region for block: B:263:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0123  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i(final String str, String str2, hl3 hl3Var, boolean z, f13 f13Var, String str3, v13 v13Var, cp cpVar, int i, int i2, long j, boolean z2, x13 x13Var, lf1 lf1Var, final int i3, final int i4, final int i5) {
        int i6;
        String str4;
        int i7;
        hl3 hl3Var2;
        int i8;
        boolean z3;
        int i9;
        int i10;
        final String str5;
        int i11;
        v13 v13Var2;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        final f13 f13Var2;
        final cp cpVar2;
        final boolean z4;
        final v13 v13Var3;
        String str6;
        final hl3 hl3Var3;
        final boolean z5;
        final int i23;
        final int i24;
        final long j2;
        final x13 x13Var2;
        zb7 zb7VarU;
        int i25;
        float f;
        long j3;
        v13 v13Var4;
        x13 x13Var3;
        boolean z6;
        int i26;
        hl3 hl3Var4;
        cp cpVar3;
        int i27;
        int i28;
        long j4;
        boolean z7;
        x13 x13Var4;
        String str7;
        v13 v13Var5;
        str.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-802724199);
        if ((i3 & 6) == 0) {
            i6 = (b33Var.g(str) ? 4 : 2) | i3;
        } else {
            i6 = i3;
        }
        int i29 = i5 & 2;
        if (i29 != 0) {
            i6 |= 48;
        } else {
            if ((i3 & 48) == 0) {
                str4 = str2;
                i6 |= b33Var.g(str4) ? 32 : 16;
            }
            i7 = i5 & 4;
            if (i7 == 0) {
                i6 |= 384;
            } else {
                if ((i3 & 384) == 0) {
                    hl3Var2 = hl3Var;
                    i6 |= b33Var.g(hl3Var2) ? 256 : 128;
                }
                i8 = i5 & 8;
                if (i8 != 0) {
                    i6 |= 3072;
                } else {
                    if ((i3 & 3072) == 0) {
                        z3 = z;
                        i6 |= b33Var.h(z3) ? 2048 : 1024;
                    }
                    i9 = i5 & 16;
                    if (i9 == 0) {
                        i6 |= 24576;
                    } else {
                        if ((i3 & 24576) == 0) {
                            i6 |= b33Var.i(f13Var) ? 16384 : 8192;
                        }
                        int i30 = i6 | 196608;
                        i10 = i5 & 64;
                        if (i10 == 0) {
                            if ((1572864 & i3) == 0) {
                                str5 = str3;
                                i30 |= b33Var.g(str5) ? 1048576 : 524288;
                            }
                            i11 = i5 & 128;
                            if (i11 == 0) {
                                i30 |= 12582912;
                                v13Var2 = v13Var;
                            } else {
                                v13Var2 = v13Var;
                                if ((i3 & 12582912) == 0) {
                                    i30 |= b33Var.i(v13Var2) ? 8388608 : 4194304;
                                }
                            }
                            if ((i5 & 256) == 0) {
                                i30 |= 100663296;
                            } else if ((i3 & 100663296) == 0) {
                                i30 |= b33Var.h(false) ? 67108864 : 33554432;
                            }
                            i12 = i5 & 512;
                            if (i12 == 0) {
                                i30 |= 805306368;
                            } else if ((i3 & 805306368) == 0) {
                                i30 |= b33Var.g(cpVar) ? 536870912 : 268435456;
                            }
                            i13 = i30;
                            i14 = i5 & 1024;
                            if (i14 == 0) {
                                i16 = i4 | 6;
                                i15 = i14;
                            } else if ((i4 & 6) == 0) {
                                i15 = i14;
                                i16 = i4 | (b33Var.e(i) ? 4 : 2);
                            } else {
                                i15 = i14;
                                i16 = i4;
                            }
                            i17 = i5 & 2048;
                            if (i17 == 0) {
                                i16 |= 48;
                                i18 = i17;
                            } else if ((i4 & 48) == 0) {
                                i18 = i17;
                                i16 |= b33Var.e(i2) ? 32 : 16;
                            } else {
                                i18 = i17;
                            }
                            int i31 = i16;
                            int i32 = i31 | 3456;
                            i19 = i5 & 16384;
                            if (i19 == 0) {
                                i20 = i31 | 28032;
                            } else if ((i4 & 24576) == 0) {
                                i20 = i32 | (b33Var.h(z2) ? 16384 : 8192);
                            } else {
                                i20 = i32;
                            }
                            i21 = i5 & 32768;
                            if (i21 == 0) {
                                i20 |= 196608;
                            } else if ((i4 & 196608) == 0) {
                                i20 |= b33Var.i(x13Var) ? 131072 : 65536;
                            }
                            i22 = i20;
                            if (b33Var.S(i13 & 1, (i13 & 306783379) == 306783378 || (i22 & 74899) != 74898)) {
                                b33Var.V();
                                f13Var2 = f13Var;
                                cpVar2 = cpVar;
                                z4 = z2;
                                v13Var3 = v13Var2;
                                str6 = str4;
                                hl3Var3 = hl3Var2;
                                z5 = z3;
                                i23 = i;
                                i24 = i2;
                                j2 = j;
                                x13Var2 = x13Var;
                            } else {
                                if (i29 != 0) {
                                    str4 = null;
                                }
                                if (i7 != 0) {
                                    hl3Var2 = null;
                                }
                                if (i8 != 0) {
                                    z3 = true;
                                }
                                f13 f13Var3 = i9 != 0 ? null : f13Var;
                                if (i10 != 0) {
                                    str5 = null;
                                }
                                if (i11 != 0) {
                                    v13Var2 = null;
                                }
                                cp cpVar4 = i12 != 0 ? null : cpVar;
                                int i33 = i15 != 0 ? Integer.MAX_VALUE : i;
                                int i34 = i18 == 0 ? i2 : Integer.MAX_VALUE;
                                di7 di7Var = l91.u;
                                long jD = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
                                boolean z8 = i19 != 0 ? true : z2;
                                x13 x13Var5 = i21 != 0 ? null : x13Var;
                                k76 k76Var = (k76) b33Var.k(i89.a);
                                if (z3) {
                                    i25 = i34;
                                    f = 1.0f;
                                } else {
                                    i25 = i34;
                                    f = 0.38f;
                                }
                                String str8 = str5;
                                il5 il5Var = il5.b;
                                str6 = str4;
                                boolean z9 = z8;
                                hl3 hl3Var5 = hl3Var2;
                                ll5 ll5VarG0 = rr5.g0(l68.j(l68.f(il5Var, 1.0f), 56.0f, 0.0f, 2).c((f13Var3 == null || !z3) ? il5Var : eh9.b0(il5Var, null, f13Var3)), 16.0f, 8.0f);
                                el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
                                int iHashCode = Long.hashCode(b33Var.U);
                                sb6 sb6VarM = b33Var.m();
                                ll5 ll5VarB = bi1.B(b33Var, ll5VarG0);
                                ff1.l.getClass();
                                b33Var.e0();
                                boolean z10 = b33Var.T;
                                f13 f13Var4 = f13Var3;
                                do3 do3Var = p74.W0;
                                if (z10) {
                                    b33Var.l(do3Var);
                                } else {
                                    b33Var.n0();
                                }
                                ne1 ne1Var = t.O0;
                                nl8.B(b33Var, ne1Var, el7VarA);
                                ne1 ne1Var2 = t.N0;
                                nl8.B(b33Var, ne1Var2, sb6VarM);
                                Integer numValueOf = Integer.valueOf(iHashCode);
                                boolean z11 = z3;
                                ne1 ne1Var3 = t.P0;
                                nl8.B(b33Var, ne1Var3, numValueOf);
                                nl8.y(b33Var);
                                ne1 ne1Var4 = t.M0;
                                nl8.B(b33Var, ne1Var4, ll5VarB);
                                zh0 zh0Var = kf1.a;
                                if (hl3Var5 != null) {
                                    b33Var.b0(1150957422);
                                    boolean zD = b33Var.d(f);
                                    Object objP = b33Var.P();
                                    if (zD || objP == zh0Var) {
                                        v13Var4 = v13Var2;
                                        objP = new mq6(f, (byte) 7);
                                        b33Var.k0(objP);
                                    } else {
                                        v13Var4 = v13Var2;
                                    }
                                    ll5 ll5VarC = yd5.C(il5Var, (h13) objP);
                                    x13Var3 = x13Var5;
                                    b85 b85VarC = de0.c(t.j0, false);
                                    j3 = jD;
                                    int iHashCode2 = Long.hashCode(b33Var.U);
                                    sb6 sb6VarM2 = b33Var.m();
                                    ll5 ll5VarB2 = bi1.B(b33Var, ll5VarC);
                                    b33Var.e0();
                                    if (b33Var.T) {
                                        b33Var.l(do3Var);
                                    } else {
                                        b33Var.n0();
                                    }
                                    nl8.B(b33Var, ne1Var, b85VarC);
                                    nl8.B(b33Var, ne1Var2, sb6VarM2);
                                    fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
                                    nl8.B(b33Var, ne1Var4, ll5VarB2);
                                    fi3.a(hl3Var5, null, l68.m(il5Var, 22.0f), k76Var.e, b33Var, ((i13 >> 6) & 14) | 432, 0);
                                    hl3Var4 = hl3Var5;
                                    b33Var.b0(-1528388137);
                                    i26 = 0;
                                    b33Var.q(false);
                                    z6 = true;
                                    b33Var.q(true);
                                    d6.j(b33Var, l68.o(il5Var, 16.0f));
                                    b33Var.q(false);
                                } else {
                                    j3 = jD;
                                    v13Var4 = v13Var2;
                                    x13Var3 = x13Var5;
                                    z6 = true;
                                    i26 = 0;
                                    hl3Var4 = hl3Var5;
                                    b33Var.b0(1151294733);
                                    b33Var.q(false);
                                }
                                e84 e84Var = new e84(1.0f, z6);
                                vs vsVar = rw.e;
                                lb0 lb0Var = t.v0;
                                hl3 hl3Var6 = hl3Var4;
                                ka1 ka1VarA = ia1.a(vsVar, lb0Var, b33Var, i26);
                                int iHashCode3 = Long.hashCode(b33Var.U);
                                sb6 sb6VarM3 = b33Var.m();
                                ll5 ll5VarB3 = bi1.B(b33Var, e84Var);
                                b33Var.e0();
                                if (b33Var.T) {
                                    b33Var.l(do3Var);
                                } else {
                                    b33Var.n0();
                                }
                                nl8.B(b33Var, ne1Var, ka1VarA);
                                nl8.B(b33Var, ne1Var2, sb6VarM3);
                                fo0.t(iHashCode3, b33Var, ne1Var3, b33Var);
                                nl8.B(b33Var, ne1Var4, ll5VarB3);
                                ma1 ma1Var = ma1.b;
                                boolean zD2 = b33Var.d(f);
                                Object objP2 = b33Var.P();
                                if (zD2 || objP2 == zh0Var) {
                                    objP2 = new mq6(f, (byte) 8);
                                    b33Var.k0(objP2);
                                }
                                ll5 ll5VarC2 = yd5.C(il5Var, (h13) objP2);
                                ka1 ka1VarA2 = ia1.a(vsVar, lb0Var, b33Var, 0);
                                int iHashCode4 = Long.hashCode(b33Var.U);
                                sb6 sb6VarM4 = b33Var.m();
                                ll5 ll5VarB4 = bi1.B(b33Var, ll5VarC2);
                                b33Var.e0();
                                if (b33Var.T) {
                                    b33Var.l(do3Var);
                                } else {
                                    b33Var.n0();
                                }
                                nl8.B(b33Var, ne1Var, ka1VarA2);
                                nl8.B(b33Var, ne1Var2, sb6VarM4);
                                fo0.t(iHashCode4, b33Var, ne1Var3, b33Var);
                                nl8.B(b33Var, ne1Var4, ll5VarB4);
                                if (cpVar4 != null) {
                                    b33Var.b0(-532803515);
                                    int i35 = i33;
                                    z69.c(cpVar4, null, k76Var.e, 0L, 0L, null, 0L, 2, false, i35, 0, null, null, q(b33Var), b33Var, (i13 >> 27) & 14, ((i22 << 12) & 57344) | 384, 241658);
                                    cpVar3 = cpVar4;
                                    b33Var.q(false);
                                    i27 = i35;
                                } else {
                                    cpVar3 = cpVar4;
                                    b33Var.b0(-532642935);
                                    z69.b(str, null, k76Var.e, 0L, null, 0L, null, 0L, 2, false, i33, 0, q(b33Var), b33Var, i13 & 14, ((i22 << 12) & 57344) | 384, 110586);
                                    i27 = i33;
                                    b33Var.q(false);
                                }
                                if (str6 == null || str6.length() == 0) {
                                    i28 = i25;
                                    j4 = j3;
                                    z7 = false;
                                    b33Var.b0(-532049223);
                                    b33Var.q(false);
                                } else {
                                    b33Var.b0(-532436103);
                                    j4 = j3;
                                    int i36 = i25;
                                    z69.b(str6, rr5.j0(il5Var, 0.0f, 2.0f, 0.0f, 0.0f, 13), di9.a(j4, k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var)) ? k76Var.f : j4, 0L, null, 0L, null, 0L, 2, false, i36, 0, p(b33Var), b33Var, ((i13 >> 3) & 14) | 48, (57344 & (i22 << 9)) | 384, 110584);
                                    i28 = i36;
                                    z7 = false;
                                    b33Var.q(false);
                                }
                                b33Var.q(true);
                                if (x13Var3 == null) {
                                    b33Var.b0(-737738922);
                                    b33Var.q(z7);
                                    x13Var4 = x13Var3;
                                } else {
                                    b33Var.b0(807485963);
                                    x13Var4 = x13Var3;
                                    x13Var4.d(ma1Var, b33Var, Integer.valueOf(((i22 >> 12) & 112) | 6));
                                    b33Var.q(false);
                                }
                                b33Var.q(true);
                                if (str8 != null) {
                                    b33Var.b0(1152338720);
                                    b89 b89VarP = p(b33Var);
                                    long j5 = k76Var.f;
                                    ll5 ll5VarQ = l68.q(rr5.j0(il5Var, 8.0f, 0.0f, 0.0f, 0.0f, 14), 0.0f, 170.0f, 1);
                                    boolean zD3 = b33Var.d(f);
                                    Object objP3 = b33Var.P();
                                    if (zD3 || objP3 == zh0Var) {
                                        objP3 = new mq6(f, (byte) 9);
                                        b33Var.k0(objP3);
                                    }
                                    str7 = str8;
                                    z69.b(str7, yd5.C(ll5VarQ, (h13) objP3), j5, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89VarP, b33Var, (i13 >> 18) & 14, 24960, 110584);
                                    b33Var.q(false);
                                    v13Var5 = v13Var4;
                                } else {
                                    str7 = str8;
                                    if (v13Var4 != null) {
                                        fo0.s(8.0f, 1152694166, b33Var, b33Var, il5Var);
                                        v13Var5 = v13Var4;
                                        v13Var5.l(b33Var, Integer.valueOf((i13 >> 21) & 14));
                                        b33Var.q(false);
                                    } else {
                                        v13Var5 = v13Var4;
                                        if (f13Var4 != null && z11 && z9) {
                                            b33Var.b0(1422661446);
                                            b(0, b33Var);
                                            b33Var.q(false);
                                        } else {
                                            b33Var.b0(1152858125);
                                            b33Var.q(false);
                                        }
                                    }
                                }
                                b33Var.q(true);
                                cpVar2 = cpVar3;
                                x13Var2 = x13Var4;
                                j2 = j4;
                                str5 = str7;
                                z4 = z9;
                                f13Var2 = f13Var4;
                                z5 = z11;
                                i24 = i28;
                                i23 = i27;
                                v13Var3 = v13Var5;
                                hl3Var3 = hl3Var6;
                            }
                            zb7VarU = b33Var.u();
                            if (zb7VarU == null) {
                                final String str9 = str6;
                                zb7VarU.d = new v13() { // from class: yl7
                                    @Override // defpackage.v13
                                    public final Object l(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        int iT0 = o42.t0(i3 | 1);
                                        int iT02 = o42.t0(i4);
                                        am7.i(str, str9, hl3Var3, z5, f13Var2, str5, v13Var3, cpVar2, i23, i24, j2, z4, x13Var2, (lf1) obj, iT0, iT02, i5);
                                        return dj9.a;
                                    }
                                };
                                return;
                            }
                            return;
                        }
                        i30 = i6 | 1769472;
                        str5 = str3;
                        i11 = i5 & 128;
                        if (i11 == 0) {
                        }
                        if ((i5 & 256) == 0) {
                        }
                        i12 = i5 & 512;
                        if (i12 == 0) {
                        }
                        i13 = i30;
                        i14 = i5 & 1024;
                        if (i14 == 0) {
                        }
                        i17 = i5 & 2048;
                        if (i17 == 0) {
                        }
                        int i312 = i16;
                        int i322 = i312 | 3456;
                        i19 = i5 & 16384;
                        if (i19 == 0) {
                        }
                        i21 = i5 & 32768;
                        if (i21 == 0) {
                        }
                        i22 = i20;
                        if (b33Var.S(i13 & 1, (i13 & 306783379) == 306783378 || (i22 & 74899) != 74898)) {
                        }
                        zb7VarU = b33Var.u();
                        if (zb7VarU == null) {
                        }
                    }
                    int i302 = i6 | 196608;
                    i10 = i5 & 64;
                    if (i10 == 0) {
                    }
                    str5 = str3;
                    i11 = i5 & 128;
                    if (i11 == 0) {
                    }
                    if ((i5 & 256) == 0) {
                    }
                    i12 = i5 & 512;
                    if (i12 == 0) {
                    }
                    i13 = i302;
                    i14 = i5 & 1024;
                    if (i14 == 0) {
                    }
                    i17 = i5 & 2048;
                    if (i17 == 0) {
                    }
                    int i3122 = i16;
                    int i3222 = i3122 | 3456;
                    i19 = i5 & 16384;
                    if (i19 == 0) {
                    }
                    i21 = i5 & 32768;
                    if (i21 == 0) {
                    }
                    i22 = i20;
                    if (b33Var.S(i13 & 1, (i13 & 306783379) == 306783378 || (i22 & 74899) != 74898)) {
                    }
                    zb7VarU = b33Var.u();
                    if (zb7VarU == null) {
                    }
                }
                z3 = z;
                i9 = i5 & 16;
                if (i9 == 0) {
                }
                int i3022 = i6 | 196608;
                i10 = i5 & 64;
                if (i10 == 0) {
                }
                str5 = str3;
                i11 = i5 & 128;
                if (i11 == 0) {
                }
                if ((i5 & 256) == 0) {
                }
                i12 = i5 & 512;
                if (i12 == 0) {
                }
                i13 = i3022;
                i14 = i5 & 1024;
                if (i14 == 0) {
                }
                i17 = i5 & 2048;
                if (i17 == 0) {
                }
                int i31222 = i16;
                int i32222 = i31222 | 3456;
                i19 = i5 & 16384;
                if (i19 == 0) {
                }
                i21 = i5 & 32768;
                if (i21 == 0) {
                }
                i22 = i20;
                if (b33Var.S(i13 & 1, (i13 & 306783379) == 306783378 || (i22 & 74899) != 74898)) {
                }
                zb7VarU = b33Var.u();
                if (zb7VarU == null) {
                }
            }
            hl3Var2 = hl3Var;
            i8 = i5 & 8;
            if (i8 != 0) {
            }
            z3 = z;
            i9 = i5 & 16;
            if (i9 == 0) {
            }
            int i30222 = i6 | 196608;
            i10 = i5 & 64;
            if (i10 == 0) {
            }
            str5 = str3;
            i11 = i5 & 128;
            if (i11 == 0) {
            }
            if ((i5 & 256) == 0) {
            }
            i12 = i5 & 512;
            if (i12 == 0) {
            }
            i13 = i30222;
            i14 = i5 & 1024;
            if (i14 == 0) {
            }
            i17 = i5 & 2048;
            if (i17 == 0) {
            }
            int i312222 = i16;
            int i322222 = i312222 | 3456;
            i19 = i5 & 16384;
            if (i19 == 0) {
            }
            i21 = i5 & 32768;
            if (i21 == 0) {
            }
            i22 = i20;
            if (b33Var.S(i13 & 1, (i13 & 306783379) == 306783378 || (i22 & 74899) != 74898)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
            }
        }
        str4 = str2;
        i7 = i5 & 4;
        if (i7 == 0) {
        }
        hl3Var2 = hl3Var;
        i8 = i5 & 8;
        if (i8 != 0) {
        }
        z3 = z;
        i9 = i5 & 16;
        if (i9 == 0) {
        }
        int i302222 = i6 | 196608;
        i10 = i5 & 64;
        if (i10 == 0) {
        }
        str5 = str3;
        i11 = i5 & 128;
        if (i11 == 0) {
        }
        if ((i5 & 256) == 0) {
        }
        i12 = i5 & 512;
        if (i12 == 0) {
        }
        i13 = i302222;
        i14 = i5 & 1024;
        if (i14 == 0) {
        }
        i17 = i5 & 2048;
        if (i17 == 0) {
        }
        int i3122222 = i16;
        int i3222222 = i3122222 | 3456;
        i19 = i5 & 16384;
        if (i19 == 0) {
        }
        i21 = i5 & 32768;
        if (i21 == 0) {
        }
        i22 = i20;
        if (b33Var.S(i13 & 1, (i13 & 306783379) == 306783378 || (i22 & 74899) != 74898)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final void j(final Integer num, final float f, final ce1 ce1Var, lf1 lf1Var, final int i) {
        int i2;
        String strI;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-942987621);
        if ((i & 6) == 0) {
            i2 = (b33Var.g(num) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            if (num == null) {
                b33Var.b0(836972876);
                b33Var.q(false);
                strI = null;
            } else {
                b33Var.b0(836972877);
                strI = un9.i(num.intValue(), b33Var);
                b33Var.q(false);
            }
            f(strI, 27.0f, ce1Var, b33Var, 432);
            f = 27.0f;
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: ul7
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(i | 1);
                    am7.j(num, f, ce1Var, (lf1) obj, iT0);
                    return dj9.a;
                }
            };
        }
    }

    public static final void k(final String str, float f, final ce1 ce1Var, lf1 lf1Var, final int i, final int i2) {
        str.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1773972783);
        int i3 = (b33Var.g(str) ? 4 : 2) | i;
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= b33Var.d(f) ? 32 : 16;
        }
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            if (i4 != 0) {
                f = 27.0f;
            }
            f(str, f, ce1Var, b33Var, i3 & 1022);
        } else {
            b33Var.V();
        }
        final float f2 = f;
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: xl7
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    am7.k(str, f2, ce1Var, (lf1) obj, o42.t0(i | 1), i2);
                    return dj9.a;
                }
            };
        }
    }

    public static final void l(aj0 aj0Var, du6 du6Var, x31 x31Var, int i, h13 h13Var, hl3 hl3Var, boolean z, lf1 lf1Var, int i2) {
        b33 b33Var;
        boolean z2;
        aj0Var.getClass();
        du6Var.getClass();
        h13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-363145899);
        int i3 = i2 | (b33Var2.g(aj0Var) ? 4 : 2) | (b33Var2.g(du6Var) ? 32 : 16) | (b33Var2.e(R.string.playback_crossfade_seconds) ? 256 : 128) | (b33Var2.g(x31Var) ? 2048 : 1024) | (b33Var2.i(h13Var) ? 131072 : 65536) | (b33Var2.g(hl3Var) ? 1048576 : 524288) | 905969664;
        if (b33Var2.S(i3 & 1, (302589075 & i3) != 302589074)) {
            pj8 pj8VarV1 = aj0Var.v1(du6Var, b33Var2, ((i3 >> 3) & 14) | ((i3 << 3) & 112));
            Object objP = b33Var2.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = n62.N(Boolean.FALSE);
                b33Var2.k0(objP);
            }
            zq5 zq5Var = (zq5) objP;
            Object objP2 = b33Var2.P();
            if (objP2 == zh0Var) {
                objP2 = wl1.i(((Number) pj8VarV1.getValue()).floatValue(), b33Var2);
            }
            a86 a86Var = (a86) objP2;
            float fH = ((Boolean) zq5Var.getValue()).booleanValue() ? a86Var.h() : ((Number) pj8VarV1.getValue()).floatValue();
            b33Var = b33Var2;
            i(un9.i(R.string.playback_crossfade_seconds, b33Var2), (String) h13Var.b(Float.valueOf(fH)), hl3Var, true, null, null, null, null, 0, 0, 0L, false, rw.Y(1088085397, new lx3(fH, aj0Var, du6Var, x31Var, i, zq5Var, a86Var), b33Var2), b33Var, ((i3 >> 12) & 896) | 3072, 196608, 32752);
            z2 = true;
        } else {
            b33Var = b33Var2;
            b33Var.V();
            z2 = z;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new l27(aj0Var, du6Var, x31Var, i, h13Var, hl3Var, z2, i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x012f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m(final aj0 aj0Var, final du6 du6Var, final int i, Integer num, final hl3 hl3Var, boolean z, boolean z2, Boolean bool, boolean z3, h13 h13Var, lf1 lf1Var, final int i2, final int i3) {
        int i4;
        Integer num2;
        hl3 hl3Var2;
        int i5;
        boolean z4;
        int i6;
        int i7;
        int i8;
        boolean z5;
        int i9;
        int i10;
        int i11;
        b33 b33Var;
        final boolean z6;
        final h13 h13Var2;
        final boolean z7;
        final Boolean bool2;
        final boolean z8;
        final Integer num3;
        zb7 zb7VarU;
        Boolean bool3;
        boolean z9;
        String strI;
        String str;
        f13 f13Var;
        aj0Var.getClass();
        du6Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-616830573);
        if ((i2 & 6) == 0) {
            i4 = ((i2 & 8) == 0 ? b33Var2.g(aj0Var) : b33Var2.i(aj0Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= (i2 & 64) == 0 ? b33Var2.g(du6Var) : b33Var2.i(du6Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= b33Var2.e(i) ? 256 : 128;
        }
        int i12 = i3 & 8;
        if (i12 != 0) {
            i4 |= 3072;
        } else {
            if ((i2 & 3072) == 0) {
                num2 = num;
                i4 |= b33Var2.g(num2) ? 2048 : 1024;
            }
            if ((i2 & 24576) != 0) {
                hl3Var2 = hl3Var;
                i4 |= b33Var2.g(hl3Var2) ? 16384 : 8192;
            } else {
                hl3Var2 = hl3Var;
            }
            i5 = i3 & 64;
            if (i5 == 0) {
                i4 |= 1572864;
                z4 = z;
            } else {
                z4 = z;
                if ((i2 & 1572864) == 0) {
                    i4 |= b33Var2.h(z4) ? 1048576 : 524288;
                }
            }
            int i13 = i4 | 12582912;
            i6 = i3 & 256;
            if (i6 != 0) {
                if ((100663296 & i2) == 0) {
                    i13 |= b33Var2.h(z2) ? 67108864 : 33554432;
                }
                i7 = i13 | 805306368;
                int i14 = i3 & 1024;
                Boolean bool4 = bool;
                char c2 = i14 != 0 ? (char) 6 : b33Var2.g(bool4) ? (char) 4 : (char) 2;
                i8 = i3 & 2048;
                if (i8 != 0) {
                    i9 = c2 | '0';
                    z5 = z3;
                } else {
                    z5 = z3;
                    i9 = c2 | (b33Var2.h(z5) ? ' ' : (char) 16);
                }
                int i15 = i9;
                i10 = i3 & 4096;
                if (i10 != 0) {
                    i11 = i15 | 384;
                } else {
                    i11 = i15 | (b33Var2.i(h13Var) ? 256 : 128);
                }
                if (b33Var2.S(i7 & 1, ((i7 & 306717843) == 306717842 && (i11 & 147) == 146) ? false : true)) {
                    Integer num4 = i12 != 0 ? null : num2;
                    if (i5 != 0) {
                        z4 = true;
                    }
                    boolean z10 = i6 != 0 ? false : z2;
                    if (i14 != 0) {
                        bool4 = null;
                    }
                    boolean z11 = i8 != 0 ? true : z5;
                    h13 h13Var3 = i10 != 0 ? null : h13Var;
                    int i16 = i7 >> 3;
                    boolean zBooleanValue = bool4 != null ? bool4.booleanValue() : ((Boolean) aj0Var.v1(du6Var, b33Var2, (i16 & 14) | ((i7 << 3) & 112)).getValue()).booleanValue();
                    z83 z83Var = (z83) b33Var2.k(jg1.m);
                    Integer num5 = num4;
                    boolean z12 = ((i11 & 896) == 256) | ((i7 & 14) == 4 || ((i7 & 8) != 0 && b33Var2.i(aj0Var))) | ((i7 & 112) == 32 || ((i7 & 64) != 0 && b33Var2.i(du6Var)));
                    Object objP = b33Var2.P();
                    zh0 zh0Var = kf1.a;
                    if (z12 || objP == zh0Var) {
                        bool3 = bool4;
                        objP = new tl7(h13Var3, aj0Var, du6Var, (byte) 1);
                        b33Var2.k0(objP);
                    } else {
                        bool3 = bool4;
                    }
                    h13 h13Var4 = (h13) objP;
                    int i17 = i7 >> 6;
                    h13 h13Var5 = h13Var3;
                    String strI2 = un9.i(i, b33Var2);
                    b33Var2.b0(-2128702635);
                    if (num5 == null) {
                        b33Var2.b0(-2128702636);
                        b33Var2.q(false);
                        z9 = false;
                        strI = null;
                    } else {
                        z9 = false;
                        b33Var2.b0(-2128702635);
                        strI = un9.i(num5.intValue(), b33Var2);
                        b33Var2.q(false);
                    }
                    b33Var2.q(z9);
                    boolean z13 = z4 || !z11;
                    if (z10 || !z4) {
                        str = strI;
                        b33Var2.b0(-2128579318);
                        b33Var2.q(false);
                        f13Var = null;
                    } else {
                        b33Var2.b0(-2128565987);
                        boolean zI = b33Var2.i(z83Var) | b33Var2.g(h13Var4) | b33Var2.h(zBooleanValue);
                        str = strI;
                        Object objP2 = b33Var2.P();
                        if (zI || objP2 == zh0Var) {
                            objP2 = new kx6(z83Var, h13Var4, zBooleanValue, (byte) 2);
                            b33Var2.k0(objP2);
                        }
                        f13Var = (f13) objP2;
                        b33Var2.q(false);
                    }
                    b33Var = b33Var2;
                    i(strI2, str, hl3Var2, z13, f13Var, null, rw.Y(-1822489800, new vl7((byte) 1, h13Var4, zBooleanValue, z4), b33Var2), null, 0, 0, 0L, false, null, b33Var, (i17 & 896) | 12582912 | (234881024 & i16), 0, 65120);
                    num3 = num5;
                    z7 = z4;
                    z6 = z10;
                    z8 = z11;
                    bool2 = bool3;
                    h13Var2 = h13Var5;
                } else {
                    b33Var = b33Var2;
                    b33Var.V();
                    z6 = z2;
                    h13Var2 = h13Var;
                    z7 = z4;
                    bool2 = bool4;
                    z8 = z5;
                    num3 = num2;
                }
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    zb7VarU.d = new v13() { // from class: rl7
                        @Override // defpackage.v13
                        public final Object l(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            am7.m(aj0Var, du6Var, i, num3, hl3Var, z7, z6, bool2, z8, h13Var2, (lf1) obj, o42.t0(i2 | 1), i3);
                            return dj9.a;
                        }
                    };
                    return;
                }
                return;
            }
            i13 = i4 | 113246208;
            i7 = i13 | 805306368;
            int i142 = i3 & 1024;
            Boolean bool42 = bool;
            if (i142 != 0) {
            }
            i8 = i3 & 2048;
            if (i8 != 0) {
            }
            int i152 = i9;
            i10 = i3 & 4096;
            if (i10 != 0) {
            }
            if (b33Var2.S(i7 & 1, ((i7 & 306717843) == 306717842 && (i11 & 147) == 146) ? false : true)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU != null) {
            }
        }
        num2 = num;
        if ((i2 & 24576) != 0) {
        }
        i5 = i3 & 64;
        if (i5 == 0) {
        }
        int i132 = i4 | 12582912;
        i6 = i3 & 256;
        if (i6 != 0) {
        }
        i7 = i132 | 805306368;
        int i1422 = i3 & 1024;
        Boolean bool422 = bool;
        if (i1422 != 0) {
        }
        i8 = i3 & 2048;
        if (i8 != 0) {
        }
        int i1522 = i9;
        i10 = i3 & 4096;
        if (i10 != 0) {
        }
        if (b33Var2.S(i7 & 1, ((i7 & 306717843) == 306717842 && (i11 & 147) == 146) ? false : true)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
        }
    }

    public static final void n(final String str, final boolean z, final h13 h13Var, final String str2, final hl3 hl3Var, final boolean z2, lf1 lf1Var, final int i) {
        String str3;
        int i2;
        String str4;
        b33 b33Var;
        str.getClass();
        h13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-157508416);
        if ((i & 6) == 0) {
            str3 = str;
            i2 = (b33Var2.g(str3) ? 4 : 2) | i;
        } else {
            str3 = str;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var2.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var2.i(h13Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            str4 = str2;
            i2 |= b33Var2.g(str4) ? 2048 : 1024;
        } else {
            str4 = str2;
        }
        if ((i & 24576) == 0) {
            i2 |= b33Var2.g(hl3Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= b33Var2.h(z2) ? 131072 : 65536;
        }
        byte b2 = 0;
        if (b33Var2.S(i2 & 1, (74899 & i2) != 74898)) {
            z83 z83Var = (z83) b33Var2.k(jg1.m);
            boolean zI = ((i2 & 112) == 32) | ((i2 & 896) == 256) | b33Var2.i(z83Var);
            Object objP = b33Var2.P();
            if (zI || objP == kf1.a) {
                objP = new kx6(z83Var, h13Var, z, (byte) 1);
                b33Var2.k0(objP);
            }
            int i3 = (i2 & 14) | 12582912;
            int i4 = i2 >> 6;
            b33Var = b33Var2;
            i(str3, str4, hl3Var, z2, (f13) objP, null, rw.Y(-1072824475, new vl7(b2, h13Var, z, z2), b33Var2), null, 0, 0, 0L, false, null, b33Var, i3 | (i4 & 112) | (i4 & 896) | (i4 & 7168), 0, 65376);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: wl7
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    am7.n(str, z, h13Var, str2, hl3Var, z2, (lf1) obj, o42.t0(i | 1));
                    return dj9.a;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0166  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void o(aj0 aj0Var, du6 du6Var, int i, x31 x31Var, h13 h13Var, Float f, hl3 hl3Var, boolean z, lf1 lf1Var, int i2) {
        boolean z2;
        zh0 zh0Var;
        Object objP;
        aj0Var.getClass();
        du6Var.getClass();
        h13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1250363011);
        int i3 = (b33Var.g(aj0Var) ? 4 : 2) | i2 | (b33Var.g(du6Var) ? 32 : 16) | (b33Var.e(i) ? 256 : 128) | (b33Var.g(x31Var) ? 2048 : 1024);
        if ((i2 & 24576) == 0) {
            i3 |= b33Var.i(h13Var) ? 16384 : 8192;
        }
        int i4 = i3 | 1572864 | (b33Var.g(hl3Var) ? 8388608 : 4194304) | 100663296;
        if (b33Var.S(i4 & 1, (38347923 & i4) != 38347922)) {
            int i5 = i4 >> 3;
            int i6 = i4 << 3;
            pj8 pj8VarV1 = aj0Var.v1(du6Var, b33Var, (i5 & 14) | (i6 & 112));
            Object objP2 = b33Var.P();
            zh0 zh0Var2 = kf1.a;
            if (objP2 == zh0Var2) {
                objP2 = n62.N(Boolean.FALSE);
                b33Var.k0(objP2);
            }
            zq5 zq5Var = (zq5) objP2;
            String strI = un9.i(i, b33Var);
            Object objP3 = b33Var.P();
            if (objP3 == zh0Var2) {
                objP3 = new f37(zq5Var, (byte) 16);
                b33Var.k0(objP3);
            }
            i(strI, null, hl3Var, true, (f13) objP3, (String) h13Var.b(Float.valueOf(((Number) pj8VarV1.getValue()).floatValue())), null, null, 0, 0, 0L, false, null, b33Var, ((i4 >> 15) & 896) | 27648, 0, 65442);
            b33Var = b33Var;
            if (((Boolean) zq5Var.getValue()).booleanValue()) {
                b33Var.b0(687374568);
                String strI2 = un9.i(i, b33Var);
                float fFloatValue = ((Number) pj8VarV1.getValue()).floatValue();
                boolean z3 = ((i4 & 14) == 4) | ((i4 & 112) == 32);
                Object objP4 = b33Var.P();
                if (z3) {
                    zh0Var = zh0Var2;
                } else {
                    zh0Var = zh0Var2;
                    if (objP4 == zh0Var) {
                    }
                    h13 h13Var2 = (h13) objP4;
                    objP = b33Var.P();
                    if (objP == zh0Var) {
                        objP = new f37(zq5Var, (byte) 17);
                        b33Var.k0(objP);
                    }
                    s22.i(strI2, fFloatValue, x31Var, f, h13Var, h13Var2, (f13) objP, b33Var, (i5 & 896) | 12610560 | (i6 & 458752));
                    b33Var.q(false);
                }
                objP4 = new y97(aj0Var, du6Var, (byte) 6);
                b33Var.k0(objP4);
                h13 h13Var22 = (h13) objP4;
                objP = b33Var.P();
                if (objP == zh0Var) {
                }
                s22.i(strI2, fFloatValue, x31Var, f, h13Var, h13Var22, (f13) objP, b33Var, (i5 & 896) | 12610560 | (i6 & 458752));
                b33Var.q(false);
            } else {
                b33Var.b0(687525445);
                b33Var.q(false);
            }
            z2 = true;
        } else {
            b33Var.V();
            z2 = z;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new mb2(aj0Var, du6Var, i, x31Var, h13Var, f, hl3Var, z2, i2);
        }
    }

    public static final b89 p(lf1 lf1Var) {
        return ((dh9) ((b33) lf1Var).k(i89.b)).e;
    }

    public static final b89 q(lf1 lf1Var) {
        return ((dh9) ((b33) lf1Var).k(i89.b)).c;
    }
}
