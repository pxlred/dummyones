package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class z74 extends m74 {
    public final /* synthetic */ c84 b;
    public final /* synthetic */ v13 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z74(c84 c84Var, v13 v13Var, String str) {
        super(str);
        this.b = c84Var;
        this.c = v13Var;
    }

    @Override // defpackage.b85
    public final c85 b(e85 e85Var, List list, long j) {
        c84 c84Var = this.b;
        x74 x74Var = c84Var.l0;
        x74Var.X = e85Var.getLayoutDirection();
        x74Var.Y = e85Var.a();
        x74Var.Z = e85Var.w0();
        boolean zY0 = e85Var.y0();
        v13 v13Var = this.c;
        if (zY0 || c84Var.X.l0 == null) {
            c84Var.h0 = 0;
            c85 c85Var = (c85) v13Var.l(x74Var, new qi1(j));
            return new y74(c85Var, c84Var, c84Var.h0, c85Var, (byte) 1);
        }
        c84Var.i0 = 0;
        c85 c85Var2 = (c85) v13Var.l(c84Var.m0, new qi1(j));
        return new y74(c85Var2, c84Var, c84Var.i0, c85Var2, (byte) 0);
    }
}
