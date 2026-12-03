package defpackage;

import ai.onnxruntime.R;
import android.view.View;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class nv4 {
    public static final rb2 a = new rb2(new bv4((byte) 3), (byte) 0);

    public static st5 a(lf1 lf1Var) {
        st5 st5Var;
        b33 b33Var = (b33) lf1Var;
        st5 st5Var2 = (st5) b33Var.k(a);
        if (st5Var2 != null) {
            b33Var.b0(950834231);
            b33Var.q(false);
            return st5Var2;
        }
        b33Var.b0(950836184);
        View view = (View) b33Var.k(ch.f);
        view.getClass();
        while (true) {
            st5Var = null;
            if (view == null) {
                break;
            }
            Object tag = view.getTag(R.id.view_tree_navigation_event_dispatcher_owner);
            st5 st5Var3 = tag instanceof st5 ? (st5) tag : null;
            if (st5Var3 != null) {
                st5Var = st5Var3;
                break;
            }
            Object objD = lo8.d(view);
            view = objD instanceof View ? (View) objD : null;
        }
        b33Var.q(false);
        return st5Var;
    }
}
