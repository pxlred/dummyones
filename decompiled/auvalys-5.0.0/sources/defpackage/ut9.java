package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ut9 implements View.OnApplyWindowInsetsListener {
    public b0a a = null;
    public final /* synthetic */ View b;
    public final /* synthetic */ kz5 c;

    public ut9(View view, kz5 kz5Var) {
        this.b = view;
        this.c = kz5Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        b0a b0aVarC = b0a.c(windowInsets, view);
        int i = Build.VERSION.SDK_INT;
        kz5 kz5Var = this.c;
        if (i < 30) {
            vt9.a(windowInsets, this.b);
            if (b0aVarC.equals(this.a)) {
                return kz5Var.c(view, b0aVarC).b();
            }
        }
        this.a = b0aVarC;
        b0a b0aVarC2 = kz5Var.c(view, b0aVarC);
        if (i >= 30) {
            return b0aVarC2.b();
        }
        int i2 = au9.a;
        view.requestApplyInsets();
        return b0aVarC2.b();
    }
}
