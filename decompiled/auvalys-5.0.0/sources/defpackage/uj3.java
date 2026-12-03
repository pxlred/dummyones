package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uj3 implements im9, gk3, mu3 {
    public static final i30 Y;
    public static final i30 Z;
    public static final i30 h0;
    public static final i30 i0;
    public static final i30 j0;
    public static final i30 k0;
    public static final i30 l0;
    public static final i30 m0;
    public static final i30 n0;
    public final k26 X;

    static {
        Class cls = Integer.TYPE;
        Y = new i30("camerax.core.imageCapture.captureMode", cls, null);
        Z = new i30("camerax.core.imageCapture.flashMode", cls, null);
        h0 = new i30("camerax.core.imageCapture.bufferFormat", Integer.class, null);
        i0 = new i30("camerax.core.imageCapture.outputFormat", Integer.class, null);
        j0 = new i30("camerax.core.imageCapture.imageReaderProxyProvider", sk3.class, null);
        k0 = new i30("camerax.core.imageCapture.useSoftwareJpegEncoder", Boolean.TYPE, null);
        l0 = new i30("camerax.core.imageCapture.flashType", cls, null);
        m0 = new i30("camerax.core.imageCapture.screenFlash", rj3.class, null);
        n0 = new i30("camerax.core.useCase.isPostviewEnabled", Boolean.class, null);
    }

    public uj3(k26 k26Var) {
        this.X = k26Var;
    }

    @Override // defpackage.bk3
    public final int b() {
        return ((Integer) d(bk3.q)).intValue();
    }

    @Override // defpackage.s67
    public final wg1 j() {
        return this.X;
    }
}
