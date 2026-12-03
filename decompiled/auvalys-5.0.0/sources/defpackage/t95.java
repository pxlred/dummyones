package defpackage;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class t95 implements Handler.Callback {
    public final Handler X;
    public final /* synthetic */ u95 Y;

    public t95(u95 u95Var, b95 b95Var) {
        this.Y = u95Var;
        Handler handlerM = ao9.m(this);
        this.X = handlerM;
        b95Var.B(this, handlerM);
    }

    public final void a(long j) {
        Surface surface;
        u95 u95Var = this.Y;
        ya4 ya4Var = u95Var.N1;
        if (this != u95Var.y2 || u95Var.R0 == null) {
            return;
        }
        if (j == Long.MAX_VALUE) {
            u95Var.y1 = true;
            return;
        }
        try {
            u95Var.D0(j);
            it9 it9Var = u95Var.t2;
            if (!it9Var.equals(it9.d) && !it9Var.equals(u95Var.u2)) {
                u95Var.u2 = it9Var;
                ya4Var.U(it9Var);
            }
            u95Var.A1.e++;
            fr9 fr9Var = u95Var.Q1;
            boolean z = fr9Var.e != 3;
            fr9Var.e = 3;
            fr9Var.l.getClass();
            fr9Var.g = ao9.L(SystemClock.elapsedRealtime());
            if (z && (surface = u95Var.d2) != null) {
                Handler handler = (Handler) ya4Var.X;
                if (handler != null) {
                    handler.post(new um0(ya4Var, surface, SystemClock.elapsedRealtime(), (byte) 3));
                }
                u95Var.g2 = true;
            }
            u95Var.i0(j);
        } catch (hk2 e) {
            u95Var.z1 = e;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        int i = message.arg1;
        int i2 = message.arg2;
        String str = ao9.a;
        a(((i & 4294967295L) << 32) | (4294967295L & i2));
        return true;
    }
}
