package defpackage;

import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class a45 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public final /* synthetic */ View j0;
    public final /* synthetic */ boolean k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a45(View view, boolean z, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.j0 = view;
        this.k0 = z;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 0:
                ((a45) o(ek1Var, im1Var)).q(dj9Var);
                break;
            default:
                ((a45) o(ek1Var, im1Var)).q(dj9Var);
                break;
        }
        return dj9Var;
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                return new a45(this.j0, this.k0, ek1Var, (byte) 0);
            default:
                return new a45(this.j0, this.k0, ek1Var, (byte) 1);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        g22 g22Var;
        Window window;
        Window window2;
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        boolean z = this.k0;
        View view = this.j0;
        switch (b) {
            case 0:
                x32.R(obj);
                ViewParent parent = view.getParent();
                g22Var = parent instanceof g22 ? (g22) parent : null;
                if (g22Var != null && (window = g22Var.q0) != null) {
                    window.setDimAmount(0.0f);
                    tc7 tc7Var = new tc7(view);
                    int i = Build.VERSION.SDK_INT;
                    c0a e0aVar = i >= 35 ? new e0a(window, tc7Var, (byte) 1) : i >= 30 ? new c0a(window, tc7Var, (byte) 1) : new c0a(window, tc7Var, (byte) 0);
                    boolean z2 = !z;
                    e0aVar.q(z2);
                    e0aVar.p(z2);
                    break;
                }
                break;
            default:
                x32.R(obj);
                ViewParent parent2 = view.getParent();
                g22Var = parent2 instanceof g22 ? (g22) parent2 : null;
                if (g22Var != null && (window2 = g22Var.q0) != null) {
                    tc7 tc7Var2 = new tc7(view);
                    int i2 = Build.VERSION.SDK_INT;
                    (i2 >= 35 ? new e0a(window2, tc7Var2, (byte) 1) : i2 >= 30 ? new c0a(window2, tc7Var2, (byte) 1) : new c0a(window2, tc7Var2, (byte) 0)).q(!z);
                    break;
                }
                break;
        }
        return dj9Var;
    }
}
