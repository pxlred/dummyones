package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class lr2 {
    public static final ArrayList a;
    public static final fr2 b;

    static {
        List list = zq2.l;
        ArrayList arrayList = new ArrayList(j81.r0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new fr2((yq2) it.next()));
        }
        a = arrayList;
        b = new fr2(zq2.m);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(fr2 fr2Var, boolean z, ll5 ll5Var, xq2 xq2Var, boolean z2, lf1 lf1Var, int i, int i2) {
        int i3;
        xq2 xq2Var2;
        int i4;
        boolean z3;
        zb7 zb7VarU;
        gr2 gr2Var;
        final xq2 xq2VarC;
        fr2Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(557205429);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? b33Var.g(fr2Var) : b33Var.i(fr2Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= b33Var.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= b33Var.g(ll5Var) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 != 0) {
            i3 |= 3072;
        } else {
            if ((i & 3072) == 0) {
                xq2Var2 = xq2Var;
                i3 |= b33Var.g(xq2Var2) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    z3 = z2;
                    i3 |= b33Var.h(z3) ? 16384 : 8192;
                }
                final byte b2 = 0;
                if (b33Var.S(i3 & 1, (i3 & 9363) != 9362)) {
                    if (i5 != 0) {
                        xq2Var2 = null;
                    }
                    if (i4 != 0) {
                        z3 = false;
                    }
                    boolean z4 = !((k76) b33Var.k(i89.a)).n;
                    if (z3 || !z) {
                        b33Var.b0(-341476986);
                        b(fr2Var, z, z4, ll5Var, b33Var, (i3 & 14) | 8 | (i3 & 112) | ((i3 << 3) & 7168));
                        b33Var.q(false);
                        zb7VarU = b33Var.u();
                        if (zb7VarU != null) {
                            gr2Var = new gr2(fr2Var, z, ll5Var, xq2Var2, z3, i, i2, (byte) 0);
                            zb7VarU.d = gr2Var;
                            return;
                        }
                        return;
                    }
                    b33Var.b0(-341408755);
                    b33Var.q(false);
                    if (xq2Var2 == null) {
                        b33Var.b0(-1396485783);
                        xq2VarC = c(b33Var);
                        b33Var.q(false);
                    } else {
                        b33Var.b0(-1396486062);
                        b33Var.q(false);
                        xq2VarC = xq2Var2;
                    }
                    boolean zG = b33Var.g(xq2VarC);
                    Object objP = b33Var.P();
                    zh0 zh0Var = kf1.a;
                    Object obj = objP;
                    if (zG || objP == zh0Var) {
                        boolean[] zArr = new boolean[1];
                        b33Var.k0(zArr);
                        obj = zArr;
                    }
                    final boolean[] zArr2 = (boolean[]) obj;
                    boolean zI = b33Var.i(zArr2) | b33Var.g(xq2VarC);
                    Object objP2 = b33Var.P();
                    Object obj2 = objP2;
                    if (zI || objP2 == zh0Var) {
                        h13 h13Var = new h13() { // from class: hr2
                            @Override // defpackage.h13
                            public final Object b(Object obj3) {
                                byte b3 = b2;
                                xq2 xq2Var3 = xq2VarC;
                                boolean[] zArr3 = zArr2;
                                switch (b3) {
                                    case 0:
                                        ((k42) obj3).getClass();
                                        return new e0(zArr3, xq2Var3, (byte) 5);
                                    default:
                                        x64 x64Var = (x64) obj3;
                                        x64Var.getClass();
                                        qc7 qc7VarV = w02.v(x64Var, true);
                                        boolean z5 = qc7VarV.c - qc7VarV.a >= 1.0f && qc7VarV.d - qc7VarV.b >= 1.0f;
                                        if (z5 != zArr3[0]) {
                                            zArr3[0] = z5;
                                            xq2Var3.b.i(xq2Var3.b.h() + (z5 ? 1 : -1));
                                        }
                                        return dj9.a;
                                }
                            }
                        };
                        b33Var.k0(h13Var);
                        obj2 = h13Var;
                    }
                    mj7.R(xq2VarC, (h13) obj2, b33Var);
                    boolean zI2 = b33Var.i(zArr2) | b33Var.g(xq2VarC);
                    Object objP3 = b33Var.P();
                    Object obj3 = objP3;
                    if (zI2 || objP3 == zh0Var) {
                        h13 h13Var2 = new h13() { // from class: hr2
                            @Override // defpackage.h13
                            public final Object b(Object obj32) {
                                byte b3 = b;
                                xq2 xq2Var3 = xq2VarC;
                                boolean[] zArr3 = zArr2;
                                switch (b3) {
                                    case 0:
                                        ((k42) obj32).getClass();
                                        return new e0(zArr3, xq2Var3, (byte) 5);
                                    default:
                                        x64 x64Var = (x64) obj32;
                                        x64Var.getClass();
                                        qc7 qc7VarV = w02.v(x64Var, true);
                                        boolean z5 = qc7VarV.c - qc7VarV.a >= 1.0f && qc7VarV.d - qc7VarV.b >= 1.0f;
                                        if (z5 != zArr3[0]) {
                                            zArr3[0] = z5;
                                            xq2Var3.b.i(xq2Var3.b.h() + (z5 ? 1 : -1));
                                        }
                                        return dj9.a;
                                }
                            }
                        };
                        b33Var.k0(h13Var2);
                        obj3 = h13Var2;
                    }
                    ll5 ll5VarD = yd5.D(dt1.f0(ll5Var, (h13) obj3), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 983039);
                    int i6 = (((i3 & 14) == 4 || ((i3 & 8) != 0 && b33Var.i(fr2Var))) ? (byte) 1 : (byte) 0) | ((i3 & 112) != 32 ? (byte) 0 : (byte) 1) | (b33Var.h(z4) ? 1 : 0) | (b33Var.g(xq2VarC) ? 1 : 0);
                    Object objP4 = b33Var.P();
                    Object obj4 = objP4;
                    if (i6 != 0 || objP4 == zh0Var) {
                        ir2 ir2Var = new ir2(fr2Var, z, z4, xq2VarC);
                        b33Var.k0(ir2Var);
                        obj4 = ir2Var;
                    }
                    d6.j(b33Var, y06.L(ll5VarD, (h13) obj4));
                } else {
                    b33Var.V();
                }
                boolean z5 = z3;
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    gr2Var = new gr2(fr2Var, z, ll5Var, xq2Var2, z5, i, i2, (byte) 1);
                    zb7VarU.d = gr2Var;
                    return;
                }
                return;
            }
            i3 |= 24576;
            z3 = z2;
            final byte b22 = 0;
            if (b33Var.S(i3 & 1, (i3 & 9363) != 9362)) {
            }
            boolean z52 = z3;
            zb7VarU = b33Var.u();
            if (zb7VarU != null) {
            }
        }
        xq2Var2 = xq2Var;
        i4 = i2 & 16;
        if (i4 != 0) {
        }
        z3 = z2;
        final byte b222 = 0;
        if (b33Var.S(i3 & 1, (i3 & 9363) != 9362)) {
        }
        boolean z522 = z3;
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
        }
    }

    public static final void b(fr2 fr2Var, boolean z, boolean z2, ll5 ll5Var, lf1 lf1Var, int i) {
        int i2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-148802589);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? b33Var.g(fr2Var) : b33Var.i(fr2Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var.h(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= b33Var.g(ll5Var) ? 2048 : 1024;
        }
        byte b2 = 1;
        if (b33Var.S(i2 & 1, (i2 & 1171) != 1170)) {
            ll5 ll5VarD = yd5.D(ll5Var, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 983039);
            boolean z3 = ((i2 & 112) == 32) | ((i2 & 14) == 4 || ((i2 & 8) != 0 && b33Var.i(fr2Var))) | ((i2 & 896) == 256);
            Object objP = b33Var.P();
            if (z3 || objP == kf1.a) {
                objP = new tk(b2, fr2Var, z, z2);
                b33Var.k0(objP);
            }
            d6.j(b33Var, y06.L(ll5VarD, (h13) objP));
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new kr2(fr2Var, z, z2, ll5Var, i, (byte) 0);
        }
    }

    public static final xq2 c(lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        Object objP = b33Var.P();
        zh0 zh0Var = kf1.a;
        if (objP == zh0Var) {
            objP = new xq2();
            b33Var.k0(objP);
        }
        xq2 xq2Var = (xq2) objP;
        pj8 pj8Var = (pj8) b33Var.k(zi6.a);
        boolean zG = b33Var.g(pj8Var);
        Object objP2 = b33Var.P();
        if (zG || objP2 == zh0Var) {
            objP2 = new kh1(xq2Var, pj8Var, null, (byte) 13);
            b33Var.k0(objP2);
        }
        mj7.X(xq2Var, pj8Var, (v13) objP2, b33Var);
        return xq2Var;
    }

    public static final g76[] d(float[] fArr, int[] iArr) {
        int length = fArr.length;
        g76[] g76VarArr = new g76[length];
        for (int i = 0; i < length; i++) {
            g76VarArr[i] = new g76(Float.valueOf(fArr[i]), new p81(iArr[i] << 32));
        }
        return g76VarArr;
    }
}
