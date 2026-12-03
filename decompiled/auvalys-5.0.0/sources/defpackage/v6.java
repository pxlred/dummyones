package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class v6 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ im1 Y;
    public final /* synthetic */ Context Z;
    public final /* synthetic */ zq5 h0;

    public /* synthetic */ v6(im1 im1Var, zq5 zq5Var, Context context) {
        this.X = (byte) 2;
        this.Y = im1Var;
        this.h0 = zq5Var;
        this.Z = context;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        byte b2 = 1;
        dj9 dj9Var = dj9.a;
        ek1 ek1Var = null;
        zq5 zq5Var = this.h0;
        Context context = this.Z;
        im1 im1Var = this.Y;
        switch (b) {
            case 0:
                zq5Var.setValue(null);
                u6 u6Var = u6.a;
                u6.a(y76.D(context), new v6(im1Var, context, zq5Var, b2), false);
                break;
            case 1:
                rr5.Y(im1Var, null, null, new e7(context, zq5Var, ek1Var, b2), 3);
                break;
            case 2:
                ws4.c(zq5Var, false);
                rr5.Y(im1Var, null, null, new nb(context, ek1Var, (byte) 4), 3);
                break;
            default:
                rr5.Y(im1Var, null, null, new vs4(context, zq5Var, ek1Var, b2), 3);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ v6(im1 im1Var, Context context, zq5 zq5Var, byte b) {
        this.X = b;
        this.Y = im1Var;
        this.Z = context;
        this.h0 = zq5Var;
    }

    public /* synthetic */ v6(Context context, zq5 zq5Var, im1 im1Var) {
        this.X = (byte) 0;
        this.Z = context;
        this.h0 = zq5Var;
        this.Y = im1Var;
    }
}
