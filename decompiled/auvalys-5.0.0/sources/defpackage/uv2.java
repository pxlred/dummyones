package defpackage;

import android.view.View;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uv2 extends kl5 implements iv2 {
    @Override // defpackage.iv2
    public final void R(ev2 ev2Var) {
        View viewG = y32.G(this);
        ev2Var.e(this.X.r0 && y32.G(this).hasFocusable());
        View viewFindFocus = viewG.findFocus();
        if (viewFindFocus != null) {
            ev2Var.f(su2.a(viewFindFocus, viewG));
        }
    }
}
