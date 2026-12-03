package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class mf4 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ im1 Y;
    public final /* synthetic */ zq5 Z;
    public final /* synthetic */ h13 h0;

    public /* synthetic */ mf4(im1 im1Var, zq5 zq5Var, h13 h13Var, byte b) {
        this.X = b;
        this.Y = im1Var;
        this.Z = zq5Var;
        this.h0 = h13Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        h13 h13Var = this.h0;
        zq5 zq5Var = this.Z;
        im1 im1Var = this.Y;
        switch (b) {
            case 0:
                zq5Var.setValue(Boolean.TRUE);
                rr5.Y(im1Var, null, null, new tf4(h13Var, zq5Var, null, (byte) 0), 3);
                break;
            default:
                zq5Var.setValue(Boolean.TRUE);
                rr5.Y(im1Var, null, null, new tf4(h13Var, zq5Var, null, (byte) 1), 3);
                break;
        }
        return dj9Var;
    }
}
