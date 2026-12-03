package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class xs4 implements f13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ im1 Y;
    public final /* synthetic */ Context Z;
    public final /* synthetic */ bq h0;
    public final /* synthetic */ zq5 i0;

    public /* synthetic */ xs4(im1 im1Var, zq5 zq5Var, bq bqVar, Context context) {
        this.Y = im1Var;
        this.i0 = zq5Var;
        this.h0 = bqVar;
        this.Z = context;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        im1 im1Var = this.Y;
        switch (b) {
            case 0:
                zo4 zo4Var = zo4.X;
                zq5 zq5Var = this.i0;
                zq5Var.setValue(zo4Var);
                rr5.Y(im1Var, null, null, new gb(this.Z, this.h0, zq5Var, (ek1) null), 3);
                break;
            case 1:
                rr5.Y(im1Var, null, null, new v50(this.Z, this.h0, this.i0, (ek1) null, (byte) 2), 3);
                break;
            default:
                Boolean bool = Boolean.TRUE;
                zq5 zq5Var2 = this.i0;
                zq5Var2.setValue(bool);
                rr5.Y(im1Var, null, null, new v50(this.h0, this.Z, zq5Var2, (ek1) null, (byte) 3), 3);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ xs4(im1 im1Var, zq5 zq5Var, Context context, bq bqVar) {
        this.Y = im1Var;
        this.i0 = zq5Var;
        this.Z = context;
        this.h0 = bqVar;
    }

    public /* synthetic */ xs4(im1 im1Var, Context context, bq bqVar, zq5 zq5Var) {
        this.Y = im1Var;
        this.Z = context;
        this.h0 = bqVar;
        this.i0 = zq5Var;
    }
}
