package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kd9 implements Executor {
    public final Executor X;
    public Runnable Z;
    public final ArrayDeque Y = new ArrayDeque();
    public final Object h0 = new Object();

    public kd9(Executor executor) {
        this.X = executor;
    }

    public final void a() {
        synchronized (this.h0) {
            Object objPoll = this.Y.poll();
            Runnable runnable = (Runnable) objPoll;
            this.Z = runnable;
            if (objPoll != null) {
                this.X.execute(runnable);
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        synchronized (this.h0) {
            this.Y.offer(new vl5((Object) runnable, (Object) this, (byte) 17));
            if (this.Z == null) {
                a();
            }
        }
    }
}
