package defpackage;

import android.util.Log;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class z18 implements lh6 {
    public final /* synthetic */ a28 X;

    public z18(a28 a28Var) {
        this.X = a28Var;
    }

    @Override // defpackage.lh6
    public final void d(vf6 vf6Var) {
        vf6Var.getClass();
        Log.w("AuvalysVideo", "preview failed", vf6Var);
        a28 a28Var = this.X;
        a28Var.y.setValue(Boolean.FALSE);
        b86 b86Var = a28Var.x;
        b86Var.i(b86Var.h() + 1);
    }
}
