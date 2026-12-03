package defpackage;

import ai.onnxruntime.R;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class h2a {
    public static final ArrayList a;

    static {
        nz7 nz7Var = new nz7();
        nz7Var.a(Integer.valueOf(R.string.you_listen_group), new xu9((byte) 21));
        nz7Var.a(Integer.valueOf(R.string.you_search_group), new xu9((byte) 22));
        nz7Var.a(null, new xu9((byte) 23));
        a = nz7Var.a;
    }

    public static final void a(yz7 yz7Var, lf1 lf1Var, int i) {
        int i2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(738069960);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? b33Var.g(yz7Var) : b33Var.i(yz7Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            bq bqVar = yz7Var.a.a;
            aj0 aj0Var = bqVar.e;
            Object objP = b33Var.P();
            Object obj = kf1.a;
            if (objP == obj) {
                objP = mj7.s0(b33Var);
                b33Var.k0(objP);
            }
            im1 im1Var = (im1) objP;
            Object objP2 = b33Var.P();
            if (objP2 == obj) {
                objP2 = n62.N(0);
                b33Var.k0(objP2);
            }
            zq5 zq5Var = (zq5) objP2;
            am7.j(Integer.valueOf(R.string.you_listen_group), 0.0f, rw.Y(-1900941411, new oc8((Object) aj0Var, (Object) bqVar, (Object) zq5Var, (byte) 15), b33Var), b33Var, 384);
            am7.j(Integer.valueOf(R.string.you_search_group), 0.0f, rw.Y(1818496340, new g2a(aj0Var, zq5Var), b33Var), b33Var, 384);
            am7.j(null, 0.0f, rw.Y(1376741845, new y6(bqVar), b33Var), b33Var, 390);
            if (((Number) zq5Var.getValue()).intValue() != 0) {
                b33Var.b0(1905565739);
                int iIntValue = ((Number) zq5Var.getValue()).intValue();
                String strI = un9.i(iIntValue == 1 ? R.string.you_clear_listen_question : R.string.you_clear_search_question, b33Var);
                boolean zI = b33Var.i(im1Var) | b33Var.e(iIntValue) | b33Var.i(bqVar) | b33Var.i(aj0Var);
                Object objP3 = b33Var.P();
                if (zI || objP3 == obj) {
                    objP3 = new j07(im1Var, iIntValue, bqVar, aj0Var);
                    b33Var.k0(objP3);
                }
                f13 f13Var = (f13) objP3;
                Object objP4 = b33Var.P();
                if (objP4 == obj) {
                    objP4 = new gf9(zq5Var, (byte) 5);
                    b33Var.k0(objP4);
                }
                s22.d(null, strI, f13Var, (f13) objP4, null, null, false, b33Var, 3078, 240);
                b33Var.q(false);
            } else {
                b33Var.b0(1906717978);
                b33Var.q(false);
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new w80(yz7Var, i, (byte) 7);
        }
    }
}
