package defpackage;

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qu9 implements ViewTreeObserver.OnPreDrawListener {
    public boolean X;
    public final /* synthetic */ w77 Y;
    public final /* synthetic */ ViewTreeObserver Z;
    public final /* synthetic */ dt0 h0;

    public qu9(w77 w77Var, ViewTreeObserver viewTreeObserver, dt0 dt0Var) {
        this.Y = w77Var;
        this.Z = viewTreeObserver;
        this.h0 = dt0Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        w77 w77Var = this.Y;
        e68 e68VarB = w77Var.b();
        if (e68VarB != null) {
            ViewTreeObserver viewTreeObserver = this.Z;
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this);
            } else {
                w77Var.b.getViewTreeObserver().removeOnPreDrawListener(this);
            }
            if (!this.X) {
                this.X = true;
                this.h0.u(e68VarB);
            }
        }
        return true;
    }
}
