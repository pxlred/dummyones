package defpackage;

import android.R;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ud1 {
    public static final ViewGroup.LayoutParams a = new ViewGroup.LayoutParams(-2, -2);

    public static void a(td1 td1Var, ce1 ce1Var) {
        View childAt = ((ViewGroup) td1Var.getWindow().getDecorView().findViewById(R.id.content)).getChildAt(0);
        gf1 gf1Var = childAt instanceof gf1 ? (gf1) childAt : null;
        if (gf1Var != null) {
            gf1Var.setParentCompositionContext(null);
            gf1Var.setContent(ce1Var);
            return;
        }
        gf1 gf1Var2 = new gf1(td1Var);
        gf1Var2.setParentCompositionContext(null);
        gf1Var2.setContent(ce1Var);
        View decorView = td1Var.getWindow().getDecorView();
        if (jp8.e(decorView) == null) {
            decorView.setTag(ai.onnxruntime.R.id.view_tree_lifecycle_owner, td1Var);
        }
        if (lp8.e(decorView) == null) {
            decorView.setTag(ai.onnxruntime.R.id.view_tree_view_model_store_owner, td1Var);
        }
        if (c0a.i(decorView) == null) {
            decorView.setTag(ai.onnxruntime.R.id.view_tree_saved_state_registry_owner, td1Var);
        }
        td1Var.setContentView(gf1Var2, a);
    }
}
