package defpackage;

import android.os.Handler;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class es0 implements ty8 {
    public static final i30 Y = new i30("camerax.core.appConfig.cameraFactoryProvider", ho0.class, null);
    public static final i30 Z = new i30("camerax.core.appConfig.deviceSurfaceManagerProvider", dl0.class, null);
    public static final i30 h0 = new i30("camerax.core.appConfig.useCaseConfigFactoryProvider", el0.class, null);
    public static final i30 i0 = new i30("camerax.core.appConfig.cameraExecutor", Executor.class, null);
    public static final i30 j0 = new i30("camerax.core.appConfig.schedulerHandler", Handler.class, null);
    public static final i30 k0 = new i30("camerax.core.appConfig.minimumLoggingLevel", Integer.TYPE, null);
    public static final i30 l0 = new i30("camerax.core.appConfig.availableCamerasLimiter", oq0.class, null);
    public static final i30 m0 = new i30("camerax.core.appConfig.cameraOpenRetryMaxTimeoutInMillisWhileResuming", Long.TYPE, null);
    public static final i30 n0 = new i30("camerax.core.appConfig.cameraProviderInitRetryPolicy", ph7.class, null);
    public static final i30 o0 = new i30("camerax.core.appConfig.quirksSettings", e57.class, null);
    public static final i30 p0;
    public static final i30 q0;
    public static final i30 r0;
    public final k26 X;

    static {
        Class cls = Boolean.TYPE;
        p0 = new i30("camerax.core.appConfig.repeatingStreamForced", cls, null);
        q0 = new i30("camerax.core.appConfig.previewResolutionBypassEnabled", cls, null);
        r0 = new i30("camerax.core.appConfig.extraSupportedSurfaceCombinations", String.class, null);
    }

    public es0(k26 k26Var) {
        this.X = k26Var;
    }

    @Override // defpackage.s67
    public final wg1 j() {
        return this.X;
    }

    public final oq0 m() {
        return (oq0) this.X.a(l0, null);
    }

    public final ho0 v() {
        return (ho0) this.X.a(Y, null);
    }

    public final long w() {
        return ((Long) this.X.a(m0, -1L)).longValue();
    }

    public final dl0 x() {
        return (dl0) this.X.a(Z, null);
    }

    public final el0 y() {
        return (el0) this.X.a(h0, null);
    }

    public final boolean z() {
        return ((Boolean) this.X.a(q0, Boolean.FALSE)).booleanValue();
    }
}
