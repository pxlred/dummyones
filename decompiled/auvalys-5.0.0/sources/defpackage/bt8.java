package defpackage;

import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bt8 implements AutoCloseable {
    public final sn8 X;
    public final a07 Y;
    public final mr0 Z;
    public final Map h0;
    public final Object i0;
    public final LinkedHashMap j0;
    public final LinkedHashMap k0;
    public boolean l0;
    public boolean m0;

    public bt8(sn8 sn8Var, or1 or1Var, mr0 mr0Var, Map map) {
        or1Var.getClass();
        map.getClass();
        this.X = sn8Var;
        this.Y = or1Var;
        this.Z = mr0Var;
        this.h0 = map;
        this.i0 = new Object();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            ((ok3) entry.getValue()).getClass();
            linkedHashMap.put(key, null);
        }
        this.j0 = linkedHashMap;
        this.k0 = new LinkedHashMap();
        this.l0 = true;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        boolean zIsTerminated;
        synchronized (this.i0) {
            if (this.m0) {
                return;
            }
            this.m0 = true;
            this.j0.clear();
            List<AutoCloseable> listS1 = i81.s1(this.k0.values());
            this.k0.clear();
            for (AutoCloseable autoCloseable : listS1) {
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

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0048, code lost:
    
        r1 = defpackage.he2.X;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d() {
        Map linkedHashMap;
        synchronized (this.i0) {
            linkedHashMap = new LinkedHashMap();
            Iterator it = this.X.h0.iterator();
            loop0: while (true) {
                if (!it.hasNext()) {
                    break;
                }
                qn8 qn8Var = (qn8) it.next();
                ArrayList arrayList = qn8Var.m;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ir0 ir0Var = (ir0) obj;
                    Surface surface = (Surface) this.j0.get(new tn8(ir0Var.a));
                    if (surface == null) {
                        if (!(qn8Var.f != null)) {
                            break loop0;
                        }
                    } else {
                        linkedHashMap.put(new tn8(ir0Var.a), surface);
                    }
                }
            }
        }
        if (linkedHashMap.isEmpty()) {
            return;
        }
        nk0 nk0Var = (nk0) this.Y.get();
        nk0Var.getClass();
        synchronized (nk0Var.r) {
            if (nk0Var.c()) {
                return;
            }
            nk0Var.B = linkedHashMap;
            nu0 nu0Var = nk0Var.A;
            if (nu0Var != null) {
                nu0Var.j(linkedHashMap);
            }
        }
    }

    public final void j() {
        synchronized (this.i0) {
            try {
                if (this.m0) {
                    throw new IllegalStateException("Check failed.");
                }
                for (Surface surface : this.j0.values()) {
                    this.k0.put(surface, this.Z.a(surface));
                }
                this.l0 = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void l() throws Exception {
        List<AutoCloseable> listS1;
        boolean zIsTerminated;
        synchronized (this.i0) {
            this.l0 = false;
            listS1 = i81.s1(this.k0.values());
            this.k0.clear();
        }
        for (AutoCloseable autoCloseable : listS1) {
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
