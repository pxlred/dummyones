package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.content.res.Configuration;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class nc1 {
    public static final gd7 a = new gd7("^\\d[\\d.,]*\\s+(lagu|songs?)$", 0);

    public static final void a(final List list, final float f, ll5 ll5Var, final p08 p08Var, final int i, lf1 lf1Var, final int i2) {
        final ll5 ll5Var2;
        ll5 ll5Var3;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1129581475);
        int i3 = (b33Var.g(list) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i3 |= b33Var.d(f) ? 32 : 16;
        }
        int i4 = i3 | 384 | (b33Var.g(p08Var) ? 2048 : 1024);
        if ((i2 & 24576) == 0) {
            i4 |= b33Var.e(i) ? 16384 : 8192;
        }
        if (b33Var.S(i4 & 1, (i4 & 9363) != 9362)) {
            b33Var.X();
            if ((i2 & 1) == 0 || b33Var.B()) {
                ll5Var3 = il5.b;
            } else {
                b33Var.V();
                ll5Var3 = ll5Var;
            }
            b33Var.r();
            e99 e99VarJ0 = o42.j0(i / 3, list);
            String strQ0 = e99VarJ0 != null ? o42.q0(e99VarJ0, i) : null;
            ll5 ll5VarB = rr5.B(l68.m(ll5Var3, f), p08Var);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarB);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, b85VarC);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB2);
            if (strQ0 != null) {
                b33Var.b0(1723228308);
                k02.a(strQ0, l68.c, kj1.a, b33Var, 1573296);
            } else {
                b33Var.b0(1723342667);
            }
            b33Var.q(false);
            b33Var.q(true);
            ll5Var2 = ll5Var3;
        } else {
            b33Var.V();
            ll5Var2 = ll5Var;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: vb1
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    nc1.a(list, f, ll5Var2, p08Var, i, (lf1) obj, o42.t0(i2 | 1));
                    return dj9.a;
                }
            };
        }
    }

    public static final void b(String str, boolean z, f13 f13Var, lf1 lf1Var, int i) {
        b33 b33Var;
        str.getClass();
        f13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1774573953);
        int i2 = i | (b33Var2.g(str) ? 4 : 2) | (b33Var2.h(z) ? 32 : 16) | (b33Var2.i(f13Var) ? 256 : 128);
        if (b33Var2.S(i2 & 1, (i2 & 147) != 146)) {
            Object objP = b33Var2.P();
            if (objP == kf1.a) {
                objP = fo0.h(b33Var2);
            }
            aq5 aq5Var = (aq5) objP;
            k76 k76Var = (k76) b33Var2.k(i89.a);
            fk7 fk7Var = sy.a;
            b33Var = b33Var2;
            z69.b(str, rr5.g0(rw.D(bi1.h(rr5.B(k02.N(il5.b, aq5Var, 0.0f, 0.0f, b33Var2, 54, 6), fk7Var), z ? k76Var.h : k76Var.c, oz.z), aq5Var, f13Var, null), 18.0f, 9.0f), z ? k76Var.j : p81.c(k76Var.e, 0.86f), 0L, null, 0L, null, 0L, 0, false, 1, 0, b89.a(((dh9) b33Var2.k(i89.b)).l, 0L, hk8.h(14), null, null, null, null, 0L, null, 0, 0L, null, 0, 16777213), b33Var, i2 & 14, 24576, 114680);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new y10(str, z, f13Var, i, (byte) 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x020a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(final sp5 sp5Var, final ny3 ny3Var, final List list, float f, lf1 lf1Var, final int i, final int i2) {
        float f2;
        int i3;
        b33 b33Var;
        float f3;
        zb7 zb7VarU;
        zh0 zh0Var;
        boolean z;
        boolean z2;
        String strN;
        boolean z3;
        Object objP;
        boolean z4;
        boolean zH;
        Object objP2;
        boolean z5;
        boolean z6;
        boolean z7;
        fc5 fc5VarC;
        sp5Var.getClass();
        ny3Var.getClass();
        list.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(158556821);
        int i4 = (b33Var2.g(sp5Var) ? 4 : 2) | i | (b33Var2.g(ny3Var) ? 32 : 16);
        if ((i & 384) == 0) {
            i4 |= b33Var2.g(list) ? 256 : 128;
        }
        int i5 = i2 & 16;
        if (i5 == 0) {
            if ((i & 24576) == 0) {
                f2 = f;
                i4 |= b33Var2.d(f2) ? 16384 : 8192;
            }
            i3 = i4 | 196608;
            if (b33Var2.S(i3 & 1, (73875 & i3) == 73874)) {
                b33Var = b33Var2;
                b33Var.V();
                f3 = f2;
            } else {
                float f4 = i5 != 0 ? 1.0f : f2;
                Object objP3 = b33Var2.P();
                zh0 zh0Var2 = kf1.a;
                if (objP3 == zh0Var2) {
                    objP3 = n62.N(Boolean.FALSE);
                    b33Var2.k0(objP3);
                }
                zq5 zq5Var = (zq5) objP3;
                Context context = (Context) b33Var2.k(ch.b);
                b33Var2.b0(2049258660);
                float fA = t32.A(b33Var2);
                b33Var2.q(false);
                int i6 = i3 & 14;
                boolean z8 = i6 == 4;
                Object objP4 = b33Var2.P();
                if (z8 || objP4 == zh0Var2) {
                    e99 e99VarJ0 = o42.j0(200, sp5Var.a());
                    objP4 = e99VarJ0 != null ? o42.q0(e99VarJ0, 480) : null;
                    b33Var2.k0(objP4);
                }
                String str = (String) objP4;
                boolean z9 = sp5Var instanceof oc9;
                if (z9) {
                    th6 th6VarA = yw5.a();
                    if (tt3.o0((th6VarA == null || (fc5VarC = th6VarA.c()) == null) ? null : fc5VarC.a, ((oc9) sp5Var).a)) {
                        zh0Var = zh0Var2;
                        z = true;
                    }
                    dl7 dl7Var = (dl7) b33Var2.k(bl7.a);
                    b85 b85VarC = de0.c(t.j0, false);
                    int iHashCode = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM = b33Var2.m();
                    ll5 ll5VarB = bi1.B(b33Var2, il5.b);
                    ff1.l.getClass();
                    b33Var2.e0();
                    z2 = z;
                    if (b33Var2.T) {
                    }
                    nl8.B(b33Var2, t.O0, b85VarC);
                    nl8.B(b33Var2, t.N0, sb6VarM);
                    nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var2);
                    nl8.B(b33Var2, t.M0, ll5VarB);
                    String title = sp5Var.getTitle();
                    if (sp5Var instanceof bc) {
                    }
                    String str2 = strN;
                    d72 d72Var = new d72(fA);
                    ce1 ce1VarY = rw.Y(-84736150, new qb1(sp5Var, dl7Var, (byte) 0), b33Var2);
                    zh0 zh0Var3 = zh0Var;
                    ce1 ce1VarY2 = rw.Y(243723546, new rb1(str, z2, sp5Var, context, (byte) 0), b33Var2);
                    if (i6 != 4) {
                    }
                    objP = b33Var2.P();
                    if (z3) {
                        z4 = false;
                        objP = new sb1(sp5Var, zq5Var, (byte) 0);
                        b33Var2.k0(objP);
                        f13 f13Var = (f13) objP;
                        zH = (i6 == 4 ? z4 : true) | b33Var2.h(z2) | ((i3 & 112) != 32 ? true : z4) | ((i3 & 896) == 256 ? z4 : true);
                        objP2 = b33Var2.P();
                        if (zH) {
                            z5 = z4;
                            tb1 tb1Var = new tb1(sp5Var, z2, ny3Var, list, (byte) 0);
                            b33Var2.k0(tb1Var);
                            objP2 = tb1Var;
                            boolean z10 = z5;
                            f3 = f4;
                            gf8.F(title, str2, null, d72Var, f3, 0.0f, ce1VarY, ce1VarY2, f13Var, (f13) objP2, b33Var2, (57344 & i3) | 14155776, 36);
                            if (z9) {
                            }
                            b33Var.q(z7);
                            b33Var.q(z6);
                        }
                    }
                } else {
                    zh0Var = zh0Var2;
                    z = false;
                    dl7 dl7Var2 = (dl7) b33Var2.k(bl7.a);
                    b85 b85VarC2 = de0.c(t.j0, false);
                    int iHashCode2 = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM2 = b33Var2.m();
                    ll5 ll5VarB2 = bi1.B(b33Var2, il5.b);
                    ff1.l.getClass();
                    b33Var2.e0();
                    z2 = z;
                    if (b33Var2.T) {
                        b33Var2.n0();
                    } else {
                        b33Var2.l(p74.W0);
                    }
                    nl8.B(b33Var2, t.O0, b85VarC2);
                    nl8.B(b33Var2, t.N0, sb6VarM2);
                    nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode2));
                    nl8.y(b33Var2);
                    nl8.B(b33Var2, t.M0, ll5VarB2);
                    String title2 = sp5Var.getTitle();
                    if (sp5Var instanceof bc) {
                        strN = n(sp5Var);
                    } else {
                        bc bcVar = (bc) sp5Var;
                        List list2 = bcVar.c;
                        ArrayList arrayList = new ArrayList(j81.r0(list2, 10));
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((fv) it.next()).a);
                        }
                        String strN2 = y76.N(arrayList);
                        if (strN2.length() <= 0) {
                            strN2 = null;
                        }
                        Integer num = bcVar.d;
                        strN = i81.Q0(rt.J0(new String[]{strN2, num != null ? String.valueOf(num.intValue()) : null}), " • ", null, null, null, 62);
                    }
                    String str22 = strN;
                    d72 d72Var2 = new d72(fA);
                    ce1 ce1VarY3 = rw.Y(-84736150, new qb1(sp5Var, dl7Var2, (byte) 0), b33Var2);
                    zh0 zh0Var32 = zh0Var;
                    ce1 ce1VarY22 = rw.Y(243723546, new rb1(str, z2, sp5Var, context, (byte) 0), b33Var2);
                    z3 = i6 != 4;
                    objP = b33Var2.P();
                    if (!z3 || objP == zh0Var32) {
                        z4 = false;
                        objP = new sb1(sp5Var, zq5Var, (byte) 0);
                        b33Var2.k0(objP);
                    } else {
                        z4 = false;
                    }
                    f13 f13Var2 = (f13) objP;
                    zH = (i6 == 4 ? z4 : true) | b33Var2.h(z2) | ((i3 & 112) != 32 ? true : z4) | ((i3 & 896) == 256 ? z4 : true);
                    objP2 = b33Var2.P();
                    if (!zH || objP2 == zh0Var32) {
                        z5 = z4;
                        tb1 tb1Var2 = new tb1(sp5Var, z2, ny3Var, list, (byte) 0);
                        b33Var2.k0(tb1Var2);
                        objP2 = tb1Var2;
                    } else {
                        z5 = z4;
                    }
                    boolean z102 = z5;
                    f3 = f4;
                    gf8.F(title2, str22, null, d72Var2, f3, 0.0f, ce1VarY3, ce1VarY22, f13Var2, (f13) objP2, b33Var2, (57344 & i3) | 14155776, 36);
                    if (z9) {
                        z6 = true;
                        b33Var = b33Var2;
                        z7 = z102;
                        b33Var.b0(842630759);
                    } else {
                        b33Var2.b0(1828295467);
                        boolean zBooleanValue = ((Boolean) zq5Var.getValue()).booleanValue();
                        Object objP5 = b33Var2.P();
                        if (objP5 == zh0Var32) {
                            objP5 = new za0(zq5Var, (byte) 14);
                            b33Var2.k0(objP5);
                        }
                        int i7 = i3 << 6;
                        z6 = true;
                        b33Var = b33Var2;
                        z7 = z102;
                        k(zBooleanValue, (f13) objP5, (oc9) sp5Var, ny3Var, b33Var, (i7 & 7168) | (i7 & 896) | 48);
                    }
                    b33Var.q(z7);
                    b33Var.q(z6);
                }
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                final float f5 = f3;
                zb7VarU.d = new v13() { // from class: ub1
                    @Override // defpackage.v13
                    public final Object l(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        nc1.c(sp5Var, ny3Var, list, f5, (lf1) obj, o42.t0(i | 1), i2);
                        return dj9.a;
                    }
                };
                return;
            }
            return;
        }
        i4 |= 24576;
        f2 = f;
        i3 = i4 | 196608;
        if (b33Var2.S(i3 & 1, (73875 & i3) == 73874)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(sp5 sp5Var, ny3 ny3Var, ll5 ll5Var, boolean z, lf1 lf1Var, int i, int i2) {
        boolean z2;
        b33 b33Var;
        boolean z3;
        ll5 ll5Var2;
        zb7 zb7VarU;
        ce1 ce1VarY;
        sp5Var.getClass();
        ny3Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(862918610);
        int i3 = (b33Var2.g(sp5Var) ? 4 : 2) | i | (b33Var2.g(ny3Var) ? 32 : 16);
        int i4 = i3 | 384;
        int i5 = i2 & 8;
        if (i5 == 0) {
            if ((i & 3072) == 0) {
                z2 = z;
                i4 |= b33Var2.h(z2) ? 2048 : 1024;
            }
            byte b = 1;
            if (b33Var2.S(i4 & 1, (i4 & 1171) == 1170)) {
                b33Var = b33Var2;
                b33Var.V();
                z3 = z2;
                ll5Var2 = ll5Var;
            } else {
                if (i5 != 0) {
                    z2 = true;
                }
                int i6 = i4 & 14;
                boolean z4 = i6 == 4;
                Object objP = b33Var2.P();
                zh0 zh0Var = kf1.a;
                if (z4 || objP == zh0Var) {
                    e99 e99VarJ0 = o42.j0(96, sp5Var.a());
                    objP = e99VarJ0 != null ? o42.q0(e99VarJ0, 144) : null;
                    b33Var2.k0(objP);
                }
                String str = (String) objP;
                boolean z5 = i6 == 4;
                Object objP2 = b33Var2.P();
                if (z5 || objP2 == zh0Var) {
                    objP2 = new fc1(sp5Var, b);
                    b33Var2.k0(objP2);
                }
                f13 f13Var = (f13) objP2;
                dl7 dl7Var = (dl7) b33Var2.k(bl7.a);
                int i7 = i4;
                String title = sp5Var.getTitle();
                String strN = n(sp5Var);
                ce1 ce1VarY2 = rw.Y(1514523150, new qb1(sp5Var, dl7Var, b), b33Var2);
                ce1 ce1VarY3 = rw.Y(-972806210, new gc1(str, b), b33Var2);
                if (z2 && b14.a()) {
                    b33Var2.b0(336120393);
                    ce1VarY = rw.Y(-1413510278, new x(f13Var, b), b33Var2);
                    b33Var2.q(false);
                } else {
                    b33Var2.b0(1829826763);
                    b33Var2.q(false);
                    ce1VarY = null;
                }
                f13 f13Var2 = b14.a() ? f13Var : null;
                int i8 = ((i7 & 112) == 32 ? (byte) 1 : (byte) 0) | (i6 == 4 ? (byte) 1 : (byte) 0);
                Object objP3 = b33Var2.P();
                if (i8 != 0 || objP3 == zh0Var) {
                    objP3 = new hc1(ny3Var, sp5Var);
                    b33Var2.k0(objP3);
                }
                il5 il5Var = il5.b;
                b33Var = b33Var2;
                gf8.H(title, strN, il5Var, null, false, null, null, null, ce1VarY2, ce1VarY3, ce1VarY, f13Var2, (f13) objP3, b33Var, 905970048, 0, 248);
                z3 = z2;
                ll5Var2 = il5Var;
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new ic1(sp5Var, ny3Var, ll5Var2, z3, i, i2, (byte) 0);
                return;
            }
            return;
        }
        i4 = i3 | 3456;
        z2 = z;
        byte b2 = 1;
        if (b33Var2.S(i4 & 1, (i4 & 1171) == 1170)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final void e(nu4 nu4Var, f13 f13Var, ce1 ce1Var, lf1 lf1Var, int i) {
        x13 x13Var;
        ne1 ne1Var = t.M0;
        ne1 ne1Var2 = t.P0;
        ne1 ne1Var3 = t.N0;
        ne1 ne1Var4 = t.O0;
        nu4Var.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1035190909);
        int i2 = i | (b33Var.g(nu4Var) ? 4 : 2) | (b33Var.i(f13Var) ? 32 : 16);
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            boolean z = nu4Var instanceof lu4;
            do3 do3Var = p74.W0;
            if (z) {
                b33Var.b0(-1613944717);
                mp2 mp2Var = l68.c;
                b85 b85VarC = de0.c(t.n0, false);
                int iHashCode = Long.hashCode(b33Var.U);
                sb6 sb6VarM = b33Var.m();
                ll5 ll5VarB = bi1.B(b33Var, mp2Var);
                ff1.l.getClass();
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var4, b85VarC);
                nl8.B(b33Var, ne1Var3, sb6VarM);
                fo0.t(iHashCode, b33Var, ne1Var2, b33Var);
                nl8.B(b33Var, ne1Var, ll5VarB);
                r55.g(null, b33Var, 0);
                b33Var.q(true);
                b33Var.q(false);
            } else if (nu4Var instanceof ku4) {
                b33Var.b0(-1613940326);
                ll5 ll5VarF0 = rr5.f0(l68.c, 32.0f);
                ka1 ka1VarA = ia1.a(rw.g, t.w0, b33Var, 54);
                int iHashCode2 = Long.hashCode(b33Var.U);
                sb6 sb6VarM2 = b33Var.m();
                ll5 ll5VarB2 = bi1.B(b33Var, ll5VarF0);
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
                nl8.B(b33Var, ne1Var, ll5VarB2);
                b33Var.b0(361501270);
                String strI = ((ku4) nu4Var).a;
                if (rp8.e0(strI)) {
                    strI = un9.i(R.string.load_failed, b33Var);
                }
                b33Var.q(false);
                z69.b(strI, null, ((k76) b33Var.k(i89.a)).e, 0L, null, 0L, new k39(3), 0L, 2, false, 4, 0, ((dh9) b33Var.k(i89.b)).d, b33Var, 0, 24960, 109562);
                b33Var = b33Var;
                gf8.m(wl1.k(16.0f, R.string.retry, b33Var, b33Var, il5.b), f13Var, null, 0L, b33Var, i2 & 112, 12);
                b33Var.q(true);
                b33Var.q(false);
            } else {
                if (!(nu4Var instanceof mu4)) {
                    throw yf9.c(b33Var, -1613945451, false);
                }
                b33Var.b0(-1613924687);
                x13Var = ce1Var;
                x13Var.d(((mu4) nu4Var).a, b33Var, 48);
                b33Var.q(false);
            }
            x13Var = ce1Var;
        } else {
            x13Var = ce1Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new t4((Object) nu4Var, (Object) f13Var, (w13) x13Var, i, (byte) 11);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(final String str, hl3 hl3Var, boolean z, final f13 f13Var, lf1 lf1Var, final int i, final int i2) {
        String str2;
        int i3;
        hl3 hl3Var2;
        int i4;
        boolean z2;
        final hl3 hl3Var3;
        final boolean z3;
        zb7 zb7VarU;
        ll5 ll5Var;
        il5 il5Var;
        aq5 aq5Var;
        ll5 ll5VarB;
        hl3 hl3Var4;
        str.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(478809236);
        if ((i & 6) == 0) {
            str2 = str;
            i3 = (b33Var.g(str2) ? 4 : 2) | i;
        } else {
            str2 = str;
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                hl3Var2 = hl3Var;
                i3 |= b33Var.g(hl3Var2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    z2 = z;
                    i3 |= b33Var.h(z2) ? 256 : 128;
                }
                if ((i & 3072) == 0) {
                    i3 |= b33Var.i(f13Var) ? 2048 : 1024;
                }
                if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
                    hl3 hl3Var5 = i5 != 0 ? null : hl3Var2;
                    boolean z4 = i4 != 0 ? true : z2;
                    Object objP = b33Var.P();
                    if (objP == kf1.a) {
                        objP = fo0.h(b33Var);
                    }
                    aq5 aq5Var2 = (aq5) objP;
                    k76 k76Var = (k76) b33Var.k(i89.a);
                    fk7 fk7VarA = hk7.a(50);
                    il5 il5Var2 = il5.b;
                    ll5 ll5VarN = k02.N(l68.j(il5Var2, 44.0f, 0.0f, 2), aq5Var2, 0.0f, 0.0f, b33Var, 54, 6);
                    if (z4) {
                        b33Var.b0(574187208);
                        b33Var.q(false);
                        ll5VarB = bi1.h(rr5.B(il5Var2, fk7VarA), k76Var.h, oz.z);
                        ll5Var = ll5VarN;
                        il5Var = il5Var2;
                        aq5Var = aq5Var2;
                    } else {
                        b33Var.b0(574189343);
                        ll5Var = ll5VarN;
                        il5Var = il5Var2;
                        aq5Var = aq5Var2;
                        ll5VarB = rr5.B(w43.c(il5Var, fk7VarA, m43.Z, null, b33Var, 390, 124), fk7VarA);
                        b33Var.q(false);
                    }
                    ll5 ll5VarG0 = rr5.g0(rw.D(ll5Var.c(ll5VarB), aq5Var, f13Var, null), 20.0f, 11.0f);
                    el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
                    int iHashCode = Long.hashCode(b33Var.U);
                    sb6 sb6VarM = b33Var.m();
                    ll5 ll5VarB2 = bi1.B(b33Var, ll5VarG0);
                    ff1.l.getClass();
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(p74.W0);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, t.O0, el7VarA);
                    nl8.B(b33Var, t.N0, sb6VarM);
                    nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var);
                    nl8.B(b33Var, t.M0, ll5VarB2);
                    if (hl3Var5 != null) {
                        b33Var.b0(1541806221);
                        il5 il5Var3 = il5Var;
                        hl3 hl3Var6 = hl3Var5;
                        fi3.a(hl3Var6, null, l68.m(il5Var, 18.0f), z4 ? k76Var.j : k76Var.e, b33Var, ((i3 >> 3) & 14) | 432, 0);
                        hl3Var4 = hl3Var6;
                        b33Var = b33Var;
                        d6.j(b33Var, l68.o(il5Var3, 8.0f));
                        b33Var.q(false);
                    } else {
                        hl3Var4 = hl3Var5;
                        b33Var.b0(1541957098);
                        b33Var.q(false);
                    }
                    b89 b89Var = ((dh9) b33Var.k(i89.b)).k;
                    b33 b33Var2 = b33Var;
                    z69.b(str2, null, z4 ? k76Var.j : k76Var.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89Var, b33Var2, i3 & 14, 0, 131066);
                    b33Var = b33Var2;
                    b33Var.q(true);
                    z3 = z4;
                    hl3Var3 = hl3Var4;
                } else {
                    b33Var.V();
                    hl3Var3 = hl3Var2;
                    z3 = z2;
                }
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    zb7VarU.d = new v13() { // from class: ec1
                        @Override // defpackage.v13
                        public final Object l(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            nc1.f(str, hl3Var3, z3, f13Var, (lf1) obj, o42.t0(i | 1), i2);
                            return dj9.a;
                        }
                    };
                    return;
                }
                return;
            }
            i3 |= 384;
            z2 = z;
            if ((i & 3072) == 0) {
            }
            if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU != null) {
            }
        }
        hl3Var2 = hl3Var;
        i4 = i2 & 4;
        if (i4 != 0) {
        }
        z2 = z;
        if ((i & 3072) == 0) {
        }
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
        }
    }

    public static final void g(m38 m38Var, ny3 ny3Var, f13 f13Var, String str, lf1 lf1Var, int i) {
        String str2;
        int i2;
        String str3;
        f13 f13Var2;
        ArrayList arrayList;
        Object obj;
        String str4;
        List list = m38Var.b;
        ny3Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1799783970);
        int i3 = i | (b33Var.i(m38Var) ? 4 : 2) | (b33Var.g(ny3Var) ? 32 : 16) | (b33Var.i(f13Var) ? 256 : 128) | 222208;
        if (b33Var.S(i3 & 1, (74899 & i3) != 74898)) {
            b33Var.X();
            if ((i & 1) == 0 || b33Var.B()) {
                i2 = i3 & (-7169);
                str3 = m38Var.e;
            } else {
                b33Var.V();
                i2 = i3 & (-7169);
                str3 = str;
            }
            b33Var.r();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                if (obj2 instanceof oc9) {
                    arrayList2.add(obj2);
                }
            }
            boolean z = !arrayList2.isEmpty() && arrayList2.size() == list.size();
            Object obj3 = kf1.a;
            if (z) {
                b33Var.b0(-1007149290);
                boolean zI = ((i2 & 112) == 32) | b33Var.i(arrayList2);
                Object objP = b33Var.P();
                if (zI || objP == obj3) {
                    objP = new r4(ny3Var, arrayList2, (byte) 24);
                    b33Var.k0(objP);
                }
                f13Var2 = (f13) objP;
                b33Var.q(false);
            } else {
                b33Var.b0(-1007101861);
                b33Var.q(false);
                f13Var2 = null;
            }
            String str5 = m38Var.a;
            if (str5 == null) {
                b33Var.b0(-1007077867);
                b33Var.q(false);
                arrayList = arrayList2;
                str4 = str3;
                obj = obj3;
            } else {
                b33Var.b0(-1007077866);
                arrayList = arrayList2;
                obj = obj3;
                gf8.w(str5, null, str3, f13Var2, f13Var, b33Var, (i2 << 9) & 458752, 10);
                str4 = str3;
                b33Var.q(false);
            }
            if (z) {
                b33Var.b0(-1006983595);
                h(arrayList, ny3Var, 0, false, false, b33Var, (i2 & 112) | 27648, 36);
                b33Var = b33Var;
                b33Var.q(false);
            } else {
                ArrayList arrayList3 = arrayList;
                b33Var.b0(-1006900577);
                z46 z46VarI = rr5.i(8.0f, 2);
                boolean zI2 = ((i2 & 112) == 32) | b33Var.i(m38Var) | b33Var.i(arrayList3);
                Object objP2 = b33Var.P();
                if (zI2 || objP2 == obj) {
                    objP2 = new s4((Object) m38Var, (Object) ny3Var, (Object) arrayList3, (byte) 11);
                    b33Var.k0(objP2);
                }
                e32.c(null, null, z46VarI, null, null, null, false, null, (h13) objP2, b33Var, 384, 507);
                b33Var = b33Var;
                b33Var.q(false);
            }
            str2 = str4;
        } else {
            b33Var.V();
            str2 = str;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new gh4((byte) 7, i, m38Var, ny3Var, f13Var, str2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void h(final ArrayList arrayList, final ny3 ny3Var, int i, final boolean z, final boolean z2, lf1 lf1Var, final int i2, final int i3) {
        int i4;
        ny3 ny3Var2;
        int i5;
        boolean z3;
        int i6;
        b33 b33Var;
        final int i7;
        zb7 zb7VarU;
        tr2 tr2VarE0;
        Object wb1Var;
        int i8;
        ny3Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(953538540);
        if ((i2 & 6) == 0) {
            i4 = ((i2 & 8) == 0 ? b33Var2.g(arrayList) : b33Var2.i(arrayList) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            ny3Var2 = ny3Var;
            i4 |= b33Var2.g(ny3Var2) ? 32 : 16;
        } else {
            ny3Var2 = ny3Var;
        }
        int i9 = i3 & 4;
        if (i9 == 0) {
            if ((i2 & 384) == 0) {
                i5 = i;
                i4 |= b33Var2.e(i5) ? 256 : 128;
            }
            if ((i2 & 3072) == 0) {
                i4 |= b33Var2.h(z) ? 2048 : 1024;
            }
            if ((i2 & 24576) != 0) {
                z3 = z2;
                i4 |= b33Var2.h(z3) ? 16384 : 8192;
            } else {
                z3 = z2;
            }
            i6 = i4 | 196608;
            if (b33Var2.S(i6 & 1, (74899 & i6) == 74898)) {
                b33Var = b33Var2;
                b33Var.V();
                i7 = i5;
            } else {
                if (i9 != 0) {
                    i5 = 4;
                }
                ArrayList arrayListC0 = i81.C0(arrayList, i5);
                float f = ((Configuration) b33Var2.k(ch.a)).screenWidthDp;
                float f2 = (0.475f * f) + 0.0f;
                if (d72.a(f2, 320.0f) < 0) {
                    f2 = (f * 0.9f) + 0.0f;
                }
                wb4 wb4VarA = yb4.a(0, 3, b33Var2);
                Object obj = kf1.a;
                if (z) {
                    b33Var2.b0(1522513696);
                    tr2VarE0 = s22.e0(wb4VarA, b33Var2);
                } else {
                    b33Var2.b0(1522517307);
                    jt1 jt1VarA = vf8.a(b33Var2);
                    boolean zG = b33Var2.g(jt1VarA);
                    Object objP = b33Var2.P();
                    if (zG || objP == obj) {
                        objP = new cw1(jt1VarA);
                        b33Var2.k0(objP);
                    }
                    tr2VarE0 = (cw1) objP;
                }
                b33Var2.q(false);
                boolean zI = b33Var2.i(arrayListC0) | b33Var2.d(f2) | ((i6 & 112) == 32) | ((i6 & 14) == 4 || ((i6 & 8) != 0 && b33Var2.i(arrayList))) | ((57344 & i6) == 16384) | ((i6 & 896) == 256) | ((i6 & 458752) == 131072);
                Object objP2 = b33Var2.P();
                if (zI || objP2 == obj) {
                    i8 = i5;
                    wb1Var = new wb1(f2, i8, ny3Var2, arrayListC0, arrayList, z3);
                    b33Var2.k0(wb1Var);
                } else {
                    wb1Var = objP2;
                    i8 = i5;
                }
                b33Var = b33Var2;
                e32.c(null, wb4VarA, null, null, null, tr2VarE0, false, null, (h13) wb1Var, b33Var, 0, 445);
                i7 = i8;
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new v13() { // from class: xb1
                    @Override // defpackage.v13
                    public final Object l(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        nc1.h(arrayList, ny3Var, i7, z, z2, (lf1) obj2, o42.t0(i2 | 1), i3);
                        return dj9.a;
                    }
                };
                return;
            }
            return;
        }
        i4 |= 384;
        i5 = i;
        if ((i2 & 3072) == 0) {
        }
        if ((i2 & 24576) != 0) {
        }
        i6 = i4 | 196608;
        if (b33Var2.S(i6 & 1, (74899 & i6) == 74898)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i(final oc9 oc9Var, final ny3 ny3Var, final List list, ll5 ll5Var, Integer num, boolean z, boolean z2, boolean z3, lf1 lf1Var, final int i, final int i2) {
        Integer num2;
        int i3;
        int i4;
        boolean z4;
        int i5;
        b33 b33Var;
        final boolean z5;
        final boolean z6;
        final Integer num3;
        final boolean z7;
        final ll5 ll5Var2;
        zb7 zb7VarU;
        fc5 fc5VarC;
        oc9Var.getClass();
        ny3Var.getClass();
        list.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(408810558);
        int i6 = i | (b33Var2.i(oc9Var) ? 4 : 2) | (b33Var2.g(ny3Var) ? 32 : 16) | (b33Var2.g(list) ? 256 : 128);
        int i7 = i6 | 3072;
        int i8 = i2 & 16;
        if (i8 != 0) {
            i3 = i6 | 27648;
            num2 = num;
        } else {
            num2 = num;
            i3 = i7 | (b33Var2.g(num2) ? 16384 : 8192);
        }
        int i9 = 196608 | i3;
        int i10 = i2 & 64;
        if (i10 != 0) {
            i9 = 1769472 | i3;
        } else {
            if ((i & 1572864) == 0) {
                i9 |= b33Var2.h(z) ? 1048576 : 524288;
            }
            int i11 = 12582912 | i9;
            i4 = i2 & 256;
            if (i4 != 0) {
                if ((i & 100663296) == 0) {
                    z4 = z3;
                    i11 |= b33Var2.h(z4) ? 67108864 : 33554432;
                }
                i5 = i11;
                if (b33Var2.S(i5 & 1, (i5 & 38347923) != 38347922)) {
                    final Integer num4 = i8 != 0 ? null : num2;
                    final boolean z8 = i10 != 0 ? false : z;
                    boolean z9 = i4 != 0 ? true : z4;
                    Object objP = b33Var2.P();
                    zh0 zh0Var = kf1.a;
                    if (objP == zh0Var) {
                        objP = n62.N(Boolean.FALSE);
                        b33Var2.k0(objP);
                    }
                    final zq5 zq5Var = (zq5) objP;
                    final dl7 dl7Var = (dl7) b33Var2.k(bl7.a);
                    th6 th6VarA = yw5.a();
                    final boolean zO0 = tt3.o0((th6VarA == null || (fc5VarC = th6VarA.c()) == null) ? null : fc5VarC.a, oc9Var.a);
                    final boolean zB = yw5.b();
                    boolean zI = b33Var2.i(oc9Var);
                    Object objP2 = b33Var2.P();
                    if (zI || objP2 == zh0Var) {
                        objP2 = new nb1(oc9Var, zq5Var, (byte) 0);
                        b33Var2.k0(objP2);
                    }
                    final f13 f13Var = (f13) objP2;
                    boolean zG = b33Var2.g(oc9Var);
                    Object objP3 = b33Var2.P();
                    if (zG || objP3 == zh0Var) {
                        e99 e99VarJ0 = o42.j0(96, oc9Var.f);
                        String strQ0 = e99VarJ0 != null ? o42.q0(e99VarJ0, 144) : null;
                        b33Var2.k0(strQ0);
                        objP3 = strQ0;
                    }
                    final String str = (String) objP3;
                    List list2 = oc9Var.c;
                    ArrayList arrayList = new ArrayList(j81.r0(list2, 10));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((fv) it.next()).a);
                    }
                    final String strN = y76.N(arrayList);
                    final String strL = l(oc9Var.e);
                    boolean z10 = z9;
                    j(oc9Var, ny3Var, z10, rw.Y(-513380918, new v13() { // from class: ob1
                        @Override // defpackage.v13
                        public final Object l(Object obj, Object obj2) {
                            lf1 lf1Var2 = (lf1) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            byte b = 0;
                            byte b2 = 1;
                            b33 b33Var3 = (b33) lf1Var2;
                            if (b33Var3.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                                oc9 oc9Var2 = oc9Var;
                                String str2 = oc9Var2.b;
                                Integer num5 = num4;
                                String strQ02 = strN;
                                String str3 = strL;
                                if (num5 == null) {
                                    if (strQ02.length() <= 0) {
                                        strQ02 = null;
                                    }
                                    strQ02 = i81.Q0(rt.J0(new String[]{strQ02, str3.length() > 0 ? str3 : null}), " • ", null, null, null, 62);
                                }
                                boolean z11 = zO0;
                                ll7 ll7Var = z11 ? ll7.Y : ll7.X;
                                String strValueOf = num5 != null ? String.valueOf(num5.intValue()) : null;
                                String str4 = (num5 == null || str3.length() <= 0) ? null : str3;
                                ce1 ce1VarY = rw.Y(-2083840498, new ge(dl7Var, oc9Var2, z8, b2), b33Var3);
                                ce1 ce1VarY2 = rw.Y(-1061694882, new ac1(str, z11, zB, b), b33Var3);
                                f13 f13Var2 = f13Var;
                                ny3 ny3Var2 = ny3Var;
                                ce1 ce1VarY3 = rw.Y(-610079737, new gh4(f13Var2, oc9Var2, ny3Var2, zq5Var, (byte) 6), b33Var3);
                                boolean zH = b33Var3.h(z11) | b33Var3.g(ny3Var2) | b33Var3.i(oc9Var2);
                                List list3 = list;
                                boolean zI2 = zH | b33Var3.i(list3);
                                Object objP4 = b33Var3.P();
                                if (zI2 || objP4 == kf1.a) {
                                    objP4 = new tb1(z11, ny3Var2, oc9Var2, list3);
                                    b33Var3.k0(objP4);
                                }
                                gf8.H(str2, strQ02, il5.b, ll7Var, false, strValueOf, str4, null, ce1VarY, ce1VarY2, ce1VarY3, f13Var2, (f13) objP4, b33Var3, 905969664, 6, 144);
                            } else {
                                b33Var3.V();
                            }
                            return dj9.a;
                        }
                    }, b33Var2), b33Var2, (i5 & 14) | 3072 | (i5 & 112) | ((i5 >> 18) & 896));
                    b33Var = b33Var2;
                    num3 = num4;
                    z7 = z10;
                    z5 = z8;
                    z6 = true;
                    ll5Var2 = il5.b;
                } else {
                    b33Var = b33Var2;
                    b33Var.V();
                    z5 = z;
                    z6 = z2;
                    num3 = num2;
                    z7 = z4;
                    ll5Var2 = ll5Var;
                }
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    zb7VarU.d = new v13() { // from class: pb1
                        @Override // defpackage.v13
                        public final Object l(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            nc1.i(oc9Var, ny3Var, list, ll5Var2, num3, z5, z6, z7, (lf1) obj, o42.t0(i | 1), i2);
                            return dj9.a;
                        }
                    };
                    return;
                }
                return;
            }
            i11 = 113246208 | i9;
            z4 = z3;
            i5 = i11;
            if (b33Var2.S(i5 & 1, (i5 & 38347923) != 38347922)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU != null) {
            }
        }
        int i112 = 12582912 | i9;
        i4 = i2 & 256;
        if (i4 != 0) {
        }
        z4 = z3;
        i5 = i112;
        if (b33Var2.S(i5 & 1, (i5 & 38347923) != 38347922)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02a1  */
    /* JADX WARN: Type inference failed for: r4v10, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void j(final oc9 oc9Var, final ny3 ny3Var, final boolean z, final ce1 ce1Var, lf1 lf1Var, final int i) {
        int i2;
        zb7 zb7VarU;
        v13 v13Var;
        int i3;
        hl3 hl3VarJ;
        String str;
        il5 il5Var;
        f13 f13Var;
        ne1 ne1Var;
        ne1 ne1Var2;
        ne1 ne1Var3;
        ne1 ne1Var4;
        zq5 zq5Var;
        Object obj;
        k76 k76Var;
        nb0 nb0Var;
        um umVar;
        Context context;
        boolean z2;
        ?? r4;
        Object obj2;
        boolean zI;
        Object objP;
        bf3 bf3Var = oz.z;
        oc9Var.getClass();
        ny3Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(508488224);
        if ((i & 6) == 0) {
            i2 = (b33Var.i(oc9Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var.g(ny3Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var.h(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= b33Var.i(ce1Var) ? 2048 : 1024;
        }
        if (b33Var.S(i2 & 1, (i2 & 1171) != 1170)) {
            Context context2 = (Context) b33Var.k(ch.b);
            if (!((Boolean) y76.D(context2).e.v1(cz4.x, b33Var, 0).getValue()).booleanValue() || !z) {
                int i4 = i2;
                b33Var.b0(23303226);
                ce1Var.l(b33Var, Integer.valueOf((i4 >> 9) & 14));
                b33Var.q(false);
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    final byte b = 0;
                    v13Var = new v13() { // from class: bc1
                        @Override // defpackage.v13
                        public final Object l(Object obj3, Object obj4) {
                            byte b2 = b;
                            dj9 dj9Var = dj9.a;
                            int i5 = i;
                            switch (b2) {
                                case 0:
                                    ((Integer) obj4).getClass();
                                    int iT0 = o42.t0(i5 | 1);
                                    nc1.j(oc9Var, ny3Var, z, ce1Var, (lf1) obj3, iT0);
                                    break;
                                default:
                                    ((Integer) obj4).getClass();
                                    int iT02 = o42.t0(i5 | 1);
                                    nc1.j(oc9Var, ny3Var, z, ce1Var, (lf1) obj3, iT02);
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    zb7VarU.d = v13Var;
                }
                return;
            }
            b33Var.b0(23341666);
            b33Var.q(false);
            Object objP2 = b33Var.P();
            Object obj3 = kf1.a;
            if (objP2 == obj3) {
                objP2 = rr5.a(0.0f);
                b33Var.k0(objP2);
            }
            um umVar2 = (um) objP2;
            Object objP3 = b33Var.P();
            if (objP3 == obj3) {
                objP3 = mj7.s0(b33Var);
                b33Var.k0(objP3);
            }
            im1 im1Var = (im1) objP3;
            zq5 zq5VarT = n62.T(oc9Var, b33Var);
            k76 k76Var2 = (k76) b33Var.k(i89.a);
            il5 il5Var2 = il5.b;
            ll5 ll5VarF = l68.f(il5Var2, 1.0f);
            nb0 nb0Var2 = t.j0;
            b85 b85VarC = de0.c(nb0Var2, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarF);
            ff1.l.getClass();
            b33Var.e0();
            boolean z3 = b33Var.T;
            f13 f13Var2 = p74.W0;
            if (z3) {
                b33Var.l(f13Var2);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var5 = t.O0;
            nl8.B(b33Var, ne1Var5, b85VarC);
            ne1 ne1Var6 = t.N0;
            nl8.B(b33Var, ne1Var6, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var7 = t.P0;
            nl8.B(b33Var, ne1Var7, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var8 = t.M0;
            nl8.B(b33Var, ne1Var8, ll5VarB);
            float fFloatValue = ((Number) umVar2.e()).floatValue();
            if (fFloatValue == 0.0f) {
                b33Var.b0(631376456);
                b33Var.q(false);
                i3 = i2;
                ne1Var = ne1Var6;
                k76Var = k76Var2;
                ne1Var2 = ne1Var8;
                ne1Var3 = ne1Var7;
                ne1Var4 = ne1Var5;
                f13Var = f13Var2;
                r4 = 0;
                umVar = umVar2;
                context = context2;
                zq5Var = zq5VarT;
                obj = obj3;
                nb0Var = nb0Var2;
                z2 = true;
                il5Var = il5Var2;
            } else {
                b33Var.b0(630806583);
                boolean z4 = fFloatValue > 0.0f;
                i3 = i2;
                ll5 ll5VarH = bi1.h(l68.h(l68.f(pe0.a.a(il5Var2, t.n0), 1.0f), 60.0f), z4 ? k76Var2.f : k76Var2.e, bf3Var);
                b85 b85VarC2 = de0.c(z4 ? t.m0 : t.o0, false);
                int iHashCode2 = Long.hashCode(b33Var.U);
                sb6 sb6VarM2 = b33Var.m();
                ll5 ll5VarB2 = bi1.B(b33Var, ll5VarH);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(f13Var2);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var5, b85VarC2);
                nl8.B(b33Var, ne1Var6, sb6VarM2);
                fo0.t(iHashCode2, b33Var, ne1Var7, b33Var);
                nl8.B(b33Var, ne1Var8, ll5VarB2);
                if (z4) {
                    hl3VarJ = n72.D();
                    e86 e86Var = di3.a;
                    str = "playlist_play";
                } else {
                    hl3VarJ = y32.J();
                    e86 e86Var2 = di3.a;
                    str = "queue_music";
                }
                hl3 hl3VarD = um2.d(hl3VarJ, str);
                il5Var = il5Var2;
                f13Var = f13Var2;
                ne1Var = ne1Var6;
                ne1Var2 = ne1Var8;
                ne1Var3 = ne1Var7;
                ne1Var4 = ne1Var5;
                zq5Var = zq5VarT;
                obj = obj3;
                k76Var = k76Var2;
                nb0Var = nb0Var2;
                umVar = umVar2;
                context = context2;
                z2 = true;
                r4 = 0;
                fi3.a(hl3VarD, null, l68.m(rr5.h0(il5Var2, 24.0f, 0.0f, 2), 30.0f), p81.c(k76Var2.a, 0.9f), b33Var, 432, 0);
                b33Var.q(true);
                b33Var.q(false);
            }
            boolean zI2 = b33Var.i(umVar);
            Object objP4 = b33Var.P();
            if (zI2) {
                obj2 = obj;
            } else {
                obj2 = obj;
                if (objP4 == obj2) {
                }
                ll5 ll5VarC = yd5.C(il5Var, (h13) objP4).c(fFloatValue != 0.0f ? il5Var : bi1.h(il5Var, k76Var.a, bf3Var));
                zI = b33Var.i(umVar) | b33Var.g(zq5Var) | ((i3 & 112) != 32 ? z2 : r4) | b33Var.i(context) | b33Var.i(im1Var);
                objP = b33Var.P();
                if (!zI || objP == obj2) {
                    Object lc1Var = new lc1(umVar, ny3Var, context, im1Var, zq5Var);
                    b33Var.k0(lc1Var);
                    objP = lc1Var;
                }
                ll5 ll5VarB3 = xt8.b(ll5VarC, dj9.a, (PointerInputEventHandler) objP);
                b85 b85VarC3 = de0.c(nb0Var, r4);
                int iHashCode3 = Long.hashCode(b33Var.U);
                sb6 sb6VarM3 = b33Var.m();
                ll5 ll5VarB4 = bi1.B(b33Var, ll5VarB3);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.n0();
                } else {
                    b33Var.l(f13Var);
                }
                nl8.B(b33Var, ne1Var4, b85VarC3);
                nl8.B(b33Var, ne1Var, sb6VarM3);
                fo0.t(iHashCode3, b33Var, ne1Var3, b33Var);
                nl8.B(b33Var, ne1Var2, ll5VarB4);
                ce1Var.l(b33Var, Integer.valueOf((i3 >> 9) & 14));
                b33Var.q(z2);
                b33Var.q(z2);
            }
            objP4 = new cc1(umVar, r4);
            b33Var.k0(objP4);
            ll5 ll5VarC2 = yd5.C(il5Var, (h13) objP4).c(fFloatValue != 0.0f ? il5Var : bi1.h(il5Var, k76Var.a, bf3Var));
            zI = b33Var.i(umVar) | b33Var.g(zq5Var) | ((i3 & 112) != 32 ? z2 : r4) | b33Var.i(context) | b33Var.i(im1Var);
            objP = b33Var.P();
            if (!zI) {
                Object lc1Var2 = new lc1(umVar, ny3Var, context, im1Var, zq5Var);
                b33Var.k0(lc1Var2);
                objP = lc1Var2;
                ll5 ll5VarB32 = xt8.b(ll5VarC2, dj9.a, (PointerInputEventHandler) objP);
                b85 b85VarC32 = de0.c(nb0Var, r4);
                int iHashCode32 = Long.hashCode(b33Var.U);
                sb6 sb6VarM32 = b33Var.m();
                ll5 ll5VarB42 = bi1.B(b33Var, ll5VarB32);
                b33Var.e0();
                if (b33Var.T) {
                }
                nl8.B(b33Var, ne1Var4, b85VarC32);
                nl8.B(b33Var, ne1Var, sb6VarM32);
                fo0.t(iHashCode32, b33Var, ne1Var3, b33Var);
                nl8.B(b33Var, ne1Var2, ll5VarB42);
                ce1Var.l(b33Var, Integer.valueOf((i3 >> 9) & 14));
                b33Var.q(z2);
                b33Var.q(z2);
            }
            zb7VarU.d = v13Var;
        }
        b33Var.V();
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            final byte b2 = 1;
            v13Var = new v13() { // from class: bc1
                @Override // defpackage.v13
                public final Object l(Object obj32, Object obj4) {
                    byte b22 = b2;
                    dj9 dj9Var = dj9.a;
                    int i5 = i;
                    switch (b22) {
                        case 0:
                            ((Integer) obj4).getClass();
                            int iT0 = o42.t0(i5 | 1);
                            nc1.j(oc9Var, ny3Var, z, ce1Var, (lf1) obj32, iT0);
                            break;
                        default:
                            ((Integer) obj4).getClass();
                            int iT02 = o42.t0(i5 | 1);
                            nc1.j(oc9Var, ny3Var, z, ce1Var, (lf1) obj32, iT02);
                            break;
                    }
                    return dj9Var;
                }
            };
            zb7VarU.d = v13Var;
        }
    }

    public static final void k(boolean z, f13 f13Var, oc9 oc9Var, ny3 ny3Var, lf1 lf1Var, int i) {
        int i2;
        f13 f13Var2;
        boolean z2;
        f13Var.getClass();
        oc9Var.getClass();
        ny3Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(326187423);
        if ((i & 6) == 0) {
            i2 = (b33Var.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var.i(f13Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var.i(oc9Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= b33Var.g(ny3Var) ? 2048 : 1024;
        }
        if (b33Var.S(i2 & 1, (i2 & 1171) != 1170)) {
            f13Var2 = f13Var;
            qv3.e(z, f13Var2, 0.0f, rw.Y(-1205375270, new z6(f13Var, (Object) ny3Var, (Object) oc9Var, (byte) 6), b33Var), b33Var, (i2 & 14) | 3072 | (i2 & 112));
            z2 = z;
        } else {
            f13Var2 = f13Var;
            z2 = z;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new q11(z2, f13Var2, oc9Var, ny3Var, i);
        }
    }

    public static final String l(Integer num) {
        if (num == null || num.intValue() <= 0) {
            return "";
        }
        int iIntValue = num.intValue() / 86400;
        int iIntValue2 = (num.intValue() % 86400) / 3600;
        int iIntValue3 = (num.intValue() % 3600) / 60;
        int iIntValue4 = num.intValue() % 60;
        return iIntValue > 0 ? String.format("%d:%02d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue3), Integer.valueOf(iIntValue4)}, 4)) : iIntValue2 > 0 ? String.format("%d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue3), Integer.valueOf(iIntValue4)}, 3)) : String.format("%d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue3), Integer.valueOf(iIntValue4)}, 2));
    }

    public static final void m(bq bqVar, String str) {
        str.getClass();
        rr5.Y(bqVar.b, null, null, new gb((Object) bqVar, (Object) str, (ek1) null, (byte) 4), 3);
    }

    public static final String n(sp5 sp5Var) {
        sp5Var.getClass();
        if (sp5Var instanceof oc9) {
            oc9 oc9Var = (oc9) sp5Var;
            List list = oc9Var.c;
            ArrayList arrayList = new ArrayList(j81.r0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((fv) it.next()).a);
            }
            String strN = y76.N(arrayList);
            if (strN.length() <= 0) {
                strN = null;
            }
            String strL = l(oc9Var.e);
            return i81.Q0(rt.J0(new String[]{strN, strL.length() > 0 ? strL : null}), " • ", null, null, null, 62);
        }
        if (sp5Var instanceof bc) {
            bc bcVar = (bc) sp5Var;
            List list2 = bcVar.c;
            ArrayList arrayList2 = new ArrayList(j81.r0(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((fv) it2.next()).a);
            }
            String strN2 = y76.N(arrayList2);
            if (strN2.length() <= 0) {
                strN2 = null;
            }
            Integer num = bcVar.d;
            return i81.Q0(rt.J0(new String[]{strN2, num != null ? String.valueOf(num.intValue()) : null}), " • ", null, null, null, 62);
        }
        if (sp5Var instanceof yt) {
            String str = ((yt) sp5Var).d;
            if (str != null) {
                if (a.d(rp8.D0(str).toString())) {
                    str = str;
                }
            }
            return str == null ? "" : str;
        }
        if (!(sp5Var instanceof nj6)) {
            k91.d();
            return null;
        }
        nj6 nj6Var = (nj6) sp5Var;
        fv fvVar = nj6Var.c;
        return i81.Q0(i81.s1(i81.w1(rt.J0(new String[]{fvVar != null ? fvVar.a : null, nj6Var.e}))), " • ", null, null, null, 62);
    }
}
