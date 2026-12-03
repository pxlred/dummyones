package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class a37 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ im1 Y;
    public final /* synthetic */ s47 Z;

    public /* synthetic */ a37(im1 im1Var, s47 s47Var, byte b) {
        this.X = b;
        this.Y = im1Var;
        this.Z = s47Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        s47 s47Var = this.Z;
        im1 im1Var = this.Y;
        float fFloatValue = ((Float) obj).floatValue();
        switch (b) {
            case 0:
                rr5.Y(im1Var, null, null, new u37(s47Var, fFloatValue, null, (byte) 5), 3);
                break;
            case 1:
                rr5.Y(im1Var, null, null, new u37(s47Var, fFloatValue, null, (byte) 1), 3);
                break;
            case 2:
                rr5.Y(im1Var, null, null, new u37(s47Var, fFloatValue, null, (byte) 0), 3);
                break;
            default:
                rr5.Y(im1Var, null, null, new u37(s47Var, fFloatValue, null, (byte) 3), 3);
                break;
        }
        return dj9Var;
    }
}
