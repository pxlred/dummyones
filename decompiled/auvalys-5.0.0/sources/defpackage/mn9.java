package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class mn9 implements f13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ im1 Y;
    public final /* synthetic */ ln9 Z;
    public final /* synthetic */ f13 h0;

    public /* synthetic */ mn9(im1 im1Var, ln9 ln9Var, f13 f13Var) {
        this.Y = im1Var;
        this.Z = ln9Var;
        this.h0 = f13Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        ek1 ek1Var = null;
        f13 f13Var = this.h0;
        ln9 ln9Var = this.Z;
        im1 im1Var = this.Y;
        switch (b) {
            case 0:
                if (ln9Var.c()) {
                    rr5.Y(im1Var, null, null, new qn9(ln9Var, f13Var, ek1Var, (byte) 0), 3);
                    break;
                }
                break;
            default:
                rr5.Y(im1Var, null, null, new qn9(ln9Var, f13Var, ek1Var, (byte) 1), 3);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ mn9(ln9 ln9Var, im1 im1Var, f13 f13Var) {
        this.Z = ln9Var;
        this.Y = im1Var;
        this.h0 = f13Var;
    }
}
