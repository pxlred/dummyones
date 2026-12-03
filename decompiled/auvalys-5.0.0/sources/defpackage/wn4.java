package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wn4 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ im1 i0;
    public final /* synthetic */ Context j0;
    public final /* synthetic */ Object k0;

    public wn4(im1 im1Var, k35 k35Var, fc5 fc5Var, k67 k67Var, Context context, f13 f13Var) {
        this.X = (byte) 4;
        this.i0 = im1Var;
        this.Y = k35Var;
        this.Z = fc5Var;
        this.k0 = k67Var;
        this.j0 = context;
        this.h0 = f13Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        Context context = this.j0;
        dj9 dj9Var = dj9.a;
        Object obj = this.h0;
        Object obj2 = this.k0;
        Object obj3 = this.Z;
        Object obj4 = this.Y;
        im1 im1Var = this.i0;
        switch (b) {
            case 0:
                ((zq5) obj3).setValue(Boolean.FALSE);
                sg0.s(im1Var, context, (zq5) obj2, new u71((String) obj, null, (byte) 1), ((pr4) obj4).a.a);
                break;
            case 1:
                ((zq5) obj3).setValue(Boolean.FALSE);
                pr4 pr4Var = (pr4) obj4;
                sg0.s(im1Var, context, (zq5) obj2, new xn4((String) obj, pr4Var, null, (byte) 0), pr4Var.a.a);
                break;
            case 2:
                ((zq5) obj3).setValue(Boolean.FALSE);
                pr4 pr4Var2 = (pr4) obj4;
                sg0.s(im1Var, context, (zq5) obj2, new xn4((String) obj, pr4Var2, null, (byte) 1), pr4Var2.a.a);
                break;
            case 3:
                ((zq5) obj3).setValue(Boolean.FALSE);
                pr4 pr4Var3 = (pr4) obj4;
                sg0.s(im1Var, context, (zq5) obj2, new xn4((String) obj, pr4Var3, null, (byte) 2), pr4Var3.a.a);
                break;
            default:
                rr5.Y(im1Var, null, null, new cj((k35) obj4, (fc5) obj3, (k67) obj2, this.j0, (f13) obj, (ek1) null, (byte) 12), 3);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ wn4(pr4 pr4Var, zq5 zq5Var, String str, im1 im1Var, Context context, zq5 zq5Var2, byte b) {
        this.X = b;
        this.Y = pr4Var;
        this.Z = zq5Var;
        this.h0 = str;
        this.i0 = im1Var;
        this.j0 = context;
        this.k0 = zq5Var2;
    }
}
