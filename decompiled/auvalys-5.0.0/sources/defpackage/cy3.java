package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class cy3 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ im1 Y;
    public final /* synthetic */ aj0 Z;

    public /* synthetic */ cy3(im1 im1Var, aj0 aj0Var, byte b) {
        this.X = b;
        this.Y = im1Var;
        this.Z = aj0Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        ek1 ek1Var = null;
        aj0 aj0Var = this.Z;
        im1 im1Var = this.Y;
        switch (b) {
            case 0:
                rr5.Y(im1Var, null, null, new lv(aj0Var, ek1Var, (byte) 4), 3);
                break;
            default:
                rr5.Y(im1Var, null, null, new r6(aj0Var, null), 3);
                break;
        }
        return dj9Var;
    }
}
