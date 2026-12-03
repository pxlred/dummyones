package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class k95 implements n95 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Context Y;
    public final /* synthetic */ jx2 Z;

    public /* synthetic */ k95(Context context, jx2 jx2Var, byte b) {
        this.X = b;
        this.Y = context;
        this.Z = jx2Var;
    }

    @Override // defpackage.n95
    public final int a(Object obj) {
        byte b = this.X;
        jx2 jx2Var = this.Z;
        Context context = this.Y;
        f95 f95Var = (f95) obj;
        switch (b) {
            case 0:
                String str = f95Var.b;
                return ((str.equals(jx2Var.o) || str.equals(o95.c(jx2Var))) && f95Var.c(context, jx2Var, false) && f95Var.d(jx2Var)) ? 1 : 0;
            default:
                return f95Var.e(context, jx2Var) ? 1 : 0;
        }
    }
}
