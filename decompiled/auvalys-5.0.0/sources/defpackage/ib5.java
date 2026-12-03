package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ib5 implements IBinder.DeathRecipient {
    public final aa5 a = new aa5(this);
    public hv1 b;
    public z95 c;
    public final Handler d;
    public final /* synthetic */ jb5 e;

    public ib5(jb5 jb5Var, Looper looper) {
        this.e = jb5Var;
        this.d = new Handler(looper, new al4(this, (byte) 2));
    }

    public final void a(boolean z) {
        y95 y95Var = this.e.b;
        y95Var.getClass();
        w02.L(Looper.myLooper() == y95Var.e.getLooper());
        w95 w95Var = y95Var.d;
        new Bundle().putBoolean("androidx.media3.session.ARGUMENT_CAPTIONING_ENABLED", z);
        w95Var.v(new ey7("androidx.media3.session.SESSION_COMMAND_ON_CAPTIONING_ENABLED_CHANGED", Bundle.EMPTY));
    }

    public final void b(zg6 zg6Var) {
        jb5 jb5Var = this.e;
        na6 na6Var = jb5Var.n;
        jb5Var.n = new na6((l78) na6Var.c, jb5.X0(zg6Var), (xc5) na6Var.e, (List) na6Var.f, (CharSequence) na6Var.g, na6Var.a, na6Var.b, (Bundle) na6Var.h);
        e();
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        c(8, null);
    }

    public final void c(int i, Object obj) {
        hv1 hv1Var = this.b;
        if (hv1Var != null) {
            hv1Var.obtainMessage(i, obj).sendToTarget();
        }
    }

    public final void d(Handler handler) {
        if (handler != null) {
            hv1 hv1Var = new hv1(this, handler.getLooper());
            this.b = hv1Var;
            hv1Var.b = true;
        } else {
            hv1 hv1Var2 = this.b;
            if (hv1Var2 != null) {
                hv1Var2.b = false;
                hv1Var2.removeCallbacksAndMessages(null);
                this.b = null;
            }
        }
    }

    public final void e() {
        Handler handler = this.d;
        if (handler.hasMessages(1)) {
            return;
        }
        handler.sendEmptyMessageDelayed(1, this.e.h);
    }
}
