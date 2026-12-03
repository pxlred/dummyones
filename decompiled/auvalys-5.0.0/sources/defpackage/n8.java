package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class n8 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ im1 Y;
    public final /* synthetic */ bq Z;

    public /* synthetic */ n8(im1 im1Var, bq bqVar, byte b) {
        this.X = b;
        this.Y = im1Var;
        this.Z = bqVar;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        byte b2 = 3;
        byte b3 = 2;
        dj9 dj9Var = dj9.a;
        ek1 ek1Var = null;
        bq bqVar = this.Z;
        im1 im1Var = this.Y;
        switch (b) {
            case 0:
                px1 px1Var = w32.a;
                rr5.Y(im1Var, q55.a, null, new i6(bqVar, ek1Var, b3), 2);
                break;
            case 1:
                px1 px1Var2 = w32.a;
                rr5.Y(im1Var, q55.a, null, new i6(bqVar, ek1Var, b2), 2);
                break;
            default:
                rr5.Y(im1Var, null, null, new d48(bqVar, ek1Var, (byte) 8), 3);
                break;
        }
        return dj9Var;
    }
}
