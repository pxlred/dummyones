package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import com.auvalys.music.feature.widget.Widget1x1Provider;
import com.auvalys.music.feature.widget.Widget2x2Provider;
import com.auvalys.music.feature.widget.Widget2x4Provider;
import com.auvalys.music.feature.widget.Widget4x1Provider;
import com.auvalys.music.feature.widget.Widget4x2Provider;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ny9 {
    public static final List a = r55.Z(new g76("4×2", Widget4x2Provider.class), new g76("2×2", Widget2x2Provider.class), new g76("4×1", Widget4x1Provider.class), new g76("2×4", Widget2x4Provider.class), new g76("1×1", Widget1x1Provider.class));

    public static final void a(int i, lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(700369109);
        if (b33Var.S(i & 1, i != 0)) {
            Context context = (Context) b33Var.k(ch.b);
            Object objP = b33Var.P();
            Object obj = kf1.a;
            if (objP == obj) {
                objP = n62.N(Boolean.FALSE);
                b33Var.k0(objP);
            }
            zq5 zq5Var = (zq5) objP;
            e86 e86Var = di3.a;
            hl3 hl3VarF = wl1.f(null, "apps");
            Object objP2 = b33Var.P();
            if (objP2 == obj) {
                objP2 = new gf9(zq5Var, (byte) 2);
                b33Var.k0(objP2);
            }
            am7.a(R.string.settings_widget_add, null, hl3VarF, false, null, null, (f13) objP2, b33Var, 100663296, 250);
            if (((Boolean) zq5Var.getValue()).booleanValue()) {
                b33Var.b0(-254785304);
                String strI = un9.i(R.string.settings_widget_size, b33Var);
                oq6 oq6Var = new oq6((byte) 21);
                boolean zI = b33Var.i(context);
                Object objP3 = b33Var.P();
                if (zI || objP3 == obj) {
                    objP3 = new o40(context, (byte) 10);
                    b33Var.k0(objP3);
                }
                h13 h13Var = (h13) objP3;
                Object objP4 = b33Var.P();
                if (objP4 == obj) {
                    objP4 = new gf9(zq5Var, (byte) 3);
                    b33Var.k0(objP4);
                }
                s22.c(strI, a, null, oq6Var, h13Var, (f13) objP4, null, b33Var, 196992, 64);
                b33Var.q(false);
            } else {
                b33Var.b0(-254534483);
                b33Var.q(false);
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new mh8(i, (byte) 18);
        }
    }
}
