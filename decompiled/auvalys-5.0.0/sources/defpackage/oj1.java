package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.os.Build;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class oj1 {
    public static final xz7 a;

    static {
        hl3 hl3Var = tq1.p;
        e86 e86Var = di3.a;
        a = new xz7("general", pz7.Y, R.string.settings_part_general, wl1.f(hl3Var, "settings"), 10, null, s22.m0(new aa1((byte) 25)), s38.c, 32);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x011d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(int i, lf1 lf1Var) {
        Object obj;
        boolean z;
        Object obj2;
        Object objP;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(4975007);
        if (b33Var.S(i & 1, i != 0)) {
            Context context = (Context) b33Var.k(ch.b);
            aj0 aj0Var = y76.D(context).e;
            pj8 pj8VarV1 = aj0Var.v1(jj1.c, b33Var, 0);
            Object objP2 = b33Var.P();
            Object obj3 = kf1.a;
            Object obj4 = objP2;
            if (objP2 == obj3) {
                Object objN = n62.N(Boolean.FALSE);
                b33Var.k0(objN);
                obj4 = objN;
            }
            zq5 zq5Var = (zq5) obj4;
            String strI = un9.i(R.string.look_system_default, b33Var);
            boolean z2 = Build.VERSION.SDK_INT >= 33;
            String strI2 = un9.i(R.string.look_app_language, b33Var);
            e86 e86Var = di3.a;
            hl3 hl3VarF = wl1.f(null, "globe");
            if (!z2) {
                String str = (String) pj8VarV1.getValue();
                strB = rp8.e0(str) ? null : str;
                strB = strB != null ? z4a.b(strB) : strI;
            }
            boolean zI = b33Var.i(context);
            Object objP3 = b33Var.P();
            Object obj5 = objP3;
            if (zI || objP3 == obj3) {
                Object qbVar = new qb(z2, context, zq5Var, (byte) 1);
                b33Var.k0(qbVar);
                obj5 = qbVar;
            }
            am7.i(strI2, null, hl3VarF, false, (f13) obj5, strB, null, null, 0, 0, 0L, false, null, b33Var, 0, 0, 65450);
            if (((Boolean) zq5Var.getValue()).booleanValue()) {
                b33Var.b0(-2112510483);
                String strI3 = un9.i(R.string.look_app_language, b33Var);
                ArrayList arrayListB1 = i81.b1(r55.Y(""), z4a.b);
                String str2 = (String) pj8VarV1.getValue();
                gc1 gc1Var = new gc1(strI, (byte) 3);
                boolean zI2 = b33Var.i(aj0Var) | b33Var.i(context);
                Object objP4 = b33Var.P();
                if (zI2) {
                    obj = obj3;
                } else {
                    obj = obj3;
                    if (objP4 != obj) {
                        z = false;
                        obj2 = objP4;
                    }
                    h13 h13Var = (h13) obj2;
                    objP = b33Var.P();
                    Object obj6 = objP;
                    if (objP == obj) {
                        Object za0Var = new za0(zq5Var, (byte) 16);
                        b33Var.k0(za0Var);
                        obj6 = za0Var;
                    }
                    s22.c(strI3, arrayListB1, str2, gc1Var, h13Var, (f13) obj6, null, b33Var, 196608, 64);
                    b33Var.q(z);
                }
                z = false;
                Object mj1Var = new mj1(aj0Var, context, false ? 1 : 0);
                b33Var.k0(mj1Var);
                obj2 = mj1Var;
                h13 h13Var2 = (h13) obj2;
                objP = b33Var.P();
                Object obj62 = objP;
                if (objP == obj) {
                }
                s22.c(strI3, arrayListB1, str2, gc1Var, h13Var2, (f13) obj62, null, b33Var, 196608, 64);
                b33Var.q(z);
            } else {
                b33Var.b0(-2111905053);
                b33Var.q(false);
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ne1(i, (byte) 10);
        }
    }

    public static final void b(yz7 yz7Var, lf1 lf1Var, int i) {
        int i2;
        wp7 wp7Var = yz7Var.a;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1989713614);
        byte b = 4;
        byte b2 = 2;
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? b33Var.g(yz7Var) : b33Var.i(yz7Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        byte b3 = 1;
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            Context context = (Context) b33Var.k(ch.b);
            aj0 aj0Var = wp7Var.a.e;
            String strI = un9.i(R.string.explore_set_system, b33Var);
            ll5 ll5VarJ0 = rr5.j0(st3.N(il5.b, st3.E(b33Var), false, 14), 0.0f, 0.0f, 0.0f, wp7Var.h.a() + 16.0f + 0.0f, 7);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarJ0);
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
            am7.j(Integer.valueOf(R.string.settings_sec_language), 0.0f, rw.Y(1542918215, new i(aj0Var, strI, (byte) 22), b33Var), b33Var, 384);
            am7.j(Integer.valueOf(R.string.settings_sec_content), 0.0f, rw.Y(1187765744, new pt0(aj0Var, (byte) 3), b33Var), b33Var, 384);
            am7.j(Integer.valueOf(R.string.settings_sec_home), 0.0f, rw.Y(882131215, new pt0(aj0Var, b), b33Var), b33Var, 384);
            am7.j(Integer.valueOf(R.string.settings_sec_library), 0.0f, rw.Y(576496686, new pt0(aj0Var, b3), b33Var), b33Var, 384);
            am7.j(Integer.valueOf(R.string.explore_set_artist_page), 0.0f, rw.Y(270862157, new pt0(aj0Var, b2), b33Var), b33Var, 384);
            if (Build.VERSION.SDK_INT >= 31) {
                b33Var.b0(-792844248);
                am7.j(Integer.valueOf(R.string.settings_sec_links), 0.0f, rw.Y(-1711122356, new o(context, (byte) 1), b33Var), b33Var, 384);
                b33Var.q(false);
            } else {
                b33Var.b0(-792661658);
                b33Var.q(false);
            }
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new w80(yz7Var, i, (byte) 1);
        }
    }
}
