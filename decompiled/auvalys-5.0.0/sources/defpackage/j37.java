package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class j37 implements f13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ im1 Y;
    public final /* synthetic */ s47 Z;

    public /* synthetic */ j37(im1 im1Var, s47 s47Var) {
        this.Y = im1Var;
        this.Z = s47Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        ek1 ek1Var = null;
        s47 s47Var = this.Z;
        im1 im1Var = this.Y;
        byte b2 = 3;
        switch (b) {
            case 0:
                s47Var.d(true);
                rr5.Y(im1Var, null, null, new f47(s47Var, ek1Var, (byte) 0), 3);
                break;
            default:
                rr5.Y(im1Var, null, null, new f47(s47Var, ek1Var, b2), 3);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ j37(s47 s47Var, im1 im1Var) {
        this.Z = s47Var;
        this.Y = im1Var;
    }
}
