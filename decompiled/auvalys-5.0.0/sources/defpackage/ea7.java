package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ea7 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ im1 Y;
    public final /* synthetic */ zq5 Z;
    public final /* synthetic */ um h0;
    public final /* synthetic */ f13 i0;

    public /* synthetic */ ea7(um umVar, im1 im1Var, f13 f13Var, zq5 zq5Var) {
        this.X = (byte) 2;
        this.i0 = f13Var;
        this.Y = im1Var;
        this.Z = zq5Var;
        this.h0 = umVar;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        um umVar = this.h0;
        zq5 zq5Var = this.Z;
        im1 im1Var = this.Y;
        f13 f13Var = this.i0;
        switch (b) {
            case 0:
                l6a.l(umVar, im1Var, f13Var, zq5Var);
                break;
            case 1:
                l6a.l(umVar, im1Var, f13Var, zq5Var);
                break;
            default:
                oz.Q(umVar, im1Var, f13Var, zq5Var);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ ea7(im1 im1Var, zq5 zq5Var, um umVar, f13 f13Var, byte b) {
        this.X = b;
        this.Y = im1Var;
        this.Z = zq5Var;
        this.h0 = umVar;
        this.i0 = f13Var;
    }
}
