package defpackage;

import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class b80 {
    public final aj0 a;
    public final sz5 b;

    /* JADX WARN: Multi-variable type inference failed */
    public b80(aj0 aj0Var, sz5 sz5Var) {
        this.a = aj0Var;
        this.b = sz5Var;
        if ((aj0Var == null ? sz5Var : aj0Var) != null) {
            return;
        }
        qi0.n("At least one dispatcher (NavigationEventDispatcher or OnBackPressedDispatcher) must be non-null.");
        throw null;
    }

    public final void a(z3 z3Var) {
        aj0 aj0Var = this.a;
        if (aj0Var != null) {
            aj0.O(aj0Var, (z70) z3Var.b);
            return;
        }
        sz5 sz5Var = this.b;
        if (sz5Var == null) {
            qi0.p("Unreachable");
            return;
        }
        a80 a80Var = (a80) z3Var.a;
        a80Var.getClass();
        nz5 nz5Var = new nz5(a80Var, new oz5(a80Var, null));
        a80Var.a.add(nz5Var);
        aj0.O(sz5Var.a(), nz5Var);
    }

    public final void b(z3 z3Var) throws Exception {
        boolean zIsTerminated;
        if (this.a != null) {
            ((z70) z3Var.b).e();
            return;
        }
        if (this.b == null) {
            qi0.p("Unreachable");
            return;
        }
        a80 a80Var = (a80) z3Var.a;
        ArrayList arrayList = a80Var.a;
        CopyOnWriteArrayList copyOnWriteArrayList = a80Var.c;
        Iterator it = copyOnWriteArrayList.iterator();
        it.getClass();
        while (true) {
            int i = 0;
            if (!it.hasNext()) {
                copyOnWriteArrayList.clear();
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((nz5) obj).e();
                }
                arrayList.clear();
                return;
            }
            AutoCloseable autoCloseable = (AutoCloseable) it.next();
            if (autoCloseable instanceof AutoCloseable) {
                autoCloseable.close();
            } else if (autoCloseable instanceof ExecutorService) {
                ExecutorService executorService = (ExecutorService) autoCloseable;
                if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated = executorService.isTerminated())) {
                    executorService.shutdown();
                    while (!zIsTerminated) {
                        try {
                            zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                        } catch (InterruptedException unused) {
                            if (i == 0) {
                                executorService.shutdownNow();
                                i = 1;
                            }
                        }
                    }
                    if (i != 0) {
                        Thread.currentThread().interrupt();
                    }
                }
            } else if (autoCloseable instanceof TypedArray) {
                ((TypedArray) autoCloseable).recycle();
            } else if (autoCloseable instanceof MediaMetadataRetriever) {
                ((MediaMetadataRetriever) autoCloseable).release();
            } else {
                if (!(autoCloseable instanceof MediaDrm)) {
                    w57.a();
                    return;
                }
                ((MediaDrm) autoCloseable).release();
            }
        }
    }
}
