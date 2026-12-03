package defpackage;

import android.content.Context;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class yj6 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ List Z;
    public final /* synthetic */ zq5 h0;
    public final /* synthetic */ bq i0;
    public final /* synthetic */ f13 j0;
    public final /* synthetic */ Context k0;

    public /* synthetic */ yj6(String str, List list, zq5 zq5Var, bq bqVar, f13 f13Var, Context context, byte b) {
        this.X = b;
        this.Y = str;
        this.Z = list;
        this.h0 = zq5Var;
        this.i0 = bqVar;
        this.j0 = f13Var;
        this.k0 = context;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var = this.h0;
        switch (b) {
            case 0:
                zq5Var.setValue(null);
                v62.b(this.i0, this.j0, this.k0, this.Y, this.Z, false);
                break;
            default:
                zq5Var.setValue(null);
                v62.b(this.i0, this.j0, this.k0, this.Y, this.Z, true);
                break;
        }
        return dj9Var;
    }
}
