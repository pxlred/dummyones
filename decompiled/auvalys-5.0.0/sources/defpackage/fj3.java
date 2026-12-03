package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fj3 implements im9, gk3, m89 {
    public static final i30 Y = new i30("camerax.core.imageAnalysis.backpressureStrategy", wi3.class, null);
    public static final i30 Z = new i30("camerax.core.imageAnalysis.imageQueueDepth", Integer.TYPE, null);
    public static final i30 h0 = new i30("camerax.core.imageAnalysis.imageReaderProxyProvider", sk3.class, null);
    public static final i30 i0 = new i30("camerax.core.imageAnalysis.outputImageFormat", zi3.class, null);
    public static final i30 j0 = new i30("camerax.core.imageAnalysis.onePixelShiftEnabled", Boolean.class, null);
    public static final i30 k0 = new i30("camerax.core.imageAnalysis.outputImageRotationEnabled", Boolean.class, null);
    public final k26 X;

    public fj3(k26 k26Var) {
        this.X = k26Var;
    }

    @Override // defpackage.bk3
    public final int b() {
        return ((Integer) a(i0, 1)).intValue() == 4 ? 34 : 35;
    }

    @Override // defpackage.s67
    public final wg1 j() {
        return this.X;
    }
}
