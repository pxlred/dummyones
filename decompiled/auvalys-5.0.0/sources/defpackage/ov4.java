package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ov4 {
    public static final rb2 a = new rb2(new bv4((byte) 4), (byte) 0);

    public static tz5 a(lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        tz5 tz5Var = (tz5) b33Var.k(a);
        Object obj = null;
        if (tz5Var == null) {
            b33Var.b0(1208426157);
            View view = (View) b33Var.k(ch.f);
            view.getClass();
            while (true) {
                if (view == null) {
                    tz5Var = null;
                    break;
                }
                Object tag = view.getTag(R.id.view_tree_on_back_pressed_dispatcher_owner);
                tz5 tz5Var2 = tag instanceof tz5 ? (tz5) tag : null;
                if (tz5Var2 != null) {
                    tz5Var = tz5Var2;
                    break;
                }
                Object objD = lo8.d(view);
                view = objD instanceof View ? (View) objD : null;
            }
        } else {
            b33Var.b0(1208423708);
        }
        b33Var.q(false);
        if (tz5Var != null) {
            b33Var.b0(1208423789);
            b33Var.q(false);
            return tz5Var;
        }
        b33Var.b0(1208428160);
        Context baseContext = (Context) b33Var.k(ch.b);
        while (true) {
            if (!(baseContext instanceof ContextWrapper)) {
                break;
            }
            if (baseContext instanceof tz5) {
                obj = baseContext;
                break;
            }
            baseContext = ((ContextWrapper) baseContext).getBaseContext();
        }
        tz5 tz5Var3 = (tz5) obj;
        b33Var.q(false);
        return tz5Var3;
    }
}
