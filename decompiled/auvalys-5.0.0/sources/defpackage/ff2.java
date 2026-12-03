package defpackage;

import android.util.Log;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ff2 implements lh6 {
    public boolean X;
    public final /* synthetic */ el2 Y;

    public ff2(el2 el2Var) {
        this.Y = el2Var;
    }

    @Override // defpackage.lh6
    public final void d(vf6 vf6Var) {
        vf6Var.getClass();
        if (this.X) {
            return;
        }
        this.X = true;
        Log.w("AuvalysPoster", "enhance preview effect failed, playing plain", vf6Var);
        el2 el2Var = this.Y;
        try {
            el2Var.stop();
            el2Var.t1(ge2.X);
            el2Var.c();
            el2Var.V(true);
        } catch (Throwable unused) {
        }
    }
}
