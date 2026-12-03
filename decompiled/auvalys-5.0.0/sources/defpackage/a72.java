package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class a72 implements lh6 {
    public String X;
    public final /* synthetic */ el2 Y;
    public final /* synthetic */ Context Z;
    public final /* synthetic */ bq h0;

    public a72(el2 el2Var, Context context, bq bqVar) {
        this.Y = el2Var;
        this.Z = context;
        this.h0 = bqVar;
        fc5 fc5VarA = el2Var.a();
        this.X = fc5VarA != null ? fc5VarA.a : null;
    }

    @Override // defpackage.lh6
    public final void p(int i, fc5 fc5Var) {
        String str = this.X;
        this.X = fc5Var != null ? fc5Var.a : null;
        bq bqVar = this.h0;
        Context context = this.Z;
        if (str != null && (i == 1 || i == 0)) {
            b72 b72Var = b72.a;
            context.getClass();
            b72.f(bqVar, str);
        }
        b72 b72Var2 = b72.a;
        context.getClass();
        b72.d(context, bqVar, fc5Var);
    }

    @Override // defpackage.lh6
    public final void s(int i) {
        fc5 fc5VarA;
        String str;
        if (i != 4 || (fc5VarA = this.Y.a()) == null || (str = fc5VarA.a) == null) {
            return;
        }
        b72 b72Var = b72.a;
        this.Z.getClass();
        b72.f(this.h0, str);
    }
}
