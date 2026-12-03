package defpackage;

import android.os.SystemClock;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dq8 {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public long f;
    public boolean g;
    public long h;
    public final /* synthetic */ go0 i;

    public dq8(go0 go0Var, int i) {
        this.i = go0Var;
        this.a = i;
    }

    public final void a() {
        Object obj;
        go0 go0Var = this.i;
        dx8 dx8Var = (dx8) go0Var.g;
        el2 el2Var = (el2) go0Var.b;
        if (el2Var.i() != 2 || !el2Var.s() || el2Var.t0() != 0) {
            if (this.g) {
                dx8Var.g(1);
            }
            this.g = false;
            return;
        }
        la9 la9VarV0 = el2Var.v0();
        Object objL = la9VarV0.p() ? null : la9VarV0.l(el2Var.z());
        int iL0 = el2Var.l0();
        int iL = el2Var.L();
        long jB0 = el2Var.b0();
        long jMax = Math.max(0L, el2Var.o() - Math.max(0L, jB0 - el2Var.K0()));
        if (objL != null && iL0 == -1) {
            jB0 -= ao9.Z(la9VarV0.g(objL, (ia9) go0Var.f).e);
        }
        ((zw8) go0Var.e).getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.g;
        int i = this.a;
        if (z && Objects.equals(objL, this.b) && iL0 == this.c && iL == this.d) {
            obj = objL;
            if (jB0 == this.e && jMax == this.f) {
                if (jElapsedRealtime - this.h >= i) {
                    ((yk2) go0Var.d).a.w1(new hk2(2, new hq8(1, i), 1003));
                    return;
                }
                return;
            }
        } else {
            obj = objL;
        }
        this.g = true;
        this.h = jElapsedRealtime;
        this.b = obj;
        this.c = iL0;
        this.d = iL;
        this.e = jB0;
        this.f = jMax;
        dx8Var.g(1);
        dx8Var.i(1, i);
    }
}
