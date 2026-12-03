package defpackage;

import ai.onnxruntime.R;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dz9 extends gz9 {
    public static final PathInterpolator e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final on2 f = new on2();
    public static final DecelerateInterpolator g = new DecelerateInterpolator(1.5f);
    public static final AccelerateInterpolator h = new AccelerateInterpolator(1.5f);

    public static void f(hz9 hz9Var, View view) {
        d71 d71VarJ = j(view);
        if (d71VarJ != null) {
            d71VarJ.e(hz9Var);
            if (d71VarJ.X == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                f(hz9Var, viewGroup.getChildAt(i));
            }
        }
    }

    public static void g(View view, hz9 hz9Var, b0a b0aVar, boolean z) {
        d71 d71VarJ = j(view);
        if (d71VarJ != null) {
            d71VarJ.Y = b0aVar;
            if (!z) {
                d71VarJ.f(hz9Var);
                z = d71VarJ.X == 0;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                g(viewGroup.getChildAt(i), hz9Var, b0aVar, z);
            }
        }
    }

    public static void h(View view, b0a b0aVar, List list) {
        d71 d71VarJ = j(view);
        if (d71VarJ != null) {
            b0aVar = d71VarJ.g(b0aVar, list);
            if (d71VarJ.X == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                h(viewGroup.getChildAt(i), b0aVar, list);
            }
        }
    }

    public static void i(View view, hz9 hz9Var, ka4 ka4Var) {
        d71 d71VarJ = j(view);
        if (d71VarJ != null) {
            d71VarJ.h(hz9Var, ka4Var);
            if (d71VarJ.X == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                i(viewGroup.getChildAt(i), hz9Var, ka4Var);
            }
        }
    }

    public static d71 j(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof cz9) {
            return ((cz9) tag).a;
        }
        return null;
    }
}
