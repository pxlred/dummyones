package defpackage;

import android.os.SystemClock;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fq8 {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public boolean e;
    public long f;
    public final /* synthetic */ go0 g;

    public fq8(go0 go0Var, int i) {
        this.g = go0Var;
        this.a = i;
    }

    public final void a() {
        long duration;
        go0 go0Var = this.g;
        ia9 ia9Var = (ia9) go0Var.f;
        dx8 dx8Var = (dx8) go0Var.g;
        el2 el2Var = (el2) go0Var.b;
        la9 la9VarV0 = el2Var.v0();
        Object objL = la9VarV0.p() ? null : la9VarV0.l(el2Var.z());
        int iL0 = el2Var.l0();
        int iL = el2Var.L();
        long jK0 = el2Var.K0();
        if (objL == null || iL0 != -1) {
            duration = iL0 != -1 ? el2Var.getDuration() : -9223372036854775807L;
        } else {
            la9VarV0.g(objL, ia9Var);
            jK0 -= ao9.Z(ia9Var.e);
            duration = ao9.Z(ia9Var.d);
        }
        boolean zH0 = el2Var.h0();
        if (!zH0 || duration == -9223372036854775807L || jK0 < duration) {
            dx8Var.g(3);
            if (zH0 && duration != -9223372036854775807L) {
                dx8Var.i(3, (int) Math.ceil((duration - jK0) / el2Var.d().a));
            }
            this.e = false;
            return;
        }
        ((zw8) go0Var.e).getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.e;
        int i = this.a;
        if (z && Objects.equals(objL, this.b) && iL0 == this.c && iL == this.d) {
            if (jElapsedRealtime - this.f >= i) {
                ((yk2) go0Var.d).a.w1(new hk2(2, new hq8(3, i), 1003));
                return;
            }
            return;
        }
        this.e = true;
        this.f = jElapsedRealtime;
        this.b = objL;
        this.c = iL0;
        this.d = iL;
        dx8Var.g(3);
        dx8Var.i(3, i);
    }
}
