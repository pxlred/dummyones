package defpackage;

import android.os.Handler;
import android.os.SystemClock;
import android.view.Surface;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class q95 implements et9 {
    public final /* synthetic */ u95 b;

    public q95(u95 u95Var) {
        this.b = u95Var;
    }

    @Override // defpackage.et9
    public final void b() {
        u95 u95Var = this.b;
        Surface surface = u95Var.d2;
        if (surface != null) {
            ya4 ya4Var = u95Var.N1;
            Handler handler = (Handler) ya4Var.X;
            if (handler != null) {
                handler.post(new um0(ya4Var, surface, SystemClock.elapsedRealtime(), (byte) 3));
            }
            u95Var.g2 = true;
        }
    }

    @Override // defpackage.et9
    public final void c() {
        u95 u95Var = this.b;
        if (u95Var.d2 != null) {
            u95Var.S0(0, 1);
        }
    }

    @Override // defpackage.et9
    public final void d(gt9 gt9Var) {
        jx2 jx2Var = gt9Var.X;
        u95 u95Var = this.b;
        u95Var.z1 = u95Var.e(gt9Var, jx2Var, false, 7001);
    }

    @Override // defpackage.et9
    public final void e() {
        il2 il2Var = this.b.N0;
        if (il2Var != null) {
            il2Var.a();
        }
    }

    @Override // defpackage.et9
    public final void a(it9 it9Var) {
    }
}
