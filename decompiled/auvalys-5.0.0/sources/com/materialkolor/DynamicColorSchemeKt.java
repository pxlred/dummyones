package com.materialkolor;

import com.materialkolor.ktx.DynamicColorKt;
import com.materialkolor.ktx.DynamicSchemeKt;
import defpackage.aa1;
import defpackage.b33;
import defpackage.b91;
import defpackage.ba1;
import defpackage.f75;
import defpackage.fo0;
import defpackage.h11;
import defpackage.h13;
import defpackage.hb2;
import defpackage.ib2;
import defpackage.kf1;
import defpackage.l0;
import defpackage.lf1;
import defpackage.m76;
import defpackage.m91;
import defpackage.o91;
import defpackage.p81;
import defpackage.p91;
import defpackage.q91;
import defpackage.r91;
import defpackage.s91;
import defpackage.t91;
import defpackage.u91;
import defpackage.w91;
import defpackage.x91;
import defpackage.yb2;
import defpackage.z91;
import defpackage.zb2;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class DynamicColorSchemeKt {
    /* renamed from: dynamicColorScheme-N98v4SY, reason: not valid java name */
    public static final b91 m0dynamicColorSchemeN98v4SY(long j, boolean z, boolean z2, p81 p81Var, p81 p81Var2, p81 p81Var3, p81 p81Var4, p81 p81Var5, p81 p81Var6, m76 m76Var, double d, m91 m91Var, yb2 yb2Var, h13 h13Var) {
        m76Var.getClass();
        m91Var.getClass();
        yb2Var.getClass();
        return toColorScheme(DynamicSchemeKt.m37DynamicSchemedtSySfE(j, z, p81Var, p81Var2, p81Var3, p81Var4, p81Var5, p81Var6, m76Var, d, m91Var, yb2Var), z2, h13Var);
    }

    /* renamed from: dynamicColorScheme-N98v4SY$default, reason: not valid java name */
    public static b91 m1dynamicColorSchemeN98v4SY$default(long j, boolean z, boolean z2, p81 p81Var, p81 p81Var2, p81 p81Var3, p81 p81Var4, p81 p81Var5, p81 p81Var6, m76 m76Var, double d, m91 m91Var, yb2 yb2Var, h13 h13Var, int i, Object obj) {
        m91 m91Var2;
        yb2 yb2Var2;
        h13 h13Var2;
        long j2;
        boolean z3;
        boolean z4 = (i & 4) != 0 ? false : z2;
        p81 p81Var7 = (i & 8) != 0 ? null : p81Var;
        p81 p81Var8 = (i & 16) != 0 ? null : p81Var2;
        p81 p81Var9 = (i & 32) != 0 ? null : p81Var3;
        p81 p81Var10 = (i & 64) != 0 ? null : p81Var4;
        p81 p81Var11 = (i & 128) != 0 ? null : p81Var5;
        p81 p81Var12 = (i & 256) != 0 ? null : p81Var6;
        m76 m76Var2 = (i & 512) != 0 ? m76.X : m76Var;
        double d2 = (i & 1024) != 0 ? 0.0d : d;
        if ((i & 2048) != 0) {
            m91.X.getClass();
            m91Var2 = m91.Y;
        } else {
            m91Var2 = m91Var;
        }
        if ((i & 4096) != 0) {
            yb2.X.getClass();
            yb2Var2 = yb2.Y;
        } else {
            yb2Var2 = yb2Var;
        }
        if ((i & 8192) != 0) {
            h13Var2 = null;
            z3 = z;
            j2 = j;
        } else {
            h13Var2 = h13Var;
            j2 = j;
            z3 = z;
        }
        return m0dynamicColorSchemeN98v4SY(j2, z3, z4, p81Var7, p81Var8, p81Var9, p81Var10, p81Var11, p81Var12, m76Var2, d2, m91Var2, yb2Var2, h13Var2);
    }

    /* renamed from: dynamicColorScheme-onzyBm0, reason: not valid java name */
    public static final b91 m2dynamicColorSchemeonzyBm0(long j, boolean z, boolean z2, p81 p81Var, p81 p81Var2, p81 p81Var3, p81 p81Var4, p81 p81Var5, m76 m76Var, double d, m91 m91Var, yb2 yb2Var, h13 h13Var) {
        m76Var.getClass();
        m91Var.getClass();
        yb2Var.getClass();
        return m0dynamicColorSchemeN98v4SY(j, z, z2, new p81(j), p81Var, p81Var2, p81Var3, p81Var4, p81Var5, m76Var, d, m91Var, yb2Var, h13Var);
    }

    /* renamed from: dynamicColorScheme-onzyBm0$default, reason: not valid java name */
    public static b91 m3dynamicColorSchemeonzyBm0$default(long j, boolean z, boolean z2, p81 p81Var, p81 p81Var2, p81 p81Var3, p81 p81Var4, p81 p81Var5, m76 m76Var, double d, m91 m91Var, yb2 yb2Var, h13 h13Var, int i, Object obj) {
        m91 m91Var2;
        yb2 yb2Var2;
        h13 h13Var2;
        long j2;
        boolean z3;
        boolean z4 = (i & 4) != 0 ? false : z2;
        p81 p81Var6 = (i & 8) != 0 ? null : p81Var;
        p81 p81Var7 = (i & 16) != 0 ? null : p81Var2;
        p81 p81Var8 = (i & 32) != 0 ? null : p81Var3;
        p81 p81Var9 = (i & 64) != 0 ? null : p81Var4;
        p81 p81Var10 = (i & 128) != 0 ? null : p81Var5;
        m76 m76Var2 = (i & 256) != 0 ? m76.X : m76Var;
        double d2 = (i & 512) != 0 ? 0.0d : d;
        if ((i & 1024) != 0) {
            m91.X.getClass();
            m91Var2 = m91.Y;
        } else {
            m91Var2 = m91Var;
        }
        if ((i & 2048) != 0) {
            yb2.X.getClass();
            yb2Var2 = yb2.Y;
        } else {
            yb2Var2 = yb2Var;
        }
        if ((i & 4096) != 0) {
            h13Var2 = null;
            z3 = z;
            j2 = j;
        } else {
            h13Var2 = h13Var;
            j2 = j;
            z3 = z;
        }
        return m2dynamicColorSchemeonzyBm0(j2, z3, z4, p81Var6, p81Var7, p81Var8, p81Var9, p81Var10, m76Var2, d2, m91Var2, yb2Var2, h13Var2);
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008d A[PHI: r21
      0x008d: PHI (r21v9 p81) = (r21v2 p81), (r21v10 p81) binds: [B:53:0x008b, B:49:0x0081] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b3 A[PHI: r5 r24
      0x00b3: PHI (r5v7 boolean) = (r5v5 boolean), (r5v8 boolean) binds: [B:64:0x00b1, B:61:0x00a6] A[DONT_GENERATE, DONT_INLINE]
      0x00b3: PHI (r24v5 boolean) = (r24v1 boolean), (r24v6 boolean) binds: [B:64:0x00b1, B:61:0x00a6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00fb A[PHI: r21
      0x00fb: PHI (r21v7 p81) = (r21v4 p81), (r21v8 p81) binds: [B:83:0x00f9, B:80:0x00ee] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0133  */
    /* renamed from: rememberDynamicColorScheme-CdFb-wI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final b91 m4rememberDynamicColorSchemeCdFbwI(long j, boolean z, boolean z2, p81 p81Var, p81 p81Var2, p81 p81Var3, p81 p81Var4, p81 p81Var5, m76 m76Var, double d, m91 m91Var, yb2 yb2Var, h13 h13Var, lf1 lf1Var, int i, int i2, int i3) {
        m91 m91Var2;
        yb2 yb2Var2;
        p81 p81Var6;
        boolean z3;
        boolean z4;
        boolean z5;
        p81 p81Var7;
        p81 p81Var8;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        b33 b33Var;
        Object objP;
        boolean z10 = (i3 & 4) != 0 ? false : z2;
        p81 p81Var9 = (i3 & 8) != 0 ? null : p81Var;
        p81 p81Var10 = (i3 & 16) != 0 ? null : p81Var2;
        p81 p81Var11 = (i3 & 32) != 0 ? null : p81Var3;
        p81 p81Var12 = (i3 & 64) != 0 ? null : p81Var4;
        p81 p81Var13 = (i3 & 128) != 0 ? null : p81Var5;
        m76 m76Var2 = (i3 & 256) != 0 ? m76.X : m76Var;
        double d2 = (i3 & 512) != 0 ? 0.0d : d;
        if ((i3 & 1024) != 0) {
            m91.X.getClass();
            m91Var2 = m91.Y;
        } else {
            m91Var2 = m91Var;
        }
        if ((i3 & 2048) != 0) {
            yb2.X.getClass();
            yb2Var2 = yb2.Y;
        } else {
            yb2Var2 = yb2Var;
        }
        h13 h13Var2 = (i3 & 4096) == 0 ? h13Var : null;
        if (((i & 14) ^ 6) > 4) {
            p81Var6 = p81Var9;
            if (((b33) lf1Var).f(j)) {
                z3 = true;
            }
            if (((i & 112) ^ 48) <= 32) {
                z4 = z;
                if (((b33) lf1Var).h(z4)) {
                    z5 = z3;
                }
                boolean z11 = z5 | z | ((((i & 896) ^ 384) > 256 && ((b33) lf1Var).h(z10)) || (i & 384) == 256);
                boolean z12 = z10;
                if (((i & 7168) ^ 3072) > 2048) {
                    p81Var7 = p81Var6;
                    if (((b33) lf1Var).g(p81Var7)) {
                        p81Var8 = p81Var7;
                    }
                    boolean z13 = z | z11 | ((((57344 & i) ^ 24576) <= 16384 && ((b33) lf1Var).g(p81Var10)) || (i & 24576) == 16384) | ((((458752 & i) ^ 196608) <= 131072 && ((b33) lf1Var).g(p81Var11)) || (i & 196608) == 131072) | ((((3670016 & i) ^ 1572864) <= 1048576 && ((b33) lf1Var).g(p81Var12)) || (i & 1572864) == 1048576) | ((((29360128 & i) ^ 12582912) <= 8388608 && ((b33) lf1Var).g(p81Var13)) || (i & 12582912) == 8388608);
                    if (((234881024 & i) ^ 100663296) <= 67108864) {
                        if (!((b33) lf1Var).e(m76Var2.ordinal())) {
                            z6 = (i & 100663296) == 67108864;
                        }
                    }
                    boolean z14 = ((((1879048192 & i) ^ 805306368) <= 536870912 && ((b33) lf1Var).c(d2)) || (i & 805306368) == 536870912) | z13 | z6 | ((((i2 & 896) ^ 384) <= 256 && ((b33) lf1Var).g(h13Var2)) || (i2 & 384) == 256);
                    if (((i2 & 14) ^ 6) <= 4) {
                        if (!((b33) lf1Var).e(m91Var2.ordinal())) {
                            z7 = (i2 & 6) == 4;
                        }
                    }
                    boolean z15 = z14 | z7;
                    if (((i2 & 112) ^ 48) <= 32) {
                        if (!((b33) lf1Var).e(yb2Var2.ordinal())) {
                            z8 = (i2 & 48) == 32;
                        }
                    }
                    z9 = z15 | z8;
                    b33Var = (b33) lf1Var;
                    objP = b33Var.P();
                    if (!z9 || objP == kf1.a) {
                        objP = m2dynamicColorSchemeonzyBm0(j, z4, z12, p81Var8, p81Var10, p81Var11, p81Var12, p81Var13, m76Var2, d2, m91Var2, yb2Var2, h13Var2);
                        b33Var.k0(objP);
                    }
                    return (b91) objP;
                }
                p81Var7 = p81Var6;
                p81Var8 = p81Var7;
                boolean z16 = (i & 3072) == 2048;
                boolean z132 = z16 | z11 | ((((57344 & i) ^ 24576) <= 16384 && ((b33) lf1Var).g(p81Var10)) || (i & 24576) == 16384) | ((((458752 & i) ^ 196608) <= 131072 && ((b33) lf1Var).g(p81Var11)) || (i & 196608) == 131072) | ((((3670016 & i) ^ 1572864) <= 1048576 && ((b33) lf1Var).g(p81Var12)) || (i & 1572864) == 1048576) | ((((29360128 & i) ^ 12582912) <= 8388608 && ((b33) lf1Var).g(p81Var13)) || (i & 12582912) == 8388608);
                if (((234881024 & i) ^ 100663296) <= 67108864) {
                }
                boolean z142 = ((((1879048192 & i) ^ 805306368) <= 536870912 && ((b33) lf1Var).c(d2)) || (i & 805306368) == 536870912) | z132 | z6 | ((((i2 & 896) ^ 384) <= 256 && ((b33) lf1Var).g(h13Var2)) || (i2 & 384) == 256);
                if (((i2 & 14) ^ 6) <= 4) {
                }
                boolean z152 = z142 | z7;
                if (((i2 & 112) ^ 48) <= 32) {
                }
                z9 = z152 | z8;
                b33Var = (b33) lf1Var;
                objP = b33Var.P();
                if (!z9) {
                    objP = m2dynamicColorSchemeonzyBm0(j, z4, z12, p81Var8, p81Var10, p81Var11, p81Var12, p81Var13, m76Var2, d2, m91Var2, yb2Var2, h13Var2);
                    b33Var.k0(objP);
                }
                return (b91) objP;
            }
            z4 = z;
            z5 = z3;
            boolean z17 = (i & 48) != 32;
            boolean z112 = z5 | z17 | ((((i & 896) ^ 384) > 256 && ((b33) lf1Var).h(z10)) || (i & 384) == 256);
            boolean z122 = z10;
            if (((i & 7168) ^ 3072) > 2048) {
            }
            p81Var8 = p81Var7;
            if ((i & 3072) == 2048) {
            }
            boolean z1322 = z16 | z112 | ((((57344 & i) ^ 24576) <= 16384 && ((b33) lf1Var).g(p81Var10)) || (i & 24576) == 16384) | ((((458752 & i) ^ 196608) <= 131072 && ((b33) lf1Var).g(p81Var11)) || (i & 196608) == 131072) | ((((3670016 & i) ^ 1572864) <= 1048576 && ((b33) lf1Var).g(p81Var12)) || (i & 1572864) == 1048576) | ((((29360128 & i) ^ 12582912) <= 8388608 && ((b33) lf1Var).g(p81Var13)) || (i & 12582912) == 8388608);
            if (((234881024 & i) ^ 100663296) <= 67108864) {
            }
            boolean z1422 = ((((1879048192 & i) ^ 805306368) <= 536870912 && ((b33) lf1Var).c(d2)) || (i & 805306368) == 536870912) | z1322 | z6 | ((((i2 & 896) ^ 384) <= 256 && ((b33) lf1Var).g(h13Var2)) || (i2 & 384) == 256);
            if (((i2 & 14) ^ 6) <= 4) {
            }
            boolean z1522 = z1422 | z7;
            if (((i2 & 112) ^ 48) <= 32) {
            }
            z9 = z1522 | z8;
            b33Var = (b33) lf1Var;
            objP = b33Var.P();
            if (!z9) {
            }
            return (b91) objP;
        }
        p81Var6 = p81Var9;
        if ((i & 6) != 4) {
            z3 = false;
        }
        if (((i & 112) ^ 48) <= 32) {
        }
        z5 = z3;
        if ((i & 48) != 32) {
        }
        boolean z1122 = z5 | z17 | ((((i & 896) ^ 384) > 256 && ((b33) lf1Var).h(z10)) || (i & 384) == 256);
        boolean z1222 = z10;
        if (((i & 7168) ^ 3072) > 2048) {
        }
        p81Var8 = p81Var7;
        if ((i & 3072) == 2048) {
        }
        boolean z13222 = z16 | z1122 | ((((57344 & i) ^ 24576) <= 16384 && ((b33) lf1Var).g(p81Var10)) || (i & 24576) == 16384) | ((((458752 & i) ^ 196608) <= 131072 && ((b33) lf1Var).g(p81Var11)) || (i & 196608) == 131072) | ((((3670016 & i) ^ 1572864) <= 1048576 && ((b33) lf1Var).g(p81Var12)) || (i & 1572864) == 1048576) | ((((29360128 & i) ^ 12582912) <= 8388608 && ((b33) lf1Var).g(p81Var13)) || (i & 12582912) == 8388608);
        if (((234881024 & i) ^ 100663296) <= 67108864) {
        }
        boolean z14222 = ((((1879048192 & i) ^ 805306368) <= 536870912 && ((b33) lf1Var).c(d2)) || (i & 805306368) == 536870912) | z13222 | z6 | ((((i2 & 896) ^ 384) <= 256 && ((b33) lf1Var).g(h13Var2)) || (i2 & 384) == 256);
        if (((i2 & 14) ^ 6) <= 4) {
        }
        boolean z15222 = z14222 | z7;
        if (((i2 & 112) ^ 48) <= 32) {
        }
        z9 = z15222 | z8;
        b33Var = (b33) lf1Var;
        objP = b33Var.P();
        if (!z9) {
        }
        return (b91) objP;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0097 A[PHI: r22
      0x0097: PHI (r22v8 p81) = (r22v2 p81), (r22v9 p81) binds: [B:57:0x0095, B:53:0x008b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bd A[PHI: r5 r25
      0x00bd: PHI (r5v7 boolean) = (r5v5 boolean), (r5v8 boolean) binds: [B:68:0x00bb, B:65:0x00b0] A[DONT_GENERATE, DONT_INLINE]
      0x00bd: PHI (r25v5 boolean) = (r25v1 boolean), (r25v6 boolean) binds: [B:68:0x00bb, B:65:0x00b0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0105 A[PHI: r22
      0x0105: PHI (r22v6 p81) = (r22v4 p81), (r22v7 p81) binds: [B:87:0x0103, B:84:0x00f8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011e  */
    /* renamed from: rememberDynamicColorScheme-UQznLDA, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final b91 m5rememberDynamicColorSchemeUQznLDA(long j, boolean z, boolean z2, p81 p81Var, p81 p81Var2, p81 p81Var3, p81 p81Var4, p81 p81Var5, p81 p81Var6, m76 m76Var, double d, m91 m91Var, yb2 yb2Var, h13 h13Var, lf1 lf1Var, int i, int i2, int i3) {
        m91 m91Var2;
        yb2 yb2Var2;
        p81 p81Var7;
        boolean z3;
        boolean z4;
        boolean z5;
        p81 p81Var8;
        p81 p81Var9;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        b33 b33Var;
        Object objP;
        boolean z10 = (i3 & 4) != 0 ? false : z2;
        p81 p81Var10 = (i3 & 8) != 0 ? null : p81Var;
        p81 p81Var11 = (i3 & 16) != 0 ? null : p81Var2;
        p81 p81Var12 = (i3 & 32) != 0 ? null : p81Var3;
        p81 p81Var13 = (i3 & 64) != 0 ? null : p81Var4;
        p81 p81Var14 = (i3 & 128) != 0 ? null : p81Var5;
        p81 p81Var15 = (i3 & 256) != 0 ? null : p81Var6;
        m76 m76Var2 = (i3 & 512) != 0 ? m76.X : m76Var;
        double d2 = (i3 & 1024) != 0 ? 0.0d : d;
        if ((i3 & 2048) != 0) {
            m91.X.getClass();
            m91Var2 = m91.Y;
        } else {
            m91Var2 = m91Var;
        }
        if ((i3 & 4096) != 0) {
            yb2.X.getClass();
            yb2Var2 = yb2.Y;
        } else {
            yb2Var2 = yb2Var;
        }
        h13 h13Var2 = (i3 & 8192) == 0 ? h13Var : null;
        yb2 yb2Var3 = yb2Var2;
        if (((i & 14) ^ 6) > 4) {
            p81Var7 = p81Var10;
            if (((b33) lf1Var).f(j)) {
                z3 = true;
            }
            if (((i & 112) ^ 48) <= 32) {
                z4 = z;
                if (((b33) lf1Var).h(z4)) {
                    z5 = z3;
                }
                boolean z11 = z5 | z | ((((i & 896) ^ 384) > 256 && ((b33) lf1Var).h(z10)) || (i & 384) == 256);
                boolean z12 = z10;
                if (((i & 7168) ^ 3072) > 2048) {
                    p81Var8 = p81Var7;
                    if (((b33) lf1Var).g(p81Var8)) {
                        p81Var9 = p81Var8;
                    }
                    boolean z13 = z | z11 | ((((57344 & i) ^ 24576) <= 16384 && ((b33) lf1Var).g(p81Var11)) || (i & 24576) == 16384) | ((((458752 & i) ^ 196608) <= 131072 && ((b33) lf1Var).g(p81Var12)) || (i & 196608) == 131072) | ((((3670016 & i) ^ 1572864) <= 1048576 && ((b33) lf1Var).g(p81Var13)) || (i & 1572864) == 1048576) | ((((29360128 & i) ^ 12582912) <= 8388608 && ((b33) lf1Var).g(p81Var14)) || (i & 12582912) == 8388608) | ((((234881024 & i) ^ 100663296) <= 67108864 && ((b33) lf1Var).g(p81Var15)) || (i & 100663296) == 67108864);
                    if (((1879048192 & i) ^ 805306368) <= 536870912) {
                        if (!((b33) lf1Var).e(m76Var2.ordinal())) {
                            z6 = (i & 805306368) == 536870912;
                        }
                    }
                    boolean z14 = z6 | z13 | ((((i2 & 14) ^ 6) <= 4 && ((b33) lf1Var).c(d2)) || (i2 & 6) == 4);
                    if (((i2 & 112) ^ 48) <= 32) {
                        if (!((b33) lf1Var).e(m91Var2.ordinal())) {
                            z7 = (i2 & 48) == 32;
                        }
                    }
                    boolean z15 = z14 | z7;
                    if (((i2 & 896) ^ 384) <= 256) {
                        if (!((b33) lf1Var).e(yb2Var3.ordinal())) {
                            z8 = (i2 & 384) == 256;
                        }
                    }
                    z9 = z15 | z8 | ((((i2 & 7168) ^ 3072) <= 2048 && ((b33) lf1Var).g(h13Var2)) || (i2 & 3072) == 2048);
                    b33Var = (b33) lf1Var;
                    objP = b33Var.P();
                    if (!z9 || objP == kf1.a) {
                        objP = m0dynamicColorSchemeN98v4SY(j, z4, z12, p81Var9, p81Var11, p81Var12, p81Var13, p81Var14, p81Var15, m76Var2, d2, m91Var2, yb2Var3, h13Var2);
                        b33Var.k0(objP);
                    }
                    return (b91) objP;
                }
                p81Var8 = p81Var7;
                p81Var9 = p81Var8;
                boolean z16 = (i & 3072) == 2048;
                boolean z132 = z16 | z11 | ((((57344 & i) ^ 24576) <= 16384 && ((b33) lf1Var).g(p81Var11)) || (i & 24576) == 16384) | ((((458752 & i) ^ 196608) <= 131072 && ((b33) lf1Var).g(p81Var12)) || (i & 196608) == 131072) | ((((3670016 & i) ^ 1572864) <= 1048576 && ((b33) lf1Var).g(p81Var13)) || (i & 1572864) == 1048576) | ((((29360128 & i) ^ 12582912) <= 8388608 && ((b33) lf1Var).g(p81Var14)) || (i & 12582912) == 8388608) | ((((234881024 & i) ^ 100663296) <= 67108864 && ((b33) lf1Var).g(p81Var15)) || (i & 100663296) == 67108864);
                if (((1879048192 & i) ^ 805306368) <= 536870912) {
                }
                boolean z142 = z6 | z132 | ((((i2 & 14) ^ 6) <= 4 && ((b33) lf1Var).c(d2)) || (i2 & 6) == 4);
                if (((i2 & 112) ^ 48) <= 32) {
                }
                boolean z152 = z142 | z7;
                if (((i2 & 896) ^ 384) <= 256) {
                }
                z9 = z152 | z8 | ((((i2 & 7168) ^ 3072) <= 2048 && ((b33) lf1Var).g(h13Var2)) || (i2 & 3072) == 2048);
                b33Var = (b33) lf1Var;
                objP = b33Var.P();
                if (!z9) {
                    objP = m0dynamicColorSchemeN98v4SY(j, z4, z12, p81Var9, p81Var11, p81Var12, p81Var13, p81Var14, p81Var15, m76Var2, d2, m91Var2, yb2Var3, h13Var2);
                    b33Var.k0(objP);
                }
                return (b91) objP;
            }
            z4 = z;
            z5 = z3;
            boolean z17 = (i & 48) != 32;
            boolean z112 = z5 | z17 | ((((i & 896) ^ 384) > 256 && ((b33) lf1Var).h(z10)) || (i & 384) == 256);
            boolean z122 = z10;
            if (((i & 7168) ^ 3072) > 2048) {
            }
            p81Var9 = p81Var8;
            if ((i & 3072) == 2048) {
            }
            boolean z1322 = z16 | z112 | ((((57344 & i) ^ 24576) <= 16384 && ((b33) lf1Var).g(p81Var11)) || (i & 24576) == 16384) | ((((458752 & i) ^ 196608) <= 131072 && ((b33) lf1Var).g(p81Var12)) || (i & 196608) == 131072) | ((((3670016 & i) ^ 1572864) <= 1048576 && ((b33) lf1Var).g(p81Var13)) || (i & 1572864) == 1048576) | ((((29360128 & i) ^ 12582912) <= 8388608 && ((b33) lf1Var).g(p81Var14)) || (i & 12582912) == 8388608) | ((((234881024 & i) ^ 100663296) <= 67108864 && ((b33) lf1Var).g(p81Var15)) || (i & 100663296) == 67108864);
            if (((1879048192 & i) ^ 805306368) <= 536870912) {
            }
            boolean z1422 = z6 | z1322 | ((((i2 & 14) ^ 6) <= 4 && ((b33) lf1Var).c(d2)) || (i2 & 6) == 4);
            if (((i2 & 112) ^ 48) <= 32) {
            }
            boolean z1522 = z1422 | z7;
            if (((i2 & 896) ^ 384) <= 256) {
            }
            z9 = z1522 | z8 | ((((i2 & 7168) ^ 3072) <= 2048 && ((b33) lf1Var).g(h13Var2)) || (i2 & 3072) == 2048);
            b33Var = (b33) lf1Var;
            objP = b33Var.P();
            if (!z9) {
            }
            return (b91) objP;
        }
        p81Var7 = p81Var10;
        if ((i & 6) != 4) {
            z3 = false;
        }
        if (((i & 112) ^ 48) <= 32) {
        }
        z5 = z3;
        if ((i & 48) != 32) {
        }
        boolean z1122 = z5 | z17 | ((((i & 896) ^ 384) > 256 && ((b33) lf1Var).h(z10)) || (i & 384) == 256);
        boolean z1222 = z10;
        if (((i & 7168) ^ 3072) > 2048) {
        }
        p81Var9 = p81Var8;
        if ((i & 3072) == 2048) {
        }
        boolean z13222 = z16 | z1122 | ((((57344 & i) ^ 24576) <= 16384 && ((b33) lf1Var).g(p81Var11)) || (i & 24576) == 16384) | ((((458752 & i) ^ 196608) <= 131072 && ((b33) lf1Var).g(p81Var12)) || (i & 196608) == 131072) | ((((3670016 & i) ^ 1572864) <= 1048576 && ((b33) lf1Var).g(p81Var13)) || (i & 1572864) == 1048576) | ((((29360128 & i) ^ 12582912) <= 8388608 && ((b33) lf1Var).g(p81Var14)) || (i & 12582912) == 8388608) | ((((234881024 & i) ^ 100663296) <= 67108864 && ((b33) lf1Var).g(p81Var15)) || (i & 100663296) == 67108864);
        if (((1879048192 & i) ^ 805306368) <= 536870912) {
        }
        boolean z14222 = z6 | z13222 | ((((i2 & 14) ^ 6) <= 4 && ((b33) lf1Var).c(d2)) || (i2 & 6) == 4);
        if (((i2 & 112) ^ 48) <= 32) {
        }
        boolean z15222 = z14222 | z7;
        if (((i2 & 896) ^ 384) <= 256) {
        }
        z9 = z15222 | z8 | ((((i2 & 7168) ^ 3072) <= 2048 && ((b33) lf1Var).g(h13Var2)) || (i2 & 3072) == 2048);
        b33Var = (b33) lf1Var;
        objP = b33Var.P();
        if (!z9) {
        }
        return (b91) objP;
    }

    public static final b91 toColorScheme(zb2 zb2Var, boolean z, h13 h13Var) {
        long jG;
        b91 b91Var;
        zb2Var.getClass();
        boolean z2 = zb2Var.c;
        ba1 ba1Var = f75.a;
        long color = (z && z2) ? -72057594037927936L : DynamicColorKt.getColor(ba1Var.a(), zb2Var);
        long color2 = DynamicColorKt.getColor(ba1Var.b(), zb2Var);
        long color3 = DynamicColorKt.getColor(ba1Var.c(), zb2Var);
        hb2 hb2Var = new hb2();
        hb2Var.b = "inverse_on_surface";
        byte b = 12;
        hb2Var.c = new x91(b);
        hb2Var.f = new x91((byte) 13);
        byte b2 = 14;
        hb2Var.h = new x91(b2);
        ib2 ib2VarA = hb2Var.a();
        hb2 hb2Var2 = new hb2();
        hb2Var2.b = "inverse_on_surface";
        byte b3 = 6;
        hb2Var2.c = new r91(b3);
        hb2Var2.d = new r91((byte) 7);
        byte b4 = 8;
        hb2Var2.f = new r91(b4);
        byte b5 = 9;
        hb2Var2.h = new r91(b5);
        long jG2 = fo0.g(hb2Var2, ib2VarA, zb2Var);
        hb2 hb2Var3 = new hb2();
        hb2Var3.b = "inverse_primary";
        byte b6 = 1;
        hb2Var3.c = new x91(b6);
        hb2Var3.d = new x91((byte) 2);
        hb2Var3.f = new x91((byte) 3);
        hb2Var3.h = new x91((byte) 4);
        ib2 ib2VarA2 = hb2Var3.a();
        hb2 hb2Var4 = new hb2();
        hb2Var4.b = "inverse_primary";
        hb2Var4.c = new s91((byte) 5);
        hb2Var4.d = new s91(b3);
        hb2Var4.f = new s91((byte) 7);
        hb2Var4.h = new s91(b4);
        long jG3 = fo0.g(hb2Var4, ib2VarA2, zb2Var);
        long color4 = DynamicColorKt.getColor(ba1Var.m(), zb2Var);
        byte b7 = 27;
        byte b8 = 26;
        byte b9 = 25;
        byte b10 = 28;
        if (z && z2) {
            jG = -4294967296L;
        } else {
            hb2 hb2VarB = ba1Var.D().b();
            hb2VarB.b = "on_background";
            hb2VarB.d = new u91(b);
            ib2 ib2VarA3 = hb2VarB.a();
            hb2 hb2Var5 = new hb2();
            hb2Var5.b = "on_background";
            hb2Var5.c = new q91(b9);
            hb2Var5.d = new q91(b8);
            hb2Var5.f = new q91(b7);
            hb2Var5.h = new q91(b10);
            jG = fo0.g(hb2Var5, ib2VarA3, zb2Var);
        }
        hb2 hb2Var6 = new hb2();
        hb2Var6.b = "on_error";
        hb2Var6.c = new u91((byte) 21);
        byte b11 = 22;
        hb2Var6.f = new u91(b11);
        byte b12 = 23;
        hb2Var6.h = new u91(b12);
        ib2 ib2VarA4 = hb2Var6.a();
        hb2 hb2Var7 = new hb2();
        hb2Var7.b = "on_error";
        hb2Var7.c = new q91(b2);
        hb2Var7.d = new q91((byte) 15);
        hb2Var7.f = new q91((byte) 16);
        byte b13 = 17;
        hb2Var7.h = new q91(b13);
        long jG4 = fo0.g(hb2Var7, ib2VarA4, zb2Var);
        hb2 hb2Var8 = new hb2();
        hb2Var8.b = "on_error_container";
        hb2Var8.c = new z91(b11);
        hb2Var8.f = new z91(b12);
        hb2Var8.h = new z91((byte) 24);
        ib2 ib2VarA5 = hb2Var8.a();
        hb2 hb2Var9 = new hb2();
        hb2Var9.b = "on_error_container";
        hb2Var9.c = new o91(b10);
        hb2Var9.d = new o91((byte) 29);
        byte b14 = 0;
        hb2Var9.f = new p91(b14);
        hb2Var9.h = new p91(b6);
        long jG5 = fo0.g(hb2Var9, ib2VarA5, zb2Var);
        hb2 hb2Var10 = new hb2();
        hb2Var10.b = "on_primary";
        hb2Var10.c = new u91(b4);
        hb2Var10.f = new u91(b5);
        hb2Var10.h = new u91((byte) 10);
        ib2 ib2VarA6 = hb2Var10.a();
        hb2 hb2Var11 = new hb2();
        hb2Var11.b = "on_primary";
        hb2Var11.c = new r91(b2);
        hb2Var11.d = new r91((byte) 15);
        hb2Var11.f = new r91((byte) 16);
        hb2Var11.h = new r91(b13);
        long jG6 = fo0.g(hb2Var11, ib2VarA6, zb2Var);
        hb2 hb2Var12 = new hb2();
        hb2Var12.b = "on_primary_container";
        hb2Var12.c = new s91(b8);
        hb2Var12.f = new s91((byte) 27);
        hb2Var12.h = new s91(b10);
        ib2 ib2VarA7 = hb2Var12.a();
        hb2 hb2Var13 = new hb2();
        hb2Var13.b = "on_primary_container";
        hb2Var13.c = new r91(b14);
        hb2Var13.d = new r91(b6);
        hb2Var13.f = new r91((byte) 2);
        hb2Var13.h = new r91((byte) 3);
        long jG7 = fo0.g(hb2Var13, ib2VarA7, zb2Var);
        hb2 hb2Var14 = new hb2();
        hb2Var14.b = "on_secondary";
        hb2Var14.c = new u91((byte) 25);
        hb2Var14.f = new w91((byte) 6);
        hb2Var14.h = new w91(b2);
        ib2 ib2VarA8 = hb2Var14.a();
        hb2 hb2Var15 = new hb2();
        hb2Var15.b = "on_secondary";
        hb2Var15.c = new s91(b5);
        hb2Var15.d = new s91((byte) 11);
        hb2Var15.f = new s91((byte) 12);
        hb2Var15.h = new s91((byte) 13);
        long jG8 = fo0.g(hb2Var15, ib2VarA8, zb2Var);
        hb2 hb2Var16 = new hb2();
        hb2Var16.b = "on_secondary_container";
        hb2Var16.c = new x91((byte) 15);
        hb2Var16.f = new x91((byte) 16);
        hb2Var16.h = new x91(b13);
        ib2 ib2VarA9 = hb2Var16.a();
        hb2 hb2Var17 = new hb2();
        hb2Var17.b = "on_secondary_container";
        hb2Var17.c = new s91(b6);
        hb2Var17.d = new s91((byte) 2);
        hb2Var17.f = new s91((byte) 3);
        hb2Var17.h = new s91((byte) 4);
        long jG9 = fo0.g(hb2Var17, ib2VarA9, zb2Var);
        long color5 = (z && z2) ? -4294967296L : DynamicColorKt.getColor(ba1Var.D(), zb2Var);
        hb2 hb2Var18 = new hb2();
        hb2Var18.b = "on_surface_variant";
        hb2Var18.c = new u91((byte) 3);
        hb2Var18.e = new u91((byte) 4);
        hb2Var18.f = new u91((byte) 5);
        hb2Var18.h = new u91((byte) 6);
        ib2 ib2VarA10 = hb2Var18.a();
        hb2 hb2Var19 = new hb2();
        hb2Var19.b = "on_surface_variant";
        hb2Var19.c = new p91(b2);
        hb2Var19.d = new p91((byte) 15);
        byte b15 = 23;
        hb2Var19.f = new l0(1, ba1Var, t91.class, "highestSurface", "highestSurface(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/dynamiccolor/DynamicColor;", 0, (byte) 13);
        hb2Var19.h = new p91((byte) 16);
        long jG10 = fo0.g(hb2Var19, ib2VarA10, zb2Var);
        hb2 hb2Var20 = new hb2();
        hb2Var20.b = "on_tertiary";
        hb2Var20.c = new s91(b15);
        hb2Var20.f = new s91((byte) 24);
        hb2Var20.h = new s91((byte) 25);
        ib2 ib2VarA11 = hb2Var20.a();
        hb2 hb2Var21 = new hb2();
        hb2Var21.b = "on_tertiary";
        hb2Var21.c = new p91((byte) 10);
        hb2Var21.d = new p91((byte) 11);
        hb2Var21.f = new p91((byte) 12);
        hb2Var21.h = new p91((byte) 13);
        long jG11 = fo0.g(hb2Var21, ib2VarA11, zb2Var);
        hb2 hb2Var22 = new hb2();
        hb2Var22.b = "on_tertiary_container";
        hb2Var22.c = new x91((byte) 21);
        hb2Var22.f = new x91((byte) 22);
        hb2Var22.h = new x91(b15);
        ib2 ib2VarA12 = hb2Var22.a();
        hb2 hb2Var23 = new hb2();
        hb2Var23.b = "on_tertiary_container";
        hb2Var23.c = new o91((byte) 24);
        hb2Var23.d = new o91((byte) 25);
        hb2Var23.f = new o91((byte) 26);
        hb2Var23.h = new o91((byte) 27);
        long jG12 = fo0.g(hb2Var23, ib2VarA12, zb2Var);
        hb2 hb2Var24 = new hb2();
        hb2Var24.b = "outline";
        hb2Var24.c = new z91((byte) 29);
        hb2Var24.e = new aa1((byte) 0);
        hb2Var24.f = new aa1((byte) 1);
        hb2Var24.h = new aa1((byte) 2);
        ib2 ib2VarA13 = hb2Var24.a();
        hb2 hb2Var25 = new hb2();
        hb2Var25.b = "outline";
        hb2Var25.c = new r91((byte) 21);
        hb2Var25.d = new r91((byte) 22);
        hb2Var25.f = new l0(1, ba1Var, t91.class, "highestSurface", "highestSurface(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/dynamiccolor/DynamicColor;", 0, (byte) 14);
        hb2Var25.h = new r91(b15);
        long jG13 = fo0.g(hb2Var25, ib2VarA13, zb2Var);
        hb2 hb2Var26 = new hb2();
        hb2Var26.b = "outline_variant";
        hb2Var26.c = new u91((byte) 24);
        hb2Var26.e = new u91((byte) 26);
        byte b16 = 27;
        hb2Var26.f = new u91(b16);
        byte b17 = 28;
        hb2Var26.h = new u91(b17);
        ib2 ib2VarA14 = hb2Var26.a();
        hb2 hb2Var27 = new hb2();
        hb2Var27.b = "outline_variant";
        hb2Var27.c = new p91(b16);
        hb2Var27.d = new p91(b17);
        hb2Var27.f = new l0(1, ba1Var, t91.class, "highestSurface", "highestSurface(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/dynamiccolor/DynamicColor;", 0, (byte) 15);
        hb2Var27.h = new q91((byte) 0);
        long jG14 = fo0.g(hb2Var27, ib2VarA14, zb2Var);
        long color6 = DynamicColorKt.getColor(ba1Var.o(), zb2Var);
        long color7 = DynamicColorKt.getColor(ba1Var.p(), zb2Var);
        hb2 hb2Var28 = new hb2();
        hb2Var28.b = "scrim";
        hb2Var28.c = new h11((byte) 17);
        hb2Var28.d = new p91((byte) 29);
        long color8 = DynamicColorKt.getColor(hb2Var28.a(), zb2Var);
        long color9 = DynamicColorKt.getColor(ba1Var.s(), zb2Var);
        long color10 = DynamicColorKt.getColor(ba1Var.t(), zb2Var);
        long color11 = (z && z2) ? -72057594037927936L : DynamicColorKt.getColor(ba1Var.G(), zb2Var);
        hb2 hb2VarB2 = ba1Var.o().b();
        hb2VarB2.b = "surface_tint";
        ib2 ib2VarA15 = hb2VarB2.a();
        hb2 hb2Var29 = new hb2();
        hb2Var29.b = "surface_tint";
        hb2Var29.c = new r91((byte) 20);
        hb2Var29.d = new s91((byte) 0);
        hb2Var29.a = true;
        long jG15 = fo0.g(hb2Var29, ib2VarA15, zb2Var);
        long color12 = DynamicColorKt.getColor(ba1Var.w(), zb2Var);
        long color13 = DynamicColorKt.getColor(ba1Var.x(), zb2Var);
        hb2 hb2Var30 = new hb2();
        hb2Var30.b = "surface_container";
        hb2Var30.c = new z91((byte) 1);
        hb2Var30.d = new z91((byte) 2);
        hb2Var30.a = true;
        hb2Var30.e = new z91((byte) 3);
        ib2 ib2VarA16 = hb2Var30.a();
        hb2 hb2Var31 = new hb2();
        hb2Var31.b = "surface_container";
        hb2Var31.c = new r91((byte) 18);
        hb2Var31.d = new r91((byte) 19);
        hb2Var31.a = true;
        long jG16 = fo0.g(hb2Var31, ib2VarA16, zb2Var);
        long color14 = DynamicColorKt.getColor(ba1Var.H(), zb2Var);
        long color15 = DynamicColorKt.getColor(ba1Var.I(), zb2Var);
        hb2 hb2Var32 = new hb2();
        hb2Var32.b = "surface_container_low";
        hb2Var32.c = new z91((byte) 11);
        hb2Var32.d = new z91((byte) 12);
        hb2Var32.a = true;
        hb2Var32.e = new z91((byte) 13);
        ib2 ib2VarA17 = hb2Var32.a();
        hb2 hb2Var33 = new hb2();
        hb2Var33.b = "surface_container_low";
        hb2Var33.c = new o91((byte) 11);
        hb2Var33.d = new o91((byte) 12);
        hb2Var33.a = true;
        long jG17 = fo0.g(hb2Var33, ib2VarA17, zb2Var);
        hb2 hb2Var34 = new hb2();
        hb2Var34.b = "surface_container_lowest";
        hb2Var34.c = new x91((byte) 10);
        hb2Var34.d = new x91((byte) 11);
        hb2Var34.a = true;
        ib2 ib2VarA18 = hb2Var34.a();
        hb2 hb2Var35 = new hb2();
        hb2Var35.b = "surface_container_lowest";
        hb2Var35.c = new q91((byte) 1);
        hb2Var35.d = new q91((byte) 2);
        hb2Var35.a = true;
        long jG18 = fo0.g(hb2Var35, ib2VarA18, zb2Var);
        hb2 hb2VarB3 = ba1Var.I().b();
        hb2VarB3.b = "surface_variant";
        ib2 ib2VarA19 = hb2VarB3.a();
        hb2 hb2Var36 = new hb2();
        hb2Var36.b = "surface_variant";
        hb2Var36.c = new q91((byte) 29);
        hb2Var36.d = new r91((byte) 10);
        hb2Var36.a = true;
        long jG19 = fo0.g(hb2Var36, ib2VarA19, zb2Var);
        long color16 = DynamicColorKt.getColor(ba1Var.y(), zb2Var);
        long color17 = DynamicColorKt.getColor(ba1Var.z(), zb2Var);
        long color18 = DynamicColorKt.getColor(ba1Var.q(), zb2Var);
        long color19 = DynamicColorKt.getColor(ba1Var.r(), zb2Var);
        hb2 hb2Var37 = new hb2();
        hb2Var37.b = "on_primary_fixed";
        hb2Var37.c = new z91((byte) 8);
        hb2Var37.f = new z91((byte) 9);
        hb2Var37.h = new z91((byte) 10);
        ib2 ib2VarA20 = hb2Var37.a();
        hb2 hb2Var38 = new hb2();
        hb2Var38.b = "on_primary_fixed";
        hb2Var38.c = new p91((byte) 17);
        hb2Var38.d = new p91((byte) 19);
        hb2Var38.f = new p91((byte) 20);
        hb2Var38.g = new p91((byte) 21);
        hb2Var38.h = new p91((byte) 22);
        long jG20 = fo0.g(hb2Var38, ib2VarA20, zb2Var);
        hb2 hb2Var39 = new hb2();
        hb2Var39.b = "on_primary_fixed_variant";
        hb2Var39.c = new s91((byte) 29);
        hb2Var39.f = new u91((byte) 0);
        hb2Var39.h = new u91((byte) 1);
        ib2 ib2VarA21 = hb2Var39.a();
        hb2 hb2Var40 = new hb2();
        hb2Var40.b = "on_primary_fixed_variant";
        hb2Var40.c = new h11((byte) 29);
        hb2Var40.d = new o91((byte) 0);
        hb2Var40.f = new o91((byte) 1);
        hb2Var40.g = new o91((byte) 2);
        hb2Var40.h = new o91((byte) 3);
        long jG21 = fo0.g(hb2Var40, ib2VarA21, zb2Var);
        long color20 = DynamicColorKt.getColor(ba1Var.u(), zb2Var);
        long color21 = DynamicColorKt.getColor(ba1Var.v(), zb2Var);
        hb2 hb2Var41 = new hb2();
        hb2Var41.b = "on_secondary_fixed";
        hb2Var41.c = new w91((byte) 5);
        hb2Var41.f = new w91((byte) 7);
        byte b18 = 8;
        hb2Var41.h = new w91(b18);
        ib2 ib2VarA22 = hb2Var41.a();
        hb2 hb2Var42 = new hb2();
        hb2Var42.b = "on_secondary_fixed";
        hb2Var42.c = new q91(b18);
        hb2Var42.d = new q91((byte) 10);
        hb2Var42.f = new q91((byte) 11);
        hb2Var42.g = new q91((byte) 12);
        hb2Var42.h = new q91((byte) 13);
        long jG22 = fo0.g(hb2Var42, ib2VarA22, zb2Var);
        hb2 hb2Var43 = new hb2();
        hb2Var43.b = "on_secondary_fixed_variant";
        hb2Var43.c = new z91((byte) 19);
        hb2Var43.f = new z91((byte) 20);
        hb2Var43.h = new z91((byte) 21);
        ib2 ib2VarA23 = hb2Var43.a();
        hb2 hb2Var44 = new hb2();
        hb2Var44.b = "on_secondary_fixed_variant";
        hb2Var44.c = new h11((byte) 23);
        hb2Var44.d = new h11((byte) 24);
        hb2Var44.f = new h11((byte) 25);
        hb2Var44.g = new h11((byte) 26);
        hb2Var44.h = new h11((byte) 28);
        long jG23 = fo0.g(hb2Var44, ib2VarA23, zb2Var);
        long color22 = DynamicColorKt.getColor(ba1Var.A(), zb2Var);
        long color23 = DynamicColorKt.getColor(ba1Var.B(), zb2Var);
        hb2 hb2Var45 = new hb2();
        hb2Var45.b = "on_tertiary_fixed";
        hb2Var45.c = new u91((byte) 2);
        hb2Var45.f = new u91((byte) 11);
        hb2Var45.h = new u91((byte) 18);
        ib2 ib2VarA24 = hb2Var45.a();
        hb2 hb2Var46 = new hb2();
        hb2Var46.b = "on_tertiary_fixed";
        hb2Var46.c = new p91((byte) 4);
        hb2Var46.d = new p91((byte) 5);
        hb2Var46.f = new p91((byte) 6);
        hb2Var46.g = new p91((byte) 8);
        hb2Var46.h = new p91((byte) 9);
        long jG24 = fo0.g(hb2Var46, ib2VarA24, zb2Var);
        hb2 hb2Var47 = new hb2();
        hb2Var47.b = "on_tertiary_fixed_variant";
        hb2Var47.c = new w91((byte) 2);
        hb2Var47.f = new w91((byte) 3);
        hb2Var47.h = new w91((byte) 4);
        ib2 ib2VarA25 = hb2Var47.a();
        hb2 hb2Var48 = new hb2();
        hb2Var48.b = "on_tertiary_fixed_variant";
        hb2Var48.c = new o91((byte) 19);
        hb2Var48.d = new o91((byte) 20);
        hb2Var48.f = new o91((byte) 21);
        hb2Var48.g = new o91((byte) 22);
        hb2Var48.h = new o91((byte) 23);
        b91 b91Var2 = new b91(color6, jG6, color7, jG7, jG3, color9, jG8, color10, jG9, color16, jG11, color17, jG12, color, jG, color11, color5, jG19, jG10, jG15, color4, jG2, color2, jG4, color3, jG5, jG13, jG14, color8, color12, color13, jG16, color14, color15, jG17, jG18, color18, color19, jG20, jG21, color20, color21, jG22, jG23, color22, color23, jG24, fo0.g(hb2Var48, ib2VarA25, zb2Var));
        return (h13Var == null || (b91Var = (b91) h13Var.b(b91Var2)) == null) ? b91Var2 : b91Var;
    }

    public static /* synthetic */ b91 toColorScheme$default(zb2 zb2Var, boolean z, h13 h13Var, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            h13Var = null;
        }
        return toColorScheme(zb2Var, z, h13Var);
    }
}
