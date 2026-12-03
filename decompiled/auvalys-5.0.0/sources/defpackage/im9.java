package defpackage;

import android.util.Range;
import android.util.Size;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public interface im9 extends ty8, bk3 {
    public static final i30 N = new i30("camerax.core.useCase.defaultSessionConfig", ly7.class, null);
    public static final i30 O = new i30("camerax.core.useCase.defaultCaptureConfig", ut0.class, null);
    public static final i30 P = new i30("camerax.core.useCase.sessionConfigUnpacker", ur0.class, null);
    public static final i30 Q = new i30("camerax.core.useCase.captureConfigUnpacker", tr0.class, null);
    public static final i30 R;
    public static final i30 S;
    public static final i30 T;
    public static final i30 U;
    public static final i30 V;
    public static final i30 W;
    public static final i30 a0;
    public static final i30 b0;
    public static final i30 c0;
    public static final i30 d0;
    public static final i30 e0;
    public static final i30 f0;
    public static final i30 g0;

    static {
        Class cls = Integer.TYPE;
        R = new i30("camerax.core.useCase.surfaceOccupancyPriority", cls, null);
        S = new i30("camerax.core.useCase.sessionType", cls, null);
        T = new i30("camerax.core.useCase.targetFrameRate", Range.class, null);
        U = new i30("camerax.core.useCase.isStrictFrameRateRequired", Boolean.class, null);
        V = new i30("camerax.core.useCase.resolutionToMaxFrameRate", Map.class, null);
        Class cls2 = Boolean.TYPE;
        W = new i30("camerax.core.useCase.zslDisabled", cls2, null);
        a0 = new i30("camerax.core.useCase.highResolutionDisabled", cls2, null);
        b0 = new i30("camerax.core.useCase.captureType", km9.class, null);
        c0 = new i30("camerax.core.useCase.previewStabilizationMode", cls, null);
        d0 = new i30("camerax.core.useCase.videoStabilizationMode", cls, null);
        e0 = new i30("camerax.core.useCase.isVideoQualitySelectorDefault", Boolean.class, null);
        f0 = new i30("camerax.core.useCase.takePictureManagerProvider", gm9.class, null);
        g0 = new i30("camerax.core.useCase.streamUseCase", bp8.class, null);
    }

    default bp8 n() {
        bp8 bp8Var = (bp8) a(g0, bp8.DEFAULT);
        Objects.requireNonNull(bp8Var);
        return bp8Var;
    }

    default km9 o() {
        return (km9) d(b0);
    }

    default int p() {
        return ((Integer) a(d0, 0)).intValue();
    }

    default int r(Size size) {
        Map map = (Map) a(V, null);
        if (map == null || !map.containsKey(size)) {
            return Integer.MAX_VALUE;
        }
        Integer num = (Integer) map.get(size);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    default int s() {
        return ((Integer) a(c0, 0)).intValue();
    }
}
