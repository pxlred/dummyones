package defpackage;

import android.os.Build;
import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class pc2 extends oc2 {
    @Override // defpackage.nc2
    public void b(yw8 yw8Var, yw8 yw8Var2, Window window, View view, boolean z, boolean z2) {
        yw8Var.getClass();
        yw8Var2.getClass();
        window.getClass();
        view.getClass();
        lo8.g(window, false);
        window.setStatusBarColor(yw8Var.a(z));
        window.setNavigationBarColor(yw8Var2.a(z2));
        window.setStatusBarContrastEnforced(false);
        window.setNavigationBarContrastEnforced(yw8Var2.c == 0);
        tc7 tc7Var = new tc7(view);
        int i = Build.VERSION.SDK_INT;
        c0a e0aVar = i >= 35 ? new e0a(window, tc7Var, (byte) 1) : i >= 30 ? new c0a(window, tc7Var, (byte) 1) : new c0a(window, tc7Var, (byte) 0);
        e0aVar.q(!z);
        e0aVar.p(!z2);
    }
}
