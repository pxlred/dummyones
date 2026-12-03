package defpackage;

import android.view.WindowInsetsController;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class e0a extends c0a {
    @Override // defpackage.c0a
    public final void p(boolean z) {
        ((WindowInsetsController) this.c).setSystemBarsAppearance(z ? 16 : 0, 16);
    }

    @Override // defpackage.c0a
    public final void q(boolean z) {
        ((WindowInsetsController) this.c).setSystemBarsAppearance(z ? 8 : 0, 8);
    }

    @Override // defpackage.c0a
    public final void r() {
        ((WindowInsetsController) this.c).setSystemBarsBehavior(2);
    }
}
