package defpackage;

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class wt9 {
    public static b0a a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        b0a b0aVarC = b0a.c(rootWindowInsets, null);
        yz9 yz9Var = b0aVarC.a;
        yz9Var.y(b0aVarC);
        View rootView = view.getRootView();
        yz9Var.d(rootView);
        yz9Var.p(rootView);
        yz9Var.q();
        return b0aVarC;
    }
}
