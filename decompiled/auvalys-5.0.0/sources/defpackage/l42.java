package defpackage;

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class l42 implements m42 {
    public final ScheduledFuture X;

    public l42(ScheduledFuture scheduledFuture) {
        this.X = scheduledFuture;
    }

    @Override // defpackage.m42
    public final void a() {
        this.X.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.X + ']';
    }
}
