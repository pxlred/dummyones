package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sx7 implements Executor {
    public final Executor Y;
    public final ArrayDeque X = new ArrayDeque();
    public final og Z = new og(this, 8);
    public int h0 = 1;
    public long i0 = 0;

    public sx7(Executor executor) {
        executor.getClass();
        this.Y = executor;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        synchronized (this.X) {
            int i = this.h0;
            if (i != 4 && i != 3) {
                long j = this.i0;
                og ogVar = new og(runnable, (byte) 7);
                this.X.add(ogVar);
                this.h0 = 2;
                try {
                    this.Y.execute(this.Z);
                    if (this.h0 != 2) {
                        return;
                    }
                    synchronized (this.X) {
                        try {
                            if (this.i0 == j && this.h0 == 2) {
                                this.h0 = 3;
                            }
                        } finally {
                        }
                    }
                    return;
                } catch (Error | RuntimeException e) {
                    synchronized (this.X) {
                        try {
                            int i2 = this.h0;
                            boolean z = true;
                            if ((i2 != 1 && i2 != 2) || !this.X.removeLastOccurrence(ogVar)) {
                                z = false;
                            }
                            if (!(e instanceof RejectedExecutionException) || z) {
                                throw e;
                            }
                        } finally {
                        }
                    }
                    return;
                }
            }
            this.X.add(runnable);
        }
    }
}
