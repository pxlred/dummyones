package defpackage;

import android.os.Handler;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class t00 implements bl4, ui1 {
    public final /* synthetic */ long X;

    public /* synthetic */ t00(long j) {
        this.X = j;
    }

    @Override // defpackage.ui1
    public void accept(Object obj) {
        ((jj6) obj).P(this.X);
    }

    @Override // defpackage.bl4
    public void b(Object obj) {
        cj4 cj4Var;
        qu1 qu1Var = (qu1) obj;
        uu1 uu1Var = qu1Var.b;
        if (qu1Var == uu1Var.l && (cj4Var = uu1Var.p) != null) {
            c95 c95Var = (c95) cj4Var.X;
            c95Var.X1 = true;
            yq3 yq3Var = c95Var.M1;
            Handler handler = (Handler) yq3Var.Y;
            if (handler != null) {
                handler.post(new e00(yq3Var, this.X));
            }
        }
    }
}
