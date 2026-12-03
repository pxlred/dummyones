package com.materialkolor;

import com.materialkolor.DynamicMaterialThemeKt;
import com.materialkolor.ktx.ColorKt;
import com.materialkolor.ktx.ColorSchemeKt;
import defpackage.b33;
import defpackage.b91;
import defpackage.gh4;
import defpackage.h75;
import defpackage.hq2;
import defpackage.j75;
import defpackage.jb2;
import defpackage.kb2;
import defpackage.lf1;
import defpackage.m76;
import defpackage.m91;
import defpackage.p81;
import defpackage.qb2;
import defpackage.rh9;
import defpackage.rw;
import defpackage.sg0;
import defpackage.st3;
import defpackage.u08;
import defpackage.v13;
import defpackage.yb2;
import defpackage.zb7;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class DynamicMaterialThemeKt {
    /* JADX WARN: Removed duplicated region for block: B:100:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void DynamicMaterialTheme(final qb2 qb2Var, u08 u08Var, rh9 rh9Var, boolean z, hq2 hq2Var, final v13 v13Var, lf1 lf1Var, final int i, final int i2) {
        int i3;
        u08 u08Var2;
        rh9 rh9Var2;
        boolean z2;
        final u08 u08Var3;
        final rh9 rh9Var3;
        zb7 zb7VarU;
        int i4;
        hq2 defaultColorSpring = hq2Var;
        qb2Var.getClass();
        v13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1163357137);
        if ((i & 6) == 0) {
            i3 = (b33Var.g(qb2Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                u08Var2 = u08Var;
                int i5 = b33Var.g(u08Var2) ? 32 : 16;
                i3 |= i5;
            } else {
                u08Var2 = u08Var;
            }
            i3 |= i5;
        } else {
            u08Var2 = u08Var;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                rh9Var2 = rh9Var;
                int i6 = b33Var.g(rh9Var2) ? 256 : 128;
                i3 |= i6;
            } else {
                rh9Var2 = rh9Var;
            }
            i3 |= i6;
        } else {
            rh9Var2 = rh9Var;
        }
        int i7 = i2 & 8;
        if (i7 == 0) {
            if ((i & 3072) == 0) {
                z2 = z;
                i3 |= b33Var.h(z2) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 16) != 0) {
                    i4 = 8192;
                    i3 |= i4;
                } else {
                    if ((32768 & i) == 0 ? b33Var.g(defaultColorSpring) : b33Var.i(defaultColorSpring)) {
                        i4 = 16384;
                    }
                    i3 |= i4;
                }
            }
            if ((196608 & i) == 0) {
                i3 |= b33Var.i(v13Var) ? 131072 : 65536;
            }
            if (b33Var.S(i3 & 1, (74899 & i3) == 74898)) {
                b33Var.V();
                u08Var3 = u08Var2;
                rh9Var3 = rh9Var2;
            } else {
                b33Var.X();
                if ((i & 1) == 0 || b33Var.B()) {
                    if ((i2 & 2) != 0) {
                        u08Var2 = ((h75) b33Var.k(j75.b)).c;
                        i3 &= -113;
                    }
                    if ((i2 & 4) != 0) {
                        rh9Var2 = ((h75) b33Var.k(j75.b)).b;
                        i3 &= -897;
                    }
                    if (i7 != 0) {
                        z2 = false;
                    }
                    if ((i2 & 16) != 0) {
                        defaultColorSpring = ColorKt.getDefaultColorSpring();
                        i3 &= -57345;
                    }
                    b33Var.r();
                    b91 b91VarA = qb2Var.a(i3 & 14, b33Var);
                    if (z2) {
                        b33Var.b0(1481734990);
                    } else {
                        b33Var.b0(1481777801);
                        b91VarA = ColorSchemeKt.animateColorScheme(b91VarA, new kb2(defaultColorSpring, (byte) 1), null, b33Var, 0, 4);
                    }
                    b33Var.q(false);
                    rh9 rh9Var4 = rh9Var2;
                    u08 u08Var4 = u08Var2;
                    st3.d(LocalDynamicMaterialThemeSeedKt.getLocalDynamicMaterialThemeSeed().a(new p81(qb2Var.e())), rw.Y(-809648367, new gh4(b91VarA, u08Var4, rh9Var4, v13Var, (byte) 9), b33Var), b33Var, 56);
                    u08Var3 = u08Var4;
                    rh9Var3 = rh9Var4;
                } else {
                    b33Var.V();
                    if ((i2 & 2) != 0) {
                        i3 &= -113;
                    }
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                    }
                    b33Var.r();
                    b91 b91VarA2 = qb2Var.a(i3 & 14, b33Var);
                    if (z2) {
                    }
                    b33Var.q(false);
                    rh9 rh9Var42 = rh9Var2;
                    u08 u08Var42 = u08Var2;
                    st3.d(LocalDynamicMaterialThemeSeedKt.getLocalDynamicMaterialThemeSeed().a(new p81(qb2Var.e())), rw.Y(-809648367, new gh4(b91VarA2, u08Var42, rh9Var42, v13Var, (byte) 9), b33Var), b33Var, 56);
                    u08Var3 = u08Var42;
                    rh9Var3 = rh9Var42;
                }
            }
            final hq2 hq2Var2 = defaultColorSpring;
            final boolean z3 = z2;
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new v13() { // from class: ob2
                    @Override // defpackage.v13
                    public final Object l(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        DynamicMaterialThemeKt.DynamicMaterialTheme(qb2Var, u08Var3, rh9Var3, z3, hq2Var2, v13Var, (lf1) obj, o42.t0(i | 1), i2);
                        return dj9.a;
                    }
                };
                return;
            }
            return;
        }
        i3 |= 3072;
        z2 = z;
        if ((i & 24576) == 0) {
        }
        if ((196608 & i) == 0) {
        }
        if (b33Var.S(i3 & 1, (74899 & i3) == 74898)) {
        }
        final hq2 hq2Var22 = defaultColorSpring;
        final boolean z32 = z2;
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:278:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010d  */
    /* renamed from: DynamicMaterialTheme-0OstJqQ, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m8DynamicMaterialTheme0OstJqQ(final long j, boolean z, boolean z2, p81 p81Var, p81 p81Var2, p81 p81Var3, p81 p81Var4, p81 p81Var5, m76 m76Var, double d, m91 m91Var, yb2 yb2Var, u08 u08Var, rh9 rh9Var, boolean z3, hq2 hq2Var, final v13 v13Var, lf1 lf1Var, final int i, final int i2, final int i3) {
        int i4;
        boolean zW;
        int i5;
        p81 p81Var6;
        int i6;
        p81 p81Var7;
        int i7;
        p81 p81Var8;
        int i8;
        p81 p81Var9;
        int i9;
        int i10;
        int i11;
        int iOrdinal;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        boolean z4;
        int i17;
        b33 b33Var;
        final boolean z5;
        final p81 p81Var10;
        m76 m76Var2;
        m91 m91Var2;
        final u08 u08Var2;
        rh9 rh9Var2;
        final hq2 hq2Var2;
        final boolean z6;
        final p81 p81Var11;
        final p81 p81Var12;
        final p81 p81Var13;
        final p81 p81Var14;
        final double d2;
        final yb2 yb2Var2;
        zb7 zb7VarU;
        double d3;
        int i18;
        m91 m91Var3;
        int i19;
        int i20;
        yb2 yb2Var3;
        u08 u08Var3;
        int i21;
        hq2 defaultColorSpring;
        int i22;
        p81 p81Var15;
        boolean z7;
        p81 p81Var16;
        p81 p81Var17;
        p81 p81Var18;
        p81 p81Var19;
        boolean z8;
        double d4;
        yb2 yb2Var4;
        boolean z9;
        u08 u08Var4;
        int i23;
        int i24;
        int i25;
        v13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1930890550);
        if ((i & 6) == 0) {
            i4 = (b33Var2.f(j) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            if ((i3 & 2) == 0) {
                zW = z;
                int i26 = b33Var2.h(zW) ? 32 : 16;
                i4 |= i26;
            } else {
                zW = z;
            }
            i4 |= i26;
        } else {
            zW = z;
        }
        int i27 = i3 & 4;
        if (i27 != 0) {
            i4 |= 384;
        } else {
            if ((i & 384) == 0) {
                i4 |= b33Var2.h(z2) ? 256 : 128;
            }
            i5 = i3 & 8;
            int i28 = 1024;
            if (i5 == 0) {
                i4 |= 3072;
            } else {
                if ((i & 3072) == 0) {
                    p81Var6 = p81Var;
                    i4 |= b33Var2.g(p81Var6) ? 2048 : 1024;
                }
                i6 = i3 & 16;
                if (i6 != 0) {
                    i4 |= 24576;
                } else {
                    if ((i & 24576) == 0) {
                        p81Var7 = p81Var2;
                        i4 |= b33Var2.g(p81Var7) ? 16384 : 8192;
                    }
                    i7 = i3 & 32;
                    int i29 = 65536;
                    if (i7 == 0) {
                        i4 |= 196608;
                        p81Var8 = p81Var3;
                    } else {
                        p81Var8 = p81Var3;
                        if ((i & 196608) == 0) {
                            i4 |= b33Var2.g(p81Var8) ? 131072 : 65536;
                        }
                    }
                    i8 = i3 & 64;
                    if (i8 == 0) {
                        i4 |= 1572864;
                        p81Var9 = p81Var4;
                    } else {
                        p81Var9 = p81Var4;
                        if ((i & 1572864) == 0) {
                            i4 |= b33Var2.g(p81Var9) ? 1048576 : 524288;
                        }
                    }
                    i9 = i3 & 128;
                    if (i9 == 0) {
                        i4 |= 12582912;
                    } else if ((i & 12582912) == 0) {
                        i4 |= b33Var2.g(p81Var5) ? 8388608 : 4194304;
                    }
                    i10 = i3 & 256;
                    if (i10 == 0) {
                        i4 |= 100663296;
                    } else {
                        if ((i & 100663296) == 0) {
                            if (m76Var == null) {
                                i11 = i10;
                                iOrdinal = -1;
                            } else {
                                i11 = i10;
                                iOrdinal = m76Var.ordinal();
                            }
                            i4 |= b33Var2.e(iOrdinal) ? 67108864 : 33554432;
                        }
                        if ((i & 805306368) == 0) {
                            if ((i3 & 512) == 0) {
                                i25 = i4;
                                int i30 = b33Var2.c(d) ? 536870912 : 268435456;
                                i12 = i25 | i30;
                            } else {
                                i25 = i4;
                            }
                            i12 = i25 | i30;
                        } else {
                            i12 = i4;
                        }
                        if ((i2 & 6) == 0) {
                            i13 = i12;
                            if ((i3 & 1024) != 0) {
                                i24 = 2;
                                i14 = i2 | i24;
                            } else {
                                if (b33Var2.e(m91Var == null ? -1 : m91Var.ordinal())) {
                                    i24 = 4;
                                }
                                i14 = i2 | i24;
                            }
                        } else {
                            i13 = i12;
                            i14 = i2;
                        }
                        if ((i2 & 48) == 0) {
                            int i31 = i14;
                            if ((i3 & 2048) != 0) {
                                i23 = 16;
                                i14 = i31 | i23;
                            } else {
                                if (b33Var2.e(yb2Var != null ? yb2Var.ordinal() : -1)) {
                                    i23 = 32;
                                }
                                i14 = i31 | i23;
                            }
                        }
                        int i32 = i14;
                        if ((i2 & 384) == 0) {
                            i15 = i32 | (((i3 & 4096) == 0 && b33Var2.g(u08Var)) ? 256 : 128);
                        } else {
                            i15 = i32;
                        }
                        if ((i2 & 3072) == 0) {
                            if ((i3 & 8192) == 0 && b33Var2.g(rh9Var)) {
                                i28 = 2048;
                            }
                            i15 |= i28;
                        }
                        int i33 = i15;
                        i16 = i3 & 16384;
                        if (i16 == 0) {
                            if ((i2 & 24576) == 0) {
                                z4 = z3;
                                i33 |= b33Var2.h(z4) ? 16384 : 8192;
                            }
                            if ((i2 & 196608) == 0) {
                                if ((i3 & 32768) == 0) {
                                    if ((i2 & 262144) == 0 ? b33Var2.g(hq2Var) : b33Var2.i(hq2Var)) {
                                        i29 = 131072;
                                    }
                                }
                                i33 |= i29;
                            }
                            if ((i2 & 1572864) == 0) {
                                i33 |= b33Var2.i(v13Var) ? 1048576 : 524288;
                            }
                            i17 = i33;
                            if (b33Var2.S(i13 & 1, (i13 & 306783379) == 306783378 || (i17 & 599187) != 599186)) {
                                b33Var = b33Var2;
                                b33Var.V();
                                z5 = z2;
                                p81Var10 = p81Var5;
                                m76Var2 = m76Var;
                                m91Var2 = m91Var;
                                u08Var2 = u08Var;
                                rh9Var2 = rh9Var;
                                hq2Var2 = hq2Var;
                                z6 = z4;
                                p81Var11 = p81Var6;
                                p81Var12 = p81Var7;
                                p81Var13 = p81Var8;
                                p81Var14 = p81Var9;
                                d2 = d;
                                yb2Var2 = yb2Var;
                            } else {
                                b33Var2.X();
                                if ((i & 1) == 0 || b33Var2.B()) {
                                    if ((i3 & 2) != 0) {
                                        i13 &= -113;
                                        zW = sg0.W(b33Var2);
                                    }
                                    boolean z10 = i27 != 0 ? false : z2;
                                    if (i5 != 0) {
                                        p81Var6 = null;
                                    }
                                    if (i6 != 0) {
                                        p81Var7 = null;
                                    }
                                    if (i7 != 0) {
                                        p81Var8 = null;
                                    }
                                    if (i8 != 0) {
                                        p81Var9 = null;
                                    }
                                    p81 p81Var20 = i9 == 0 ? p81Var5 : null;
                                    m76 m76Var3 = i11 != 0 ? m76.X : m76Var;
                                    if ((i3 & 512) != 0) {
                                        i18 = i13 & (-1879048193);
                                        d3 = 0.0d;
                                    } else {
                                        d3 = d;
                                        i18 = i13;
                                    }
                                    boolean z11 = z10;
                                    if ((i3 & 1024) != 0) {
                                        m91.X.getClass();
                                        i19 = i17 & (-15);
                                        m91Var3 = m91.Y;
                                    } else {
                                        m91Var3 = m91Var;
                                        i19 = i17;
                                    }
                                    int i34 = i19;
                                    if ((i3 & 2048) != 0) {
                                        yb2.X.getClass();
                                        i20 = i34 & (-113);
                                        yb2Var3 = yb2.Y;
                                    } else {
                                        i20 = i34;
                                        yb2Var3 = yb2Var;
                                    }
                                    int i35 = i18;
                                    if ((i3 & 4096) != 0) {
                                        u08Var3 = ((h75) b33Var2.k(j75.b)).c;
                                        i20 &= -897;
                                    } else {
                                        u08Var3 = u08Var;
                                    }
                                    u08 u08Var5 = u08Var3;
                                    if ((i3 & 8192) != 0) {
                                        rh9Var2 = ((h75) b33Var2.k(j75.b)).b;
                                        i20 &= -7169;
                                    } else {
                                        rh9Var2 = rh9Var;
                                    }
                                    boolean z12 = i16 == 0 ? z4 : false;
                                    if ((i3 & 32768) != 0) {
                                        i22 = i20 & (-458753);
                                        defaultColorSpring = ColorKt.getDefaultColorSpring();
                                        p81Var15 = p81Var6;
                                        z7 = zW;
                                        p81Var16 = p81Var7;
                                        p81Var17 = p81Var8;
                                        p81Var18 = p81Var20;
                                        p81Var19 = p81Var9;
                                        m76Var2 = m76Var3;
                                        z8 = z12;
                                        d4 = d3;
                                        m91Var2 = m91Var3;
                                        yb2Var4 = yb2Var3;
                                        z9 = z11;
                                        i21 = i35;
                                    } else {
                                        i21 = i35;
                                        defaultColorSpring = hq2Var;
                                        i22 = i20;
                                        p81Var15 = p81Var6;
                                        z7 = zW;
                                        p81Var16 = p81Var7;
                                        p81Var17 = p81Var8;
                                        p81Var18 = p81Var20;
                                        p81Var19 = p81Var9;
                                        m76Var2 = m76Var3;
                                        z8 = z12;
                                        d4 = d3;
                                        m91Var2 = m91Var3;
                                        yb2Var4 = yb2Var3;
                                        z9 = z11;
                                    }
                                    u08Var4 = u08Var5;
                                } else {
                                    b33Var2.V();
                                    int i36 = (i3 & 2) != 0 ? i13 & (-113) : i13;
                                    if ((i3 & 512) != 0) {
                                        i36 &= -1879048193;
                                    }
                                    int i37 = (i3 & 1024) != 0 ? i17 & (-15) : i17;
                                    if ((i3 & 2048) != 0) {
                                        i37 &= -113;
                                    }
                                    if ((i3 & 4096) != 0) {
                                        i37 &= -897;
                                    }
                                    if ((i3 & 8192) != 0) {
                                        i37 &= -7169;
                                    }
                                    if ((i3 & 32768) != 0) {
                                        i37 &= -458753;
                                    }
                                    m76Var2 = m76Var;
                                    m91Var2 = m91Var;
                                    yb2Var4 = yb2Var;
                                    rh9Var2 = rh9Var;
                                    defaultColorSpring = hq2Var;
                                    i22 = i37;
                                    z8 = z4;
                                    p81Var15 = p81Var6;
                                    z7 = zW;
                                    p81Var16 = p81Var7;
                                    p81Var17 = p81Var8;
                                    p81Var19 = p81Var9;
                                    z9 = z2;
                                    p81Var18 = p81Var5;
                                    d4 = d;
                                    i21 = i36;
                                    u08Var4 = u08Var;
                                }
                                b33Var2.r();
                                b33Var = b33Var2;
                                boolean z13 = z8;
                                hq2 hq2Var3 = defaultColorSpring;
                                DynamicMaterialTheme(DynamicMaterialThemeStateKt.m10rememberDynamicMaterialThemeStateCdFbwI(j, z7, z9, p81Var15, p81Var16, p81Var17, p81Var19, p81Var18, m76Var2, d4, m91Var2, yb2Var4, null, b33Var, i21 & 2147483646, i22 & 126, 4096), u08Var4, rh9Var2, z13, hq2Var3, v13Var, b33Var, (i22 >> 3) & 524272, 0);
                                hq2Var2 = hq2Var3;
                                p81Var11 = p81Var15;
                                p81Var14 = p81Var19;
                                double d5 = d4;
                                u08Var2 = u08Var4;
                                yb2Var2 = yb2Var4;
                                z6 = z13;
                                z5 = z9;
                                p81Var13 = p81Var17;
                                zW = z7;
                                p81Var12 = p81Var16;
                                p81Var10 = p81Var18;
                                d2 = d5;
                            }
                            zb7VarU = b33Var.u();
                            if (zb7VarU == null) {
                                final boolean z14 = zW;
                                final m76 m76Var4 = m76Var2;
                                final m91 m91Var4 = m91Var2;
                                final rh9 rh9Var3 = rh9Var2;
                                zb7VarU.d = new v13() { // from class: pb2
                                    @Override // defpackage.v13
                                    public final Object l(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        int iT0 = o42.t0(i | 1);
                                        int iT02 = o42.t0(i2);
                                        DynamicMaterialThemeKt.m8DynamicMaterialTheme0OstJqQ(j, z14, z5, p81Var11, p81Var12, p81Var13, p81Var14, p81Var10, m76Var4, d2, m91Var4, yb2Var2, u08Var2, rh9Var3, z6, hq2Var2, v13Var, (lf1) obj, iT0, iT02, i3);
                                        return dj9.a;
                                    }
                                };
                                return;
                            }
                            return;
                        }
                        i33 |= 24576;
                        z4 = z3;
                        if ((i2 & 196608) == 0) {
                        }
                        if ((i2 & 1572864) == 0) {
                        }
                        i17 = i33;
                        if (b33Var2.S(i13 & 1, (i13 & 306783379) == 306783378 || (i17 & 599187) != 599186)) {
                        }
                        zb7VarU = b33Var.u();
                        if (zb7VarU == null) {
                        }
                    }
                    i11 = i10;
                    if ((i & 805306368) == 0) {
                    }
                    if ((i2 & 6) == 0) {
                    }
                    if ((i2 & 48) == 0) {
                    }
                    int i322 = i14;
                    if ((i2 & 384) == 0) {
                    }
                    if ((i2 & 3072) == 0) {
                    }
                    int i332 = i15;
                    i16 = i3 & 16384;
                    if (i16 == 0) {
                    }
                    z4 = z3;
                    if ((i2 & 196608) == 0) {
                    }
                    if ((i2 & 1572864) == 0) {
                    }
                    i17 = i332;
                    if (b33Var2.S(i13 & 1, (i13 & 306783379) == 306783378 || (i17 & 599187) != 599186)) {
                    }
                    zb7VarU = b33Var.u();
                    if (zb7VarU == null) {
                    }
                }
                p81Var7 = p81Var2;
                i7 = i3 & 32;
                int i292 = 65536;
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
                if ((i & 805306368) == 0) {
                }
                if ((i2 & 6) == 0) {
                }
                if ((i2 & 48) == 0) {
                }
                int i3222 = i14;
                if ((i2 & 384) == 0) {
                }
                if ((i2 & 3072) == 0) {
                }
                int i3322 = i15;
                i16 = i3 & 16384;
                if (i16 == 0) {
                }
                z4 = z3;
                if ((i2 & 196608) == 0) {
                }
                if ((i2 & 1572864) == 0) {
                }
                i17 = i3322;
                if (b33Var2.S(i13 & 1, (i13 & 306783379) == 306783378 || (i17 & 599187) != 599186)) {
                }
                zb7VarU = b33Var.u();
                if (zb7VarU == null) {
                }
            }
            p81Var6 = p81Var;
            i6 = i3 & 16;
            if (i6 != 0) {
            }
            p81Var7 = p81Var2;
            i7 = i3 & 32;
            int i2922 = 65536;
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
            if ((i & 805306368) == 0) {
            }
            if ((i2 & 6) == 0) {
            }
            if ((i2 & 48) == 0) {
            }
            int i32222 = i14;
            if ((i2 & 384) == 0) {
            }
            if ((i2 & 3072) == 0) {
            }
            int i33222 = i15;
            i16 = i3 & 16384;
            if (i16 == 0) {
            }
            z4 = z3;
            if ((i2 & 196608) == 0) {
            }
            if ((i2 & 1572864) == 0) {
            }
            i17 = i33222;
            if (b33Var2.S(i13 & 1, (i13 & 306783379) == 306783378 || (i17 & 599187) != 599186)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
            }
        }
        i5 = i3 & 8;
        int i282 = 1024;
        if (i5 == 0) {
        }
        p81Var6 = p81Var;
        i6 = i3 & 16;
        if (i6 != 0) {
        }
        p81Var7 = p81Var2;
        i7 = i3 & 32;
        int i29222 = 65536;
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
        if ((i & 805306368) == 0) {
        }
        if ((i2 & 6) == 0) {
        }
        if ((i2 & 48) == 0) {
        }
        int i322222 = i14;
        if ((i2 & 384) == 0) {
        }
        if ((i2 & 3072) == 0) {
        }
        int i332222 = i15;
        i16 = i3 & 16384;
        if (i16 == 0) {
        }
        z4 = z3;
        if ((i2 & 196608) == 0) {
        }
        if ((i2 & 1572864) == 0) {
        }
        i17 = i332222;
        if (b33Var2.S(i13 & 1, (i13 & 306783379) == 306783378 || (i17 & 599187) != 599186)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:288:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0133  */
    /* renamed from: DynamicMaterialTheme-bLGS3X0, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m9DynamicMaterialThemebLGS3X0(long j, boolean z, boolean z2, p81 p81Var, p81 p81Var2, p81 p81Var3, p81 p81Var4, p81 p81Var5, p81 p81Var6, m76 m76Var, double d, m91 m91Var, yb2 yb2Var, u08 u08Var, rh9 rh9Var, boolean z3, hq2 hq2Var, v13 v13Var, lf1 lf1Var, int i, int i2, int i3) {
        int i4;
        boolean zW;
        int i5;
        p81 p81Var7;
        int i6;
        p81 p81Var8;
        int i7;
        p81 p81Var9;
        int i8;
        p81 p81Var10;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int iOrdinal;
        int i14;
        double d2;
        int i15;
        int i16;
        int i17;
        b33 b33Var;
        boolean z4;
        p81 p81Var11;
        p81 p81Var12;
        yb2 yb2Var2;
        u08 u08Var2;
        rh9 rh9Var2;
        boolean z5;
        hq2 hq2Var2;
        double d3;
        p81 p81Var13;
        p81 p81Var14;
        p81 p81Var15;
        p81 p81Var16;
        m76 m76Var2;
        m91 m91Var2;
        zb7 zb7VarU;
        int i18;
        m91 m91Var3;
        yb2 yb2Var3;
        int i19;
        rh9 rh9Var3;
        m91 m91Var4;
        hq2 defaultColorSpring;
        p81 p81Var17;
        p81 p81Var18;
        boolean z6;
        p81 p81Var19;
        m76 m76Var3;
        boolean z7;
        rh9 rh9Var4;
        int i20;
        int i21;
        boolean z8;
        p81 p81Var20;
        p81 p81Var21;
        int i22;
        int i23;
        v13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1812772991);
        if ((i & 6) == 0) {
            i4 = (b33Var2.f(j) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            if ((i3 & 2) == 0) {
                zW = z;
                int i24 = b33Var2.h(zW) ? 32 : 16;
                i4 |= i24;
            } else {
                zW = z;
            }
            i4 |= i24;
        } else {
            zW = z;
        }
        int i25 = i3 & 4;
        if (i25 != 0) {
            i4 |= 384;
        } else {
            if ((i & 384) == 0) {
                i4 |= b33Var2.h(z2) ? 256 : 128;
            }
            i5 = i3 & 8;
            int i26 = 1024;
            if (i5 == 0) {
                i4 |= 3072;
            } else {
                if ((i & 3072) == 0) {
                    p81Var7 = p81Var;
                    i4 |= b33Var2.g(p81Var7) ? 2048 : 1024;
                }
                i6 = i3 & 16;
                int i27 = 8192;
                if (i6 != 0) {
                    i4 |= 24576;
                } else {
                    if ((i & 24576) == 0) {
                        p81Var8 = p81Var2;
                        i4 |= b33Var2.g(p81Var8) ? 16384 : 8192;
                    }
                    i7 = i3 & 32;
                    if (i7 == 0) {
                        i4 |= 196608;
                        p81Var9 = p81Var3;
                    } else {
                        p81Var9 = p81Var3;
                        if ((i & 196608) == 0) {
                            i4 |= b33Var2.g(p81Var9) ? 131072 : 65536;
                        }
                    }
                    i8 = i3 & 64;
                    int i28 = 524288;
                    if (i8 == 0) {
                        i4 |= 1572864;
                        p81Var10 = p81Var4;
                    } else {
                        p81Var10 = p81Var4;
                        if ((i & 1572864) == 0) {
                            i4 |= b33Var2.g(p81Var10) ? 1048576 : 524288;
                        }
                    }
                    i9 = i3 & 128;
                    if (i9 == 0) {
                        i4 |= 12582912;
                    } else if ((i & 12582912) == 0) {
                        i4 |= b33Var2.g(p81Var5) ? 8388608 : 4194304;
                    }
                    i10 = i3 & 256;
                    if (i10 == 0) {
                        i4 |= 100663296;
                    } else {
                        if ((i & 100663296) == 0) {
                            i11 = i10;
                            i4 |= b33Var2.g(p81Var6) ? 67108864 : 33554432;
                        }
                        i12 = i3 & 512;
                        if (i12 == 0) {
                            if ((i & 805306368) == 0) {
                                if (m76Var == null) {
                                    i13 = i12;
                                    iOrdinal = -1;
                                } else {
                                    i13 = i12;
                                    iOrdinal = m76Var.ordinal();
                                }
                                i4 |= b33Var2.e(iOrdinal) ? 536870912 : 268435456;
                            }
                            if ((i2 & 6) != 0) {
                                if ((i3 & 1024) == 0) {
                                    i14 = i4;
                                    d2 = d;
                                    int i29 = b33Var2.c(d2) ? 4 : 2;
                                    i15 = i2 | i29;
                                } else {
                                    i14 = i4;
                                    d2 = d;
                                }
                                i15 = i2 | i29;
                            } else {
                                i14 = i4;
                                d2 = d;
                                i15 = i2;
                            }
                            if ((i2 & 48) != 0) {
                                i16 = i14;
                                if ((i3 & 2048) != 0) {
                                    i23 = 16;
                                    i15 |= i23;
                                } else {
                                    if (b33Var2.e(m91Var == null ? -1 : m91Var.ordinal())) {
                                        i23 = 32;
                                    }
                                    i15 |= i23;
                                }
                            } else {
                                i16 = i14;
                            }
                            if ((i2 & 384) == 0) {
                                if ((i3 & 4096) != 0) {
                                    i22 = 128;
                                    i15 |= i22;
                                } else {
                                    if (b33Var2.e(yb2Var != null ? yb2Var.ordinal() : -1)) {
                                        i22 = 256;
                                    }
                                    i15 |= i22;
                                }
                            }
                            if ((i2 & 3072) == 0) {
                                if ((i3 & 8192) == 0 && b33Var2.g(u08Var)) {
                                    i26 = 2048;
                                }
                                i15 |= i26;
                            }
                            if ((i2 & 24576) == 0) {
                                if ((i3 & 16384) == 0 && b33Var2.g(rh9Var)) {
                                    i27 = 16384;
                                }
                                i15 |= i27;
                            }
                            i17 = i3 & 32768;
                            if (i17 == 0) {
                                i15 |= 196608;
                            } else if ((i2 & 196608) == 0) {
                                i15 |= b33Var2.h(z3) ? 131072 : 65536;
                            }
                            if ((i2 & 1572864) == 0) {
                                if ((i3 & 65536) == 0) {
                                    if ((i2 & 2097152) == 0 ? b33Var2.g(hq2Var) : b33Var2.i(hq2Var)) {
                                        i28 = 1048576;
                                    }
                                }
                                i15 |= i28;
                            }
                            if ((i2 & 12582912) == 0) {
                                i15 |= b33Var2.i(v13Var) ? 8388608 : 4194304;
                            }
                            if (b33Var2.S(i16 & 1, (i16 & 306783379) == 306783378 || (i15 & 4793491) != 4793490)) {
                                b33Var = b33Var2;
                                b33Var.V();
                                z4 = z2;
                                p81Var11 = p81Var5;
                                p81Var12 = p81Var6;
                                yb2Var2 = yb2Var;
                                u08Var2 = u08Var;
                                rh9Var2 = rh9Var;
                                z5 = z3;
                                hq2Var2 = hq2Var;
                                d3 = d2;
                                p81Var13 = p81Var7;
                                p81Var14 = p81Var8;
                                p81Var15 = p81Var9;
                                p81Var16 = p81Var10;
                                m76Var2 = m76Var;
                                m91Var2 = m91Var;
                            } else {
                                b33Var2.X();
                                if ((i & 1) == 0 || b33Var2.B()) {
                                    if ((i3 & 2) != 0) {
                                        zW = sg0.W(b33Var2);
                                        i18 = i16 & (-113);
                                    } else {
                                        i18 = i16;
                                    }
                                    boolean z9 = i25 != 0 ? false : z2;
                                    if (i5 != 0) {
                                        p81Var7 = null;
                                    }
                                    if (i6 != 0) {
                                        p81Var8 = null;
                                    }
                                    if (i7 != 0) {
                                        p81Var9 = null;
                                    }
                                    if (i8 != 0) {
                                        p81Var10 = null;
                                    }
                                    p81 p81Var22 = i9 != 0 ? null : p81Var5;
                                    p81 p81Var23 = i11 == 0 ? p81Var6 : null;
                                    m76 m76Var4 = i13 != 0 ? m76.X : m76Var;
                                    if ((i3 & 1024) != 0) {
                                        i15 &= -15;
                                        d2 = 0.0d;
                                    }
                                    if ((i3 & 2048) != 0) {
                                        m91.X.getClass();
                                        i15 &= -113;
                                        m91Var3 = m91.Y;
                                    } else {
                                        m91Var3 = m91Var;
                                    }
                                    int i30 = i18;
                                    int i31 = i15;
                                    m91 m91Var5 = m91Var3;
                                    if ((i3 & 4096) != 0) {
                                        yb2.X.getClass();
                                        i31 &= -897;
                                        yb2Var3 = yb2.Y;
                                    } else {
                                        yb2Var3 = yb2Var;
                                    }
                                    yb2 yb2Var4 = yb2Var3;
                                    if ((i3 & 8192) != 0) {
                                        u08Var2 = ((h75) b33Var2.k(j75.b)).c;
                                        i31 &= -7169;
                                    } else {
                                        u08Var2 = u08Var;
                                    }
                                    int i32 = i31;
                                    if ((i3 & 16384) != 0) {
                                        rh9Var3 = ((h75) b33Var2.k(j75.b)).b;
                                        i19 = i32 & (-57345);
                                    } else {
                                        i19 = i32;
                                        rh9Var3 = rh9Var;
                                    }
                                    boolean z10 = i17 == 0 ? z3 : false;
                                    if ((i3 & 65536) != 0) {
                                        i19 &= -3670017;
                                        p81Var17 = p81Var7;
                                        p81Var18 = p81Var8;
                                        z6 = z9;
                                        p81Var19 = p81Var10;
                                        m76Var3 = m76Var4;
                                        defaultColorSpring = ColorKt.getDefaultColorSpring();
                                        z7 = z10;
                                        p81Var12 = p81Var23;
                                        m91Var4 = m91Var5;
                                    } else {
                                        m91Var4 = m91Var5;
                                        defaultColorSpring = hq2Var;
                                        p81Var17 = p81Var7;
                                        p81Var18 = p81Var8;
                                        z6 = z9;
                                        p81Var19 = p81Var10;
                                        m76Var3 = m76Var4;
                                        z7 = z10;
                                        p81Var12 = p81Var23;
                                    }
                                    yb2Var2 = yb2Var4;
                                    rh9Var4 = rh9Var3;
                                    i20 = i19;
                                    double d4 = d2;
                                    i21 = i30;
                                    z8 = zW;
                                    p81Var20 = p81Var9;
                                    p81Var21 = p81Var22;
                                    d3 = d4;
                                } else {
                                    b33Var2.V();
                                    int i33 = (i3 & 2) != 0 ? i16 & (-113) : i16;
                                    if ((i3 & 1024) != 0) {
                                        i15 &= -15;
                                    }
                                    if ((i3 & 2048) != 0) {
                                        i15 &= -113;
                                    }
                                    int i34 = i15;
                                    if ((i3 & 4096) != 0) {
                                        i34 &= -897;
                                    }
                                    if ((i3 & 8192) != 0) {
                                        i34 &= -7169;
                                    }
                                    if ((i3 & 16384) != 0) {
                                        i34 &= -57345;
                                    }
                                    if ((i3 & 65536) != 0) {
                                        i34 &= -3670017;
                                    }
                                    m91Var4 = m91Var;
                                    yb2Var2 = yb2Var;
                                    u08Var2 = u08Var;
                                    rh9Var4 = rh9Var;
                                    z7 = z3;
                                    defaultColorSpring = hq2Var;
                                    d3 = d2;
                                    p81Var17 = p81Var7;
                                    z8 = zW;
                                    p81Var18 = p81Var8;
                                    p81Var20 = p81Var9;
                                    p81Var19 = p81Var10;
                                    z6 = z2;
                                    p81Var21 = p81Var5;
                                    m76Var3 = m76Var;
                                    i21 = i33;
                                    i20 = i34;
                                    p81Var12 = p81Var6;
                                }
                                b33Var2.r();
                                b33Var = b33Var2;
                                boolean z11 = z7;
                                hq2 hq2Var3 = defaultColorSpring;
                                DynamicMaterialTheme(DynamicMaterialThemeStateKt.m11rememberDynamicMaterialThemeStateUQznLDA(j, z8, z6, p81Var17, p81Var18, p81Var20, p81Var19, p81Var21, p81Var12, m76Var3, d3, m91Var4, yb2Var2, null, b33Var, i21 & 2147483646, i20 & 1022, 8192), u08Var2, rh9Var4, z11, hq2Var3, v13Var, b33Var, (i20 >> 6) & 524272, 0);
                                hq2Var2 = hq2Var3;
                                p81Var13 = p81Var17;
                                p81Var16 = p81Var19;
                                m76Var2 = m76Var3;
                                m91Var2 = m91Var4;
                                rh9Var2 = rh9Var4;
                                z5 = z11;
                                z4 = z6;
                                p81Var15 = p81Var20;
                                zW = z8;
                                p81Var14 = p81Var18;
                                p81Var11 = p81Var21;
                            }
                            zb7VarU = b33Var.u();
                            if (zb7VarU == null) {
                                zb7VarU.d = new jb2(j, zW, z4, p81Var13, p81Var14, p81Var15, p81Var16, p81Var11, p81Var12, m76Var2, d3, m91Var2, yb2Var2, u08Var2, rh9Var2, z5, hq2Var2, v13Var, i, i2, i3);
                                return;
                            }
                            return;
                        }
                        i4 |= 805306368;
                        i13 = i12;
                        if ((i2 & 6) != 0) {
                        }
                        if ((i2 & 48) != 0) {
                        }
                        if ((i2 & 384) == 0) {
                        }
                        if ((i2 & 3072) == 0) {
                        }
                        if ((i2 & 24576) == 0) {
                        }
                        i17 = i3 & 32768;
                        if (i17 == 0) {
                        }
                        if ((i2 & 1572864) == 0) {
                        }
                        if ((i2 & 12582912) == 0) {
                        }
                        if (b33Var2.S(i16 & 1, (i16 & 306783379) == 306783378 || (i15 & 4793491) != 4793490)) {
                        }
                        zb7VarU = b33Var.u();
                        if (zb7VarU == null) {
                        }
                    }
                    i11 = i10;
                    i12 = i3 & 512;
                    if (i12 == 0) {
                    }
                    i13 = i12;
                    if ((i2 & 6) != 0) {
                    }
                    if ((i2 & 48) != 0) {
                    }
                    if ((i2 & 384) == 0) {
                    }
                    if ((i2 & 3072) == 0) {
                    }
                    if ((i2 & 24576) == 0) {
                    }
                    i17 = i3 & 32768;
                    if (i17 == 0) {
                    }
                    if ((i2 & 1572864) == 0) {
                    }
                    if ((i2 & 12582912) == 0) {
                    }
                    if (b33Var2.S(i16 & 1, (i16 & 306783379) == 306783378 || (i15 & 4793491) != 4793490)) {
                    }
                    zb7VarU = b33Var.u();
                    if (zb7VarU == null) {
                    }
                }
                p81Var8 = p81Var2;
                i7 = i3 & 32;
                if (i7 == 0) {
                }
                i8 = i3 & 64;
                int i282 = 524288;
                if (i8 == 0) {
                }
                i9 = i3 & 128;
                if (i9 == 0) {
                }
                i10 = i3 & 256;
                if (i10 == 0) {
                }
                i11 = i10;
                i12 = i3 & 512;
                if (i12 == 0) {
                }
                i13 = i12;
                if ((i2 & 6) != 0) {
                }
                if ((i2 & 48) != 0) {
                }
                if ((i2 & 384) == 0) {
                }
                if ((i2 & 3072) == 0) {
                }
                if ((i2 & 24576) == 0) {
                }
                i17 = i3 & 32768;
                if (i17 == 0) {
                }
                if ((i2 & 1572864) == 0) {
                }
                if ((i2 & 12582912) == 0) {
                }
                if (b33Var2.S(i16 & 1, (i16 & 306783379) == 306783378 || (i15 & 4793491) != 4793490)) {
                }
                zb7VarU = b33Var.u();
                if (zb7VarU == null) {
                }
            }
            p81Var7 = p81Var;
            i6 = i3 & 16;
            int i272 = 8192;
            if (i6 != 0) {
            }
            p81Var8 = p81Var2;
            i7 = i3 & 32;
            if (i7 == 0) {
            }
            i8 = i3 & 64;
            int i2822 = 524288;
            if (i8 == 0) {
            }
            i9 = i3 & 128;
            if (i9 == 0) {
            }
            i10 = i3 & 256;
            if (i10 == 0) {
            }
            i11 = i10;
            i12 = i3 & 512;
            if (i12 == 0) {
            }
            i13 = i12;
            if ((i2 & 6) != 0) {
            }
            if ((i2 & 48) != 0) {
            }
            if ((i2 & 384) == 0) {
            }
            if ((i2 & 3072) == 0) {
            }
            if ((i2 & 24576) == 0) {
            }
            i17 = i3 & 32768;
            if (i17 == 0) {
            }
            if ((i2 & 1572864) == 0) {
            }
            if ((i2 & 12582912) == 0) {
            }
            if (b33Var2.S(i16 & 1, (i16 & 306783379) == 306783378 || (i15 & 4793491) != 4793490)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
            }
        }
        i5 = i3 & 8;
        int i262 = 1024;
        if (i5 == 0) {
        }
        p81Var7 = p81Var;
        i6 = i3 & 16;
        int i2722 = 8192;
        if (i6 != 0) {
        }
        p81Var8 = p81Var2;
        i7 = i3 & 32;
        if (i7 == 0) {
        }
        i8 = i3 & 64;
        int i28222 = 524288;
        if (i8 == 0) {
        }
        i9 = i3 & 128;
        if (i9 == 0) {
        }
        i10 = i3 & 256;
        if (i10 == 0) {
        }
        i11 = i10;
        i12 = i3 & 512;
        if (i12 == 0) {
        }
        i13 = i12;
        if ((i2 & 6) != 0) {
        }
        if ((i2 & 48) != 0) {
        }
        if ((i2 & 384) == 0) {
        }
        if ((i2 & 3072) == 0) {
        }
        if ((i2 & 24576) == 0) {
        }
        i17 = i3 & 32768;
        if (i17 == 0) {
        }
        if ((i2 & 1572864) == 0) {
        }
        if ((i2 & 12582912) == 0) {
        }
        if (b33Var2.S(i16 & 1, (i16 & 306783379) == 306783378 || (i15 & 4793491) != 4793490)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }
}
