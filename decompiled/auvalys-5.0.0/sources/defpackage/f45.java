package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class f45 implements f13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ im1 Y;
    public final /* synthetic */ zq5 Z;
    public final /* synthetic */ zq5 h0;
    public final /* synthetic */ bq i0;
    public final /* synthetic */ zq5 j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;

    public /* synthetic */ f45(im1 im1Var, zq5 zq5Var, k35 k35Var, fc5 fc5Var, bq bqVar, zq5 zq5Var2, zq5 zq5Var3, zq5 zq5Var4) {
        this.Y = im1Var;
        this.Z = zq5Var;
        this.l0 = k35Var;
        this.m0 = fc5Var;
        this.i0 = bqVar;
        this.h0 = zq5Var2;
        this.j0 = zq5Var3;
        this.k0 = zq5Var4;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj = this.m0;
        Object obj2 = this.l0;
        Object obj3 = this.k0;
        im1 im1Var = this.Y;
        switch (b) {
            case 0:
                Boolean bool = Boolean.TRUE;
                zq5 zq5Var = this.Z;
                zq5Var.setValue(bool);
                rr5.Y(im1Var, null, null, new v20((k35) obj2, (fc5) obj, this.i0, this.h0, this.j0, (zq5) obj3, zq5Var, null, (byte) 1), 3);
                break;
            default:
                Context context = (Context) obj3;
                f13 f13Var = (f13) obj2;
                h13 h13Var = (h13) obj;
                zq5 zq5Var2 = this.Z;
                if (!rp8.e0((String) zq5Var2.getValue())) {
                    zq5 zq5Var3 = this.h0;
                    if (!((Boolean) zq5Var3.getValue()).booleanValue()) {
                        zq5Var3.setValue(Boolean.TRUE);
                        rr5.Y(im1Var, null, null, new f81((Object) context, (Object) f13Var, (Object) h13Var, (Object) this.i0, zq5Var2, this.j0, (ek1) null, (byte) 13), 3);
                        break;
                    }
                }
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ f45(im1 im1Var, zq5 zq5Var, zq5 zq5Var2, Context context, f13 f13Var, h13 h13Var, bq bqVar, zq5 zq5Var3) {
        this.Y = im1Var;
        this.Z = zq5Var;
        this.h0 = zq5Var2;
        this.k0 = context;
        this.l0 = f13Var;
        this.m0 = h13Var;
        this.i0 = bqVar;
        this.j0 = zq5Var3;
    }
}
