package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class z90 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ aa0 Y;
    public final /* synthetic */ Exception Z;

    public /* synthetic */ z90(aa0 aa0Var, Exception exc, byte b) {
        this.X = b;
        this.Y = aa0Var;
        this.Z = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.X;
        Exception exc = this.Z;
        aa0 aa0Var = this.Y;
        switch (b) {
            case 0:
                aa0Var.d.a(vq9.a(-9223372036854775807L, exc));
                break;
            default:
                aa0Var.d.a(vq9.a(-9223372036854775807L, exc));
                break;
        }
    }
}
