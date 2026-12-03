package defpackage;

import android.os.Handler;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gg2 implements lh6 {
    public final /* synthetic */ ck1 X;
    public final /* synthetic */ bq Y;
    public final /* synthetic */ el2 Z;

    public gg2(ck1 ck1Var, bq bqVar, el2 el2Var) {
        this.X = ck1Var;
        this.Y = bqVar;
        this.Z = el2Var;
    }

    @Override // defpackage.lh6
    public final void U(boolean z) {
        Handler handler = ig2.e;
        td2 td2Var = ig2.g;
        handler.removeCallbacks(td2Var);
        if (z) {
            handler.postDelayed(td2Var, 10000L);
        } else {
            ig2 ig2Var = ig2.a;
            ig2.d();
        }
    }

    @Override // defpackage.lh6
    public final void p(int i, fc5 fc5Var) {
        String str;
        ig2.f = false;
        if (fc5Var == null || (str = fc5Var.a) == null) {
            return;
        }
        rr5.Y(this.X, null, null, new yb((Object) str, (Object) this.Y, (Object) this.Z, (ek1) null, (byte) 11), 3);
    }
}
