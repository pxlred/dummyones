package defpackage;

import android.app.ForegroundServiceStartNotAllowedException;
import android.media.metrics.MediaMetricsManager;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class yc5 {
    public static /* bridge */ /* synthetic */ MediaMetricsManager f(Object obj) {
        return (MediaMetricsManager) obj;
    }

    public static /* bridge */ /* synthetic */ boolean t(RuntimeException runtimeException) {
        return runtimeException instanceof ForegroundServiceStartNotAllowedException;
    }
}
