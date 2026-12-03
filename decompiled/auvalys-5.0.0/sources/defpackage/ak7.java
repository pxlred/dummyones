package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ak7 {
    public final dp5 a;
    public final Executor b;
    public final AtomicBoolean c;

    public ak7(dp5 dp5Var, Executor executor) {
        dp5Var.getClass();
        this.a = dp5Var;
        this.b = executor;
        this.c = new AtomicBoolean(true);
    }

    public final void a(int i) {
        if (this.c.get()) {
            try {
                this.b.execute(new tl(this, i, (byte) 6));
            } catch (RejectedExecutionException unused) {
                o32.e0("RotationProvider", "Failed to execute the command. Maybe the executor has been shutdown.");
            }
        }
    }
}
