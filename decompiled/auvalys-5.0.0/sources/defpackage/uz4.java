package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Log;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uz4 implements ol9 {
    public final oj8 X;
    public final rm9 Y;
    public ul9 Z;
    public final boolean h0;
    public volatile boolean i0;
    public volatile boolean j0;
    public final AtomicInteger k0;
    public final bq5 l0;
    public final AtomicInteger m0;
    public ed1 n0;
    public pz1 o0;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public uz4(lp0 lp0Var, oj8 oj8Var, rm9 rm9Var, gb1 gb1Var) {
        boolean z;
        oj8Var.getClass();
        rm9Var.getClass();
        gb1Var.getClass();
        this.X = oj8Var;
        this.Y = rm9Var;
        if (lp0Var != null) {
            lp0.i.getClass();
            CameraCharacteristics.Key key = CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES;
            key.getClass();
            int[] iArr = (int[]) ((uk0) lp0Var).h(key);
            z = iArr == null ? false : rt.t0(6, iArr);
        }
        this.h0 = z;
        this.k0 = new AtomicInteger(0);
        this.l0 = new bq5(-1);
        this.m0 = new AtomicInteger(-1);
        if (z) {
            gb1Var.a(new tz4(this), rm9Var.d);
        }
    }

    public final void a(List list) {
        if (this.h0) {
            if (list.isEmpty()) {
                this.o0 = l6a.b(Boolean.FALSE);
            } else {
                this.o0 = rr5.v(this.Y.e, null, new c7((Object) this, (Object) list, (ek1) null, (byte) 26), 3);
            }
        }
    }

    @Override // defpackage.ol9
    public final void b(ul9 ul9Var) {
        this.Z = ul9Var;
        if (this.i0) {
            if (ul9Var != null) {
                d(true, false);
            } else {
                c(this.l0, 0);
            }
        }
    }

    public final void c(bq5 bq5Var, int i) {
        if (this.j0 && i == -1) {
            i = 0;
        }
        if (this.m0.getAndSet(i) != i) {
            if (kl8.p()) {
                bq5Var.i(Integer.valueOf(i));
            } else {
                bq5Var.g(Integer.valueOf(i));
            }
        }
    }

    public final ed1 d(boolean z, boolean z2) {
        if (o32.P(3, "CXCP")) {
            Log.d("CXCP", "LowLightBoostControl#setLowLightBoostAsync: lowLightBoost = " + z);
        }
        ed1 ed1Var = new ed1();
        if (this.h0) {
            rr5.Y(this.Y.e, null, null, new fr1((ek1) null, this, ed1Var, z, z2), 3);
            return ed1Var;
        }
        ed1Var.q0(new IllegalStateException("Low Light Boost is not supported!"));
        return ed1Var;
    }

    @Override // defpackage.ol9
    public final void reset() {
        this.k0.set(0);
        this.j0 = false;
        ed1 ed1Var = this.n0;
        if (ed1Var != null) {
            wl1.u(ed1Var, "There is a new enableLowLightBoost being set");
        }
        this.n0 = null;
        d(false, true);
    }
}
