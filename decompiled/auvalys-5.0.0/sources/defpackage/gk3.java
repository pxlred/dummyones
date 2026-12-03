package defpackage;

import android.util.Size;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public interface gk3 extends s67 {
    public static final i30 A;
    public static final i30 B;
    public static final i30 C;
    public static final i30 t = new i30("camerax.core.imageOutput.targetAspectRatio", rw.class, null);
    public static final i30 u;
    public static final i30 v;
    public static final i30 w;
    public static final i30 x;
    public static final i30 y;
    public static final i30 z;

    static {
        Class cls = Integer.TYPE;
        u = new i30("camerax.core.imageOutput.targetRotation", cls, null);
        v = new i30("camerax.core.imageOutput.appTargetRotation", cls, null);
        w = new i30("camerax.core.imageOutput.mirrorMode", cls, null);
        x = new i30("camerax.core.imageOutput.targetResolution", Size.class, null);
        y = new i30("camerax.core.imageOutput.defaultResolution", Size.class, null);
        z = new i30("camerax.core.imageOutput.maxResolution", Size.class, null);
        A = new i30("camerax.core.imageOutput.supportedResolutions", List.class, null);
        B = new i30("camerax.core.imageOutput.resolutionSelector", wf7.class, null);
        C = new i30("camerax.core.imageOutput.customOrderedResolutions", List.class, null);
    }

    static void t(gk3 gk3Var) {
        boolean zG = gk3Var.g(t);
        boolean z2 = ((Size) gk3Var.a(x, null)) != null;
        if (zG && z2) {
            qi0.n("Cannot use both setTargetResolution and setTargetAspectRatio on the same config.");
        } else if (((wf7) gk3Var.a(B, null)) != null) {
            if (zG || z2) {
                qi0.n("Cannot use setTargetResolution or setTargetAspectRatio with setResolutionSelector on the same config.");
            }
        }
    }

    default int u(int i) {
        return ((Integer) a(u, Integer.valueOf(i))).intValue();
    }
}
