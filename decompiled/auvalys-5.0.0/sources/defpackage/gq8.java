package defpackage;

import android.os.SystemClock;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gq8 {
    public final int a;
    public int b;
    public boolean c;
    public long d;
    public final /* synthetic */ go0 e;

    public gq8(go0 go0Var, int i) {
        this.e = go0Var;
        this.a = i;
    }

    public final void a() {
        go0 go0Var = this.e;
        dx8 dx8Var = (dx8) go0Var.g;
        el2 el2Var = (el2) go0Var.b;
        int iT0 = el2Var.t0();
        if (!el2Var.s() || el2Var.i() == 1 || el2Var.i() == 4 || iT0 == 0 || iT0 == 1) {
            if (this.c) {
                dx8Var.g(4);
            }
            this.c = false;
            return;
        }
        ((zw8) go0Var.e).getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.c;
        int i = this.a;
        if (z && this.b == iT0) {
            if (jElapsedRealtime - this.d >= i) {
                ((yk2) go0Var.d).a.w1(new hk2(2, new hq8(4, i), 1003));
                return;
            }
            return;
        }
        this.c = true;
        this.d = jElapsedRealtime;
        this.b = iT0;
        dx8Var.g(4);
        dx8Var.i(4, i);
    }
}
