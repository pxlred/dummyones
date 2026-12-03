package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.FrameMetrics;
import android.view.Window;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uc6 {
    public final Window a;
    public volatile boolean b;
    public final ArrayList c;
    public final HandlerThread d;
    public final tc6 e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.view.Window$OnFrameMetricsAvailableListener, tc6] */
    public uc6(Window window) {
        window.getClass();
        this.a = window;
        this.c = new ArrayList(512);
        HandlerThread handlerThread = new HandlerThread("perf-test");
        handlerThread.start();
        this.d = handlerThread;
        ?? r1 = new Window.OnFrameMetricsAvailableListener() { // from class: tc6
            @Override // android.view.Window.OnFrameMetricsAvailableListener
            public final void onFrameMetricsAvailable(Window window2, FrameMetrics frameMetrics, int i) {
                uc6 uc6Var = this.a;
                if (uc6Var.b && frameMetrics.getMetric(9) == 0) {
                    long metric = frameMetrics.getMetric(8) - frameMetrics.getMetric(0);
                    if (Build.VERSION.SDK_INT >= 31) {
                        metric = Math.max(metric, frameMetrics.getMetric(12));
                    }
                    if (metric > 0) {
                        synchronized (uc6Var.c) {
                            uc6Var.c.add(Long.valueOf(metric));
                        }
                    }
                }
            }
        };
        this.e = r1;
        window.addOnFrameMetricsAvailableListener(r1, new Handler(handlerThread.getLooper()));
    }
}
