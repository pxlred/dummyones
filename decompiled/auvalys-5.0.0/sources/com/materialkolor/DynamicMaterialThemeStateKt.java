package com.materialkolor;

import defpackage.b33;
import defpackage.kf1;
import defpackage.lf1;
import defpackage.m76;
import defpackage.m91;
import defpackage.p81;
import defpackage.qb2;
import defpackage.v13;
import defpackage.yb2;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class DynamicMaterialThemeStateKt {
    /* JADX WARN: Removed duplicated region for block: B:116:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ac  */
    /* renamed from: rememberDynamicMaterialThemeState-CdFb-wI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final qb2 m10rememberDynamicMaterialThemeStateCdFbwI(long j, boolean z, boolean z2, p81 p81Var, p81 p81Var2, p81 p81Var3, p81 p81Var4, p81 p81Var5, m76 m76Var, double d, m91 m91Var, yb2 yb2Var, v13 v13Var, lf1 lf1Var, int i, int i2, int i3) {
        m91 m91Var2;
        yb2 yb2Var2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7 = (i3 & 4) != 0 ? false : z2;
        p81 p81Var6 = (i3 & 8) != 0 ? null : p81Var;
        p81 p81Var7 = (i3 & 16) != 0 ? null : p81Var2;
        p81 p81Var8 = (i3 & 32) != 0 ? null : p81Var3;
        p81 p81Var9 = (i3 & 64) != 0 ? null : p81Var4;
        p81 p81Var10 = (i3 & 128) != 0 ? null : p81Var5;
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
        v13 v13Var2 = (i3 & 4096) != 0 ? null : v13Var;
        m91 m91Var3 = m91Var2;
        m76 m76Var3 = m76Var2;
        boolean z8 = (((i & 14) ^ 6) > 4 && ((b33) lf1Var).f(j)) || (i & 6) == 4;
        if (((i & 112) ^ 48) <= 32 || !((b33) lf1Var).h(z)) {
            z3 = (i & 48) == 32;
        }
        boolean z9 = z7;
        boolean z10 = ((((i & 7168) ^ 3072) > 2048 && ((b33) lf1Var).g(p81Var6)) || (i & 3072) == 2048) | z8 | z3 | ((((i & 896) ^ 384) > 256 && ((b33) lf1Var).h(z7)) || (i & 384) == 256) | ((((57344 & i) ^ 24576) > 16384 && ((b33) lf1Var).g(p81Var7)) || (i & 24576) == 16384) | ((((458752 & i) ^ 196608) > 131072 && ((b33) lf1Var).g(p81Var8)) || (i & 196608) == 131072) | ((((3670016 & i) ^ 1572864) > 1048576 && ((b33) lf1Var).g(p81Var9)) || (i & 1572864) == 1048576) | ((((29360128 & i) ^ 12582912) > 8388608 && ((b33) lf1Var).g(p81Var10)) || (i & 12582912) == 8388608);
        if (((234881024 & i) ^ 100663296) > 67108864) {
            if (!((b33) lf1Var).e(m76Var3.ordinal())) {
                z4 = (i & 100663296) == 67108864;
            }
        }
        boolean z11 = ((((1879048192 & i) ^ 805306368) > 536870912 && ((b33) lf1Var).c(d2)) || (i & 805306368) == 536870912) | z10 | z4;
        if (((i2 & 14) ^ 6) > 4) {
            if (!((b33) lf1Var).e(m91Var3.ordinal())) {
                z5 = (i2 & 6) == 4;
            }
        }
        boolean z12 = z11 | z5;
        if (((i2 & 112) ^ 48) > 32) {
            if (!((b33) lf1Var).e(yb2Var2.ordinal())) {
                z6 = (i2 & 48) == 32;
            }
        }
        boolean z13 = z12 | z6 | ((((i2 & 896) ^ 384) > 256 && ((b33) lf1Var).g(v13Var2)) || (i2 & 384) == 256);
        b33 b33Var = (b33) lf1Var;
        Object objP = b33Var.P();
        if (z13 || objP == kf1.a) {
            qb2 qb2Var = new qb2(j, z, z9, m76Var3, d2, m91Var3, yb2Var2, new p81(j), p81Var6, p81Var7, p81Var8, p81Var9, p81Var10, v13Var2);
            b33Var.k0(qb2Var);
            objP = qb2Var;
        }
        return (qb2) objP;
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
    /* JADX WARN: Removed duplicated region for block: B:58:0x0097 A[PHI: r21
      0x0097: PHI (r21v9 p81) = (r21v2 p81), (r21v10 p81) binds: [B:57:0x0095, B:53:0x008b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bd A[PHI: r5 r24
      0x00bd: PHI (r5v7 boolean) = (r5v5 boolean), (r5v8 boolean) binds: [B:68:0x00bb, B:65:0x00b0] A[DONT_GENERATE, DONT_INLINE]
      0x00bd: PHI (r24v5 boolean) = (r24v1 boolean), (r24v6 boolean) binds: [B:68:0x00bb, B:65:0x00b0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0105 A[PHI: r21
      0x0105: PHI (r21v7 p81) = (r21v4 p81), (r21v8 p81) binds: [B:87:0x0103, B:84:0x00f8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011e  */
    /* renamed from: rememberDynamicMaterialThemeState-UQznLDA, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final qb2 m11rememberDynamicMaterialThemeStateUQznLDA(long j, boolean z, boolean z2, p81 p81Var, p81 p81Var2, p81 p81Var3, p81 p81Var4, p81 p81Var5, p81 p81Var6, m76 m76Var, double d, m91 m91Var, yb2 yb2Var, v13 v13Var, lf1 lf1Var, int i, int i2, int i3) {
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
        v13 v13Var2 = (i3 & 8192) == 0 ? v13Var : null;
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
                    z9 = z15 | z8 | ((((i2 & 7168) ^ 3072) <= 2048 && ((b33) lf1Var).g(v13Var2)) || (i2 & 3072) == 2048);
                    b33Var = (b33) lf1Var;
                    objP = b33Var.P();
                    if (!z9 || objP == kf1.a) {
                        objP = new qb2(j, z4, z12, m76Var2, d2, m91Var2, yb2Var3, p81Var9, p81Var11, p81Var12, p81Var13, p81Var14, p81Var15, v13Var2);
                        b33Var.k0(objP);
                    }
                    return (qb2) objP;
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
                z9 = z152 | z8 | ((((i2 & 7168) ^ 3072) <= 2048 && ((b33) lf1Var).g(v13Var2)) || (i2 & 3072) == 2048);
                b33Var = (b33) lf1Var;
                objP = b33Var.P();
                if (!z9) {
                    objP = new qb2(j, z4, z12, m76Var2, d2, m91Var2, yb2Var3, p81Var9, p81Var11, p81Var12, p81Var13, p81Var14, p81Var15, v13Var2);
                    b33Var.k0(objP);
                }
                return (qb2) objP;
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
            z9 = z1522 | z8 | ((((i2 & 7168) ^ 3072) <= 2048 && ((b33) lf1Var).g(v13Var2)) || (i2 & 3072) == 2048);
            b33Var = (b33) lf1Var;
            objP = b33Var.P();
            if (!z9) {
            }
            return (qb2) objP;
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
        z9 = z15222 | z8 | ((((i2 & 7168) ^ 3072) <= 2048 && ((b33) lf1Var).g(v13Var2)) || (i2 & 3072) == 2048);
        b33Var = (b33) lf1Var;
        objP = b33Var.P();
        if (!z9) {
        }
        return (qb2) objP;
    }
}
