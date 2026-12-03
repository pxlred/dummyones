package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.net.Uri;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class a90 {
    public static final ArrayList a;

    static {
        nz7 nz7Var = new nz7();
        nz7Var.a(Integer.valueOf(R.string.settings_sec_backup), new w10((byte) 16));
        a = nz7Var.a;
    }

    public static final void a(yz7 yz7Var, lf1 lf1Var, int i) {
        int i2;
        Object y40Var;
        bq bqVar;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(91319011);
        byte b = 2;
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? b33Var.g(yz7Var) : b33Var.i(yz7Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        byte b2 = 1;
        byte b3 = 0;
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            wp7 wp7Var = yz7Var.a;
            bq bqVar2 = wp7Var.a;
            Context context = (Context) b33Var.k(ch.b);
            Object objP = b33Var.P();
            Object obj = kf1.a;
            if (objP == obj) {
                objP = n62.N(null);
                b33Var.k0(objP);
            }
            zq5 zq5Var = (zq5) objP;
            p9 p9Var = new p9("application/octet-stream");
            boolean zI = b33Var.i(context) | b33Var.i(bqVar2);
            Object objP2 = b33Var.P();
            if (zI || objP2 == obj) {
                objP2 = new y80(context, bqVar2, b3);
                b33Var.k0(objP2);
            }
            u55 u55VarI0 = k75.i0(p9Var, (h13) objP2, b33Var, 0);
            q9 q9Var = new q9(b3);
            boolean zI2 = b33Var.i(context) | b33Var.i(bqVar2);
            Object objP3 = b33Var.P();
            byte b4 = 6;
            if (zI2 || objP3 == obj) {
                objP3 = new s4(context, bqVar2, zq5Var, b4);
                b33Var.k0(objP3);
            }
            u55 u55VarI02 = k75.i0(q9Var, (h13) objP3, b33Var, 0);
            q9 q9Var2 = new q9(b3);
            boolean zI3 = b33Var.i(context) | b33Var.i(bqVar2);
            Object objP4 = b33Var.P();
            if (zI3 || objP4 == obj) {
                objP4 = new y80(context, bqVar2, b2);
                b33Var.k0(objP4);
            }
            u55 u55VarI03 = k75.i0(q9Var2, (h13) objP4, b33Var, 0);
            q9 q9Var3 = new q9(b3);
            boolean zI4 = b33Var.i(context) | b33Var.i(bqVar2);
            Object objP5 = b33Var.P();
            if (zI4 || objP5 == obj) {
                objP5 = new y80(context, bqVar2, b);
                b33Var.k0(objP5);
            }
            u55 u55VarI04 = k75.i0(q9Var3, (h13) objP5, b33Var, 0);
            q9 q9Var4 = new q9(b3);
            boolean zI5 = b33Var.i(context) | b33Var.i(bqVar2);
            Object objP6 = b33Var.P();
            byte b5 = 3;
            if (zI5 || objP6 == obj) {
                objP6 = new y80(context, bqVar2, b5);
                b33Var.k0(objP6);
            }
            am7.j(Integer.valueOf(R.string.settings_sec_backup), 0.0f, rw.Y(-1967903880, new z80((Object) context, (Object) u55VarI0, (Object) u55VarI02, (Object) u55VarI03, (Object) k75.i0(q9Var4, (h13) objP6, b33Var, 0), (Object) u55VarI04, (Object) wp7Var, (byte) 0), b33Var), b33Var, 384);
            Uri uri = (Uri) zq5Var.getValue();
            if (uri == null) {
                b33Var.b0(1773262662);
                b33Var.q(false);
                bqVar = bqVar2;
            } else {
                b33Var.b0(1773262663);
                String strI = un9.i(R.string.backup_restore_title, b33Var);
                String strI2 = un9.i(R.string.backup_restore_text, b33Var);
                String strI3 = un9.i(R.string.look_cancel, b33Var);
                Object objP7 = b33Var.P();
                if (objP7 == obj) {
                    objP7 = new v40((byte) 6);
                    b33Var.k0(objP7);
                }
                d22 d22Var = new d22(strI3, false, false, (f13) objP7, 126);
                String strI4 = un9.i(R.string.backup_restore_confirm, b33Var);
                boolean zI6 = b33Var.i(context) | b33Var.i(bqVar2) | b33Var.i(uri) | b33Var.i(wp7Var);
                Object objP8 = b33Var.P();
                if (zI6 || objP8 == obj) {
                    y40Var = new y40((Object) context, (Object) bqVar2, (Object) uri, (Object) wp7Var, (byte) 1);
                    bqVar = bqVar2;
                    b33Var.k0(y40Var);
                } else {
                    y40Var = objP8;
                    bqVar = bqVar2;
                }
                List listZ = r55.Z(d22Var, new d22(strI4, false, false, (f13) y40Var, 124));
                Object objP9 = b33Var.P();
                if (objP9 == obj) {
                    objP9 = new p(zq5Var, (byte) 28);
                    b33Var.k0(objP9);
                }
                f13 f13Var = (f13) objP9;
                e86 e86Var = di3.a;
                s22.a(strI, strI2, listZ, f13Var, wl1.f(null, "restore"), false, rr5.n, b33Var, 1575936, 32);
                b33Var = b33Var;
                b33Var.q(false);
            }
            int iOrdinal = c90.a().ordinal();
            if (iOrdinal == 0 || iOrdinal == 1) {
                b33Var.b0(1774414685);
                b33Var.q(false);
            } else if (iOrdinal == 2) {
                b33Var.b0(1858355783);
                v62.o(un9.i(R.string.backup_checking, b33Var), null, null, null, null, b33Var, 432, 24);
                b33Var.q(false);
            } else {
                if (iOrdinal != 3) {
                    throw yf9.c(b33Var, 1858352341, false);
                }
                b33Var.b0(1858359186);
                v62.o(un9.i(R.string.backup_restoring, b33Var), un9.i(R.string.backup_restoring_note, b33Var), null, null, null, b33Var, 384, 24);
                b33Var.q(false);
            }
            i52.e(bqVar, b33Var, 8);
            dt1.d(bqVar, b33Var, 8);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new w80(yz7Var, i, b3);
        }
    }
}
