package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class nz3 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ f13 Y;
    public final /* synthetic */ Context Z;
    public final /* synthetic */ wp7 h0;
    public final /* synthetic */ oc9 i0;

    public /* synthetic */ nz3(f13 f13Var, Context context, wp7 wp7Var, oc9 oc9Var, byte b) {
        this.X = b;
        this.Y = f13Var;
        this.Z = context;
        this.h0 = wp7Var;
        this.i0 = oc9Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        oc9 oc9Var = this.i0;
        f13 f13Var = this.Y;
        switch (b) {
            case 0:
                f13Var.a();
                v04 v04Var = new v04(oc9Var, null, (byte) 0);
                Context context = this.Z;
                context.getClass();
                rr5.Y(qh5.a, null, null, new rg5(context, this.h0, v04Var, null, (byte) 1), 3);
                break;
            case 1:
                f13Var.a();
                v04 v04Var2 = new v04(oc9Var, null, (byte) 1);
                Context context2 = this.Z;
                context2.getClass();
                rr5.Y(qh5.a, null, null, new rg5(context2, this.h0, v04Var2, null, (byte) 1), 3);
                break;
            default:
                f13Var.a();
                v04 v04Var3 = new v04(oc9Var, null, (byte) 2);
                Context context3 = this.Z;
                context3.getClass();
                rr5.Y(qh5.a, null, null, new rg5(context3, this.h0, v04Var3, null, (byte) 0), 3);
                break;
        }
        return dj9Var;
    }
}
