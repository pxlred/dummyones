package defpackage;

import android.os.SystemClock;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lf6 implements lh6 {
    public final /* synthetic */ mf6 X;

    public lf6(mf6 mf6Var) {
        this.X = mf6Var;
    }

    @Override // defpackage.lh6
    public final void U(boolean z) {
        mf6 mf6Var = this.X;
        long j = mf6Var.g;
        if (z) {
            if (j < 0) {
                mf6Var.g = SystemClock.elapsedRealtime();
            }
        } else if (j >= 0) {
            mf6Var.f = (SystemClock.elapsedRealtime() - mf6Var.g) + mf6Var.f;
            mf6Var.g = -1L;
        }
    }

    @Override // defpackage.lh6
    public final void p(int i, fc5 fc5Var) {
        mf6 mf6Var = this.X;
        mf6Var.b();
        mf6Var.a(fc5Var);
    }
}
