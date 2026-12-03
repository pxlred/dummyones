package defpackage;

import java.net.SocketTimeoutException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lg3 extends yx {
    public final /* synthetic */ mg3 n;

    public lg3(mg3 mg3Var) {
        this.n = mg3Var;
    }

    @Override // defpackage.yx
    public final void k() {
        this.n.e(9);
        fg3 fg3Var = this.n.b;
        synchronized (fg3Var) {
            long j = fg3Var.s0;
            long j2 = fg3Var.r0;
            if (j < j2) {
                return;
            }
            fg3Var.r0 = j2 + 1;
            fg3Var.t0 = System.nanoTime() + 1000000000;
            fg3Var.l0.c(new cg3(u06.s(new StringBuilder(), fg3Var.Z, " ping"), fg3Var, (byte) 0), 0L);
        }
    }

    public final void l() {
        if (j()) {
            throw new SocketTimeoutException("timeout");
        }
    }
}
