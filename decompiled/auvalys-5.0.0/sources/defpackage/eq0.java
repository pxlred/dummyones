package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class eq0 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ ep0 Y;
    public final /* synthetic */ rx5 Z;
    public final /* synthetic */ String h0;

    public /* synthetic */ eq0(ep0 ep0Var, rx5 rx5Var, String str, byte b) {
        this.X = b;
        this.Y = ep0Var;
        this.Z = rx5Var;
        this.h0 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.X;
        String str = this.h0;
        rx5 rx5Var = this.Z;
        ep0 ep0Var = this.Y;
        switch (b) {
            case 0:
                try {
                    ep0Var.r().r().h(rx5Var);
                    break;
                } catch (RuntimeException e) {
                    o32.E("CameraPresencePrvdr", "Failed to remove state observer for camera " + str, e);
                }
            default:
                try {
                    ep0Var.r().r().h(rx5Var);
                    break;
                } catch (RuntimeException e2) {
                    o32.E("CameraPresencePrvdr", "Failed to remove state observer for camera: " + str, e2);
                    return;
                }
        }
    }
}
