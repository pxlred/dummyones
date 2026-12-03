package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class om4 implements f13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ im1 Y;
    public final /* synthetic */ Context Z;
    public final /* synthetic */ yp4 h0;
    public final /* synthetic */ String i0;

    public /* synthetic */ om4(im1 im1Var, yp4 yp4Var, String str, Context context) {
        this.Y = im1Var;
        this.h0 = yp4Var;
        this.i0 = str;
        this.Z = context;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        String str = this.i0;
        yp4 yp4Var = this.h0;
        Context context = this.Z;
        im1 im1Var = this.Y;
        switch (b) {
            case 0:
                rr5.Y(im1Var, null, null, new sm4(yp4Var, str, context, (ek1) null), 3);
                break;
            default:
                rr5.Y(im1Var, null, null, new sm4(context, yp4Var, str, (ek1) null), 3);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ om4(im1 im1Var, Context context, yp4 yp4Var, String str) {
        this.Y = im1Var;
        this.Z = context;
        this.h0 = yp4Var;
        this.i0 = str;
    }
}
