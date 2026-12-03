package defpackage;

import android.os.Build;
import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kr implements j42 {
    public final /* synthetic */ ei4 a;
    public final /* synthetic */ xm b;
    public final /* synthetic */ View c;
    public final /* synthetic */ zq d;
    public final /* synthetic */ Window e;

    public kr(ei4 ei4Var, xm xmVar, View view, zq zqVar, Window window) {
        this.a = ei4Var;
        this.b = xmVar;
        this.c = view;
        this.d = zqVar;
        this.e = window;
    }

    @Override // defpackage.j42
    public final void a() {
        this.a.f(this.b);
        View view = this.c;
        view.getViewTreeObserver().removeOnWindowFocusChangeListener(this.d);
        tc7 tc7Var = new tc7(view);
        int i = Build.VERSION.SDK_INT;
        Window window = this.e;
        (i >= 35 ? new e0a(window, tc7Var, (byte) 1) : i >= 30 ? new c0a(window, tc7Var, (byte) 1) : new c0a(window, tc7Var, (byte) 0)).u();
    }
}
