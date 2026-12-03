package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class un4 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ pr4 Y;
    public final /* synthetic */ im1 Z;
    public final /* synthetic */ Context h0;
    public final /* synthetic */ zq5 i0;

    public /* synthetic */ un4(pr4 pr4Var, im1 im1Var, Context context, zq5 zq5Var, byte b) {
        this.X = b;
        this.Y = pr4Var;
        this.Z = im1Var;
        this.h0 = context;
        this.i0 = zq5Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        pr4 pr4Var = this.Y;
        zq5 zq5Var = this.i0;
        Context context = this.h0;
        im1 im1Var = this.Z;
        switch (b) {
            case 0:
                sg0.s(im1Var, context, zq5Var, new tn4(pr4Var, null, (byte) 0), pr4Var.a.a);
                break;
            default:
                sg0.s(im1Var, context, zq5Var, new tn4(pr4Var, null, (byte) 1), pr4Var.a.a);
                break;
        }
        return dj9Var;
    }
}
