package defpackage;

import android.os.MessageQueue;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class k25 implements MessageQueue.IdleHandler {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dt0 b;

    public /* synthetic */ k25(dt0 dt0Var, byte b) {
        this.a = b;
        this.b = dt0Var;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public final boolean queueIdle() {
        byte b = this.a;
        dj9 dj9Var = dj9.a;
        dt0 dt0Var = this.b;
        switch (b) {
            case 0:
                if (dt0Var.p() instanceof mw5) {
                    dt0Var.u(dj9Var);
                    break;
                }
                break;
            case 1:
                if (dt0Var.p() instanceof mw5) {
                    dt0Var.u(dj9Var);
                    break;
                }
                break;
            default:
                if (dt0Var.p() instanceof mw5) {
                    dt0Var.u(dj9Var);
                    break;
                }
                break;
        }
        return false;
    }
}
