package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class su3 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ im1 Y;
    public final /* synthetic */ zq5 Z;
    public final /* synthetic */ um h0;
    public final /* synthetic */ um i0;
    public final /* synthetic */ zq5 j0;

    public /* synthetic */ su3(im1 im1Var, zq5 zq5Var, um umVar, um umVar2, zq5 zq5Var2, byte b) {
        this.X = b;
        this.Y = im1Var;
        this.Z = zq5Var;
        this.h0 = umVar;
        this.i0 = umVar2;
        this.j0 = zq5Var2;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        zq5 zq5Var = this.j0;
        um umVar = this.i0;
        um umVar2 = this.h0;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var2 = this.Z;
        im1 im1Var = this.Y;
        switch (b) {
            case 0:
                if (!((Boolean) zq5Var2.getValue()).booleanValue()) {
                    zq5Var2.setValue(Boolean.TRUE);
                    rr5.Y(im1Var, null, null, new vu3(this.h0, this.i0, this.j0, null, (byte) 0), 3);
                    break;
                }
                break;
            case 1:
                if (!((Boolean) zq5Var2.getValue()).booleanValue()) {
                    zq5Var2.setValue(Boolean.TRUE);
                    rr5.Y(im1Var, null, null, new vu3(this.h0, this.i0, this.j0, null, (byte) 1), 3);
                    break;
                }
                break;
            case 2:
                w02.e(im1Var, zq5Var2, umVar2, umVar, zq5Var);
                break;
            case 3:
                w02.e(im1Var, zq5Var2, umVar2, umVar, zq5Var);
                break;
            default:
                w02.e(im1Var, zq5Var2, umVar2, umVar, zq5Var);
                break;
        }
        return dj9Var;
    }
}
