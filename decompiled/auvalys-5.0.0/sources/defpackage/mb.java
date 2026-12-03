package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class mb implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ im1 Y;
    public final /* synthetic */ Context Z;

    public /* synthetic */ mb(im1 im1Var, Context context, byte b) {
        this.X = b;
        this.Y = im1Var;
        this.Z = context;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        byte b2 = 1;
        ek1 ek1Var = null;
        Context context = this.Z;
        im1 im1Var = this.Y;
        switch (b) {
            case 0:
                qp5 qp5Var = (qp5) obj;
                qp5Var.getClass();
                px1 px1Var = w32.a;
                rr5.Y(im1Var, mw1.Z, null, new ob(context, qp5Var, ek1Var, b2), 2);
                break;
            case 1:
                au4 au4Var = (au4) obj;
                au4Var.getClass();
                rr5.Y(im1Var, null, null, new ss4(context, au4Var, ek1Var, b2), 3);
                break;
            case 2:
                String str = (String) obj;
                str.getClass();
                rr5.Y(im1Var, null, null, new tm4(context, str, ek1Var, b2), 3);
                break;
            default:
                au4 au4Var2 = (au4) obj;
                au4Var2.getClass();
                rr5.Y(im1Var, null, null, new ss4(context, au4Var2, ek1Var, b2), 3);
                break;
        }
        return dj9Var;
    }
}
