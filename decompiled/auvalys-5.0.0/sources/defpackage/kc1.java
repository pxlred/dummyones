package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class kc1 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ im1 Y;
    public final /* synthetic */ um Z;

    public /* synthetic */ kc1(im1 im1Var, um umVar, byte b) {
        this.X = b;
        this.Y = im1Var;
        this.Z = umVar;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        um umVar = this.Z;
        im1 im1Var = this.Y;
        switch (b) {
            case 0:
                rr5.Y(im1Var, null, null, new o60(umVar, null, (byte) 3), 3);
                break;
            case 1:
                rr5.Y(im1Var, null, null, new o60(umVar, null, (byte) 15), 3);
                break;
            case 2:
                rr5.Y(im1Var, null, null, new j47(umVar, null, (byte) 1), 3);
                break;
            default:
                rr5.Y(im1Var, null, null, new j47(umVar, null, (byte) 2), 3);
                break;
        }
        return dj9Var;
    }
}
