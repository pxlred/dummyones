package defpackage;

import android.view.KeyEvent;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class f54 extends kl5 implements e54 {
    public h13 s0;
    public h13 t0;

    @Override // defpackage.e54
    public final boolean S(KeyEvent keyEvent) {
        h13 h13Var = this.s0;
        if (h13Var != null) {
            return ((Boolean) h13Var.b(new b54(keyEvent))).booleanValue();
        }
        return false;
    }

    @Override // defpackage.e54
    public final boolean z(KeyEvent keyEvent) {
        h13 h13Var = this.t0;
        if (h13Var != null) {
            return ((Boolean) h13Var.b(new b54(keyEvent))).booleanValue();
        }
        return false;
    }
}
