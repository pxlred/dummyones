package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public interface kn0 extends s67 {
    public static final i30 c = new i30("camerax.core.camera.useCaseConfigFactory", lm9.class, null);
    public static final i30 d = new i30("camerax.core.camera.useCaseCombinationRequiredRule", Integer.class, null);
    public static final i30 e = new i30("camerax.core.camera.SessionProcessor", ty7.class, null);
    public static final i30 f = new i30("camerax.core.camera.isPostviewSupported", Boolean.class, null);
    public static final i30 g = new i30("camerax.core.camera.isCaptureProcessProgressSupported", Boolean.class, null);

    default void q() {
        if (a(e, null) == null) {
            return;
        }
        df5.b();
    }
}
