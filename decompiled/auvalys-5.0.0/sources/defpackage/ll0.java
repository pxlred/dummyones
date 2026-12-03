package defpackage;

import android.content.res.TypedArray;
import android.graphics.SurfaceTexture;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.util.Log;
import android.view.Surface;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ll0 implements gn0 {
    public final /* synthetic */ CountDownLatch a;
    public final /* synthetic */ ky b;
    public final /* synthetic */ Surface c;
    public final /* synthetic */ SurfaceTexture d;

    public ll0(CountDownLatch countDownLatch, ky kyVar, Surface surface, SurfaceTexture surfaceTexture) {
        this.a = countDownLatch;
        this.b = kyVar;
        this.c = surface;
        this.d = surfaceTexture;
    }

    @Override // defpackage.gn0
    public final void d(hn0 hn0Var) {
        Log.d("CXCP", "Empty capture session closed");
        if (this.b.a()) {
            this.c.release();
            this.d.release();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.gn0
    public final void g(hn0 hn0Var) throws Exception {
        boolean zIsTerminated;
        Log.d("CXCP", "Empty capture session configured. Closing it");
        if (hn0Var instanceof AutoCloseable) {
            hn0Var.close();
        } else if (hn0Var instanceof ExecutorService) {
            ExecutorService executorService = (ExecutorService) hn0Var;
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
        } else if (hn0Var instanceof TypedArray) {
            ((TypedArray) hn0Var).recycle();
        } else if (hn0Var instanceof MediaMetadataRetriever) {
            ((MediaMetadataRetriever) hn0Var).release();
        } else {
            if (!(hn0Var instanceof MediaDrm)) {
                w57.a();
                return;
            }
            ((MediaDrm) hn0Var).release();
        }
        this.a.countDown();
    }

    @Override // defpackage.gn0
    public final void h(hn0 hn0Var) {
        Log.d("CXCP", "Empty capture session configure failed");
        if (this.b.a()) {
            this.c.release();
            this.d.release();
        }
        this.a.countDown();
    }

    @Override // defpackage.xy7
    public final void a() {
    }

    @Override // defpackage.xy7
    public final void b() {
    }

    @Override // defpackage.gn0
    public final void c(hn0 hn0Var) {
    }

    @Override // defpackage.gn0
    public final void e(hn0 hn0Var) {
    }

    @Override // defpackage.gn0
    public final void f(hn0 hn0Var) {
    }
}
