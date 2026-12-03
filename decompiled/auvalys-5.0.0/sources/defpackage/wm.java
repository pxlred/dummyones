package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class wm {
    public static final li8 a = rw.f0(0.0f, 0.0f, null, 7);
    public static final li8 b;

    static {
        Map map = vv9.a;
        b = rw.f0(0.0f, 0.0f, new d72(0.4f), 3);
        Float.floatToRawIntBits(1.0f);
        Float.floatToRawIntBits(1.0f);
        Float.floatToRawIntBits(1.0f);
        Float.floatToRawIntBits(1.0f);
    }

    public static final vm a(float f, hq2 hq2Var, String str, lf1 lf1Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            hq2Var = b;
        }
        hq2 hq2Var2 = hq2Var;
        if ((i2 & 4) != 0) {
            str = "DpAnimation";
        }
        int i3 = i << 6;
        return c(new d72(f), mj7.p, hq2Var2, null, str, lf1Var, (i & 14) | ((i << 3) & 896) | (57344 & i3) | (i3 & 458752), 8);
    }

    public static final vm b(float f, hq2 hq2Var, String str, lf1 lf1Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            hq2Var = a;
        }
        hq2 hq2Var2 = hq2Var;
        if ((i2 & 8) != 0) {
            str = "FloatAnimation";
        }
        b33 b33Var = (b33) lf1Var;
        b33Var.b0(1144320933);
        b33Var.q(false);
        return c(Float.valueOf(f), mj7.n, hq2Var2, null, str, lf1Var, (i << 3) & 57344, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0078 A[PHI: r6
      0x0078: PHI (r6v6 bh9) = (r6v4 bh9), (r6v7 bh9) binds: [B:32:0x0076, B:28:0x006f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0093 A[PHI: r7
      0x0093: PHI (r7v8 qo) = (r7v6 qo), (r7v9 qo) binds: [B:42:0x0091, B:38:0x008a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c6 A[PHI: r9
      0x00c6: PHI (r9v17 java.lang.String) = (r9v15 java.lang.String), (r9v18 java.lang.String) binds: [B:60:0x00c4, B:56:0x00bd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final vm c(Object obj, bh9 bh9Var, qo qoVar, Float f, String str, lf1 lf1Var, int i, int i2) {
        boolean z;
        boolean z2;
        bh9 bh9Var2;
        boolean z3;
        qo qoVar2;
        boolean z4;
        String str2;
        boolean z5;
        boolean z6;
        Object objP;
        vm vmVar;
        Float f2 = (i2 & 8) != 0 ? null : f;
        b33 b33Var = (b33) lf1Var;
        Object objP2 = b33Var.P();
        zh0 zh0Var = kf1.a;
        if (objP2 == zh0Var) {
            objP2 = mj7.s0(b33Var);
            b33Var.k0(objP2);
        }
        im1 im1Var = (im1) objP2;
        Object objP3 = b33Var.P();
        boolean z7 = true;
        if (objP3 == zh0Var) {
            Float f3 = f2;
            objP3 = new vm(obj, bh9Var, qoVar, f3, str, im1Var);
            f2 = f3;
            b33Var.k0(objP3);
            z = false;
        } else {
            z = true;
        }
        vm vmVar2 = (vm) objP3;
        if (!z) {
            b33Var.b0(-2111593986);
            b33Var.q(false);
            return vmVar2;
        }
        b33Var.b0(-2111846729);
        if (((i & 14) ^ 6) <= 4 || !b33Var.i(obj)) {
            z2 = (i & 6) == 4;
        }
        if (((i & 112) ^ 48) > 32) {
            bh9Var2 = bh9Var;
            if (b33Var.i(bh9Var2)) {
                z3 = true;
            }
            boolean z8 = z2 | z3;
            if (((i & 896) ^ 384) <= 256) {
                qoVar2 = qoVar;
                if (b33Var.i(qoVar2)) {
                    z4 = true;
                }
                boolean z9 = z8 | z4 | ((((i & 7168) ^ 3072) > 2048 && b33Var.i(f2)) || (i & 3072) == 2048);
                if (((57344 & i) ^ 24576) > 16384) {
                    str2 = str;
                    if (b33Var.g(str2)) {
                        z5 = true;
                    }
                    boolean z10 = z9 | z5;
                    if ((((458752 & i) ^ 196608) > 131072 || !b33Var.g(null)) && (i & 196608) != 131072) {
                    }
                    z6 = z10 | z7;
                    objP = b33Var.P();
                    if (!z6 || objP == zh0Var) {
                        vmVar = vmVar2;
                        dk dkVar = new dk((Object) vmVar, obj, (Object) bh9Var2, (Object) qoVar2, (Object) f2, str2, (byte) 1);
                        b33Var.k0(dkVar);
                        objP = dkVar;
                    } else {
                        vmVar = vmVar2;
                    }
                    mj7.e0((f13) objP, b33Var);
                    b33Var.q(false);
                    return vmVar;
                }
                str2 = str;
                if ((i & 24576) != 16384) {
                    z5 = false;
                }
                boolean z102 = z9 | z5;
                z7 = ((458752 & i) ^ 196608) > 131072 ? false : false;
                z6 = z102 | z7;
                objP = b33Var.P();
                if (z6) {
                    vmVar = vmVar2;
                    dk dkVar2 = new dk((Object) vmVar, obj, (Object) bh9Var2, (Object) qoVar2, (Object) f2, str2, (byte) 1);
                    b33Var.k0(dkVar2);
                    objP = dkVar2;
                }
                mj7.e0((f13) objP, b33Var);
                b33Var.q(false);
                return vmVar;
            }
            qoVar2 = qoVar;
            if ((i & 384) == 256) {
                z4 = false;
            }
            boolean z92 = z8 | z4 | ((((i & 7168) ^ 3072) > 2048 && b33Var.i(f2)) || (i & 3072) == 2048);
            if (((57344 & i) ^ 24576) > 16384) {
            }
            if ((i & 24576) != 16384) {
            }
            boolean z1022 = z92 | z5;
            if (((458752 & i) ^ 196608) > 131072) {
            }
            z6 = z1022 | z7;
            objP = b33Var.P();
            if (z6) {
            }
            mj7.e0((f13) objP, b33Var);
            b33Var.q(false);
            return vmVar;
        }
        bh9Var2 = bh9Var;
        if ((i & 48) != 32) {
            z3 = false;
        }
        boolean z82 = z2 | z3;
        if (((i & 896) ^ 384) <= 256) {
        }
        if ((i & 384) == 256) {
        }
        boolean z922 = z82 | z4 | ((((i & 7168) ^ 3072) > 2048 && b33Var.i(f2)) || (i & 3072) == 2048);
        if (((57344 & i) ^ 24576) > 16384) {
        }
        if ((i & 24576) != 16384) {
        }
        boolean z10222 = z922 | z5;
        if (((458752 & i) ^ 196608) > 131072) {
        }
        z6 = z10222 | z7;
        objP = b33Var.P();
        if (z6) {
        }
        mj7.e0((f13) objP, b33Var);
        b33Var.q(false);
        return vmVar;
    }
}
