package defpackage;

import android.os.Looper;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ni6 {
    public final mi6 a;
    public final ol2 b;
    public byte c;
    public Object d;
    public final Looper e;
    public boolean f;

    public ni6(ol2 ol2Var, mi6 mi6Var, la9 la9Var, int i, Looper looper) {
        this.b = ol2Var;
        this.a = mi6Var;
        this.e = looper;
    }

    public final synchronized void a(boolean z) {
        notifyAll();
    }

    public final void b() {
        w02.L(!this.f);
        this.f = true;
        ol2 ol2Var = this.b;
        if (!ol2Var.O0 && ol2Var.n0.getThread().isAlive()) {
            ol2Var.l0.c(14, this).b();
        } else {
            r55.p0("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            a(false);
        }
    }
}
