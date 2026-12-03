package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hf8 implements ks2 {
    public final /* synthetic */ im1 X;
    public final /* synthetic */ um Y;
    public final /* synthetic */ float Z;

    public hf8(im1 im1Var, um umVar, float f) {
        this.X = im1Var;
        this.Y = umVar;
        this.Z = f;
    }

    @Override // defpackage.ks2
    public final Object h(Object obj, ek1 ek1Var) {
        ws3 ws3Var = (ws3) obj;
        boolean z = ws3Var instanceof gv6;
        im1 im1Var = this.X;
        um umVar = this.Y;
        if (z) {
            rr5.Y(im1Var, null, null, new da0(umVar, this.Z, null, (byte) 8), 3);
        } else if ((ws3Var instanceof hv6) || (ws3Var instanceof fv6)) {
            rr5.Y(im1Var, null, null, new j47(umVar, null, (byte) 3), 3);
        }
        return dj9.a;
    }
}
