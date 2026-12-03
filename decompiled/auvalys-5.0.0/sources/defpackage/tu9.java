package defpackage;

import android.view.View;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tu9 implements View.OnAttachStateChangeListener {
    public og5 X;
    public yi8 Y;
    public su9 Z;
    public boolean h0;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        su9 su9Var = this.Z;
        if (su9Var == null) {
            return;
        }
        this.h0 = true;
        p77 p77Var = su9Var.X;
        yk3 yk3Var = su9Var.Y;
        k02.x(yk3Var, rr5.v(p77Var.b, (zl1) p77Var.a.c.getValue(), new n77(p77Var, yk3Var, null, (byte) 0), 2));
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        su9 su9Var = this.Z;
        if (su9Var != null) {
            ei4 ei4Var = su9Var.h0;
            su9Var.i0.j(null);
            r33 r33Var = su9Var.Z;
            if (r33Var != null && ei4Var != null) {
                ei4Var.f(r33Var);
            }
            if (ei4Var != null) {
                ei4Var.f(su9Var);
            }
        }
    }
}
