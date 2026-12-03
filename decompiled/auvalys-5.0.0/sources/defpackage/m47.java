package defpackage;

import android.os.Build;
import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class m47 implements ks2 {
    public final /* synthetic */ Window X;
    public final /* synthetic */ View Y;
    public final /* synthetic */ vc7 Z;
    public final /* synthetic */ boolean h0;
    public final /* synthetic */ ej6 i0;

    public m47(Window window, View view, vc7 vc7Var, boolean z, ej6 ej6Var) {
        this.X = window;
        this.Y = view;
        this.Z = vc7Var;
        this.h0 = z;
        this.i0 = ej6Var;
    }

    @Override // defpackage.ks2
    public final Object h(Object obj, ek1 ek1Var) {
        boolean zBooleanValue = ((Boolean) ((g76) obj).X).booleanValue();
        vc7 vc7Var = this.Z;
        View view = this.Y;
        Window window = this.X;
        if (zBooleanValue) {
            tc7 tc7Var = new tc7(view);
            int i = Build.VERSION.SDK_INT;
            (i >= 35 ? new e0a(window, tc7Var, (byte) 1) : i >= 30 ? new c0a(window, tc7Var, (byte) 1) : new c0a(window, tc7Var, (byte) 0)).q(false);
            vc7Var.X = true;
        } else if (vc7Var.X) {
            vc7Var.X = false;
            o47.v(window, view, this.h0, this.i0);
        }
        return dj9.a;
    }
}
