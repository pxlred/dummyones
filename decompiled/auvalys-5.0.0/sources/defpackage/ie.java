package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ie implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ f13 Y;
    public final /* synthetic */ th6 Z;

    public /* synthetic */ ie(th6 th6Var, f13 f13Var) {
        this.X = (byte) 3;
        this.Z = th6Var;
        this.Y = f13Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        f13 f13Var = this.Y;
        th6 th6Var = this.Z;
        switch (b) {
            case 0:
                f13Var.a();
                th6Var.v(4000L, new vg6((byte) 8));
                break;
            case 1:
                f13Var.a();
                th6Var.u();
                break;
            case 2:
                f13Var.a();
                th6Var.g();
                break;
            default:
                th6Var.getClass();
                th6.r(th6Var, "auvalys.SLEEP_END_OF_SONG", null, null, 6);
                f13Var.a();
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ ie(f13 f13Var, th6 th6Var, byte b) {
        this.X = b;
        this.Y = f13Var;
        this.Z = th6Var;
    }
}
