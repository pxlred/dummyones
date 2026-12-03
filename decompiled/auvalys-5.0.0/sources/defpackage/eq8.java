package defpackage;

import android.os.SystemClock;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class eq8 {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public boolean f;
    public long g;
    public final /* synthetic */ go0 h;

    public eq8(go0 go0Var, int i) {
        this.h = go0Var;
        this.a = i;
    }

    public final void a() {
        go0 go0Var = this.h;
        dx8 dx8Var = (dx8) go0Var.g;
        el2 el2Var = (el2) go0Var.b;
        if (!el2Var.h0()) {
            if (this.f) {
                dx8Var.g(2);
            }
            this.f = false;
            return;
        }
        la9 la9VarV0 = el2Var.v0();
        Object objL = la9VarV0.p() ? null : la9VarV0.l(el2Var.z());
        int iL0 = el2Var.l0();
        int iL = el2Var.L();
        long jK0 = el2Var.K0();
        if (objL != null && iL0 == -1) {
            jK0 -= ao9.Z(la9VarV0.g(objL, (ia9) go0Var.f).e);
        }
        ((zw8) go0Var.e).getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.f;
        int i = this.a;
        if (z && Objects.equals(objL, this.b) && iL0 == this.c && iL == this.d && jK0 == this.e) {
            if (jElapsedRealtime - this.g >= i) {
                ((yk2) go0Var.d).a.w1(new hk2(2, new hq8(2, i), 1003));
                return;
            }
            return;
        }
        this.f = true;
        this.g = jElapsedRealtime;
        this.b = objL;
        this.c = iL0;
        this.d = iL;
        this.e = jK0;
        dx8Var.g(2);
        dx8Var.i(2, i);
    }
}
