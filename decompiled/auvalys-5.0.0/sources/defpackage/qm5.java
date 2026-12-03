package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qm5 implements ks2 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ im1 Y;
    public final /* synthetic */ um Z;
    public final /* synthetic */ float h0;
    public final /* synthetic */ boolean i0;

    public /* synthetic */ qm5(im1 im1Var, um umVar, float f, boolean z, byte b) {
        this.X = b;
        this.Y = im1Var;
        this.Z = umVar;
        this.h0 = f;
        this.i0 = z;
    }

    @Override // defpackage.ks2
    public final Object h(Object obj, ek1 ek1Var) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        boolean z = this.i0;
        float f = this.h0;
        um umVar = this.Z;
        im1 im1Var = this.Y;
        switch (b) {
            case 0:
                ws3 ws3Var = (ws3) obj;
                if (!(ws3Var instanceof gv6)) {
                    if ((ws3Var instanceof hv6) || (ws3Var instanceof fv6)) {
                        rr5.Y(im1Var, null, null, new ir((byte) 1, umVar, null, z), 3);
                        break;
                    }
                } else {
                    rr5.Y(im1Var, null, null, new da0(umVar, f, null, (byte) 3), 3);
                    break;
                }
                break;
            default:
                ws3 ws3Var2 = (ws3) obj;
                if (!(ws3Var2 instanceof gv6)) {
                    if ((ws3Var2 instanceof hv6) || (ws3Var2 instanceof fv6)) {
                        rr5.Y(im1Var, null, null, new ir((byte) 11, umVar, null, z), 3);
                        break;
                    }
                } else {
                    rr5.Y(im1Var, null, null, new da0(umVar, f, null, (byte) 9), 3);
                    break;
                }
                break;
        }
        return dj9Var;
    }
}
