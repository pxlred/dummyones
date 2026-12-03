package defpackage;

import android.content.res.TypedArray;
import android.media.Image;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class q28 implements i36 {
    public final i36 X;
    public final z44 Y;
    public final f13 Z;
    public final ky h0 = rw.t(false);

    public q28(i36 i36Var, z44 z44Var, f13 f13Var) {
        this.X = i36Var;
        this.Y = z44Var;
        this.Z = f13Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static q28 d(q28 q28Var) {
        int i;
        int i2;
        q28 q28Var2;
        su7 su7Var = new su7((byte) 13);
        if (q28Var.h0.b()) {
            q28Var2 = null;
        } else {
            z44 z44Var = q28Var.Y;
            my myVar = (my) z44Var.Z;
            do {
                i = myVar.a;
                i2 = i == 0 ? 0 : i + 1;
            } while (!my.b.compareAndSet(myVar, i, i2));
            if ((i2 != 0 ? (i36) z44Var.Y : null) != null) {
                q28Var2 = new q28(q28Var.X, q28Var.Y, su7Var);
            }
        }
        if (q28Var2 != null) {
            return q28Var2;
        }
        qi0.p("Required value was null.");
        return null;
    }

    @Override // defpackage.ll3, java.lang.AutoCloseable
    public final void close() throws Exception {
        boolean zIsTerminated;
        if (this.h0.a()) {
            z44 z44Var = this.Y;
            if (my.b.decrementAndGet((my) z44Var.Z) == 0) {
                ((b41) py.b.getAndSet((py) z44Var.h0, null)).getClass();
                AutoCloseable autoCloseable = (i36) z44Var.Y;
                if (autoCloseable instanceof AutoCloseable) {
                    autoCloseable.close();
                } else if (autoCloseable instanceof ExecutorService) {
                    ExecutorService executorService = (ExecutorService) autoCloseable;
                    if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated = executorService.isTerminated())) {
                        executorService.shutdown();
                        boolean z = false;
                        while (!zIsTerminated) {
                            try {
                                zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                            } catch (InterruptedException unused) {
                                if (!z) {
                                    executorService.shutdownNow();
                                    z = true;
                                }
                            }
                        }
                        if (z) {
                            Thread.currentThread().interrupt();
                        }
                    }
                } else if (autoCloseable instanceof TypedArray) {
                    ((TypedArray) autoCloseable).recycle();
                } else if (autoCloseable instanceof MediaMetadataRetriever) {
                    ((MediaMetadataRetriever) autoCloseable).release();
                } else if (autoCloseable instanceof MediaDrm) {
                    ((MediaDrm) autoCloseable).release();
                } else {
                    w57.a();
                }
            }
            f13 f13Var = this.Z;
            if (f13Var != null) {
                f13Var.a();
            }
        }
    }

    @Override // defpackage.tj9
    public final Object e(Class cls) {
        if (this.h0.b()) {
            return null;
        }
        if (cls.equals(q28.class) || cls.equals(i36.class) || cls.equals(ml3.class)) {
            return this;
        }
        if (!cls.equals(Image.class)) {
            return this.X.e(cls);
        }
        throw new UnsupportedOperationException("Cannot unwrap " + this + " as android.media.Image. Use setFinalizer instead and close all outstanding references.");
    }

    public final String toString() {
        return this.X.toString();
    }
}
