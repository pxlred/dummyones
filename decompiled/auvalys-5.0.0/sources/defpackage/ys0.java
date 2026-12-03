package defpackage;

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ys0 implements zs0 {
    public final /* synthetic */ byte X;
    public final Object Y;

    public /* synthetic */ ys0(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }

    @Override // defpackage.zs0
    public final void b(Throwable th) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                ((ScheduledFuture) obj).cancel(false);
                break;
            case 1:
                ((h13) obj).b(th);
                break;
            default:
                ((m42) obj).a();
                break;
        }
    }

    public final String toString() {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                return "CancelFutureOnCancel[" + ((ScheduledFuture) obj) + ']';
            case 1:
                return "CancelHandler.UserSupplied[" + ((h13) obj).getClass().getSimpleName() + '@' + dt1.a0(this) + ']';
            default:
                return "DisposeOnCancel[" + ((m42) obj) + ']';
        }
    }
}
