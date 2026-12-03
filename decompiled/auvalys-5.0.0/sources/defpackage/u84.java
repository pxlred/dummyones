package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class u84 extends df1 {
    public final q84 b;
    public final na4 c;
    public final int d;
    public final /* synthetic */ na4 e;
    public final /* synthetic */ k94 f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;
    public final /* synthetic */ long i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u84(q84 q84Var, na4 na4Var, int i, k94 k94Var, int i2, int i3, long j) {
        super((byte) 1);
        this.e = na4Var;
        this.f = k94Var;
        this.g = i2;
        this.h = i3;
        this.i = j;
        this.b = q84Var;
        this.c = na4Var;
        this.d = i;
    }

    @Override // defpackage.df1
    public final oa4 f(int i, int i2, int i3, long j) {
        return w(i, i2, i3, this.d, j);
    }

    public final y84 w(int i, int i2, int i3, int i4, long j) {
        int i5;
        q84 q84Var = this.b;
        Object objC = q84Var.c(i);
        Object objU = q84Var.b.u(i);
        List listJ = j(this.c, i, j);
        if (qi1.f(j)) {
            i5 = qi1.j(j);
        } else {
            if (!qi1.e(j)) {
                jq3.a("does not have fixed height");
            }
            i5 = qi1.i(j);
        }
        y64 layoutDirection = this.e.Y.getLayoutDirection();
        ga4 ga4Var = this.f.l;
        return new y84(i, objC, i5, i4, layoutDirection, this.g, this.h, listJ, this.i, objU, ga4Var, j, i2, i3);
    }
}
