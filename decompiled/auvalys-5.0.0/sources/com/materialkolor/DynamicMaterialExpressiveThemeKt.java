package com.materialkolor;

import com.materialkolor.DynamicMaterialExpressiveThemeKt;
import com.materialkolor.ktx.ColorKt;
import com.materialkolor.ktx.ColorSchemeKt;
import defpackage.b33;
import defpackage.b91;
import defpackage.en5;
import defpackage.h75;
import defpackage.hq2;
import defpackage.j75;
import defpackage.jb2;
import defpackage.kb2;
import defpackage.lb2;
import defpackage.lf1;
import defpackage.m76;
import defpackage.m91;
import defpackage.mb2;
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
public final class DynamicMaterialExpressiveThemeKt {
    /* JADX WARN: Removed duplicated region for block: B:118:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void DynamicMaterialExpressiveTheme(qb2 qb2Var, en5 en5Var, u08 u08Var, rh9 rh9Var, boolean z, hq2 hq2Var, v13 v13Var, lf1 lf1Var, int i, int i2) {
        int i3;
        en5 en5Var2;
        u08 u08Var2;
        rh9 rh9Var2;
        int i4;
        boolean z2;
        v13 v13Var2;
        en5 en5Var3;
        u08 u08Var3;
        rh9 rh9Var3;
        hq2 hq2Var2;
        zb7 zb7VarU;
        hq2 hq2Var3;
        en5 en5Var4;
        int i5;
        hq2 defaultColorSpring = hq2Var;
        qb2Var.getClass();
        v13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-668723622);
        if ((i & 6) == 0) {
            i3 = (b33Var.g(qb2Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                en5Var2 = en5Var;
                i3 |= b33Var.g(en5Var2) ? 32 : 16;
            }
            if ((i & 384) != 0) {
                if ((i2 & 4) == 0) {
                    u08Var2 = u08Var;
                    int i7 = b33Var.g(u08Var2) ? 256 : 128;
                    i3 |= i7;
                } else {
                    u08Var2 = u08Var;
                }
                i3 |= i7;
            } else {
                u08Var2 = u08Var;
            }
            if ((i & 3072) != 0) {
                if ((i2 & 8) == 0) {
                    rh9Var2 = rh9Var;
                    int i8 = b33Var.g(rh9Var2) ? 2048 : 1024;
                    i3 |= i8;
                } else {
                    rh9Var2 = rh9Var;
                }
                i3 |= i8;
            } else {
                rh9Var2 = rh9Var;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    z2 = z;
                    i3 |= b33Var.h(z2) ? 16384 : 8192;
                }
                if ((196608 & i) == 0) {
                    if ((i2 & 32) != 0) {
                        i5 = 65536;
                        i3 |= i5;
                    } else {
                        if ((262144 & i) == 0 ? b33Var.g(defaultColorSpring) : b33Var.i(defaultColorSpring)) {
                            i5 = 131072;
                        }
                        i3 |= i5;
                    }
                }
                if ((1572864 & i) == 0) {
                    v13Var2 = v13Var;
                    i3 |= b33Var.i(v13Var2) ? 1048576 : 524288;
                } else {
                    v13Var2 = v13Var;
                }
                if (b33Var.S(i3 & 1, (599187 & i3) != 599186)) {
                    b33Var.X();
                    if ((i & 1) == 0 || b33Var.B()) {
                        en5 en5Var5 = i6 != 0 ? null : en5Var2;
                        if ((i2 & 4) != 0) {
                            i3 &= -897;
                            u08Var2 = ((h75) b33Var.k(j75.b)).c;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                            rh9Var2 = ((h75) b33Var.k(j75.b)).b;
                        }
                        if (i4 != 0) {
                            z2 = false;
                        }
                        if ((i2 & 32) != 0) {
                            defaultColorSpring = ColorKt.getDefaultColorSpring();
                            i3 &= -458753;
                        }
                        hq2Var3 = defaultColorSpring;
                        en5Var4 = en5Var5;
                    } else {
                        b33Var.V();
                        if ((i2 & 4) != 0) {
                            i3 &= -897;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                        }
                        if ((i2 & 32) != 0) {
                            i3 &= -458753;
                        }
                        hq2Var3 = defaultColorSpring;
                        en5Var4 = en5Var2;
                    }
                    u08 u08Var4 = u08Var2;
                    rh9 rh9Var4 = rh9Var2;
                    b33Var.r();
                    b91 b91VarA = qb2Var.a(i3 & 14, b33Var);
                    if (z2) {
                        b33Var.b0(-1886633696);
                        b91VarA = ColorSchemeKt.animateColorScheme(b91VarA, new kb2(hq2Var3, (byte) 0), null, b33Var, 0, 4);
                    } else {
                        b33Var.b0(-1886676507);
                    }
                    b33Var.q(false);
                    en5 en5Var6 = en5Var4;
                    st3.d(LocalDynamicMaterialThemeSeedKt.getLocalDynamicMaterialThemeSeed().a(new p81(qb2Var.e())), rw.Y(1191521050, new lb2(b91VarA, en5Var6, u08Var4, rh9Var4, v13Var2, (byte) 0), b33Var), b33Var, 56);
                    hq2Var2 = hq2Var3;
                    en5Var3 = en5Var6;
                    u08Var3 = u08Var4;
                    rh9Var3 = rh9Var4;
                } else {
                    b33Var.V();
                    en5Var3 = en5Var2;
                    u08Var3 = u08Var2;
                    rh9Var3 = rh9Var2;
                    hq2Var2 = defaultColorSpring;
                }
                boolean z3 = z2;
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    zb7VarU.d = new mb2(qb2Var, en5Var3, u08Var3, rh9Var3, z3, hq2Var2, v13Var, i, i2);
                    return;
                }
                return;
            }
            i3 |= 24576;
            z2 = z;
            if ((196608 & i) == 0) {
            }
            if ((1572864 & i) == 0) {
            }
            if (b33Var.S(i3 & 1, (599187 & i3) != 599186)) {
            }
            boolean z32 = z2;
            zb7VarU = b33Var.u();
            if (zb7VarU != null) {
            }
        }
        en5Var2 = en5Var;
        if ((i & 384) != 0) {
        }
        if ((i & 3072) != 0) {
        }
        i4 = i2 & 16;
        if (i4 != 0) {
        }
        z2 = z;
        if ((196608 & i) == 0) {
        }
        if ((1572864 & i) == 0) {
        }
        if (b33Var.S(i3 & 1, (599187 & i3) != 599186)) {
        }
        boolean z322 = z2;
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:295:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0139  */
    /* renamed from: DynamicMaterialExpressiveTheme-25t2yfg, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m6DynamicMaterialExpressiveTheme25t2yfg(final long j, en5 en5Var, boolean z, boolean z2, p81 p81Var, p81 p81Var2, p81 p81Var3, p81 p81Var4, p81 p81Var5, p81 p81Var6, m76 m76Var, double d, m91 m91Var, yb2 yb2Var, u08 u08Var, rh9 rh9Var, boolean z3, hq2 hq2Var, final v13 v13Var, lf1 lf1Var, final int i, final int i2, final int i3) {
        int i4;
        en5 en5Var2;
        boolean z4;
        int i5;
        int i6;
        int i7;
        p81 p81Var7;
        int i8;
        p81 p81Var8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int iOrdinal;
        int i17;
        u08 u08Var2;
        int i18;
        int i19;
        final boolean z5;
        final p81 p81Var9;
        final p81 p81Var10;
        final p81 p81Var11;
        double d2;
        m91 m91Var2;
        yb2 yb2Var2;
        rh9 rh9Var2;
        final boolean z6;
        u08 u08Var3;
        final p81 p81Var12;
        final p81 p81Var13;
        final boolean z7;
        b33 b33Var;
        final p81 p81Var14;
        final m76 m76Var2;
        final hq2 hq2Var2;
        zb7 zb7VarU;
        boolean zW;
        double d3;
        yb2 yb2Var3;
        rh9 rh9Var3;
        int i20;
        int i21;
        u08 u08Var4;
        p81 p81Var15;
        boolean z8;
        p81 p81Var16;
        p81 p81Var17;
        m76 m76Var3;
        hq2 defaultColorSpring;
        rh9 rh9Var4;
        boolean z9;
        p81 p81Var18;
        en5 en5Var3;
        p81 p81Var19;
        boolean z10;
        p81 p81Var20;
        v13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(621670704);
        if ((i & 6) == 0) {
            i4 = (b33Var2.f(j) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        int i22 = i3 & 2;
        if (i22 != 0) {
            i4 |= 48;
        } else {
            if ((i & 48) == 0) {
                en5Var2 = en5Var;
                i4 |= b33Var2.g(en5Var2) ? 32 : 16;
            }
            if ((i & 384) != 0) {
                if ((i3 & 4) == 0) {
                    z4 = z;
                    int i23 = b33Var2.h(z4) ? 256 : 128;
                    i4 |= i23;
                } else {
                    z4 = z;
                }
                i4 |= i23;
            } else {
                z4 = z;
            }
            i5 = i3 & 8;
            int i24 = 1024;
            if (i5 == 0) {
                i4 |= 3072;
            } else {
                if ((i & 3072) == 0) {
                    i4 |= b33Var2.h(z2) ? 2048 : 1024;
                }
                i6 = i3 & 16;
                int i25 = 8192;
                if (i6 != 0) {
                    i4 |= 24576;
                } else {
                    if ((i & 24576) == 0) {
                        i4 |= b33Var2.g(p81Var) ? 16384 : 8192;
                    }
                    i7 = i3 & 32;
                    if (i7 == 0) {
                        i4 |= 196608;
                        p81Var7 = p81Var2;
                    } else {
                        p81Var7 = p81Var2;
                        if ((i & 196608) == 0) {
                            i4 |= b33Var2.g(p81Var7) ? 131072 : 65536;
                        }
                    }
                    i8 = i3 & 64;
                    if (i8 == 0) {
                        i4 |= 1572864;
                        p81Var8 = p81Var3;
                    } else {
                        p81Var8 = p81Var3;
                        if ((i & 1572864) == 0) {
                            i4 |= b33Var2.g(p81Var8) ? 1048576 : 524288;
                        }
                    }
                    i9 = i3 & 128;
                    int i26 = 4194304;
                    if (i9 == 0) {
                        i4 |= 12582912;
                    } else if ((i & 12582912) == 0) {
                        i4 |= b33Var2.g(p81Var4) ? 8388608 : 4194304;
                    }
                    i10 = i3 & 256;
                    if (i10 == 0) {
                        i4 |= 100663296;
                    } else {
                        if ((i & 100663296) == 0) {
                            i11 = i10;
                            i4 |= b33Var2.g(p81Var5) ? 67108864 : 33554432;
                        }
                        i12 = i3 & 512;
                        if (i12 == 0) {
                            if ((i & 805306368) == 0) {
                                i13 = i12;
                                i4 |= b33Var2.g(p81Var6) ? 536870912 : 268435456;
                            }
                            i14 = i3 & 1024;
                            if (i14 == 0) {
                                i16 = i2 | 6;
                                i15 = i14;
                            } else if ((i2 & 6) == 0) {
                                if (m76Var == null) {
                                    i15 = i14;
                                    iOrdinal = -1;
                                } else {
                                    i15 = i14;
                                    iOrdinal = m76Var.ordinal();
                                }
                                i16 = i2 | (b33Var2.e(iOrdinal) ? 4 : 2);
                            } else {
                                i15 = i14;
                                i16 = i2;
                            }
                            if ((i2 & 48) == 0) {
                                i16 |= ((i3 & 2048) == 0 && b33Var2.c(d)) ? 32 : 16;
                            }
                            int i27 = i16;
                            i17 = i3 & 4096;
                            if (i17 == 0) {
                                i27 |= 384;
                            } else if ((i2 & 384) == 0) {
                                i27 |= b33Var2.e(m91Var == null ? -1 : m91Var.ordinal()) ? 256 : 128;
                            }
                            if ((i2 & 3072) == 0) {
                                if ((i3 & 8192) == 0) {
                                    if (b33Var2.e(yb2Var != null ? yb2Var.ordinal() : -1)) {
                                        i24 = 2048;
                                    }
                                }
                                i27 |= i24;
                            }
                            if ((i2 & 24576) != 0) {
                                if ((i3 & 16384) == 0) {
                                    u08Var2 = u08Var;
                                    if (b33Var2.g(u08Var2)) {
                                        i25 = 16384;
                                    }
                                } else {
                                    u08Var2 = u08Var;
                                }
                                i27 |= i25;
                            } else {
                                u08Var2 = u08Var;
                            }
                            if ((i2 & 196608) != 0) {
                                i18 = i27 | (((i3 & 32768) == 0 && b33Var2.g(rh9Var)) ? 131072 : 65536);
                            } else {
                                i18 = i27;
                            }
                            i19 = i3 & 65536;
                            if (i19 == 0) {
                                i18 |= 1572864;
                            } else if ((i2 & 1572864) == 0) {
                                i18 |= b33Var2.h(z3) ? 1048576 : 524288;
                            }
                            if ((i2 & 12582912) == 0) {
                                if ((i3 & 131072) == 0) {
                                    if ((i2 & 16777216) == 0 ? b33Var2.g(hq2Var) : b33Var2.i(hq2Var)) {
                                        i26 = 8388608;
                                    }
                                }
                                i18 |= i26;
                            }
                            if ((i2 & 100663296) == 0) {
                                i18 |= b33Var2.i(v13Var) ? 67108864 : 33554432;
                            }
                            if (b33Var2.S(i4 & 1, (i4 & 306783379) == 306783378 || (i18 & 38347923) != 38347922)) {
                                b33Var2.V();
                                z5 = z2;
                                p81Var9 = p81Var;
                                p81Var10 = p81Var4;
                                p81Var11 = p81Var5;
                                d2 = d;
                                m91Var2 = m91Var;
                                yb2Var2 = yb2Var;
                                rh9Var2 = rh9Var;
                                z6 = z3;
                                u08Var3 = u08Var2;
                                p81Var12 = p81Var7;
                                p81Var13 = p81Var8;
                                z7 = z4;
                                b33Var = b33Var2;
                                p81Var14 = p81Var6;
                                m76Var2 = m76Var;
                                hq2Var2 = hq2Var;
                            } else {
                                b33Var2.X();
                                if ((i & 1) == 0 || b33Var2.B()) {
                                    if (i22 != 0) {
                                        en5Var2 = null;
                                    }
                                    if ((i3 & 4) != 0) {
                                        zW = sg0.W(b33Var2);
                                        i4 &= -897;
                                    } else {
                                        zW = z4;
                                    }
                                    boolean z11 = i5 != 0 ? false : z2;
                                    p81 p81Var21 = i6 != 0 ? null : p81Var;
                                    if (i7 != 0) {
                                        p81Var7 = null;
                                    }
                                    if (i8 != 0) {
                                        p81Var8 = null;
                                    }
                                    p81 p81Var22 = i9 != 0 ? null : p81Var4;
                                    p81 p81Var23 = i11 != 0 ? null : p81Var5;
                                    p81 p81Var24 = i13 == 0 ? p81Var6 : null;
                                    m76 m76Var4 = i15 != 0 ? m76.Y : m76Var;
                                    if ((i3 & 2048) != 0) {
                                        i18 &= -113;
                                        d3 = 0.0d;
                                    } else {
                                        d3 = d;
                                    }
                                    int i28 = i18;
                                    m91 m91Var3 = i17 != 0 ? m91.h0 : m91Var;
                                    p81 p81Var25 = p81Var24;
                                    if ((i3 & 8192) != 0) {
                                        yb2.X.getClass();
                                        i28 &= -7169;
                                        yb2Var3 = yb2.Y;
                                    } else {
                                        yb2Var3 = yb2Var;
                                    }
                                    yb2 yb2Var4 = yb2Var3;
                                    if ((i3 & 16384) != 0) {
                                        i28 &= -57345;
                                        u08Var2 = ((h75) b33Var2.k(j75.b)).c;
                                    }
                                    if ((i3 & 32768) != 0) {
                                        rh9Var3 = ((h75) b33Var2.k(j75.b)).b;
                                        i28 &= -458753;
                                    } else {
                                        rh9Var3 = rh9Var;
                                    }
                                    boolean z12 = i19 == 0 ? z3 : false;
                                    if ((i3 & 131072) != 0) {
                                        yb2Var2 = yb2Var4;
                                        i20 = i28 & (-29360129);
                                        i21 = i4;
                                        u08Var4 = u08Var2;
                                        p81Var15 = p81Var7;
                                        z8 = z11;
                                        p81Var16 = p81Var22;
                                        p81Var17 = p81Var21;
                                        m76Var3 = m76Var4;
                                        rh9Var4 = rh9Var3;
                                        m91Var2 = m91Var3;
                                        z9 = zW;
                                        p81Var18 = p81Var8;
                                        en5Var3 = en5Var2;
                                        p81Var19 = p81Var23;
                                        p81Var20 = p81Var25;
                                        double d4 = d3;
                                        defaultColorSpring = ColorKt.getDefaultColorSpring();
                                        z10 = z12;
                                        d2 = d4;
                                    } else {
                                        yb2Var2 = yb2Var4;
                                        i20 = i28;
                                        i21 = i4;
                                        u08Var4 = u08Var2;
                                        p81Var15 = p81Var7;
                                        z8 = z11;
                                        p81Var16 = p81Var22;
                                        p81Var17 = p81Var21;
                                        m76Var3 = m76Var4;
                                        d2 = d3;
                                        defaultColorSpring = hq2Var;
                                        rh9Var4 = rh9Var3;
                                        m91Var2 = m91Var3;
                                        z9 = zW;
                                        p81Var18 = p81Var8;
                                        en5Var3 = en5Var2;
                                        p81Var19 = p81Var23;
                                        z10 = z12;
                                        p81Var20 = p81Var25;
                                    }
                                } else {
                                    b33Var2.V();
                                    if ((i3 & 4) != 0) {
                                        i4 &= -897;
                                    }
                                    if ((i3 & 2048) != 0) {
                                        i18 &= -113;
                                    }
                                    int i29 = i18;
                                    if ((i3 & 8192) != 0) {
                                        i29 &= -7169;
                                    }
                                    if ((i3 & 16384) != 0) {
                                        i29 &= -57345;
                                    }
                                    if ((i3 & 32768) != 0) {
                                        i29 &= -458753;
                                    }
                                    if ((i3 & 131072) != 0) {
                                        i29 &= -29360129;
                                    }
                                    p81Var17 = p81Var;
                                    d2 = d;
                                    m91Var2 = m91Var;
                                    yb2Var2 = yb2Var;
                                    rh9Var4 = rh9Var;
                                    z10 = z3;
                                    defaultColorSpring = hq2Var;
                                    i20 = i29;
                                    i21 = i4;
                                    u08Var4 = u08Var2;
                                    p81Var15 = p81Var7;
                                    p81Var18 = p81Var8;
                                    en5Var3 = en5Var2;
                                    z9 = z4;
                                    z8 = z2;
                                    p81Var16 = p81Var4;
                                    p81Var19 = p81Var5;
                                    p81Var20 = p81Var6;
                                    m76Var3 = m76Var;
                                }
                                b33Var2.r();
                                en5 en5Var4 = en5Var3;
                                int i30 = i21 >> 3;
                                u08 u08Var5 = u08Var4;
                                qb2 qb2VarM11rememberDynamicMaterialThemeStateUQznLDA = DynamicMaterialThemeStateKt.m11rememberDynamicMaterialThemeStateUQznLDA(j, z9, z8, p81Var17, p81Var15, p81Var18, p81Var16, p81Var19, p81Var20, m76Var3, d2, m91Var2, yb2Var2, null, b33Var2, (i30 & 234881024) | (i30 & 896) | (i21 & 14) | (i30 & 112) | (i30 & 7168) | (i30 & 57344) | (i30 & 458752) | (i30 & 3670016) | (29360128 & i30) | ((i20 << 27) & 1879048192), (i20 >> 3) & 1022, 8192);
                                int i31 = i20 >> 6;
                                rh9 rh9Var5 = rh9Var4;
                                boolean z13 = z10;
                                hq2 hq2Var3 = defaultColorSpring;
                                DynamicMaterialExpressiveTheme(qb2VarM11rememberDynamicMaterialThemeStateUQznLDA, en5Var4, u08Var5, rh9Var5, z13, hq2Var3, v13Var, b33Var2, (i21 & 112) | (i31 & 896) | (i31 & 7168) | (i31 & 57344) | (i31 & 458752) | (i31 & 3670016), 0);
                                u08Var3 = u08Var5;
                                hq2Var2 = hq2Var3;
                                z5 = z8;
                                p81Var12 = p81Var15;
                                p81Var10 = p81Var16;
                                p81Var14 = p81Var20;
                                z6 = z13;
                                en5Var2 = en5Var4;
                                rh9Var2 = rh9Var5;
                                z7 = z9;
                                p81Var9 = p81Var17;
                                p81Var13 = p81Var18;
                                p81Var11 = p81Var19;
                                m76Var2 = m76Var3;
                                b33Var = b33Var2;
                            }
                            zb7VarU = b33Var.u();
                            if (zb7VarU == null) {
                                final en5 en5Var5 = en5Var2;
                                final yb2 yb2Var5 = yb2Var2;
                                final rh9 rh9Var6 = rh9Var2;
                                final double d5 = d2;
                                final m91 m91Var4 = m91Var2;
                                final u08 u08Var6 = u08Var3;
                                zb7VarU.d = new v13() { // from class: nb2
                                    @Override // defpackage.v13
                                    public final Object l(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        int iT0 = o42.t0(i | 1);
                                        int iT02 = o42.t0(i2);
                                        DynamicMaterialExpressiveThemeKt.m6DynamicMaterialExpressiveTheme25t2yfg(j, en5Var5, z7, z5, p81Var9, p81Var12, p81Var13, p81Var10, p81Var11, p81Var14, m76Var2, d5, m91Var4, yb2Var5, u08Var6, rh9Var6, z6, hq2Var2, v13Var, (lf1) obj, iT0, iT02, i3);
                                        return dj9.a;
                                    }
                                };
                                return;
                            }
                            return;
                        }
                        i4 |= 805306368;
                        i13 = i12;
                        i14 = i3 & 1024;
                        if (i14 == 0) {
                        }
                        if ((i2 & 48) == 0) {
                        }
                        int i272 = i16;
                        i17 = i3 & 4096;
                        if (i17 == 0) {
                        }
                        if ((i2 & 3072) == 0) {
                        }
                        if ((i2 & 24576) != 0) {
                        }
                        if ((i2 & 196608) != 0) {
                        }
                        i19 = i3 & 65536;
                        if (i19 == 0) {
                        }
                        if ((i2 & 12582912) == 0) {
                        }
                        if ((i2 & 100663296) == 0) {
                        }
                        if (b33Var2.S(i4 & 1, (i4 & 306783379) == 306783378 || (i18 & 38347923) != 38347922)) {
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
                    i14 = i3 & 1024;
                    if (i14 == 0) {
                    }
                    if ((i2 & 48) == 0) {
                    }
                    int i2722 = i16;
                    i17 = i3 & 4096;
                    if (i17 == 0) {
                    }
                    if ((i2 & 3072) == 0) {
                    }
                    if ((i2 & 24576) != 0) {
                    }
                    if ((i2 & 196608) != 0) {
                    }
                    i19 = i3 & 65536;
                    if (i19 == 0) {
                    }
                    if ((i2 & 12582912) == 0) {
                    }
                    if ((i2 & 100663296) == 0) {
                    }
                    if (b33Var2.S(i4 & 1, (i4 & 306783379) == 306783378 || (i18 & 38347923) != 38347922)) {
                    }
                    zb7VarU = b33Var.u();
                    if (zb7VarU == null) {
                    }
                }
                i7 = i3 & 32;
                if (i7 == 0) {
                }
                i8 = i3 & 64;
                if (i8 == 0) {
                }
                i9 = i3 & 128;
                int i262 = 4194304;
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
                i14 = i3 & 1024;
                if (i14 == 0) {
                }
                if ((i2 & 48) == 0) {
                }
                int i27222 = i16;
                i17 = i3 & 4096;
                if (i17 == 0) {
                }
                if ((i2 & 3072) == 0) {
                }
                if ((i2 & 24576) != 0) {
                }
                if ((i2 & 196608) != 0) {
                }
                i19 = i3 & 65536;
                if (i19 == 0) {
                }
                if ((i2 & 12582912) == 0) {
                }
                if ((i2 & 100663296) == 0) {
                }
                if (b33Var2.S(i4 & 1, (i4 & 306783379) == 306783378 || (i18 & 38347923) != 38347922)) {
                }
                zb7VarU = b33Var.u();
                if (zb7VarU == null) {
                }
            }
            i6 = i3 & 16;
            int i252 = 8192;
            if (i6 != 0) {
            }
            i7 = i3 & 32;
            if (i7 == 0) {
            }
            i8 = i3 & 64;
            if (i8 == 0) {
            }
            i9 = i3 & 128;
            int i2622 = 4194304;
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
            i14 = i3 & 1024;
            if (i14 == 0) {
            }
            if ((i2 & 48) == 0) {
            }
            int i272222 = i16;
            i17 = i3 & 4096;
            if (i17 == 0) {
            }
            if ((i2 & 3072) == 0) {
            }
            if ((i2 & 24576) != 0) {
            }
            if ((i2 & 196608) != 0) {
            }
            i19 = i3 & 65536;
            if (i19 == 0) {
            }
            if ((i2 & 12582912) == 0) {
            }
            if ((i2 & 100663296) == 0) {
            }
            if (b33Var2.S(i4 & 1, (i4 & 306783379) == 306783378 || (i18 & 38347923) != 38347922)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
            }
        }
        en5Var2 = en5Var;
        if ((i & 384) != 0) {
        }
        i5 = i3 & 8;
        int i242 = 1024;
        if (i5 == 0) {
        }
        i6 = i3 & 16;
        int i2522 = 8192;
        if (i6 != 0) {
        }
        i7 = i3 & 32;
        if (i7 == 0) {
        }
        i8 = i3 & 64;
        if (i8 == 0) {
        }
        i9 = i3 & 128;
        int i26222 = 4194304;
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
        i14 = i3 & 1024;
        if (i14 == 0) {
        }
        if ((i2 & 48) == 0) {
        }
        int i2722222 = i16;
        i17 = i3 & 4096;
        if (i17 == 0) {
        }
        if ((i2 & 3072) == 0) {
        }
        if ((i2 & 24576) != 0) {
        }
        if ((i2 & 196608) != 0) {
        }
        i19 = i3 & 65536;
        if (i19 == 0) {
        }
        if ((i2 & 12582912) == 0) {
        }
        if ((i2 & 100663296) == 0) {
        }
        if (b33Var2.S(i4 & 1, (i4 & 306783379) == 306783378 || (i18 & 38347923) != 38347922)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:286:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0135  */
    /* renamed from: DynamicMaterialExpressiveTheme-aFsTsbY, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7DynamicMaterialExpressiveThemeaFsTsbY(long j, en5 en5Var, boolean z, boolean z2, p81 p81Var, p81 p81Var2, p81 p81Var3, p81 p81Var4, p81 p81Var5, m76 m76Var, double d, m91 m91Var, yb2 yb2Var, u08 u08Var, rh9 rh9Var, boolean z3, hq2 hq2Var, v13 v13Var, lf1 lf1Var, int i, int i2, int i3) {
        int i4;
        en5 en5Var2;
        boolean z4;
        int i5;
        int i6;
        int i7;
        p81 p81Var6;
        int i8;
        p81 p81Var7;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int iOrdinal;
        double d2;
        int i14;
        int i15;
        int i16;
        int i17;
        int iOrdinal2;
        int i18;
        int i19;
        int i20;
        boolean z5;
        p81 p81Var8;
        p81 p81Var9;
        m91 m91Var2;
        yb2 yb2Var2;
        u08 u08Var2;
        rh9 rh9Var2;
        boolean z6;
        p81 p81Var10;
        boolean z7;
        b33 b33Var;
        hq2 hq2Var2;
        double d3;
        p81 p81Var11;
        p81 p81Var12;
        m76 m76Var2;
        zb7 zb7VarU;
        boolean zW;
        yb2 yb2Var3;
        u08 u08Var3;
        rh9 rh9Var3;
        hq2 defaultColorSpring;
        rh9 rh9Var4;
        int i21;
        p81 p81Var13;
        en5 en5Var3;
        p81 p81Var14;
        p81 p81Var15;
        boolean z8;
        m76 m76Var3;
        int i22;
        u08 u08Var4;
        p81 p81Var16;
        boolean z9;
        p81 p81Var17;
        boolean z10;
        v13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-261271577);
        if ((i & 6) == 0) {
            i4 = (b33Var2.f(j) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        int i23 = i3 & 2;
        if (i23 != 0) {
            i4 |= 48;
        } else {
            if ((i & 48) == 0) {
                en5Var2 = en5Var;
                i4 |= b33Var2.g(en5Var2) ? 32 : 16;
            }
            int i24 = 256;
            if ((i & 384) != 0) {
                if ((i3 & 4) == 0) {
                    z4 = z;
                    int i25 = b33Var2.h(z4) ? 256 : 128;
                    i4 |= i25;
                } else {
                    z4 = z;
                }
                i4 |= i25;
            } else {
                z4 = z;
            }
            i5 = i3 & 8;
            if (i5 == 0) {
                i4 |= 3072;
            } else {
                if ((i & 3072) == 0) {
                    i4 |= b33Var2.h(z2) ? 2048 : 1024;
                }
                i6 = i3 & 16;
                int i26 = 8192;
                if (i6 != 0) {
                    i4 |= 24576;
                } else {
                    if ((i & 24576) == 0) {
                        i4 |= b33Var2.g(p81Var) ? 16384 : 8192;
                    }
                    i7 = i3 & 32;
                    if (i7 == 0) {
                        i4 |= 196608;
                        p81Var6 = p81Var2;
                    } else {
                        p81Var6 = p81Var2;
                        if ((i & 196608) == 0) {
                            i4 |= b33Var2.g(p81Var6) ? 131072 : 65536;
                        }
                    }
                    i8 = i3 & 64;
                    int i27 = 524288;
                    if (i8 == 0) {
                        i4 |= 1572864;
                        p81Var7 = p81Var3;
                    } else {
                        p81Var7 = p81Var3;
                        if ((i & 1572864) == 0) {
                            i4 |= b33Var2.g(p81Var7) ? 1048576 : 524288;
                        }
                    }
                    i9 = i3 & 128;
                    if (i9 == 0) {
                        i4 |= 12582912;
                    } else if ((i & 12582912) == 0) {
                        i4 |= b33Var2.g(p81Var4) ? 8388608 : 4194304;
                    }
                    i10 = i3 & 256;
                    if (i10 == 0) {
                        i4 |= 100663296;
                    } else {
                        if ((i & 100663296) == 0) {
                            i11 = i10;
                            i4 |= b33Var2.g(p81Var5) ? 67108864 : 33554432;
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
                                d2 = d;
                                i14 = i2 | (((i3 & 1024) == 0 && b33Var2.c(d2)) ? 4 : 2);
                            } else {
                                d2 = d;
                                i14 = i2;
                            }
                            int i28 = i14;
                            i15 = i3 & 2048;
                            if (i15 == 0) {
                                i16 = i15;
                                i17 = i28 | 48;
                            } else if ((i2 & 48) == 0) {
                                if (m91Var == null) {
                                    i16 = i15;
                                    iOrdinal2 = -1;
                                } else {
                                    i16 = i15;
                                    iOrdinal2 = m91Var.ordinal();
                                }
                                i17 = i28 | (b33Var2.e(iOrdinal2) ? 32 : 16);
                            } else {
                                i16 = i15;
                                i17 = i28;
                            }
                            int i29 = i17;
                            if ((i2 & 384) == 0) {
                                i18 = i29;
                            } else if ((i3 & 4096) != 0) {
                                i24 = 128;
                                i18 = i29 | i24;
                            } else {
                                if (!b33Var2.e(yb2Var != null ? yb2Var.ordinal() : -1)) {
                                }
                                i18 = i29 | i24;
                            }
                            int i30 = i18;
                            if ((i2 & 3072) != 0) {
                                i19 = i30 | (((i3 & 8192) == 0 && b33Var2.g(u08Var)) ? 2048 : 1024);
                            } else {
                                i19 = i30;
                            }
                            if ((i2 & 24576) == 0) {
                                if ((i3 & 16384) == 0 && b33Var2.g(rh9Var)) {
                                    i26 = 16384;
                                }
                                i19 |= i26;
                            }
                            i20 = i3 & 32768;
                            if (i20 == 0) {
                                i19 |= 196608;
                            } else if ((i2 & 196608) == 0) {
                                i19 |= b33Var2.h(z3) ? 131072 : 65536;
                            }
                            if ((i2 & 1572864) == 0) {
                                if ((i3 & 65536) == 0) {
                                    if ((i2 & 2097152) == 0 ? b33Var2.g(hq2Var) : b33Var2.i(hq2Var)) {
                                        i27 = 1048576;
                                    }
                                }
                                i19 |= i27;
                            }
                            if ((i2 & 12582912) == 0) {
                                i19 |= b33Var2.i(v13Var) ? 8388608 : 4194304;
                            }
                            if (b33Var2.S(i4 & 1, (i4 & 306783379) == 306783378 || (i19 & 4793491) != 4793490)) {
                                b33Var2.V();
                                z5 = z2;
                                p81Var8 = p81Var4;
                                p81Var9 = p81Var5;
                                m91Var2 = m91Var;
                                yb2Var2 = yb2Var;
                                u08Var2 = u08Var;
                                rh9Var2 = rh9Var;
                                z6 = z3;
                                p81Var10 = p81Var7;
                                z7 = z4;
                                b33Var = b33Var2;
                                hq2Var2 = hq2Var;
                                d3 = d2;
                                p81Var11 = p81Var6;
                                p81Var12 = p81Var;
                                m76Var2 = m76Var;
                            } else {
                                b33Var2.X();
                                if ((i & 1) == 0 || b33Var2.B()) {
                                    if (i23 != 0) {
                                        en5Var2 = null;
                                    }
                                    if ((i3 & 4) != 0) {
                                        zW = sg0.W(b33Var2);
                                        i4 &= -897;
                                    } else {
                                        zW = z4;
                                    }
                                    boolean z11 = i5 != 0 ? false : z2;
                                    p81 p81Var18 = i6 != 0 ? null : p81Var;
                                    if (i7 != 0) {
                                        p81Var6 = null;
                                    }
                                    if (i8 != 0) {
                                        p81Var7 = null;
                                    }
                                    p81 p81Var19 = i9 != 0 ? null : p81Var4;
                                    p81 p81Var20 = i11 == 0 ? p81Var5 : null;
                                    m76 m76Var4 = i13 != 0 ? m76.Y : m76Var;
                                    if ((i3 & 1024) != 0) {
                                        i19 &= -15;
                                        d2 = 0.0d;
                                    }
                                    int i31 = i19;
                                    m91Var2 = i16 != 0 ? m91.h0 : m91Var;
                                    p81 p81Var21 = p81Var20;
                                    if ((i3 & 4096) != 0) {
                                        yb2.X.getClass();
                                        i31 &= -897;
                                        yb2Var3 = yb2.Y;
                                    } else {
                                        yb2Var3 = yb2Var;
                                    }
                                    yb2 yb2Var4 = yb2Var3;
                                    if ((i3 & 8192) != 0) {
                                        u08Var3 = ((h75) b33Var2.k(j75.b)).c;
                                        i31 &= -7169;
                                    } else {
                                        u08Var3 = u08Var;
                                    }
                                    u08 u08Var5 = u08Var3;
                                    if ((i3 & 16384) != 0) {
                                        rh9Var3 = ((h75) b33Var2.k(j75.b)).b;
                                        i31 &= -57345;
                                    } else {
                                        rh9Var3 = rh9Var;
                                    }
                                    boolean z12 = i20 == 0 ? z3 : false;
                                    if ((i3 & 65536) != 0) {
                                        i31 &= -3670017;
                                        rh9Var4 = rh9Var3;
                                        i21 = i4;
                                        p81Var13 = p81Var6;
                                        en5Var3 = en5Var2;
                                        p81Var14 = p81Var19;
                                        p81Var15 = p81Var18;
                                        defaultColorSpring = ColorKt.getDefaultColorSpring();
                                    } else {
                                        defaultColorSpring = hq2Var;
                                        rh9Var4 = rh9Var3;
                                        i21 = i4;
                                        p81Var13 = p81Var6;
                                        en5Var3 = en5Var2;
                                        p81Var14 = p81Var19;
                                        p81Var15 = p81Var18;
                                    }
                                    z8 = z12;
                                    m76Var3 = m76Var4;
                                    yb2Var2 = yb2Var4;
                                    i22 = i31;
                                    u08Var4 = u08Var5;
                                    p81 p81Var22 = p81Var7;
                                    p81Var16 = p81Var21;
                                    double d4 = d2;
                                    z9 = zW;
                                    p81Var17 = p81Var22;
                                    z10 = z11;
                                    d3 = d4;
                                } else {
                                    b33Var2.V();
                                    if ((i3 & 4) != 0) {
                                        i4 &= -897;
                                    }
                                    if ((i3 & 1024) != 0) {
                                        i19 &= -15;
                                    }
                                    int i32 = i19;
                                    if ((i3 & 4096) != 0) {
                                        i32 &= -897;
                                    }
                                    if ((i3 & 8192) != 0) {
                                        i32 &= -7169;
                                    }
                                    if ((i3 & 16384) != 0) {
                                        i32 &= -57345;
                                    }
                                    if ((i3 & 65536) != 0) {
                                        i32 &= -3670017;
                                    }
                                    double d5 = d2;
                                    z9 = z4;
                                    d3 = d5;
                                    z10 = z2;
                                    p81Var15 = p81Var;
                                    m91Var2 = m91Var;
                                    yb2Var2 = yb2Var;
                                    u08Var4 = u08Var;
                                    rh9Var4 = rh9Var;
                                    z8 = z3;
                                    defaultColorSpring = hq2Var;
                                    i21 = i4;
                                    p81Var13 = p81Var6;
                                    p81Var17 = p81Var7;
                                    p81Var14 = p81Var4;
                                    p81Var16 = p81Var5;
                                    i22 = i32;
                                    en5Var3 = en5Var2;
                                    m76Var3 = m76Var;
                                }
                                b33Var2.r();
                                en5 en5Var4 = en5Var3;
                                int i33 = i21 >> 3;
                                u08 u08Var6 = u08Var4;
                                int i34 = (i33 & 234881024) | (i21 & 14) | (i33 & 112) | (i33 & 896) | (i33 & 7168) | (i33 & 57344) | (i33 & 458752) | (i33 & 3670016) | (i33 & 29360128) | ((i22 << 27) & 1879048192);
                                int i35 = i22 >> 3;
                                rh9 rh9Var5 = rh9Var4;
                                boolean z13 = z8;
                                hq2 hq2Var3 = defaultColorSpring;
                                DynamicMaterialExpressiveTheme(DynamicMaterialThemeStateKt.m10rememberDynamicMaterialThemeStateCdFbwI(j, z9, z10, p81Var15, p81Var13, p81Var17, p81Var14, p81Var16, m76Var3, d3, m91Var2, yb2Var2, null, b33Var2, i34, i35 & 126, 4096), en5Var4, u08Var6, rh9Var5, z13, hq2Var3, v13Var, b33Var2, (i35 & 3670016) | (i21 & 112) | (i35 & 896) | (i35 & 7168) | (i35 & 57344) | (i35 & 458752), 0);
                                u08Var2 = u08Var6;
                                hq2Var2 = hq2Var3;
                                z6 = z13;
                                z5 = z10;
                                p81Var11 = p81Var13;
                                p81Var8 = p81Var14;
                                m76Var2 = m76Var3;
                                en5Var2 = en5Var4;
                                rh9Var2 = rh9Var5;
                                z7 = z9;
                                p81Var12 = p81Var15;
                                p81Var10 = p81Var17;
                                p81Var9 = p81Var16;
                                b33Var = b33Var2;
                            }
                            zb7VarU = b33Var.u();
                            if (zb7VarU == null) {
                                zb7VarU.d = new jb2(j, en5Var2, z7, z5, p81Var12, p81Var11, p81Var10, p81Var8, p81Var9, m76Var2, d3, m91Var2, yb2Var2, u08Var2, rh9Var2, z6, hq2Var2, v13Var, i, i2, i3);
                                return;
                            }
                            return;
                        }
                        i4 |= 805306368;
                        i13 = i12;
                        if ((i2 & 6) != 0) {
                        }
                        int i282 = i14;
                        i15 = i3 & 2048;
                        if (i15 == 0) {
                        }
                        int i292 = i17;
                        if ((i2 & 384) == 0) {
                        }
                        int i302 = i18;
                        if ((i2 & 3072) != 0) {
                        }
                        if ((i2 & 24576) == 0) {
                        }
                        i20 = i3 & 32768;
                        if (i20 == 0) {
                        }
                        if ((i2 & 1572864) == 0) {
                        }
                        if ((i2 & 12582912) == 0) {
                        }
                        if (b33Var2.S(i4 & 1, (i4 & 306783379) == 306783378 || (i19 & 4793491) != 4793490)) {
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
                    int i2822 = i14;
                    i15 = i3 & 2048;
                    if (i15 == 0) {
                    }
                    int i2922 = i17;
                    if ((i2 & 384) == 0) {
                    }
                    int i3022 = i18;
                    if ((i2 & 3072) != 0) {
                    }
                    if ((i2 & 24576) == 0) {
                    }
                    i20 = i3 & 32768;
                    if (i20 == 0) {
                    }
                    if ((i2 & 1572864) == 0) {
                    }
                    if ((i2 & 12582912) == 0) {
                    }
                    if (b33Var2.S(i4 & 1, (i4 & 306783379) == 306783378 || (i19 & 4793491) != 4793490)) {
                    }
                    zb7VarU = b33Var.u();
                    if (zb7VarU == null) {
                    }
                }
                i7 = i3 & 32;
                if (i7 == 0) {
                }
                i8 = i3 & 64;
                int i272 = 524288;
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
                int i28222 = i14;
                i15 = i3 & 2048;
                if (i15 == 0) {
                }
                int i29222 = i17;
                if ((i2 & 384) == 0) {
                }
                int i30222 = i18;
                if ((i2 & 3072) != 0) {
                }
                if ((i2 & 24576) == 0) {
                }
                i20 = i3 & 32768;
                if (i20 == 0) {
                }
                if ((i2 & 1572864) == 0) {
                }
                if ((i2 & 12582912) == 0) {
                }
                if (b33Var2.S(i4 & 1, (i4 & 306783379) == 306783378 || (i19 & 4793491) != 4793490)) {
                }
                zb7VarU = b33Var.u();
                if (zb7VarU == null) {
                }
            }
            i6 = i3 & 16;
            int i262 = 8192;
            if (i6 != 0) {
            }
            i7 = i3 & 32;
            if (i7 == 0) {
            }
            i8 = i3 & 64;
            int i2722 = 524288;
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
            int i282222 = i14;
            i15 = i3 & 2048;
            if (i15 == 0) {
            }
            int i292222 = i17;
            if ((i2 & 384) == 0) {
            }
            int i302222 = i18;
            if ((i2 & 3072) != 0) {
            }
            if ((i2 & 24576) == 0) {
            }
            i20 = i3 & 32768;
            if (i20 == 0) {
            }
            if ((i2 & 1572864) == 0) {
            }
            if ((i2 & 12582912) == 0) {
            }
            if (b33Var2.S(i4 & 1, (i4 & 306783379) == 306783378 || (i19 & 4793491) != 4793490)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
            }
        }
        en5Var2 = en5Var;
        int i242 = 256;
        if ((i & 384) != 0) {
        }
        i5 = i3 & 8;
        if (i5 == 0) {
        }
        i6 = i3 & 16;
        int i2622 = 8192;
        if (i6 != 0) {
        }
        i7 = i3 & 32;
        if (i7 == 0) {
        }
        i8 = i3 & 64;
        int i27222 = 524288;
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
        int i2822222 = i14;
        i15 = i3 & 2048;
        if (i15 == 0) {
        }
        int i2922222 = i17;
        if ((i2 & 384) == 0) {
        }
        int i3022222 = i18;
        if ((i2 & 3072) != 0) {
        }
        if ((i2 & 24576) == 0) {
        }
        i20 = i3 & 32768;
        if (i20 == 0) {
        }
        if ((i2 & 1572864) == 0) {
        }
        if ((i2 & 12582912) == 0) {
        }
        if (b33Var2.S(i4 & 1, (i4 & 306783379) == 306783378 || (i19 & 4793491) != 4793490)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }
}
