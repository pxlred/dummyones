package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class q83 extends bm1 implements zz1 {
    public final Handler Z;
    public final String h0;
    public final boolean i0;
    public final q83 j0;

    public q83(Handler handler, String str, boolean z) {
        this.Z = handler;
        this.h0 = str;
        this.i0 = z;
        this.j0 = z ? this : new q83(handler, str, true);
    }

    @Override // defpackage.bm1
    public final void C0(zl1 zl1Var, Runnable runnable) {
        if (this.Z.post(runnable)) {
            return;
        }
        G0(zl1Var, runnable);
    }

    @Override // defpackage.bm1
    public final boolean E0(zl1 zl1Var) {
        return (this.i0 && tt3.o0(Looper.myLooper(), this.Z.getLooper())) ? false : true;
    }

    @Override // defpackage.bm1
    public final bm1 F0(int i) {
        w02.G(i);
        return this;
    }

    public final void G0(zl1 zl1Var, Runnable runnable) {
        y12.K(zl1Var, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        px1 px1Var = w32.a;
        mw1.Z.C0(zl1Var, runnable);
    }

    @Override // defpackage.zz1
    public final m42 H(long j, final Runnable runnable, zl1 zl1Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.Z.postDelayed(runnable, j)) {
            return new m42() { // from class: p83
                @Override // defpackage.m42
                public final void a() {
                    this.X.Z.removeCallbacks(runnable);
                }
            };
        }
        G0(zl1Var, runnable);
        return gw5.X;
    }

    @Override // defpackage.zz1
    public final void b0(long j, dt0 dt0Var) {
        vp2 vp2Var = new vp2((Object) dt0Var, (Object) this, (byte) 4);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.Z.postDelayed(vp2Var, j)) {
            dt0Var.s(new jr2(this, vp2Var, (byte) 11));
        } else {
            G0(dt0Var.i0, vp2Var);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof q83)) {
            return false;
        }
        q83 q83Var = (q83) obj;
        return q83Var.Z == this.Z && q83Var.i0 == this.i0;
    }

    public final int hashCode() {
        return (this.i0 ? 1231 : 1237) ^ System.identityHashCode(this.Z);
    }

    @Override // defpackage.bm1
    public final String toString() {
        q83 q83Var;
        String str;
        px1 px1Var = w32.a;
        q83 q83Var2 = q55.a;
        if (this == q83Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                q83Var = q83Var2.j0;
            } catch (UnsupportedOperationException unused) {
                q83Var = null;
            }
            str = this == q83Var ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.h0;
        if (string == null) {
            string = this.Z.toString();
        }
        return this.i0 ? wl1.n(string, ".immediate") : string;
    }

    public q83(Handler handler) {
        this(handler, null, false);
    }
}
