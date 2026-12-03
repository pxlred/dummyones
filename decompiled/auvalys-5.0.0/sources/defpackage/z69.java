package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class z69 {
    public static final rb2 a = new rb2(new zg8((byte) 28), (byte) 0);

    public static final void a(b89 b89Var, v13 v13Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(15327438);
        int i2 = (b33Var.g(b89Var) ? 4 : 2) | i | (b33Var.i(v13Var) ? 32 : 16);
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            rb2 rb2Var = a;
            st3.d(rb2Var.a(((b89) b33Var.k(rb2Var)).d(b89Var)), v13Var, b33Var, (i2 & 112) | 8);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ah8((Object) b89Var, (Object) v13Var, i, (byte) 19);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:196:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0123  */
    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    /* JADX WARN: Type inference failed for: r37v1, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(final String str, ll5 ll5Var, long j, long j2, ax2 ax2Var, long j3, k39 k39Var, long j4, int i, boolean z, int i2, int i3, b89 b89Var, lf1 lf1Var, final int i4, final int i5, final int i6) {
        int i7;
        int i8;
        int i9;
        long jM;
        int i10;
        ax2 ax2Var2;
        int i11;
        int i12;
        k39 k39Var2;
        int i13;
        int i14;
        long j5;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        b33 b33Var;
        final long j6;
        final long j7;
        final ll5 ll5Var2;
        final long j8;
        final boolean z2;
        final int i22;
        final int i23;
        final b89 b89Var2;
        final ax2 ax2Var3;
        final k39 k39Var3;
        final long j9;
        final int i24;
        zb7 zb7VarU;
        ll5 ll5Var3;
        long jD;
        long jM2;
        long jM3;
        int i25;
        boolean z3;
        int i26;
        int i27;
        b89 b89Var3;
        long jB;
        ll5 ll5Var4;
        long j10;
        boolean z4;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1809465675);
        if ((i4 & 6) == 0) {
            i7 = (b33Var2.g(str) ? 4 : 2) | i4;
        } else {
            i7 = i4;
        }
        int i28 = i6 & 2;
        if (i28 != 0) {
            i7 |= 48;
        } else {
            if ((i4 & 48) == 0) {
                i7 |= b33Var2.g(ll5Var) ? 32 : 16;
            }
            i8 = i6 & 4;
            if (i8 == 0) {
                i7 |= 384;
            } else if ((i4 & 384) == 0) {
                i7 |= b33Var2.f(j) ? 256 : 128;
            }
            int i29 = i7 | 3072;
            i9 = i6 & 16;
            if (i9 == 0) {
                i29 = i7 | 27648;
                jM = j2;
            } else {
                jM = j2;
                if ((i4 & 24576) == 0) {
                    i29 |= b33Var2.f(jM) ? 16384 : 8192;
                }
            }
            int i30 = i29 | 196608;
            i10 = i6 & 64;
            if (i10 == 0) {
                i30 = i29 | 1769472;
            } else {
                if ((i4 & 1572864) == 0) {
                    ax2Var2 = ax2Var;
                    i30 |= b33Var2.g(ax2Var2) ? 1048576 : 524288;
                }
                i11 = i30 | 918552576;
                i12 = i6 & 1024;
                if (i12 != 0) {
                    i13 = i5 | 6;
                    k39Var2 = k39Var;
                } else {
                    k39Var2 = k39Var;
                    if ((i5 & 6) == 0) {
                        i13 = (b33Var2.g(k39Var2) ? 4 : 2) | i5;
                    } else {
                        i13 = i5;
                    }
                }
                i14 = i6 & 2048;
                if (i14 != 0) {
                    i13 |= 48;
                    j5 = j4;
                } else {
                    j5 = j4;
                    if ((i5 & 48) == 0) {
                        i13 |= b33Var2.f(j5) ? 32 : 16;
                    }
                }
                i15 = i6 & 4096;
                if (i15 != 0) {
                    i13 |= 384;
                } else {
                    if ((i5 & 384) == 0) {
                        i13 |= b33Var2.e(i) ? 256 : 128;
                    }
                    i16 = i6 & 8192;
                    if (i16 == 0) {
                        i13 |= 3072;
                        i17 = i16;
                    } else {
                        i17 = i16;
                        if ((i5 & 3072) == 0) {
                            i13 |= b33Var2.h(z) ? 2048 : 1024;
                        }
                        i18 = i6 & 16384;
                        if (i18 == 0) {
                            i19 = i18;
                            if ((i5 & 24576) == 0) {
                                i13 |= b33Var2.e(i2) ? 16384 : 8192;
                            }
                            i20 = i6 & 32768;
                            if (i20 == 0) {
                                i13 |= 196608;
                            } else if ((i5 & 196608) == 0) {
                                i13 |= b33Var2.e(i3) ? 131072 : 65536;
                            }
                            i21 = i13 | 1572864;
                            if ((i5 & 12582912) == 0) {
                                i21 |= ((i6 & 131072) == 0 && b33Var2.g(b89Var)) ? 8388608 : 4194304;
                            }
                            if (b33Var2.S(i11 & 1, (i11 & 306783379) == 306783378 || (4793491 & i21) != 4793490)) {
                                b33Var = b33Var2;
                                b33Var.V();
                                j6 = j5;
                                j7 = jM;
                                ll5Var2 = ll5Var;
                                j8 = j;
                                z2 = z;
                                i22 = i2;
                                i23 = i3;
                                b89Var2 = b89Var;
                                ax2Var3 = ax2Var2;
                                k39Var3 = k39Var2;
                                j9 = j3;
                                i24 = i;
                            } else {
                                b33Var2.X();
                                if ((i4 & 1) == 0 || b33Var2.B()) {
                                    ll5Var3 = i28 != 0 ? il5.b : ll5Var;
                                    jD = i8 != 0 ? k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u) : j;
                                    if (i9 != 0) {
                                        jM = hk8.m(0L, Float.NaN);
                                    }
                                    if (i10 != 0) {
                                        ax2Var2 = null;
                                    }
                                    jM2 = hk8.m(0L, Float.NaN);
                                    if (i12 != 0) {
                                        k39Var2 = null;
                                    }
                                    jM3 = i14 != 0 ? hk8.m(0L, Float.NaN) : j5;
                                    i25 = i15 != 0 ? 1 : i;
                                    z3 = i17 != 0 ? true : z;
                                    i26 = i19 != 0 ? Integer.MAX_VALUE : i2;
                                    i27 = i20 == 0 ? i3 : 1;
                                    if ((i6 & 131072) != 0) {
                                        b89Var3 = (b89) b33Var2.k(a);
                                        i21 &= -29360129;
                                    } else {
                                        b89Var3 = b89Var;
                                    }
                                } else {
                                    b33Var2.V();
                                    if ((i6 & 131072) != 0) {
                                        i21 &= -29360129;
                                    }
                                    ll5Var3 = ll5Var;
                                    jD = j;
                                    jM2 = j3;
                                    i26 = i2;
                                    i27 = i3;
                                    b89Var3 = b89Var;
                                    jM3 = j5;
                                    i25 = i;
                                    z3 = z;
                                }
                                b33Var2.r();
                                b33Var2.b0(-565217490);
                                if (jD != 16) {
                                    ll5Var4 = ll5Var3;
                                    j10 = jM3;
                                    jB = jD;
                                    z4 = false;
                                } else {
                                    b33Var2.b0(-565216717);
                                    jB = b89Var3.b();
                                    if (jB != 16) {
                                        ll5Var4 = ll5Var3;
                                        j10 = jM3;
                                    } else {
                                        ll5Var4 = ll5Var3;
                                        j10 = jM3;
                                        jB = ((p81) b33Var2.k(yi1.a)).a;
                                    }
                                    z4 = false;
                                    b33Var2.q(false);
                                }
                                b33Var2.q(z4);
                                int i31 = i21 << 6;
                                ll5 ll5Var5 = ll5Var4;
                                k75.b(str, ll5Var5, b89.e(b89Var3, jB, jM, ax2Var2, jM2, k39Var2 != null ? k39Var2.a : z4, j10, 16609104), i25, z3, i26, i27, null, b33Var2, (i11 & 126) | ((i21 >> 9) & 7168) | (57344 & i31) | (458752 & i31) | (3670016 & i31) | (i31 & 29360128) | ((i11 << 18) & 1879048192), 256);
                                b33Var = b33Var2;
                                z2 = z3;
                                i22 = i26;
                                b89Var2 = b89Var3;
                                ax2Var3 = ax2Var2;
                                j7 = jM;
                                k39Var3 = k39Var2;
                                i23 = i27;
                                j9 = jM2;
                                j6 = j10;
                                ll5Var2 = ll5Var5;
                                i24 = i25;
                                j8 = jD;
                            }
                            zb7VarU = b33Var.u();
                            if (zb7VarU == null) {
                                zb7VarU.d = new v13() { // from class: y69
                                    @Override // defpackage.v13
                                    public final Object l(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        int iT0 = o42.t0(i4 | 1);
                                        int iT02 = o42.t0(i5);
                                        z69.b(str, ll5Var2, j8, j7, ax2Var3, j9, k39Var3, j6, i24, z2, i22, i23, b89Var2, (lf1) obj, iT0, iT02, i6);
                                        return dj9.a;
                                    }
                                };
                                return;
                            }
                            return;
                        }
                        i13 |= 24576;
                        i19 = i18;
                        i20 = i6 & 32768;
                        if (i20 == 0) {
                        }
                        i21 = i13 | 1572864;
                        if ((i5 & 12582912) == 0) {
                        }
                        if (b33Var2.S(i11 & 1, (i11 & 306783379) == 306783378 || (4793491 & i21) != 4793490)) {
                        }
                        zb7VarU = b33Var.u();
                        if (zb7VarU == null) {
                        }
                    }
                    i18 = i6 & 16384;
                    if (i18 == 0) {
                    }
                    i20 = i6 & 32768;
                    if (i20 == 0) {
                    }
                    i21 = i13 | 1572864;
                    if ((i5 & 12582912) == 0) {
                    }
                    if (b33Var2.S(i11 & 1, (i11 & 306783379) == 306783378 || (4793491 & i21) != 4793490)) {
                    }
                    zb7VarU = b33Var.u();
                    if (zb7VarU == null) {
                    }
                }
                i16 = i6 & 8192;
                if (i16 == 0) {
                }
                i18 = i6 & 16384;
                if (i18 == 0) {
                }
                i20 = i6 & 32768;
                if (i20 == 0) {
                }
                i21 = i13 | 1572864;
                if ((i5 & 12582912) == 0) {
                }
                if (b33Var2.S(i11 & 1, (i11 & 306783379) == 306783378 || (4793491 & i21) != 4793490)) {
                }
                zb7VarU = b33Var.u();
                if (zb7VarU == null) {
                }
            }
            ax2Var2 = ax2Var;
            i11 = i30 | 918552576;
            i12 = i6 & 1024;
            if (i12 != 0) {
            }
            i14 = i6 & 2048;
            if (i14 != 0) {
            }
            i15 = i6 & 4096;
            if (i15 != 0) {
            }
            i16 = i6 & 8192;
            if (i16 == 0) {
            }
            i18 = i6 & 16384;
            if (i18 == 0) {
            }
            i20 = i6 & 32768;
            if (i20 == 0) {
            }
            i21 = i13 | 1572864;
            if ((i5 & 12582912) == 0) {
            }
            if (b33Var2.S(i11 & 1, (i11 & 306783379) == 306783378 || (4793491 & i21) != 4793490)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
            }
        }
        i8 = i6 & 4;
        if (i8 == 0) {
        }
        int i292 = i7 | 3072;
        i9 = i6 & 16;
        if (i9 == 0) {
        }
        int i302 = i292 | 196608;
        i10 = i6 & 64;
        if (i10 == 0) {
        }
        ax2Var2 = ax2Var;
        i11 = i302 | 918552576;
        i12 = i6 & 1024;
        if (i12 != 0) {
        }
        i14 = i6 & 2048;
        if (i14 != 0) {
        }
        i15 = i6 & 4096;
        if (i15 != 0) {
        }
        i16 = i6 & 8192;
        if (i16 == 0) {
        }
        i18 = i6 & 16384;
        if (i18 == 0) {
        }
        i20 = i6 & 32768;
        if (i20 == 0) {
        }
        i21 = i13 | 1572864;
        if ((i5 & 12582912) == 0) {
        }
        if (b33Var2.S(i11 & 1, (i11 & 306783379) == 306783378 || (4793491 & i21) != 4793490)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(final cp cpVar, ll5 ll5Var, long j, long j2, long j3, k39 k39Var, long j4, int i, boolean z, int i2, int i3, Map map, h13 h13Var, final b89 b89Var, lf1 lf1Var, final int i4, final int i5, final int i6) {
        int i7;
        ll5 ll5Var2;
        int i8;
        long jD;
        int i9;
        int i10;
        k39 k39Var2;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        h13 h13Var2;
        b33 b33Var;
        final int i21;
        final Map map2;
        final h13 h13Var3;
        final ll5 ll5Var3;
        final int i22;
        final long j5;
        final long j6;
        final long j7;
        final boolean z2;
        final int i23;
        final k39 k39Var3;
        final long j8;
        zb7 zb7VarU;
        ll5 ll5Var4;
        long jM;
        long jM2;
        long jM3;
        boolean z3;
        int i24;
        Map map3;
        h13 h13Var4;
        int i25;
        long jB;
        int i26;
        long j9;
        boolean z4;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(292247417);
        if ((i4 & 6) == 0) {
            i7 = (b33Var2.g(cpVar) ? 4 : 2) | i4;
        } else {
            i7 = i4;
        }
        int i27 = i6 & 2;
        if (i27 != 0) {
            i7 |= 48;
        } else {
            if ((i4 & 48) == 0) {
                ll5Var2 = ll5Var;
                i7 |= b33Var2.g(ll5Var2) ? 32 : 16;
            }
            i8 = i6 & 4;
            if (i8 == 0) {
                i7 |= 384;
            } else {
                if ((i4 & 384) == 0) {
                    jD = j;
                    i7 |= b33Var2.f(jD) ? 256 : 128;
                }
                i9 = i7 | 920349696;
                i10 = i6 & 1024;
                if (i10 != 0) {
                    i11 = i5 | 6;
                    k39Var2 = k39Var;
                } else {
                    k39Var2 = k39Var;
                    if ((i5 & 6) == 0) {
                        i11 = i5 | (b33Var2.g(k39Var2) ? 4 : 2);
                    } else {
                        i11 = i5;
                    }
                }
                int i28 = i11 | 48;
                i12 = i6 & 4096;
                if (i12 != 0) {
                    i14 = i11 | 432;
                    i13 = i;
                } else {
                    if ((i5 & 384) == 0) {
                        i13 = i;
                        i28 |= b33Var2.e(i13) ? 256 : 128;
                    } else {
                        i13 = i;
                    }
                    i14 = i28;
                }
                i15 = i6 & 8192;
                if (i15 != 0) {
                    i14 |= 3072;
                    i16 = i15;
                } else {
                    i16 = i15;
                    if ((i5 & 3072) == 0) {
                        i14 |= b33Var2.h(z) ? 2048 : 1024;
                    }
                    i17 = i6 & 16384;
                    if (i17 == 0) {
                        i14 |= 24576;
                        i18 = i17;
                    } else {
                        i18 = i17;
                        if ((i5 & 24576) == 0) {
                            i14 |= b33Var2.e(i2) ? 16384 : 8192;
                        }
                        i19 = i14 | 1769472;
                        i20 = i6 & 131072;
                        if (i20 == 0) {
                            if ((12582912 & i5) == 0) {
                                h13Var2 = h13Var;
                                i19 |= b33Var2.i(h13Var2) ? 8388608 : 4194304;
                            }
                            if ((i5 & 100663296) == 0) {
                                i19 |= b33Var2.g(b89Var) ? 67108864 : 33554432;
                            }
                            if (b33Var2.S(i9 & 1, (i9 & 306783379) == 306783378 || (i19 & 38347923) != 38347922)) {
                                b33Var = b33Var2;
                                b33Var.V();
                                i21 = i3;
                                map2 = map;
                                h13Var3 = h13Var2;
                                ll5Var3 = ll5Var2;
                                i22 = i13;
                                j5 = jD;
                                j6 = j3;
                                j7 = j4;
                                z2 = z;
                                i23 = i2;
                                k39Var3 = k39Var2;
                                j8 = j2;
                            } else {
                                b33Var2.X();
                                int i29 = i4 & 1;
                                zh0 zh0Var = kf1.a;
                                if (i29 == 0 || b33Var2.B()) {
                                    ll5Var4 = i27 != 0 ? il5.b : ll5Var2;
                                    if (i8 != 0) {
                                        jD = k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u);
                                    }
                                    jM = hk8.m(0L, Float.NaN);
                                    jM2 = hk8.m(0L, Float.NaN);
                                    if (i10 != 0) {
                                        k39Var2 = null;
                                    }
                                    jM3 = hk8.m(0L, Float.NaN);
                                    if (i12 != 0) {
                                        i13 = 1;
                                    }
                                    z3 = i16 != 0 ? true : z;
                                    i24 = i18 != 0 ? Integer.MAX_VALUE : i2;
                                    if (i20 != 0) {
                                        Object objP = b33Var2.P();
                                        if (objP == zh0Var) {
                                            objP = new e59((byte) 7);
                                            b33Var2.k0(objP);
                                        }
                                        h13Var2 = (h13) objP;
                                    }
                                    map3 = he2.X;
                                    h13Var4 = h13Var2;
                                    i25 = 1;
                                } else {
                                    b33Var2.V();
                                    jM = j2;
                                    jM2 = j3;
                                    z3 = z;
                                    i24 = i2;
                                    map3 = map;
                                    h13Var4 = h13Var2;
                                    ll5Var4 = ll5Var2;
                                    jM3 = j4;
                                    i25 = i3;
                                }
                                b33Var2.r();
                                b33Var2.b0(1676919260);
                                if (jD != 16) {
                                    i26 = i25;
                                    j9 = jM3;
                                    jB = jD;
                                    z4 = false;
                                } else {
                                    b33Var2.b0(1676920033);
                                    jB = b89Var.b();
                                    if (jB != 16) {
                                        i26 = i25;
                                        j9 = jM3;
                                    } else {
                                        i26 = i25;
                                        j9 = jM3;
                                        jB = ((p81) b33Var2.k(yi1.a)).a;
                                    }
                                    z4 = false;
                                    b33Var2.q(false);
                                }
                                b33Var2.q(z4);
                                long j10 = ((h75) b33Var2.k(j75.b)).a.a;
                                boolean zF = b33Var2.f(j10);
                                Object objP2 = b33Var2.P();
                                if (zF || objP2 == zh0Var) {
                                    objP2 = new h79(new ke8(j10, 0L, (ax2) null, (ww2) null, (xw2) null, (aw2) null, (String) null, 0L, (la0) null, (m69) null, (vw4) null, 0L, l49.c, (g08) null, 61438), null, null, null);
                                    b33Var2.k0(objP2);
                                }
                                h79 h79Var = (h79) objP2;
                                boolean zG = ((i9 & 14) == 4) | b33Var2.g(h79Var);
                                Object objP3 = b33Var2.P();
                                if (zG || objP3 == zh0Var) {
                                    objP3 = cpVar.b(new gs7((Object) h79Var, (byte) 22));
                                    b33Var2.k0(objP3);
                                }
                                int i30 = i19 << 6;
                                int i31 = i26;
                                ll5 ll5Var5 = ll5Var4;
                                h13 h13Var5 = h13Var4;
                                k75.a((cp) objP3, ll5Var5, b89.e(b89Var, jB, jM, null, jM2, k39Var2 != null ? k39Var2.a : 0, j9, 16609104), h13Var5, i13, z3, i24, i31, map3, b33Var2, (i9 & 112) | ((i19 >> 12) & 7168) | (57344 & i30) | (458752 & i30) | (3670016 & i30) | (29360128 & i30) | (i30 & 234881024), (i9 >> 9) & 14);
                                b33Var = b33Var2;
                                h13Var3 = h13Var5;
                                j5 = jD;
                                map2 = map3;
                                j6 = jM2;
                                i21 = i31;
                                ll5Var3 = ll5Var5;
                                z2 = z3;
                                i23 = i24;
                                k39Var3 = k39Var2;
                                i22 = i13;
                                j7 = j9;
                                j8 = jM;
                            }
                            zb7VarU = b33Var.u();
                            if (zb7VarU == null) {
                                zb7VarU.d = new v13() { // from class: x69
                                    @Override // defpackage.v13
                                    public final Object l(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        int iT0 = o42.t0(i4 | 1);
                                        int iT02 = o42.t0(i5);
                                        cp cpVar2 = cpVar;
                                        ll5 ll5Var6 = ll5Var3;
                                        long j11 = j5;
                                        long j12 = j8;
                                        long j13 = j6;
                                        k39 k39Var4 = k39Var3;
                                        long j14 = j7;
                                        byte b = i22;
                                        boolean z5 = z2;
                                        int i32 = i23;
                                        boolean z6 = i21;
                                        Map map4 = map2;
                                        h13 h13Var6 = h13Var3;
                                        b89 b89Var2 = b89Var;
                                        int i33 = i6;
                                        z69.c(cpVar2, ll5Var6, j11, j12, j13, k39Var4, j14, b, z5, i32, z6 ? 1 : 0, map4, h13Var6, b89Var2, (lf1) obj, iT0, iT02, i33);
                                        return dj9.a;
                                    }
                                };
                                return;
                            }
                            return;
                        }
                        i19 = i14 | 14352384;
                        h13Var2 = h13Var;
                        if ((i5 & 100663296) == 0) {
                        }
                        if (b33Var2.S(i9 & 1, (i9 & 306783379) == 306783378 || (i19 & 38347923) != 38347922)) {
                        }
                        zb7VarU = b33Var.u();
                        if (zb7VarU == null) {
                        }
                    }
                    i19 = i14 | 1769472;
                    i20 = i6 & 131072;
                    if (i20 == 0) {
                    }
                    h13Var2 = h13Var;
                    if ((i5 & 100663296) == 0) {
                    }
                    if (b33Var2.S(i9 & 1, (i9 & 306783379) == 306783378 || (i19 & 38347923) != 38347922)) {
                    }
                    zb7VarU = b33Var.u();
                    if (zb7VarU == null) {
                    }
                }
                i17 = i6 & 16384;
                if (i17 == 0) {
                }
                i19 = i14 | 1769472;
                i20 = i6 & 131072;
                if (i20 == 0) {
                }
                h13Var2 = h13Var;
                if ((i5 & 100663296) == 0) {
                }
                if (b33Var2.S(i9 & 1, (i9 & 306783379) == 306783378 || (i19 & 38347923) != 38347922)) {
                }
                zb7VarU = b33Var.u();
                if (zb7VarU == null) {
                }
            }
            jD = j;
            i9 = i7 | 920349696;
            i10 = i6 & 1024;
            if (i10 != 0) {
            }
            int i282 = i11 | 48;
            i12 = i6 & 4096;
            if (i12 != 0) {
            }
            i15 = i6 & 8192;
            if (i15 != 0) {
            }
            i17 = i6 & 16384;
            if (i17 == 0) {
            }
            i19 = i14 | 1769472;
            i20 = i6 & 131072;
            if (i20 == 0) {
            }
            h13Var2 = h13Var;
            if ((i5 & 100663296) == 0) {
            }
            if (b33Var2.S(i9 & 1, (i9 & 306783379) == 306783378 || (i19 & 38347923) != 38347922)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
            }
        }
        ll5Var2 = ll5Var;
        i8 = i6 & 4;
        if (i8 == 0) {
        }
        jD = j;
        i9 = i7 | 920349696;
        i10 = i6 & 1024;
        if (i10 != 0) {
        }
        int i2822 = i11 | 48;
        i12 = i6 & 4096;
        if (i12 != 0) {
        }
        i15 = i6 & 8192;
        if (i15 != 0) {
        }
        i17 = i6 & 16384;
        if (i17 == 0) {
        }
        i19 = i14 | 1769472;
        i20 = i6 & 131072;
        if (i20 == 0) {
        }
        h13Var2 = h13Var;
        if ((i5 & 100663296) == 0) {
        }
        if (b33Var2.S(i9 & 1, (i9 & 306783379) == 306783378 || (i19 & 38347923) != 38347922)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }
}
