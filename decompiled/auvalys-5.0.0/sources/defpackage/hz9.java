package defpackage;

import ai.onnxruntime.R;
import android.os.Build;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hz9 {
    public gz9 a;

    public hz9(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new fz9(hr9.j(i, interpolator, j));
        } else {
            this.a = new dz9(i, interpolator, j);
        }
    }

    public static void a(View view, d71 d71Var) {
        if (Build.VERSION.SDK_INT >= 30) {
            view.setWindowInsetsAnimationCallback(d71Var != null ? new ez9(d71Var) : null);
            return;
        }
        PathInterpolator pathInterpolator = dz9.e;
        View.OnApplyWindowInsetsListener cz9Var = d71Var != null ? new cz9(view, d71Var) : null;
        view.setTag(R.id.tag_window_insets_animation_callback, cz9Var);
        if (view.getTag(R.id.tag_compat_insets_dispatch) == null && view.getTag(R.id.tag_on_apply_window_listener) == null) {
            view.setOnApplyWindowInsetsListener(cz9Var);
        }
    }
}
