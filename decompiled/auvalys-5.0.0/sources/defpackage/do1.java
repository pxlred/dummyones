package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class do1 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ im1 Y;
    public final /* synthetic */ zq5 Z;
    public final /* synthetic */ um h0;

    public /* synthetic */ do1(im1 im1Var, zq5 zq5Var, um umVar, byte b) {
        this.X = b;
        this.Y = im1Var;
        this.Z = zq5Var;
        this.h0 = umVar;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        um umVar = this.h0;
        zq5 zq5Var = this.Z;
        im1 im1Var = this.Y;
        ek1 ek1Var = null;
        switch (b) {
            case 0:
                f13 f13Var = (f13) obj;
                f13Var.getClass();
                if (!((Boolean) zq5Var.getValue()).booleanValue()) {
                    zq5Var.setValue(Boolean.TRUE);
                    rr5.Y(im1Var, null, null, new jo1(umVar, f13Var, ek1Var, (byte) 0), 3);
                    break;
                }
                break;
            default:
                float fFloatValue = ((Float) obj).floatValue();
                if (!((Boolean) zq5Var.getValue()).booleanValue()) {
                    rr5.Y(im1Var, null, null, new da0(umVar, fFloatValue, ek1Var, (byte) 6), 3);
                    break;
                }
                break;
        }
        return dj9Var;
    }
}
