package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import java.util.UUID;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class mk {
    public static final rb2 a = new rb2(new w6((byte) 13), (byte) 0);
    public static final rb2 b = new rb2(new bv4((byte) 20), (byte) 0);

    /* JADX WARN: Removed duplicated region for block: B:103:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(vo6 vo6Var, f13 f13Var, wo6 wo6Var, ce1 ce1Var, lf1 lf1Var, int i, int i2) {
        int i3;
        f13 f13Var2;
        wo6 wo6Var2;
        f13 f13Var3;
        zb7 zb7VarU;
        int i4;
        String str;
        r02 r02Var;
        byte b2;
        y64 y64Var;
        vo6 vo6Var2 = vo6Var;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1772091631);
        if ((i & 6) == 0) {
            i3 = (b33Var.g(vo6Var2) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 == 0) {
            if ((i & 48) == 0) {
                f13Var2 = f13Var;
                i3 |= b33Var.i(f13Var2) ? 32 : 16;
            }
            if ((i & 384) != 0) {
                wo6Var2 = wo6Var;
                i3 |= b33Var.g(wo6Var2) ? 256 : 128;
            } else {
                wo6Var2 = wo6Var;
            }
            if ((i & 3072) == 0) {
                i3 |= b33Var.i(ce1Var) ? 2048 : 1024;
            }
            if (b33Var.S(i3 & 1, (i3 & 1171) == 1170)) {
                b33Var.V();
                f13Var3 = f13Var2;
            } else {
                f13 f13Var4 = i5 != 0 ? null : f13Var2;
                View view = (View) b33Var.k(ch.f);
                r02 r02Var2 = (r02) b33Var.k(jg1.i);
                String str2 = (String) b33Var.k(a);
                y64 y64Var2 = (y64) b33Var.k(jg1.o);
                z23 z23VarL0 = oz.L0(b33Var);
                zq5 zq5VarT = n62.T(ce1Var, b33Var);
                Object[] objArr = new Object[0];
                Object objP = b33Var.P();
                zh0 zh0Var = kf1.a;
                Object obj = objP;
                if (objP == zh0Var) {
                    w6 w6Var = new w6((byte) 12);
                    b33Var.k0(w6Var);
                    obj = w6Var;
                }
                UUID uuid = (UUID) f72.T(objArr, (f13) obj, b33Var, 48);
                boolean zBooleanValue = ((Boolean) b33Var.k(b)).booleanValue();
                Object objP2 = b33Var.P();
                if (objP2 == zh0Var) {
                    i4 = i3;
                    b2 = 0;
                    so6 so6Var = new so6(f13Var4, wo6Var2, str2, view, r02Var2, vo6Var2, uuid, zBooleanValue);
                    str = str2;
                    r02Var = r02Var2;
                    vo6Var2 = vo6Var2;
                    so6Var.n(z23VarL0, new ce1(-297523940, true, new bk(so6Var, zq5VarT, b2)));
                    b33Var.k0(so6Var);
                    objP2 = so6Var;
                } else {
                    i4 = i3;
                    str = str2;
                    r02Var = r02Var2;
                    b2 = 0;
                }
                so6 so6Var2 = (so6) objP2;
                int i6 = i4 & 112;
                int i7 = i4 & 896;
                int i8 = (b33Var.i(so6Var2) ? 1 : 0) | (i6 == 32 ? (byte) 1 : b2) | (i7 == 256 ? (byte) 1 : b2) | (b33Var.g(str) ? 1 : 0) | (b33Var.e(y64Var2.ordinal()) ? 1 : 0) | (b33Var.g(r02Var) ? 1 : 0);
                Object objP3 = b33Var.P();
                if (i8 != 0 || objP3 == zh0Var) {
                    objP3 = new ck((Object) so6Var2, (Object) f13Var4, (Object) wo6Var, (Object) str, (Object) y64Var2, (Object) r02Var, (byte) 0);
                    b33Var.k0(objP3);
                }
                mj7.R(so6Var2, (h13) objP3, b33Var);
                int i9 = (b33Var.i(so6Var2) ? 1 : 0) | (i6 == 32 ? (byte) 1 : b2) | (i7 == 256 ? (byte) 1 : b2) | (b33Var.g(str) ? 1 : 0) | (b33Var.e(y64Var2.ordinal()) ? 1 : 0) | (b33Var.g(r02Var) ? 1 : 0);
                Object objP4 = b33Var.P();
                if (i9 != 0 || objP4 == zh0Var) {
                    objP4 = new dk((Object) so6Var2, (Object) f13Var4, (Object) wo6Var, (Object) str, (Object) y64Var2, (Object) r02Var, (byte) 0);
                    y64Var = y64Var2;
                    b33Var.k0(objP4);
                } else {
                    y64Var = y64Var2;
                }
                mj7.e0((f13) objP4, b33Var);
                int i10 = (b33Var.i(so6Var2) ? 1 : 0) | ((i4 & 14) == 4 ? (byte) 1 : b2);
                Object objP5 = b33Var.P();
                Object obj2 = objP5;
                if (i10 != 0 || objP5 == zh0Var) {
                    y yVar = new y(so6Var2, vo6Var2, (byte) 16);
                    b33Var.k0(yVar);
                    obj2 = yVar;
                }
                mj7.R(vo6Var2, (h13) obj2, b33Var);
                boolean zI = b33Var.i(so6Var2);
                Object objP6 = b33Var.P();
                Object obj3 = objP6;
                if (zI || objP6 == zh0Var) {
                    k0 k0Var = new k0((Object) so6Var2, (ek1) null, (byte) 4);
                    b33Var.k0(k0Var);
                    obj3 = k0Var;
                }
                mj7.W(b33Var, (v13) obj3, so6Var2);
                boolean zI2 = b33Var.i(so6Var2);
                Object objP7 = b33Var.P();
                Object obj4 = objP7;
                if (zI2 || objP7 == zh0Var) {
                    ek ekVar = new ek(so6Var2, b2);
                    b33Var.k0(ekVar);
                    obj4 = ekVar;
                }
                ll5 ll5VarF0 = dt1.f0(il5.b, (h13) obj4);
                boolean zI3 = b33Var.i(so6Var2) | b33Var.e(y64Var.ordinal());
                Object objP8 = b33Var.P();
                Object obj5 = objP8;
                if (zI3 || objP8 == zh0Var) {
                    hk hkVar = new hk(so6Var2, y64Var, b2);
                    b33Var.k0(hkVar);
                    obj5 = hkVar;
                }
                b85 b85Var = (b85) obj5;
                int iHashCode = Long.hashCode(b33Var.U);
                sb6 sb6VarM = b33Var.m();
                ll5 ll5VarB = bi1.B(b33Var, ll5VarF0);
                ff1.l.getClass();
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(p74.W0);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, t.O0, b85Var);
                nl8.B(b33Var, t.N0, sb6VarM);
                nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                nl8.y(b33Var);
                nl8.B(b33Var, t.M0, ll5VarB);
                b33Var.q(true);
                f13Var3 = f13Var4;
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new fk((Object) vo6Var2, (Object) f13Var3, (Object) wo6Var, (Object) ce1Var, i, i2, (byte) 0);
                return;
            }
            return;
        }
        i3 |= 48;
        f13Var2 = f13Var;
        if ((i & 384) != 0) {
        }
        if ((i & 3072) == 0) {
        }
        if (b33Var.S(i3 & 1, (i3 & 1171) == 1170)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final boolean b(View view) {
        ViewGroup.LayoutParams layoutParams = view.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        return (layoutParams2 == null || (layoutParams2.flags & 8192) == 0) ? false : true;
    }
}
